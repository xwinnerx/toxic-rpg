/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ap {
    public static int[] a;
    public static int a;

    public static boolean a(int n2) {
        return (a & n2) != 0;
    }

    public static boolean b(int n2) {
        boolean bl = (a & n2) != 0;
        a &= ~n2;
        return bl;
    }

    public static boolean a() {
        return (a & 1) == 0;
    }

    public static boolean b() {
        return a != 1 && a != 0;
    }
}

