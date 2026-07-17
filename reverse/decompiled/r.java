/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r
extends x {
    public static ac a = j.a("/goods.sprite", "/goods.png");
    public byte a;
    public byte b;
    public byte c;
    public ac b;
    public String a;
    public short a;
    public short b;
    public short c;
    public short d;
    public int a;
    public short e;
    public short[] a;
    public short[] b;
    public byte[] a = new short[6];
    public short f;
    public byte d;
    public byte e;
    public short g;
    public short h;
    public short i;
    public short j;
    private String c;
    private String d = "";
    public short k;
    public short l;
    public static short m = 0;
    public static byte f = (byte)6;
    public static short n = (short)18;
    public static r[] a = new r[n];
    public static r[] b = new r[m + f];
    public static r[] c = new r[2];
    public static byte g = 1;
    public static byte h = 1;
    public static byte i = 1;
    public static boolean a;
    public static boolean b;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static u a;
    public static u b;
    public static u c;
    public static u d;
    public String b;
    public byte[] b = new short[6];
    public boolean c = "";
    public static boolean d;

    public r() {
        super(null);
        this.a = new byte[2];
        this.n = (short)2;
        this.o = (byte)-3;
        this.m = (short)4;
    }

    public void a(int n2, int n3, int n4) {
        this.a = (byte)n2;
        this.s = (short)n3;
        this.e = (byte)n4;
        int n5 = n4;
        if (this.a == 0) {
            n5 = (byte)Math.abs(n4 - 3);
        } else if (this.a == 1) {
            n5 = (byte)Math.abs(n4 - 1);
        }
        switch (n2) {
            case 2: {
                if (b == null) {
                    b = t.a("/gamedb/physic.db");
                }
                String[] stringArray = t.a(b, "" + n3);
                this.a = stringArray[1];
                this.a = (short)Integer.parseInt(stringArray[2]);
                this.b = (short)Integer.parseInt(stringArray[3]);
                this.a = Integer.parseInt(stringArray[4]);
                this.e = (short)Integer.parseInt(stringArray[5]);
                this.c = stringArray[6];
                this.k = (short)Integer.parseInt(stringArray[7]);
                this.l = (short)Integer.parseInt(stringArray[8]);
                this.b = (byte)Integer.parseInt(stringArray[9]);
                break;
            }
            case 3: {
                if (d == null) {
                    d = t.a("/gamedb/mission.db");
                }
                String[] stringArray = t.a(d, "" + n3);
                this.a = stringArray[1];
                this.b = (short)Integer.parseInt(stringArray[2]);
                this.c = stringArray[3];
                this.b = (byte)Integer.parseInt(stringArray[4]);
                break;
            }
            case 0: {
                String[] stringArray;
                int n6;
                if (a == null) {
                    a = t.a("/gamedb/weapon.db");
                }
                String[] stringArray2 = t.a(a, "" + n3);
                this.a = stringArray2[1];
                this.a = (short)Integer.parseInt(stringArray2[2]);
                this.b = (short)Integer.parseInt(stringArray2[3]);
                this.c = (short)Integer.parseInt(stringArray2[4]);
                this.d = (short)Integer.parseInt(stringArray2[5]);
                String[] stringArray3 = t.a(stringArray2[6], '/');
                this.a = t.a(stringArray3)[n5 / 2 ^ 1];
                this.e = (short)Integer.parseInt(stringArray2[7]);
                for (n6 = 0; n6 < this.a.length; ++n6) {
                    stringArray = t.a(stringArray2[8 + n6], '/');
                    if (stringArray.length == 1) {
                        this.a[n6] = (short)Integer.parseInt(stringArray[0]);
                        continue;
                    }
                    String[] stringArray4 = t.a(stringArray[n5], ',');
                    int[] nArray = t.a(stringArray4);
                    this.a[n6] = (short)t.a(nArray[0], nArray[1]);
                }
                for (n6 = 1; n6 < this.b.length; ++n6) {
                    this.b[n6] = (short)Integer.parseInt(stringArray2[14 + n6 - 1]);
                }
                this.g = (short)Integer.parseInt(stringArray2[19]);
                String[] stringArray5 = t.a(stringArray2[20], 'a');
                this.c = stringArray5[0];
                this.d = stringArray5[1];
                this.b = (byte)Integer.parseInt(stringArray2[21]);
                this.f = (short)Integer.parseInt(stringArray2[22]);
                this.b = stringArray2[23];
                this.b = new byte[2];
                stringArray = t.a(stringArray2[24], ',');
                this.b[0] = (byte)Integer.parseInt(stringArray[t.d(stringArray.length)]);
                stringArray = t.a(stringArray2[25], ',');
                this.b[1] = (byte)Integer.parseInt(stringArray[t.d(stringArray.length)]);
                break;
            }
            case 1: {
                String[] stringArray;
                if (c == null) {
                    c = t.a("/gamedb/recovery.db");
                }
                String[] stringArray6 = t.a(c, "" + n3);
                this.a = stringArray6[1];
                this.a = (short)Integer.parseInt(stringArray6[2]);
                this.c = (short)Integer.parseInt(stringArray6[3]);
                this.d = (short)Integer.parseInt(stringArray6[4]);
                String[] stringArray7 = t.a(stringArray6[5], '/');
                this.a = t.a(stringArray7)[n5 ^ 1];
                this.e = (short)Integer.parseInt(stringArray6[6]);
                this.h = (short)Integer.parseInt(stringArray6[7]);
                String[] stringArray8 = t.a(stringArray6[8], '/');
                if (stringArray8.length == 1) {
                    this.i = (short)Integer.parseInt(stringArray8[0]);
                } else {
                    stringArray = t.a(stringArray8[n5], ',');
                    int[] nArray = t.a(stringArray);
                    this.i = (short)t.a(nArray[0], nArray[1]);
                }
                this.j = (short)Integer.parseInt(stringArray6[9]);
                stringArray = t.a(stringArray6[10], 'a');
                this.c = stringArray[0];
                this.d = stringArray[1];
                this.b = (byte)Integer.parseInt(stringArray6[11]);
                break;
            }
            case 4: {
                this.a = n4;
                this.a = "\u91d1\u94b1" + this.a;
                this.c = "\u91d1\u94b1";
                this.b = 0;
                break;
            }
            case 5: {
                this.c = "\u53ef\u4ee5\u589e\u52a0\u7269\u54c1\u680f\u6570\u91cf";
                this.b = (byte)19;
                break;
            }
            case 6: {
                this.c = "\u4efb\u52a1\u4fe1\u606f";
                this.b = (byte)6;
                break;
            }
        }
        this.c = (byte)j.a(a);
        this.e(this.b);
    }

    public static void a() {
        a = null;
        b = null;
        c = null;
        d = null;
    }

    public void a(int n2) {
        if (this.a != 0 || this.d == 5 || this.b[this.d + 1] == 0) {
            return;
        }
        this.b[0] = (short)(this.b[0] + n2);
        if (this.b[0] >= this.b[this.d + 1]) {
            this.b[0] = (short)(this.b[0] - this.b[this.d + 1]);
            this.b();
            if (this.d == 5) {
                this.b[0] = 0;
            }
            if (this.equals(c[1])) {
                f.c(this.a + "\u5347\u5230" + this.d + "\u7ea7");
            }
        }
    }

    public static void a(r r2, int n2) {
        if (r2 != null) {
            if (r2.a != 0) {
                return;
            }
            int n3 = r2.d;
            r2.b[0] = r2.b[n2];
            for (int i2 = n3; i2 < n2; ++i2) {
                r2.b();
            }
        }
    }

    public void b() {
        if (this.d >= 5 || f.a.k <= 0) {
            return;
        }
        this.d = (byte)(this.d + 1);
        this.a[0] = (short)(this.a[0] + this.a[this.d]);
        if (this.equals(c[1])) {
            f.a.v = (byte)(f.a.v + this.a[this.d]);
        }
        if (this.d == 2 || this.d == 5) {
            if (this.a == null) {
                this.a = new byte[2];
            }
            String[] stringArray = null;
            if (this.d == 2) {
                this.a[0] = this.b[0];
                if (this.equals(c[1])) {
                    f.a.a(0, this.a[0]);
                    stringArray = ao.a(this.b[0]);
                }
            } else {
                this.a[1] = this.b[1];
                if (this.equals(c[1])) {
                    f.a.a(1, this.a[1]);
                    stringArray = ao.a(this.b[1]);
                }
            }
            if (this.equals(c[1])) {
                af.a("\u83b7\u5f97\u6280\u80fd\uff1a" + stringArray[1], 2000, 500);
            }
        }
    }

    public static boolean a(r r2) {
        return r.a(r2, 1);
    }

    public static boolean b(r r2) {
        return r.a(r2, 0);
    }

    public static boolean c(r r2) {
        if (r2 == null) {
            return false;
        }
        r r3 = new r();
        r3.a(r2.a, r2.s, r2.e);
        if (r2.a == 0) {
            r3.d = r2.d;
            r3.a = r2.a;
            for (int i2 = 0; i2 < r3.a.length; ++i2) {
                r3.a[i2] = r2.a[i2];
            }
        } else if (r2.a == 1) {
            r3.i = r2.i;
        }
        return r.a(r3, 0);
    }

    public static boolean a(int n2) {
        return r.a(n2, 0);
    }

    private static boolean a(int n2, int n3) {
        if (n2 == 0) {
            System.out.println("\u6dfb\u52a0\u91d1\u94b1\u4e3a0");
            return false;
        }
        r[] rArray = null;
        int n4 = 0;
        int n5 = 0;
        if (n3 == 0) {
            rArray = b;
            n4 = c;
            n5 = f;
        } else {
            rArray = a;
            n4 = e;
            n5 = g;
        }
        if ((n4 += n2) < 0) {
            n4 = 0;
            System.out.println("\u91d1\u94b1\u51cf\u5c11\u5c0f\u4e8e0");
            return false;
        }
        if (n3 == 0) {
            c = n4;
        } else {
            e = n4;
        }
        int n6 = Math.abs(n2) / b;
        int n7 = n2 % b;
        System.out.println("price  " + n2);
        System.out.println("surplus   " + n7);
        System.out.println("minMoney   " + n5);
        boolean bl = false;
        for (int i2 = 0; i2 < rArray.length && (n6 != 0 || n7 != 0); ++i2) {
            if (n2 > 0) {
                if (rArray[i2] == null) {
                    if (n6 > 0) {
                        rArray[i2] = new r();
                        rArray[i2].a(4, 0, b);
                        if (--n6 > 0 || n7 != 0) continue;
                        n5 = 0;
                        break;
                    }
                    if (n7 <= 0) continue;
                    if (n5 == 0) {
                        rArray[i2] = new r();
                        rArray[i2].a(4, 0, n7);
                        n5 = n7;
                        break;
                    }
                    if (n7 + n5 <= b) continue;
                    int n8 = n7 + n5 - b;
                    rArray[i2] = new r();
                    rArray[i2].a(4, 0, n8);
                    n7 = b - n5;
                    n5 = n8;
                    bl = true;
                    continue;
                }
                if (n7 <= 0 || rArray[i2].a != 4 || rArray[i2].a >= b) continue;
                rArray[i2].a += n7;
                if (rArray[i2].a >= b) {
                    n7 = rArray[i2].a - b;
                    rArray[i2].a = b;
                    if (bl) continue;
                    n5 = 0;
                    continue;
                }
                n5 = rArray[i2].a;
                n7 = 0;
                continue;
            }
            if (rArray[i2] == null || rArray[i2].a != 4) continue;
            if (rArray[i2].a == b) {
                if (n6 > 0) {
                    rArray[i2] = null;
                    if (--n6 > 0 || n7 != 0) continue;
                    n5 = 0;
                    break;
                }
                if (n7 >= 0) continue;
                if (n5 == 0 || n5 == b) {
                    rArray[i2].a += n7;
                    n5 = rArray[i2].a;
                    n7 = 0;
                    continue;
                }
                if (n7 >= -n5) continue;
                rArray[i2].a += n7 + n5;
                n7 = -n5;
                n5 = rArray[i2].a;
                bl = true;
                continue;
            }
            rArray[i2].a += n7;
            if (rArray[i2].a <= 0) {
                n7 = rArray[i2].a;
                rArray[i2] = null;
                if (bl) continue;
                n5 = 0;
                continue;
            }
            n5 = rArray[i2].a;
            n7 = 0;
        }
        System.out.println("minMoney   " + n5);
        if (n3 == 0) {
            f = n5;
        } else {
            g = n5;
        }
        return true;
    }

    private static boolean a(r r2, int n2) {
        if (r2 == null) {
            return false;
        }
        if (r2.a == 4) {
            return r.a(r2.a, n2);
        }
        r[] rArray = null;
        rArray = n2 == 0 ? b : a;
        for (int i2 = 0; i2 < rArray.length; ++i2) {
            if (rArray[i2] != null) continue;
            rArray[i2] = r2;
            return true;
        }
        return false;
    }

    public static void b(int n2) {
        r.a(a, n2, 1);
    }

    public static void c(int n2) {
        r.a(b, n2, 0);
    }

    private static void a(r[] rArray, int n2, int n3) {
        if (rArray[n2] != null) {
            if (rArray[n2].a == 4) {
                if (n3 == 0) {
                    c -= rArray[n2].a;
                    if (rArray[n2].a != b) {
                        f = 0;
                    }
                } else {
                    e -= rArray[n2].a;
                    if (rArray[n2].a != b) {
                        g = 0;
                    }
                }
            }
            rArray[n2] = null;
        }
    }

    public static r a(int n2, int n3, int n4) {
        r r2 = new r();
        r2.a(n2, n3, n4);
        if (a && n2 == 0) {
            r.a(r2, 5);
        }
        return r2;
    }

    public static void a(int n2, int n3) {
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (b[i2] == null || r.b[i2].a != n2 || r.b[i2].s != n3) continue;
            r.c(i2);
            break;
        }
    }

    public static void b(int n2, int n3) {
        if (n2 < b.length && n3 < b.length) {
            r r2 = b[n2];
            r.b[n2] = b[n3];
            r.b[n3] = r2;
        }
    }

    public String a() {
        if (this.a == 0) {
            String string = (this.d == 0 ? "" : this.d + "\u7ea7") + this.a + ":" + this.c + this.a[0] + this.d + (this.b[0] == 0 ? "" : ",\u719f\u7ec3\u5ea6" + this.b[0]);
            return string;
        }
        if (this.a == 1) {
            return this.a + ":" + this.c + this.i + this.d;
        }
        if (this.a == 4) {
            return this.c + this.a;
        }
        if (this.a == 5 || this.a == 6) {
            return this.c;
        }
        return this.a + ":" + this.c;
    }

    public static boolean a(aj aj2, int n2, r r2) {
        int n3;
        if (n2 < 0 || n2 > 2) {
            return false;
        }
        switch (r2.c) {
            case 1: {
                if (aj2.E >= r2.d) break;
                return false;
            }
            case 2: {
                if (aj2.F >= r2.d) break;
                return false;
            }
            case 3: {
                if (aj2.C >= r2.d) break;
                return false;
            }
            case 4: {
                if (aj2.D >= r2.d) break;
                return false;
            }
            case 5: {
                if (!(n2 == 0 ? aj2.D < r2.d || aj2.F < r2.d : aj2.E < r2.d || aj2.C < r2.d)) break;
                return false;
            }
        }
        if (c[n2] != null && !d) {
            aj2.v = (byte)(aj2.v - r.c[n2].a[0]);
            aj2.z = (short)(aj2.z - r.c[n2].i);
            aj2.x = (byte)(aj2.x - r.c[n2].g);
            aj2.A = (short)(aj2.A - r.c[n2].h);
            aj2.n = (short)(aj2.n - r.c[n2].f);
            if (r2 == null && n2 == 1) {
                for (n3 = 0; n3 < aj2.b.length; ++n3) {
                    aj2.a(n3, 0);
                }
            }
        }
        r.c[n2] = r2;
        if (r2 != null && !d) {
            aj2.v = (byte)(aj2.v + r2.a[0]);
            aj2.z = (short)(aj2.z + r2.i);
            aj2.x = (byte)(aj2.x + r2.g);
            aj2.A = (short)(aj2.A + r2.h);
            aj2.n = (short)(aj2.n + r2.f);
            if (n2 == 1) {
                for (n3 = 0; n3 < r2.a.length; ++n3) {
                    aj2.a(n3, r2.a[n3]);
                }
                n3 = aj2.d();
                aj2.e(8);
                if (j.a(r2.b) != aj2.a.a) {
                    j.c(aj2.a.a);
                    j.c(aj2.b.a);
                    aj2.a(j.a("/sword.sprite", r2.b));
                    aj2.b.a = (short)(23 + (r2.b.charAt(r2.b.length() - 1) - 48));
                    j.a(aj2.b.a);
                    j.a(r2.b);
                }
                aj2.e(n3);
            }
        }
        return true;
    }

    public static boolean a(aj aj2, r r2) {
        block19: {
            block18: {
                if (r2 == null) break block18;
                switch (r2.b) {
                    case 8: 
                    case 9: 
                    case 10: {
                        if (!d) {
                            aj2.b(r2.k);
                            aj2.c(r2.l);
                            if (r2.b == 9 || r2.b == 10) {
                                aj2.a((int)r2.k, false);
                                break;
                            }
                            if (r2.b == 8) {
                                aj2.a((int)r2.l, false);
                                break;
                            }
                        }
                        break block19;
                    }
                    case 11: {
                        if (ad.b && !f.H) {
                            af.a.c(true);
                            break;
                        }
                        af.a("\u6b64\u5730\u56fe\u65e0\u6cd5\u4f7f\u7528\u56de\u57ce\u5377\u8f74", 2000, 200);
                        return false;
                    }
                    case 12: {
                        if (t.d(100) < 50) {
                            aj2.b(r2.k);
                            aj2.a((int)r2.k, false);
                            break;
                        }
                        aj2.b(-r2.k);
                        aj2.a((int)(-r2.k), false);
                        break;
                    }
                    case 13: {
                        ad.j = true;
                        break;
                    }
                    case 14: {
                        if (c[1] != null) {
                            if (r.c[1].d < 3) {
                                c[1].b();
                                af.a("\u6b66\u5668\u63d0\u5347\u5230\u4e86" + r.c[1].d + "\u7ea7", 2000, 200);
                                break;
                            }
                            af.a("\u8bf7\u4f7f\u7528\u9ad8\u7ea7\u953b\u9020\u77f3", 2000, 200);
                            return false;
                        }
                        af.a("\u6ca1\u6709\u88c5\u5907\u6b66\u5668", 2000, 200);
                        return false;
                    }
                    case 15: {
                        if (c[1] != null) {
                            if (r.c[1].d >= 5) {
                                af.a("\u5f53\u524d\u6b66\u5668\u5df2\u7ecf\u6ee1\u7ea7", 2000, 200);
                                return false;
                            }
                            if (r.c[1].d >= 3) {
                                c[1].b();
                                af.a("\u6b66\u5668\u63d0\u5347\u5230\u4e86" + r.c[1].d + "\u7ea7", 2000, 200);
                                break;
                            }
                            af.a("\u8bf7\u4f7f\u7528\u521d\u7ea7\u953b\u9020\u77f3", 2000, 200);
                            return false;
                        }
                        af.a("\u6ca1\u6709\u88c5\u5907\u6b66\u5668", 2000, 200);
                        return false;
                    }
                }
                break block19;
            }
            System.out.println("\u4f7f\u7528\u7a7a\u7684\u7269\u54c1");
            return false;
        }
        return true;
    }

    public static int a(int n2, int n3) {
        int n4 = 0;
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (b[i2] == null || r.b[i2].a != n2 || r.b[i2].s != n3) continue;
            ++n4;
        }
        return n4;
    }

    public static void d(int n2) {
        r[] rArray = b;
        m = (short)(m + 6 * n2);
        b = new r[m];
        System.arraycopy(rArray, 0, b, 0, rArray.length);
    }

    public static void c() {
        f = (byte)6;
        m = (short)(m + f);
        a = new r[n];
        b = new r[m];
        c = new r[2];
        c = 0;
        e = 0;
        f = 0;
        g = 0;
        r.b[0] = r.a(5, 0, 0);
        r.b[1] = r.a(6, 0, 0);
    }

    public static boolean a() {
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (b[i2] != null) continue;
            return false;
        }
        return true;
    }

    public static int a() {
        int n2 = 0;
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (b[i2] != null) continue;
            ++n2;
        }
        return n2;
    }

    public static void d() {
        int n2;
        int n3;
        int n4;
        int n5 = 0;
        n5 = 2;
        for (int i2 = b.length - 1; i2 >= n5; --i2) {
            if (b[i2] == null) continue;
            for (n4 = n5; n4 < i2; ++n4) {
                if (b[n4] != null) continue;
                r.b[n4] = b[i2];
                r.b[i2] = null;
            }
        }
        for (n3 = n5 + 1; n3 < b.length && b[n3] != null && b[n3 - 1] != null; ++n3) {
            if (r.b[n3].a <= r.b[n3 - 1].a) continue;
            r r2 = b[n3];
            for (n4 = n3 - 1; n4 > n5 - 1 && b[n4] != null && r.b[n4].a < r2.a; --n4) {
                r.b[n4 + 1] = b[n4];
            }
            r.b[n4 + 1] = r2;
        }
        n3 = n5;
        int n6 = n5;
        boolean bl = false;
        for (n2 = n5; n2 < b.length; ++n2) {
            if (b[n2] == null || n2 == b.length - 1) {
                n6 = n2 - n3;
                break;
            }
            if (bl || r.b[n2].a == 4) continue;
            n3 = n2;
            if (n2 == n5) break;
            bl = true;
        }
        if (bl) {
            int n7;
            r[] rArray = new r[n3 - n5];
            for (n7 = 0; n7 < rArray.length; ++n7) {
                rArray[n7] = b[n7 + n5];
            }
            for (n7 = 0; n7 < n6; ++n7) {
                r.b[n7 + n5] = b[n3 + n7];
            }
            for (n7 = 0; n7 < rArray.length; ++n7) {
                r.b[n6 + n7 + n5] = rArray[n7];
            }
        }
        n4 = 0;
        for (n2 = n5 + 1; n2 < b.length && b[n2] != null && b[n2 - 1] != null; ++n2) {
            if (r.b[n2].a != r.b[n2 - 1].a || r.b[n2].s >= r.b[n2 - 1].s) continue;
            r r3 = b[n2];
            for (n4 = n2 - 1; n4 > n5 - 1 && b[n4] != null && r.b[n4].a == r3.a && r.b[n4].s > r3.s; --n4) {
                r.b[n4 + 1] = b[n4];
            }
            r.b[n4 + 1] = r3;
        }
    }

    static {
        b = 9999;
        d = 999999;
        f = 0;
        g = 0;
    }
}

