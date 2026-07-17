import 'dart:ui' as ui;

/// The become-transformation screen (`f.j(Graphics)`, f.java:6115-6136).
///
/// While `Q` is armed (from `map_setBecome` — BEFORE the ramp even starts —
/// until the ramp lands), `f.c(Graphics)` does not draw the world at all
/// (f.java:5747): the whole frame is a full-screen BLACK fill plus one thing —
/// the hero's spritesheet REGION (0,0,46,22) at screen (feetX−23, feetY−22),
/// drawn as 22 one-pixel rows, each displaced horizontally by a crawling
/// cosine. Amplitude peaks at ±100 px exactly at the ramp midpoint where the
/// skin swaps (old sheet < 2000 ≤ become sheet) — Alex shreds into waved rows
/// and reassembles as Erix. Dialogue draws on top; the HUD does not.

/// `j.c()`'s cosine table (j.java:679-731): 16 anchors (±100/±92/±70/±37/0,
/// one per ~22.5°), linearly interpolated with INT math (`j.b(int,int)`),
/// ×100 scale. Out-of-range lookups return 0 (j.java:726-731).
final List<int> _cos100 = _buildCos100();

List<int> _buildCos100() {
  final e = List<int>.filled(361, 0);
  const anchors = [
    (0, 100), (22, 92), (45, 70), (68, 37), (90, 0), (112, -37), (135, -70),
    (158, -92), (180, -100), (202, -92), (225, -70), (248, -37), (270, 0),
    (292, 37), (315, 70), (338, 92), (360, 100),
  ];
  for (final (d, v) in anchors) {
    e[d] = v;
  }
  for (var i = 0; i + 1 < anchors.length; i++) {
    final (lo, vLo) = anchors[i];
    final (hi, vHi) = anchors[i + 1];
    for (var n = lo + 1; n < hi; n++) {
      e[n] = vLo + (vHi - vLo) * (n - lo) ~/ (hi - lo); // j.b: int lerp
    }
  }
  return e;
}

int cos100(int deg) => deg >= 0 && deg < 360 ? _cos100[deg] : 0;

/// `f.j`'s clamp: the wave/skin parameter is `min(4000, S)`.
int becomeN2(int timer) => timer < 4000 ? timer : 4000;

/// True once the become screen shows the NEW skin (`n2 < s2/2 ? old : new`).
bool becomeShowsNewSkin(int timer) => becomeN2(timer) >= 2000;

/// The V-shaped wave parameter: 2000 → 0 (midpoint, max shred) → 2000.
int becomeN9(int timer) {
  final n2 = becomeN2(timer);
  return 2000 - (n2 <= 2000 ? n2 : 4000 - n2);
}

/// The row-wave draw (`j.b(id, x, y, 0, 0, 46, 22, n9)`, j.java:668-677):
/// row i of the sheet region (0,0,46,22) goes to
/// `x + (2000−n9)·cos100((n9·360/1000 + i·10) % 360)/2000, y + i`.
/// [ox]/[oy] = the region's screen top-left (feetX−23, feetY−22).
void drawBecomeWave(ui.Canvas canvas, ui.Image sheet, double ox, double oy,
    int timer, ui.Paint paint) {
  final n9 = becomeN9(timer);
  for (var i = 0; i < 22; i++) {
    final dx = (2000 - n9) * cos100((n9 * 360 ~/ 1000 + i * 10) % 360) ~/ 2000;
    canvas.drawImageRect(
        sheet,
        ui.Rect.fromLTWH(0, i.toDouble(), 46, 1),
        ui.Rect.fromLTWH(ox + dx, oy + i, 46, 1),
        paint);
  }
}
