import 'dart:math' as math;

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

/// Scrolling camera. Position is the world-space pixel at the viewport's
/// top-left. Bounds come from `map_setCamera(minTileX,minTileY,maxTileX,maxTileY)`
/// stored *16; the follow loop clamps X∈[minX, maxX-240], Y∈[minY, maxY-320]
/// and eases toward the target at `min(speed, dist/2)` px/frame, snapping when
/// ≤2 px remain (f.java `e()` @470). A blocking pan suspends the script until
/// [follow]/[panTo] reports arrival.
class Camera {
  double x = 0;
  double y = 0;

  int minX = 0, minY = 0, maxX = kViewW, maxY = kViewH;
  int speed = 4; // px/frame (map_setCameraSpeed)

  /// `map_setCamera` — args are tile coords, stored as pixels.
  void setBoundsTiles(int x1, int y1, int x2, int y2) {
    minX = x1 * kTile;
    minY = y1 * kTile;
    maxX = x2 * kTile;
    maxY = y2 * kTile;
  }

  double get _hiX => math.max(minX.toDouble(), (maxX - kViewW).toDouble());
  double get _hiY => math.max(minY.toDouble(), (maxY - kViewH).toDouble());

  double clampX(double v) => v.clamp(minX.toDouble(), _hiX);
  double clampY(double v) => v.clamp(minY.toDouble(), _hiY);

  /// Instantly center the viewport on world pixel (cx, cy), clamped.
  void centerOn(double cx, double cy) {
    x = clampX(cx - kViewW / 2);
    y = clampY(cy - kViewH / 2);
  }

  /// One frame of eased follow toward centering on (cx, cy). Returns true when
  /// the camera has arrived (used to resume a blocking pan).
  bool follow(double cx, double cy) {
    final tx = clampX(cx - kViewW / 2);
    final ty = clampY(cy - kViewH / 2);
    x = _ease(x, tx);
    y = _ease(y, ty);
    return x == tx && y == ty;
  }

  double _ease(double cur, double target) {
    final d = target - cur;
    if (d.abs() <= 2) return target; // snap
    final move = math.min(speed.toDouble(), d.abs() / 2);
    return cur + (d.isNegative ? -move : move);
  }
}
