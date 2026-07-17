import 'dart:typed_data';

import 'binary_reader.dart';

/// A sub-rectangle of the paired `.png` sheet (a "module").
class SpriteModule {
  final int x, y, w, h;
  const SpriteModule(this.x, this.y, this.w, this.h);
}

/// One placement of a module inside a frame: module index + signed offset +
/// one of the 8 MIDP drawRegion transforms.
class SpritePart {
  final int module, dx, dy, transform;
  const SpritePart(this.module, this.dx, this.dy, this.transform);
}

/// A composed frame: a bounding box + the module placements that draw it.
/// (The original also carries two secondary groups — collision/aux rects — which
/// we consume but don't yet need for rendering; [g] keeps their counts.)
class SpriteFrame {
  final List<int> box; // 4 shorts (x, y, w, h)
  final List<int> g; // [n7, n8, n9] group counts
  final List<SpritePart> parts; // group 1 (drawable placements)
  const SpriteFrame(this.box, this.g, this.parts);
}

/// An animation: an ordered list of frame indices. When [type]==1 each entry is
/// (frameIndex, duration); otherwise just a frame index.
class SpriteAnim {
  final int type, param;
  final List<int> refs; // flat: type==1 → [frame,dur,frame,dur,…], else [frame,…]
  const SpriteAnim(this.type, this.param, this.refs);
}

/// A parsed sprite sheet (`.sprite`, magic 'SPRX', version 34). Transcribed from
/// `ac.java` — BIG-ENDIAN (java DataInputStream). Pairs 1:1 with an indexed `.png`.
/// Validated against all 106 files by `reverse/tools/Export.java`.
class SpriteSheet {
  static const int magicSPRX = 0x53505258; // 'S','P','R','X'

  final int flags;
  final List<SpriteModule> modules;
  final List<SpriteFrame> frames;
  final List<SpriteAnim> anims;

  SpriteSheet(this.flags, this.modules, this.frames, this.anims);

  factory SpriteSheet.parse(Uint8List bytes) {
    final r = BinaryReader(bytes);
    if (r.i32be() != magicSPRX) {
      throw const FormatException('not a SPRX sprite');
    }
    final version = r.u8();
    if (version != 34) {
      throw FormatException('unsupported SPRX version $version (expected 34)');
    }
    final flags = r.u8();
    if (flags & 1 != 1) throw const FormatException('SPRX flags bit0 unset');
    final noModules = flags & 2 != 0;

    final moduleCount = r.i32be();
    final modules = <SpriteModule>[];
    if (!noModules) {
      for (var i = 0; i < moduleCount; i++) {
        modules.add(SpriteModule(r.i16be(), r.i16be(), r.i16be(), r.i16be()));
      }
    }

    final frameCount = r.i32be();
    final frames = <SpriteFrame>[];
    for (var i = 0; i < frameCount; i++) {
      final n7 = r.i32be(), n8 = r.i32be(), n9 = r.i32be();
      final box = [r.i16be(), r.i16be(), r.i16be(), r.i16be()];
      final parts = <SpritePart>[];
      for (var j = 0; j < n7; j++) {
        parts.add(SpritePart(r.i16be(), r.i16be(), r.i16be(), r.i16be()));
      }
      for (var j = 0; j < n8 * 4; j++) {
        r.i16be(); // group 2 (aux)
      }
      for (var j = 0; j < n9 * 2; j++) {
        r.i16be(); // group 3 (aux)
      }
      frames.add(SpriteFrame(box, [n7, n8, n9], parts));
    }

    final animCount = r.i32be();
    final anims = <SpriteAnim>[];
    for (var i = 0; i < animCount; i++) {
      final n10 = r.i32be();
      final type = r.u8();
      final param = r.i32be();
      final refs = <int>[];
      final per = type == 1 ? 2 : 1;
      for (var j = 0; j < n10 * per; j++) {
        refs.add(r.i16be());
      }
      anims.add(SpriteAnim(type, param, refs));
    }

    return SpriteSheet(flags, modules, frames, anims);
  }
}
