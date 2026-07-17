/// Fixed logical timestep (foundation contract #3).
///
/// The original runs a fixed frame-time sleep loop (`af.run`):
/// `e()` (update) → `repaint()` → `sleep(target - elapsed - 2)`. ALL entity,
/// camera and effect speeds are px/FRAME and script `sleep` is real wall-clock
/// ms, so the remaster must advance game logic on this exact step to reproduce
/// speed 1:1.
///
/// **The frame target is 80 ms**, settled at bytecode level (this was an open
/// question — the port previously ASSUMED 40 ms, which was never in the source):
///   * `af.java:43` — `public static short a = (short)80;`
///   * `af.class` static init — `bipush 80; putstatic Field a:S`
///   * `af.run` compares against it via `getstatic Field a:S; i2l` — the field
///     is a **short**, which is why searching for the `long` near the sleep
///     (`a:J`, only ever `currentTimeMillis()`) found nothing.
///   * it is re-asserted as 80 at `af.java:384` and `af.java:686`.
///
/// The one exception is not a baseline: `af.a(Graphics,int,int)` — a radial
/// burst effect — drops the frame to **200 ms** while its own counter is in
/// [150,170] and restores 80 otherwise. That is a deliberate slow-motion beat,
/// not device adaptation; it is out of scope until that effect is ported.
const double kFrameSeconds = 0.080; // af.a — the engine frame (12.5 fps)

/// Milliseconds per engine frame, for the APIs that want ms (`AnimPlayer.step`).
const double kFrameMs = kFrameSeconds * 1000;

/// Accumulator that turns a variable render `dt` into whole fixed ticks
/// (Flame has no built-in fixed step). Clamps `dt` and caps steps/frame to
/// avoid the "spiral of death" after a GC/background pause (PORTING_NOTES P6).
class FixedStepper {
  final double step;
  final int maxStepsPerFrame;
  double _acc = 0;

  FixedStepper({this.step = kFrameSeconds, this.maxStepsPerFrame = 5});

  double get pending => _acc;

  /// Feed real elapsed [dt] seconds; runs [tick] a whole number of times.
  /// Returns how many ticks ran.
  int advance(double dt, void Function() tick) {
    _acc += dt.clamp(0.0, 0.1);
    var n = 0;
    while (_acc >= step && n < maxStepsPerFrame) {
      tick();
      _acc -= step;
      n++;
    }
    if (n >= maxStepsPerFrame && _acc >= step) {
      _acc = 0; // drop the backlog rather than spiral
    }
    return n;
  }
}
