import 'dart:typed_data';
import 'binary_reader.dart';

/// One event trigger from a `.eve` file: a tile-anchored hook launching a script.
class MapEvent {
  final int id;
  final int tileX;
  final int tileY;
  final String scriptPath; // e.g. "/dyrd-xszd.s"
  const MapEvent(this.id, this.tileX, this.tileY, this.scriptPath);
}

/// Map event triggers (`.eve`, magic 'BEVE'). See FORMATS.md.
/// All numeric fields little-endian; magic big-endian.
class Beve {
  static const int magicBEVE = 0x42455645; // 'B','E','V','E'
  final List<MapEvent> events;
  Beve(this.events);

  factory Beve.parse(Uint8List bytes) {
    final r = BinaryReader(bytes);
    final magic = r.i32be();
    if (magic != magicBEVE) {
      throw FormatException('Not BEVE: magic 0x${magic.toRadixString(16)}');
    }
    r.u8(); // version/unused
    final count = r.u16le();
    final events = <MapEvent>[];
    for (var i = 0; i < count; i++) {
      final id = r.u16le();
      final tileX = r.u16le();
      final tileY = r.u16le();
      final scriptPath = r.lenPrefixedUtf16le();
      events.add(MapEvent(id, tileX, tileY, scriptPath));
    }
    return Beve(events);
  }
}
