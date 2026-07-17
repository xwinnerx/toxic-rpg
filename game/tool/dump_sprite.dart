import 'dart:io';

import 'package:toxic_rpg/formats/sprite.dart';

void main(List<String> args) {
  final path = args.isNotEmpty ? args[0] : '../heroes-of-warcraft-dota/start.sprite';
  final s = SpriteSheet.parse(File(path).readAsBytesSync());
  print('modules=${s.modules.length} frames=${s.frames.length} anims=${s.anims.length}');

  // Transform histogram across all frames (4-7 = rotations renderSpriteFrame
  // doesn't handle → likely the "broken" gaps).
  final tHist = <int, int>{};
  for (final f in s.frames) {
    for (final p in f.parts) {
      tHist[p.transform] = (tHist[p.transform] ?? 0) + 1;
    }
  }
  print('transform histogram: $tHist');

  for (final fi in [0, 1]) {
    final f = s.frames[fi];
    print('--- frame $fi box=${f.box} parts=${f.parts.length} ---');
    for (final p in f.parts) {
      final m = p.module >= 0 && p.module < s.modules.length ? s.modules[p.module] : null;
      final flag = p.transform > 3 ? '  <-- ROTATE(${p.transform})' : '';
      print('  mod=${p.module} dx=${p.dx} dy=${p.dy} t=${p.transform} '
          'src=${m == null ? "BAD" : "${m.x},${m.y} ${m.w}x${m.h}"}$flag');
    }
  }
}
