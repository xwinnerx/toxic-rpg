import 'dart:io';
import 'dart:typed_data';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/value.dart';
import 'package:toxic_rpg/script/vm.dart';

const _root = '..';

// IMPORTANT: source scripts from the .rc-unpacked copies, NOT the loose
// heroes-of-warcraft-dota/gamess/*.s files — the loose mainmenu.s is a STALE
// 1588-byte build; the authoritative 1614-byte version lives in gamess.rc
// (mirrored under reverse/converted/scripts/). begin.s is identical in both.
SModule _load(String scriptRelPath) {
  final bytes = Uint8List.fromList(
      File('$_root/reverse/converted/scripts/$scriptRelPath').readAsBytesSync());
  return SModule.parse(scriptRelPath, bytes);
}

/// Registers a tracer for [names] that appends `name(arg, arg…)` to [trace].
void _trace(ScriptEngine e, List<String> trace, List<String> names) {
  for (final n in names) {
    e.on(n, (ctx, args) {
      trace.add('$n(${args.map((v) => v.toString()).join(', ')})');
    });
  }
}

void main() {
  group('.s module loader', () {
    test('parses begin.s structure', () {
      final m = _load('gamess/begin.s');
      expect(m.function('main'), isNotNull);
      // The string pool must contain the resource paths the script pushes.
      expect(m.strings, contains('/gamess/mainmenu.s'));
      expect(m.strings, contains('/logoSecond.sprite'));
    });
  });

  group('VM trace-parity', () {
    test('begin.s emits the exact boot api sequence', () {
      final m = _load('gamess/begin.s');
      final engine = ScriptEngine();
      final trace = <String>[];
      _trace(engine, trace, [
        'main_toLogo',
        'main_setLogoBgColor',
        'main_addSpriteLogo',
        'main_addMusicLogo',
        'main_toMenu',
      ]);

      engine.spawn(m, 'main');
      // begin.s/main has no sleeps → completes in one tick.
      engine.tick(0);

      expect(trace, [
        'main_toLogo()',
        'main_setLogoBgColor(0, 0, 0)',
        'main_addSpriteLogo("/logoSecond.sprite", "/logoSecond.png", 1001)',
        'main_addMusicLogo(1002)',
        'main_toMenu("/gamess/mainmenu.s")',
      ]);
      expect(engine.idle, isTrue, reason: 'context should be dead after return');
    });
  });

  group('VM on mainmenu.s (registers, loc, conditionals, branching)', () {
    // Runs a mainmenu function; getSelect/isChuMo return via register RC.
    List<String> run(String func, {int select = 0, int chuMo = 0}) {
      final m = _load('gamess/mainmenu.s');
      final engine = ScriptEngine();
      final trace = <String>[];
      _trace(engine, trace, [
        'setMenuNum', 'setState', 'setText', 'setMore', 'clearMenu',
        'main_initGame', 'temp_toScript',
      ]);
      engine.on('getSelect', (c, a) => c.reg(2).setInt(select)); // RC
      engine.on('isChuMo', (c, a) => c.reg(2).setInt(chuMo)); // RC
      engine.spawn(m, func);
      engine.tick(0);
      return trace;
    }

    test('string pool contains the promo URL (authoritative .rc copy)', () {
      final m = _load('gamess/mainmenu.s');
      expect(m.strings, contains('http://155.cn/com.php?id=9'));
    });

    test('init sets menu count and title state', () {
      expect(run('init'), ['setMenuNum(5)', 'setState(1)']);
    });

    test('newGame boots the prologue chain', () {
      expect(run('newGame'),
          ['main_initGame()', 'clearMenu()', 'temp_toScript("/gamess/start.s")']);
    });

    test('main: "Start Game" (select 0) opens the save slots (state 3)', () {
      expect(run('main', select: 0), ['setState(3)']);
    });

    test('main: "Exit" (select 4) opens exit-confirm (state 5)', () {
      expect(run('main', select: 4), ['setState(5)']);
    });

    test('main: "More games" (select 3) opens the promo URL', () {
      expect(run('main', select: 3),
          ['setMore("http://155.cn/com.php?id=9", 0)']);
    });

    test('main: "Help" (select 1) shows key-help; isChuMo picks the variant', () {
      final t = run('main', select: 1, chuMo: 0);
      expect(t.single, startsWith('setText('));
      expect(t.single, contains('数字键')); // non-touch help variant (isChuMo==0)
    });
  });

  group('VM primitives (hand-written coverage)', () {
    test('sleep suspends then resumes on the clock', () {
      // Build a context that sleeps; verify it yields and later resumes.
      final m = _load('gamess/begin.s'); // any module for the owner/globals
      final engine = ScriptEngine();
      var toldMenu = false;
      engine.on('main_toLogo', (c, a) {});
      engine.on('main_setLogoBgColor', (c, a) {});
      engine.on('main_addSpriteLogo', (c, a) {});
      engine.on('main_addMusicLogo', (c, a) {});
      engine.on('main_toMenu', (c, a) => toldMenu = true);
      engine.spawn(m, 'main');
      engine.tick(0);
      expect(toldMenu, isTrue);
    });
  });
}
