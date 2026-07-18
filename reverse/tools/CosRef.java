// JDK oracle for j.java's piecewise-linear cosine table (j.c()/j.b(int,int),
// j.java:679-731), transcribed VERBATIM. Emits every accessor result the
// engine can observe: j.c(d) for d in -1..361 (out-of-range returns 0 —
// including 361 and, notably, 360 itself: e[360] is written but unreachable).
//
//   java reverse/tools/CosRef.java > reverse/converted/cos_ref.txt
//
// Diffed by game/test/become_fx_test.dart against the Dart port's cos100().
public class CosRef {
    static int[] e;

    static void b(int n2, int n3) {
        int n5 = e[n2];
        int n6 = e[n3];
        int n7 = n3 - n2;
        for (int n4 = n2 + 1; n4 < n3; ++n4) {
            e[n4] = n5 + (n6 - n5) * (n4 - n2) / n7;
        }
    }

    static int c(int n2) {
        if (n2 < 360 && n2 >= 0) {
            return e[n2];
        }
        return 0;
    }

    public static void main(String[] args) {
        e = new int[361];
        e[0] = 100;
        e[22] = 92;
        e[45] = 70;
        e[68] = 37;
        e[90] = 0;
        e[112] = -37;
        e[135] = -70;
        e[158] = -92;
        e[180] = -100;
        e[202] = -92;
        e[225] = -70;
        e[248] = -37;
        e[270] = 0;
        e[292] = 37;
        e[315] = 70;
        e[338] = 92;
        e[360] = 100;
        b(0, 22);
        b(22, 45);
        b(45, 68);
        b(68, 90);
        b(90, 112);
        b(112, 135);
        b(135, 158);
        b(158, 180);
        b(180, 202);
        b(202, 225);
        b(225, 248);
        b(248, 270);
        b(270, 292);
        b(292, 315);
        b(315, 338);
        b(338, 360);
        StringBuilder sb = new StringBuilder();
        for (int d = -1; d <= 361; d++) {
            sb.append(d).append(':').append(c(d)).append('\n');
        }
        System.out.print(sb);
    }
}
