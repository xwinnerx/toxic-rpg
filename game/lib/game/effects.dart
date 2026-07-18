import '../engine/camera.dart';
import '../script/vm.dart';

/// Screen effects, ported from `f`: the tremor (`f.y()`), the flash strobe
/// (`f.I()`) and the cinematic letterbox (`f.g(Graphics)`).
///
/// Names in the original are misleading — port what the code does:
///   * **tremorScreen is not a random shake.** It is a constant-amplitude
///     square wave on the camera's Y only, flipping every 80 ms frame
///     (6.25 Hz). No decay, no randomness, no X axis. Mode and amplitude are
///     hardcoded at the call site (`f.a(1, 2, duration)`) — the script only
///     passes a duration. The original also has no device vibrator anywhere.
///   * **playFlash is not a white flash.** It fills the whole screen with a
///     script-given colour on EVEN frames only — a strobe. Every real call
///     passes "000000", so it is a black strobe.
///   * **setBlackScreen is not a fade.** It is two opaque black letterbox bars
///     growing/retracting by `stepPx` per frame, and it BLOCKS the script.
class ScreenEffects {
  /// `f.a` (instance int) — a free-running frame counter, incremented once per
  /// frame and **never reset**. Both the tremor and the flash key their parity
  /// off its absolute value, so a script cannot choose the starting phase.
  int frame = 0;

  // Tremor — f.E (mode), f.e (amplitude), f.b (frames left), f.o (saved).
  int tremorMode = 0, tremorAmp = 2, tremorLeft = 0, tremorSaved = 0;

  // Flash — f.G (on), f.f (end frame), f.g (colour).
  bool flashOn = false;
  int flashEnd = 0, flashColor = 0;

  // Letterbox — f.E (enabled), f.D (closing), f.J (bar px), f.K (target),
  // f.w (step; static-init default 3, but every real call passes 5).
  bool bsEnabled = false, bsClosing = false;
  int bsJ = 0, bsK = 50, bsW = 3;
  ScriptContext? bsBlocked;

  bool sun = false; // f.A — cleared on map teardown (E()/F()), not a latch

  /// Per-map teardown (`f.k()`/`E()`/`F()`): the sun, the letterbox enable
  /// and the flash are force-cleared; the TREMOR deliberately is NOT (no
  /// teardown path touches E:B/b:I) — a running shake carries across maps.
  void resetPerMap() {
    sun = false;
    bsEnabled = false;
    bsClosing = false;
    bsJ = 0;
    bsBlocked = null;
    flashOn = false;
    flashEnd = 0;
  }

  /// `f.a(int,int,int)` — the tremor entry point.
  void setTremor(int mode, int amp, int frames) {
    tremorMode = mode;
    tremorAmp = amp;
    tremorLeft = frames;
    tremorSaved = frames;
  }

  /// `f.y()` — runs AFTER the camera integrator and writes the origin RAW:
  /// the shake deliberately bypasses both camera clamps. Mode 2 (the other
  /// axis) is what the skill system uses: `ao` type 12 arms `f.a(2,1,0)` at
  /// its hold-time mark; a `frames` of **0 runs until replaced** — the skills
  /// stop it explicitly with `f.a(0,2,0)`. (Modes 3/4 are unused by any
  /// ported call site and stay unimplemented.)
  void tickTremor(Camera cam) {
    frame++;
    if (tremorMode == 1) {
      cam.y += frame.isEven ? tremorAmp : -tremorAmp;
    } else if (tremorMode == 2) {
      cam.x += frame.isEven ? tremorAmp : -tremorAmp;
    }
    if (tremorLeft > 0 && --tremorLeft == 0) tremorMode = 0;
  }

  /// `f.g(Graphics)`'s state half — the original advances it inside paint, but
  /// there is exactly one paint per 80 ms frame, so the fixed step is 1:1.
  /// Returns the script to resume, else null.
  ///
  /// CLOSE resets the bars to 0 and grows them to [bsK]. OPEN decrements BOTH
  /// [bsK] and [bsJ], so `targetBarPx` is the amount to RETRACT and the
  /// resting height is `J - K` — that is how the game leaves a 50 px letterbox
  /// after a full blackout.
  ScriptContext? tickBlackScreen() {
    if (!bsEnabled) return null;
    ScriptContext? resume;
    if (bsClosing) {
      if (bsJ < bsK) {
        bsJ += bsW;
      } else if (bsBlocked != null) {
        resume = bsBlocked;
        bsBlocked = null;
      }
    } else if (bsK > 1) {
      bsK -= bsW;
      bsJ -= bsW;
    } else if (bsBlocked != null) {
      resume = bsBlocked;
      bsBlocked = null;
    }
    return resume;
  }

  /// True on the frames the flash rect is drawn (`f.I()`: even frames only).
  bool get flashVisible => flashOn && frame.isEven;

  /// `f.I()`'s expiry half — the original checks AFTER drawing.
  void tickFlash() {
    if (flashOn && flashEnd != 0 && frame > flashEnd) {
      flashOn = false;
      flashEnd = 0;
    }
  }
}
