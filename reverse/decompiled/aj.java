/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aj
extends al {
    public boolean a;
    public byte a;
    public byte b;
    public short a;
    public byte c;
    public static short b = (short)200;
    public boolean b;
    public int a;
    public ac a;
    public ac b;
    public boolean c;
    public byte d;
    public short c;
    public static byte e = (byte)30;
    public byte f;
    public boolean d;
    public boolean i;
    public byte g;
    public byte h;
    public short d;
    public short e;
    public short f;
    public short g;
    public byte i;
    public byte s = 0;
    public byte t;
    public byte u;
    public byte v;
    public byte w;
    public short[] a;
    public String a;
    public short h = 1;
    public int b;
    public short i = 0;
    public short j;
    public short k;
    public short l;
    public short m;
    public short n;
    public short z;
    public short A;
    public short B;
    public short C;
    public short D;
    public short E;
    public short F;
    public Vector a;
    public int[] a;
    public byte x;
    public boolean[] a;
    public short G;
    public byte[] a;
    public byte y;
    public byte z;
    public short H;
    public short I;
    public short J;
    public short K;
    public short L;
    public short M;
    public short N;
    public static short O = (short)99;
    public static short P = 0;
    public byte[] b;
    public byte[] c;
    public short[] b = false;
    public short Q;
    public ac d = false;
    public byte A;
    public ac e;
    public byte B;
    public ac f;
    public ac g;
    public x a = "\u7279\u6960\u79d1\u65af";
    public static u a;
    boolean j = 1;
    public short[] c = (short)20;
    public boolean k;

    public aj(f f2) {
        super(f2);
        this.f = (byte)20;
        this.d = (short)100;
        this.e = (short)100;
        this.f = (short)70;
        this.g = (short)70;
        this.t = (byte)7;
        this.b = new byte[2];
        this.c = new byte[2];
        this.b = new short[2];
        this.B = (byte)-1;
        this.c = new short[6];
    }

    public void a(int n2) {
        int n3;
        int n4;
        this.m = (short)5;
        this.s = (byte)n2;
        this.n = (short)4;
        this.o = (byte)4;
        if (a == null) {
            a = t.a("/gamedb/enemy.db");
        }
        String[] stringArray = t.a(a, "" + n2);
        this.h = (short)Integer.parseInt(stringArray[1]);
        this.a = stringArray[2];
        this.k = this.i = (short)Integer.parseInt(stringArray[3]);
        this.v = (byte)Integer.parseInt(stringArray[4]);
        this.z = (short)Integer.parseInt(stringArray[5]);
        this.w = (byte)Integer.parseInt(stringArray[6]);
        this.A = (short)Integer.parseInt(stringArray[7]);
        this.x = (byte)Integer.parseInt(stringArray[8]);
        String[] stringArray2 = t.a(stringArray[9], ',');
        this.a = new byte[stringArray2.length];
        for (n4 = 0; n4 < this.a.length; ++n4) {
            this.a[n4] = (byte)Integer.parseInt(stringArray2[n4]);
        }
        this.J = (short)Integer.parseInt(stringArray[10]);
        stringArray2 = t.a(stringArray[11], ',');
        n4 = t.d(stringArray2.length);
        this.y = (byte)Integer.parseInt(stringArray2[n4]);
        stringArray2 = t.a(stringArray[12], ',');
        this.K = (short)Integer.parseInt(stringArray2[n4]);
        stringArray2 = t.a(stringArray[13], ',');
        n4 = t.d(stringArray2.length);
        this.z = (byte)Integer.parseInt(stringArray2[n4]);
        stringArray2 = t.a(stringArray[14], ',');
        this.L = (short)Integer.parseInt(stringArray2[n4]);
        stringArray2 = t.a(stringArray[15], ',');
        this.H = (short)Integer.parseInt(stringArray2[t.d(stringArray2.length)]);
        this.M = (short)Integer.parseInt(stringArray[16]);
        this.G = (short)Integer.parseInt(stringArray[17]);
        this.I = (short)Integer.parseInt(stringArray[18]);
        this.b = (short)Integer.parseInt(stringArray[19]);
        stringArray2 = t.a(stringArray[20], ',');
        n4 = t.d(stringArray2.length);
        this.d = (byte)Integer.parseInt(stringArray2[n4]);
        this.c = (byte)j.a(stringArray[21], stringArray[22]);
        if (!stringArray[26].equals("0")) {
            this.a(j.a(stringArray[26], stringArray[27]));
        }
        if (!stringArray[28].equals("0")) {
            this.b(j.a(stringArray[28], stringArray[29]));
        }
        if (!stringArray[23].equals("0")) {
            this.N = j.a(stringArray[23].trim());
        }
        this.i = (byte)(Integer.parseInt(stringArray[24]) % 10);
        this.s = (byte)(Integer.parseInt(stringArray[24]) / 10);
        stringArray2 = t.a(stringArray[25], ',');
        this.a = new short[stringArray2.length];
        for (n3 = 0; n3 < this.a.length; ++n3) {
            this.a[n3] = (short)Integer.parseInt(stringArray2[n3]);
        }
        this.n = (byte)Integer.parseInt(stringArray[30]);
        this.o = (byte)Integer.parseInt(stringArray[30]);
        n3 = Integer.parseInt(stringArray[31]);
        this.d = (short)(n3 * 16);
        this.e = (short)(n3 * 16);
        switch (this.d) {
            case 1: {
                this.q = (short)20;
                this.r = (short)10;
                this.f = (short)50;
                this.g = (short)30;
                break;
            }
            case 2: {
                this.q = (short)20;
                this.r = (short)10;
                this.f = (short)70;
                this.g = (short)70;
                break;
            }
            case 3: {
                if (this.i == 1) {
                    this.q = (short)40;
                    this.r = (short)20;
                    this.f = (short)60;
                    this.g = (short)40;
                    break;
                }
                if (this.i == 2) {
                    this.q = (short)70;
                    this.r = (short)30;
                    this.f = (short)400;
                    this.g = (short)400;
                    break;
                }
                if (this.i == 3) {
                    this.q = (short)48;
                    this.r = (short)20;
                    this.f = (short)140;
                    this.g = (short)140;
                    break;
                }
                if (this.i == 4) {
                    this.f = (short)140;
                    this.g = (short)120;
                    break;
                }
                if (this.i == 5) {
                    this.q = (short)32;
                    this.r = (short)16;
                    this.f = (short)120;
                    this.g = (short)120;
                    break;
                }
                if (this.i != 6) break;
                this.q = (short)20;
                this.r = (short)10;
                this.f = (short)60;
                this.g = (short)40;
                if (this.a == null) {
                    this.a = j.a(f.a.a);
                }
                if (this.b != null) break;
                this.b = j.a(f.a.b);
                break;
            }
            case 4: {
                this.q = (short)20;
                this.r = (short)10;
                this.c = 1;
                break;
            }
        }
    }

    public void e(int n2) {
        if (this.c == null) {
            return;
        }
        if (n2 >= this.c.d()) {
            System.out.println(this.s + " playeraction  " + n2);
            return;
        }
        super.e(n2);
        if (this.d != 3 || this.i == 1 || this.i == 3 || this.i == 6) {
            if (this.a != null) {
                this.a.a(n2);
            }
            if (this.b != null) {
                this.b.a(n2);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void e() {
        if (this.b == 1) {
            if (this.d == 0) {
                if (af.a(af.a)) {
                    return;
                }
                if (af.f) {
                    if (ap.b(262144)) {
                        ad.j = true;
                        af.a(true);
                        this.a(true);
                        r.a(2, 18);
                        this.j = true;
                    } else {
                        if (!ap.b(524288)) return;
                        af.a(true);
                    }
                }
            }
            this.a = (short)(this.a + 1);
            if (this.a > 20) {
                if (this.d == 0) {
                    if (!ad.j) {
                        if (!ad.b) {
                            if (f.t) {
                                f.t = false;
                                this.a.a(f.g);
                            } else if (f.v) {
                                this.a.b(false);
                            } else if (f.o) {
                                this.a.j();
                            } else {
                                this.k = (short)(this.i / 3);
                                this.a.c(false);
                            }
                        } else {
                            this.k = (short)(this.i / 3);
                            this.a.c(false);
                        }
                    }
                    f.u = true;
                    this.a = 10;
                    this.b = 0;
                } else {
                    this.b = (byte)2;
                    if (this.d != 4) {
                        f.m();
                    }
                }
                this.a = 0;
            }
            if (this.d != 0 || !ad.j) return;
            if (this.a <= 2) {
                if (this.j) {
                    this.k = (short)(this.i / 3);
                } else {
                    this.k = this.i;
                    this.l = this.j;
                }
            }
            this.a = 1;
        } else if (this.b == 2) {
            if (this.a > b && this.c > 0) {
                if (this.c != 10) {
                    this.c = (byte)(this.c - 1);
                }
                if (this.d == 4) return;
                this.k = this.i;
                this.o = this.R;
                this.p = this.S;
                this.j = 1;
                this.k = (short)6;
                this.c(j.a("/cxdh.sprite", "/cxdh.png"));
                this.b = 0;
                this.a = 0;
                return;
            } else {
                this.a = (short)(this.a + 1);
            }
            return;
        }
        if (this.a > 0) {
            --this.a;
            this.c = false;
        } else {
            this.c = true;
        }
        if (this.a != null) {
            this.a.a();
        }
        if (this.b != null) {
            this.b.a();
        }
        if (this.k && this.k != 3 && this.k != 7) {
            this.k = (short)7;
            this.d = j.a("/shengji.sprite", "/shengji.png");
            this.A = (byte)-2;
            this.e(this.c.d() - 1);
            f.a = false;
            f.r = false;
        }
        super.e();
        switch (this.k) {
            case 2: {
                this.j();
                return;
            }
            case 4: {
                this.i();
                return;
            }
            case 3: {
                this.k();
                return;
            }
            case 5: {
                this.g();
                return;
            }
            case 7: {
                return;
            }
            case 6: {
                if (t.a(this.o - this.q / 2, this.S - this.r, this.q, this.r, f.a.o - f.a.q / 2, f.a.p - f.a.r, f.a.q, f.a.r)) {
                    return;
                }
                this.a = 1;
                if (this.i == null) return;
                this.i.a();
                if (this.d == 3 && this.i == 2) return;
                if (this.i.c()) {
                    this.a(true);
                    this.c.a((short[])null);
                    if (this.a != null) {
                        this.a.a((short[])null);
                    }
                    this.i = null;
                    return;
                }
                if (this.i.e() <= 4 || this.c == null) return;
                this.r = false;
                this.U = (short)(this.U + this.c.n() / 6);
                this.p = (short)(this.p - this.c.n() / 6);
                if (this.p > this.S) return;
                this.p = this.S;
                this.U = (short)this.c.n();
            }
        }
    }

    private void g() {
        if (this.d == 3) {
            return;
        }
        if (this.d == 4) {
            this.e(this.c.d() - 1);
        } else {
            int[] nArray = new int[]{6, 4, 3, 2, 0, 0};
            int n2 = this.c.e();
            if (n2 >= nArray.length) {
                n2 = 5;
            }
            if (this.j == 1) {
                this.e(this.d == 0 ? 24 : 16);
                this.a.a((x)this, 0, -nArray[n2], true);
            } else if (this.j == 0) {
                this.e(this.d == 0 ? 26 : 18);
                this.a.a((x)this, 0, nArray[n2], true);
            } else if (this.j == 2) {
                this.e(this.d == 0 ? 25 : 17);
                this.a.a((x)this, nArray[n2], 0, true);
            } else if (this.j == 3) {
                this.e(this.d == 0 ? 27 : 19);
                this.a.a((x)this, -nArray[n2], 0, true);
            }
        }
        if (this.c.b()) {
            if (this.d != 0) {
                this.b = 1;
                this.h();
            } else {
                ad.j = false;
                this.j = false;
                if (f.u) {
                    int n3 = r.a(2, 18);
                    if (n3 > 0) {
                        af.d("\u662f\u5426\u4f7f\u7528\u201c\u91cd\u751f\u5341\u5b57\u7ae0\u201d\u590d\u6d3b\u4e3b\u89d2");
                    } else {
                        af.o();
                        ad.c(ad.l, -1);
                    }
                }
                this.b = 1;
            }
        }
    }

    private void h() {
        int n2;
        int n3;
        if (!f.v && this.b != 0) {
            int n4 = this.b;
            if (f.a.h > this.h) {
                n4 = this.b * (100 - (f.a.h - this.h) * 5) / 100;
                n4 = Math.max(n4, 1);
            }
            f.a.d(n4 * r.g);
            if (f.a.h < O) {
                f.c("\u83b7\u5f97\u7ecf\u9a8c:" + n4 * r.g);
            }
        }
        if (this.d == 3) {
            return;
        }
        if (this.B != -1) {
            if (this.B >= 0) {
                r r2 = r.a(3, (int)this.B, 0);
                r2.c(this.o, this.p);
                r2.j = (short)3;
                r2.t = (short)(this.o + t.a(6, 12));
                r2.u = (short)(this.p + t.a(6, 12));
                r2.c = true;
                if (!f.b(r2.t, r2.u)) {
                    r2.t = this.o;
                    r2.u = this.p;
                }
                f.a(r2);
            }
            return;
        }
        r r3 = new r();
        int n5 = t.d(1000);
        if (this.a != null) {
            for (n3 = 0; n3 < this.a.length; ++n3) {
                n5 = t.d(1000);
                if (n5 >= this.J * r.i) continue;
                r3 = r.a(2, (int)this.a[n3], 0);
                r3.c(this.o, this.p);
                r3.j = (short)2;
                r3.t = (short)(this.o - t.a(-8, 8));
                r3.u = (short)(this.p + t.a(6, 10));
                if (!f.b(r3.t, r3.u)) {
                    r3.t = this.o;
                    r3.u = this.p;
                }
                f.a(r3);
            }
        }
        if (f.v) {
            return;
        }
        n5 = t.d(1000);
        if (n5 < this.I * r.i) {
            r3 = r.a(4, 0, this.G * r.h);
            r3.c(this.o, this.p);
            r3.j = (short)2;
            r3.t = (short)(this.o + t.a(-8, 8));
            r3.u = (short)(this.p + t.a(1, 5));
            if (!f.b(r3.t, r3.u)) {
                r3.t = this.o;
                r3.u = this.p;
            }
            f.a(r3);
        }
        n5 = t.d(1000);
        if (this.y != 0 && n5 < this.K * r.i) {
            n3 = this.y;
            r3 = r.a(0, n3, 0);
            r3.c(this.o, this.p);
            r3.j = (short)3;
            r3.t = (short)(this.o - t.a(4, 12));
            r3.u = (short)(this.p + t.a(10, 14));
            if (!f.b(r3.t, r3.u)) {
                r3.t = this.o;
                r3.u = this.p;
            }
            f.a(r3);
        }
        n5 = t.d(1000);
        if (this.z != 0 && n5 < this.L * r.i) {
            n3 = this.z;
            r3 = r.a(1, n3, 0);
            r3.c(this.o, this.p);
            r3.j = (short)3;
            r3.t = (short)(this.o + t.a(0, 6));
            r3.u = (short)(this.p + t.a(2, 8));
            if (!f.b(r3.t, r3.u)) {
                r3.t = this.o;
                r3.u = this.p;
            }
            f.a(r3);
        }
        n5 = t.d(1000);
        n3 = 0;
        int n6 = f.g.size();
        block1: for (n2 = 0; n2 < n6; ++n2) {
            k k2 = (k)f.g.elementAt(n2);
            if (k2.c <= 0) continue;
            for (int i2 = 0; i2 < k2.c; ++i2) {
                if (k2.e[i2] != this.H) continue;
                n3 = this.M * 29;
                continue block1;
            }
        }
        if (this.H != 0 && n5 < this.M + n3) {
            n2 = this.H;
            r3 = r.a(3, n2, 0);
            r3.c(this.o, this.p);
            r3.j = (short)3;
            r3.t = (short)(this.o + t.a(6, 12));
            r3.u = (short)(this.p + t.a(6, 12));
            if (!f.b(r3.t, r3.u)) {
                r3.t = this.o;
                r3.u = this.p;
            }
            if (this.B != -1) {
                r3.c = true;
            }
            f.a(r3);
        }
    }

    public void d(int n2, int n3) {
        if (this.b == 1 ? this.a % 2 == 1 : this.b == 2) {
            return;
        }
        if (this.i != null) {
            this.c.a(new short[]{0, 0, 0, (short)(n3 - 3 - this.c.n() + this.U)});
            if (this.a != null) {
                this.a.a(new short[]{0, 0, 0, (short)(n3 - 3 - this.c.n() + this.U)});
            }
            if (this.d == 3 && this.i == 2) {
                this.i.a(n2, n3 + this.U - this.c.n(), 0);
            } else {
                this.i.a(n2, this.S - f.a.e() + 10, 0);
            }
        }
        int n4 = 0;
        if ((this.d == 0 || this.d == 3 && this.i == 6) && this.j == 0 && this.k != 7) {
            n4 = -1;
        } else if (this.d == 3 && this.i == 4) {
            n4 = 2000 - n3 - 1;
            if (this.a != null && this.a.c() == 2) {
                j.a((byte)1, n2 - 15, n3 - 17, 30, 178, true, 20, 0xF8FCF8, 1999);
            }
            if (f.a == null) {
                f.a = new ac[2];
                f.a[0] = j.a("/yun.sprite", "yun");
                f.a[1] = j.a("/yun.sprite", "yun");
                f.a[1].a(1);
            }
            f.a[1].a();
            f.a[1].a(f.a.a / 2 - f.a.d(), this.a.D - f.a.e(), 1998);
            f.a[0].a();
            f.a[0].a(f.a.a / 2 - f.a.d(), this.a.D + 50 - f.a.e(), 2000);
        }
        if (!this.r) {
            super.d(n2, n3);
            if (this.a != null) {
                this.a.a(n2, n3, n3 + n4);
            }
            if (this.b != null) {
                this.b.a(n2, n3, n3 + n4);
            }
        }
        if (this.f != null) {
            this.f.a();
            this.f.b(n2, n3);
        }
        if (this.g != null) {
            this.g.a();
            this.g.a(n2, n3 - this.c.n() * 1 / 2, n3);
            if (this.g.b()) {
                this.g = null;
            }
        }
        if (this.b == 0 && this.e != null) {
            this.e.a();
            this.e.a(n2, n3 - this.T - 2, n3);
        }
        if (this.d != null) {
            if (this.k != 7) {
                this.d = null;
                return;
            }
            this.k = false;
            this.d.a();
            if (this.d.c()) {
                this.a(true);
                this.d = null;
                f.a = true;
                f.r = true;
                if (!f.d) {
                    i i2 = j.a("/npc/npc_spot.s", af.a);
                    i2.a("main");
                    f.d = true;
                }
                return;
            }
            int n5 = 0;
            if (this.d.e() > 6) {
                this.A = (byte)(this.A - 4);
            } else if (this.d.e() >= 3) {
                this.A = (byte)(this.A + 4);
                if (this.a != null) {
                    this.a.a(this.a.d() - 1);
                }
            } else {
                n5 = -1;
            }
            if (this.A >= 2) {
                int n6 = n3 - 4;
                j.a((byte)1, n2, n6, this.A + 10, af.c, false, 33, 3235839, n3 - 1);
                j.a((byte)1, n2, n6, this.A + 8, af.c, false, 33, 3247871, n3 - 1);
                j.a((byte)1, n2, n6, this.A + 6, af.c, false, 33, 4305919, n3 - 1);
                j.a((byte)1, n2, n6, this.A + 4, af.c, false, 33, 5363967, n3 - 1);
                j.a((byte)1, n2, n6, this.A + 2, af.c, false, 33, 0x91FFFF, n3 - 1);
                j.a((byte)1, n2, n6, this.A + 1, af.c, true, 33, 0xFFFFFF, n3 - 1);
            }
            this.d.b(n2, n3 + n5);
        }
        this.h(n2, n3);
    }

    private void h(int n2, int n3) {
        if (this.a != null) {
            if (this.a.size() != 0) {
                for (int i2 = 0; i2 < this.a.size(); ++i2) {
                    if (this.a[i2] > this.x) {
                        if (((String)this.a.elementAt(i2)).equals("0")) {
                            if (this.a[i2] > -9) {
                                j.a(84, n2 - 10, n3 + this.a[i2] - 80, 0, 0, 37, 16, 20, 0, 2000);
                            } else {
                                j.a(84, n2 - 10, n3 + this.a[i2] - 80, 0, 16, 37, 16, 20, 0, 2000);
                            }
                            int n4 = i2;
                            this.a[n4] = this.a[n4] - 2;
                            continue;
                        }
                        if (this.a[i2]) {
                            if (this.a[i2] > -9) {
                                t.a(5, (String)this.a.elementAt(i2), n2 - 10, n3 + this.a[i2] - 80, 16, 21, 2000);
                            } else {
                                t.a(6, (String)this.a.elementAt(i2), n2 - 10, n3 + this.a[i2] - 80, 16, 21, 2000);
                            }
                            int n5 = i2;
                            this.a[n5] = this.a[n5] - 2;
                            continue;
                        }
                        if (this.a[i2] > -9) {
                            t.a(3, (String)this.a.elementAt(i2), n2, n3 + this.a[i2] - 60, 13, 16, 2000);
                        } else {
                            t.a(4, (String)this.a.elementAt(i2), n2, n3 + this.a[i2] - 60, 13, 16, 2000);
                        }
                        int n6 = i2;
                        this.a[n6] = this.a[n6] - 2;
                        continue;
                    }
                    this.a.removeElementAt(i2);
                    int[] nArray = this.a;
                    this.a = new int[this.a.length - 1];
                    System.arraycopy(nArray, 0, this.a, 0, i2);
                    System.arraycopy(nArray, i2 + 1, this.a, i2, this.a.length);
                    boolean[] blArray = this.a;
                    this.a = new boolean[this.a.length - 1];
                    System.arraycopy(blArray, 0, this.a, 0, i2);
                    System.arraycopy(blArray, i2 + 1, this.a, i2, this.a.length);
                    --i2;
                }
            } else {
                this.a = null;
            }
        }
    }

    private void i() {
        if (this.d != 4 && this.d != 3 || this.i == 6) {
            if (this.a) {
                if (this.g == null) {
                    this.g = j.a("/gdg.sprite", "gdg");
                }
                if (this.g == 0) {
                    this.c.b = (byte)3;
                }
                if (this.g < 5) {
                    this.g = (byte)(this.g + 1);
                }
                if (this.j == 1) {
                    this.c.a(20);
                    if (this.a != null) {
                        this.a.a(20);
                    }
                    this.a.a((x)this, 0, (int)(-this.c[this.g]), true);
                } else if (this.j == 0) {
                    this.c.a(22);
                    if (this.a != null) {
                        this.a.a(22);
                    }
                    this.a.a((x)this, 0, (int)this.c[this.g], true);
                } else if (this.j == 2) {
                    this.c.a(21);
                    if (this.a != null) {
                        this.a.a(21);
                    }
                    this.a.a((x)this, (int)this.c[this.g], 0, true);
                } else if (this.j == 3) {
                    this.c.a(23);
                    if (this.a != null) {
                        this.a.a(23);
                    }
                    this.a.a((x)this, (int)(-this.c[this.g]), 0, true);
                }
            } else if (this.j == 1) {
                this.e(this.d == 0 || this.i == 6 ? 20 : 12);
                this.a.a((x)this, 0, (int)(-this.c[this.c.e()]), true);
            } else if (this.j == 0) {
                this.e(this.d == 0 || this.i == 6 ? 22 : 14);
                this.a.a((x)this, 0, (int)this.c[this.c.e()], true);
            } else if (this.j == 2) {
                this.e(this.d == 0 || this.i == 6 ? 21 : 13);
                this.a.a((x)this, (int)this.c[this.c.e()], 0, true);
            } else if (this.j == 3) {
                this.e(this.d == 0 || this.i == 6 ? 23 : 15);
                this.a.a((x)this, (int)(-this.c[this.c.e()]), 0, true);
            }
            if (this.c.c()) {
                this.g = 0;
                this.a = false;
                if (this.k <= 0) {
                    this.k = (short)5;
                    this.E = 0;
                } else {
                    this.a(true);
                    if (this.d == 0 && !f.e) {
                        i i2 = j.a("/npc/npc_pill.s", (y)this.a);
                        i2.a("main");
                        f.e = true;
                    }
                }
            }
        } else if (this.k <= 0) {
            this.k = (short)5;
        } else {
            this.l(0);
        }
    }

    private void j() {
        if (this.d == 3 && this.i != 1) {
            return;
        }
        if (this.d != 4) {
            if (this.j == 1) {
                this.e(this.d == 0 ? 8 + this.h : 8);
                if (this.h == 2) {
                    int[] nArray = new int[]{3, 2, 1, 0, 0, 0};
                    this.a.a((x)this, 0, nArray[this.c.e()], false);
                }
            } else if (this.j == 0) {
                this.e(this.d == 0 ? 14 + this.h : 10);
                if (this.h == 2) {
                    int[] nArray = new int[]{-3, -2, -1, 0, 0, 0};
                    this.a.a((x)this, 0, nArray[this.c.e()], false);
                }
            } else if (this.j == 2) {
                this.e(this.d == 0 ? 11 + this.h : 9);
                if (this.h == 2) {
                    int[] nArray = new int[]{-3, -2, -1, 0, 0, 0};
                    this.a.a((x)this, nArray[this.c.e()], 0, false);
                }
            } else if (this.j == 3) {
                this.e(this.d == 0 ? 17 + this.h : 11);
                if (this.h == 2) {
                    int[] nArray = new int[]{3, 2, 1, 0, 0, 0};
                    this.a.a((x)this, nArray[this.c.e()], 0, false);
                }
            }
        } else {
            this.e(this.v);
        }
        if (this.d == 0 && this.h == 2 && this.c.e() == 1) {
            if (this.j < 2) {
                f.a(2, 2, 1);
            } else {
                f.a(1, 2, 1);
            }
        }
        if ((this.d == 1 || this.d == 2 || this.d == 3 && this.i == 1) && this.f / this.t == 0) {
            this.c.b(1);
            if (this.a != null) {
                this.a.b(1);
            }
            if (this.b != null) {
                this.b.b(1);
            }
        }
        if (this.c.c() || this.h == 0 && this.g >= this.c.g() - 2) {
            if (this.d != 0 || this.g < this.c.g() - 2) {
                if (this.d != 4) {
                    this.a(true);
                } else {
                    this.e(this.u);
                    this.l(0);
                }
                this.h = 0;
                this.g = 0;
            } else {
                this.g = 0;
                this.h = (byte)((this.h + 1) % 3);
                if (this.j == 1) {
                    this.e(8 + this.h);
                } else if (this.j == 0) {
                    this.e(14 + this.h);
                } else if (this.j == 2) {
                    this.e(11 + this.h);
                } else if (this.j == 3) {
                    this.e(17 + this.h);
                }
            }
        }
    }

    private void k() {
        if (this.d == 3 && this.i != 6) {
            return;
        }
        if (this.d == 0 || this.i == 6) {
            if (this.g == 0 || this.g == 4) {
                if (this.j == 1) {
                    this.e(28 + this.g);
                } else if (this.j == 0) {
                    this.e(30 + this.g);
                } else if (this.j == 2) {
                    this.e(29 + this.g);
                } else if (this.j == 3) {
                    this.e(31 + this.g);
                }
            }
        } else if (this.j == 1) {
            this.e(20);
        } else if (this.j == 0) {
            this.e(22);
        } else if (this.j == 2) {
            this.e(21);
        } else if (this.j == 3) {
            this.e(23);
        }
        this.a = 1;
        this.c = false;
        if (this.c.c()) {
            if (this.g == 0) {
                if (this.j == 1) {
                    this.e(8);
                } else if (this.j == 0) {
                    this.e(14);
                } else if (this.j == 2) {
                    this.e(11);
                } else if (this.j == 3) {
                    this.e(17);
                }
                if (this.i == 6) {
                    this.a.a(f.b);
                } else {
                    this.a.a(f.a);
                }
            } else if (this.g == 1) {
                this.a(true);
            } else if (this.g == 4) {
                if (this.i == 6) {
                    this.a.a(f.b);
                } else {
                    this.a.a(f.a);
                }
            }
            this.g = (byte)(this.g + 1);
        }
    }

    public void a(ac ac2) {
        this.a = ac2;
    }

    public void b(ac ac2) {
        this.b = ac2;
    }

    public boolean a(x x2) {
        if (this.j < 2) {
            return Math.abs(x2.o - this.o) <= this.q / 2 + x2.q / 2;
        }
        return Math.abs(x2.p - x2.r / 2 - (this.p - this.r / 2)) <= this.r / 2 + x2.r / 2;
    }

    public boolean a(int n2, int n3, int n4, int n5) {
        return Math.abs(n2 - this.o) > n4 || Math.abs(n3 - (this.p - this.r / 2)) > n5;
    }

    public void b(int n2) {
        this.k = (short)(this.k + n2);
        if (this.k < 0) {
            this.k = 0;
        } else if (this.k > this.i) {
            this.k = this.i;
        }
        this.k = (short)Math.max(this.m, this.k);
    }

    public void c(int n2) {
        this.l = (short)(this.l + n2);
        if (this.l < 0) {
            this.l = 0;
        } else if (this.l > this.j) {
            this.l = this.j;
        }
    }

    public void a() {
        this.m = (short)3;
        this.s = 1;
        this.h = 1;
        this.b = 0;
        this.n = 0;
        this.z = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        u u2 = t.a("/gamedb/actor.db");
        String[] stringArray = t.a(u2, "" + this.s);
        u2.a();
        t.b();
        this.k = this.i = (short)Integer.parseInt(stringArray[1]);
        this.l = this.j = (short)Integer.parseInt(stringArray[2]);
        this.v = (byte)Integer.parseInt(stringArray[3]);
        this.A = (short)Integer.parseInt(stringArray[4]);
        this.w = (byte)Integer.parseInt(stringArray[5]);
        this.x = (byte)Integer.parseInt(stringArray[6]);
        this.E = (short)Integer.parseInt(stringArray[7]);
        this.F = (short)Integer.parseInt(stringArray[8]);
        this.C = (short)Integer.parseInt(stringArray[9]);
        this.D = (short)Integer.parseInt(stringArray[10]);
        this.a = stringArray[11];
        if (!stringArray[12].equals("0")) {
            this.N = j.a(stringArray[12].trim());
        }
    }

    public void d(int n2) {
        this.b += n2;
        this.b = Math.min(this.b, (O + 1) * (O + 1) * 5);
        this.b();
    }

    public void b() {
        int n2;
        if (this.h < O && (this.h < P || P == 0) && this.b > (n2 = (this.h + 1) * (this.h + 1) * 5)) {
            this.b -= n2;
            this.c();
            this.b();
            this.k = true;
        }
    }

    public void c() {
        if (this.h >= O) {
            return;
        }
        this.i(1);
        this.h(1);
        this.g(1);
        this.f(1);
        this.B = (short)(this.B + 3);
        this.h = (short)(this.h + 1);
        this.k = this.i;
        this.l = this.j;
    }

    public void f(int n2) {
        this.D = (short)(this.D + n2);
        short s2 = this.j;
        this.j = (short)(this.j + n2 * 5);
        this.l = (short)(this.j * this.l * 100 / (s2 * 100));
    }

    public void g(int n2) {
        int n3 = (this.F % 3 + n2) / 3;
        this.F = (short)(this.F + n2);
        this.w = (byte)(this.w + n3);
        this.A = (short)(this.A + n3);
    }

    public void h(int n2) {
        this.E = (short)(this.E + n2);
        this.v = (byte)(this.v + n2);
    }

    public void i(int n2) {
        this.C = (short)(this.C + n2);
        short s2 = this.i;
        this.i = (short)(this.i + 4 * n2);
        this.k = (short)(this.i * this.k * 100 / (s2 * 100));
    }

    public int a() {
        return (this.h + 1) * (this.h + 1) * 5;
    }

    public void j(int n2) {
        int n3;
        for (int i2 = n3 = this.h; i2 < n2; ++i2) {
            if (this.h >= O) continue;
            this.c();
        }
    }

    public void a(int n2, boolean bl) {
        if (this.a == null) {
            this.a = new Vector();
            this.a = new int[0];
            this.a = new boolean[0];
        }
        if (n2 > 0) {
            this.a.addElement("+" + n2);
        } else {
            this.a.addElement("" + Math.abs(n2));
        }
        int[] nArray = new int[this.a.length + 1];
        System.arraycopy(this.a, 0, nArray, 0, this.a.length);
        this.a = nArray;
        boolean[] blArray = this.a;
        this.a = new boolean[this.a.length + 1];
        System.arraycopy(blArray, 0, this.a, 0, blArray.length);
        this.a[blArray.length] = bl;
        this.x = this.a[blArray.length] ? (byte)-13 : (byte)-13;
    }

    public void a(int n2, int n3, int n4) {
        if (this.d == 4) {
            this.u = (byte)n2;
            this.v = (byte)n3;
            this.w = (byte)n4;
            this.c.a(this.u);
            this.k = 0;
        }
    }

    public void c(ac ac2) {
        this.i = ac2;
        this.r = true;
        if (this.c != null) {
            this.c.a(this.c.d() - 1);
            this.U = 0;
            this.p = (short)(this.p + this.c.n());
            short[] sArray = new short[4];
            sArray[0] = 0;
            sArray[1] = 0;
            sArray[2] = 0;
            sArray[3] = (short)(this.p - f.a.e() - this.c.n());
            this.c.a(sArray);
            if (this.a != null) {
                this.a.a(this.a.d() - 1);
                short[] sArray2 = new short[4];
                sArray2[0] = 0;
                sArray2[1] = 0;
                sArray2[2] = 0;
                sArray2[3] = (short)(this.p - f.a.e() - this.c.n());
                this.a.a(sArray2);
            }
        }
    }

    public void k(int n2) {
        if (n2 != -1) {
            this.B = (byte)n2;
            this.e = j.a("/djts.sprite", "/djts.png");
        }
    }

    public void a(int n2, int n3) {
        Integer n4;
        String string;
        int n5;
        String[] stringArray;
        Hashtable<String, Integer> hashtable;
        String[] stringArray2;
        if (this.b[n2] != 0) {
            stringArray2 = ao.a(this.b[n2]);
            hashtable = new Hashtable<String, Integer>();
            stringArray = t.a(stringArray2[10], ',');
            for (n5 = 0; n5 < stringArray.length; ++n5) {
                int n6 = stringArray[n5].indexOf("=");
                if (n6 == -1) continue;
                string = stringArray[n5].substring(0, n6);
                n4 = Integer.valueOf(stringArray[n5].substring(n6 + 1, stringArray[n5].length()));
                string = string.trim();
                hashtable.put(string, n4);
            }
            n5 = 0;
            Object v2 = hashtable.get("spx");
            if (v2 != null) {
                n5 = (Integer)v2;
            }
            j.c(j.a(ao.a[n5]));
        }
        if (n3 != 0) {
            this.b[n2] = (byte)n3;
            stringArray2 = ao.a(this.b[n2]);
            hashtable = new Hashtable();
            stringArray = t.a(stringArray2[10], ',');
            for (n5 = 0; n5 < stringArray.length; ++n5) {
                int n7 = stringArray[n5].indexOf("=");
                if (n7 == -1) continue;
                string = stringArray[n5].substring(0, n7);
                n4 = Integer.valueOf(stringArray[n5].substring(n7 + 1, stringArray[n5].length()));
                string = string.trim();
                hashtable.put(string, n4);
            }
            n5 = 0;
            Object v3 = hashtable.get("spx");
            if (v3 != null) {
                n5 = (Integer)v3;
            }
            j.a(j.a(ao.a[n5]));
            this.c[n2] = (byte)Integer.parseInt(stringArray2[12]);
            this.b[n2] = (short)(Integer.parseInt(stringArray2[11]) * 2);
        } else {
            this.b[n2] = 0;
            this.c[n2] = 0;
            this.b[n2] = 0;
        }
    }
}

