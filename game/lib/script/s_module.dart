import 'dart:convert';
import 'dart:typed_data';

/// One function in a compiled `.s` script module.
///
/// [blocks] is indexed by statement number (the PC); each block is the raw
/// bytecode for exactly one statement (opcode + operands, big-endian u16s).
class SFunction {
  final String name;
  final int frame; // local-slot count for this function's call frame
  final List<Uint8List> blocks;
  const SFunction(this.name, this.frame, this.blocks);
  int get stmtCount => blocks.length;
}

/// A parsed compiled script module (`.s`). Layout transcribed byte-for-byte
/// from the reference decoder `reverse/tools/RcDump.java` (`parseS`), which in
/// turn was reversed from `m.java`. Header ints are big-endian; strings are
/// Java modified-UTF8 (u16 length + bytes).
class SModule {
  final String path;
  final List<String> imports;
  final List<String> varNames;
  final List<int> varValues;
  final int stackSize;
  final List<String> poolB;
  final List<String> strings;
  final List<SFunction> functions;
  final Map<String, SFunction> _byName;

  SModule({
    required this.path,
    required this.imports,
    required this.varNames,
    required this.varValues,
    required this.stackSize,
    required this.poolB,
    required this.strings,
    required this.functions,
  }) : _byName = {for (final f in functions) f.name: f};

  SFunction? function(String name) => _byName[name];

  factory SModule.parse(String path, Uint8List bytes) {
    final r = _Reader(bytes);

    final imports = r.utfList(r.i32());

    final nVars = r.i32();
    final varNames = <String>[];
    final varValues = <int>[];
    for (var i = 0; i < nVars; i++) {
      varNames.add(r.utf());
      varValues.add(r.i32());
    }

    final stackSize = r.i32();
    final poolB = r.utfList(r.i32());
    final strings = r.utfList(r.i32());

    final nFuncs = r.i32();
    final functions = <SFunction>[];
    for (var i = 0; i < nFuncs; i++) {
      final name = r.utf();
      final frame = r.i32();
      final blockCount = r.i32();
      final blocks = <Uint8List>[];
      for (var j = 0; j < blockCount; j++) {
        blocks.add(r.bytes(r.i32()));
      }
      functions.add(SFunction(name, frame, blocks));
    }

    if (!r.atEnd) {
      throw FormatException('$path: ${r.remaining} trailing bytes after parse');
    }
    return SModule(
      path: path,
      imports: imports,
      varNames: varNames,
      varValues: varValues,
      stackSize: stackSize,
      poolB: poolB,
      strings: strings,
      functions: functions,
    );
  }
}

/// Big-endian reader mirroring java.io.DataInputStream (readInt / readUTF).
class _Reader {
  final ByteData _d;
  final Uint8List _bytes;
  int _p = 0;
  _Reader(this._bytes) : _d = ByteData.sublistView(_bytes);

  bool get atEnd => _p >= _bytes.length;
  int get remaining => _bytes.length - _p;

  int i32() {
    final v = _d.getInt32(_p, Endian.big);
    _p += 4;
    return v;
  }

  String utf() {
    final len = _d.getUint16(_p, Endian.big); // readUTF: u16 length
    _p += 2;
    final str = utf8.decode(_bytes.sublist(_p, _p + len), allowMalformed: true);
    _p += len;
    return str;
  }

  List<String> utfList(int n) => [for (var i = 0; i < n; i++) utf()];

  Uint8List bytes(int len) {
    final out = Uint8List.sublistView(_bytes, _p, _p + len);
    _p += len;
    return out;
  }
}
