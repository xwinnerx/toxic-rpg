import 'dart:typed_data';

/// Sequential byte reader for the game's custom formats.
///
/// Endianness is PER-FIELD, not per-file (see FORMATS.md): container magic is
/// big-endian, numeric payload fields are little-endian. This reader exposes
/// both so callers pick the right one at each field.
class BinaryReader {
  final ByteData _d;
  int _pos = 0;

  BinaryReader(Uint8List bytes) : _d = ByteData.sublistView(bytes);

  int get position => _pos;
  int get length => _d.lengthInBytes;
  bool get atEnd => _pos >= _d.lengthInBytes;

  int u8() => _d.getUint8(_pos++);

  /// Big-endian unsigned 16-bit.
  int u16be() {
    final v = _d.getUint16(_pos, Endian.big);
    _pos += 2;
    return v;
  }

  /// Little-endian unsigned 16-bit (default for BLAY/BSET/BOBJ/BEVE payloads).
  int u16le() {
    final v = _d.getUint16(_pos, Endian.little);
    _pos += 2;
    return v;
  }

  /// Big-endian SIGNED 16-bit — SPRX shorts (offsets can be negative).
  int i16be() {
    final v = _d.getInt16(_pos, Endian.big);
    _pos += 2;
    return v;
  }

  /// Big-endian signed 32-bit — used for the 4-byte ASCII container magic.
  int i32be() {
    final v = _d.getInt32(_pos, Endian.big);
    _pos += 4;
    return v;
  }

  /// Little-endian signed 32-bit.
  int i32le() {
    final v = _d.getInt32(_pos, Endian.little);
    _pos += 4;
    return v;
  }

  /// Length-prefixed UTF-16LE string: 1 byte char-count, then N little-endian
  /// 16-bit code units. Matches EveDump.java's str().
  String lenPrefixedUtf16le() {
    final n = u8();
    final buf = StringBuffer();
    for (var i = 0; i < n; i++) {
      buf.writeCharCode(u16le());
    }
    return buf.toString();
  }
}

/// Decode a whole UTF-16LE byte buffer (the `.ini` map descriptors), skipping a
/// leading BOM if present.
String decodeUtf16le(Uint8List bytes) {
  var start = 0;
  if (bytes.length >= 2 && bytes[0] == 0xFF && bytes[1] == 0xFE) start = 2;
  final d = ByteData.sublistView(bytes);
  final buf = StringBuffer();
  for (var i = start; i + 1 < bytes.length; i += 2) {
    buf.writeCharCode(d.getUint16(i, Endian.little));
  }
  return buf.toString();
}
