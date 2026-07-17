/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class h {
    static h a;
    Hashtable a;
    public static int a;
    public static m[] a;
    public static boolean[] a;
    public static int b;
    public static boolean[] b;
    public static i[] a;

    private h() {
        int n2;
        a = new m[a];
        a = new boolean[a];
        for (n2 = 0; n2 < a; ++n2) {
            h.a[n2] = new m();
        }
        a = new i[b];
        b = new boolean[b];
        for (n2 = 0; n2 < b; ++n2) {
            h.b[n2] = false;
            h.a[n2] = null;
        }
        this.a = new Hashtable();
    }

    public static h a() {
        if (a == null) {
            a = new h();
        }
        return a;
    }

    public void a(y y2, String string) {
        this.a.put(string, y2);
    }

    public void a(i i2, String string, String string2) {
        y y2 = (y)this.a.get(string);
        if (y2 != null) {
            y2.a(i2, string2);
        }
    }

    public void a() {
        for (int i2 = 0; i2 < b; ++i2) {
            if (!b[i2] || a[i2] == null) continue;
            a[i2].a();
        }
    }

    public static int a(String string) {
        int n2 = h.c(string);
        if (n2 > 0) {
            return n2;
        }
        int n3 = h.a();
        if (n3 == -1) {
            return -1;
        }
        h.a[n3] = new m();
        h.a[n3].a = (byte)n3;
        h.a[n3] = true;
        a[n3].a(string);
        return n3;
    }

    public static int b(String string) {
        String string2 = "/" + string + ".s";
        for (int i2 = 0; i2 < a; ++i2) {
            if (!a[i2] || !h.a[i2].a.equals(string2)) continue;
            return i2;
        }
        return -1;
    }

    public static int a() {
        for (int i2 = 0; i2 < a; ++i2) {
            if (a[i2]) continue;
            return i2;
        }
        return -1;
    }

    public static int c(String string) {
        for (int i2 = 0; i2 < a; ++i2) {
            if (a[i2] == null || h.a[i2].a == null || !h.a[i2].a.equals(string)) continue;
            return i2;
        }
        return -1;
    }

    public i a(int n2, int n3, y y2) {
        h.b[n3] = true;
        h.a[n3] = a[n2].a(y2, true);
        a[n3].a(n3);
        a[n3].b(n2);
        return a[n3];
    }

    public static void a(i i2) {
        int n2;
        int n3 = a.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (i2.b() == n2) continue;
            h.a[n2] = false;
            h.a[n2] = null;
        }
        n3 = a.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (i2.a() == n2) continue;
            h.b[n2] = false;
            h.a[n2] = null;
        }
        a[i2.b()].a(1);
    }

    public static void b() {
        int n2;
        int n3 = a.length;
        for (n2 = 0; n2 < n3; ++n2) {
            h.a[n2] = false;
            h.a[n2] = null;
        }
        n3 = a.length;
        for (n2 = 0; n2 < n3; ++n2) {
            h.b[n2] = false;
            h.a[n2] = null;
        }
    }

    public i a(String string, y y2) {
        int n2;
        int n3 = h.a(string);
        int n4 = -1;
        if (n3 != -1) {
            for (n2 = 0; n2 < b; ++n2) {
                if (a[n2] == null || h.a[n2].a != 3 || a[n2].a() != n2 || a[n2].b() != n3 || !h.a[n2].a.equals(y2)) continue;
                h.b[n2] = true;
                h.a[n2] = a[n3].a(y2, false);
                a[n2].a(n2);
                a[n2].b(n3);
                return a[n2];
            }
        }
        for (n2 = 0; n2 < b; ++n2) {
            if (b[n2]) continue;
            n4 = n2;
            break;
        }
        return this.a(n3, n4, y2);
    }

    static {
        a = 100;
        b = 100;
    }
}

