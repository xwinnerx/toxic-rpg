import 'dart:math' as math;
import 'dart:ui' as ui;

import '../formats/sprite.dart';

/// True when a MIDP drawRegion transform code rotates by 90°/270° (dest is h×w,
/// not w×h): TRANS_ROT90(5), TRANS_ROT270(6), TRANS_MIRROR_ROT90(7),
/// TRANS_MIRROR_ROT270(4).
bool _swapsWH(int t) => t >= 4;

/// Plays a sprite's animations exactly like the engine's `ac` class: each anim
/// is a list of SPRX frame refs; `type == 1` anims are **timed** (per-frame
/// durations), `type == 0` anims advance **one frame per logical tick**. Anims
/// **loop** (as `ac` does), so idle illustrations keep animating (e.g. birds);
/// [isLastFrame] still fires each cycle so callers can sequence on it (page
/// turns). Driven by the fixed step (PLAN.md F2-S4), never wall-clock.
/// `t.a(int×8)` — the engine's AABB overlap (t.java:383-388).
///
/// Note it is **inclusive** on both edges (`<=`), so boxes that merely touch
/// count as a hit, and a zero width or height short-circuits to false. Port it
/// literally: tightening it to `<` would silently change every hit.
bool aabbOverlap(int ax, int ay, int aw, int ah, int bx, int by, int bw, int bh) {
  if (aw == 0 || ah == 0 || bw == 0 || bh == 0) return false;
  return ax <= bx + bw && bx <= ax + aw && ay <= by + bh && by <= ay + ah;
}

/// `ac.a(ac)` (ac.java:407-414) — do two sprites' CURRENT frames collide, given
/// each one's world position? The volumes are each frame's first group-2 rect.
bool spritesCollide(SpriteSheet sa, int frameA, int ax, int ay, SpriteSheet sb,
    int frameB, int bx, int by) {
  final ra = sa.frames[frameA].rect0;
  final rb = sb.frames[frameB].rect0;
  if (ra == null || rb == null) return false;
  return aabbOverlap(
      ax + ra[0], ay + ra[1], ra[2], ra[3], bx + rb[0], by + rb[1], rb[2], rb[3]);
}

class AnimPlayer {
  final SpriteSheet sheet;
  int anim;
  int frame = 0;
  double _accMs = 0;
  bool _first = true;

  AnimPlayer(this.sheet, {this.anim = 0});

  SpriteAnim get _a => sheet.anims[anim];
  bool get _timed => _a.type == 1; // ac.d(): a[e][2] == 1
  int get frameCount => _timed ? _a.refs.length ~/ 2 : _a.refs.length; // ac.g()
  int get _frameDurMs => _timed ? _a.refs[frame * 2 + 1] : 0; // ac.h()

  /// The SPRX frame index currently shown (ac.f()).
  int get spriteFrame => _timed ? _a.refs[frame * 2] : _a.refs[frame];

  /// True once the anim is on its final frame (ac.b()).
  bool get isLastFrame => frame >= frameCount - 1;
  int get animIndex => anim; // ac.c()
  int get animCount => sheet.anims.length; // ac.d()

  /// Switch to anim [i], resetting to its first frame (ac.a(int)).
  void setAnim(int i) {
    if (i == anim) return;
    anim = i.clamp(0, sheet.anims.length - 1);
    frame = 0;
    _accMs = 0;
    _first = true;
    _endLatch = false; // ac.a(int): e:Z / f:Z cleared
    _sfLatch = false;
  }

  /// Jump to a specific frame without resetting the anim (ac.b(int)); used to
  /// FREEZE a finished cartoon on its last pose (al.e() state 10 → c.b(g()-1)).
  void setFrame(int f) => frame = f.clamp(0, frameCount - 1);
  void holdLastFrame() => setFrame(frameCount - 1);

  // ac.c():Z — the "one full playthrough completed" latch, read once per frame
  // by the cartoon state machine (al.e() state 10). The engine bakes a repeat
  // count `a:B` that is ALWAYS 1 (ac() ctor: `iconst_1`), so this fires on the
  // tick the anim wraps back to frame 0 having shown its last frame — no
  // multi-loop accumulation to model.
  bool _endLatch = false; // ac e:Z
  bool _sfLatch = false; // ac f:Z — single-frame anims toggle instead of wrap

  /// `ac.c()` — true exactly once per completed frame cycle. Has side effects
  /// (the latches), so call it at most once per step, only while sequencing a
  /// cartoon on it.
  bool loopComplete() {
    if (frameCount == 1) {
      // g()==1: no wrap ever happens, so alternate ticks stand in for a cycle.
      if (_sfLatch) {
        _endLatch = true;
        _sfLatch = false;
      } else {
        _sfLatch = true;
      }
    } else if (frame >= frameCount - 1) {
      _endLatch = true;
    }
    if (_endLatch && frame == 0) {
      _endLatch = false;
      return true; // b:B decrements 1→0, resets to a:B(=1): one cycle done
    }
    return false;
  }

  /// Advance by one logical step of [stepMs] (the engine's ~80 ms frame). Anims
  /// loop; a timed anim dwells on its last frame for that frame's duration, so a
  /// caller checking [isLastFrame] each step still catches the cycle end.
  void step(double stepMs) {
    if (frameCount <= 1) return;
    if (_timed) {
      _accMs += stepMs;
      if (_accMs >= _frameDurMs) {
        _accMs = 0;
        frame = (frame + 1) % frameCount;
      }
    } else if (_first) {
      _first = false; // ac's `g` guard: show frame 0 one tick first
    } else {
      frame = (frame + 1) % frameCount;
    }
  }
}

/// The pixel bounds a frame's parts occupy, relative to the frame origin (0,0)
/// used by [renderSpriteFrame]. Empty frames return [ui.Rect.zero]. Use its
/// center to place an illustration precisely (the SPRX box field is unreliable
/// for this — parts carry the real offsets).
ui.Rect spriteFrameBounds(SpriteSheet sheet, int frameIndex) {
  if (frameIndex < 0 || frameIndex >= sheet.frames.length) return ui.Rect.zero;
  var minX = double.infinity, minY = double.infinity;
  var maxX = -double.infinity, maxY = -double.infinity;
  var any = false;
  for (final part in sheet.frames[frameIndex].parts) {
    if (part.module < 0 || part.module >= sheet.modules.length) continue;
    final m = sheet.modules[part.module];
    // Rotated parts occupy h×w at (dx,dy); others w×h.
    final w = (_swapsWH(part.transform) ? m.h : m.w).toDouble();
    final h = (_swapsWH(part.transform) ? m.w : m.h).toDouble();
    final l = part.dx.toDouble(), t = part.dy.toDouble();
    if (l < minX) minX = l;
    if (t < minY) minY = t;
    if (l + w > maxX) maxX = l + w;
    if (t + h > maxY) maxY = t + h;
    any = true;
  }
  return any ? ui.Rect.fromLTRB(minX, minY, maxX, maxY) : ui.Rect.zero;
}

/// Renders one SPRX frame to [canvas], with the frame origin at (ox, oy).
///
/// Each part is a module sub-rect of [png] drawn at the part's signed offset
/// under one of the **8 MIDP `drawRegion` transforms** (plan F2-S3). The part's
/// (dx,dy) is the top-left of the transformed region; rotations (4-7) swap the
/// dest to h×w. Codes: 0 NONE · 1 MIRROR_ROT180(flipV) · 2 MIRROR(flipH) ·
/// 3 ROT180 · 4 MIRROR_ROT270 · 5 ROT90 · 6 ROT270 · 7 MIRROR_ROT90.
void renderSpriteFrame(
  ui.Canvas canvas,
  SpriteSheet sheet,
  ui.Image png,
  int frameIndex,
  double ox,
  double oy,
  ui.Paint paint,
) {
  if (frameIndex < 0 || frameIndex >= sheet.frames.length) return;
  for (final part in sheet.frames[frameIndex].parts) {
    if (part.module < 0 || part.module >= sheet.modules.length) continue;
    final m = sheet.modules[part.module];
    final src = ui.Rect.fromLTWH(
        m.x.toDouble(), m.y.toDouble(), m.w.toDouble(), m.h.toDouble());
    final w = m.w.toDouble(), h = m.h.toDouble();
    final dx = ox + part.dx, dy = oy + part.dy;
    final unit = ui.Rect.fromLTWH(0, 0, w, h); // draw here after the matrix

    if (part.transform == 0) {
      canvas.drawImageRect(png, src, ui.Rect.fromLTWH(dx, dy, w, h), paint);
      continue;
    }
    canvas.save();
    switch (part.transform) {
      case 1: // MIRROR_ROT180 = flip vertical
        canvas.translate(dx, dy + h);
        canvas.scale(1, -1);
        break;
      case 2: // MIRROR = flip horizontal
        canvas.translate(dx + w, dy);
        canvas.scale(-1, 1);
        break;
      case 3: // ROT180
        canvas.translate(dx + w, dy + h);
        canvas.scale(-1, -1);
        break;
      case 5: // ROT90 clockwise → dest h×w
        canvas.translate(dx + h, dy);
        canvas.rotate(math.pi / 2);
        break;
      case 6: // ROT270 (90° counter-clockwise) → dest h×w
        canvas.translate(dx, dy + w);
        canvas.rotate(-math.pi / 2);
        break;
      case 7: // MIRROR_ROT90 → dest h×w
        canvas.translate(dx + h, dy);
        canvas.rotate(math.pi / 2);
        canvas.translate(w, 0);
        canvas.scale(-1, 1);
        break;
      case 4: // MIRROR_ROT270 → dest h×w
        canvas.translate(dx, dy + w);
        canvas.rotate(-math.pi / 2);
        canvas.translate(w, 0);
        canvas.scale(-1, 1);
        break;
    }
    canvas.drawImageRect(png, src, unit, paint);
    canvas.restore();
  }
}
