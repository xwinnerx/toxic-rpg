import 'dart:math' as math;

import '../script/vm.dart';

/// Coordinate & camera model (foundation contract #2), transcribed from f.java.
///
/// Units: 1 tile = 16 px. Script/player-facing coords are TILES; rendering and
/// the camera work in PIXELS. A sprite's pixel anchor is the BOTTOM-CENTER of
/// its tile: `(tileX*16 + 8, (tileY+1)*16)` (f.java addNpc/setNpcSite/setEnemySite).
/// Fixed virtual viewport is 240×320 portrait (`af.b`/`af.c`).
const int kTile = 16;
const int kViewW = 240;
const int kViewH = 320;

int spriteAnchorX(int tileX) => tileX * kTile + kTile ~/ 2; // *16 + 8
int spriteAnchorY(int tileY) => (tileY + 1) * kTile; // (y+1)*16

/// What the camera can follow (`f.b`, an `x`). Declared here so `Camera` need
/// not depend on the actor layer.
abstract class CameraTarget {
  double get x;
  double get y;
}

/// `f.C` — the camera only ever has these two modes.
enum CamMode { grid, actor }

/// The scrolling camera, ported from `f.e()` (@470) + `s.a(int,int)`.
///
/// Position is the world pixel at the viewport's top-left (`s.c`/`s.d`).
/// **Everything is `int`**: the original uses shorts and tests arrival with
/// `==`. A float lerp never lands exactly, and a blocking `map_setMapView`
/// would then hang the script forever (nothing times it out).
///
/// There are TWO clamps and they are not interchangeable:
///   1. the TARGET against the script's `map_setCamera` rect (`f.e`);
///   2. the resulting ORIGIN against the MAP (`s.a(int,int)`).
class Camera {
  int x = 0, y = 0; // s.c / s.d — the origin

  /// `f.a/b/c/d` — the `map_setCamera` rect, in PIXELS.
  int minX = 0, minY = 0, maxX = kViewW, maxY = kViewH;

  /// `f.a` (byte) — px/frame. The static init sets **10**; no map resets it.
  int speed = 10;

  CamMode mode = CamMode.actor; // f.o() puts the camera in actor mode at load
  int gridX = 0, gridY = 0; // f.P / f.Q — TILES
  CameraTarget? target; // f.b
  ScriptContext? blocked; // f.a — the context suspended on arrival

  int mapPxW = 0, mapPxH = 0; // s.a / s.b
  int rainSlant = 0; // f.z — derived from the X step; used by weather later

  /// `map_setCamera` — args are TILE coords, stored as pixels.
  void setBoundsTiles(int x1, int y1, int x2, int y2) =>
      setBoundsPx(x1 * kTile, y1 * kTile, x2 * kTile, y2 * kTile);

  /// `map_setNowCamera` / `map_setOldCamera` write the same fields in raw px.
  void setBoundsPx(int a, int b, int c, int d) {
    minX = a;
    minY = b;
    maxX = c;
    maxY = d;
  }

  /// `s.a(int,int)` — CLAMP #2: the origin against the MAP (not the rect).
  void _setOrigin(int nx, int ny) {
    if (nx < 0) {
      x = 0;
    } else if (nx + kViewW > mapPxW) {
      x = math.max(0, mapPxW - kViewW);
    } else {
      x = nx;
    }
    if (ny < 0) {
      y = 0;
    } else if (ny + kViewH > mapPxH) {
      y = math.max(0, mapPxH - kViewH);
    } else {
      y = ny;
    }
  }

  /// CLAMP #1 — the target against the `setCamera` rect (`f.e` lines 483-486).
  int _clampTargetX(int t) => math.min(math.max(t, minX), maxX - kViewW);
  int _clampTargetY(int t) => math.min(math.max(t, minY), maxY - kViewH);

  /// `f.o()` — instant recenter on the player, actor mode. Map load only.
  void snapToPlayer(CameraTarget p) {
    mode = CamMode.actor;
    target = p;
    _setOrigin(_clampTargetX(p.x.round() - kViewW ~/ 2),
        _clampTargetY(p.y.round() - kViewH ~/ 2));
  }

  /// `map_setToView` — an INSTANT snap that clamps to the MAP, not to the rect
  /// (so the next [step] eases back inside the rect if it was outside).
  void snapToGrid(int gx, int gy) {
    gridX = gx;
    gridY = gy;
    mode = CamMode.grid;
    _setOrigin(16 * gx + 8 - kViewW ~/ 2, 16 * gy + 8 - kViewH ~/ 2);
  }

  /// One 80 ms frame of `f.e()`. Returns the script to resume on arrival (the
  /// caller resumes it, so the resume lands on the NEXT frame — as in the
  /// original, where the VM steps before the camera).
  ScriptContext? step() {
    int tx, ty;
    if (mode == CamMode.actor) {
      final t = target;
      if (t == null) return null; // f.e returns early — skips the arrival test
      tx = t.x.round() - kViewW ~/ 2;
      ty = t.y.round() - kViewH ~/ 2;
    } else {
      tx = 16 * gridX + 8 - kViewW ~/ 2;
      ty = 16 * gridY + 8 - kViewH ~/ 2;
    }
    tx = _clampTargetX(tx);
    ty = _clampTargetY(ty);

    // Step magnitude: integer halving, capped at `speed`.
    final n4 = math.min(speed, (tx - x).abs() ~/ 2);
    final n5 = math.min(speed, (ty - y).abs() ~/ 2);
    var dx = 0, dy = 0;
    if (y < ty) {
      dy = n5 <= 2 ? ty - y : n5;
    } else if (y > ty) {
      dy = n5 <= 2 ? ty - y : -n5;
    }
    if (x < tx) {
      dx = n4 <= 2 ? tx - x : n4;
    } else if (x > tx) {
      dx = n4 <= 2 ? tx - x : -n4;
    }
    rainSlant = dx > 3 ? -1 : (dx < -3 ? 1 : 0);
    _setOrigin(x + dx, y + dy); // s.c(dx,dy) → s.a(x+dx, y+dy)

    if (x == tx && y == ty && blocked != null) {
      final b = blocked;
      blocked = null;
      return b;
    }
    return null;
  }
}
