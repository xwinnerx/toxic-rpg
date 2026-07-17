import 'dart:convert';
import 'dart:typed_data';

import 'flags.dart';

/// Versioned save codec (foundation contract #5).
///
/// The original save is one sequential BIG-ENDIAN field-ordered blob in RMS
/// record #1 (aq.java: u8 / u16 / i32 / modified-UTF8), with NO version tag —
/// so it can never evolve. We keep the same primitive widths but prepend a
/// [version] int, because read order must match write order field-for-field and
/// a versioned envelope is the only safe way to change the layout later.
///
/// The FULL game-state field order (player stats, world objects, inventory) is a
/// mechanical transcription of f.f/f.d/f.e/f.b/f.r/f.g — deferred to M2 when
/// save/load is actually built. This file provides the primitives + envelope +
/// the flag-array serialization the menu/continue flow needs first.
const int kSaveVersion = 1;

/// Big-endian writer mirroring java.io.DataOutputStream (aq.java write side).
class SaveWriter {
  final BytesBuilder _b = BytesBuilder();

  void u8(int v) => _b.addByte(v & 0xFF);
  void u16(int v) => _b.add([(v >> 8) & 0xFF, v & 0xFF]);
  void i32(int v) =>
      _b.add([(v >> 24) & 0xFF, (v >> 16) & 0xFF, (v >> 8) & 0xFF, v & 0xFF]);
  void boolean(bool v) => u8(v ? 1 : 0);

  /// modified-UTF8 string: u16 byte length + bytes (ASCII/BMP == standard UTF-8).
  void utf(String s) {
    final bytes = utf8.encode(s);
    u16(bytes.length);
    _b.add(bytes);
  }

  void int16List(Int16List a) {
    u16(a.length);
    for (final v in a) {
      u16(v & 0xFFFF);
    }
  }

  Uint8List takeBytes() => _b.takeBytes();
}

/// Big-endian reader mirroring java.io.DataInputStream (aq.java read side).
class SaveReader {
  final ByteData _d;
  final Uint8List _bytes;
  int _p = 0;
  SaveReader(this._bytes) : _d = ByteData.sublistView(_bytes);

  int u8() => _d.getUint8(_p++);
  int u16() {
    final v = _d.getUint16(_p, Endian.big);
    _p += 2;
    return v;
  }

  int i32() {
    final v = _d.getInt32(_p, Endian.big);
    _p += 4;
    return v;
  }

  bool boolean() => u8() != 0;

  String utf() {
    final len = u16();
    final s = utf8.decode(_bytes.sublist(_p, _p + len), allowMalformed: true);
    _p += len;
    return s;
  }

  Int16List int16List() {
    final n = u16();
    final out = Int16List(n);
    for (var i = 0; i < n; i++) {
      out[i] = _d.getInt16(_p, Endian.big);
      _p += 2;
    }
    return out;
  }
}

/// Serialize the persistent SaveLabel milestones (the `rmsN` meta tier holds
/// these + slot labels + gold). Round-trippable; extend for the full struct in M2.
Uint8List writeSaveLabels(Flags flags) {
  final w = SaveWriter()..i32(kSaveVersion);
  w.int16List(flags.saveLabel);
  return w.takeBytes();
}

void readSaveLabels(Uint8List bytes, Flags into) {
  final r = SaveReader(bytes);
  final version = r.i32();
  if (version != kSaveVersion) {
    throw StateError('unsupported save version $version');
  }
  final restored = r.int16List();
  for (var i = 0; i < restored.length && i < into.saveLabel.length; i++) {
    into.saveLabel[i] = restored[i];
  }
}
