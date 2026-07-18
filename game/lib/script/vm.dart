import 'dart:typed_data';

import 's_module.dart';
import 'value.dart';

/// Reads one statement's bytecode: u8 opcodes, big-endian u16 operands
/// (confirmed against i.java `a()`/`c()` and RcDump.java).
class _Cursor {
  final Uint8List b;
  int p = 0;
  _Cursor(this.b);
  int u8() => b[p++];
  int u16() {
    final v = (b[p] << 8) | b[p + 1];
    p += 2;
    return v;
  }
}

enum _K { imm, str, stk, globalVar, local, reg, func, cmd, label }

/// A decoded operand (addressing mode), per RcDump.java `operand()`/`dyn()`.
/// Evaluates against a running [ScriptContext]; lvalue kinds also store.
class Operand {
  // _K/_Cursor are implementation details leaking into this public class's
  // surface; harmless (nobody constructs Operands outside the loader), so
  // the lint is silenced rather than widening the types' visibility.
  // ignore: library_private_types_in_public_api
  final _K kind;
  final int index; // register 0/1/2 for reg; slot/idx otherwise
  final String? text; // str / cmd payload
  final Operand? dyn; // dynamic index add-on (types 5/7/9)
  // ignore: library_private_types_in_public_api
  const Operand(this.kind, {this.index = 0, this.text, this.dyn});

  int _dynIndex(ScriptContext c) => dyn == null ? 0 : dyn!.eval(c).i;

  Value eval(ScriptContext c) {
    switch (kind) {
      case _K.imm:
      case _K.func:
      case _K.label:
        return Value.ofInt(index);
      case _K.str:
      case _K.cmd:
        return Value.ofString(text!);
      case _K.local:
        return c.loc[index + _dynIndex(c)];
      case _K.globalVar:
        return c.globals[index + _dynIndex(c)];
      case _K.reg:
        return c.reg(index);
      case _K.stk:
        return c.stack[index + _dynIndex(c)];
    }
  }

  void store(ScriptContext c, Value v) {
    switch (kind) {
      case _K.local:
        c.loc[index + _dynIndex(c)].setFrom(v);
        break;
      case _K.globalVar:
        c.globals[index + _dynIndex(c)].setFrom(v);
        break;
      case _K.reg:
        c.reg(index).setFrom(v);
        break;
      case _K.stk:
        c.stack[index + _dynIndex(c)].setFrom(v);
        break;
      default:
        throw StateError('cannot store into operand kind $kind');
    }
  }

  // ignore: library_private_types_in_public_api
  static Operand read(_Cursor c, SModule m) {
    final t = c.u8();
    switch (t) {
      case 1:
        return Operand(_K.imm, index: c.u16());
      case 3:
        return Operand(_K.str, text: m.strings[c.u16()]);
      case 4:
        return Operand(_K.stk, index: c.u16());
      case 5:
        return Operand(_K.stk, index: c.u16(), dyn: _readDyn(c, m));
      case 6:
        return Operand(_K.globalVar, index: c.u16());
      case 7:
        return Operand(_K.globalVar, index: c.u16(), dyn: _readDyn(c, m));
      case 8:
      case 20:
        return Operand(_K.local, index: c.u16());
      case 9:
        return Operand(_K.local, index: c.u16(), dyn: _readDyn(c, m));
      case 12:
        return Operand(_K.func, index: c.u16());
      case 15:
        return const Operand(_K.reg, index: 0); // RA
      case 16:
        return const Operand(_K.reg, index: 1); // RB
      case 17:
        return const Operand(_K.reg, index: 2); // RC
      case 18:
        return Operand(_K.cmd, text: m.strings[c.u16()]);
      case 19:
        return Operand(_K.label, index: c.u16());
      default:
        throw UnsupportedError('operand type $t (extend Operand.read)');
    }
  }

  static Operand _readDyn(_Cursor c, SModule m) {
    final t = c.u8();
    if (t == 15) return const Operand(_K.reg, index: 0);
    if (t == 16) return const Operand(_K.reg, index: 1);
    if (t == 17) return const Operand(_K.reg, index: 2);
    final n = c.u16();
    switch (t) {
      case 1:
        return Operand(_K.imm, index: n);
      case 4:
        return Operand(_K.stk, index: n);
      case 6:
        return Operand(_K.globalVar, index: n);
      case 8:
        return Operand(_K.local, index: n);
      default:
        throw UnsupportedError('dyn operand type $t');
    }
  }
}

enum RunState { running, sleeping, dead }

class _Frame {
  final SModule module;
  final SFunction func;
  final int returnPc;
  final List<Value> loc;
  _Frame(this.module, this.func, this.returnPc, this.loc);
}

/// A cooperative-coroutine execution context — one running script (mirrors `i.java`).
/// Executes many statements per tick until it yields (sleep / blocking API / return-to-idle).
class ScriptContext {
  final ScriptEngine engine;
  final Object? owner; // dispatch target for commands without a '_' prefix

  SModule module;
  SFunction func;
  int pc = 0;
  RunState state = RunState.running;

  List<Value> loc;
  final Value _ra = Value.ofInt(0);
  final Value _rb = Value.ofInt(0);
  final Value _rc = Value.ofInt(0);
  final List<Value> stack = [];
  final List<_Frame> _frames = [];

  int _sleepStartMs = 0;
  int _sleepMs = 0;
  bool _yield = false;

  ScriptContext(this.engine, this.module, this.func, {this.owner})
      : loc = List.generate(func.frame, (_) => Value.ofInt(0));

  List<Value> get globals => engine.globalsOf(module);
  Value reg(int i) => i == 0 ? _ra : (i == 1 ? _rb : _rc);

  /// Suspend until [ms] wall-clock milliseconds elapse (script `sleep`).
  void sleep(int ms, int nowMs) {
    state = RunState.sleeping;
    _sleepStartMs = nowMs;
    _sleepMs = ms;
  }

  /// Suspend until a blocking engine operation resumes us (camera arrival, teach-key…).
  void suspend() {
    state = RunState.sleeping;
    _sleepMs = -1; // event-resumed, not timer-resumed
    _yield = true;
  }

  void resume() {
    if (state == RunState.sleeping) state = RunState.running;
  }

  /// Advance this context by one tick: run statements until it yields or dies.
  void step(int nowMs) {
    if (state == RunState.sleeping) {
      if (_sleepMs >= 0 && nowMs - _sleepStartMs >= _sleepMs) {
        state = RunState.running;
      } else {
        return;
      }
    }
    _yield = false;
    while (state == RunState.running) {
      if (pc >= func.stmtCount) {
        state = RunState.dead;
        break;
      }
      _exec(func.blocks[pc], nowMs);
      if (_yield) break;
    }
  }

  void _exec(Uint8List block, int nowMs) {
    final c = _Cursor(block);
    final op = c.u8();
    switch (op) {
      case 0: // a = b
        final a = Operand.read(c, module);
        a.store(this, Operand.read(c, module).eval(this));
        pc++;
        break;
      case 1: // a = a + b   (string-concat if either is a string)
        _binAssign(c, (x, y) => x + y, concat: true);
        break;
      case 2:
        _binAssign(c, (x, y) => x - y);
        break;
      case 3:
        _binAssign(c, (x, y) => x * y);
        break;
      case 4:
        _binAssign(c, (x, y) => x ~/ y);
        break;
      case 5:
        _binAssign(c, (x, y) => x % y);
        break;
      case 10:
        _binAssign(c, (x, y) => x & y);
        break;
      case 11:
        _binAssign(c, (x, y) => x | y);
        break;
      case 12:
        _binAssign(c, (x, y) => x ^ y);
        break;
      case 14:
        _binAssign(c, (x, y) => x << y);
        break;
      case 15:
        _binAssign(c, (x, y) => x >> y);
        break;
      case 7: // a = ~a
        _unAssign(c, (x) => ~x);
        break;
      case 8: // a++
        _unAssign(c, (x) => x + 1);
        break;
      case 9: // a--
        _unAssign(c, (x) => x - 1);
        break;
      case 19: // goto
        pc = Operand.read(c, module).index;
        break;
      case 20:
        _condJump(c, (x, y) => x == y);
        break;
      case 21:
        _condJump(c, (x, y) => x != y);
        break;
      case 22:
        _condJump(c, (x, y) => x > y);
        break;
      case 23:
        _condJump(c, (x, y) => x < y);
        break;
      case 24:
        _condJump(c, (x, y) => x >= y);
        break;
      case 25:
        _condJump(c, (x, y) => x <= y);
        break;
      case 26: // push
        stack.add(Value.copy(Operand.read(c, module).eval(this)));
        pc++;
        break;
      case 27: // a = pop()
        Operand.read(c, module).store(this, stack.removeLast());
        pc++;
        break;
      case 28: // call func#idx
        _call(Operand.read(c, module).index);
        break;
      case 29: // return
        _return();
        break;
      case 30: // api command
        final cmd = Operand.read(c, module).text!;
        engine.dispatch(this, cmd);
        pc++;
        break;
      case 31: // sleep(ms)
        final ms = Operand.read(c, module).eval(this).i;
        pc++;
        sleep(ms, nowMs);
        break;
      case 6:
      case 16:
      case 17:
      case 18:
      case 32:
        pc++; // nop
        break;
      default:
        throw UnsupportedError('opcode $op in ${module.path}:${func.name}@$pc');
    }
  }

  void _binAssign(_Cursor c, int Function(int, int) f, {bool concat = false}) {
    final a = Operand.read(c, module);
    final b = Operand.read(c, module);
    final av = a.eval(this), bv = b.eval(this);
    if (concat && (av.isString || bv.isString)) {
      final s = (av.isString ? av.s : '${av.i}') + (bv.isString ? bv.s : '${bv.i}');
      a.store(this, Value.ofString(s));
    } else {
      a.store(this, Value.ofInt(f(av.i, bv.i)));
    }
    pc++;
  }

  void _unAssign(_Cursor c, int Function(int) f) {
    final a = Operand.read(c, module);
    a.store(this, Value.ofInt(f(a.eval(this).i)));
    pc++;
  }

  void _condJump(_Cursor c, bool Function(int, int) test) {
    final a = Operand.read(c, module);
    final b = Operand.read(c, module);
    final label = Operand.read(c, module);
    pc = test(a.eval(this).i, b.eval(this).i) ? label.index : pc + 1;
  }

  void _call(int funcIndex) {
    final callee = module.functions[funcIndex];
    _frames.add(_Frame(module, func, pc, loc));
    func = callee;
    loc = List.generate(callee.frame, (_) => Value.ofInt(0));
    pc = 0;
  }

  void _return() {
    if (_frames.isEmpty) {
      state = RunState.dead;
      return;
    }
    final f = _frames.removeLast();
    module = f.module;
    func = f.func;
    loc = f.loc;
    pc = f.returnPc + 1;
  }
}

/// Signature for an API command handler. [args] are the values pushed for this
/// call, in source order. A handler may set [ScriptContext.reg] (RA/RB/RC) to
/// return a value, or call [ScriptContext.suspend] to block the script.
typedef ApiHandler = void Function(ScriptContext ctx, List<Value> args);

/// The script scheduler + command registry (mirrors `h.java`): holds active
/// contexts, ticks each to its next yield, and dispatches `prefix_method` /
/// bare commands to registered handlers.
class ScriptEngine {
  final List<ScriptContext> contexts = [];
  final Map<String, ApiHandler> _handlers = {};
  final Map<SModule, List<Value>> _globals = {};

  /// Modules cached by their script path (e.g. `/gamess/mainmenu.s`), so runtime
  /// commands like `main_toMenu`/`temp_toScript` can resolve a target script.
  final Map<String, SModule> modules = {};
  void addModule(SModule m) => modules[m.path] = m;
  SModule module(String path) =>
      modules[path] ?? (throw StateError('script not loaded: $path'));

  /// Register a handler by full command name (e.g. `main_toMenu`, `setState`).
  void on(String command, ApiHandler handler) => _handlers[command] = handler;

  /// Run every active context until they all yield to sleep or die (used to
  /// settle a boot/menu transition that has no timed waits). Guarded.
  void runToIdle({int maxTicks = 1000}) {
    var n = 0;
    while (!idle && n++ < maxTicks) {
      tick(0);
    }
  }

  List<Value> globalsOf(SModule m) =>
      _globals.putIfAbsent(m, () => m.varValues.map(Value.ofInt).toList());

  /// Spawn a new script context running [func] of [module].
  ScriptContext spawn(SModule module, String func, {Object? owner}) {
    final fn = module.function(func);
    if (fn == null) {
      throw StateError('no function "$func" in ${module.path}');
    }
    final ctx = ScriptContext(this, module, fn, owner: owner);
    contexts.add(ctx);
    return ctx;
  }

  void dispatch(ScriptContext ctx, String command) {
    // Handlers pop their args; the well-formed push/api idiom leaves the stack
    // holding exactly this call's args (results go to registers, not the stack).
    final args = List<Value>.from(ctx.stack);
    ctx.stack.clear();
    final handler = _handlers[command];
    if (handler == null) {
      throw StateError('unhandled api command "$command"');
    }
    handler(ctx, args);
  }

  /// Advance every active context one tick; reap dead ones.
  void tick(int nowMs) {
    for (final ctx in List<ScriptContext>.from(contexts)) {
      ctx.step(nowMs);
    }
    contexts.removeWhere((c) => c.state == RunState.dead);
  }

  bool get idle => contexts.isEmpty;
}
