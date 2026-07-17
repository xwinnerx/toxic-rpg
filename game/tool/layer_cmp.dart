import 'dart:io';
import 'package:toxic_rpg/formats/blay.dart';
void main() {
  for (final n in [0, 1]) {
    final raw = File('../heroes-of-warcraft-dota/map/wcww/wcww_layer_$n.lay').readAsBytesSync();
    final l = BlayLayer.parse(raw);
    var filled = 0, flagged = 0;
    for (final c in l.cells) {
      if (BlayLayer.tileIndex(c) >= 0) filled++;
      if (BlayLayer.flags(c) != 0) flagged++;
    }
    print('layer $n: ${l.cols}x${l.rows} cells=${l.cells.length} nonEmpty=$filled flipped=$flagged');
  }
}
