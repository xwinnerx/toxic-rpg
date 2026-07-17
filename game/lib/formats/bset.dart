import 'dart:typed_data';
import 'binary_reader.dart';

/// One tile's attribute record inside a [Bset].
class BsetTile {
  final int a, b, c, d, e; // 5 raw attribute bytes (collision/offset metadata)
  final List<int> subs; // optional sub-entries (i32 LE), empty if none
  const BsetTile(this.a, this.b, this.c, this.d, this.e, this.subs);
}

/// A tileset definition (`.set`, magic 'BSET'), paired with a `.set.png` sheet.
/// See FORMATS.md. `cols * rows == tiles.length` (verified across all 8 files).
class Bset {
  static const int magicBSET = 0x42534554; // 'B','S','E','T'

  final int tileW;
  final int tileH;
  final int cols; // tiles per row in the sheet
  final int rows;
  final List<BsetTile> tiles;

  Bset({
    required this.tileW,
    required this.tileH,
    required this.cols,
    required this.rows,
    required this.tiles,
  });

  /// Source rect of tile [n] in the `.set.png` sheet.
  int srcX(int n) => (n % cols) * tileW;
  int srcY(int n) => (n ~/ cols) * tileH;

  factory Bset.parse(Uint8List bytes) {
    final r = BinaryReader(bytes);
    final magic = r.i32be();
    if (magic != magicBSET) {
      throw FormatException(
          'Not a BSET tileset: magic 0x${magic.toRadixString(16)}');
    }
    final version = r.u8();
    if (version != 1) {
      throw FormatException('Unsupported BSET version $version (expected 1)');
    }
    final tileW = r.u16le();
    final tileH = r.u16le();
    final cols = r.u16le();
    final rows = r.u16le();
    final tileCount = r.i32le();
    final tiles = <BsetTile>[];
    for (var i = 0; i < tileCount; i++) {
      final a = r.u8(), b = r.u8(), c = r.u8(), d = r.u8(), e = r.u8();
      final subCount = r.u8();
      final subs = <int>[];
      for (var j = 0; j < subCount; j++) {
        subs.add(r.i32le());
      }
      tiles.add(BsetTile(a, b, c, d, e, subs));
    }
    return Bset(
        tileW: tileW, tileH: tileH, cols: cols, rows: rows, tiles: tiles);
  }
}
