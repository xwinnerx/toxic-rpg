import 'dart:typed_data';
import 'binary_reader.dart';

/// A single tilemap layer (`.lay`, magic 'BLAY'). See FORMATS.md.
///
/// Numeric fields are little-endian; the 4-byte magic is big-endian.
/// Each cell is a bit-packed 16-bit value; use [tileIndex]/[flags]/[tilesetIndex].
class BlayLayer {
  static const int magicBLAY = 0x424C4159; // 'B','L','A','Y'

  final int tileW;
  final int tileH;
  final int cols;
  final int rows;
  final Uint16List cells; // row-major: cell(x,y) = cells[y*cols + x]

  BlayLayer({
    required this.tileW,
    required this.tileH,
    required this.cols,
    required this.rows,
    required this.cells,
  });

  int cellAt(int x, int y) => cells[y * cols + x];

  /// Tile index within its tileset, or -1 for an empty cell.
  static int tileIndex(int cell) => (cell & 0x1FF) - 1;

  /// 3 flag bits (flip / collision).
  static int flags(int cell) => (cell >> 9) & 7;

  /// Which BSET tileset this cell uses, or -1 for empty.
  static int tilesetIndex(int cell) => ((cell >> 12) & 0xF) - 1;

  factory BlayLayer.parse(Uint8List bytes) {
    final r = BinaryReader(bytes);
    final magic = r.i32be();
    if (magic != magicBLAY) {
      throw FormatException(
          'Not a BLAY layer: magic 0x${magic.toRadixString(16)}');
    }
    final version = r.u8();
    if (version != 3) {
      throw FormatException('Unsupported BLAY version $version (expected 3)');
    }
    final tileW = r.u16le();
    final tileH = r.u16le();
    final cols = r.u16le();
    final rows = r.u16le();
    final count = cols * rows;
    final cells = Uint16List(count);
    for (var i = 0; i < count; i++) {
      cells[i] = r.u16le();
    }
    return BlayLayer(
        tileW: tileW, tileH: tileH, cols: cols, rows: rows, cells: cells);
  }
}
