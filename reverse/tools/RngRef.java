import java.util.Random;

/// Reference vector for the port's `engine/rng.dart`.
///
/// The gameplay RNG is `t.java`:
///   private static Random a = new Random();
///   public static int d(int n) { return Math.abs(a.nextInt()) % n; }
///   public static int a(int lo, int hi) { return t.d(Math.abs(hi-lo)+1) + Math.min(lo,hi); }
///
/// Three defects are load-bearing and MUST be reproduced, not fixed:
///   1. modulo bias — `abs(nextInt()) % n`, never `nextInt(n)` (different bit
///      count and draw count);
///   2. `Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE` → a NEGATIVE result;
///   3. Java's `%` keeps the sign of the dividend (Dart's `%` does not — the
///      port must use `remainder`).
///
/// Run:  java reverse/tools/RngRef.java > reverse/converted/rng_ref.txt
public class RngRef {
    public static void main(String[] args) {
        emit(12345L);
        emit(1L);
        emit(-9223372036854775808L);
        emitEdge();
    }

    static void emit(long seed) {
        Random r = new Random(seed);
        StringBuilder sb = new StringBuilder();
        sb.append("seed ").append(seed).append('\n');
        // raw nextInt()
        Random r1 = new Random(seed);
        sb.append("nextInt");
        for (int i = 0; i < 20; i++) sb.append(' ').append(r1.nextInt());
        sb.append('\n');
        // t.d(1000) — the per-mille roll used by dodge/crit/drops
        Random r2 = new Random(seed);
        sb.append("d1000");
        for (int i = 0; i < 20; i++) sb.append(' ').append(Math.abs(r2.nextInt()) % 1000);
        sb.append('\n');
        // t.d(10) — the stagger roll
        Random r3 = new Random(seed);
        sb.append("d10");
        for (int i = 0; i < 20; i++) sb.append(' ').append(Math.abs(r3.nextInt()) % 10);
        sb.append('\n');
        // t.a(16,32) — an inclusive range (two-call composite in the original)
        Random r4 = new Random(seed);
        sb.append("a16_32");
        for (int i = 0; i < 20; i++) {
            int lo = 16, hi = 32;
            int v = (Math.abs(r4.nextInt()) % (Math.abs(hi - lo) + 1)) + Math.min(lo, hi);
            sb.append(' ').append(v);
        }
        sb.append('\n');
        System.out.print(sb);
    }

    /// The MIN_VALUE defect: prove a negative t.d() is reachable and pin its value.
    static void emitEdge() {
        System.out.println("edge abs_min " + Math.abs(Integer.MIN_VALUE));
        System.out.println("edge d1000_of_min " + (Math.abs(Integer.MIN_VALUE) % 1000));
        System.out.println("edge neg_mod " + (-648 % 1000));
    }
}
