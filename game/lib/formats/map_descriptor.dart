import 'dart:typed_data';
import 'binary_reader.dart';

/// A map's `.ini` descriptor (UTF-16LE key=value), e.g. `dyrd.ini`:
///   NAME=dyrd · SIZE=70,80 · TILESET=/rysd.set
///   LAYER=/dyrd_layer_0.lay,/dyrd_layer_1.lay · EVENT=... · OBJECT=...
///
/// TILESET indices in BLAY cells index into [tilesets] in list order.
class MapDescriptor {
  final String name;
  final int cols;
  final int rows;
  final List<String> tilesets; // e.g. ['/rysd.set']
  final List<String> layers; // e.g. ['/dyrd_layer_0.lay', '/dyrd_layer_1.lay']
  final String? event;
  final String? object;

  MapDescriptor({
    required this.name,
    required this.cols,
    required this.rows,
    required this.tilesets,
    required this.layers,
    this.event,
    this.object,
  });

  factory MapDescriptor.parse(Uint8List iniBytes) {
    final text = decodeUtf16le(iniBytes);
    final kv = <String, String>{};
    for (final rawLine in text.split(RegExp(r'[\r\n]+'))) {
      final line = rawLine.trim();
      if (line.isEmpty) continue;
      final eq = line.indexOf('=');
      if (eq < 0) continue;
      kv[line.substring(0, eq).trim()] = line.substring(eq + 1).trim();
    }

    List<String> list(String key) => (kv[key] ?? '')
        .split(',')
        .map((s) => s.trim())
        .where((s) => s.isNotEmpty)
        .toList();

    final size = list('SIZE');
    return MapDescriptor(
      name: kv['NAME'] ?? '',
      cols: size.isNotEmpty ? int.parse(size[0]) : 0,
      rows: size.length > 1 ? int.parse(size[1]) : 0,
      tilesets: list('TILESET'),
      layers: list('LAYER'),
      event: kv['EVENT'],
      object: kv['OBJECT'],
    );
  }
}
