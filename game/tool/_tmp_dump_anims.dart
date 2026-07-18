import 'dart:io';
import 'package:toxic_rpg/formats/sprite.dart';
void main(List<String> args) {
  final s = SpriteSheet.parse(File(args[0]).readAsBytesSync());
  print('modules=${s.modules.length} frames=${s.frames.length} anims=${s.anims.length}');
  for (var i = 0; i < s.anims.length; i++) {
    final a = s.anims[i];
    String body;
    if (a.type == 1) {
      final pairs = <String>[];
      for (var j = 0; j + 1 < a.refs.length; j += 2) {
        pairs.add('${a.refs[j]}x${a.refs[j+1]}');
      }
      body = pairs.join(' ');
    } else {
      body = a.refs.join(' ');
    }
    print('anim $i: type=${a.type} param=${a.param} n=${a.type==1?a.refs.length~/2:a.refs.length} [$body]');
  }
}
