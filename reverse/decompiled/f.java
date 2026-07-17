/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.IOException;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class f
extends v
implements g,
y {
    public static s a;
    public static byte a;
    private static byte C;
    private static short P;
    private static short Q;
    private static x b;
    public static i a;
    public static x[] a;
    public static aj a;
    public static Vector a;
    private static Vector k;
    public static Vector b;
    private static Vector l;
    private static Vector m;
    private static Vector n;
    private static Vector o;
    public static Vector c;
    public static byte b;
    private static i f;
    private static i g;
    public static i b;
    public static i c;
    private static String i;
    private static short R;
    public static boolean a;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    private static Vector p;
    private static byte D;
    private static short[] f;
    static String a;
    static short a;
    static short b;
    static short c;
    static short d;
    static Vector d;
    i d;
    public boolean g;
    boolean h;
    public static Vector e;
    public static byte[] a;
    public static ao a;
    public static x a;
    public static al a;
    public static short e;
    static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static String b;
    public static String c;
    public static String d;
    public static short f;
    public static short g;
    public static short h;
    public static short i;
    public static short j;
    public static short k;
    public static byte c;
    public static boolean o;
    public static boolean p;
    public static Vector f;
    boolean q;
    public short l;
    public short m;
    public short n;
    public byte d;
    public static Vector g;
    public static Vector h;
    static Vector i;
    public int a;
    private static byte E;
    public static byte e;
    public static short o;
    public static short p;
    public static short q;
    public static short r;
    public static byte f;
    public static int b;
    public static boolean r;
    public static short s;
    public static short t;
    public static short u;
    public static aj b;
    public al b;
    public short v;
    public short w;
    public static short x;
    public static short y;
    public static boolean s;
    public static boolean t;
    public static boolean u;
    public static byte g;
    private static Vector q;
    private static byte[] k;
    private static byte F;
    private static byte G;
    public static boolean v;
    public static short z;
    private static String j;
    private static boolean M;
    private ac f;
    private short[] g;
    private Vector r;
    public short A;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public short[] a = 0;
    public short[] b;
    public short[] c;
    public int c;
    public static byte[] e;
    public static int d;
    public static byte h;
    private static i h;
    static Vector[] a;
    static ac a;
    public static short B;
    public static byte i;
    public static short[][] a;
    public static byte j;
    public static byte k;
    public static boolean w;
    public static short C;
    public static boolean x;
    public static byte l;
    public byte m;
    public byte n;
    public static byte o;
    public static byte[] f;
    public static byte[] g;
    public static boolean y;
    public static ao b;
    public static byte p;
    public static ac[] a;
    public short D;
    short[] d = (byte)-1;
    static byte[][] a;
    static byte q;
    static byte r;
    public static Vector j;
    public short E;
    public boolean z;
    public static short[][] b;
    public byte s;
    static String[] a;
    static byte t;
    public static boolean A;
    private boolean N;
    private byte H;
    private boolean O;
    public static byte[] h;
    public static byte[] i;
    static r[] a;
    static aj c;
    static byte u;
    public static int e;
    public static byte v;
    public static String e;
    public static String f;
    public static boolean B;
    public static short F;
    public static short[][] c;
    ac[] b;
    ac b;
    public short G;
    public short H;
    public short I;
    public boolean C;
    public ac c = 0;
    public static ac d;
    private short S;
    private boolean P;
    public static boolean D;
    public static boolean E;
    public static short J;
    public static byte w;
    public static short K;
    public static boolean F;
    public static boolean G;
    public static int f;
    public static int g;
    private boolean Q;
    ac e;
    i e;
    public static aq a;
    public static String g;
    public static String h;
    public static boolean H;
    public static short L;
    public static short M;
    public static byte x;
    public static boolean I;
    public static String[] b;
    public static short[][] d;
    public static byte[] j;
    public static short[] e;
    public static byte y;
    public static byte z;
    public static Random a;

    public f(int n2, int n3) {
        super(n2, n3);
        this.g = new short[2];
        this.r = new Vector();
        this.m = (byte)3;
        this.n = (byte)30;
        this.D = (short)10;
        this.d = new short[]{100, 200};
        f = new short[4];
    }

    public void a(String string, int n2, int n3, String string2) {
        p.addElement(string);
        p.addElement(new Integer(n2));
        p.addElement(new Integer(n3));
        p.addElement(string2);
    }

    public void a(String string) {
        int n2 = p.size();
        for (int i2 = n2 - 4; i2 >= 0; i2 -= 4) {
            String string2 = (String)p.elementAt(i2);
            if (!string2.equals(string)) continue;
            p.removeElementAt(i2);
            p.removeElementAt(i2);
            p.removeElementAt(i2);
            p.removeElementAt(i2);
        }
    }

    public void b(String string) {
        int n2 = p.size();
        for (int i2 = n2 - 4; i2 >= 0; i2 -= 4) {
            String string2 = (String)p.elementAt(i2 + 3);
            if (!string2.equals(string)) continue;
            p.removeElementAt(i2);
            p.removeElementAt(i2);
            p.removeElementAt(i2);
            p.removeElementAt(i2);
        }
    }

    public void a(x x2, i i2, boolean bl) {
        b = x2;
        f.b(2);
        this.a(i2, bl);
    }

    private void a(i i2, boolean bl) {
        if (bl) {
            a = i2;
            a.a(false);
        } else {
            a = null;
        }
    }

    public void a() {
        b = 1;
        if (a != null) {
            a = null;
        }
    }

    public static void c() {
        b = 0;
    }

    public static void a(int n2) {
        b = (byte)n2;
    }

    public static void b(int n2) {
        C = (byte)n2;
    }

    public static void a(al al2) {
        f.d(al2.c.a);
        a.addElement(al2);
        m = true;
    }

    public static void a(x x2) {
        x2.m = (byte)6;
        f.d(x2.c.a);
        o.addElement(x2);
        m = true;
    }

    public static x a(int n2, Vector vector) {
        int n3 = vector.size();
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            x x2 = (x)vector.elementAt(i2);
            if (x2.s != n2) continue;
            return x2;
        }
        return null;
    }

    public static void a(q q2) {
        f.d(q2.c.a);
        k.addElement(q2);
        m = true;
    }

    public static void a(aj aj2) {
        f.d(aj2.c.a);
        if (aj2.a != null) {
            f.d(aj2.a.a);
        }
        if (aj2.b != null) {
            f.d(aj2.b.a);
        }
        if (aj2.d == 3) {
            r.a();
            aj.a = null;
            t.b();
            switch (aj2.i) {
                case 1: {
                    j.a(138);
                    j.a(142);
                    break;
                }
                case 2: {
                    j.a(146);
                    f.d(146);
                    break;
                }
                case 3: {
                    j.a(138);
                    j.a(132);
                    j.a(142);
                    break;
                }
                case 4: {
                    j.a(54);
                    j.a(55);
                    break;
                }
                case 5: {
                    j.a(142);
                    j.a(143);
                    j.a(133);
                    break;
                }
                case 6: {
                    break;
                }
            }
        }
        b.addElement(aj2);
        m = true;
    }

    public static void b(x x2) {
        f.d(x2.c.a);
        n.addElement(x2);
    }

    public static void b(aj aj2) {
        a = aj2;
    }

    public static void a(int n2, int n3) {
        a.c(n2 * 16 + 16 / 2, (n3 + 1) * 16);
    }

    public static void a(boolean bl) {
        int n2;
        int n3;
        int n4;
        int n5 = 1;
        if (a == null || f.a.l != 0) {
            n5 = 0;
        }
        int n6 = a.size();
        int n7 = k.size();
        int n8 = b.size();
        int n9 = l.size();
        if (!bl) {
            n8 = 0;
            n9 = 0;
        }
        int n10 = 0;
        int n11 = m.size();
        for (n4 = 0; n4 < n11; ++n4) {
            ao ao2 = (ao)m.elementAt(n4);
            if (!ao2.b) continue;
            n10 += ((ao)f.m.elementAt((int)n4)).f;
        }
        n4 = o.size();
        a = new x[n5 + n6 + n7 + n8 + n9 + n10 + n4 + (n3 = c.size())];
        if (a != null) {
            f.a[0] = a;
        }
        for (n2 = 0; n2 < n6; ++n2) {
            f.a[n2 + n5] = (x)a.elementAt(n2);
        }
        for (n2 = 0; n2 < n7; ++n2) {
            f.a[n2 + n5 + n6] = (x)k.elementAt(n2);
        }
        for (n2 = 0; n2 < n8; ++n2) {
            f.a[n2 + n5 + n6 + n7] = (x)b.elementAt(n2);
        }
        for (n2 = 0; n2 < n9; ++n2) {
            f.a[n2 + n5 + n6 + n7 + n8] = (x)l.elementAt(n2);
        }
        int n12 = 0;
        for (n2 = 0; n2 < n11; ++n2) {
            ao ao3 = (ao)m.elementAt(n2);
            if (!ao3.b) continue;
            int n13 = ao3.f;
            for (int i2 = 0; i2 < n13; ++i2) {
                f.a[n5 + n6 + n7 + n8 + n9 + n12] = ((ao)f.m.elementAt((int)n2)).a[i2];
                ++n12;
            }
        }
        for (n2 = 0; n2 < n4; ++n2) {
            f.a[n2 + n5 + n6 + n7 + n8 + n9 + n10] = (x)o.elementAt(n2);
        }
        for (n2 = 0; n2 < n3; ++n2) {
            f.a[n2 + n5 + n6 + n7 + n8 + n9 + n10 + n4] = (x)c.elementAt(n2);
        }
    }

    public static boolean a(x x2) {
        if (x2 == null || x2.c == null) {
            return true;
        }
        short s2 = x2.o;
        short s3 = x2.p;
        int n2 = x2.c.m();
        int n3 = x2.c.n();
        return f.a(s2 - (n2 >> 1), s3 - n3, n2, n3);
    }

    public static boolean a(int n2, int n3, int n4, int n5) {
        int n6;
        short s2 = af.b;
        short s3 = af.c;
        int n7 = a.d();
        return !t.a(n2, n3, n4, n5, n7, n6 = a.e(), s2, s3);
    }

    public void e() {
        int n2 = -1;
        int n3 = -1;
        if (C == 2) {
            if (b == null) {
                return;
            }
            n2 = f.b.o - af.b / 2;
            n3 = f.b.p - af.c / 2;
        } else if (C == 1) {
            n2 = 16 * P + 8 - af.b / 2;
            n3 = 16 * Q + 8 - af.c / 2;
        }
        n2 = Math.max(n2, a);
        n3 = Math.max(n3, b);
        n2 = Math.min(n2, c - af.b);
        n3 = Math.min(n3, d - af.c);
        int n4 = Math.min(a, Math.abs(n2 - a.d()) / 2);
        int n5 = Math.min(a, Math.abs(n3 - a.e()) / 2);
        int n6 = 0;
        int n7 = 0;
        if (a.e() < n3) {
            n7 = n5 <= 2 ? n3 - a.e() : n5;
        } else if (a.e() > n3) {
            int n8 = n7 = n5 <= 2 ? n3 - a.e() : -n5;
        }
        if (a.d() < n2) {
            n6 = n4 <= 2 ? n2 - a.d() : n4;
        } else if (a.d() > n2) {
            int n9 = n6 = n4 <= 2 ? n2 - a.d() : -n4;
        }
        z = n6 > 3 ? (byte)-1 : (n6 < -3 ? (byte)1 : 0);
        a.c(n6, n7);
        if (a.d() == n2 && a.e() == n3 && a != null) {
            a.a(true);
            a = null;
        }
    }

    public static void f() {
        a.a(false);
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8;
        int n9;
        boolean bl = false;
        if (n6 == 3) {
            bl = true;
            if (j && !f.a(true, n2, n3, n4, n5, b, true)) {
                return false;
            }
        } else if (n6 == 5 && t.a(n2, n3, n4, n5, f.a.o - f.a.q / 2, f.a.p - f.a.r, f.a.q, f.a.r)) {
            f.f[0] = (short)(f.a.p - f.a.r - 1);
            f.f[1] = (short)(f.a.p + 1);
            f.f[2] = (short)(f.a.o - f.a.q / 2);
            f.f[3] = (short)(f.a.o + f.a.q / 2);
            return false;
        }
        if (!f.a(bl, n2, n3, n4, n5, o, false)) {
            return false;
        }
        if (!(n6 != 3 && n6 != 5 || f.a(bl, n2, n3, n4, n5, k, false))) {
            return false;
        }
        if (!f.a(bl, n2, n3, n4, n5, a, false)) {
            return false;
        }
        if (a.a() != null) {
            aa[] aaArray = a.a();
            for (n9 = 0; n9 < aaArray.length; ++n9) {
                n8 = aaArray[n9].a() * 16;
                if (!t.a(n2, n3, n4, n5, n8, n7 = aaArray[n9].b() * 16, 16, 16)) continue;
                f.f[0] = (short)(n7 - 2);
                f.f[1] = (short)(n7 + 16 + 1);
                f.f[2] = (short)(n8 - 1);
                f.f[3] = (short)(n8 + 16 + 2);
                if (bl) {
                    String string = aaArray[n9].a();
                    f = j.a(string, af.a);
                    i = "main";
                    i = true;
                }
                return false;
            }
        }
        int n10 = p.size();
        for (n9 = 0; n9 < n10; n9 += 4) {
            n8 = (Integer)p.elementAt(n9 + 1) * 16;
            if (!t.a(n2, n3, n4, n5, n8, n7 = (Integer)p.elementAt(n9 + 2) * 16, 16, 16)) continue;
            f.f[0] = (short)(n7 - 2);
            f.f[1] = (short)(n7 + 16 + 1);
            f.f[2] = (short)(n8 - 1);
            f.f[3] = (short)(n8 + 16 + 2);
            return false;
        }
        return true;
    }

    public static boolean a(boolean bl, int n2, int n3, int n4, int n5, Vector vector, boolean bl2) {
        int n6 = vector.size();
        x x2 = null;
        for (int i2 = n6 - 1; i2 >= 0; --i2) {
            x2 = (x)vector.elementAt(i2);
            if (!x2.g) continue;
            short s2 = x2.o;
            short s3 = x2.p;
            if (bl2) {
                aj aj2 = (aj)vector.elementAt(i2);
                if (aj2.b != 0 || aj2.k == 5 || aj2.k == 6) continue;
            }
            if (x2.h && x2.y == 0 || !t.a(n2, n3, n4, n5, s2 - x2.q / 2, s3 - x2.r, x2.q, x2.r)) continue;
            if (bl) {
                a = x2;
            }
            f.f[0] = (short)(x2.p - x2.r - 3);
            f.f[1] = (short)(x2.p + 2);
            f.f[2] = (short)(x2.o - x2.q / 2 - 1);
            f.f[3] = (short)(x2.o + x2.q / 2 + 2);
            return false;
        }
        return true;
    }

    public static boolean a(int n2, int n3) {
        if (n2 < a || n2 >= c || n3 < b || n3 >= d) {
            f.f[0] = (short)(d - 1);
            f.f[1] = b;
            f.f[2] = c;
            f.f[3] = a;
            return true;
        }
        return false;
    }

    public static boolean b(int n2, int n3) {
        if (n2 < a || n2 >= c || n3 < b || n3 >= d) {
            f.f[0] = (short)(d - 1);
            f.f[1] = b;
            f.f[2] = c;
            f.f[3] = a;
            return false;
        }
        if (f.a.l != 0) {
            return true;
        }
        int n4 = n2 / 16;
        int n5 = n3 / 16;
        return f.c(n4, n5);
    }

    public static boolean a(x x2, x x3) {
        return t.a(x2.o - x2.q / 2, x2.p - x2.r, x2.q, x2.r, x3.o - x3.q / 2, x3.p - x3.r, x3.q, x3.r);
    }

    public static boolean c(int n2, int n3) {
        if (n2 < 0 || n2 >= a.b() || n3 < 0 || n3 >= a.c()) {
            return false;
        }
        int n4 = a.a();
        for (int i2 = 0; i2 < n4; ++i2) {
            ai ai2 = a.a(i2, n2, n3);
            if (ai2 == null) continue;
            if (!ai2.a()) {
                f.f[0] = (short)(n3 * 16 - 1);
                f.f[1] = (short)((n3 + 1) * 16);
                f.f[2] = (short)(n2 * 16);
                f.f[3] = (short)((n2 + 1) * 16);
                return false;
            }
            if (!s.a || ai2.a() <= 0) continue;
            f.f[0] = (short)(n3 * 16 - 1);
            f.f[1] = (short)((n3 + 1) * 16);
            f.f[2] = (short)(n2 * 16);
            f.f[3] = (short)((n2 + 1) * 16);
            return false;
        }
        return true;
    }

    public void g() {
        int n2;
        int n3;
        if (f.a.k <= 0 || f.a.k == 3 || f.a.k == 7 || f.a.k == 4 || a != null) {
            return;
        }
        if (d != null) {
            n3 = d.size();
            for (n2 = n3 - 1; n2 >= 0; --n2) {
                int n4 = (Integer)d.elementAt(n2);
                if ((ap.a & n4) == 0) continue;
                if (this.h) {
                    d.removeElementAt(n2);
                    break;
                }
                if (this.d != null) {
                    this.d.a(true);
                    this.d = null;
                }
                d = null;
                d = null;
                j.c(46);
                a = this.g;
                break;
            }
            if (this.h && d.size() == 0) {
                if (this.d != null) {
                    this.d.a(true);
                    this.d = null;
                }
                d = null;
            }
        }
        if (ap.b(2048)) {
            this.e(1);
        } else if (ap.b(4096)) {
            this.e(2);
        } else if (ap.b(256)) {
            this.e(0);
        } else if (ap.b(1024)) {
            this.e(3);
        } else if (ap.b(262144)) {
            af.i();
            f.f();
        } else if (ap.b(2)) {
            af.i();
            af.a.l();
            f.f();
        } else if (ap.b(524288)) {
            f.f();
            ad.a("init");
        } else if (ap.a(131136)) {
            if (this.a(true)) {
                return;
            }
            if (!b) {
                return;
            }
            f.a.g = f.a.k == 2 ? (byte)f.a.c.e() : (byte)0;
            a.l(2);
            if (c == null && f.a.j < 5) {
                n3 = f.a.j;
                for (n2 = 0; n2 < b.size(); ++n2) {
                    aj aj2 = (aj)b.elementAt(n2);
                    if (aj2.b != 0 || aj2.k == 5 || aj2.k == 6 || f.a((x)aj2) || aj2.g == 0) continue;
                    if (t.a(a[f.a.j][0], a[f.a.j][1], 10, 10, aj2.o - aj2.q / 2, aj2.p - aj2.r, aj2.q, aj2.r)) {
                        f.a.j = (short)n3;
                    } else if (Math.abs(f.a.p - f.a.r / 2 - (aj2.p - aj2.r / 2)) < f.a.r / 2 + aj2.r / 2) {
                        if (Math.abs(f.a.o - aj2.o) >= 40) continue;
                        if (aj2.o - f.a.o <= -2) {
                            f.a.j = (short)2;
                        } else if (aj2.o - f.a.o > 2) {
                            f.a.j = (short)3;
                        }
                    } else {
                        if (Math.abs(f.a.o - aj2.o) >= aj2.q / 2 + f.a.q / 2 || Math.abs(f.a.p - f.a.r / 2 - (aj2.p - aj2.r / 2)) >= 40) continue;
                        if (aj2.p - f.a.p <= -2) {
                            f.a.j = 0;
                        } else if (aj2.p - f.a.p > 2) {
                            f.a.j = 1;
                        }
                    }
                    break;
                }
            }
        } else if (ap.a(32800)) {
            f.a.j = (short)2;
            a.l(1);
            a.e(5);
            this.h();
            this.a(false);
        } else if (ap.a(65664)) {
            f.a.j = (short)3;
            a.l(1);
            a.e(7);
            this.h();
            this.a(false);
        } else if (ap.a(8200)) {
            f.a.j = 0;
            a.l(1);
            a.e(6);
            this.h();
            this.a(false);
        } else if (ap.a(16896)) {
            f.a.j = 1;
            a.l(1);
            a.e(4);
            this.h();
            this.a(false);
        } else {
            ap.a = 0;
            f.f();
        }
    }

    private boolean a(boolean bl) {
        String string;
        int n2 = e.size();
        if (n2 > 0 && ((string = (String)e.elementAt(n2 - 1)).equals("\u7269\u54c1\u680f\u5df2\u6ee1") || string.equals("\u91d1\u94b1\u5df2\u4e0a\u9650"))) {
            return false;
        }
        int n3 = c.size();
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            r r2 = (r)c.elementAt(i2);
            if (r2.a == 3 && !bl) {
                int n4 = g.size();
                block1: for (int i3 = 0; i3 < n4; ++i3) {
                    k k2 = (k)g.elementAt(i3);
                    if (k2.b <= 0) continue;
                    for (int i4 = 0; i4 < k2.b; ++i4) {
                        for (int i5 = 0; i5 < k2.a[i4].length; ++i5) {
                            if (k2.a[i4][i5] != r2.s) continue;
                            bl = true;
                            break;
                        }
                        if (bl) continue block1;
                    }
                }
            }
            if (r2.a != 4 && !bl || !f.a(a, r2)) continue;
            if (r2.a == 4 && r.c + r2.a > r.d) {
                f.c("\u91d1\u94b1\u5df2\u4e0a\u9650");
                continue;
            }
            if (r.b(r2)) {
                f.a(r2, true);
                this.b(r2);
                f.c("\u83b7\u5f97:" + r2.a);
                if (!bl) continue;
                return true;
            }
            f.c("\u7269\u54c1\u680f\u5df2\u6ee1");
        }
        return false;
    }

    public static void c(String string) {
        e.addElement(string);
        byte[] byArray = a;
        a = new byte[e.size()];
        System.arraycopy(byArray, 0, a, 0, byArray.length);
        f.a[f.a.length - 1] = (byte)e.size();
    }

    public void h() {
        if (f.a.l != 0) {
            return;
        }
        int[] nArray = this.a(a);
        if (this.d(nArray[0], nArray[1])) {
            f.f();
            return;
        }
        if (this.a()) {
            f.f();
            return;
        }
    }

    public int[] a(aj aj2) {
        int[] nArray = new int[2];
        switch (aj2.j) {
            case 0: {
                nArray[0] = aj2.o;
                nArray[1] = aj2.p - aj2.o;
                break;
            }
            case 1: {
                nArray[0] = aj2.o;
                nArray[1] = aj2.p + aj2.o;
                break;
            }
            case 2: {
                nArray[0] = aj2.o - aj2.n;
                nArray[1] = aj2.p;
                break;
            }
            case 3: {
                nArray[0] = aj2.o + aj2.n;
                nArray[1] = aj2.p;
            }
        }
        return nArray;
    }

    private boolean a() {
        if (a != null) {
            if (f.a.m == 2) {
                q q2 = (q)a;
                if (q2.a != null && !q2.a.equals("") && (g = j.a(q2.a, this)) != null) {
                    f.c();
                    R = q2.s;
                    g.a("main");
                    a = null;
                    return true;
                }
            } else if (f.a.m == 1) {
                al al2 = (al)a;
                if (!al2.p) {
                    e = al2.s;
                    if (al2.a("touch")) {
                        f.c();
                        a = (al)a;
                        a = null;
                        return true;
                    }
                }
            }
            a = null;
        }
        return false;
    }

    public void a(x x2, int n2, int n3, boolean bl) {
        short s2;
        boolean bl2;
        int n4;
        int n5;
        int n6;
        boolean bl3;
        int n7;
        byte by = x2.m;
        short s3 = x2.o;
        short s4 = x2.p;
        short s5 = x2.q;
        short s6 = x2.r;
        short s7 = (short)(s5 / 2);
        short s8 = (short)(s4 - s6);
        int n8 = 0;
        x2.f = true;
        if (n2 != 0) {
            while (n8 < Math.abs(n2)) {
                n7 = Math.max(Math.abs(n2) - n8, 4);
                bl3 = n2 <= 0;
                n6 = bl3 ? 2 : 3;
                n5 = n7 + s7;
                n4 = s3 + (bl3 ? -n5 : n5);
                if (!f.a(s3 - s7 + (bl3 ? -n7 : n7), s8, s5, s6, by)) {
                    s3 = (short)(f[n6 ^ 1] + (bl3 ? s7 : -s7));
                    x2.f = false;
                    x2.l = (byte)-1;
                    break;
                }
                if (by == 5 && ((aj)x2).s == 2) {
                    if (f.a(n4, s8)) {
                        x2.f = false;
                    } else if (f.a(n4, s4)) {
                        x2.f = false;
                    }
                    if (!x2.f) {
                        x2.l = (byte)-1;
                        s3 = (short)(f[n6 ^ 1] + (bl3 ? s7 : -s7));
                        break;
                    }
                } else {
                    bl2 = true;
                    s2 = 1;
                    short s9 = 0;
                    if (!f.b(n4, s8)) {
                        s9 = (short)(f[n6 ^ 1] + (bl3 ? s7 : -s7));
                        x2.f = false;
                        bl2 = false;
                    }
                    if (!f.b(n4, s4)) {
                        s9 = (short)(f[n6 ^ 1] + (bl3 ? s7 : -s7));
                        x2.f = false;
                        s2 = 0;
                    }
                    if (!x2.f) {
                        x2.l = bl2 ? (byte)0 : (s2 != 0 ? (byte)1 : (byte)-1);
                        s3 = s9;
                        break;
                    }
                }
                if (!x2.f) continue;
                s3 = (short)(s3 + (short)(bl3 ? -n7 : n7));
                n8 += Math.abs(n7);
            }
        }
        if (n3 != 0) {
            n8 = 0;
            while (n8 < Math.abs(n3)) {
                n7 = Math.max(Math.abs(n3) - n8, 4);
                bl3 = n3 <= 0;
                n6 = bl3 ? 0 : 1;
                if (!f.a(s3 - s7, s8 + (bl3 ? -n7 : n7), s5, s6, by)) {
                    s4 = (short)(f[n6 ^ 1] + (bl3 ? s6 : (short)0));
                    x2.f = false;
                    x2.l = (byte)-1;
                    break;
                }
                if (by == 5 && ((aj)x2).s == 2) {
                    if (f.a(s3 - s7, s4 + (bl3 ? -n7 - s6 : n7))) {
                        x2.f = false;
                    } else if (f.a(s3 + s7 - 1, s4 + (bl3 ? -n7 - s6 : n7))) {
                        x2.f = false;
                    }
                    if (!x2.f) {
                        x2.l = (byte)-1;
                        s4 = (short)(f[n6 ^ 1] + (bl3 ? s6 : (short)0));
                        break;
                    }
                } else {
                    n5 = 1;
                    n4 = 1;
                    bl2 = true;
                    s2 = 0;
                    if (!f.b(s3 - s7, s4 + (bl3 ? -n7 - s6 : n7))) {
                        s2 = (short)(f[n6 ^ 1] + (bl3 ? s6 : (short)0));
                        x2.f = false;
                        n5 = 0;
                    }
                    if (!f.b(s3, s4 + (bl3 ? -n7 - s6 : n7))) {
                        s2 = (short)(f[n6 ^ 1] + (bl3 ? s6 : (short)0));
                        x2.f = false;
                        n4 = 0;
                    }
                    if (!f.b(s3 + s7 - 1, s4 + (bl3 ? -n7 - s6 : n7))) {
                        s2 = (short)(f[n6 ^ 1] + (bl3 ? s6 : (short)0));
                        x2.f = false;
                        bl2 = false;
                    }
                    if (!x2.f) {
                        x2.l = n5 != 0 && n4 != 0 ? (byte)2 : (bl2 && n4 != 0 ? (byte)3 : (byte)-1);
                        s4 = s2;
                        break;
                    }
                }
                if (!x2.f) continue;
                s4 = (short)(s4 + (short)(bl3 ? -n7 : n7));
                n8 += Math.abs(n7);
            }
        }
        x2.c(s3, s4);
    }

    public boolean d(int n2, int n3) {
        if (i) {
            i = false;
            f.c();
            f.a(i);
            return true;
        }
        if (b != 0) {
            int n4 = p.size();
            int n5 = -1;
            int n6 = -1;
            for (int i2 = 0; i2 < n4; i2 += 4) {
                n5 = (Integer)p.elementAt(i2 + 1) * 16;
                if (!t.a(n2 - f.a.q / 2, n3 - f.a.r, f.a.q, f.a.r, n5, n6 = (Integer)p.elementAt(i2 + 2) * 16, 16, 16)) continue;
                String string = (String)p.elementAt(i2);
                f = j.a(string, this);
                if (f != null) {
                    f.c();
                    f.a((String)p.elementAt(i2 + 3));
                }
                return true;
            }
        }
        return false;
    }

    public void b() {
        if (this.A == 1) {
            switch (b) {
                case 1: {
                    if (!a) break;
                    this.g();
                    if (f.a.b[0] == 0 || c) break;
                    c = true;
                    i i2 = j.a("/npc/npc_jineng.s", af.a);
                    i2.a("main");
                }
            }
            if (r > 0 && (q = (short)(q + 1)) > f * 12) {
                q = 0;
                r = (short)(r - 1);
                f.a(1, 2, o);
            }
            if (s) {
                if ((x = (short)(x + 1)) > y * 12) {
                    s = false;
                    a.b(-f.a.i);
                    f.a.k = (short)5;
                    u = false;
                    f.a.c = false;
                    f.a.a = 3;
                } else {
                    t.b(7, "" + (y - x / 12), af.b - 25, 5, 20, 25, 2000);
                }
            }
        }
    }

    public void i() {
        o = true;
        this.q = true;
        aq aq2 = new aq();
        aq2.b("event");
        try {
            aq2.a(l);
            aq2.c(g);
            aq2.c(h);
            aq2.c(a);
            aq2.c(b);
            aq2.c(c);
            aq2.c(d);
            aq2.c(f.a.o);
            aq2.c(f.a.p);
            aq2.b(f.a.j);
            aq2.c(f.a.k);
            f.r(aq2);
            f.g(aq2);
            aq2.a(j);
            aq2.a(b);
            aq2.a(ad.b);
            aq2.c(d.a);
            if (af.g) {
                aq2.a(af.c);
            } else {
                aq2.a(r);
            }
            aq2.a(p);
            if (p) {
                int n2 = f.size();
                aq2.b(n2);
                for (int i2 = 0; i2 < n2; ++i2) {
                    short[] sArray = (short[])f.elementAt(i2);
                    aq2.c(sArray[0]);
                    aq2.c(sArray[1]);
                    aq2.c(sArray[2]);
                    aq2.c(sArray[3]);
                }
            }
            aq2.a(D);
            aq2.c(af.a);
            aq2.a(s);
            aq2.c(r);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        aq2.b();
        aq2 = null;
    }

    public void j() {
        a = new aq();
        a.b("event");
        ad.b = true;
        this.s = (byte)2;
        f.k();
        this.i(0);
        af.j();
        af.b(this);
    }

    public boolean a(int n2, int n3, int n4, int n5, String string, int n6) {
        String[] stringArray = t.a(string, ',');
        switch (n2) {
            case 1: {
                break;
            }
            case 2: {
                if (!k || n) {
                    return true;
                }
                n4 /= 16;
                n5 /= 16;
                aj aj2 = new aj(this);
                int n7 = t.d(stringArray.length);
                System.out.println("loadEnemyid   " + stringArray[n7]);
                aj2.a(Integer.parseInt(stringArray[n7]));
                aj2.R = (short)(n4 * 16 + 8);
                aj2.S = (short)((n5 + 1) * 16);
                aj2.c(aj2.R, aj2.S);
                aj2.g(4, 4);
                if (aj2.d != 4) {
                    aj2.j = 1;
                    aj2.k = (short)6;
                    aj2.c(j.a("/cxdh.sprite", "/cxdh.png"));
                } else {
                    aj2.a(0, 0, 0);
                }
                aj2.e = 1;
                f.a(aj2);
                break;
            }
            case 3: {
                q q2 = new q(this, 0);
                q2.g = q.c;
                q2.c(n4, n5);
                q2.c = (byte)j.a(q.a[n3], q.b[n3]);
                short[] sArray = q2.c.a();
                q2.q = sArray[2];
                q2.r = sArray[3];
                q2.e(0);
                q2.a = new byte[stringArray.length];
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    q2.a[i2] = (byte)Integer.parseInt(stringArray[i2]);
                }
                f.a(q2);
                break;
            }
            case 4: {
                int n8 = n3;
                this.e(0, n4, n5);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                x x2 = new x(this);
                x2.c(n4, n5);
                x2.c = j.a(stringArray[0], stringArray[1]);
                x2.c.a(n3);
                short[] sArray = x2.c.a();
                x2.q = sArray[2];
                x2.r = sArray[3];
                f.a(x2);
            }
        }
        return true;
    }

    public void a(i i2, String string) {
        if (string.equals("addArrow")) {
            int n2 = i2.e();
            int n3 = i2.e();
            int n4 = i2.e();
            this.e(n2, (n3 + 1) * 16, n4 * 16 + 8);
        } else if (string.equals("addArrowXY")) {
            int n5 = i2.e();
            int n6 = i2.e();
            int n7 = i2.e();
            this.e(n5, n6, n7);
        } else if (string.equals("setNowCamera")) {
            d = (short)(a.e() + af.c);
            c = (short)(a.d() + af.b);
            b = (short)a.e();
            a = (short)a.d();
        } else if (string.equals("setOldCamera")) {
            d = f.a.b;
            c = f.a.a;
            b = 0;
            a = 0;
        } else if (string.equals("addNpcSprite")) {
            String string2 = i2.a();
            String string3 = i2.a();
            int n8 = i2.e();
            al al2 = (al)f.a(n8, a);
            al2.k = j.a(string3, string2);
        } else if (string.equals("drawSun")) {
            A = true;
        } else if (string.equals("bossCartoon")) {
            int n9 = i2.e();
            int n10 = i2.e();
            aj aj2 = (aj)f.a(n10, b);
            if (aj2 != null) {
                aj2.E = (byte)n9;
                aj2.k = 0;
                c = i2;
                i2.a(false);
                r = true;
                x = true;
            }
        } else if (string.equals("getKillEnemy")) {
            i2.g(v);
        } else if (string.equals("getPlayerLevel")) {
            i2.g(f.a.h);
        } else if (string.equals("setPlayerLevel")) {
            a.j(i2.e());
        } else if (string.equals("setDesignation")) {
            B = true;
            f = i2.a();
            e = i2.a();
            F = (short)20;
            a = false;
            r = false;
            f.f();
        } else if (string.equals("setIsBackTown")) {
            n = i2.a();
        } else if (string.equals("getBackTown")) {
            i2.b(n);
        } else if (string.equals("getBackMap")) {
            i2.b(c);
        } else if (string.equals("getBackMapName")) {
            i2.b(b);
        } else if (string.equals("getBackMapKsox")) {
            i2.b(d);
        } else if (string.equals("getBackPlayerX")) {
            i2.g(f);
        } else if (string.equals("getBackPlayerY")) {
            i2.g(g);
        } else if (string.equals("getBackPlayerDir")) {
            i2.g(c);
        } else if (string.equals("backMap")) {
            a = h;
            b = i;
            c = j;
            c = k;
            a.c(f, g);
            f.a.j = c;
            a = true;
            f.a(1);
            f.o();
            n = false;
        } else if (string.equals("saveEvent")) {
            short s2 = f.a.o;
            short s3 = f.a.p;
            f.a.p = (short)((i2.e() + 1) * 16);
            f.a.o = (short)(i2.e() * 16 + 8);
            this.i();
            f.a.o = s2;
            f.a.p = s3;
        } else if (string.equals("removeEvent")) {
            o = false;
            aq.a("event");
        } else if (string.equals("loadEvent")) {
            this.j();
        } else if (string.equals("clearEnemy")) {
            int n11 = i2.e();
            int n12 = b.size();
            for (int i3 = n12 - 1; i3 >= 0; --i3) {
                aj aj3 = (aj)b.elementAt(i3);
                if (aj3.d != n11) continue;
                b.removeElementAt(i3);
            }
            if (n11 == 2) {
                l.removeAllElements();
            }
            m = true;
        } else if (string.equals("setWantTime")) {
            this.j(i2.e());
        } else if (string.equals("setBossAiLevel")) {
            o = (byte)i2.e();
            c = null;
        } else if (string.equals("setBossState")) {
            int n13 = i2.e();
            int n14 = i2.e();
            int n15 = i2.e();
            aj aj4 = (aj)f.a(n15, b);
            aj4.k = (byte)n14;
            aj4.E = (byte)n13;
        } else if (string.equals("setRunBoss")) {
            x = i2.a();
        } else if (string.equals("playerChange")) {
            boolean bl = i2.a();
            if (bl) {
                f.a.c.a = f.a.N;
            } else {
                j.c(f.a.c.a);
                f.a.c.a = 0;
                int n16 = a.d();
                a.e(8);
                a.a(j.a("/sword.sprite", "sword2_0"));
                a.e(n16);
            }
        } else if (string.equals("beginBecome")) {
            this.P = true;
            this.e = i2;
            i2.a(false);
        } else if (string.equals("addMission")) {
            String string4 = i2.a();
            String string5 = i2.a();
            int n17 = i2.e();
            this.a(n17, 1, string5, string4);
        } else if (string.equals("setHintSite")) {
            this.H = (short)(i2.e() * 16 + 8);
            this.G = (short)(i2.e() * 16 + 8);
            this.C = true;
            this.I = (short)20;
        } else if (string.equals("removeMission")) {
            int n18 = i2.e();
            int n19 = g.size();
            for (int i4 = 0; i4 < n19; ++i4) {
                al al3;
                k k2 = (k)g.elementAt(i4);
                if (k2.e != n18) continue;
                if (k2.d != 0 && (al3 = (al)f.a((int)k2.d, a)) != null) {
                    al3.e(null);
                }
                g.removeElementAt(i4);
                break;
            }
        } else if (string.equals("missionIsOver")) {
            int n20 = i2.e();
            i2.b(this.b(n20));
        } else if (string.equals("setMissionFinish")) {
            boolean bl = i2.a();
            int n21 = i2.e();
            k k3 = f.a(n21);
            if (k3 != null) {
                k3.a = bl;
            } else {
                System.out.println("\u4efb\u52a1\u5df2\u5220\u9664  " + n21);
            }
        } else if (string.equals("setMissionLabel")) {
            String string6 = i2.a();
            int n22 = i2.e();
            int n23 = i2.e();
            k k4 = f.a(n23);
            if (k4 != null) {
                k4.a = (byte)n22;
                k4.a = false;
                String[] stringArray = t.a(string6, '|');
                if (stringArray.length == 1) {
                    k4.c = string6;
                } else if (stringArray.length == 2) {
                    k4.c = stringArray[0];
                    k4.d = stringArray[1];
                } else if (stringArray.length == 3) {
                    k4.b = stringArray[0];
                    k4.a = stringArray[1].equals("\u65e0") ? "" : stringArray[1];
                    k4.c = stringArray[2];
                } else {
                    k4.b = stringArray[0];
                    k4.a = stringArray[1].equals("\u65e0") ? "" : stringArray[1];
                    k4.c = stringArray[2];
                    k4.d = stringArray[3];
                }
                k4.c = 0;
                k4.b = 0;
                k4.a = null;
                k4.a = null;
                k4.b = null;
                k4.e = null;
                k4.c = null;
                k4.d = null;
                String string7 = k4.c;
                int n24 = string7.length();
                for (int i5 = 0; i5 < n24 - 4; ++i5) {
                    int n25;
                    if (string7.charAt(i5) == '#') {
                        int n26;
                        n25 = Integer.parseInt(string7.substring(i5 + 1, i5 + 2));
                        byte[] byArray = new byte[n25];
                        for (n26 = 0; n26 < n25; ++n26) {
                            byArray[n26] = (byte)Integer.parseInt(string7.substring(i5 + 2 + n26 * 2, i5 + 4 + n26 * 2));
                        }
                        n26 = Integer.parseInt(string7.substring(i5 + 3 + n25 * 2, i5 + 5 + n25 * 2));
                        this.a(k4, byArray, n26);
                        i5 += 5 + n25 * 2;
                        continue;
                    }
                    if (string7.charAt(i5) == '@') {
                        n25 = Integer.parseInt(string7.substring(i5 + 1, i5 + 3));
                        int n27 = Integer.parseInt(string7.substring(i5 + 4, i5 + 6));
                        this.a(k4, n25, n27);
                        i5 += 6;
                        continue;
                    }
                    if (string7.charAt(i5) != '*') continue;
                    n25 = this.a();
                    this.a(k4, new byte[]{0}, n25);
                    i5 += 6;
                }
            } else {
                System.out.println("\u4efb\u52a1\u5df2\u5220\u9664  " + n23);
            }
        } else if (string.equals("getMissionLabel")) {
            int n28 = i2.e();
            k k5 = f.a(n28);
            if (k5 != null) {
                i2.g(k5.a);
            } else {
                int n29 = h.size();
                for (int i6 = 0; i6 < n29; ++i6) {
                    int n30 = (Integer)h.elementAt(i6);
                    if (n30 != n28) continue;
                    System.out.println("\u5df2\u5b8c\u6210\u4efb\u52a1     " + n28);
                    i2.g(-1);
                    return;
                }
                System.out.println("\u6ca1\u6709\u4efb\u52a1     " + n28);
                i2.g(0);
            }
        } else if (string.equals("setOnlyMission")) {
            h.addElement(new Integer(i2.e()));
        } else if (string.equals("addMissionEnemy")) {
            int n31 = i2.e();
            int n32 = i2.e();
            int n33 = i2.e();
            k k6 = f.a(n33);
            this.a(k6, new byte[]{(byte)n32}, n31);
        } else if (string.equals("addMissionProp")) {
            int n34 = i2.e();
            int n35 = i2.e();
            int n36 = i2.e();
            k k7 = f.a(n36);
            this.a(k7, n35, n34);
        } else if (string.equals("setMissionNpc")) {
            int n37 = i2.e();
            int n38 = i2.e();
            k k8 = f.a(n38);
            if (k8 != null) {
                al al4 = (al)f.a((int)k8.d, a);
                if (al4 != null) {
                    al4.e(null);
                }
                k8.d = (byte)n37;
            } else {
                System.out.println("\u9886\u53d6\u4efb\u52a1     " + n38);
                k8 = new k();
                k8.e = (byte)n38;
                k8.d = (byte)n37;
                k8.a = 0;
                g.addElement(k8);
            }
        } else if (string.equals("setMissionScript")) {
            String string8 = i2.a();
            int n39 = i2.e();
            k k9 = f.a(n39);
            k9.e = string8;
        } else if (string.equals("addPlayerAttribute")) {
            f.a.B = (short)(f.a.B + (short)i2.e());
        } else if (string.equals("addFire")) {
            String string9 = i2.a();
            i = (byte)i2.e();
            B = (short)i2.e();
            int n40 = string9.length();
            e = new byte[n40 / 2];
            for (int i7 = 0; i7 < n40; i7 += 2) {
                f.e[i7 / 2] = string9.substring(i7, i7 + 1).equals("+") ? (byte)(t.a(2, 4) * 10 + t.a(1, 5)) : (byte)Integer.parseInt(string9.substring(i7, i7 + 2));
            }
            h = 0;
            d = 10;
        } else if (string.equals("setIsSave")) {
            ad.b = i2.a();
        } else if (string.equals("getIsSave")) {
            i2.b(ad.b);
        } else if (string.equals("saveTemp")) {
            short s4 = f.a.o;
            short s5 = f.a.p;
            f.a.p = (short)((i2.e() + 1) * 16);
            f.a.o = (short)(i2.e() * 16 + 8);
            f.f(g);
            f.a.o = s4;
            f.a.p = s5;
            t = true;
        } else if (string.equals("delectTemp")) {
            f.g(g);
            t = false;
        } else if (string.equals("setCamera")) {
            d = (short)(i2.e() * 16);
            c = (short)(i2.e() * 16);
            b = (short)(i2.e() * 16);
            a = (short)(i2.e() * 16);
        } else if (string.equals("setCanAttack")) {
            b = i2.a();
        } else if (string.equals("setMachinery")) {
            int n41 = i2.e();
            int n42 = i2.e();
            int n43 = i2.e();
            int n44 = i2.e();
            aj aj5 = null;
            int n45 = b.size();
            for (int i8 = n45 - 1; i8 >= 0; --i8) {
                aj5 = (aj)b.elementAt(i8);
                if (aj5.Q == n44) break;
            }
            if (aj5 == null) {
                af.a("setEnemyCartoon wrong:" + n44);
                return;
            }
            aj5.a(n43, n42, n41);
        } else if (string.equals("searchWay")) {
            int n46 = i2.e();
            int n47 = i2.e();
            f.a.q = true;
            a.e(n47, n46);
            a.l(40);
            i2.a(false);
            b = i2;
        } else if (string.equals("setNpcLayout")) {
            int n48 = i2.e();
            int n49 = i2.e();
            al al5 = (al)f.a(n49, a);
            if (al5 != null) {
                al5.h = (ac)true;
                al5.y = (short)n48;
            }
        } else if (string.equals("setNpcCollision")) {
            int n50 = i2.e();
            int n51 = i2.e();
            int n52 = i2.e();
            al al6 = (al)f.a(n52, a);
            if (al6 != null) {
                al6.q = (short)n51;
                al6.r = (short)n50;
            }
        } else if (string.equals("setEscortNpc")) {
            this.b = (al)f.a(i2.e(), a);
            this.v = this.w = (short)i2.e();
        } else if (string.equals("removeEscortNpc")) {
            f.c(this.b);
            this.b = null;
        } else {
            this.b(i2, string);
        }
    }

    private int a() {
        int n2 = 0;
        int n3 = b.size();
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            aj aj2 = (aj)b.elementAt(i2);
            if (aj2 == null || aj2.g == 0 || aj2.d == 4) continue;
            ++n2;
        }
        return n2;
    }

    private void j(int n2) {
        if (n2 == 0) {
            y = 0;
            s = false;
            x = 0;
        } else {
            y = (short)n2;
            s = true;
            x = 0;
        }
    }

    private void b(i i2, String string) {
        int n2;
        aj aj2;
        if (string.equals("addBldg")) {
            int n3 = i2.e();
            int n4 = i2.e();
            int n5 = i2.e();
            int n6 = i2.e();
            String string2 = i2.a();
            String string3 = i2.a();
            String string4 = i2.a();
            int n7 = i2.e();
            this.a(q.d, n7, string4, string3, string2, n6, n5, n4, n3);
        } else if (string.equals("addGoods")) {
            int n8 = (i2.e() + 1) * 16;
            int n9 = i2.e() * 16 + 8;
            int n10 = i2.e();
            int n11 = i2.e();
            r r2 = r.a(n11, n10, 0);
            r2.c(n9, n8);
            r2.t = (short)n9;
            r2.u = (short)n8;
            f.a(r2);
        } else if (string.equals("isMinusMp")) {
            t.c = i2.a();
        } else if (string.equals("setBldgTarget")) {
            boolean bl = i2.a();
            int n12 = i2.e();
            int n13 = i2.e();
            int n14 = i2.e();
            int n15 = i2.e();
            q q2 = (q)f.a(n15, k);
            if (q2 != null) {
                q2.g = q.f;
                q2.t = (short)n14;
                q2.u = (short)n13;
                q2.n = (byte)n12;
                q2.o = (byte)n12;
                if (!bl) {
                    i2.a(false);
                    c = i2;
                } else {
                    c = null;
                }
            }
        } else if (string.equals("menuIsBack")) {
            ad.h = i2.a();
        } else if (string.equals("setHaveStar")) {
            this.O = i2.a();
        } else if (string.equals("removeEnemy")) {
            f.d(f.a(i2.e(), b));
        } else if (string.equals("addFireArea")) {
            int n16 = i2.e();
            int n17 = i2.e();
            int n18 = i2.e();
            int n19 = i2.e();
            int n20 = i2.e();
            int n21 = i2.e();
            String string5 = i2.a();
            String string6 = i2.a();
            int n22 = i2.e();
            int n23 = n19 + 1 - n21;
            int n24 = n18 + 1 - n20;
            for (int i3 = 0; i3 < n24; ++i3) {
                for (int i4 = 0; i4 < n23; ++i4) {
                    int n25 = (n21 + i4) * 16 + 8;
                    int n26 = (n20 + i3 + 1) * 16;
                    int n27 = n16;
                    if (n16 == -1) {
                        n27 = n26;
                    }
                    this.a(q.d, n22, string6, string5, "", n25, n26, n17, n27);
                }
            }
        } else if (string.equals("setRepetitionSite")) {
            int n28 = i2.e();
            for (int i5 = 0; i5 < n28; ++i5) {
                q.addElement("" + i2.e());
                q.addElement("" + i2.e());
                q.addElement("" + i2.e());
            }
        } else if (string.equals("isDrawALKSBG")) {
            w = i2.a();
            if (!w) {
                j.c(5);
            }
        } else if (string.equals("setRepetitionId")) {
            int n29 = i2.e();
            k = new byte[n29];
            for (int i6 = n29 - 1; i6 >= 0; --i6) {
                f.k[i6] = (byte)i2.e();
            }
        } else if (string.equals("setRepetition")) {
            G = 0;
            v = true;
            j = i2.a();
            z = (short)i2.e();
            F = (byte)i2.e();
            this.f = j.a("/djs.sprite", "djs");
        } else if (string.equals("getRepetitionWin")) {
            i2.b(M);
        } else if (string.equals("longAttackRect")) {
            this.n = (short)i2.e();
            this.m = (short)i2.e();
            this.l = (short)i2.e();
            this.d = 0;
        } else if (string.equals("closeLongRect")) {
            this.d = (byte)-1;
        } else if (string.equals("mapToning")) {
            D = (byte)i2.e();
        } else if (string.equals("setContinuance")) {
            int n30 = i2.e();
            int n31 = i2.e();
            int n32 = i2.e();
            int n33 = i2.e();
            int n34 = n31 + 1 - n33;
            int n35 = n30 + 1 - n32;
            p = true;
            short[] sArray = new short[]{(short)(n33 * 16), (short)(n32 * 16), (short)(n34 * 16), (short)(n35 * 16)};
            if (f == null) {
                f = new Vector();
            }
            f.addElement(sArray);
        } else if (string.equals("addBossBox")) {
            int n36 = i2.e();
            int n37 = i2.e();
            String string7 = i2.a();
            String string8 = i2.a();
            int n38 = i2.e();
            q q3 = new q(this, n38);
            q3.c(n37, n36);
            q3.g = q.e;
            q3.c = (byte)j.a(string8, string7);
            short[] sArray = q3.c.a();
            q3.q = sArray[2];
            q3.r = sArray[3];
            q3.p = 1;
            f.a(q3);
        } else if (string.equals("addBossMoney")) {
            this.A = (short)i2.e();
        } else if (string.equals("addBossPhysic")) {
            int n39 = i2.e();
            this.a = new short[n39];
            this.b = new byte[n39];
            for (int i7 = 0; i7 < n39; ++i7) {
                this.a[i7] = (short)i2.e();
                this.b[i7] = (byte)i2.e();
            }
        } else if (string.equals("addBossWeapon")) {
            int n40 = i2.e();
            this.c = new byte[n40];
            this.b = new short[n40];
            for (int i8 = 0; i8 < n40; ++i8) {
                this.b[i8] = (short)i2.e();
                this.c[i8] = (byte)i2.e();
            }
        } else if (string.equals("addBossRecovery")) {
            int n41 = i2.e();
            this.d = new byte[n41];
            this.c = new short[n41];
            for (int i9 = 0; i9 < n41; ++i9) {
                this.c[i9] = (short)i2.e();
                this.d[i9] = (byte)i2.e();
            }
        } else if (string.equals("setBldgAction")) {
            int n42 = i2.e();
            int n43 = i2.e();
            int n44 = i2.e();
            q q4 = (q)f.a(n44, k);
            if (q4 != null) {
                q4.e(n43);
                q4.p = (byte)n42;
            }
        } else if (string.equals("setNpcNextAction")) {
            int n45 = i2.e();
            int n46 = i2.e();
            al al2 = (al)f.a(n46, a);
            if (al2 != null) {
                al2.J = (byte)n45;
            }
        } else if (string.equals("setMissionEnemy")) {
            int n47 = i2.e();
            int n48 = i2.e();
            aj aj3 = null;
            int n49 = b.size();
            for (int i10 = n49 - 1; i10 >= 0; --i10) {
                aj3 = (aj)b.elementAt(i10);
                if (aj3.Q != n48) continue;
                aj3.k(n47);
            }
        } else if (string.equals("setRevivalEnemy")) {
            int n50 = i2.e();
            int n51 = i2.e();
            aj aj4 = null;
            int n52 = b.size();
            for (int i11 = n52 - 1; i11 >= 0; --i11) {
                aj4 = (aj)b.elementAt(i11);
                if (aj4.Q != n51) continue;
                aj4.c = (byte)n50;
            }
        } else if (string.equals("setNpcCartoonTime")) {
            int n53 = i2.e();
            int n54 = i2.e();
            al al3 = (al)f.a(n54, a);
            if (al3 != null) {
                al3.I = (byte)n53;
            }
        } else if (string.equals("removeBldg")) {
            int n55 = i2.e();
            int n56 = k.size();
            for (int i12 = n56 - 1; i12 >= 0; --i12) {
                q q5 = (q)k.elementAt(i12);
                if (q5.s != n55) continue;
                f.b(q5);
            }
        } else if (string.equals("addNpcEffect")) {
            int n57 = i2.e();
            int n58 = i2.e();
            al al4 = null;
            al4 = n58 == 0 ? a : (al)f.a(n58, a);
            if (al4 != null) {
                this.a(0, 12, al4, n57);
            }
        } else if (string.equals("setNpcCue")) {
            boolean bl = i2.a();
            int n59 = i2.e();
            int n60 = i2.e();
            al al5 = (al)f.a(n60, a);
            if (al5 != null) {
                if (bl) {
                    al5.e(null);
                } else {
                    al5.e(j.a("/tanhao.sprite", "/tanhao.png"));
                    al5.e(n59);
                }
            }
        } else if (string.equals("toMapCue")) {
            f.c(i2.a());
        } else if (string.equals("setBecome")) {
            String string9 = i2.a();
            String string10 = i2.a();
            this.e = !string10.equals("") && !string9.equals("") ? j.a(string10, string9) : null;
            this.Q = true;
        } else if (string.equals("toPropMenu")) {
            af.i();
            af.a.i();
            ad.f = true;
        } else if (string.equals("toGameMenu")) {
            af.i();
        } else if (string.equals("removeMenu")) {
            af.a(af.a);
            af.a.g();
        } else if (string.equals("setMenuKey")) {
            int n61 = i2.e();
            ap.a = 1;
            ad.h = true;
            af.a().keyPressed(ap.a[n61]);
            af.a.d = 0;
            af.a.e();
        } else if (string.equals("setTeachKey")) {
            if (d == null) {
                d = new Vector();
            }
            this.g = a;
            a = true;
            f.a(1);
            this.a((x)a, null, false);
            this.h = i2.a();
            int n62 = i2.e();
            for (int i13 = 0; i13 < n62; ++i13) {
                String string11 = i2.a();
                if (string11.equals("2")) {
                    d.addElement(new Integer(8200));
                    continue;
                }
                if (string11.equals("4")) {
                    d.addElement(new Integer(32800));
                    continue;
                }
                if (string11.equals("6")) {
                    d.addElement(new Integer(65664));
                    continue;
                }
                if (string11.equals("8")) {
                    d.addElement(new Integer(16896));
                    continue;
                }
                if (string11.equals("5")) {
                    d.addElement(new Integer(131136));
                    continue;
                }
                if (string11.equals("*")) {
                    d.addElement(new Integer(2048));
                    continue;
                }
                if (string11.equals("#")) {
                    d.addElement(new Integer(4096));
                    continue;
                }
                if (string11.equals("7")) {
                    d.addElement(new Integer(256));
                    continue;
                }
                if (string11.equals("9")) {
                    d.addElement(new Integer(1024));
                    continue;
                }
                if (!string11.equals("0")) continue;
                d.addElement(new Integer(2));
            }
            this.d = i2;
            i2.a(false);
        } else if (string.equals("setBlackScreen")) {
            w = (byte)i2.e();
            K = (short)i2.e();
            K = (short)(af.c * K / 320);
            D = i2.a();
            if (D) {
                J = 0;
            }
            E = i2.a();
            b = i2;
            i2.a(false);
        } else if (string.equals("playFlash")) {
            G = true;
            f = this.a + i2.e();
            g = Integer.parseInt(i2.a(), 16);
        } else if (string.equals("playSkill")) {
            int n63 = i2.e();
            a.l(3);
            a = new ao(this, a);
            a.a(n63);
            f.a.g = f.a.c == 0 ? (byte)0 : (byte)4;
        } else if (string.equals("enemyPlaySkill")) {
            int n64 = i2.e();
            int n65 = i2.e();
            aj aj5 = (aj)f.a(n65, b);
            if (aj5 == null) {
                af.a("enemyVector id null:" + n65);
            } else {
                aj5.l(3);
                a = new ao(this, aj5);
                a.a(n64);
                this.a(a);
            }
        } else if (string.equals("setEnemyAi")) {
            int n66 = i2.e();
            int n67 = b.size();
            for (int i14 = n67 - 1; i14 >= 0; --i14) {
                aj aj6 = (aj)b.elementAt(i14);
                aj6.i = (byte)n66;
            }
        } else if (string.equals("npcPlaySkill")) {
            int n68 = i2.e();
            int n69 = i2.e();
            al al6 = (al)f.a(n69, a);
            if (al6 == null) {
                af.a("normalNpcVector id null:" + n69);
            } else {
                a = new ao(this, al6);
                a.a(n68);
                this.a(a);
            }
        } else if (string.equals("drawPlaerState")) {
            F = i2.a();
        } else if (string.equals("addBox")) {
            int n70 = i2.e();
            int n71 = i2.e();
            String string12 = i2.a();
            int n72 = i2.e();
            int n73 = i2.e();
            int n74 = p.c(n73);
            if (n74 == 2) {
                return;
            }
            q q6 = new q(this, n73);
            q6.c(n71 * 16 + 8, (n70 + 1) * 16);
            q6.g = (byte)n72;
            q6.c = (byte)j.a(q.a[n72], q.b[n72]);
            q6.a = string12;
            q6.q = (short)20;
            q6.r = (short)10;
            if (n74 == 0) {
                q6.e(0);
                f.a(q6);
            } else if (n74 == 1) {
                q6.e(1);
                f.a(q6);
            }
        } else if (string.equals("openBox")) {
            int n75 = i2.e();
            int n76 = i2.e();
            p.c(n76, n75);
            q q7 = (q)f.a(n76, k);
            if (q7 != null) {
                if (n75 == 1) {
                    q7.e(1);
                } else if (n75 == 2) {
                    f.b(q7);
                }
            } else {
                af.a("openBox :" + n76 + "\u6ca1\u6709\u627e\u5230");
            }
        } else if (string.equals("setMapView")) {
            int n77 = i2.e();
            int n78 = i2.e();
            P = (short)n78;
            Q = (short)n77;
            f.b(1);
            this.a(i2, true);
        } else if (string.equals("setToView")) {
            int n79 = i2.e();
            int n80 = i2.e();
            P = (short)n80;
            Q = (short)n79;
            int n81 = 16 * P + 8 - af.b / 2;
            int n82 = 16 * Q + 8 - af.c / 2;
            n81 = Math.max(n81, 0);
            n82 = Math.max(n82, 0);
            n81 = Math.min(n81, a.b() * 16 - af.b);
            n82 = Math.min(n82, a.c() * 16 - af.c);
            a.a(n81, n82);
            f.b(1);
            this.a(i2, false);
        } else if (string.equals("addNpc")) {
            int n83 = i2.e();
            int n84 = i2.e();
            int n85 = i2.e();
            String string13 = i2.a();
            String string14 = i2.a();
            String string15 = i2.a();
            int n86 = i2.e();
            al al7 = new al(this);
            al7.s = (short)n86;
            al7.R = (short)(n85 * 16 + 8);
            al7.S = (short)((n84 + 1) * 16);
            al7.c(al7.R, al7.S);
            al7.a(string13);
            al7.c = (byte)j.a(string15, string14);
            al7.j = (ac)((byte)n83);
            al7.q = 20;
            al7.r = 10;
            al7.a(true);
            f.a(al7);
        } else if (string.equals("addEnemy")) {
            if (n) {
                return;
            }
            boolean bl = i2.a();
            int n87 = i2.e();
            int n88 = i2.e();
            int n89 = i2.e();
            int n90 = i2.e();
            int n91 = i2.e();
            this.a(n91, n90, n89, n88, n87, bl);
        } else if (string.equals("getBoxId")) {
            i2.g(R);
        } else if (string.equals("getNpcId")) {
            i2.g(e);
        } else if (string.equals("setViewToEnemy")) {
            boolean bl = i2.a();
            int n92 = i2.e();
            x x2 = f.a(n92, b);
            if (x2 == null) {
                af.a("setViewToNpc id \u9519\u8bef\uff1a" + n92);
                return;
            }
            this.a(x2, i2, bl);
        } else if (string.equals("setViewToNpc")) {
            boolean bl = i2.a();
            int n93 = i2.e();
            x x3 = f.a(n93, a);
            if (x3 == null) {
                af.a("setViewToNpc id \u9519\u8bef\uff1a" + n93);
                return;
            }
            this.a(x3, i2, bl);
        } else if (string.equals("setViewToPlayer")) {
            this.a((x)a, i2, i2.a());
        } else if (string.equals("setViewToGrid")) {
            int n94 = i2.e();
            int n95 = i2.e();
            P = (short)n95;
            Q = (short)n94;
            f.b(1);
            this.a(i2, true);
        } else if (string.equals("setCameraSpeed")) {
            int n96 = i2.e();
            a = (byte)n96;
        } else if (string.equals("setNpcAction")) {
            int n97 = i2.e();
            al al8 = (al)f.a(n97, a);
            if (al8 == null) {
                af.a("setNpcAction wrong:" + n97);
                return;
            }
            al8.a(i2, "setAction");
            al8.l(0);
        } else if (string.equals("setNpcCartoon")) {
            int n98 = i2.e();
            al al9 = (al)f.a(n98, a);
            if (al9 == null) {
                af.a("setNpcCartoon wrong:" + n98);
                return;
            }
            al9.c(i2.e(), i2.e(), i2.e());
            if (al9.s == 19 && al9.D == 16) {
                al9.k = null;
            }
        } else if (string.equals("setEnemyCartoon")) {
            int n99 = i2.e();
            aj aj7 = this.a(n99);
            if (aj7 == null) {
                af.a("setEnemyCartoon wrong:" + n99);
                return;
            }
            aj7.c(i2.e(), i2.e(), i2.e());
        } else if (string.equals("setEnemyDir")) {
            int n100 = i2.e();
            int n101 = i2.e();
            aj aj8 = this.a(n101);
            if (aj8 == null) {
                af.a("setNpcDir wrong:" + n101);
                return;
            }
            aj8.j = (byte)n100;
            aj8.a(true);
        } else if (string.equals("setNpcFlash")) {
            int n102 = i2.e();
            al al10 = (al)f.a(n102, a);
            if (al10 == null) {
                af.a("setNpcAction wrong:" + n102);
                return;
            }
            al10.p = i2.a();
            al10.L = (byte)i2.e();
            al10.K = 0;
            al10.o = i2.a();
            al10.k = null;
        } else if (string.equals("setPlayerCartoon")) {
            a.c(i2.e(), i2.e(), i2.e());
        } else if (string.equals("setNpcRoute")) {
            int n103 = i2.e();
            al al11 = (al)f.a(n103, a);
            if (al11 == null) {
                af.a("setNpcRoute wrong:" + n103);
                return;
            }
            al11.a(i2, "setRoute");
        } else if (string.equals("addNpcSaunter")) {
            int n104;
            int n105 = i2.e();
            byte[] byArray = new byte[n105];
            for (n104 = 0; n104 < n105; ++n104) {
                byArray[n104] = (byte)i2.e();
            }
            n104 = i2.e();
            String string16 = i2.a();
            int n106 = i2.e();
            al al12 = (al)f.a(n106, a);
            if (al12 == null) {
                af.a("setNpcSaunter wrong:" + n106);
                return;
            }
            al12.a(string16, n104, byArray);
        } else if (string.equals("setEnemyAction")) {
            int n107 = i2.e();
            aj aj9 = (aj)f.a(n107, b);
            if (aj9 == null) {
                af.a("setEnemyAction wrong:" + n107);
                return;
            }
            aj9.a(i2, "setAction");
            aj9.l(0);
        } else if (string.equals("setEnemyRoute")) {
            int n108 = i2.e();
            aj aj10 = this.a(n108);
            if (aj10 == null) {
                af.a("setEnemyRoute wrong:" + n108);
                return;
            }
            aj10.a(i2, "setRoute");
        } else if (string.equals("setEnemySpeed")) {
            int n109 = i2.e();
            aj aj11 = this.a(n109);
            if (aj11 == null) {
                af.a("setNpcSpeed id wrong:" + n109);
                return;
            }
            aj11.a(i2, "setSpeed");
        } else if (string.equals("addEnemyEffect")) {
            int n110 = i2.e();
            int n111 = i2.e();
            aj aj12 = this.a(n111);
            if (aj12 != null) {
                this.a(0, 12, aj12, n110);
            }
        } else if (string.equals("setEnemyFlash")) {
            int n112 = i2.e();
            aj aj13 = this.a(n112);
            if (aj13 != null) {
                aj13.p = i2.a();
                aj13.L = (byte)i2.e();
                aj13.K = 0;
                aj13.o = i2.a();
            }
        } else if (string.equals("setControl")) {
            boolean bl = i2.a();
            if (!bl) {
                a = false;
            } else {
                a = true;
                f.a(1);
                this.a((x)a, i2, false);
            }
        } else if (string.equals("loadMap")) {
            String string17 = i2.a();
            this.a(string17, i2);
        } else if (string.equals("setPlayerTo")) {
            boolean bl = i2.a();
            int n113 = i2.e();
            int n114 = i2.e();
            f.a(n114, n113);
            if (!bl) {
                f.o();
            }
        } else if (string.equals("setPlayerSite")) {
            int n115 = i2.e();
            int n116 = i2.e();
            a.c(n116, n115);
            f.o();
        } else if (string.equals("setNpcSite")) {
            int n117 = i2.e();
            int n118 = i2.e();
            int n119 = i2.e();
            al al13 = (al)f.a(n119, a);
            if (al13 != null) {
                al13.c(n118 * 16 + 8, (n117 + 1) * 16);
            }
        } else if (string.equals("setEnemySite")) {
            int n120 = i2.e();
            int n121 = i2.e();
            int n122 = i2.e();
            aj aj14 = null;
            int n123 = b.size();
            for (int i15 = n123 - 1; i15 >= 0; --i15) {
                aj14 = (aj)b.elementAt(i15);
                if (aj14.Q == n122) break;
            }
            if (aj14 == null) {
                af.a("setEnemyCartoon wrong:" + n122);
                return;
            }
            aj14.c(n121 * 16 + 8, (n120 + 1) * 16);
        } else if (string.equals("setNpcAlive")) {
            boolean bl = i2.a();
            int n124 = i2.e();
            al al14 = (al)f.a(n124, a);
            if (al14 != null) {
                al14.g = bl ? 1 : 0;
            }
        } else if (string.equals("getPlayerMapX")) {
            i2.g(a.b());
        } else if (string.equals("getPlayerMapY")) {
            i2.g(a.c());
        } else if (string.equals("setPlayerAction")) {
            int n125 = i2.e();
            a.e(n125);
            a.l(0);
        } else if (string.equals("setPlayerAlive")) {
            f.a.g = i2.a() ? 1 : 0;
        } else if (string.equals("setPlayerRoute")) {
            this.g = a;
            a = false;
            a.a(i2, "setRoute");
        } else if (string.equals("setNpcLook")) {
            int n126 = i2.e();
            int n127 = i2.e();
            this.b(n127, n126);
        } else if (string.equals("closeNpcLook")) {
            int n128 = i2.e();
            al al15 = (al)f.a(n128, a);
            if (al15 == null) {
                af.a("closeNpcLook id wrong:" + n128);
                return;
            }
            al15.d(null);
        } else if (string.equals("setEnemyLook")) {
            int n129 = i2.e();
            int n130 = i2.e();
            this.c(n130, n129);
        } else if (string.equals("closeEnemyLook")) {
            int n131 = i2.e();
            aj aj15 = null;
            int n132 = b.size();
            for (int i16 = n132 - 1; i16 >= 0; --i16) {
                aj15 = (aj)b.elementAt(i16);
                if (aj15.Q == n131) break;
            }
            if (aj15 != null) {
                aj15.d(null);
            }
        } else if (string.equals("isHaveEnemy")) {
            int n133 = i2.e();
            aj aj16 = null;
            int n134 = b.size();
            for (int i17 = n134 - 1; i17 >= 0; --i17) {
                aj16 = (aj)b.elementAt(i17);
                if (aj16.Q != n133) continue;
                i2.b(true);
                return;
            }
            i2.b(false);
        } else if (string.equals("setPlayerLook")) {
            int n135 = i2.e();
            this.b(0, n135);
        } else if (string.equals("closePlayerLook")) {
            if (a != null) {
                a.d(null);
            }
        } else if (string.equals("addScriptTile")) {
            int n136 = i2.e();
            int n137 = i2.e();
            String string18 = i2.a();
            this.a(string18, n137, n136, "main");
        } else if (string.equals("addMoreScript")) {
            int n138 = i2.e();
            int n139 = i2.e();
            int n140 = i2.e();
            int n141 = i2.e();
            String string19 = i2.a();
            int n142 = n139 + 1 - n141;
            int n143 = n138 + 1 - n140;
            for (int i18 = 0; i18 < n143; ++i18) {
                for (int i19 = 0; i19 < n142; ++i19) {
                    this.a(string19, n141 + i19, n140 + i18, "main");
                }
            }
        } else if (string.equals("delectScriptTile")) {
            this.a(i2.a());
        } else if (string.equals("addTouchScript")) {
            int n144 = i2.e();
            int n145 = i2.e();
            int n146 = i2.e();
            int n147 = i2.e();
            String string20 = i2.a();
            int n148 = n145 + 1 - n147;
            int n149 = n144 + 1 - n146;
            for (int i20 = 0; i20 < n149; ++i20) {
                for (int i21 = 0; i21 < n148; ++i21) {
                    this.a(a, n147 + i21, n146 + i20, string20);
                }
            }
        } else if (string.equals("delectTouchScript")) {
            this.b(i2.a());
        } else if (string.equals("setTouchName")) {
            a = i2.a();
        } else if (string.equals("hideEnemy")) {
            j = false;
            m = true;
        } else if (string.equals("showEnemy")) {
            j = true;
            m = true;
        } else if (string.equals("setLoadEnemy")) {
            k = i2.a();
        } else if (string.equals("moveNpcTo")) {
            int n150 = i2.e();
            al al16 = (al)f.a(n150, a);
            if (al16 == null) {
                af.a("moveNpcTo id wrong:" + n150);
                return;
            }
            al16.a(i2, "moveTo");
        } else if (string.equals("movePlayerTo")) {
            a.a(i2, "moveTo");
        } else if (string.equals("setNpcSpeed")) {
            int n151 = i2.e();
            al al17 = (al)f.a(n151, a);
            if (al17 == null) {
                af.a("setNpcSpeed id wrong:" + n151);
                return;
            }
            al17.a(i2, "setSpeed");
        } else if (string.equals("setPlayerSpeed")) {
            int n152 = i2.e();
            int n153 = i2.e();
            a.g(n153, n152);
        } else if (string.equals("clearMemory")) {
            t.a(i2);
            this.l();
        } else if (string.equals("saveRMS")) {
            int n154 = i2.e();
            f.f(n154);
        } else if (string.equals("loadRMS")) {
            int n155 = i2.e();
            t.a(i2);
            this.a(n155);
        } else if (string.equals("isHaveRMS")) {
            int n156 = i2.e();
            aq aq2 = new aq();
            boolean bl = aq2.a("record" + n156, 1);
            aq2 = null;
            i2.b(bl);
        } else if (string.equals("removeNpc")) {
            int n157 = i2.e();
            x x4 = f.a(n157, a);
            if (x4 != null) {
                f.c(x4);
            }
        } else if (string.equals("wearEquip")) {
            int n158 = i2.e();
            int n159 = i2.e();
            int n160 = i2.e();
            int n161 = i2.e();
            r r3 = r.a(n161, n160, n159);
            int n162 = 0;
            if (n161 == 0) {
                n162 = 1;
                if (!r.a) {
                    r.a(r3, n158);
                }
            }
            r.b(r.c[n162]);
            r.a(a, n162, r3);
        } else if (string.equals("doffEquip")) {
            int n163 = i2.e();
            int n164 = 0;
            if (n163 == 0) {
                n164 = 1;
            }
            r.b(r.c[n164]);
            r.a(a, n164, null);
        } else if (string.equals("showMapName")) {
            f.d(i2.a());
        } else if (string.equals("getEnemyHp")) {
            s = (short)i2.e();
            short s2 = (short)i2.e();
            b = (aj)f.a((int)s2, b);
            if (b != null) {
                f.b.m = (short)(f.b.i * s / 100);
                h = i2;
                i2.a(false);
            } else {
                i2.b(false);
            }
        } else if (string.equals("getNowEnemyHp")) {
            short s3 = (short)i2.e();
            aj aj17 = (aj)f.a((int)s3, b);
            i2.g(aj17.k * 100 / aj17.i);
            if (aj17 == null) {
                af.a("enemyVector id null:" + s3);
            }
        } else if (string.equals("getNowEnemyNum")) {
            i2.g(b.size());
        } else if (string.equals("getEnemyNum")) {
            t = (short)i2.e();
            if (t < 0) {
                t = 0;
            }
            h = i2;
            i2.a(false);
        } else if (string.equals("addExp")) {
            a.d(i2.e());
        } else if (string.equals("upgrade")) {
            int n165 = i2.e();
            for (int i22 = 0; i22 < n165; ++i22) {
                a.c();
            }
            f.a.k = true;
        } else if (string.equals("revertHp")) {
            int n166 = i2.e();
            a.b(f.a.i * n166 / 100);
        } else if (string.equals("revertMp")) {
            int n167 = i2.e();
            a.c(f.a.j * n167 / 100);
        } else if (string.equals("hpIsFull")) {
            i2.b(f.a.k == f.a.i);
        } else if (string.equals("mpIsFull")) {
            i2.b(f.a.l == f.a.j);
        } else if (string.equals("minusEnemyHp")) {
            int n168 = i2.e();
            if (n168 == 100) {
                b.removeAllElements();
                f.a(j);
                return;
            }
            int n169 = b.size();
            for (int i23 = 0; i23 < n169; ++i23) {
                aj aj18 = (aj)b.elementAt(i23);
                if (aj18 == null || f.a((x)aj18)) continue;
                aj18.b(-aj18.i * n168 / 100);
            }
        } else if (string.equals("setInvincibility")) {
            f.a.a = (short)i2.e();
        } else if (string.equals("addAttribute")) {
            int n170 = i2.e();
            a.i(n170);
            a.h(n170);
            a.g(n170);
            a.f(n170);
        } else if (string.equals("addForce")) {
            int n171 = i2.e();
            a.h(n171);
        } else if (string.equals("addCelerity")) {
            int n172 = i2.e();
            a.g(n172);
        } else if (string.equals("addStamina")) {
            int n173 = i2.e();
            a.i(n173);
        } else if (string.equals("addEquipPro")) {
            int n174 = i2.e();
            if (r.c[1] != null) {
                r.c[1].a(n174);
            }
        } else if (string.equals("addEquipLevel")) {
            if (r.c[1] != null) {
                r.c[1].b();
            }
        } else if (string.equals("tremorScreen")) {
            f.a(1, 2, i2.e());
        } else if (string.equals("cycleTremor")) {
            this.d(i2.e(), i2.e(), i2.e());
        } else if (string.equals("clearRes")) {
            f.a.b = new byte[2];
            r.c = new r[2];
        } else if (string.equals("addPlayerSkill")) {
            int n175 = i2.e();
            f.a.b[i2.e()] = (byte)n175;
        } else if (string.equals("getPlayerHp")) {
            u = (short)i2.e();
            h = i2;
            i2.a(false);
        } else if (string.equals("addEnemyHp")) {
            int n176 = i2.e();
            int n177 = i2.e();
            aj aj19 = (aj)f.a(n177, b);
            if (aj19 == null) {
                af.a("enemyVector id null:" + n177);
            } else {
                aj19.b(aj19.i * n176 / 100);
            }
        } else if (string.equals("addEnemyAttack")) {
            int n178 = i2.e();
            int n179 = i2.e();
            aj aj20 = (aj)f.a(n179, b);
            if (aj20 == null) {
                af.a("enemyVector id null:" + n179);
            } else {
                aj20.v = (byte)(aj20.v + aj20.v * n178 / 100);
            }
        } else if (string.equals("initPlayer")) {
            a.a();
        } else if (string.equals("isEnemyRun")) {
            r = i2.a();
        } else if (string.equals("setNpcDir")) {
            int n180 = i2.e();
            int n181 = i2.e();
            al al18 = (al)f.a(n181, a);
            if (al18 == null) {
                af.a("setNpcDir wrong:" + n181);
                return;
            }
            al18.j = (ac)((byte)n180);
            al18.a(true);
        } else if (string.equals("setPlayerDir")) {
            f.a.j = (byte)i2.e();
            a.a(true);
        } else if (string.equals("setPlayerInv")) {
            f.a.b = i2.a();
        } else if (string.equals("setEnemyInv")) {
            int n182 = i2.e();
            aj aj21 = (aj)f.a(n182, b);
            if (aj21 == null) {
                af.a("enemyVector id null:" + n182);
            } else {
                System.out.println("enemy.mostHp    " + aj21.i);
                aj21.b = i2.a();
            }
        } else if (string.equals("setBossDead") && (aj2 = (aj)f.a(n2 = i2.e(), b)) == null) {
            af.a("enemyVector id null:" + n2);
        }
    }

    private void d(int n2, int n3, int n4) {
        q = 0;
        f.a(1, 2, n2);
        p = r = (short)n3;
        f = (byte)n4;
    }

    private void a(byte by, int n2, String string, String string2, String string3, int n3, int n4, int n5, int n6) {
        q q2 = new q(this, n2);
        q2.g = by;
        q2.c(n3, n4);
        q2.a = string3;
        q2.c = (byte)j.a(string, string2);
        short[] sArray = q2.c.a();
        q2.q = sArray[2];
        q2.r = sArray[3];
        q2.e(n5);
        if (n6 != n4) {
            q2.h = true;
            q2.y = (short)n6;
        }
        f.a(q2);
    }

    private void a(int n2, int n3, int n4, int n5, int n6, boolean bl) {
        aj aj2 = new aj(this);
        aj2.a(n2);
        aj2.Q = (short)n3;
        aj2.R = (short)(n4 * 16 + 8);
        aj2.S = (short)((n5 + 1) * 16);
        aj2.c(aj2.R, aj2.S);
        aj2.j = (byte)n6;
        if (bl) {
            aj2.k = (short)6;
            aj2.c(j.a("/cxdh.sprite", "/cxdh.png"));
        } else {
            aj2.a(true);
        }
        if (v) {
            aj2.i = (short)(aj2.i * z / 100 + aj2.i);
            aj2.v = (byte)(aj2.v * z / 100 + aj2.v);
            aj2.z = (short)(aj2.z * z / 100 + aj2.z);
            aj2.k = aj2.i;
            if (this.g[0] == 0) {
                this.g[0] = (short)n2;
            } else if (this.g[1] == 0) {
                this.g[1] = (short)n2;
            }
        }
        f.a(aj2);
    }

    private aj a(int n2) {
        int n3 = b.size();
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            aj aj2 = (aj)b.elementAt(i2);
            if (aj2.Q != n2) continue;
            return aj2;
        }
        return null;
    }

    private void a(int n2, int n3, String string, String string2) {
        k k2 = f.a(n2);
        if (k2 == null) {
            k2 = new k();
            k2.e = (byte)n2;
            k2.a = (byte)n3;
            k2.b = string;
            k2.c = string2;
            g.addElement(k2);
            System.out.println("\u6dfb\u52a0\u4efb\u52a1---id" + n2);
        } else {
            k2.e = (byte)n2;
            k2.a = (byte)n3;
            k2.b = string;
            k2.c = string2;
        }
    }

    private void e(int n2, int n3, int n4) {
        x x2 = new x(this);
        x2.c(n4, n3);
        x2.c = n2 == 1 ? j.a("/dtcs.sprite", "/dtcs_p0") : j.a("/dtcs.sprite", "/dtcs.png");
        x2.s = (short)n2;
        x2.h = true;
        x2.y = 0;
        f.b(x2);
    }

    private void a(k k2, int n2, int n3) {
        k2.c = (byte)(k2.c + 1);
        if (k2.e == null) {
            k2.e = new byte[0];
            k2.c = new byte[0];
            k2.d = new byte[0];
        }
        byte[] byArray = k2.e;
        byte[] byArray2 = k2.c;
        byte[] byArray3 = k2.d;
        k2.e = new byte[k2.c];
        k2.c = new byte[k2.c];
        k2.d = new byte[k2.c];
        System.arraycopy(byArray, 0, k2.e, 0, byArray.length);
        System.arraycopy(byArray2, 0, k2.c, 0, byArray2.length);
        System.arraycopy(byArray3, 0, k2.d, 0, byArray3.length);
        k2.e[k2.c - 1] = (byte)n2;
        k2.c[k2.c - 1] = (byte)r.a(3, n2);
        k2.d[k2.c - 1] = (byte)n3;
    }

    private void a(k k2, byte[] byArray, int n2) {
        k2.b = (byte)(k2.b + 1);
        if (k2.a == null) {
            k2.a = new byte[0][0];
            k2.a = new byte[0];
            k2.b = new byte[0];
        }
        byte[][] byArray2 = k2.a;
        byte[] byArray3 = k2.a;
        byte[] byArray4 = k2.b;
        k2.a = new byte[k2.b][];
        k2.a = new byte[k2.b];
        k2.b = new byte[k2.b];
        System.arraycopy(byArray2, 0, k2.a, 0, byArray2.length);
        System.arraycopy(byArray3, 0, k2.a, 0, byArray3.length);
        System.arraycopy(byArray4, 0, k2.b, 0, byArray4.length);
        k2.a[k2.b - 1] = byArray;
        k2.a[k2.b - 1] = 0;
        k2.b[k2.b - 1] = (byte)n2;
    }

    private boolean b(int n2) {
        k k2 = f.a(n2);
        if (k2 != null) {
            if (k2.b != 0) {
                int n3 = 0;
                for (int i2 = 0; i2 < k2.b; ++i2) {
                    if (k2.a[i2] < k2.b[i2]) continue;
                    ++n3;
                }
                return n3 == k2.b;
            }
            if (k2.c != 0) {
                int n4 = 0;
                for (int i3 = 0; i3 < k2.c; ++i3) {
                    if (k2.c[i3] < k2.d[i3]) continue;
                    ++n4;
                }
                return n4 == k2.c;
            }
            return k2.a;
        }
        return false;
    }

    public static k a(int n2) {
        int n3 = g.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            k k2 = (k)g.elementAt(i2);
            if (k2.e != n2) continue;
            return k2;
        }
        return null;
    }

    public static void c(int n2) {
        int n3 = g.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            k k2 = (k)g.elementAt(i2);
            if (k2.b <= 0) continue;
            int n4 = 0;
            for (int i3 = 0; i3 < k2.b; ++i3) {
                for (int i4 = 0; i4 < k2.a[i3].length; ++i4) {
                    if (k2.a[i3][i4] != n2 && k2.a[i3][i4] != 0) continue;
                    int n5 = i3;
                    k2.a[n5] = (byte)(k2.a[n5] + 1);
                }
                if (k2.a[i3] < k2.b[i3]) continue;
                ++n4;
            }
            if (n4 != k2.b) continue;
            if (!f.a(k2)) break;
            k2.b = 0;
            k2.a = null;
            k2.a = null;
            k2.b = null;
            break;
        }
    }

    public static void a(r r2, boolean bl) {
        if (r2.a != 3) {
            return;
        }
        int n2 = g.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            k k2 = (k)g.elementAt(i2);
            if (k2.c <= 0) continue;
            int n3 = 0;
            for (int i3 = 0; i3 < k2.c; ++i3) {
                if (k2.e[i3] != r2.s) continue;
                if (bl) {
                    int n4 = i3;
                    k2.c[n4] = (byte)(k2.c[n4] + 1);
                } else {
                    int n5 = i3;
                    k2.c[n5] = (byte)(k2.c[n5] - 1);
                }
                if (k2.c[i3] < k2.d[i3]) continue;
                ++n3;
            }
            if (n3 != k2.c) continue;
            f.a(k2);
            break;
        }
    }

    public static boolean a(k k2) {
        i i2 = null;
        if (!k2.e.equals("")) {
            if (k2.e.endsWith(".s")) {
                i2 = j.a(k2.e, af.a);
                if (i2 != null) {
                    i2.a("main");
                    return true;
                }
            } else {
                i2 = j.a("/npc/npc_finish.s", af.a);
                if (i2 != null) {
                    i2.a(k2.e);
                    return true;
                }
            }
        }
        return false;
    }

    public void a(String string, i i2) {
        g = string;
        this.i(0);
        this.s = 1;
        ae.b = true;
        af.b(this);
        b = i2;
        if (b != null) {
            b.a(false);
        }
    }

    public void b(int n2, int n3) {
        al al2 = null;
        al2 = n2 == 0 ? a : (al)f.a(n2, a);
        if (al2 != null) {
            al2.d(j.a("/look.sprite", "/look.png"));
            al2.m(n3);
        }
    }

    public void c(int n2, int n3) {
        aj aj2 = null;
        int n4 = b.size();
        for (int i2 = n4 - 1; i2 >= 0; --i2) {
            aj2 = (aj)b.elementAt(i2);
            if (aj2.Q == n2) break;
        }
        if (aj2 != null) {
            aj2.d(j.a("/look.sprite", "/look.png"));
            aj2.m(n3);
        }
    }

    public static void c(x x2) {
        a.removeElement(x2);
        m = true;
    }

    public static void b(q q2) {
        k.removeElement(q2);
        m = true;
    }

    public static void d(x x2) {
        if (x2 != null) {
            aj aj2 = (aj)x2;
            if (aj2.d == 3) {
                j.c(x2.c.a);
                switch (aj2.i) {
                    case 1: {
                        break;
                    }
                    case 2: {
                        break;
                    }
                    case 3: {
                        break;
                    }
                    case 4: {
                        j.c(54);
                        j.c(55);
                        j.c(56);
                        break;
                    }
                    case 5: {
                        j.c(142);
                        j.c(143);
                        j.c(133);
                        break;
                    }
                    case 6: {
                        j.c(1);
                    }
                }
            }
            b.removeElement(x2);
            m = true;
        }
    }

    public static void d(int n2) {
        int n3 = i.size();
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            String string = (String)i.elementAt(i2);
            if (!string.equals("" + n2)) continue;
            return;
        }
        i.addElement("" + n2);
    }

    public static void k() {
        int n2;
        t.c = true;
        a.removeAllElements();
        k.removeAllElements();
        if (!n) {
            b.removeAllElements();
        }
        n.removeAllElements();
        p.removeAllElements();
        o.removeAllElements();
        c.removeAllElements();
        m.removeAllElements();
        l.removeAllElements();
        if (i != null) {
            n2 = i.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = Integer.parseInt((String)i.elementAt(i2));
                j.c(n3);
            }
            i.removeAllElements();
        }
        if (a != null) {
            for (n2 = 0; n2 < a.length; ++n2) {
                if (a[n2] == null || f.a[n2].m == 3) continue;
                f.a[n2] = null;
            }
        }
        g = null;
        f = null;
        i = false;
        a = null;
        t = (short)-1;
        b = null;
        u = (short)-1;
        e = new Vector();
        a = new byte[0];
        E = false;
        G = false;
        c = null;
        F = true;
        e = null;
        d = 0;
        a = null;
        a = null;
        j.d();
        an.a.clear();
        for (n2 = 0; n2 < ao.a.length; ++n2) {
            j.c(j.a(ao.a[n2]));
        }
        if (!n) {
            p = false;
            f = null;
        }
        c = null;
        v = false;
        f.D();
        a = null;
        a = null;
        ao.a.clear();
    }

    public void l() {
        this.i(2);
        this.s = 1;
        b = 0;
        if (a != null) {
            a.b();
            a = null;
        }
        a = null;
        f.k();
        b = null;
    }

    public static void a(int n2, int n3, int n4) {
        E = (byte)n2;
        e = (byte)n3;
        b = n4;
        o = (short)b;
    }

    public void d() {
        int n2;
        int n3;
        short s2;
        int n4;
        this.e();
        for (n4 = 0; n4 < a.length; ++n4) {
            f.a[n4][0] = (short)(f.a.o + (n4 < 2 ? 0 : 1) * ((n4 == 2 ? -1 : 1) * 30));
            f.a[n4][1] = (short)(f.a.p + (n4 < 2 ? 1 : 0) * ((n4 == 0 ? -1 : 1) * 24));
        }
        if (r.b) {
            n4 = 0;
            s2 = -1;
            if (f.a.k <= f.a.i / 5) {
                n4 = 1;
                s2 = 9;
            } else if (f.a.l <= f.a.j / 5) {
                n4 = 1;
                s2 = 8;
            }
            if (n4 != 0) {
                for (n3 = 0; n3 < r.b.length; ++n3) {
                    if (r.b[n3] == null || r.b[n3].b != s2) continue;
                    r.a(a, r.b[n3]);
                    for (n2 = 0; n2 < a.length; ++n2) {
                        if (a[n2] != r.b[n3]) continue;
                        f.a[n2] = null;
                        break;
                    }
                    r.c(n3);
                    n4 = 0;
                    break;
                }
                if (n4 != 0 && s2 == 9) {
                    for (n3 = 0; n3 < r.b.length; ++n3) {
                        if (r.b[n3] == null || r.b[n3].b != 10) continue;
                        r.a(a, r.b[n3]);
                        for (n2 = 0; n2 < a.length; ++n2) {
                            if (a[n2] != r.b[n3]) continue;
                            f.a[n2] = null;
                            break;
                        }
                        r.c(n3);
                        break;
                    }
                }
            }
        }
        if (p) {
            n4 = f.size();
            for (n3 = 0; n3 < n4; ++n3) {
                short[] sArray = (short[])f.elementAt(n3);
                if (!f.a.c || !t.a(f.a.o, f.a.p, 1, 1, sArray[0], sArray[1], sArray[2], sArray[3])) continue;
                a.b(-1);
                a.a(-1, false);
                f.a.a = 5;
                f.a.c = false;
                if (f.a.k > 0) continue;
                f.a.k = (short)5;
            }
        }
        if (a != null) {
            a.a();
            this.y();
        }
        n4 = 100;
        s2 = 100;
        if (a != null) {
            for (n3 = 0; n3 < a.length; ++n3) {
                if (a[n3] == null || f.a[n3].m == 7 || !f.a[n3].g || f.a[n3].m == 5 && !r || f.a[n3].m == 5 && ((aj)f.a[n3]).d != 3 && f.a[n3].k != 30 && !t.a(f.a[n3].o, f.a[n3].p, 1, 1, a.d() - n4, a.e() - s2, af.b + n4 * 2, af.c + s2 * 2)) continue;
                a[n3].e();
            }
        }
        this.x();
        this.B();
        this.C();
        this.A();
        this.z();
        this.w();
        this.v();
        if (a != null) {
            for (n3 = 0; n3 < a.length; ++n3) {
                if (a[n3] == null) continue;
                n2 = a[n3].size();
                for (int i2 = n2 - 1; i2 >= 0; --i2) {
                    ac ac2 = (ac)a[n3].elementAt(i2);
                    ac2.a();
                    if (!ac2.c()) continue;
                    a[n3].removeElementAt(i2);
                }
            }
        }
    }

    private void v() {
        if (v) {
            if (this.f != null) {
                this.f.a();
                this.f.a(af.b / 2, af.c / 2, 2000);
                if (this.f.b()) {
                    this.f = null;
                }
                return;
            }
            if (b.size() == 0) {
                if ((G = (byte)(G + 1)) > F) {
                    this.b(true);
                    return;
                }
                short s2 = 0;
                short[] sArray = new short[3];
                int n2 = q.size();
                for (int i2 = 0; i2 < n2; i2 += 3) {
                    sArray[2] = (short)Integer.parseInt((String)q.elementAt(i2));
                    sArray[1] = (short)Integer.parseInt((String)q.elementAt(i2 + 1));
                    sArray[0] = (short)Integer.parseInt((String)q.elementAt(i2 + 2));
                    s2 = this.g[1] != 0 ? this.g[t.d(this.g.length)] : k[t.d(k.length)];
                    this.a((int)s2, 0, (int)sArray[0], (int)sArray[1], sArray[2], true);
                }
                this.g = new short[2];
            }
        }
    }

    public void b(boolean bl) {
        M = bl;
        v = false;
        q.removeAllElements();
        k = null;
        i i2 = j.a(j, this);
        i2.a("main");
    }

    public void c(boolean bl) {
        n = bl;
        if (n) {
            b = h;
            c = g;
            d = d.a;
            f = f.a.o;
            g = f.a.p;
            h = a;
            i = b;
            j = c;
            k = d;
            c = (byte)f.a.j;
        }
        i i2 = j.a("/npc/backTown.s", this);
        i2.a("main");
    }

    private void w() {
        int n2 = k.size();
        for (int i2 = n2 - 1; i2 >= 0; --i2) {
            int n3;
            int n4;
            q q2 = (q)k.elementAt(i2);
            if (q2 == null) continue;
            if (q2.g == q.c) {
                if (!q2.a) {
                    if (f.a((x)q2) || !t.a(f.a.b, (ac)q2.c, 0, 1)) continue;
                    q2.a = true;
                    if (q2.a != null) {
                        r r2 = null;
                        n4 = q2.r * 2 / 3;
                        for (n3 = 0; n3 < q2.a.length - 1; ++n3) {
                            int n5 = t.d(100);
                            if (n5 >= 15) continue;
                            byte by = q2.a[n3];
                            r2 = r.a(2, (int)by, 0);
                            int n6 = q2.o + q2.q / 2 + 10;
                            int n7 = q2.p - n4;
                            if (!f.b(n6, n7)) {
                                n6 = q2.o - q2.q / 2 - 10;
                            }
                            n4 += q2.r * 4 / 5;
                            r2.c(n6, n7);
                            f.a(r2);
                        }
                        r2 = r.a(4, 0, (int)q2.a[q2.a.length - 1]);
                        r2.c(q2.o, q2.p + 20);
                        f.a(r2);
                    }
                    this.a(0, 5, q2, 1);
                    q2.e(1);
                    continue;
                }
                if (q2.c.g() <= 1 || !q2.c.c()) continue;
                f.b(q2);
                continue;
            }
            if (q2.g == q.e) {
                if (q2.p != -1 || q2.a) continue;
                q2.a = true;
                int n8 = 4;
                for (n4 = 0; n4 < n8; ++n4) {
                    this.a((byte)4, 0, this.A / 4, q2);
                }
                for (n3 = 0; n3 < this.b.length; ++n3) {
                    n4 = t.d(1000);
                    if (n4 >= this.a[n3]) continue;
                    this.a((byte)2, (int)this.b[n3], 0, q2);
                }
                for (n3 = 0; n3 < this.c.length; ++n3) {
                    n4 = t.d(1000);
                    if (n4 >= this.b[n3]) continue;
                    this.a((byte)0, (int)this.c[n3], 0, q2);
                }
                for (n3 = 0; n3 < this.d.length; ++n3) {
                    n4 = t.d(1000);
                    if (n4 >= this.c[n3]) continue;
                    this.a((byte)1, (int)this.d[n3], 0, q2);
                }
                continue;
            }
            if (q2.g != q.f) continue;
            int n9 = Math.min(q2.n, Math.abs(q2.o - q2.t));
            n4 = Math.min(q2.o, Math.abs(q2.p - q2.u));
            if (q2.o < q2.t) {
                q2.o = (short)(q2.o + n9);
            } else if (q2.o > q2.t) {
                q2.o = (short)(q2.o - n9);
            }
            if (q2.p < q2.u) {
                q2.p = (short)(q2.p + n4);
            } else if (q2.p > q2.u) {
                q2.p = (short)(q2.p - n4);
            }
            if (q2.o != q2.t || q2.p != q2.u) continue;
            if (c != null) {
                c.a(true);
                c = null;
            }
            q2.g = q.a;
        }
    }

    private void a(byte by, int n2, int n3, x x2) {
        r r2 = r.a(by, n2, n3);
        r2.c(x2.o, x2.p - 12);
        r2.t = (short)(x2.o + t.a(-20, 20));
        r2.u = (short)(x2.p + t.a(16, 32));
        r2.h = 1;
        r2.y = (short)2;
        f.a(r2);
    }

    private void x() {
        if (t != -1 && b.size() <= t) {
            System.out.println("judgeEnmeyNum  " + t);
            h.b(true);
            h.a(true);
            h = null;
            t = (short)-1;
        }
        if (b != null) {
            if (s == 0) {
                if (f.b.k == 0) {
                    if (f.b.d == 3) {
                        if (y) {
                            h.b(true);
                            h.a(true);
                            h = null;
                            b = null;
                        }
                    } else if (f.b.b == 2) {
                        h.b(true);
                        h.a(true);
                        h = null;
                        b = null;
                    }
                }
            } else if (f.b.k <= f.b.i * s / 100) {
                h.b(true);
                h.a(true);
                h = null;
                b.l(0);
                f.b.a = 20;
                b = null;
            }
        }
        if (u != -1 && a != null && f.a.k <= f.a.i * u / 100) {
            h.b(true);
            h.a(true);
            h = null;
            u = (short)-1;
        }
    }

    private void y() {
        ++this.a;
        switch (E) {
            case 1: {
                if (this.a % 2 == 0) {
                    f.a.d += e;
                    break;
                }
                f.a.d -= e;
                break;
            }
            case 2: {
                if (this.a % 2 == 0) {
                    f.a.c += e;
                    break;
                }
                f.a.c -= e;
                break;
            }
            case 3: {
                if (this.a % 4 == 0) {
                    f.a.c += 4;
                } else if (this.a % 4 == 2) {
                    f.a.c -= 4;
                }
                if (this.a % 4 == 1) {
                    f.a.d -= 4;
                    break;
                }
                if (this.a % 4 != 3) break;
                f.a.d += 4;
                break;
            }
            case 4: {
                f.a.c = this.a % 2 == 0 ? ++f.a.c : --f.a.c;
                if (this.a % 2 == 0) {
                    ++f.a.d;
                    break;
                }
                --f.a.d;
            }
        }
        if (b > 0 && --b == 0) {
            E = 0;
        }
    }

    private void z() {
        int n2 = a.size();
        ++this.c;
        for (int i2 = n2 - 1; i2 >= 0; --i2) {
            al al2 = (al)a.elementAt(i2);
            if (al2 == null || f.a((x)al2)) continue;
            int n3 = g.size();
            for (int i3 = 0; i3 < n3; ++i3) {
                if (this.c % 10 != 0) continue;
                k k2 = (k)g.elementAt(i3);
                if (al2.s != k2.d) continue;
                al2.e(j.a("/tanhao.sprite", "/tanhao.png"));
                if (this.b(i3)) {
                    al2.j.a(0);
                    break;
                }
                if (k2.a == 0) {
                    al2.j.a(0);
                    break;
                }
                al2.j.a(1);
                break;
            }
            if (!al2.p || al2.K <= al2.L) continue;
            a.removeElementAt(i2);
        }
    }

    private void A() {
        int n2 = c.size();
        for (int i2 = n2 - 1; i2 >= 0; --i2) {
            r r2 = (r)c.elementAt(i2);
            if (r2.t == 0 || r2.u == 0) continue;
            byte[] byArray = new byte[]{-3, -5, -7, -8, -6, -3, -1};
            if (r2.o >= 0 && r2.o < byArray.length) {
                byte by = r2.o;
                r2.o = (byte)(by + 1);
                r2.r = byArray[by];
            } else {
                r2.r = 0;
            }
            if (r2.o == r2.t && r2.p == r2.u) continue;
            int n3 = (r2.t - r2.o) / 2;
            int n4 = (r2.u - r2.p) / 2;
            if (n3 < 2) {
                n3 = r2.t - r2.o;
            }
            if (n4 < 2) {
                n4 = r2.u - r2.p;
            }
            if (!f.b(r2.o + n3, r2.p + n4) || !f.a(r2.o + n3, r2.p + n4, 8, 8, 4)) {
                r2.t = r2.o;
                r2.u = r2.p;
                continue;
            }
            r2.c(r2.o + n3, r2.p + n4);
        }
    }

    private void B() {
        x x2;
        int n2;
        int n3;
        if (!j || !r || b == 0) {
            return;
        }
        int n4 = 0;
        if (a != null && f.a.l == 0) {
            n3 = b.size();
            for (n2 = n3 - 1; n2 >= 0; --n2) {
                x2 = (aj)b.elementAt(n2);
                if (x2 != null) {
                    if (((aj)x2).b == 2) {
                        f.c(((aj)x2).s);
                        if (((aj)x2).c != 0) continue;
                        this.r.addElement(x2);
                        m = true;
                        continue;
                    }
                    if (((aj)x2).d == 3) {
                        this.c((aj)x2, (int)((aj)x2).i);
                    }
                    if (((aj)x2).b != 0 || ((aj)x2).k == 5 || ((aj)x2).k == 6 || ((aj)x2).g == 0 || f.a(x2)) continue;
                    if (((aj)x2).c) {
                        if ((a.a(x2) || ((aj)x2).d == 3 && ((aj)x2).i == 4) && f.a.b.a((ac)((aj)x2).c)) {
                            if (((aj)x2).i == 10) {
                                ((aj)x2).i = (byte)2;
                                al al2 = (al)f.a((int)((aj)x2).Q, a);
                                if (al2 != null) {
                                    al2.a(true);
                                }
                            }
                            this.a((x)a, (aj)x2);
                            this.a(0, 5, x2, 1);
                        }
                        if (((aj)x2).k <= 0) continue;
                    }
                    if (((aj)x2).k == 2 && f.a.c) {
                        if (((aj)x2).d == 4) {
                            short[] sArray;
                            int n5 = 1;
                            while ((sArray = ((aj)x2).c.a(n5)) != null) {
                                if (t.a(((aj)x2).o + sArray[0], ((aj)x2).p + sArray[1], sArray[2], sArray[3], f.a.o - f.a.q / 2, f.a.p - f.a.r, f.a.q, f.a.r)) {
                                    this.a(x2, a);
                                    this.a(0, 12, a, 1);
                                    break;
                                }
                                ++n5;
                            }
                        } else if (((aj)x2).a(a) || ((aj)x2).d == 3 && ((aj)x2).i == 4) {
                            if (((aj)x2).d == 3 && ((aj)x2).i == 6) {
                                if (((aj)x2).b.a((ac)f.a.c)) {
                                    this.a(x2, a);
                                    this.a(0, 12, a, 1);
                                }
                            } else if (((aj)x2).a != null) {
                                if (((aj)x2).a.a((ac)f.a.c)) {
                                    this.a(x2, a);
                                    this.a(0, 12, a, 1);
                                }
                            } else if (t.a((ac)((aj)x2).c, (ac)f.a.c, 1, 0)) {
                                this.a(x2, a);
                                this.a(0, 12, a, 1);
                            }
                        }
                        if (this.b != null && ((aj)x2).a(this.b)) {
                            if (((aj)x2).a != null) {
                                if (((aj)x2).a.a((ac)this.b.c)) {
                                    this.v = (short)(this.v - ((aj)x2).v);
                                    if (this.v < 0) {
                                        this.v = 0;
                                    }
                                    this.a(0, 12, this.b, 1);
                                }
                            } else if (t.a((ac)((aj)x2).c, (ac)f.a.c, 1, 0)) {
                                this.v = (short)(this.v - ((aj)x2).v);
                                if (this.v < 0) {
                                    this.v = 0;
                                }
                                this.a(0, 12, this.b, 1);
                            }
                        }
                    }
                    if (((aj)x2).d == 1) {
                        this.a((aj)x2, (int)((aj)x2).i, (int)a[n4][0], (int)a[n4][1]);
                    } else if (((aj)x2).d == 2) {
                        this.b((aj)x2, (int)((aj)x2).i);
                    } else if (((aj)x2).d == 4) {
                        this.a((aj)x2, ((aj)x2).i);
                    }
                    ++n4;
                    n4 = Math.min(3, n4);
                    continue;
                }
                b.removeElementAt(n2);
            }
        }
        if (d > 0 && --d == 0) {
            this.a(null, (int)e[h]);
            h = (byte)(h + 1);
            if (h >= e.length) {
                h = 0;
            }
        }
        n3 = l.size();
        for (n2 = n3 - 1; n2 >= 0; --n2) {
            block57: {
                block55: {
                    block56: {
                        x2 = (x)l.elementAt(n2);
                        switch (x2.s) {
                            case 1: 
                            case 2: 
                            case 3: 
                            case 5: {
                                x2.o = (short)(x2.o + x2.n);
                                x2.p = (short)(x2.p + x2.o);
                                break;
                            }
                            case 4: {
                                if (!x2.c.c()) break;
                                x2.c = null;
                                l.removeElementAt(n2);
                                m = true;
                            }
                        }
                        if (x2.s < 50 || x2.s == 59) break block55;
                        if (x2.q <= 0) break block56;
                        x2.q = (byte)(x2.q - 1);
                        break block57;
                    }
                    x2.g = true;
                    if (!x2.c.c()) break block57;
                    x2.c = null;
                    l.removeElementAt(n2);
                    m = true;
                    break block57;
                }
                if (x2.s >= 10) {
                    if (x2.w > 0 && x2.c.b()) {
                        x2.w = (short)(x2.w - 1);
                    }
                    if (x2.w == 0) {
                        if (x2.x >= 0) {
                            if (x2.x == 0) {
                                x2.c = j.a(ao.a[12] + ".sprite", ao.a[12]);
                                x2.e(22);
                            }
                            x2.x = (short)(x2.x - 1);
                        } else if (x2.c.c()) {
                            x2.c = null;
                            l.removeElementAt(n2);
                            m = true;
                            d = 10;
                            continue;
                        }
                    }
                }
            }
            if (f.a.c) {
                if (x2.s < 5) {
                    if (x2.s != 4 && f.a(x2, a)) {
                        this.a(x2, a);
                        this.a(0, 12, a, 1);
                        x2.c = null;
                        l.removeElementAt(n2);
                        m = true;
                        continue;
                    }
                } else if (x2.c != null && x2.c.a((ac)f.a.c)) {
                    this.a(x2, a);
                    this.a(0, 12, a, 1);
                    x2.c = null;
                    l.removeElementAt(n2);
                    m = true;
                }
            }
            if (!t.a(x2.o - 2, x2.p - 2, 4, 4, x2.t - 5, x2.u - 5, 10, 10)) continue;
            l.removeElementAt(n2);
            m = true;
        }
    }

    private void C() {
        int n2 = m.size();
        for (int i2 = n2 - 1; i2 >= 0; --i2) {
            ao ao2 = (ao)m.elementAt(i2);
            if (!ao2.a) {
                m.removeElementAt(i2);
                if (ao2 == a) {
                    if (!ao2.a.m && f.a.a.k == 3) {
                        f.a.a.a(true);
                    }
                    a = null;
                }
            } else if (ao2.a != null) {
                x x2;
                int n3;
                if (ao2.a.equals(a)) {
                    block1: for (n3 = 0; n3 < ao2.a.length; ++n3) {
                        x2 = ao2.a[n3];
                        if (x2 == null || f.a(x2)) continue;
                        for (int i3 = 0; i3 < b.size(); ++i3) {
                            aj aj2 = (aj)b.elementAt(i3);
                            if (aj2.b != 0 || aj2.k == 5 || aj2.k == 6 || aj2.g == 0 || f.a((x)aj2) || !aj2.c || !x2.c.a((ac)aj2.c)) continue;
                            if (aj2.i == 10) {
                                aj2.i = (byte)2;
                                al al2 = (al)f.a((int)aj2.Q, a);
                                if (al2 != null) {
                                    al2.a(true);
                                }
                            }
                            this.a(((aj)ao2.a).n + ao2.a, aj2);
                            this.a(0, (int)ao2.d[0], aj2, 1);
                            this.a(1, (int)ao2.d[1], aj2, 1);
                            continue block1;
                        }
                    }
                } else if (ao2.a.m == 5) {
                    for (n3 = 0; n3 < ao2.a.length; ++n3) {
                        x2 = ao2.a[n3];
                        if (x2 == null || f.a(x2) || !f.a.c || !x2.c.a(0, f.a.o - f.a.q / 2 - a.d(), f.a.p - f.a.r - a.e(), f.a.q, f.a.r)) continue;
                        this.a(((aj)ao2.a).n + ao2.a, a);
                        this.a(0, (int)ao2.d[0], a, 1);
                        this.a(1, (int)ao2.d[1], a, 1);
                    }
                }
            }
            ao2.a();
        }
    }

    public void a(int n2, int n3, x x2, int n4) {
        if (n3 != -1) {
            if (a == null) {
                a = new Vector[2];
                for (int i2 = 0; i2 < a.length; ++i2) {
                    f.a[i2] = new Vector();
                }
            }
            ac ac2 = j.a(a);
            ac2.a(n3);
            ac2.b = (byte)n4;
            if (n2 == 0) {
                ac2.a(x2.o, x2.p - x2.c.n() * 1 / 2);
            } else {
                ac2.a(x2.o + 5, x2.p - x2.c.n() * 1 / 2 + 10);
            }
            a[n2].addElement(ac2);
        }
    }

    public void a(int n2, int n3, int n4, int n5) {
        if (n2 != -1) {
            if (a == null) {
                a = new Vector[2];
                for (int i2 = 0; i2 < a.length; ++i2) {
                    f.a[i2] = new Vector();
                }
            }
            ac ac2 = j.a(ao.a[5] + ".sprite", ao.a[5]);
            ac2.a(n2);
            ac2.b = (byte)n5;
            ac2.a(n3, n4);
            a[0].addElement(ac2);
        }
    }

    private void a(x x2, aj aj2) {
        boolean bl = false;
        if (x2.equals(a)) {
            bl = true;
            c = aj2;
            u = 0;
        } else if (!t.b) {
            return;
        }
        if (aj2.b) {
            return;
        }
        int n2 = t.d(1000);
        if (n2 < aj2.A && (n2 = t.d(1000)) >= x2.w) {
            aj2.a(0, false);
            return;
        }
        if (bl) {
            if (r.c[1] != null) {
                r.c[1].a(1);
            }
            if (aj2.d == 3) {
                p = (byte)(p + 1);
            }
            aj2.a = 3;
            if (aj2.d == 3 && aj2.i != 6) {
                if (aj2.i == 3) {
                    aj2.c.a = (short)126;
                } else if (aj2.i == 4) {
                    aj2.c.a = (short)56;
                }
            } else {
                if (aj2.i != 2 && aj2.i != 3) {
                    if (aj2.i == 4) {
                        if (t.d(10) < 3) {
                            aj2.a = true;
                            aj2.g = 0;
                            aj2.a = 5;
                        }
                    } else if (aj2.i == 5 && t.d(10) < 5) {
                        aj2.a = true;
                        aj2.g = 0;
                        aj2.a = 5;
                    }
                }
                aj2.j = (byte)(x2.j ^ 1);
                aj2.l(4);
            }
            aj2.c = !aj2.a ? (f.a.h == 2 ? new short[]{4, 3, 2, 0, 0, 0} : new short[6]) : new short[]{2, 2, 2, 0, 0, 0};
        } else {
            aj2.a = 6;
            aj2.c = new short[]{4, 3, 2, 0, 0, 0};
            this.N = true;
            this.H = 0;
            aj2.j = (byte)(x2.j ^ 1);
            aj2.l(4);
        }
        aj2.c = false;
        int n3 = -(x2.v - aj2.z);
        if (n3 >= 0) {
            n3 = -1;
        }
        n2 = t.d(1000);
        boolean bl2 = false;
        if (n2 < x2.x) {
            n3 *= 2;
            bl2 = true;
            if (bl) {
                f.a(1, 4, 2);
            }
        }
        if (!aj2.a) {
            aj2.b(n3);
            aj2.a(n3, bl2);
        }
    }

    private void a(int n2, aj aj2) {
        if (aj2.equals(a)) {
            if (!t.b) {
                return;
            }
            this.N = true;
            this.H = 0;
        } else {
            c = aj2;
            u = 0;
        }
        if (aj2.b) {
            return;
        }
        if (aj2.d != 3) {
            aj2.l(4);
        } else {
            p = (byte)(p + 1);
        }
        aj2.a = 3;
        aj2.c = false;
        int n3 = -(n2 - aj2.z);
        if (n3 >= 0) {
            n3 = -1;
        }
        aj2.b(n3);
        aj2.a(n3, false);
    }

    public void a(aj aj2, int n2) {
        int n3;
        switch (n2) {
            case 1: {
                x x2 = new x(this);
                this.b(x2, aj2, n2);
                x2.t = f.a.o;
                x2.u = f.a.p;
                x2.n = (byte)((x2.t - x2.o) / 10);
                x2.o = (byte)((x2.u - x2.p) / 10);
                if (x2.n > 5) {
                    x2.n = (byte)(x2.n * 5 / 10);
                    x2.o = (byte)(x2.o * 5 / 10);
                } else if (x2.o > 5) {
                    x2.n = (byte)(x2.n * 5 / 10);
                    x2.o = (byte)(x2.o * 5 / 10);
                }
                l.addElement(x2);
                break;
            }
            case 2: {
                for (int i2 = 0; i2 < 4; ++i2) {
                    x x3 = new x(this);
                    this.b(x3, aj2, n2);
                    x3.n = (byte)((i2 + 1) % 2 * (i2 % 3 == 0 ? -1 : 1) * 4);
                    x3.o = (byte)(i2 % 2 * (i2 % 3 == 0 ? -1 : 1) * 4);
                    l.addElement(x3);
                }
                break;
            }
            case 3: {
                x x4 = new x(this);
                this.b(x4, aj2, n2);
                int n4 = f.a.o - aj2.o;
                n3 = f.a.p - aj2.p;
                x4.n = n4 < -f.a.q ? (byte)-4 : (n4 > f.a.q ? (byte)4 : (byte)0);
                x4.o = n3 < -f.a.r ? (byte)-4 : (n3 > f.a.r ? (byte)4 : (byte)0);
                l.addElement(x4);
                break;
            }
            case 4: {
                x x5 = new x(this);
                x5.s = (short)n2;
                x5.c(f.a.o, f.a.p);
                x5.c = j.a(ao.a[7] + ".sprite", ao.a[7]);
                x5.c.a(16);
                x5.c.b = (byte)3;
                x5.q = (short)10;
                x5.r = (short)10;
                x5.h = true;
                x5.y = 0;
                aj2.a = x5;
                l.addElement(x5);
                break;
            }
            case 5: {
                for (int i3 = 0; i3 < 3; ++i3) {
                    x x6 = new x(this);
                    x6.s = (short)n2;
                    x6.c = j.a("/longbullet.sprite", "longbullet");
                    x6.e(1);
                    x6.c(aj2.o, aj2.p);
                    x6.t = (short)(aj2.o + (i3 == 0 ? -50 : (i3 == 1 ? 0 : 50)));
                    x6.u = (short)(aj2.p + 120);
                    x6.n = (byte)((x6.t - x6.o) / 10);
                    x6.o = (byte)((x6.u - x6.p) / 10);
                    x6.h = true;
                    x6.y = (short)2000;
                    x6.v = (short)(aj2.v + t.d(aj2.v / 2));
                    l.addElement(x6);
                }
                break;
            }
            case 54: {
                x x7 = new x(this);
                x7.c(f.a.o, f.a.p);
                this.a(x7, aj2, n2);
                l.addElement(x7);
                break;
            }
            case 55: {
                for (int i4 = 0; i4 < 4; ++i4) {
                    int n5 = f.a.o;
                    n3 = f.a.p - 35;
                    if (i4 == 1) {
                        n5 = f.a.o - 35;
                        n3 = f.a.p;
                    } else if (i4 == 2) {
                        n3 = f.a.p + 35;
                    } else if (i4 == 3) {
                        n5 = f.a.o + 35;
                        n3 = f.a.p;
                    }
                    x x8 = new x(this);
                    x8.c(n5, n3);
                    this.a(x8, aj2, n2);
                    l.addElement(x8);
                }
                break;
            }
        }
        if (n2 >= 50 && n2 < 54) {
            for (int i5 = 0; i5 < 4; ++i5) {
                int n6 = f.a.o;
                n3 = f.a.p - 82 + 35 * (i5 + 1);
                int n7 = n2 % 50;
                if (n7 == 0) {
                    n3 = f.a.p + 82 - 35 * (i5 + 1);
                } else if (n7 == 2) {
                    n6 = f.a.o + 82 - 35 * (i5 + 1);
                    n3 = f.a.p;
                } else if (n7 == 3) {
                    n6 = f.a.o - 82 + 35 * (i5 + 1);
                    n3 = f.a.p;
                }
                x x9 = new x(this);
                x9.c(n6, n3);
                this.a(x9, aj2, n2);
                x9.q = (byte)(i5 * 8);
                l.addElement(x9);
            }
        } else if (n2 >= 56 && n2 < 59) {
            int n8 = n2 % 50;
            for (int i6 = 0; i6 < 8; ++i6) {
                n3 = f.a.o;
                int n9 = f.a.p;
                if (i6 >= 4) {
                    if (n8 == 6) {
                        n3 = f.a.o + 82 - 35 * (i6 % 4 + 1);
                    } else if (n8 == 7) {
                        n3 = f.a.o - 17;
                        n9 = f.a.p - 82 + 35 * (i6 % 4 + 1);
                    } else if (n8 == 8) {
                        n3 = f.a.o + 82 - 35 * (i6 % 4 + 1);
                        n9 = f.a.p - 17;
                    }
                } else if (n8 == 6) {
                    n9 = f.a.p - 82 + 35 * (i6 % 4 + 1);
                } else if (n8 == 7) {
                    n3 = f.a.o + 17;
                    n9 = f.a.p + 82 - 35 * (i6 % 4 + 1);
                } else if (n8 == 8) {
                    n3 = f.a.o - 82 + 35 * (i6 % 4 + 1);
                    n9 = f.a.p + 17;
                }
                x x10 = new x(this);
                x10.c(n3, n9);
                x10.q = (byte)(i6 % 4 * 8);
                this.a(x10, aj2, n2);
                l.addElement(x10);
            }
        } else if (n2 >= 10 && n2 < 50) {
            int n10 = 9;
            int n11 = 32;
            n3 = f.a.p;
            short s2 = i;
            int n12 = n2 % 10;
            if (n2 / 10 == 1) {
                n10 = 21;
                n3 = f.a.p - 80;
                s2 = f.a.k;
            } else if (n2 / 10 != 2) {
                if (n2 / 10 == 3) {
                    n11 = -32;
                } else if (n2 / 10 == 4) {
                    n10 = 18;
                    n3 = f.a.p - 96;
                }
            }
            for (int i7 = 0; i7 < n10; ++i7) {
                x x11 = new x(this);
                x11.s = (short)n2;
                if (n2 / 10 == 4 && i7 > n10 / 2 - 1) {
                    n3 = f.a.p - 74;
                }
                x11.c(B - 36 + 36 * (i7 % 3), n3 + n11 * (i7 / 3));
                x11.c = j.a(ao.a[7] + ".sprite", ao.a[7]);
                x11.c.a(16);
                x11.w = (short)n12;
                x11.x = n2 / 10 == 1 ? (short)0 : (n11 > 0 ? (short)(3 - i7 / 3) : (short)(i7 / 3));
                x11.q = (short)10;
                x11.r = (short)10;
                x11.v = (short)(s2 + f.a.z);
                x11.h = true;
                x11.y = 0;
                l.addElement(x11);
            }
        }
        m = true;
    }

    private void a(x x2, aj aj2, int n2) {
        if (aj2.i == 2) {
            x2.c = j.a("/ssattack.sprite", "/ssattack.png");
            x2.c.a(0);
        }
        if (aj2.i == 3) {
            x2.c = j.a(ao.a[12] + ".sprite", ao.a[12]);
            x2.c.a(22);
        }
        x2.s = (short)n2;
        x2.v = aj2.v;
        x2.x = aj2.x;
        x2.w = aj2.w;
        x2.g = false;
    }

    private void b(x x2, aj aj2, int n2) {
        x2.c(aj2.o, aj2.p);
        x2.c = j.a(ao.a[11] + ".sprite", ao.a[11]);
        x2.c.a(1);
        x2.j = (byte)aj2.j;
        x2.s = (short)n2;
        x2.q = (short)10;
        x2.r = (short)10;
        x2.v = aj2.v;
        x2.x = aj2.x;
        x2.w = aj2.w;
    }

    public void a(ao ao2) {
        m.addElement(ao2);
        m = true;
    }

    public void a(aj aj2, int n2, int n3, int n4) {
        if (aj2.k == 4) {
            if (n2 == 1) {
                aj2.c = 0;
                aj2.f = 0;
            } else if (aj2.f < n2 * 4 + 2) {
                aj2.f = (byte)t.a(n2 * 4 + 2, n2 * 5 + 5);
            }
            return;
        }
        if (aj2.k == 5) {
            return;
        }
        if (n2 == 0 || n2 == 10) {
            return;
        }
        if (f.a.l == 0 && !aj2.a(f.a.o, f.a.p, aj2.d, aj2.e)) {
            aj2.f = (byte)(aj2.f + 1);
            boolean bl = false;
            if (Math.abs(f.a.o - aj2.o) < aj2.f && Math.abs(f.a.p - f.a.r / 2 - (aj2.p - aj2.r / 2)) < aj2.r / 2 + 2) {
                if (aj2.o - f.a.o <= 0) {
                    aj2.j = (short)3;
                } else if (aj2.o - f.a.o > 0) {
                    aj2.j = (short)2;
                }
                if (aj2.f >= aj.e) {
                    bl = true;
                }
            } else if (Math.abs(f.a.p - f.a.r / 2 - aj2.p - aj2.r / 2) < aj2.g && Math.abs(f.a.o - aj2.o) < aj2.q / 2 + 2) {
                if (aj2.p - f.a.p <= 0) {
                    aj2.j = 1;
                } else if (aj2.p - f.a.p > 0) {
                    aj2.j = 0;
                }
                if (aj2.f >= aj.e) {
                    bl = true;
                }
            }
            aj2.g = 0;
            if (bl) {
                aj2.l(2);
                aj2.f = 0;
                aj2.c = 0;
                if (aj2.i == 3) {
                    if (t.d(10) < 3) {
                        aj2.a = aj2.t + 1;
                    }
                } else if (aj2.i == 4) {
                    if (t.d(10) < 7) {
                        aj2.a = aj2.t + 1;
                    }
                } else if (aj2.i == 5) {
                    aj2.a = aj2.t + 1;
                }
            } else if (aj2.c > 20) {
                this.a(aj2, n3, n4);
            }
            aj2.c = (short)(aj2.c + 1);
        } else {
            this.c(aj2);
        }
    }

    private void a(aj aj2, int n2, int n3) {
        if (aj2.c > 100) {
            aj2.c = 0;
            aj2.a(false);
            return;
        }
        aj2.f = aj.e;
        if (aj2.k != 1) {
            aj2.l(1);
        } else if (aj2.f == 0) {
            aj2.c = 0;
            aj2.a(false);
            return;
        }
        if (aj2.o - n2 <= -aj2.q / 2 + 2 && Math.abs(aj2.p - f.a.p) > aj2.r) {
            aj2.j = (short)3;
        } else if (aj2.o - n2 > aj2.q / 2 - 2 && Math.abs(aj2.p - f.a.p) > aj2.r) {
            aj2.j = (short)2;
        } else if (aj2.p - n3 <= -aj2.r / 2 + 2) {
            aj2.j = 1;
        } else if (aj2.p - n3 > aj2.r / 2 - 2) {
            aj2.j = 0;
        } else {
            aj2.a(false);
        }
    }

    public void c(aj aj2) {
        aj2.c = 0;
        aj2.g = (byte)(aj2.g + 1);
        aj2.f = aj.e;
        if (t.a(aj2.o, aj2.p, 1, 1, aj2.R - j / 2, aj2.S - j / 2, j, j)) {
            if (aj2.k != 1 && aj2.g >= 20) {
                int n2 = t.a(0, 100);
                if (n2 > 50) {
                    return;
                }
                aj2.g = 0;
                aj2.j = (byte)t.a(0, 3);
                k = (byte)t.a(6, 10);
                aj2.l(1);
            } else if (aj2.g >= k || aj2.f == 0) {
                aj2.a(false);
            }
        } else if (aj2.g >= 10) {
            aj2.q = true;
            aj2.k = 1;
            aj2.e(aj2.R, aj2.S);
        }
    }

    public void b(aj aj2, int n2) {
        if (aj2.k == 4) {
            if (n2 == 1) {
                aj2.c = 0;
                aj2.f = 0;
            } else {
                aj2.f = (byte)t.a(n2 * 3 + 2, n2 * 4 + 5);
            }
            return;
        }
        if (aj2.k == 3) {
            if (aj2.c.e() == 7) {
                this.a(aj2, 1);
            }
            return;
        }
        if (aj2.k == 2) {
            aj2.f = (byte)(aj2.f + 1);
            if (aj2.c.e() == 3 && aj2.a != null && f.a(aj2.a, a)) {
                l.removeElement(aj2.a);
                aj2.a = null;
                m = true;
                if (f.a.c) {
                    this.a((x)aj2, a);
                    this.a(0, 12, a, 1);
                }
            }
            return;
        }
        if (aj2.k == 5) {
            return;
        }
        if (n2 == 0 || n2 == 10) {
            return;
        }
        if (f.a.l == 0 && !aj2.a(f.a.o, f.a.p, aj2.d, aj2.e)) {
            if (!aj2.a(f.a.o, f.a.p, aj2.f, aj2.g) || aj2.i) {
                int n3;
                if (aj2.f < aj.e) {
                    aj2.f = (byte)(aj2.f + 1);
                    return;
                }
                boolean bl = true;
                int n4 = 1;
                int n5 = aj2.o - f.a.o;
                int n6 = aj2.p - f.a.p;
                int n7 = Math.abs(n5);
                n4 = n7 >= (n3 = Math.abs(n6)) ? (n5 > 0 ? 2 : 3) : (n6 > 0 ? 0 : 1);
                if (!aj2.a(f.a.o, f.a.p, 50, 50) && t.d(100) < 30 * n2) {
                    aj2.f = (byte)20;
                    aj2.l(1);
                    aj2.j = (byte)(n4 ^ 1);
                    bl = false;
                    aj2.d = true;
                }
                if (bl) {
                    aj2.f = 0;
                    aj2.c = 0;
                    aj2.j = (byte)n4;
                    if (n2 > 2) {
                        aj2.i = true;
                    }
                    if (aj2.s == 0) {
                        aj2.g = 1;
                        aj2.l(3);
                    } else {
                        this.a(aj2, 4);
                        aj2.l(2);
                    }
                }
            } else if (aj2.c > 10) {
                this.a(aj2, (int)f.a.o, (int)f.a.p);
            } else {
                aj2.c = (short)(aj2.c + 1);
            }
        } else {
            aj2.i = false;
            this.c(aj2);
        }
    }

    private void a(aj aj2, byte by) {
        if (aj2.k == 5) {
            return;
        }
        if (aj2.f < aj2.w) {
            if (aj2.k != 2) {
                aj2.f = (byte)(aj2.f + 1);
            }
        } else {
            aj2.f = 0;
            aj2.l(2);
        }
    }

    public void c(aj aj2, int n2) {
        if (!x) {
            return;
        }
        switch (n2) {
            case 1: {
                this.i(aj2);
                break;
            }
            case 2: {
                this.h(aj2);
                break;
            }
            case 3: {
                this.g(aj2);
                break;
            }
            case 4: {
                this.f(aj2);
                break;
            }
            case 5: {
                this.e(aj2);
                break;
            }
            case 6: {
                this.d(aj2);
                break;
            }
        }
    }

    private void d(aj aj2) {
        boolean bl = false;
        if (aj2.k > 0 && p > 10) {
            p = 0;
            bl = true;
        }
        if (aj2.k == 0 || bl || aj2.k == 1) {
            y = false;
            aj2.c = (short)(aj2.c + 1);
            aj2.a.a = f.a.a.a;
            aj2.b.a = f.a.b.a;
            if (a == null) {
                a = new byte[][]{{2, 2, 3, 2, 3, 2}, {0, 1, 1, 0, 1, 0}};
            }
            boolean bl2 = false;
            if (Math.abs(f.a.o - aj2.o) < aj2.f && Math.abs(f.a.p - f.a.r / 2 - (aj2.p - aj2.r / 2)) < aj2.r) {
                if (aj2.o - f.a.o <= 0) {
                    aj2.j = (short)3;
                    aj2.D = (short)9;
                } else if (aj2.o - f.a.o > 0) {
                    aj2.j = (short)2;
                    aj2.D = (short)3;
                }
                bl2 = true;
            } else if (Math.abs(f.a.p - f.a.r / 2 - aj2.p - aj2.r / 2) < aj2.g && Math.abs(f.a.o - aj2.o) < aj2.q) {
                if (aj2.p - f.a.p <= 0) {
                    aj2.j = 1;
                } else if (aj2.p - f.a.p > 0) {
                    aj2.j = 0;
                    aj2.D = (short)6;
                }
                bl2 = true;
            }
            if (!bl2 && aj2.a(f.a.o, f.a.p - f.a.r / 2, aj2.f, aj2.g) && aj2.f > 80) {
                bl = true;
            }
            aj2.f = (byte)(aj2.f + 1);
            if (bl2 && aj2.f > this.n || bl) {
                if (bl) {
                    aj2.l(3);
                    aj2.f = 0;
                } else {
                    aj2.l(a[0][l]);
                    l = (byte)((l + 1) % a[0].length);
                    aj2.f = 0;
                    aj2.c = 0;
                }
                if (aj2.k == 3) {
                    byte by = f.a.b[a[1][aj2.I]];
                    if (by != 0) {
                        b = new ao(this, aj2);
                        b.a(by);
                        aj2.I = (byte)((aj2.I + 1) % a[1].length);
                        aj2.g = f.b.c == 0 ? (byte)0 : (byte)4;
                    } else if (bl2) {
                        aj2.l(2);
                        aj2.f = (byte)(this.n - 5);
                    }
                }
            } else if (aj2.c > 20) {
                this.a(aj2, (int)f.a.o, (int)f.a.p);
            }
        } else if (aj2.k == 2) {
            if (aj2.E == 0) {
                aj2.e(8 + aj2.D);
                if (aj2.c.b()) {
                    if (!f.a.c && t.d(100) < 50) {
                        aj2.E = 1;
                    } else {
                        aj2.a(true);
                        aj2.E = 0;
                        aj2.f = (byte)(this.n - 5);
                    }
                }
            } else if (aj2.E == 1) {
                aj2.e(8 + aj2.D + 1);
                if (aj2.c.b()) {
                    aj2.E = (short)2;
                }
            } else if (aj2.E == 2) {
                aj2.e(8 + aj2.D + 2);
                if (aj2.c.c()) {
                    aj2.a(true);
                    aj2.E = 0;
                }
            }
        } else if (aj2.k == 3) {
            if (b != null && !f.b.a) {
                b = null;
                aj2.a(true);
                aj2.E = 0;
            }
        } else if (aj2.k == 5) {
            if (aj2.E == 0) {
                if (aj2.j == 1) {
                    aj2.e(24);
                } else if (aj2.j == 0) {
                    aj2.e(26);
                } else if (aj2.j == 2) {
                    aj2.e(25);
                } else if (aj2.j == 3) {
                    aj2.e(27);
                }
                if (aj2.c.c()) {
                    aj2.E = 1;
                }
            } else if (!y) {
                y = true;
                f.D();
            }
        }
    }

    private static void D() {
        f = null;
        g = null;
        b = null;
        b = null;
        o = 0;
        x = true;
        a = null;
        j.removeAllElements();
        p = 0;
        l = 0;
    }

    private void e(aj aj2) {
        if (aj2.k == 0) {
            y = false;
            if (b == null) {
                b = new short[][]{{90, 110, 230, 110, 400, 110, 550, 110, 90, 220, 230, 220, 400, 220, 550, 220, 90, 360, 230, 360, 400, 360, 550, 360, 90, 470, 230, 470, 400, 470, 550, 470}};
            }
            if (aj2.k <= 0) {
                af.a(aj2.o - a.d(), aj2.p - a.e() - aj2.c.n() / 2);
                aj2.k = (short)5;
                a = null;
                y = false;
                a = false;
                a.a(true);
                aj2.e(0);
                return;
            }
            if (p > 10) {
                p = 0;
                aj2.E = 1;
            }
            if (aj2.E == 0) {
                aj2.e(0);
                aj2.c = (short)(aj2.c + 1);
                if (aj2.c > 100) {
                    aj2.E = 1;
                    aj2.c = 0;
                    return;
                }
                boolean bl = false;
                if (!aj2.a(f.a.o, f.a.p - f.a.r / 2, aj2.f, aj2.g)) {
                    if (a == null) {
                        a = new byte[][]{{1, 2, 2, 0}};
                    }
                    if (aj2.p < f.a.p - f.a.r) {
                        aj2.j = 1;
                    } else if (aj2.p - aj2.r > f.a.p) {
                        aj2.j = 0;
                    } else if (aj2.o - aj2.q / 2 > f.a.o) {
                        aj2.j = (short)2;
                    } else if (aj2.o + aj2.q / 2 < f.a.o) {
                        aj2.j = (short)3;
                    }
                    aj2.s = a[0][l];
                    l = (byte)((l + 1) % a[0].length);
                } else {
                    aj2.g = (byte)(aj2.g + 1);
                    if (aj2.g >= 20) {
                        int n2 = t.a(0, 100);
                        if (n2 > 50) {
                            return;
                        }
                        aj2.g = 0;
                        aj2.j = (byte)t.a(0, 3);
                        k = (byte)t.a(6, 10);
                        bl = true;
                    } else if (aj2.g >= k || aj2.f == 0) {
                        bl = false;
                    }
                    aj2.s = 0;
                }
                if (bl) {
                    switch (aj2.j) {
                        case 1: {
                            this.a((x)aj2, 0, (int)aj2.o, false);
                            break;
                        }
                        case 0: {
                            this.a((x)aj2, 0, (int)(-aj2.o), false);
                            break;
                        }
                        case 2: {
                            this.a((x)aj2, (int)(-aj2.n), 0, false);
                            break;
                        }
                        case 3: {
                            this.a((x)aj2, (int)aj2.n, 0, false);
                        }
                    }
                }
                if (aj2.f < this.n) {
                    aj2.f = (byte)(aj2.f + 1);
                    return;
                }
                aj2.f = 0;
                aj2.k = (short)3;
                aj2.E = 0;
            } else if (aj2.E == 1) {
                if (this.z) {
                    aj2.g = 1;
                    aj2.e(4);
                    if (aj2.c.b()) {
                        this.z = false;
                        aj2.E = 0;
                        aj2.f = 0;
                    }
                } else {
                    aj2.e(5);
                    if (aj2.c.b()) {
                        this.z = true;
                        this.E = (short)40;
                        aj2.g = 0;
                        aj2.E = (short)2;
                    }
                }
            } else {
                this.E = (short)(this.E - 1);
                if (this.E < 0) {
                    aj2.E = 1;
                    int n3 = t.d(b[0].length / 2);
                    int n4 = b[0][n3 * 2] + t.a(-10, 10);
                    int n5 = b[0][n3 * 2 + 1] + t.a(-20, 20);
                    aj2.c(n4, n5);
                    while (!t.a(n4, n5, 1, 1, a.d() - 20, a.e() - 20, af.b + 40, af.c + 40) || f.a(aj2, a)) {
                        n3 = t.d(b[0].length / 2);
                        n4 = b[0][n3 * 2] + t.a(-10, 10);
                        n5 = b[0][n3 * 2 + 1] + t.a(-20, 20);
                        aj2.c(n4, n5);
                    }
                }
            }
        } else if (aj2.k != 2) {
            if (aj2.k == 3) {
                if (f == null) {
                    f = new byte[]{39, 40, 41};
                }
                int n6 = 5;
                if (aj2.s == 0) {
                    n6 = 0;
                }
                if (aj2.E == 0) {
                    aj2.e(1 + n6);
                    if (aj2.c.b()) {
                        aj2.E = 1;
                    }
                } else if (aj2.E == 1) {
                    aj2.e(2 + n6);
                    if (b == null) {
                        b = new ao(this, aj2);
                        b.a(f[aj2.s]);
                        this.a(b);
                    }
                    if (!f.b.a) {
                        aj2.E = (short)2;
                        b = null;
                    }
                } else if (aj2.E == 2) {
                    aj2.e(3 + n6);
                    if (aj2.c.b()) {
                        aj2.E = 0;
                        aj2.k = 0;
                        aj2.c = (short)70;
                        aj2.f = 0;
                    }
                }
            } else if (aj2.k == 5 && !af.b && !y) {
                a = true;
                y = true;
                f.D();
            }
        }
    }

    private void f(aj aj2) {
        int n2 = 150;
        int n3 = f.a.a / 2 - a.d();
        aj2.c.a = (short)53;
        if (aj2.k == 0) {
            if (f.a.c && aj2.c.a((ac)f.a.c)) {
                this.a((x)aj2, a);
                this.a(0, 12, a, 1);
            }
            y = false;
            if (a == null) {
                a = new byte[][]{{0, 1, 1, 2, 0, 1}, {1, 1, 2, 0, 1, 2, 1, 0, 1}};
            }
            if (aj2.k <= 0) {
                if (o == 1) {
                    af.a(aj2.o - a.d(), aj2.p - a.e() - aj2.c.n() / 2);
                }
                aj2.k = (short)5;
                y = false;
                aj2.b = null;
                aj2.e(0);
                a = false;
                a.a(true);
                return;
            }
            if (aj2.b != null) {
                if (aj2.b.b()) {
                    aj2.b = null;
                }
                return;
            }
            this.n = (byte)40;
            aj2.y = (byte)1998;
            aj2.h = 1;
            aj2.e(0);
            if (aj2.E == 0) {
                if (p > 10) {
                    p = 0;
                    aj2.l(2);
                    aj2.s = (byte)t.a(1, 2);
                    aj2.f = 0;
                    aj2.g = 0;
                    aj2.c = 0;
                    q = (byte)(t.d(10) < 5 ? -3 : 3);
                    r = (byte)t.a(25, 30);
                    return;
                }
                if (aj2.f < this.n) {
                    aj2.f = (byte)(aj2.f + 1);
                }
                aj2.c = (short)(aj2.c + 1);
                if (this.D > 10 + b) {
                    this.D = (short)(this.D - 5);
                }
                if (aj2.c < 20 && aj2.p > n2 + b) {
                    aj2.p = (short)(aj2.p - 5);
                } else if (Math.abs(f.a.o - aj2.o) < aj2.f && Math.abs(f.a.p - aj2.p) < aj2.g && aj2.c > 10 && aj2.p > n2 + 10 + b) {
                    if (aj2.f >= this.n) {
                        aj2.l(2);
                        aj2.s = a[o][l];
                        aj2.f = 0;
                        aj2.g = 0;
                        aj2.c = 0;
                        q = (byte)(t.d(10) < 5 ? -3 : 3);
                        r = (byte)t.a(25, o == 0 ? 30 : 40);
                    }
                } else {
                    if (aj2.c > t.a(60, 70)) {
                        aj2.c = 0;
                        aj2.E = 1;
                    }
                    if (aj2.c < 50) {
                        if (aj2.o - aj2.f > f.a.o) {
                            if (aj2.o > n3 - 100) {
                                aj2.o = (short)(aj2.o - 3);
                            }
                        } else if (aj2.o + aj2.f < f.a.o && aj2.o < n3 + 100) {
                            aj2.o = (short)(aj2.o + 3);
                        }
                    } else if (aj2.c < 70 && aj2.p < n2 + 30 + b) {
                        aj2.p = (short)(aj2.p + 3);
                    }
                }
            } else if (aj2.E == 1) {
                if (aj2.p > n2 + 20 + b) {
                    aj2.p = (short)(aj2.p - 5);
                } else if (aj2.c > 20) {
                    aj2.E = 0;
                    aj2.c = 0;
                } else {
                    aj2.c = (short)(aj2.c + 1);
                    if (aj2.o - aj2.f > f.a.o) {
                        if (aj2.o > n3 - 100) {
                            aj2.o = (short)(aj2.o - 3);
                        }
                    } else if (aj2.o + aj2.f < f.a.o && aj2.o < n3 + 100) {
                        aj2.o = (short)(aj2.o + 3);
                    }
                }
            } else if (aj2.E == 2) {
                if (this.D < 10 + b) {
                    this.D = (short)(this.D + 5);
                }
                if (aj2.p < n2 + 10 + b) {
                    aj2.p = (short)(aj2.p + 5);
                } else {
                    if (c != null) {
                        c.a(true);
                        c = null;
                    }
                    aj2.E = 0;
                }
            }
        } else if (aj2.k != 3) {
            if (aj2.k == 2) {
                if (aj2.s == 0) {
                    aj2.g = (byte)(aj2.g + 1);
                    if (aj2.g < 15) {
                        aj2.p = (short)(aj2.p - 5);
                    } else if (aj2.g < 25) {
                        if (aj2.o - aj2.f > f.a.o) {
                            if (aj2.o > n3 - 100) {
                                aj2.o = (short)(aj2.o - 3);
                            }
                        } else if (aj2.o + aj2.f < f.a.o && aj2.o < n3 + 100) {
                            aj2.o = (short)(aj2.o + 3);
                        }
                    } else if (aj2.g < 35 && aj2.p < n2 + 60 + b) {
                        aj2.e(1);
                        aj2.p = (short)(aj2.p + 15);
                        if (aj2.p > n2 + b) {
                            this.D = (short)(this.D + 8);
                        }
                    } else {
                        aj2.l(0);
                        l = (byte)((l + 1) % a[o].length);
                    }
                } else if (aj2.s == 1) {
                    if (aj2.c.c() != 1) {
                        aj2.e(1);
                    }
                    if (aj2.a == null) {
                        aj2.a = j.a("/longAttack.sprite", "/longAttack.png");
                        aj2.j = (byte)t.a(2, 4);
                    }
                    if (aj2.a.c() == 2) {
                        if (aj2.g < r) {
                            if (aj2.o < c - aj2.f) {
                                aj2.o = (short)(aj2.o + q);
                                if (aj2.o > n3 + 100) {
                                    aj2.o = (short)(n3 + 100);
                                } else if (aj2.o < n3 - 100) {
                                    aj2.o = (short)(n3 - 100);
                                }
                            }
                        } else if (aj2.o > a + aj2.f) {
                            aj2.o = (short)(aj2.o - -q);
                            if (aj2.o > n3 + 100) {
                                aj2.o = (short)(n3 + 100);
                            } else if (aj2.o < n3 - 100) {
                                aj2.o = (short)(n3 - 100);
                            }
                        }
                        if (aj2.g < 50) {
                            aj2.g = (byte)(aj2.g + 1);
                        } else {
                            aj2.g = 0;
                            aj2.a.a(3);
                        }
                    } else if (aj2.a.b()) {
                        if (aj2.a.c() == 3) {
                            if (aj2.b == null) {
                                aj2.b = j.a(ao.a[5] + ".sprite", ao.a[5]);
                                aj2.b.a(33);
                            }
                            if ((l = (byte)(l + 1)) >= a[o].length) {
                                l = 0;
                            }
                            aj2.l(0);
                            aj2.a = null;
                        } else {
                            aj2.a.a(aj2.a.c() + 1);
                        }
                    }
                } else if (aj2.s == 2) {
                    int n4;
                    aj2.e(1);
                    aj2.g = (byte)(aj2.g + 1);
                    if (aj2.g == 1) {
                        this.a(aj2, 5);
                    }
                    if ((n4 = l.size()) == 0) {
                        aj2.E = 0;
                        aj2.k = 0;
                        if ((l = (byte)(l + 1)) >= a[o].length) {
                            l = 0;
                        }
                    }
                }
            } else if (aj2.k == 5) {
                aj2.e(0);
                if (aj2.E == 2) {
                    aj2.p = (short)(aj2.p - 5);
                    if (aj2.p < 30 + b) {
                        this.D = (short)(this.D - 5);
                        if (this.D < -10) {
                            f.d(aj2);
                            j.c(214);
                            if (c != null) {
                                c.a(true);
                                c = null;
                            }
                        }
                    }
                }
                if (!af.b && !y) {
                    a = true;
                    y = true;
                    a = null;
                    f.D();
                }
            }
        }
    }

    private void g(aj aj2) {
        aj2.c.a = aj2.N;
        if (aj2.k == 0) {
            y = false;
            if (aj2.k <= 0) {
                af.a(aj2.o - a.d(), aj2.p - a.e() - aj2.c.n() / 2);
                aj2.k = (short)5;
                a = null;
                aj2.a = null;
                a = false;
                a.a(true);
                aj2.e(0 + aj2.D);
                return;
            }
            if (b != null && !f.b.a) {
                b = null;
            }
            this.n = (byte)40;
            if (aj2.E == 0) {
                if (p > 10) {
                    p = 0;
                    aj2.E = 1;
                    return;
                }
                if (aj2.o - aj2.q / 2 >= f.a.o) {
                    aj2.D = 0;
                    aj2.e(0);
                    aj2.j = (short)2;
                } else if (aj2.o + aj2.q / 2 <= f.a.o) {
                    aj2.D = (short)8;
                    aj2.e(8);
                    aj2.j = (short)3;
                } else {
                    aj2.D = 0;
                    aj2.e(0);
                }
                if (aj2.f < this.n) {
                    aj2.f = (byte)(aj2.f + 1);
                }
                aj2.c = (short)(aj2.c + 1);
                if (Math.abs(f.a.o - aj2.o) < aj2.f && Math.abs(f.a.p - aj2.p) < aj2.r / 2) {
                    if (aj2.f >= this.n) {
                        aj2.l(2);
                        aj2.s = 1;
                        l = 0;
                    }
                } else if (aj2.c > 20) {
                    if (aj2.c > t.a(50, 70)) {
                        aj2.c = 0;
                    }
                    if (aj2.a(f.a.o, f.a.p - f.a.r / 2, aj2.f, aj2.g) && aj2.f >= this.n) {
                        if (t.d(10) < 3 && l < 2) {
                            aj2.E = 1;
                            l = (byte)(l + 1);
                        } else {
                            l = 0;
                            aj2.l(3);
                            aj2.s = (byte)t.d(2);
                        }
                        aj2.f = 0;
                    }
                    if (aj2.f >= this.n) {
                        if (t.d(10) < 7 && l < 2) {
                            aj2.E = 1;
                        } else {
                            aj2.l(3);
                        }
                    }
                }
            } else if (aj2.E == 1) {
                if (aj2.b == null) {
                    aj2.b = j.a(ao.a[9] + ".sprite", ao.a[9]);
                }
                if (aj2.c.c() != 1 + aj2.D) {
                    aj2.e(1 + aj2.D);
                }
                aj2.b.a(20);
                if (aj2.c.c()) {
                    aj2.g = 0;
                    aj2.E = (short)2;
                    aj2.f = 0;
                    aj2.s = 0;
                    l = (byte)(l + 1);
                    if (j != null) {
                        ac ac2 = j.a((ac)aj2.c);
                        ac2.a(16 + (aj2.D == 0 ? 0 : 1));
                        j.addElement(ac2);
                        j.addElement("" + aj2.o);
                        j.addElement("" + aj2.p);
                    }
                    if (c != null) {
                        c.a(true);
                        c = null;
                    }
                }
            } else {
                aj2.f = (byte)(aj2.f + 1);
                if (aj2.f > this.n) {
                    aj2.E = 0;
                    aj2.g = 0;
                    aj2.e(2 + aj2.D);
                    aj2.b.a(21);
                    aj2.l(2);
                    int n2 = f.a.o + (aj2.D == 0 ? aj2.q / 2 + f.a.q / 2 + 2 : -aj2.q / 2 - f.a.q / 2 - 2);
                    short s2 = f.a.p;
                    if (f.b(n2, s2)) {
                        aj2.c(n2, s2);
                    } else {
                        aj2.D = (byte)(aj2.D == 0 ? 9 : 0);
                        n2 = f.a.o + (aj2.D == 0 ? aj2.q / 2 + f.a.q / 2 + 2 : -aj2.q / 2 - f.a.q / 2 - 2);
                        aj2.c(n2, s2);
                    }
                }
            }
        } else if (aj2.k == 3) {
            if (f == null) {
                f = new byte[]{17};
            }
            aj2.e(4 + aj2.D);
            if (aj2.c.e() == 6) {
                if (aj2.s == 0) {
                    int n3 = 0;
                    n3 = Math.abs(f.a.o - aj2.o) <= aj2.q ? (aj2.p > f.a.p ? 0 : 1) : (aj2.o > f.a.o ? 2 : 3);
                    this.a(aj2, 50 + n3);
                } else if (b == null) {
                    b = new ao(this, aj2);
                    b.a(f[0]);
                    this.a(b);
                }
            }
            if (aj2.c.b()) {
                aj2.l(0);
            }
        } else if (aj2.k == 2) {
            if (aj2.s == 0) {
                aj2.g = (byte)(aj2.g + 1);
                if (aj2.g > 2) {
                    aj2.g = 1;
                }
                aj2.f = (byte)(this.n - 15);
            } else {
                if (aj2.a == null) {
                    aj2.a = j.a("/sheAttack.sprite", "sheAttack");
                }
                aj2.e(3 + aj2.D);
                aj2.a.a(3 + aj2.D);
                aj2.f = 0;
            }
            if (aj2.c.b()) {
                aj2.l(0);
                aj2.b = null;
            }
        } else if (aj2.k == 5 && !af.b && !y) {
            a = true;
            aj2.e(6 + aj2.D);
            if (aj2.b == null) {
                aj2.b = j.a(ao.a[9] + ".sprite", ao.a[9]);
            }
            aj2.b.a(22);
            if (aj2.c.c()) {
                aj2.b = null;
                aj2.e(7 + aj2.D);
                y = true;
                f.D();
            }
        }
    }

    private void h(aj aj2) {
        if (b == null) {
            b = new short[][]{{80, 110, 240, 110, 420, 110, 60, 280, 440, 280, 440, 410, 60, 410}, {640, 440, 810, 440, 620, 530, 840, 530}, {1210, 320, 1370, 320, 1210, 500, 1370, 500}, {60, 340, 270, 350, 75, 530, 270, 530, 160, 440}, {640, 440, 810, 440, 620, 530, 840, 530, 720, 460}};
        }
        if (aj2.k == 0) {
            y = false;
            if (f == null) {
                f = new byte[]{5};
            }
            if (aj2.k <= 0) {
                af.a(aj2.o - a.d(), aj2.p - a.e() - aj2.c.n() / 2);
                aj2.k = (short)5;
                a = null;
                y = false;
                a = false;
                a.a(true);
                aj2.E = 0;
                aj2.e(0);
                return;
            }
            if (p > 5) {
                p = 0;
                aj2.E = 0;
            }
            aj2.e(0);
            if (aj2.E == 0) {
                aj2.a = 100;
                if (aj2.i == null) {
                    aj2.i = j.a("/ssattack.sprite", "ssattack");
                    if (this.z) {
                        aj2.U = 0;
                        aj2.g = 1;
                    } else {
                        aj2.U = (short)(aj2.c.n() + 2);
                    }
                }
                aj2.i.a(4);
                if (aj2.i.c()) {
                    aj2.i.a(5);
                    aj2.E = 1;
                }
                aj2.i.a();
            } else if (aj2.E == 1) {
                aj2.i.a();
                if (this.z) {
                    aj2.U = (short)(aj2.U + aj2.c.n() / 10);
                    if (aj2.U > aj2.c.n()) {
                        aj2.U = (short)aj2.c.n();
                        this.z = false;
                        aj2.E = (short)2;
                        aj2.i = null;
                        aj2.c.a((short[])null);
                        aj2.a = 0;
                    }
                } else {
                    aj2.U = (short)(aj2.U - aj2.c.n() / 10);
                    if (aj2.U <= 0) {
                        aj2.U = 0;
                        aj2.E = (short)2;
                        this.z = true;
                        aj2.i = null;
                        aj2.g = 0;
                        aj2.c.a((short[])null);
                        this.E = (short)100;
                        if (c != null) {
                            c.a(true);
                            c = null;
                        }
                    }
                }
            } else {
                if (o != 0) {
                    this.E = (short)(this.E - 1);
                    if (this.E < 0) {
                        aj2.E = 0;
                        return;
                    }
                }
                if (aj2.f < this.n) {
                    aj2.f = (byte)(aj2.f + 1);
                    return;
                }
                if (!this.z) {
                    if (!aj2.a(f.a.o, f.a.p - f.a.r / 2, aj2.f, aj2.g)) {
                        aj2.g = 0;
                        aj2.f = 0;
                        aj2.k = (short)2;
                    }
                } else {
                    int n2 = t.d(b[o].length / 2);
                    int n3 = b[o][n2 * 2] + t.a(-10, 10);
                    int n4 = b[o][n2 * 2 + 1] + t.a(-20, 20);
                    int n5 = 0;
                    while (!t.a(n3 - aj2.q / 2, n4 - aj2.r, aj2.q, aj2.r, a.d(), a.e(), af.b, af.c) || f.a(aj2, a)) {
                        n2 = (n2 + 1) % (b[o].length / 2);
                        n3 = b[o][n2 * 2] + t.a(-10, 10);
                        n4 = b[o][n2 * 2 + 1] + t.a(-20, 20);
                        if (++n5 <= b[o].length / 2) continue;
                    }
                    aj2.c(n3, n4);
                    aj2.E = 0;
                }
            }
        } else if (aj2.k != 6) {
            if (aj2.k == 3) {
                if (aj2.f == null) {
                    aj2.f = j.a("/ssattack.sprite", "ssattack");
                }
                if (aj2.g == 0) {
                    aj2.e(4);
                    if (aj2.c.c()) {
                        aj2.e(5);
                        aj2.f.a(1);
                        aj2.g = 1;
                    }
                } else if (aj2.g == 1) {
                    if (aj2.f.c()) {
                        aj2.f.a(2);
                        aj2.g = (byte)2;
                    }
                } else {
                    int n6 = l.size();
                    int n7 = 0;
                    for (int i2 = 0; i2 < n6; ++i2) {
                        x x2 = (x)l.elementAt(i2);
                        if (x2.s < 50) continue;
                        ++n7;
                    }
                    if (n7 == 0) {
                        aj2.f.a(3);
                        if (aj2.f.c()) {
                            b = null;
                            aj2.k = 0;
                            aj2.f = null;
                        }
                    }
                }
            } else if (aj2.k == 2) {
                if (aj2.g == 0) {
                    aj2.e(1);
                    if (aj2.c.c()) {
                        aj2.e(2);
                        aj2.g = 1;
                        if (aj2.a(f.a.o, f.a.p, aj2.q, aj2.r) || o < 2) {
                            if (t.d(100) < 20 * o && o > 1) {
                                int n8 = 6;
                                if (o > 2) {
                                    n8 = 5;
                                }
                                this.a(aj2, 50 + t.a(n8, 9));
                            } else {
                                int n9 = 0;
                                n9 = Math.abs(f.a.p - f.a.r / 2 - (aj2.p - aj2.r / 2)) <= aj2.r / 2 + f.a.r / 2 ? (aj2.o > f.a.o ? 2 : 3) : (aj2.p > f.a.p ? 0 : 1);
                                this.a(aj2, 50 + n9);
                            }
                        } else {
                            this.a(aj2, 50 + t.a(7, 9));
                        }
                    }
                } else if (aj2.g == 1) {
                    int n10 = l.size();
                    int n11 = 0;
                    for (int i3 = 0; i3 < n10; ++i3) {
                        x x3 = (x)l.elementAt(i3);
                        if (x3.s < 50) continue;
                        ++n11;
                    }
                    if (n11 == 0) {
                        aj2.e(3);
                        if (aj2.c.c()) {
                            aj2.e(0);
                            aj2.k = 0;
                        }
                    }
                }
            } else if (aj2.k == 5 && !af.b && !y) {
                a = true;
                if (aj2.E == 0) {
                    if (a == null) {
                        this.a(26, (int)aj2.o, aj2.p - aj2.c.n() * 1 / 2, 2);
                    }
                    if (a[0].size() == 0) {
                        aj2.E = 1;
                        a = null;
                    }
                } else {
                    if (a == null) {
                        this.a(26, (int)aj2.o, aj2.p - aj2.c.n() * 1 / 5, 3);
                    }
                    if (a[0].size() == 0) {
                        f.d(aj2);
                        y = true;
                        f.D();
                    }
                }
            }
        }
    }

    private void i(aj aj2) {
        if (aj2.k == 6) {
            return;
        }
        if (aj2.k == 5) {
            y = false;
            if (aj2.j == 0) {
                aj2.e(14);
            } else if (aj2.j == 1) {
                aj2.e(12);
            } else if (aj2.j == 2) {
                aj2.e(13);
            } else if (aj2.j == 3) {
                aj2.e(15);
            }
            if (!af.b && !y) {
                a = true;
                if (aj2.E == 0) {
                    if (a == null) {
                        this.a(26, (int)aj2.o, aj2.p - aj2.c.n() * 1 / 2, 2);
                    }
                    if (a[0].size() == 0) {
                        aj2.E = 1;
                        a = null;
                    }
                } else {
                    if (a == null) {
                        this.a(26, (int)aj2.o, aj2.p - aj2.c.n() * 1 / 5, 3);
                    }
                    if (a[0].size() == 0) {
                        y = true;
                        f.D();
                    }
                }
            }
            return;
        }
        if (aj2.k == 3) {
            aj2.e(16);
            if (aj2.c.c()) {
                if (!f.b.a) {
                    if (f.b.b == g[0]) {
                        b = new ao(this, aj2);
                        b.a(g[1]);
                        this.a(b);
                    } else {
                        b = null;
                        aj2.a(true);
                    }
                } else if (f.b.b == f[0]) {
                    if (aj2.g == 1) {
                        this.a(b);
                    }
                } else if (f.b.b == g[0] && aj2.g == 2) {
                    this.a(b);
                }
                aj2.g = (byte)(aj2.g + 1);
            }
            return;
        }
        if (aj2.k == 2 && aj2.f != 0) {
            f.a(1, 4, 1);
        }
        if (aj2.k <= 0) {
            af.a(aj2.o - a.d(), aj2.p - a.e() - aj2.c.n() / 2);
            aj2.k = (short)5;
            a = null;
            y = false;
            a = false;
            a.a(true);
            return;
        }
        if (p > 5) {
            p = 0;
            aj2.f = this.n;
        }
        if (f == null) {
            if (o == 0) {
                f = new byte[]{21};
                g = new byte[]{23, 20};
            } else {
                f = new byte[]{43};
                g = new byte[]{23, 42};
            }
            y = false;
        }
        if (aj2.k < 300) {
            l = this.m = (byte)2;
        }
        if (aj2.f < this.n) {
            aj2.f = (byte)(aj2.f + 1);
            return;
        }
        boolean bl = false;
        if (!aj2.a(f.a.o, f.a.p - f.a.r / 2, aj2.f, aj2.g)) {
            if (l >= this.m) {
                bl = true;
                b = new ao(this, aj2);
                if (t.d(100) > 70) {
                    b.a(f[t.d(f.length)]);
                } else {
                    b.a(g[0]);
                }
            }
        } else if (l > 0 && t.d(100) < 10) {
            bl = true;
            b = new ao(this, aj2);
            b.a(g[0]);
        }
        if (bl) {
            l = 0;
            aj2.f = (byte)15;
            aj2.g = 0;
            aj2.l(3);
            return;
        }
        boolean bl2 = false;
        if (Math.abs(f.a.o - aj2.o) < aj2.f && Math.abs(f.a.p - f.a.r / 2 - (aj2.p - aj2.r / 2)) < aj2.r / 2 + f.a.r / 2 + 2) {
            if (aj2.o - f.a.o <= 0) {
                aj2.j = (short)3;
            } else if (aj2.o - f.a.o > 0) {
                aj2.j = (short)2;
            }
            bl2 = true;
        }
        if (Math.abs(f.a.p - aj2.p) < aj2.g && Math.abs(f.a.o - aj2.o) < aj2.q / 2 + f.a.q / 2) {
            if (aj2.p - f.a.p <= 0) {
                aj2.j = 1;
            } else if (aj2.p - f.a.p > 0) {
                aj2.j = 0;
            }
            bl2 = true;
        }
        if (bl2) {
            aj2.l(2);
            aj2.f = 0;
            aj2.c = 0;
            l = (byte)(l + 1);
        } else if (aj2.c > 5) {
            int n2 = aj2.j;
            bl2 = false;
            aj2.f = this.n;
            if (aj2.k != 1) {
                aj2.l(1);
            }
            if (aj2.o - f.a.o <= -aj2.q / 2) {
                if (f.b(aj2.o + (aj2.n + aj2.q / 2), aj2.p)) {
                    n2 = 3;
                }
            } else if (aj2.o - f.a.o > aj2.q / 2) {
                if (f.b(aj2.o - (aj2.n + aj2.q / 2), aj2.p)) {
                    n2 = 2;
                }
            } else if (aj2.p - f.a.p <= -aj2.r / 2) {
                if (f.b(aj2.o, aj2.p + aj2.o + aj2.r / 2)) {
                    n2 = 1;
                }
            } else if (aj2.p - f.a.p > aj2.r / 2) {
                if (f.b(aj2.o, aj2.p - aj2.r / 2 - aj2.o)) {
                    n2 = 0;
                }
            } else {
                aj2.a(false);
            }
            aj2.j = (byte)n2;
        } else {
            aj2.c = (short)(aj2.c + 1);
        }
    }

    public void b(Graphics graphics) {
        switch (this.s) {
            case 1: {
                this.F();
                if (this.B >= 9 && this.B < 10) break;
                this.B = (byte)(this.B + 1);
                break;
            }
            case 2: {
                this.E();
                this.B = (byte)(this.B + 1);
                break;
            }
        }
        if (a == null) {
            a = new String[]{"\u6218\u4e89\u4f1a\u9020\u5c31\u82f1\u96c4\u8c6a\u6770\uff0c\u4f1a\u8361\u6da4\u4e00\u5207\u6c61\u6ce5\u6d4a\u6c34", "\u2014\u2014\u5df4\u987f", "\u52c7\u6c14\u548c\u6bc5\u529b\u5c31\u662f\u9b54\u529b\u62a4\u8eab\u7b26, \u5728\u5b83\u9762\u524d, \u56f0\u96be\u4f1a\u6d88\u5931, \u4e00\u5207\u969c\u788d\u4f1a\u65e0\u5f71\u65e0\u8e2a.", "\u2014\u2014\u7ea6\u7ff0\u2022\u6606\u897f\u2022\u4e9a\u5f53\u65af", "\u82f1\u96c4\u4e0d\u4ec5\u6bd4\u666e\u901a\u4eba\u6709\u52c7\u6c14\uff0c\u800c\u4e14\u80fd\u628a\u4e94\u5206\u79cd\u52c7\u6c14\u65e0\u9650\u671f\u5730\u5ef6\u957f", "\u2014\u2014\u7231\u9ed8\u751f", "\u6bcf\u4e2a\u82f1\u96c4\u7684\u80cc\u540e\u90fd\u9690\u85cf\u7740\u4e00\u6bb5\u60b2\u5267", "\u2014\u2014\u8d39\u5179\u6770\u7f57", "\u867d\u7136\u662f\u82f1\u96c4\uff0c\u4e5f\u4e0d\u514d\u7455\u75b5", "\u2014\u2014\u62c9\u52b3\u58eb\u798f\u53e4", "\u6709\u52c7\u6c14\u627f\u62c5\u547d\u8fd0\u8fd9\u624d\u662f\u82f1\u96c4\u597d\u6c49", "\u2014\u2014\u8d6b\u585e", "\u82f1\u96c4\u5c31\u662f\u5bf9\u4efb\u4f55\u4e8b\u90fd\u5168\u529b\u4ee5\u8d74\uff0c\u81ea\u59cb\u81f3\u7ec8\uff0c\u5fc3\u65e0\u65c1\u9a9b\u7684\u4eba", "\u2014\u2014\u6ce2\u7279\u83b1\u5c14", "\u5fd7\u4e0d\u5f3a\u8005\u667a\u4e0d\u8fbe", "\u2014\u2014 \u58a8\u7fdf", "\u96c4\u5fc3\u58ee\u5fd7\u662f\u832b\u832b\u9ed1\u591c\u4e2d\u7684\u5317\u6597\u661f", "\u2014\u2014\u4f5a\u540d", "\u82f1\u96c4\u5c31\u662f\u8fd9\u6837\u4e00\u4e2a\u4eba\uff0c\u4ed6\u5728\u51b3\u5b9a\u6027\u5173\u5934\u505a\u4e86\u4e3a\u4eba\u7c7b\u793e\u4f1a\u7684\u5229\u76ca\u6240\u9700\u8981\u7684\u4e8b", "\u2014\u2014\u4f0f\u5951\u514b", "\u82f1\u96c4\u5c31\u662f\u5bf9\u4efb\u4f55\u505a\u4ed6\u80fd\u505a\u7684\u4e8b\uff0c\u800c\u5e73\u5e38\u4eba\u5c31\u505a\u4e0d\u5230\u8fd9\u4e00\u70b9", "\u2014\u2014\u7f57\u66fc\u2022\u7f57\u5170", "\u82f1\u96c4\u5c31\u662f\u5bf9\u4efb\u4f55\u4e8b\u90fd\u5168\u529b\u4ee5\u8d74\uff0c\u81ea\u59cb\u81f3\u7ec8\uff0c\u5fc3\u65e0\u65c1\u9e5c\u7684\u4eba", "\u2014\u2014\u6ce2\u7279\u83b1\u5c14"};
            t = (byte)t.d(a.length / 2);
        }
        t.a(a[t * 2], 20, af.c / 2 - 30, af.b - 40, 20, 0xFFFFFF);
        j.a(a[t * 2 + 1], af.b - 10, af.c / 2 - 30 + t.a * (af.a + 1) + 2, 24, 0xFFFFFF, 2000);
        if (this.B >= 12) {
            if (a != null) {
                t = (byte)((t + 1) % (a.length / 2));
            }
            t.b();
            this.B = (short)11;
            this.A = 1;
        }
        j.a(170, af.b / 2, af.c - 10, 33);
        j.a((byte)1, af.b / 2 - 55, af.c - 18, this.B * 10, 2, true, 20, 5497087, 2000);
        j.a(af.b / 2 - 55, af.c - 18, af.b / 2 - 55 + this.B * 10, af.c - 18, 20, 1934065, 2000);
        String string = "" + (this.B * 9 + 1) + "%";
        t.a(0, string, af.b / 2 + 10, af.c - 30, 2000);
    }

    private void E() {
        try {
            switch (this.B) {
                case 1: {
                    j.a();
                    t.a();
                    if (!o) {
                        f.r();
                    }
                    A = false;
                    H = false;
                    this.N = false;
                    w = false;
                    this.O = false;
                    this.C = false;
                    d = null;
                    j = null;
                    e = null;
                    f.k();
                    af.c(af.c);
                    if (a != null) {
                        a.b();
                        s.a = null;
                        a = null;
                    }
                    f.a(0, 2, 0);
                    r = 0;
                    this.b = null;
                    k = a.a();
                    g = a.a();
                    f.d(a.a());
                    break;
                }
                case 3: {
                    a = new s();
                    a.a(this);
                    a.a(g);
                    a.a(0);
                    a.a(1);
                    break;
                }
                case 4: {
                    a.a(2);
                    break;
                }
                case 5: {
                    a.a(3);
                    a.a(4);
                    a.b(af.b, af.c);
                    a = a.a();
                    b = a.a();
                    c = a.a();
                    d = a.a();
                    break;
                }
                case 7: {
                    if (a == null) {
                        this.p();
                    }
                    a.c(a.a(), a.a());
                    f.a.j = a.a();
                    a.e(4);
                    if (!o) {
                        this.f(a);
                    } else {
                        f.a.k = a.a();
                    }
                    a.a(true);
                    f.s(a);
                    break;
                }
                case 9: {
                    this.l(a);
                    break;
                }
                case 10: {
                    int n2;
                    int n3;
                    a = true;
                    f.a(1);
                    f.o();
                    j = a.a();
                    b = a.a();
                    ad.b = a.a();
                    f.a(j);
                    if (!o) {
                        for (n3 = 0; n3 < h.length; ++n3) {
                            f.h[n3] = a.a();
                            f.i[n3] = a.a();
                        }
                        c = a.a();
                        d = a.a();
                        e = a.a();
                        f = a.a();
                        e = a.c();
                        n = a.a();
                        if (n) {
                            c = a.a();
                            d = a.a();
                            f = a.a();
                            g = a.a();
                            c = a.a();
                        }
                        this.c(a);
                    }
                    l = k;
                    k = true;
                    d.a = a.a();
                    r = a.a();
                    p = a.a();
                    if (p) {
                        f = new Vector();
                        n3 = a.a();
                        for (int i2 = 0; i2 < n3; ++i2) {
                            short[] sArray = new short[]{a.a(), a.a(), a.a(), a.a()};
                            f.addElement(sArray);
                        }
                    }
                    D = a.a();
                    a.a(D);
                    n3 = o.size();
                    for (n2 = 0; n2 < n3; ++n2) {
                        x x2 = (x)o.elementAt(n2);
                        j.b(x2.c.a);
                        x2.c.a = (short)(x2.c.a + D);
                        j.a(x2.c.a);
                    }
                    af.a(a.a(), -1);
                    if (a.a()) {
                        this.j(y);
                    } else {
                        this.j(0);
                    }
                    if (a.a() > 0) {
                        this.d(o, p, f);
                    }
                    if (o) {
                        o = false;
                        a.a();
                    } else {
                        o = a.a();
                        a.b();
                    }
                    for (n2 = 165; n2 <= 209; ++n2) {
                        if (n2 == 174) continue;
                        j.a(n2);
                    }
                    for (n2 = 3; n2 < t.a.length - 1; ++n2) {
                        j.a(t.a[n2]);
                    }
                    j.a(84);
                    j.a(134);
                    a = j.a(ao.a[11] + ".sprite", ao.a[11]);
                    j.a(j.a);
                    break;
                }
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void F() {
        switch (this.B) {
            case 1: {
                j.a();
                A = false;
                H = false;
                this.N = false;
                this.O = false;
                this.C = false;
                w = false;
                if (!this.q) {
                    o = false;
                    aq.a("event");
                }
                this.q = false;
                d = null;
                j = null;
                e = null;
                f.k();
                System.gc();
                break;
            }
            case 2: {
                D = 0;
                j.a(37);
                j.a(85);
                af.c(af.c);
                if (a != null) {
                    a.b();
                    s.a = null;
                    a = null;
                }
                f.a(0, 2, 0);
                r = 0;
                this.b = null;
                s = false;
                j = true;
                b = true;
                ad.b = true;
                u = true;
                break;
            }
            case 3: {
                a = new s();
                a.a(this);
                a.a(g);
                a.a(0);
                break;
            }
            case 4: {
                a.a(1);
                a.a(2);
                break;
            }
            case 5: {
                a.a(3);
                a.a(4);
                a.b(af.b, af.c);
                r = true;
                a = 0;
                b = 0;
                c = f.a.a;
                d = f.a.b;
                if (b != null) {
                    b.a(true);
                    b = null;
                }
                l = k;
                k = true;
                break;
            }
            case 8: {
                break;
            }
            case 9: {
                for (int i2 = 165; i2 <= 209; ++i2) {
                    if (i2 == 174) continue;
                    j.a(i2);
                }
                break;
            }
            case 10: {
                int n2;
                if (a != null) {
                    a.a(D);
                }
                int n3 = o.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    x x2 = (x)o.elementAt(n2);
                    j.b(x2.c.a);
                    x2.c.a = (short)(x2.c.a + D);
                    j.a(x2.c.a);
                }
                j.a(134);
                for (n2 = 3; n2 < t.a.length - 1; ++n2) {
                    j.a(t.a[n2]);
                }
                j.a(84);
                a = j.a(ao.a[11] + ".sprite", ao.a[11]);
                j.a(j.a);
                f.a(j);
                break;
            }
        }
    }

    public static void a(r r2) {
        r2.q = (short)16;
        r2.r = (short)8;
        c.addElement(r2);
        m = true;
    }

    public void b(r r2) {
        r2.b = null;
        c.removeElement(r2);
        m = true;
    }

    public static void b(int n2, int n3, int n4) {
        for (int i2 = 0; i2 < 4; ++i2) {
            if (h[i2] != n3 || i[i2] != n4) continue;
            f.h[i2] = 0;
            f.a[i2] = null;
            break;
        }
        f.h[n2] = (byte)n3;
        f.i[n2] = (byte)n4;
        switch (h[n2]) {
            case 1: {
                f.a[n2] = r.b[n4];
                break;
            }
        }
    }

    public void c(int n2, int n3, int n4) {
        switch (h[n2]) {
            case 1: {
                if (a[n2] == null) break;
                a[n2].b(n3, n4 - 2, 2000);
                break;
            }
            case 2: {
                if (f.a.b[i[n2]] == 0) break;
                ao.a.a(f.a.c[i[n2]]);
                ao.a.a(n3, n4, 2000);
                break;
            }
        }
    }

    public void e(int n2) {
        switch (h[n2]) {
            case 1: {
                int n3;
                if (a[n2] == null || !r.a(a, a[n2])) break;
                for (n3 = 0; n3 < r.b.length; ++n3) {
                    if (r.b[n3] == null || r.b[n3] != a[n2]) continue;
                    r.b[n3] = null;
                    break;
                }
                n3 = 0;
                r r2 = null;
                for (int i2 = 0; i2 < r.b.length; ++i2) {
                    if (r.b[i2] == null || r.b[i2].a != f.a[n2].a || r.b[i2].s != f.a[n2].s) continue;
                    ++n3;
                    r2 = r.b[i2];
                    break;
                }
                if (n3 <= 0) {
                    f.a[n2] = null;
                    break;
                }
                f.a[n2] = r2;
                break;
            }
            case 2: {
                if (!b) {
                    return;
                }
                if (f.a.b[i[n2]] == 0 || f.a.k == 3 || a != null) break;
                ao ao2 = new ao(this, a);
                ao2.a(f.a.b[i[n2]]);
                if (f.a.l >= ao2.b || !t.c) {
                    a = ao2;
                    a.l(3);
                    f.a.g = f.a.c == 0 ? (byte)0 : (byte)4;
                    f.a.a = 5;
                    f.a.c = false;
                    if (!t.c) break;
                    a.c(-f.a.b);
                    break;
                }
                if (!f) {
                    i i3 = j.a("/npc/npc_mpover.s", this);
                    i3.a("main");
                    f = true;
                    break;
                }
                if (af.b.size() != 0) break;
                af.a("\u9b54\u6cd5\u503c\u4e0d\u591f", 2000, 500);
            }
        }
    }

    public static void m() {
        boolean bl = false;
        switch (++e) {
            case 1: {
                bl = true;
                v = 1;
                break;
            }
            case 50: {
                bl = true;
                v = (byte)2;
                break;
            }
            case 150: {
                bl = true;
                v = (byte)3;
                break;
            }
            case 350: {
                bl = true;
                v = (byte)4;
                break;
            }
            case 600: {
                bl = true;
                v = (byte)5;
                break;
            }
            case 900: {
                bl = true;
                v = (byte)6;
                break;
            }
            case 1500: {
                bl = true;
                v = (byte)7;
                break;
            }
            case 2500: {
                bl = true;
                v = (byte)8;
                break;
            }
            case 4000: {
                bl = true;
                v = (byte)9;
                break;
            }
            case 6000: {
                bl = true;
                v = (byte)10;
                break;
            }
        }
        if (bl) {
            i i2 = j.a("/npc/chenghao.s", af.a);
            if (i2 != null) {
                i2.a("main");
            }
            r = false;
        }
    }

    public void c(Graphics graphics) {
        int n2;
        int n3;
        if (this.Q) {
            this.j(graphics);
        } else if (a != null) {
            if (w) {
                graphics.setColor(592146);
                graphics.fillRect(0, 0, (int)af.b, (int)af.c);
                n3 = j.b(5);
                n2 = j.a(5);
                graphics.drawImage(j.a(5), (int)C, af.c / 2 - n2 / 2, 0);
                graphics.drawImage(j.a(5), C + n3, af.c / 2 - n2 / 2, 0);
                graphics.drawImage(j.a(5), C + n3 * 2, af.c / 2 - n2 / 2, 0);
                C = (short)(C - 1);
                if (C <= -n3) {
                    C = 0;
                }
            } else {
                a.a(graphics);
                this.d(af.b / 2, 80);
            }
        }
        this.k(graphics);
        n3 = b.size();
        for (n2 = 0; n2 < n3; ++n2) {
            aj aj2 = (aj)b.elementAt(n2);
            if (aj2 == null || aj2.d != 3 || aj2.i != 3 || j == null) continue;
            int n4 = j.size();
            for (int i2 = n4 - 3; i2 >= 0; i2 -= 3) {
                ac ac2 = (ac)j.elementAt(i2);
                int n5 = Integer.parseInt((String)j.elementAt(i2 + 1));
                int n6 = Integer.parseInt((String)j.elementAt(i2 + 2));
                ac2.a();
                ac2.b(n5 - a.d(), n6 - a.e());
                if (!ac2.b()) continue;
                j.removeElementAt(i2);
                j.removeElementAt(i2);
                j.removeElementAt(i2);
            }
        }
        this.f(graphics);
        this.i(graphics);
        if (r > 0) {
            // empty if block
        }
        if (this.O) {
            f.a(graphics);
        }
        if (A) {
            j.a(152, 0, 0, 20);
        }
        if (F) {
            this.b(graphics, 3, 3);
            if (!b.b) {
                this.h(graphics);
            }
        }
        if (this.b != null) {
            j.a((byte)1, 5, 60, 50, 6, false, 20, 0xFF0000, 2000);
            if (this.v > 0) {
                j.a((byte)1, 5, 60, this.v * 50 / this.w, 6, true, 20, 0xFF0000, 2000);
            }
        }
        if (c != null) {
            this.a((af.b - 75) / 2, af.c - 5, f.c.a, f.c.k, f.c.i, 75, 0xFFFF00);
            u = (byte)(u + 1);
            if (u > 20 || f.c.k <= 0) {
                u = 0;
                c = null;
            }
        }
        if (this.d >= 0) {
            if (this.d < 1) {
                this.d = (byte)(this.d + 1);
            } else {
                j.a((byte)1, this.l - 15 - a.d(), this.m - 17 - a.e(), 42, 180, true, 20, 0xF8FCF8, this.n);
            }
        }
        this.H();
        this.a(graphics, af.b - 1, af.c / 2);
        this.e(f.a.o - a.d(), f.a.p - a.e());
        this.e(graphics);
        if (this.N) {
            j.a(212, (int)af.b, 0, 24);
            j.a(212, 0, 0, 20, 2, 2000);
            j.a(212, 0, (int)af.c, 36, 3, 2000);
            j.a(212, (int)af.b, (int)af.c, 40, 1, 2000);
            this.H = (byte)(this.H + 1);
            if (this.H > 1) {
                this.N = false;
            }
        }
        this.I();
        this.g(graphics);
        this.G();
    }

    private synchronized void G() {
        int n2 = this.r.size();
        if (m || n2 > 0) {
            int n3 = 0;
            if (n3 < n2) {
                b.removeElement(this.r.elementAt(n3));
                this.r.removeElementAt(n3);
            }
            if (n2 > 0) {
                // empty if block
            }
            f.a(j);
            m = false;
        }
    }

    private void e(Graphics graphics) {
        if (B) {
            ad.e(graphics);
            t.a(e, N / 2, ad.b + 15, 176, 17, 7874576);
            t.a(f, N / 2, ad.b + 25 + af.a * 2, 176, 17, 7874576);
            if (F > 0) {
                F = (short)(F - 1);
            } else if (ap.b(131136)) {
                B = false;
                e = null;
                f = null;
                a = true;
                r = true;
            }
        }
    }

    private void f(Graphics graphics) {
        int n2 = c.size();
        for (int i2 = n2 - 1; i2 >= 0; --i2) {
            r r2 = (r)c.elementAt(i2);
            if (r2.c) {
                if (this.b == null) {
                    this.b = j.a("/djts.sprite", "/djts.png");
                }
                this.b.a();
                this.b.a(r2.o - a.d(), r2.p - 20 - a.e(), r2.p - a.e());
            }
            j.a(0, r2.o - r2.q / 2 - a.d(), r2.p - r2.r / 2 - a.e(), (int)r2.q, r2.r / 2, 6, 6, true, 20, 0x505050, 1);
            if (r2.c < 50) {
                r2.c = (byte)(r2.c + 1);
                continue;
            }
            if (r2.b == null) {
                r2.b = j.a("/ui/wqjf.sprite", "/ui/wqjf.png");
            }
            r2.b.a(2);
            r2.b.a();
            r2.b.a(r2.o - a.d(), r2.p - 8 - a.e(), r2.p - a.e());
            if (!r2.b.b()) continue;
            r2.c = 0;
        }
    }

    private void d(int n2, int n3) {
        if (!I || !ae.a) {
            return;
        }
        boolean bl = true;
        if (L < 172) {
            L = (short)(L + 28);
            bl = false;
        }
        L = (short)(af.b + 8);
        if (M < af.a + 2) {
            M = (short)(M + (af.a + 2) / 4);
            bl = false;
        }
        j.a((byte)1, n2 - L / 2, n3 - M / 2, L, M, true, 20, 10902350, 2000);
        j.a((byte)1, n2 - L / 2 - 1, n3 - M / 2 - 1, L + 1, M + 1, false, 20, 0x400000, 2000);
        j.a((byte)1, n2 - L / 2 - 2, n3 - M / 2 - 2, L + 3, M + 3, false, 20, 16312424, 2000);
        j.a((byte)1, n2 - L / 2 - 3, n3 - M / 2 - 3, L + 5, M + 5, false, 20, 7346184, 2000);
        if (bl) {
            if ((x = (byte)(x + 1)) > 20) {
                I = false;
            }
            j.a(h, n2, n3 - af.a / 2, 17, 0xFFFFFF, 2000);
        }
    }

    private void H() {
        if (this.C) {
            int n2;
            if (t.a(this.G - a.d(), this.H - a.e(), 1, 1, 0, 0, af.b, af.c)) {
                System.out.println("\u76ee\u6807\u5728\u5c4f\u5e55\u5185...");
                this.C = false;
                return;
            }
            if (this.c == null) {
                this.c = j.a("/arrow.sprite", "arrow");
            }
            this.I = (short)(this.I - 1);
            if (this.I <= 0) {
                if (this.I < -100) {
                    this.I = (short)18;
                }
                return;
            }
            int n3 = 0;
            int n4 = f.a.o - this.G;
            int n5 = f.a.p - this.H;
            int n6 = Math.abs(f.a.o - this.G);
            n3 = n6 >= (n2 = Math.abs(f.a.p - this.H)) ? (n4 > 0 ? 2 : 3) : (n5 > 0 ? 0 : 1);
            this.c.a(n3);
            this.c.a();
            int n7 = 64;
            int n8 = 70;
            switch (n3) {
                case 0: {
                    this.c.a(af.b / 2, n8 + 2, 2000);
                    break;
                }
                case 1: {
                    this.c.a(af.b / 2, af.c - 2, 2000);
                    break;
                }
                case 2: {
                    this.c.a(n8 / 2 + 2, af.c / 2 + n7 / 2, 2000);
                    break;
                }
                case 3: {
                    this.c.a(af.b - n8 / 2 - 2, af.c / 2 + n7 / 2, 2000);
                }
            }
        }
    }

    private void a(int n2, int n3, String string, int n4, int n5, int n6, int n7) {
        int n8;
        int n9 = 32;
        int n10 = 4;
        for (n8 = 0; n8 < n10; ++n8) {
            j.a((byte)1, n2 - 4 + 1, n3 - n9 + n8 * (n9 / n10), n6 + 8 - 2, n9 / n10, true, 20, 1260898 + n8 * 135202, 2000);
        }
        j.a(0, n2 - 4, n3 - n9, n6 + 8, n9, 6, 6, false, 20, 795706, 2000);
        j.a(0, n2 - 3, n3 - n9 + 1, n6 + 6, n9 - 2, 6, 6, false, 20, 13037303, 2000);
        j.a(string, n2 + n6 / 2, n3 - n9 + 2, 17, 12903646, 2000);
        n8 = n7 >> 16 & 0xFF;
        int n11 = n7 >> 8 & 0xFF;
        int n12 = n7 & 0xFF;
        if (n8 >= 205) {
            n8 /= 7;
        }
        if (n11 >= 205) {
            n11 /= 7;
        }
        if (n12 >= 205) {
            n12 /= 7;
        }
        int n13 = (n8 * 256 + n11) * 256 + n12;
        n4 = Math.min(n4, n5);
        j.a((byte)1, n2 + 1, n3 - 5 - 5, n6 - 1, 5, true, 20, 4407841, 2000);
        byte[] byArray = new byte[]{2, 3, 2, 1, 0};
        for (int i2 = 0; i2 < 5; ++i2) {
            j.a((byte)1, n2 + 1, n3 - 6 - i2, (n6 - 1) * n4 / n5, 1, true, 20, n7 - n13 * byArray[i2], 2000);
        }
        j.a(0, n2, n3 - 11, n6, 6, 6, 6, false, 20, 929853, 2000);
    }

    private void e(int n2, int n3) {
        if (d != null) {
            int n4 = d.size();
            block8: for (int i2 = n4 - 1; i2 >= 0; --i2) {
                int n5 = (Integer)d.elementAt(i2);
                switch (n5) {
                    case 8200: {
                        j.a(46, n2, n3 - 40, 0, 0, 22, 22, 33, 0, 2000);
                        continue block8;
                    }
                    case 16896: {
                        j.a(46, n2, n3 + 10, 44, 0, 22, 22, 17, 0, 2000);
                        continue block8;
                    }
                    case 32800: {
                        j.a(46, n2 - 35, n3 - 22, 22, 0, 22, 22, 17, 0, 2000);
                        continue block8;
                    }
                    case 65664: {
                        j.a(46, n2 + 35, n3 - 22, 66, 0, 22, 22, 17, 0, 2000);
                        continue block8;
                    }
                    case 2: {
                        if (d == null) {
                            d = j.a("/ann.sprite", "/ann.png");
                        }
                        d.a(1);
                        d.a();
                        d.a(n2, n3 + 20, 2000);
                        continue block8;
                    }
                    case 131136: {
                        if (d == null) {
                            d = j.a("/ann.sprite", "/ann.png");
                        }
                        d.a(0);
                        d.a();
                        d.a(n2, n3 + 20, 2000);
                        continue block8;
                    }
                }
            }
        }
    }

    private void I() {
        if (G) {
            if (this.a % 2 == 0) {
                j.a((byte)1, 0, 0, af.b, af.c, true, 20, g, 2000);
            }
            if (f != 0 && this.a > f) {
                G = false;
                f = 0;
            }
        }
    }

    private void g(Graphics graphics) {
        if (E) {
            if (D) {
                if (J < K) {
                    J = (short)(J + w);
                } else if (b != null) {
                    b.a(true);
                    b = null;
                }
            } else if (K > 1) {
                K = (short)(K - w);
                J = (short)(J - w);
            } else if (b != null) {
                b.a(true);
                b = null;
            }
            j.a((byte)1, 0, 0, af.b, J, true, 20, 0, 2000);
            j.a((byte)1, 0, af.c - J, af.b, J, true, 20, 0, 2000);
        }
    }

    private void h(Graphics graphics) {
        for (int i2 = 0; i2 < 4; ++i2) {
            j.a(180, (int)c[i2][0], (int)c[i2][1], 36);
            this.c(i2, 15 + c[i2][0], c[i2][1] - 4);
            j.a(181, c[i2][0] + 30 - 11, c[i2][1] - 11, i2 * 11, 0, 11, 11, 20);
        }
    }

    private void i(Graphics graphics) {
        int n2;
        int n3 = m.size();
        for (n2 = 0; n2 < n3; ++n2) {
            ao ao2 = (ao)m.elementAt(n2);
            ao2.a(graphics);
        }
        if (a != null) {
            for (n2 = 0; n2 < a.length; ++n2) {
                if (a[n2] == null) continue;
                int n4 = a[n2].size();
                for (int i2 = n4 - 1; i2 >= 0; --i2) {
                    ac ac2 = (ac)a[n2].elementAt(i2);
                    int n5 = ac2.a();
                    int n6 = ac2.b();
                    ac2.a(n5 - a.d(), n6 - a.e(), 2000);
                    ac2.a(n5, n6);
                }
            }
        }
    }

    private void j(Graphics graphics) {
        j.a((byte)1, 0, 0, af.b, af.c, true, 20, 0, 2000);
        short s2 = 4000;
        int n2 = Math.min(s2, this.S);
        j.b(n2 < s2 / 2 ? f.a.c.a : f.a.N, f.a.o - a.d() - 23, f.a.p - a.e() - 22, 0, 0, 46, 22, 2000 - (n2 <= s2 / 2 ? n2 : s2 - n2));
        if (this.P) {
            this.S = (short)(this.S + 75);
        }
        if (this.S >= s2 && this.S > s2 + 500) {
            this.e.a(true);
            this.e = null;
            this.Q = false;
            this.S = 0;
            j.e = null;
            this.P = false;
            f.a.c.a = f.a.N;
            int n3 = a.d();
            a.e(8);
            a.a(j.a("/sword.sprite", "sword0_1"));
            a.e(n3);
        }
    }

    private void a(Graphics graphics, int n2, int n3) {
        int n4 = e.size();
        for (int i2 = n4 - 1; i2 >= 0; --i2) {
            int n5 = i2;
            a[n5] = (byte)(a[n5] - 1);
            if (a[i2] > 0) continue;
            String string = (String)e.elementAt(i2);
            j.a(string, n2, n3 + 1 - (af.a + 2) * i2, 24, 3551178, 2000);
            j.a(string, n2 - 1, n3 - (af.a + 2) * i2, 24, 0xFFFFFF, 2000);
            if (a[i2] >= -20) continue;
            e.removeElementAt(i2);
            byte[] byArray = a;
            a = new byte[a.length - 1];
            System.arraycopy(byArray, 0, a, 0, i2);
            System.arraycopy(byArray, i2 + 1, a, i2, a.length);
        }
    }

    private void k(Graphics graphics) {
        int n2;
        if (a != null) {
            n2 = a.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (a[i2] == null || !f.a[i2].g) continue;
                a[i2].d(f.a[i2].o - a.d(), f.a[i2].p - a.e());
            }
        }
        n2 = n.size();
        for (int i3 = n2 - 1; i3 >= 0; --i3) {
            x x2 = (x)n.elementAt(i3);
            x2.e();
            x2.d(x2.o - a.d(), x2.p - a.e());
        }
    }

    private void b(Graphics graphics, int n2, int n3) {
        j.a(36, n2, n3, 20, 0, 2000);
        if (f.a.b != 0) {
            j.a(n2 + 32, n3 + 17, n2 + 32 + f.a.b * 90 / a.a(), n3 + 17, 20, 16772929, 2000);
            j.a(n2 + 32, n3 + 18, n2 + 32 + f.a.b * 90 / a.a(), n3 + 17, 20, 15968000, 2000);
        }
        j.a(37, n2 + 32, n3 + 9, 0, 0, f.a.k * 91 / f.a.i, 5, 20, 0, 2000);
        j.a(85, n2 + 32, n3 + 22, 0, 0, f.a.l * 91 / f.a.j, 5, 20, 0, 2000);
        t.a(0, "" + f.a.k + "/" + f.a.i, n2 + 113, n3 + 5, 2000);
        t.a(0, "" + f.a.l + "/" + f.a.j, n2 + 113, n3 + 18, 2000);
        t.a(0, "" + f.a.h, n2 + 49, n3 + 33, 2000);
    }

    public void n() {
        f.k();
        if (a != null) {
            a.b();
            s.a = null;
            a = null;
        }
    }

    public static void o() {
        if (a == null) {
            return;
        }
        int n2 = f.a.o - af.b / 2;
        int n3 = f.a.p - af.c / 2;
        n2 = Math.max(n2, a);
        n3 = Math.max(n3, b);
        n2 = Math.min(n2, c - af.b);
        n3 = Math.min(n3, d - af.c);
        a.a(n2, n3);
        C = (byte)2;
        b = a;
    }

    public static void d(String string) {
        h = string;
        L = 0;
        M = 0;
        x = 0;
        I = true;
        if (string.equals("\u738b\u57ce")) {
            H = true;
        } else {
            H = false;
            j.c(152);
        }
    }

    public static void f(int n2) {
        a = new aq();
        aq.a("record" + n2);
        a.a("record" + n2, 6);
        f.d(a);
        f.b(a);
        try {
            a.c(d.a);
            if (af.g) {
                a.a(af.c);
            } else {
                a.a(r);
            }
            a.a(p);
            if (p) {
                int n3 = f.size();
                a.b(n3);
                for (int i2 = 0; i2 < n3; ++i2) {
                    short[] sArray = (short[])f.elementAt(i2);
                    a.c(sArray[0]);
                    a.c(sArray[1]);
                    a.c(sArray[2]);
                    a.c(sArray[3]);
                }
            }
            a.a(D);
            a.c(af.a);
            a.a(s);
            a.c(r);
            a.a(o);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        f.b[n2] = "\u7b49\u7ea7 " + f.a.h + "/n" + h;
        a.b();
        f.q();
    }

    public static void g(int n2) {
        a = new aq();
        aq.a("record" + n2);
        f.b[n2] = "";
        f.q();
        a.b();
    }

    public boolean a(int n2) {
        a = new aq();
        boolean bl = a.a("record" + n2, 1);
        if (!bl) {
            af.a("\u6ca1\u6709\u5b58\u6863");
            return false;
        }
        o = false;
        aq.a("event");
        af.j();
        ad.b = true;
        this.s = (byte)2;
        this.i(0);
        af.b(this);
        return true;
    }

    private static void b(aq aq2) {
        try {
            int n2;
            int n3;
            int n4;
            for (n4 = 0; n4 < r.c.length; ++n4) {
                if (r.c[n4] == null) {
                    aq2.b(0);
                    continue;
                }
                aq2.b(1);
                aq2.b(r.c[n4].a);
                aq2.c(r.c[n4].s);
                aq2.b(r.c[n4].e);
                aq2.b(r.c[n4].d);
                if (r.c[n4].a == 0) {
                    for (n3 = 0; n3 < r.c[n4].a.length; ++n3) {
                        aq2.c(r.c[n4].a[n3]);
                    }
                    for (n3 = 0; n3 < r.c[n4].a.length; ++n3) {
                        aq2.b(r.c[n4].a[n3]);
                    }
                    aq2.c(r.c[n4].b[0]);
                    continue;
                }
                if (r.c[n4].a != 1) continue;
                aq2.c(r.c[n4].i);
            }
            aq2.b(r.f);
            n4 = r.b.length;
            aq2.c(n4);
            for (n3 = 0; n3 < n4; ++n3) {
                if (r.b[n3] == null) {
                    aq2.b(0);
                    continue;
                }
                aq2.b(1);
                aq2.b(r.b[n3].a);
                aq2.c(r.b[n3].s);
                if (r.b[n3].a == 4) {
                    aq2.d(r.b[n3].a);
                } else {
                    aq2.d(r.b[n3].e);
                }
                aq2.b(r.b[n3].d);
                if (r.b[n3].a == 0) {
                    for (n2 = 0; n2 < r.b[n3].a.length; ++n2) {
                        aq2.c(r.b[n3].a[n2]);
                    }
                    for (n2 = 0; n2 < r.b[n3].a.length; ++n2) {
                        aq2.b(r.b[n3].a[n2]);
                    }
                    aq2.c(r.b[n3].b[0]);
                    continue;
                }
                if (r.b[n3].a != 1) continue;
                aq2.c(r.b[n3].i);
            }
            aq2.d(r.c);
            aq2.d(r.f);
            n4 = r.a.length;
            aq2.c(n4);
            for (n3 = 0; n3 < n4; ++n3) {
                if (r.a[n3] == null) {
                    aq2.b(0);
                    continue;
                }
                aq2.b(1);
                aq2.b(r.a[n3].a);
                aq2.c(r.a[n3].s);
                if (r.a[n3].a == 4) {
                    aq2.d(r.a[n3].a);
                } else {
                    aq2.d(r.a[n3].e);
                }
                aq2.b(r.a[n3].d);
                if (r.a[n3].a == 0) {
                    for (n2 = 0; n2 < r.a[n3].a.length; ++n2) {
                        aq2.c(r.a[n3].a[n2]);
                    }
                    for (n2 = 0; n2 < r.a[n3].a.length; ++n2) {
                        aq2.b(r.a[n3].a[n2]);
                    }
                    aq2.c(r.a[n3].b[0]);
                    continue;
                }
                if (r.a[n3].a != 1) continue;
                aq2.c(r.a[n3].i);
            }
            aq2.d(r.e);
            aq2.d(r.g);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void c(aq aq2) {
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            r.c = new r[2];
            for (n5 = 0; n5 < r.c.length; ++n5) {
                n4 = aq2.a();
                if (n4 != 1) continue;
                r.c[n5] = r.a(aq2.a(), (int)aq2.a(), (int)aq2.a());
                r.c[n5].d = aq2.a();
                if (r.c[n5].a == 0) {
                    for (n3 = 0; n3 < r.c[n5].a.length; ++n3) {
                        r.c[n5].a[n3] = aq2.a();
                    }
                    for (n3 = 0; n3 < r.c[n5].a.length; ++n3) {
                        r.c[n5].a[n3] = aq2.a();
                    }
                    r.c[n5].b[0] = aq2.a();
                    continue;
                }
                if (r.c[n5].a != 1) continue;
                r.c[n5].i = aq2.a();
            }
            r.f = aq2.a();
            r.m = (short)(r.m + r.f);
            r.b = new r[r.m];
            n5 = aq2.a();
            for (n4 = 0; n4 < n5; ++n4) {
                n3 = aq2.a();
                if (n3 != 1) continue;
                r.b[n4] = r.a(aq2.a(), (int)aq2.a(), aq2.c());
                r.b[n4].d = aq2.a();
                if (r.b[n4].a == 0) {
                    for (n2 = 0; n2 < r.b[n4].a.length; ++n2) {
                        r.b[n4].a[n2] = aq2.a();
                    }
                    for (n2 = 0; n2 < r.b[n4].a.length; ++n2) {
                        r.b[n4].a[n2] = aq2.a();
                    }
                    r.b[n4].b[0] = aq2.a();
                    continue;
                }
                if (r.b[n4].a != 1) continue;
                r.b[n4].i = aq2.a();
            }
            r.c = aq2.c();
            r.f = aq2.c();
            r.a = new r[r.n];
            n5 = aq2.a();
            for (n4 = 0; n4 < n5; ++n4) {
                n3 = aq2.a();
                if (n3 != 1) continue;
                r.a[n4] = r.a(aq2.a(), (int)aq2.a(), aq2.c());
                r.a[n4].d = aq2.a();
                if (r.a[n4].a == 0) {
                    for (n2 = 0; n2 < r.a[n4].a.length; ++n2) {
                        r.a[n4].a[n2] = aq2.a();
                    }
                    for (n2 = 0; n2 < r.a[n4].a.length; ++n2) {
                        r.a[n4].a[n2] = aq2.a();
                    }
                    r.a[n4].b[0] = aq2.a();
                    continue;
                }
                if (r.a[n4].a != 1) continue;
                r.a[n4].i = aq2.a();
            }
            r.e = aq2.c();
            r.g = aq2.c();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void d(aq aq2) {
        try {
            aq2.a(l);
            aq2.c(g);
            aq2.c(h);
            aq2.c(a);
            aq2.c(b);
            aq2.c(c);
            aq2.c(d);
            aq2.c(f.a.o);
            aq2.c(f.a.p);
            aq2.b(f.a.j);
            f.e(aq2);
            f.r(aq2);
            f.g(aq2);
            aq2.a(j);
            aq2.a(b);
            aq2.a(ad.b);
            for (int i2 = 0; i2 < h.length; ++i2) {
                aq2.b(h[i2]);
                aq2.b(i[i2]);
            }
            aq2.a(c);
            aq2.a(d);
            aq2.a(e);
            aq2.a(f);
            aq2.d(e);
            aq2.a(n);
            if (n) {
                aq2.c(c);
                aq2.c(d);
                aq2.c(f);
                aq2.c(g);
                aq2.b(c);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void e(aq aq2) {
        try {
            aq2.c(f.a.a);
            aq2.c(f.a.h);
            aq2.d(f.a.b);
            aq2.c(f.a.i);
            aq2.c(f.a.k);
            aq2.c(f.a.j);
            aq2.c(f.a.l);
            aq2.c(f.a.v);
            aq2.c(f.a.n);
            aq2.c(f.a.z);
            aq2.c(f.a.A);
            aq2.c(f.a.w);
            aq2.c(f.a.x);
            aq2.c(f.a.C);
            aq2.c(f.a.D);
            aq2.c(f.a.E);
            aq2.c(f.a.F);
            aq2.c(f.a.B);
            for (int i2 = 0; i2 < f.a.b.length; ++i2) {
                aq2.b(f.a.b[i2]);
            }
            aq2.c(f.a.a.b);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void p() {
        aj aj2 = new aj(this);
        aj2.r = (short)10;
        aj2.q = (short)20;
        aj2.c = (byte)j.a("/actor1.sprite", "/actor1.png");
        aj2.a(j.a("/sword.sprite", "sword2_0"));
        aj2.b(j.a("/effect.sprite", "effect"));
        aj2.a();
        f.b(aj2);
    }

    private void f(aq aq2) {
        try {
            f.a.a = aq2.a();
            f.a.h = aq2.a();
            f.a.b = aq2.c();
            f.a.i = aq2.a();
            f.a.k = aq2.a();
            f.a.j = aq2.a();
            f.a.l = aq2.a();
            f.a.v = (byte)aq2.a();
            f.a.n = aq2.a();
            f.a.z = aq2.a();
            f.a.A = aq2.a();
            f.a.w = (byte)aq2.a();
            f.a.x = (byte)aq2.a();
            f.a.C = aq2.a();
            f.a.D = aq2.a();
            f.a.E = aq2.a();
            f.a.F = aq2.a();
            f.a.B = aq2.a();
            for (int i2 = 0; i2 < f.a.b.length; ++i2) {
                a.a(i2, aq2.a());
            }
            String string = aq2.a();
            if (j.a(string) != f.a.a.a) {
                j.c(f.a.a.a);
                j.c(f.a.b.a);
                j.b(f.a.a.a);
                j.b(f.a.b.a);
                a.a(j.a("/sword.sprite", string));
                f.a.b.a = string.equals("sword") ? (short)23 : (short)(23 + (string.charAt(string.length() - 1) - 48));
                j.a(f.a.b.a);
                a.e(4);
                a.e(f.a.c.c());
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void g(aq aq2) {
        f.j(aq2);
        f.i(aq2);
        f.k(aq2);
        f.a(aq2);
        f.h(aq2);
    }

    private static void h(aq aq2) {
        try {
            int n2 = n.size();
            aq2.c(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                x x2 = (x)n.elementAt(i2);
                aq2.c(x2.o);
                aq2.c(x2.p);
                aq2.b(x2.s);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void i(aq aq2) {
        try {
            int n2 = b.size();
            aq2.c(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                aj aj2 = (aj)b.elementAt(i2);
                aq2.a(aj2.e != 0);
                if (aj2.e != 0) continue;
                aq2.c(aj2.s);
                aq2.b(aj2.j);
                aq2.c(aj2.R);
                aq2.c(aj2.S);
                aq2.b(aj2.c.c());
                aq2.b(aj2.u);
                aq2.b(aj2.v);
                aq2.b(aj2.w);
                aq2.b(aj2.B);
                aq2.b(aj2.c);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a(aq aq2) {
        try {
            aq2.c(a);
            int n2 = p.size();
            aq2.c(n2 / 4);
            for (int i2 = 0; i2 < n2; i2 += 4) {
                aq2.c((String)p.elementAt(i2));
                aq2.c((Integer)p.elementAt(i2 + 1));
                aq2.c((Integer)p.elementAt(i2 + 2));
                aq2.c((String)p.elementAt(i2 + 3));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void j(aq aq2) {
        try {
            int n2 = a.size();
            aq2.c(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                al al2 = (al)a.elementAt(i2);
                aq2.c(al2.s);
                aq2.c(al2.b);
                aq2.c(al2.c.a);
                aq2.c(al2.c.b);
                aq2.b(al2.c.c());
                aq2.b((int)al2.j);
                if (al2.m) {
                    aq2.c(al2.R);
                    aq2.c(al2.S);
                } else {
                    aq2.c(al2.o ? 1 : 0);
                    aq2.c(al2.p ? 1 : 0);
                }
                aq2.b(al2.n ? 1 : 0);
                aq2.b(al2.o ? 1 : 0);
                aq2.a(al2.m);
                if (al2.m) {
                    int n3 = al2.d.length;
                    aq2.b(n3);
                    for (int i3 = 0; i3 < n3; ++i3) {
                        aq2.c((String)al2.b.elementAt(i3 * 2));
                        aq2.b(al2.d[i3]);
                        byte[] byArray = (byte[])al2.b.elementAt(i3 * 2 + 1);
                        aq2.b(byArray.length);
                        for (int i4 = 0; i4 < byArray.length; ++i4) {
                            aq2.b(byArray[i4]);
                        }
                    }
                }
                aq2.a(al2.g != 0);
                aq2.c(al2.y);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void k(aq aq2) {
        try {
            int n2 = k.size();
            aq2.c(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                q q2 = (q)k.elementAt(i2);
                aq2.a(q2.e != 0);
                if (q2.e != 0) continue;
                aq2.c(q2.s);
                aq2.b(q2.g);
                aq2.c(q2.a);
                aq2.c(q2.o);
                aq2.c(q2.p);
                aq2.c(q2.c.a);
                aq2.c(q2.c.b);
                aq2.c(q2.d());
                aq2.c(q2.y);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void l(aq aq2) {
        this.p(aq2);
        this.n(aq2);
        this.q(aq2);
        this.o(aq2);
        this.m(aq2);
    }

    private void m(aq aq2) {
        try {
            int n2 = a.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                short s2 = a.a();
                short s3 = a.a();
                byte by = a.a();
                this.e(by, s3, s2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void n(aq aq2) {
        try {
            int n2 = aq2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (aq2.a()) continue;
                aj aj2 = new aj(this);
                aj2.e = 0;
                aj2.a(aq2.a());
                aj2.j = aq2.a();
                aj2.R = aq2.a();
                aj2.S = aq2.a();
                aj2.c(aj2.R, aj2.S);
                byte by = aq2.a();
                if (aj2.d == 1 || aj2.d == 2) {
                    aj2.a(true);
                } else {
                    aj2.e(by);
                }
                aj2.a(aq2.a(), (int)aq2.a(), aq2.a());
                aj2.k(aq2.a());
                aj2.c = aq2.a();
                f.a(aj2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void o(aq aq2) {
        try {
            a = aq2.a();
            int n2 = aq2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = aq2.a();
                short s2 = aq2.a();
                short s3 = aq2.a();
                String string2 = aq2.a();
                this.a(string, (int)s2, (int)s3, string2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void p(aq aq2) {
        try {
            int n2 = aq2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                al al2 = new al(this);
                al2.s = aq2.a();
                al2.b = aq2.a();
                al2.c = (byte)j.a(aq2.a(), aq2.a());
                al2.c.a(aq2.a());
                al2.j = (ac)aq2.a();
                al2.q = 20;
                al2.r = 10;
                short s2 = aq2.a();
                short s3 = aq2.a();
                al2.R = s2;
                al2.S = s3;
                al2.c(s2, s3);
                al2.n = aq2.a();
                al2.o = aq2.a();
                if (aq2.a()) {
                    al2.a(true);
                    int n3 = aq2.a();
                    for (int i3 = 0; i3 < n3; ++i3) {
                        String string = aq2.a();
                        byte by = aq2.a();
                        byte[] byArray = new byte[aq2.a()];
                        for (int i4 = 0; i4 < byArray.length; ++i4) {
                            byArray[i4] = aq2.a();
                        }
                        al2.a(string, by, byArray);
                    }
                }
                al2.g = aq2.a() ? 1 : 0;
                al2.y = aq2.a();
                if (al2.y != -1) {
                    al2.h = (ac)true;
                }
                f.a(al2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void q(aq aq2) {
        try {
            int n2 = aq2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (aq2.a()) continue;
                q q2 = new q(this, aq2.a());
                q2.e = 0;
                q2.g = aq2.a();
                q2.a = aq2.a();
                short s2 = aq2.a();
                short s3 = aq2.a();
                q2.c(s2, s3);
                q2.c = (byte)j.a(aq2.a(), aq2.a());
                short[] sArray = q2.c.a();
                q2.q = sArray[2];
                q2.r = sArray[3];
                short s4 = aq2.a();
                q2.e(s4);
                q2.y = aq2.a();
                if (q2.y != -1) {
                    q2.h = true;
                }
                f.a(q2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void r(aq aq2) {
        try {
            int n2;
            int n3;
            int n4 = p.a.length;
            aq2.c(n4);
            for (n3 = 0; n3 < n4; ++n3) {
                aq2.c(p.a[n3]);
            }
            n4 = p.a.length;
            aq2.c(n4);
            for (n3 = 0; n3 < n4; ++n3) {
                aq2.b(p.a[n3]);
            }
            n3 = g.size();
            aq2.b(n3);
            for (n2 = 0; n2 < n3; ++n2) {
                int n5;
                k k2 = (k)g.elementAt(n2);
                aq2.b(k2.e);
                aq2.c(k2.b);
                aq2.c(k2.c);
                aq2.c(k2.d);
                aq2.b(k2.a);
                aq2.b(k2.b);
                aq2.b(k2.c);
                aq2.b(k2.d);
                aq2.c(k2.a);
                aq2.a(k2.a);
                aq2.c(k2.e);
                if (k2.b > 0) {
                    for (n5 = 0; n5 < k2.b; ++n5) {
                        aq2.b(k2.a[n5].length);
                        for (int i2 = 0; i2 < k2.a[n5].length; ++i2) {
                            aq2.b(k2.a[n5][i2]);
                        }
                        aq2.b(k2.a[n5]);
                        aq2.b(k2.b[n5]);
                    }
                }
                if (k2.c <= 0) continue;
                for (n5 = 0; n5 < k2.c; ++n5) {
                    aq2.b(k2.e[n5]);
                    aq2.b(k2.c[n5]);
                    aq2.b(k2.d[n5]);
                }
            }
            n3 = h.size();
            aq2.b(n3);
            for (n2 = 0; n2 < n3; ++n2) {
                int n6 = (Integer)h.elementAt(n2);
                aq2.b(n6);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void s(aq aq2) {
        try {
            int n2;
            int n3;
            int n4 = aq2.a();
            p.a = new short[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                p.a[n3] = aq2.a();
            }
            n4 = aq2.a();
            p.a = new byte[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                p.a[n3] = aq2.a();
            }
            g.removeAllElements();
            n3 = aq2.a();
            for (n2 = 0; n2 < n3; ++n2) {
                int n5;
                k k2 = new k();
                k2.e = aq2.a();
                System.out.println("--------    " + k2.e);
                k2.b = aq2.a();
                k2.c = aq2.a();
                k2.d = aq2.a();
                k2.a = aq2.a();
                k2.b = aq2.a();
                k2.c = aq2.a();
                k2.d = aq2.a();
                k2.a = aq2.a();
                k2.a = aq2.a();
                k2.e = aq2.a();
                if (k2.b > 0) {
                    k2.a = new byte[k2.b][];
                    k2.a = new byte[k2.b];
                    k2.b = new byte[k2.b];
                    for (n5 = 0; n5 < k2.b; ++n5) {
                        k2.a[n5] = new byte[aq2.a()];
                        for (int i2 = 0; i2 < k2.a[n5].length; ++i2) {
                            k2.a[n5][i2] = aq2.a();
                        }
                        k2.a[n5] = aq2.a();
                        k2.b[n5] = aq2.a();
                    }
                }
                if (k2.c > 0) {
                    k2.e = new byte[k2.c];
                    k2.c = new byte[k2.c];
                    k2.d = new byte[k2.c];
                    for (n5 = 0; n5 < k2.c; ++n5) {
                        k2.e[n5] = aq2.a();
                        k2.c[n5] = aq2.a();
                        k2.d[n5] = aq2.a();
                    }
                }
                g.addElement(k2);
            }
            h.removeAllElements();
            n3 = aq2.a();
            for (n2 = 0; n2 < n3; ++n2) {
                h.addElement(new Integer(aq2.a()));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void q() {
        aq aq2 = new aq();
        aq.a("rmsN");
        aq2.a("rmsN", 6);
        try {
            int n2;
            int n3 = p.b.length;
            for (n2 = 0; n2 < n3; ++n2) {
                aq2.c(p.b[n2]);
            }
            for (n2 = 0; n2 < b.length; ++n2) {
                aq2.c(b[n2]);
            }
            aq2.c(r.m - r.f);
            aq2.c(r.n);
            aq2.d(r.b);
            aq2.b(r.h);
            aq2.b(r.g);
            aq2.b(r.i);
            aq2.a(r.a);
            aq2.a(r.b);
            aq2.b();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void r() {
        aq aq2 = new aq();
        boolean bl = aq2.a("rmsN", 1);
        if (bl) {
            try {
                int n2;
                int n3 = p.b.length;
                p.b = new short[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    p.b[n2] = aq2.a();
                }
                for (n2 = 0; n2 < b.length; ++n2) {
                    f.b[n2] = aq2.a();
                }
                r.m = aq2.a();
                r.n = aq2.a();
                r.b = aq2.c();
                r.h = aq2.a();
                r.g = aq2.a();
                r.i = aq2.a();
                r.a = aq2.a();
                r.b = aq2.a();
                aq2.b();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private static void k(int n2) {
        f.d[n2][0] = (short)(Math.abs(a.nextInt()) % (N * 3) - N);
        f.d[n2][1] = (short)(-Math.abs(a.nextInt()) % O);
        f.j[n2] = (byte)(Math.abs(a.nextInt()) % 10 + y);
        f.e[n2] = 0;
    }

    public static void s() {
        d = new short[150][2];
        j = new byte[150];
        e = new short[150];
        for (int i2 = 0; i2 < 150; ++i2) {
            f.k(i2);
        }
    }

    public static void t() {
        for (int i2 = 0; i2 < 150; ++i2) {
            if (e[i2] >= 0) {
                short[] sArray = d[i2];
                sArray[1] = (short)(sArray[1] + j[i2]);
                if (z != 0) {
                    short[] sArray2 = d[i2];
                    sArray2[0] = (short)(sArray2[0] + z * j[i2] / 2);
                }
                int n2 = i2;
                e[n2] = (short)(e[n2] + j[i2]);
                if (e[i2] <= O) continue;
                f.e[i2] = -1;
                short[] sArray3 = d[i2];
                sArray3[1] = (short)(sArray3[1] + a.e());
                short[] sArray4 = d[i2];
                sArray4[0] = (short)(sArray4[0] + a.d());
                continue;
            }
            int n3 = i2;
            e[n3] = (short)(e[n3] - 1);
            if (e[n3] >= -2) continue;
            f.k(i2);
        }
    }

    public static void a(Graphics graphics) {
        if (d == null) {
            f.s();
        }
        for (int i2 = 0; i2 < 150; ++i2) {
            int n2;
            if (e[i2] >= 0) {
                if (f.a(d[i2][0] + a.d(), d[i2][1] + a.e(), 10, 10)) continue;
                for (n2 = 0; n2 < 3; ++n2) {
                    graphics.setColor(0xCCCCCC - 0x222222 * n2);
                    graphics.drawLine(d[i2][0] + n2 * z, d[i2][1] + 2 * n2, d[i2][0] + (n2 + 1) * z, d[i2][1] + 2 * (n2 + 1));
                }
                continue;
            }
            if (f.a(d[i2][0], d[i2][1], 10, 10)) continue;
            n2 = e[i2];
            graphics.setColor(0x888888);
            graphics.drawArc(d[i2][0] + n2 - a.d(), d[i2][1] + 5 + n2 - a.e(), -n2 * 2, -n2, 0, 360);
        }
        f.t();
    }

    static {
        a = (byte)10;
        a = new Vector();
        k = new Vector();
        b = new Vector();
        l = new Vector();
        m = new Vector();
        n = new Vector();
        o = new Vector();
        c = new Vector();
        b = true;
        p = new Vector();
        f = null;
        a = "";
        e = new Vector();
        a = new byte[0];
        j = true;
        k = true;
        l = true;
        n = false;
        g = new Vector();
        h = new Vector();
        i = new Vector();
        E = 0;
        b = 0;
        r = true;
        t = (short)-1;
        u = (short)-1;
        u = true;
        g = (byte)3;
        q = new Vector();
        a = null;
        B = 0;
        i = 0;
        a = new short[4][2];
        j = (byte)64;
        k = 0;
        x = true;
        j = new Vector();
        h = new byte[4];
        i = new byte[4];
        a = new r[4];
        c = new short[][]{{0, (short)(af.c - 13)}, {32, af.c}, {(short)(af.b - 30 - 32), af.c}, {(short)(af.b - 30), (short)(af.c - 13)}};
        w = (byte)3;
        K = (short)50;
        F = true;
        g = 0;
        a = null;
        h = "\u5730\u56fe";
        b = new String[]{"", "", "", ""};
        y = (byte)10;
        z = (byte)-1;
        a = new Random();
    }
}

