import 'dart:typed_data';
import 'binary_reader.dart';

/// One placed object/decoration from a `.obj` file.
class MapObject {
  final int type;
  final int sub;
  final int x;
  final int y;
  final String param; // e.g. "/map/shu.sprite,/map/shu.png"
  final int id;
  const MapObject(this.type, this.sub, this.x, this.y, this.param, this.id);
}

/// Map object/decoration placements (`.obj`, magic 'BOBJ'). See FORMATS.md.
/// All numeric fields little-endian; magic big-endian.
class Bobj {
  static const int magicBOBJ = 0x424F424A; // 'B','O','B','J'
  final List<MapObject> objects;
  Bobj(this.objects);

  factory Bobj.parse(Uint8List bytes) {
    final r = BinaryReader(bytes);
    final magic = r.i32be();
    if (magic != magicBOBJ) {
      throw FormatException('Not BOBJ: magic 0x${magic.toRadixString(16)}');
    }
    r.u8(); // version/unused
    final count = r.u16le();
    final objects = <MapObject>[];
    for (var i = 0; i < count; i++) {
      final type = r.u8();
      final sub = r.u8();
      final x = r.u16le();
      final y = r.u16le();
      final param = r.lenPrefixedUtf16le();
      final id = r.i32le();
      objects.add(MapObject(type, sub, x, y, param, id));
    }
    return Bobj(objects);
  }
}
