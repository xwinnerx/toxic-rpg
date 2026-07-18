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
  // 4 shorts (top, bottom, left, right) = (minY, maxY, minX, maxX) — NOT
  // x,y,w,h. ac.java:337-359: i()/j() add the y-pos to box[0]/box[1] and
  // n()=box[1]-box[0] is the height; k()/l() add the x-pos to box[2]/box[3]
  // and m()=box[3]-box[2] is the width. Use [height]/[width] — never index
  // the raw shorts at call sites.
  final List<int> box;

  /// `ac.n()` — the frame's bbox height (bottom − top).
  int get height => box[1] - box[0];

  /// `ac.m()` — the frame's bbox width (right − left).
  int get width => box[3] - box[2];
  final List<int> g; // [n7, n8, n9] group counts
  final List<SpritePart> parts; // group 1 (drawable placements)

  /// Group 2 — the **collision rects** `[x, y, w, h]`, frame-local.
  ///
  /// NOT auxiliary data: `ac.a()` (ac.java:302-312) reads the FIRST of these as
  /// the frame's hit volume, and `ac.a(ac)` (ac.java:407-414) AABB-tests two
  /// sprites' current rects offset by their positions. A zero w or h means "no
  /// volume this frame" and the test returns false — that is how an idle frame
  /// simply cannot hit. 52 of the 106 sprites carry these, across 758 frames.
  final List<List<int>> rects;

  const SpriteFrame(this.box, this.g, this.parts, this.rects);

  /// `ac.a()` — the frame's hit volume, or null when it has none.
  List<int>? get rect0 => rects.isEmpty ? null : rects[0];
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
      // Group 2 — the collision rects. KEEP THEM: they are the hit volumes
      // (ac.a()/ac.a(ac)); discarding them makes every attack a no-op.
      final rects = <List<int>>[
        for (var j = 0; j < n8; j++)
          [r.i16be(), r.i16be(), r.i16be(), r.i16be()]
      ];
      // Group 3 — 2 shorts per entry. No shipped sprite uses it (measured:
      // 0 of 106), but it must still be consumed to stay aligned.
      for (var j = 0; j < n9 * 2; j++) {
        r.i16be();
      }
      frames.add(SpriteFrame(box, [n7, n8, n9], parts, rects));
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
