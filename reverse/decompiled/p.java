/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class p
implements y {
    public static boolean a = false;
    public static byte[] a = new byte[200];
    public static short[] a = new short[200];
    public static short[] b = new short[50];

    public static void a() {
        a = new byte[200];
        a = new short[200];
    }

    public static int a(int n2) {
        if (n2 >= a.length) {
            af.a("getLabel wrong:" + n2 + " >=" + a.length);
            return -1;
        }
        return a[n2];
    }

    public static void a(int n2, int n3) {
        if (n2 >= a.length) {
            af.a("setLabel wrong:" + n2 + " >=" + a.length);
            return;
        }
        p.a[n2] = (short)n3;
    }

    public static int b(int n2) {
        if (n2 >= b.length) {
            af.a("getSaveLabel wrong:" + n2 + " >=" + b.length);
            return -1;
        }
        return b[n2];
    }

    public static void b(int n2, int n3) {
        if (n2 >= b.length) {
            af.a("setSaveLabel wrong:" + n2 + " >=" + b.length);
            return;
        }
        p.b[n2] = (short)n3;
    }

    public static int c(int n2) {
        if (n2 >= a.length) {
            af.a("getBoxLabel wrong:" + n2 + " >=" + a.length);
            return 0;
        }
        return a[n2];
    }

    public static void c(int n2, int n3) {
        if (n2 >= a.length) {
            af.a("openBox wrong:" + n2 + " >=" + a.length);
            return;
        }
        p.a[n2] = (byte)n3;
    }

    public void a(i i2, String string) {
        if (string.equals("getBoxLabel")) {
            int n2 = i2.e();
            i2.g(p.c(n2));
        } else if (string.equals("getLabel")) {
            int n3 = i2.e();
            i2.g(p.a(n3));
            System.out.println(n3 + " getLabel  " + p.a(n3));
        } else if (string.equals("setLabel")) {
            int n4 = i2.e();
            int n5 = i2.e();
            p.a(n5, n4);
        } else if (string.equals("getSaveLabel")) {
            int n6 = i2.e();
            i2.g(p.b(n6));
        } else if (string.equals("setSaveLabel")) {
            int n7 = i2.e();
            int n8 = i2.e();
            p.b(n8, n7);
            f.q();
        } else if (string.equals("setBoxLabel")) {
            int n9 = i2.e();
            int n10 = i2.e();
            p.c(n10, n9);
        }
    }
}

