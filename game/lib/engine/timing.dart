/// Fixed logical timestep (foundation contract #3).
///
/// The original ran a fixed frame-time sleep loop (`af.run`): update → repaint →
/// `sleep(target - elapsed)`. ALL entity/camera speeds are px/FRAME and script
/// `sleep` is real wall-clock ms, so the remaster must advance game logic on a
/// fixed step to reproduce speed 1:1.
///
/// ⚠ The exact target frame-ms sits behind obfuscated static init in `af.java`
/// (`static long a`) and could NOT be pinned by static analysis. 40 ms (25 fps)
/// is the assumed J2ME-era default and is consistent with `setCameraSpeed=30`
/// px/frame (~750 px/s). VERIFY against the J2ME oracle before final tuning.
const double kLogicalTickSeconds = 0.040; // ASSUMED 25 fps — verify vs oracle

/// Accumulator that turns a variable render `dt` into whole fixed ticks
/// (Flame has no built-in fixed step). Clamps `dt` and caps steps/frame to
/// avoid the "spiral of death" after a GC/background pause.
class FixedStepper {
  final double step;
  final int maxStepsPerFrame;
  double _acc = 0;

  FixedStepper({this.step = kLogicalTickSeconds, this.maxStepsPerFrame = 5});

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
