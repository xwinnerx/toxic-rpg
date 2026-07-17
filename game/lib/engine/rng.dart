/// The gameplay RNG, ported bit-exactly from `java.util.Random` + `t.java`.
///
/// The original's whole random surface is two functions (`t.java:107-111`):
/// ```java
/// private static Random a = new Random();
/// public static int d(int n)        { return Math.abs(a.nextInt()) % n; }
/// public static int a(int lo,int hi){ return t.d(Math.abs(hi-lo)+1) + Math.min(lo,hi); }
/// ```
/// Each consumes **exactly one** `nextInt()`. Three defects are load-bearing —
/// reproduce them, do not fix them (verified against a real JDK in
/// `reverse/tools/RngRef.java`, vector in `reverse/converted/rng_ref.txt`):
///
///  1. **Modulo bias.** `abs(nextInt()) % n`, NEVER `nextInt(n)` — Java's
///     `nextInt(int)` draws `next(31)` with rejection, so it has a different
///     bit count *and* a different draw count.
///  2. **`Math.abs(Integer.MIN_VALUE)` is NEGATIVE** (stays `-2147483648`), so
///     `d(1000)` can return **-648**. Confirmed on the JDK.
///  3. **Java's `%` keeps the dividend's sign**; Dart's `%` returns a
///     non-negative result. This uses `remainder`, which matches Java.
///
/// Seeding note: the original constructs all its `Random`s with the no-arg
/// (time-seeded) ctor, so **the shipped jar's values are not reproducible**.
/// Trace parity therefore means *our* stream matching a *seeded Java reference*
/// of the same functions — not value-matching the retail game.
///
/// Web safety: Dart's `int` is a 53-bit double on web, but the LCG needs a
/// 48-bit state times a 35-bit multiplier. The state is kept as two 24-bit
/// halves so no intermediate exceeds 2^48.
class JavaRandom {
  static const int _multHi = 0x5DE; // 0x5DEECE66D >> 24
  static const int _multLo = 0xECE66D; // 0x5DEECE66D & 0xFFFFFF
  static const int _addend = 0xB;
  static const int _mask24 = 0xFFFFFF;

  int _hi = 0, _lo = 0; // the 48-bit seed, as 2×24 bits

  /// Draw counter — the trace-parity contract is order + COUNT + value, so
  /// combat asserts the number of draws per hit against a seeded Java oracle.
  int draws = 0;

  JavaRandom(int seed) {
    setSeed(seed);
  }

  /// `Random.setSeed`: `seed = (seed ^ 0x5DEECE66D) & ((1<<48)-1)`.
  void setSeed(int seed) {
    // Split the (possibly 64-bit) seed into 24-bit halves, then scramble.
    final lo = seed & _mask24;
    final hi = (seed >> 24) & _mask24;
    _lo = lo ^ _multLo;
    _hi = hi ^ _multHi;
  }

  /// `Random.next(bits)` — advance the LCG and take the top `bits`.
  int _next(int bits) {
    // seed = seed * 0x5DEECE66D + 0xB  (mod 2^48), via 24-bit halves.
    final l = _lo * _multLo + _addend; // <= 2^48 + 11 — safe on web
    final carry = l >> 24;
    final newLo = l & _mask24;
    final newHi = (_lo * _multHi + _hi * _multLo + carry) & _mask24;
    _lo = newLo;
    _hi = newHi;

    // The 48-bit seed >>> (48 - bits).
    final shift = 48 - bits;
    int v;
    if (shift >= 24) {
      v = _hi >> (shift - 24);
    } else {
      v = ((_hi << (24 - shift)) | (_lo >> shift)) & ((1 << bits) - 1);
    }
    return v;
  }

  /// `Random.nextInt()` — a SIGNED 32-bit value.
  int nextInt() {
    final v = _next(32);
    return v >= 0x80000000 ? v - 0x100000000 : v;
  }

  /// Java's `Math.abs(int)`: `abs(Integer.MIN_VALUE)` overflows back to itself.
  static int javaAbs(int v) => v == -2147483648 ? v : (v < 0 ? -v : v);

  /// `t.d(n)` — `Math.abs(nextInt()) % n`. Can return a NEGATIVE value (see the
  /// class doc); `n == 0` throws exactly as Java's `%` does.
  int d(int n) {
    draws++;
    return javaAbs(nextInt()).remainder(n);
  }

  /// `t.a(lo, hi)` — an INCLUSIVE range built on [d]; one draw.
  int range(int lo, int hi) => d(javaAbs(hi - lo) + 1) + (lo < hi ? lo : hi);
}
