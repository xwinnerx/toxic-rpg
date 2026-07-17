/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.lcdui.Graphics
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
import java.io.IOException;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Graphics;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ad
extends v
implements Runnable,
y {
    public static boolean a = false;
    public static byte a;
    public static boolean b;
    public static boolean c;
    public static short a;
    public static short b;
    private static short f;
    private static short g;
    private byte s;
    public static byte b;
    private ac c;
    private ac d;
    private am b;
    private am c;
    private ac e;
    private ac f;
    private ac g;
    private ac h;
    private ac i;
    private ac j;
    private static am d;
    private am e;
    public static am a;
    private boolean[] a;
    private am f;
    private short[][] a;
    private short[][] b;
    private short[] b;
    private short[] c;
    public short c;
    public short[] a;
    private short h;
    private byte t;
    private byte u = 0;
    private byte v = (byte)6;
    private byte w = (byte)3;
    private r c;
    private String a;
    private short i;
    private byte x;
    private boolean o;
    private String b;
    private String c;
    private short j = (short)-1;
    private short k;
    private short l;
    private short m;
    public static short d;
    public static boolean d;
    private boolean p;
    private byte y;
    private byte z;
    public static byte c;
    private static int[] a;
    private static am g;
    private static short[] d;
    private aj a;
    private static af a;
    private byte C;
    private byte D;
    private byte E;
    private short n;
    private short o;
    private byte F;
    private byte G;
    private boolean q;
    private boolean r;
    private r[] a;
    private static String d;
    private static am h;
    public static boolean e;
    i a;
    public static boolean f;
    private byte H;
    public boolean g;
    private boolean s;
    public byte d;
    public static boolean h;
    public static boolean i;
    short e;
    byte e;
    byte f;
    ac a;
    ac b;
    public static byte g;
    public static byte h;
    public static byte i;
    public static byte j;
    public static byte k;
    public static byte l;
    public static byte m;
    public static byte n;
    public static byte[] a;
    public static byte o;
    public static byte p;
    public static i b;
    Vector a;
    public static i c;
    public static boolean j;
    k a;
    private String e;
    public byte q;
    public Vector b;
    private static byte I;
    private String f;
    private String g;
    r a;
    public boolean k = (short)-1;
    public boolean l = (short)-1;
    public String[] a;
    public String[] b;
    public byte[] b;
    public byte r;
    Thread a = new Vector();
    boolean m;
    Vector c;
    boolean n;
    byte[] c;
    r b = new Vector();

    public ad(int n2, int n3, af af2) {
        super(n2, n3);
        this.r = (byte)-1;
        this.c = new byte[2];
        a = af2;
    }

    public void a(int n2, int n3) {
        f = (short)n2;
        g = (short)n3;
        a = (short)((N - n2) / 2);
        b = (short)((O - n3) / 2);
    }

    public void a() {
        this.a = f.a;
        this.s = 0;
        this.i(0);
        f = false;
        p = 0;
        this.c.a(this.s);
        this.d.a(this.s);
        a = false;
        i = true;
    }

    public void c() {
        this.c = j.a("/ui/menu.sprite", "ui/menu");
        this.d = j.a("/ui/menu2.sprite", "ui/menu2");
        d = new am();
        d.a("/ui/k1.ini");
        this.e = new am();
        this.e.a("/ui/k2.ini");
        this.b = new am();
        this.b.a("/ui/k3.ini");
        a = new am();
        a.a("/ui/k4.ini");
        this.f = new am();
        this.f.a("/ui/ik.ini");
        this.c = new am();
        this.c.a("/ui/k5.ini");
        h = new am(this.c);
        g = new am(this.c);
        ad.g.o = (byte)2;
        j.a();
        for (int i2 = 165; i2 <= 209; ++i2) {
            j.a(i2);
        }
        j.a(j.a);
        this.i = j.a("/ui/sxjf.sprite", "/ui/sxjf.png");
    }

    public void b() {
        i = true;
        if (a || this.A != 1) {
            return;
        }
        if (!f.a) {
            return;
        }
        this.e();
        if (b != 1 && b != 20) {
            if (b == 9 && (e || af.e)) {
                i = true;
                return;
            }
            i = false;
        }
    }

    /*
     * Unable to fully structure code
     */
    public void e() {
        block188: {
            if (this.l && this.r == -1) {
                return;
            }
            if (this.s) {
                f.f(this.h);
                this.s = false;
                ad.b("\u5b58\u6863\u6210\u529f");
                return;
            }
            if (ad.e || af.e) {
                if (af.e) {
                    af.f();
                } else if (ap.b(393280)) {
                    ad.e = false;
                    if (this.a != null) {
                        this.a.a(true);
                        this.a = null;
                    }
                }
                return;
            }
            block0 : switch (this.A) {
                case 0: {
                    break;
                }
                case 1: {
                    switch (ad.b) {
                        case 1: {
                            if (ap.b(32800)) {
                                this.s = 1;
                                this.c.a(this.s);
                                this.d.a(this.s);
                                break block0;
                            }
                            if (ap.b(65664)) {
                                this.s = (byte)3;
                                this.c.a(this.s);
                                this.d.a(this.s);
                                break block0;
                            }
                            if (ap.b(8200)) {
                                this.s = 0;
                                this.c.a(this.s);
                                this.d.a(this.s);
                                break block0;
                            }
                            if (ap.b(16896)) {
                                this.s = (byte)2;
                                this.c.a(this.s);
                                this.d.a(this.s);
                                break block0;
                            }
                            if (ap.b(131136)) {
                                ad.b = (byte)(this.s + 2);
                                if (ad.b == 3) {
                                    this.j();
                                    break block0;
                                }
                                if (ad.b == 2) {
                                    this.i();
                                    break block0;
                                }
                                if (ad.b == 5) {
                                    this.b(0);
                                    this.q = 1;
                                    break block0;
                                }
                                if (ad.b == 4) {
                                    ad.b = 1;
                                    ad.a("init");
                                    ad.c = 0;
                                    ad.I = 0;
                                    ad.o = (byte)-1;
                                    ad.p = ad.b;
                                    this.g = true;
                                    break block0;
                                }
                            } else if (ap.b(524288)) {
                                this.a(0);
                                break block0;
                            }
                            break block188;
                        }
                        case 3: {
                            if (!af.f) ** GOTO lbl91
                            if (ap.b(262144) || ap.b(131136)) {
                                if (ad.d == 0) {
                                    this.a.B = (short)(this.a.B + this.c);
                                    this.a.i(this.a[0]);
                                    this.a.f(this.a[1]);
                                    this.a.h(this.a[2]);
                                    this.a.g(this.a[3]);
                                    this.c = 0;
                                    this.a = new short[4];
                                    if (this.a.B == 0) {
                                        this.t = 0;
                                    }
                                } else {
                                    ad.b = 1;
                                }
                                af.a(false);
                                break block0;
                            }
                            if (ap.b(524288)) {
                                af.a(false);
                                break block0;
                            }
                            break block188;
lbl91:
                            // 1 sources

                            if (ap.b(8200)) {
                                if (this.h > 0) {
                                    this.h = (short)(this.h - 1);
                                    break block0;
                                }
                                this.t = 0;
                                break block0;
                            }
                            if (!ap.b(16896)) ** GOTO lbl105
                            if (this.t == 0 && this.a.B > 0) {
                                this.t = 1;
                                break block0;
                            }
                            if (this.h < 3) {
                                this.h = (short)(this.h + 1);
                                break block0;
                            }
                            break block188;
lbl105:
                            // 1 sources

                            if (!ap.a(32800)) ** GOTO lbl116
                            this.d = (byte)(this.d + 1);
                            if (this.d != 1 && this.d < 10) {
                                return;
                            }
                            if (this.t == 1 && this.c > -this.a.B) {
                                this.c = (short)(this.c - 1);
                                v0 = this.h;
                                this.a[v0] = (short)(this.a[v0] + 1);
                                this.a[0] = true;
                                break block0;
                            }
                            break block188;
lbl116:
                            // 1 sources

                            if (!ap.a(65664)) ** GOTO lbl127
                            this.d = (byte)(this.d + 1);
                            if (this.d != 1 && this.d < 10) {
                                return;
                            }
                            if (this.t == 1 && this.c < this.a.B - 1 && this.a[this.h] > 0) {
                                this.c = (short)(this.c + 1);
                                v1 = this.h;
                                this.a[v1] = (short)(this.a[v1] - 1);
                                this.a[1] = true;
                                break block0;
                            }
                            break block188;
lbl127:
                            // 1 sources

                            if (!ap.b(131136)) ** GOTO lbl136
                            if (this.t == 0) {
                                ad.c(ad.g, ad.b);
                                break block0;
                            }
                            if (this.c != 0) {
                                af.d("\u786e\u5b9a\u8fd9\u6837\u52a0\u70b9\u5417\uff1f");
                                ad.d = 0;
                                break block0;
                            }
                            break block188;
lbl136:
                            // 1 sources

                            if (ap.b(524288)) {
                                if (this.c != 0) {
                                    af.d("\u662f\u5426\u653e\u5f03\u5df2\u4fee\u6539\u5c5e\u6027");
                                    ad.d = 1;
                                    break block0;
                                }
                                ad.b = 1;
                                break block0;
                            }
                            for (var1_1 = 0; var1_1 < this.a.length; ++var1_1) {
                                this.a[var1_1] = false;
                            }
                            this.d = 0;
                            break block0;
                        }
                        case 2: {
                            if (!this.n && !this.m) ** GOTO lbl155
                            if (ap.b(655424)) {
                                this.o();
                                this.n();
                                break block0;
                            }
                            break block188;
lbl155:
                            // 1 sources

                            if (!ad.d && !this.p) ** GOTO lbl230
                            ad.f();
                            if (ap.b(131136)) {
                                if (ad.d == 100) {
                                    f.b(ad.c, this.y, this.z);
                                    this.p = false;
                                } else if (ad.c == 0) {
                                    if (ad.d == 0) {
                                        var1_2 = r.c[1];
                                        if (r.a(this.a, 1, this.c)) {
                                            r.b[this.h] = var1_2;
                                            this.a = j.a((ac)this.a.c);
                                            this.b = j.a(this.a.a);
                                            this.a = new short[7];
                                        } else {
                                            this.a(this.c);
                                        }
                                    } else if (ad.d == 1) {
                                        var1_3 = r.c[0];
                                        if (r.a(this.a, 0, this.c)) {
                                            r.b[this.h] = var1_3;
                                            this.a = new short[7];
                                        } else {
                                            this.a(this.c);
                                        }
                                    } else if (ad.d == 2) {
                                        if (r.a(this.a, this.c)) {
                                            if (this.c.b == 11) {
                                                this.a(2);
                                            }
                                            r.c(this.h);
                                            for (var1_4 = 0; var1_4 < f.a.length; ++var1_4) {
                                                if (f.a[var1_4] != this.c) continue;
                                                f.a[var1_4] = null;
                                                break;
                                            }
                                            this.c = null;
                                        }
                                    } else if (ad.d == 50) {
                                        this.b(2, this.h - 2);
                                    } else {
                                        this.j = this.h;
                                    }
                                } else if (ad.c == 1) {
                                    if (ad.d == 0 || ad.d == 1 || ad.d == 2) {
                                        this.j = this.h;
                                    } else if (ad.d != 50) {
                                        if (ad.d == 3) {
                                            if (this.c.b == 11) {
                                                this.c(this.c);
                                                r.c(this.h);
                                                this.c = null;
                                            }
                                        } else {
                                            this.c(this.c);
                                            r.c(this.h);
                                            this.c = null;
                                        }
                                    }
                                } else if (ad.c == 2) {
                                    if (ad.d == 2) {
                                        this.b(1, this.h);
                                    } else if (ad.d == 0 || ad.d == 1) {
                                        this.b(this.c);
                                    }
                                } else if (ad.c == 3 && (ad.d == 2 || ad.d == 0 || ad.d == 1)) {
                                    this.c(this.c);
                                    r.c(this.h);
                                    this.c = null;
                                }
                                ad.a(null, 0);
                                break block0;
                            }
                            if (ap.b(524288)) {
                                ad.a(null, 0);
                                this.p = false;
                                break block0;
                            }
                            break block188;
lbl230:
                            // 1 sources

                            this.q();
                            break block0;
                        }
                        case 5: {
                            if (ad.d) {
                                ad.f();
                                if (ap.b(131136)) {
                                    if (ad.c == 0) {
                                        if (ad.d == 0) {
                                            t.a();
                                            if (af.a.a(this.h)) {
                                                this.a.a((int)this.h, 0, 0, "");
                                            }
                                        } else if (ad.d == 1) {
                                            if (f.b[this.h].equals("")) {
                                                f.f(this.h);
                                            } else {
                                                af.d("\u662f\u5426\u8986\u76d6\u5b58\u6863");
                                            }
                                        }
                                    }
                                    ad.a(null, 0);
                                    break block0;
                                }
                                if (ap.b(524288)) {
                                    ad.a(null, 0);
                                    break block0;
                                }
                            } else if (af.f) {
                                if (ap.b(262144) || ap.b(131136)) {
                                    ad.b("\u5b58\u6863\u4e2d...");
                                    this.s = true;
                                    af.a(false);
                                    break block0;
                                }
                                if (ap.b(524288)) {
                                    af.a(false);
                                    break block0;
                                }
                            } else {
                                if (this.t == 0 || this.t == 1) {
                                    if (ap.b(8200)) {
                                        this.h = (short)(this.h - 1);
                                        if (this.h < 0) {
                                            this.h = (short)(this.a[0].length - 1);
                                        }
                                    } else if (ap.b(16896)) {
                                        this.h = (short)(this.h + 1);
                                        if (this.h > this.a[0].length - 1) {
                                            this.h = 0;
                                        }
                                    }
                                } else if (this.t == 2) {
                                    if (ap.a(8200)) {
                                        if ((af.c = (byte)(af.c + 5)) > 100) {
                                            af.c = (byte)100;
                                        }
                                        af.b(af.c);
                                    } else if (ap.a(16896)) {
                                        if ((af.c = (byte)(af.c - 5)) < 0) {
                                            af.c = 0;
                                        }
                                        af.b(af.c);
                                    }
                                } else if (this.t == 3 && ap.b(262144)) {
                                    this.a(1);
                                }
                                if (ap.b(32800)) {
                                    this.t = (byte)(this.t - 1);
                                    if (this.t < 0) {
                                        this.t = (byte)(this.b.length - 1);
                                    }
                                    if (this.t == 0) {
                                        this.h = 0;
                                        break block0;
                                    }
                                } else if (ap.b(65664)) {
                                    this.t = (byte)(this.t + 1);
                                    if (this.t > this.b.length - 1) {
                                        this.t = 0;
                                    }
                                    if (this.t == 0) {
                                        this.h = 0;
                                        break block0;
                                    }
                                } else if (ap.b(131136)) {
                                    if (this.t == 0) {
                                        if (this.h == 2) {
                                            ad.b("\u6b64\u4e3a\u81ea\u52a8\u5b58\u6863");
                                            break block0;
                                        }
                                        if (ad.b) {
                                            var1_5 = new int[]{0, 1};
                                            ad.a(var1_5, 1);
                                            break block0;
                                        }
                                        ad.b("\u5f53\u524d\u4e0d\u53ef\u5b58\u6863");
                                        break block0;
                                    }
                                    if (this.t == 1) {
                                        if (f.b[this.h].equals("")) {
                                            ad.b("\u6ca1\u6709\u5b58\u6863");
                                            break block0;
                                        }
                                        var1_6 = new int[]{0, 1};
                                        ad.a(var1_6, 0);
                                        break block0;
                                    }
                                } else if (ap.b(524288)) {
                                    if (this.q == -1) {
                                        this.a(0);
                                        break block0;
                                    }
                                    ad.b = this.q;
                                    break block0;
                                }
                            }
                            break block188;
                        }
                        case 4: {
                            break block0;
                        }
                        case 6: {
                            if (!ad.d) ** GOTO lbl365
                            ad.f();
                            if (ap.b(131136)) {
                                if (ad.d == 0) {
                                    if (ad.c == 0) {
                                        r.a(this.c.e);
                                        r.c(this.h);
                                        for (var1_7 = 0; var1_7 < f.a.length; ++var1_7) {
                                            if (f.a[var1_7] != this.c) continue;
                                            f.a[var1_7] = null;
                                            break;
                                        }
                                        this.c = null;
                                    }
                                } else if (ad.d == 1 && ad.c == 0) {
                                    if (r.c >= this.c.a) {
                                        if (r.c(this.c)) {
                                            r.a(-this.c.a);
                                        } else {
                                            ad.b("\u7269\u54c1\u680f\u5df2\u6ee1");
                                        }
                                    } else {
                                        ad.b("\u91d1\u94b1\u4e0d\u591f");
                                        var1_8 = f.a(9);
                                        if (var1_8 != null && var1_8.a >= 12) {
                                            ad.c(ad.h, ad.b);
                                        }
                                    }
                                }
                                ad.a(null, 0);
                                break block0;
                            }
                            if (ap.b(524288)) {
                                ad.a(null, 0);
                                break block0;
                            }
                            break block188;
lbl365:
                            // 1 sources

                            this.q();
                            break block0;
                        }
                        case 8: {
                            if (!ad.d) ** GOTO lbl403
                            ad.f();
                            if (!ap.b(131136)) ** GOTO lbl399
                            if (ad.d != 0) ** GOTO lbl383
                            if (ad.c != 0) ** GOTO lbl397
                            if (!r.a(this.c)) ** GOTO lbl381
                            r.c(this.h);
                            f.a(this.c, false);
                            for (var1_9 = 0; var1_9 < f.a.length; ++var1_9) {
                                if (f.a[var1_9] != this.c) continue;
                                f.a[var1_9] = null;
                                ** GOTO lbl397
                            }
                            ** GOTO lbl397
lbl381:
                            // 1 sources

                            ad.b("\u4ed3\u5e93\u5df2\u6ee1");
                            ** GOTO lbl397
lbl383:
                            // 1 sources

                            if (ad.d == 1 && ad.c == 0) {
                                if (r.a()) {
                                    ad.b("\u80cc\u5305\u5df2\u6ee1");
                                } else {
                                    var1_10 = true;
                                    if (this.c.a == 4 && r.c + this.c.a > r.d) {
                                        ad.b("\u80cc\u5305\u91d1\u94b1\u5df2\u8fbe\u4e0a\u9650");
                                        var1_10 = false;
                                    }
                                    if (var1_10) {
                                        if (r.b(this.c)) {
                                            f.a(this.c, true);
                                            r.b(this.e);
                                        } else {
                                            ad.b("\u80cc\u5305\u5df2\u6ee1");
                                        }
                                    }
                                }
                            }
lbl397:
                            // 11 sources

                            ad.a(null, 0);
                            break block0;
lbl399:
                            // 1 sources

                            if (ap.b(524288)) {
                                ad.a(null, 0);
                                break block0;
                            }
                            break block188;
lbl403:
                            // 1 sources

                            this.q();
                            break block0;
                        }
                        case 9: {
                            if (ap.b(8200)) {
                                if (ad.o == -1) {
                                    if ((ad.I = (byte)(ad.I - 1)) < 0) {
                                        ad.I = (byte)(this.a.size() - 1);
                                        break block0;
                                    }
                                } else if (this.a != null && (ad.c = (byte)(ad.c - 1)) < 0) {
                                    ad.c = (byte)(this.a.length - 1);
                                    break block0;
                                }
                            } else if (ap.b(16896)) {
                                if (ad.o == -1) {
                                    if ((ad.I = (byte)(ad.I + 1)) > this.a.size() - 1) {
                                        ad.I = 0;
                                        break block0;
                                    }
                                } else if (this.a != null && (ad.c = (byte)(ad.c + 1)) > this.a.length - 1) {
                                    ad.c = 0;
                                    break block0;
                                }
                            } else if (ap.b(131136)) {
                                if (ad.o == -1) {
                                    ad.n = ad.a[ad.I];
                                    ad.a("main");
                                    break block0;
                                }
                            } else {
                                if (ap.b(524288)) {
                                    this.p();
                                    break block0;
                                }
                                if (ap.b(262144) && ad.o != -1) {
                                    ad.a("send");
                                    break block0;
                                }
                            }
                            break block188;
                        }
                        case 10: {
                            if (!ap.b(8200)) ** GOTO lbl445
                            if (this.t == 0 && (ad.I = (byte)(ad.I - 1)) < 0) {
                                ad.I = (byte)(this.a.size() - 1);
                                break block0;
                            }
                            break block188;
lbl445:
                            // 1 sources

                            if (!ap.b(16896)) ** GOTO lbl450
                            if (this.t == 0 && (ad.I = (byte)(ad.I + 1)) > this.a.size() - 1) {
                                ad.I = 0;
                                break block0;
                            }
                            break block188;
lbl450:
                            // 1 sources

                            if (!ap.b(131136)) ** GOTO lbl523
                            if (this.t == 0) {
                                this.a = (k)this.b.elementAt(ad.I);
                                t.a = "";
                                if (this.a.a) {
                                    this.e = this.a.d;
                                } else {
                                    var1_11 = new StringBuffer(this.a.c);
                                    System.out.println(this.a.c);
                                    var2_12 = var1_11.length();
                                    for (var3_13 = var2_12 - 1; var3_13 >= 0; --var3_13) {
                                        if (var1_11.charAt(var3_13) == '#') {
                                            var1_11.deleteCharAt(var3_13);
                                            if (var3_13 + 1 < var2_12) {
                                                var4_14 = Integer.parseInt("" + var1_11.charAt(var3_13));
                                                var1_11.deleteCharAt(var3_13);
                                                var5_15 = Integer.parseInt("" + var1_11.charAt(var3_13) + var1_11.charAt(var3_13 + 1));
                                                var1_11.delete(var3_13, var3_13 + var4_14 * 2);
                                                var6_16 = 0;
                                                for (var7_17 = 0; var7_17 < this.a.b; ++var7_17) {
                                                    if (this.a.a[var7_17][0] != var5_15) continue;
                                                    var1_11.insert(var3_13, "" + this.a.a[var7_17]);
                                                    var6_16 = this.a.a[var7_17] / 10 > 0 ? 3 : 2;
                                                    break;
                                                }
                                                var7_17 = Integer.parseInt("" + var1_11.charAt(var3_13 + var6_16) + var1_11.charAt(var3_13 + var6_16 + 1));
                                                var1_11.delete(var3_13 + var6_16, var3_13 + var6_16 + 2);
                                                var1_11.insert(var3_13 + var6_16, var7_17);
                                            }
                                        }
                                        if (var1_11.charAt(var3_13) == '@') {
                                            var1_11.deleteCharAt(var3_13);
                                            if (var3_13 + 1 < var2_12) {
                                                var4_14 = Integer.parseInt("" + var1_11.charAt(var3_13) + var1_11.charAt(var3_13 + 1));
                                                var5_15 = 0;
                                                for (var6_16 = 0; var6_16 < this.a.c; ++var6_16) {
                                                    if (this.a.e[var6_16] != var4_14) continue;
                                                    var1_11.delete(var3_13, var3_13 + 2);
                                                    var1_11.insert(var3_13, "" + this.a.c[var6_16]);
                                                    var5_15 = this.a.c[var6_16] / 10 > 0 ? 3 : 2;
                                                    break;
                                                }
                                                var6_16 = Integer.parseInt("" + var1_11.charAt(var3_13 + var5_15) + var1_11.charAt(var3_13 + var5_15 + 1));
                                                var1_11.delete(var3_13 + var5_15, var3_13 + var5_15 + 2);
                                                var1_11.insert(var3_13 + var5_15, var6_16);
                                            }
                                        }
                                        if (var1_11.charAt(var3_13) != '*') continue;
                                        var1_11.deleteCharAt(var3_13);
                                        if (var3_13 + 1 >= var2_12) continue;
                                        for (var4_14 = 0; var4_14 < this.a.b; ++var4_14) {
                                            if (this.a.a[var4_14][0] != 0) continue;
                                            var1_11.delete(var3_13, var3_13 + 1);
                                            var1_11.insert(var3_13, "" + this.a.a[var4_14]);
                                            break;
                                        }
                                        var4_14 = Integer.parseInt("" + var1_11.charAt(var3_13 + 2) + var1_11.charAt(var3_13 + 3));
                                        var1_11.delete(var3_13 + 2, var3_13 + 4);
                                        var1_11.insert(var3_13 + 2, var4_14);
                                    }
                                    this.e = var1_11.toString();
                                }
                                this.t = 1;
                                break block0;
                            }
                            break block188;
lbl523:
                            // 1 sources

                            if (ap.b(524290)) {
                                if (this.t == 0 || this.a.size() == 0) {
                                    if (this.q == -1) {
                                        this.a(0);
                                        break block0;
                                    }
                                    ad.b = this.q;
                                    this.t = (byte)2;
                                    break block0;
                                }
                                this.t = 0;
                            } else {
                                ** GOTO lbl532
                            }
                        }
                    }
                }
            }
        }
    }

    private void c(r r2) {
        int n2;
        int n3 = f.a[this.a.j][0];
        int n4 = f.a[this.a.j][1];
        if (!f.b(n3, n4)) {
            for (n2 = 0; !(n2 >= 3 || n2 != this.a.j && f.b(n3 = f.a[n2][0] + t.a(-5, 5), n4 = f.a[n2][1] + t.a(-5, 5))); ++n2) {
            }
        }
        r2.c(n3, n4);
        r2.t = (short)n3;
        r2.u = (short)n4;
        f.a(r2);
        f.a(r2, false);
        for (n2 = 0; n2 < f.a.length; ++n2) {
            if (f.a[n2] != this.c) continue;
            f.a[n2] = null;
            break;
        }
    }

    private void p() {
        if (o == -1) {
            if (this.g) {
                b = 1;
                this.g = false;
            } else {
                if (b != null) {
                    b.a(true);
                    b = null;
                }
                this.a(9);
            }
        } else if (p == 9) {
            o = (byte)-1;
        } else if (p == -1) {
            if (b != null) {
                b.a(true);
                b = null;
            }
            this.a(9);
        } else {
            b = p;
        }
    }

    public static void f() {
        if (ap.b(8200)) {
            if ((c = (byte)(c - 1)) < 0) {
                c = (byte)(a.length - 1);
            }
        } else if (ap.b(16896) && (c = (byte)(c + 1)) >= a.length) {
            c = 0;
        }
    }

    private void q() {
        if (ap.a(8200)) {
            if (!h) {
                return;
            }
            this.d = (byte)(this.d + 1);
            if (this.d != 1 && this.d < 10) {
                return;
            }
            if (this.t == 2) {
                if (this.h < this.v) {
                    if (b == 2) {
                        if (this.j == -1 && this.k == -1) {
                            this.t = 0;
                            this.h = 0;
                        }
                    } else if (b == 6) {
                        this.t = (byte)3;
                    } else if (b == 8) {
                        this.t = (byte)4;
                        this.w = (byte)3;
                    }
                } else {
                    this.h = (short)(this.h - this.v);
                    if (this.h < this.u * this.v) {
                        this.u = (byte)(this.u - 1);
                        this.E = (byte)-10;
                    } else {
                        this.D = (byte)10;
                    }
                }
                this.a = new short[7];
            } else if (this.t == 0) {
                if (this.h == 2) {
                    this.h = 1;
                } else if (this.h == 3) {
                    this.h = (short)4;
                }
                this.a = null;
            } else if (this.t == 3) {
                if (this.e >= 7) {
                    this.e = (short)(this.e - 7);
                }
                this.a = new short[7];
            } else if (this.t == 4 && this.e >= this.v) {
                this.e = (short)(this.e - this.v);
                if (this.e < this.e * this.v) {
                    this.e = (byte)(this.e - 1);
                    this.f = (byte)-10;
                } else {
                    this.D = (byte)10;
                }
            }
        } else if (ap.a(16896)) {
            if (!h) {
                return;
            }
            this.d = (byte)(this.d + 1);
            if (this.d != 1 && this.d < 10) {
                return;
            }
            if (this.t == 0) {
                if (this.h == 1) {
                    this.h = (short)2;
                } else if (this.h == 4) {
                    this.h = (short)3;
                } else if (this.l == -1) {
                    this.t = (byte)2;
                    this.h = 0;
                }
                this.a = null;
            } else if (this.t == 2) {
                this.h = (short)(this.h + this.v);
                if (this.h > r.m - 1) {
                    this.h = (short)(this.h % this.v + 1);
                    if (this.h > this.v - 1) {
                        this.h = (short)(r.m - 1);
                    } else {
                        this.u = 0;
                    }
                } else if (this.h >= (this.w + this.u) * this.v) {
                    this.u = (byte)(this.u + 1);
                    this.E = (byte)10;
                } else {
                    this.D = (byte)-10;
                }
                this.a = new short[7];
            } else if (this.t == 3) {
                this.e = (short)(this.e + 7);
                if (this.e > 13) {
                    this.e = 0;
                    this.t = (byte)2;
                }
                this.a = new short[7];
            } else if (this.t == 4) {
                this.e = (short)(this.e + this.v);
                if (this.e > r.n - 1) {
                    this.t = (byte)2;
                    this.w = (byte)2;
                    this.e = (short)(this.e - this.v);
                } else if (this.e >= (this.w + this.e) * this.v) {
                    this.e = (byte)(this.e + 1);
                    this.f = (byte)10;
                } else {
                    this.D = (byte)-10;
                }
            }
        } else if (ap.a(32800)) {
            if (!h) {
                return;
            }
            this.d = (byte)(this.d + 1);
            if (this.d != 1 && this.d < 10) {
                return;
            }
            if (this.t == 0) {
                if (this.l == -1) {
                    this.h = (short)(this.h - 1);
                    if (this.h < 0) {
                        this.h = 0;
                    } else if (this.h == 3) {
                        this.h = 1;
                    }
                }
                this.a = null;
            } else if (this.t == 2) {
                this.h = (short)(this.h - 1);
                if (this.h < 0) {
                    this.h = 0;
                } else if (this.h < this.u * this.v && this.h % this.v == this.v - 1) {
                    this.u = (byte)(this.u - 1);
                    this.E = (byte)-10;
                } else {
                    this.C = (byte)10;
                }
                this.a = new short[7];
            } else if (this.t == 3) {
                this.e = (short)(this.e - 1);
                if (this.e < 0) {
                    this.e = 0;
                }
                this.a = new short[7];
            } else if (this.t == 4) {
                this.e = (short)(this.e - 1);
                if (this.e < 0) {
                    this.e = 0;
                } else if (this.e < this.e * this.v && this.e % this.v == this.v - 1) {
                    this.e = (byte)(this.e - 1);
                    this.f = (byte)-10;
                } else {
                    this.C = (byte)10;
                }
            }
        } else if (ap.a(65664)) {
            if (!h) {
                return;
            }
            this.d = (byte)(this.d + 1);
            if (this.d != 1 && this.d < 10) {
                return;
            }
            if (this.t == 0) {
                if (this.l == -1) {
                    this.h = (short)(this.h + 1);
                    if (this.h > 4) {
                        this.h = (short)4;
                    } else if (this.h == 2) {
                        this.h = (short)4;
                    }
                }
                this.a = null;
            } else if (this.t == 2) {
                this.h = (short)(this.h + 1);
                if (this.h > r.m - 1) {
                    this.h = (short)(r.m - 1);
                } else if (this.h >= (this.w + this.u) * this.v && this.h % this.v == 0) {
                    this.u = (byte)(this.u + 1);
                    this.E = (byte)10;
                } else {
                    this.C = (byte)-10;
                }
                this.a = new short[7];
            } else if (this.t == 3) {
                this.e = (short)(this.e + 1);
                if (this.e > 13) {
                    this.e = (short)13;
                }
                this.a = new short[7];
            } else if (this.t == 4) {
                this.e = (short)(this.e + 1);
                if (this.e > r.n - 1) {
                    this.e = (short)(r.n - 1);
                } else if (this.e >= (this.w + this.e) * this.v && this.e % this.v == 0) {
                    this.e = (byte)(this.e + 1);
                    this.f = (byte)10;
                } else {
                    this.C = (byte)-10;
                }
            }
        } else if (ap.b(393280)) {
            if (this.t == 0) {
                if (this.l == -1) {
                    if (this.h < 2) {
                        this.k = this.h;
                        this.t = (byte)2;
                        this.h = 0;
                        this.m = this.k == 0 ? (short)1 : 0;
                    } else if (this.h < 4) {
                        if (this.a.b[this.h - 2] != 0) {
                            int[] nArray = new int[]{5, 1};
                            ad.a(nArray, 50);
                        }
                    } else {
                        ad.c(j, b);
                    }
                } else if (!this.q) {
                    r r2 = r.c[this.h];
                    if (r.a(this.a, (int)this.h, this.c)) {
                        r.b[this.l] = r2;
                        this.l = (short)-1;
                        this.b = j.a(this.a.a);
                        this.a = new short[7];
                    } else {
                        this.a(this.c);
                    }
                }
            } else if (this.t == 2) {
                if (b == 6) {
                    if (this.c != null && (this.c.a == 2 || this.c.a == 0 || this.c.a == 1)) {
                        int[] nArray = new int[]{7, 1};
                        ad.a(nArray, 0);
                    }
                } else if (b == 8) {
                    if (this.c != null && (this.c.a == 2 || this.c.a == 0 || this.c.a == 1 || this.c.a == 4 || this.c.a == 3)) {
                        int[] nArray = new int[]{8, 1};
                        ad.a(nArray, 0);
                    }
                } else if (this.j == -1) {
                    if (this.k != -1) {
                        if (this.r) {
                            return;
                        }
                        if (this.c == null || this.c.a != this.m) {
                            return;
                        }
                        this.a = new short[7];
                        r r3 = r.c[this.k];
                        if (r.a(this.a, (int)this.k, this.c)) {
                            r.b[this.h] = r3;
                            this.h = this.k;
                            this.k = (short)-1;
                            this.t = 0;
                            this.b = j.a(this.a.a);
                            this.a = new short[7];
                        } else {
                            this.a(this.c);
                        }
                    } else if (this.c != null) {
                        if (this.c.a == 2) {
                            if (this.c.b == 13) {
                                int[] nArray = new int[]{2, 10, 1};
                                ad.a(nArray, this.c.b);
                            } else {
                                int[] nArray = new int[]{4, 2, 5, 10, 1};
                                ad.a(nArray, 2);
                            }
                        } else if (this.c.a == 0 || this.c.a == 1) {
                            int[] nArray = new int[]{3, 2, 14, 10, 1};
                            ad.a(nArray, this.c.a);
                        } else if (this.c.a == 5) {
                            ad.c(i, b);
                        } else if (this.c.a == 6) {
                            this.l();
                            this.q = (byte)2;
                        } else if (this.c.a == 3) {
                            if (this.c.b == 12) {
                                int[] nArray = new int[]{2, 1};
                                ad.a(nArray, this.c.a);
                            } else {
                                int[] nArray = new int[]{2, 10, 1};
                                ad.a(nArray, this.c.a);
                            }
                        } else {
                            int[] nArray = new int[]{2, 10, 1};
                            ad.a(nArray, this.c.a);
                        }
                    }
                } else {
                    r.b(this.h, this.j);
                    this.j = (short)-1;
                }
            } else if (this.t == 3) {
                if (this.c != null && this.c.e != 0) {
                    this.k = false;
                    this.a = null;
                    if (this.c.a / 10 == 1) {
                        if (r.a()) {
                            ad.b("\u7269\u54c1\u680f\u5df2\u6ee1");
                        } else {
                            ad.c(j, b);
                            this.a = this.c;
                            this.k = true;
                        }
                    } else {
                        int[] nArray = new int[]{6, 1};
                        ad.a(nArray, 1);
                    }
                }
            } else if (this.t == 4 && this.c != null) {
                int[] nArray = new int[]{9, 1};
                ad.a(nArray, 1);
            }
        } else if (ap.b(524288)) {
            if (!h) {
                return;
            }
            if (b == 6) {
                this.a(6);
            } else if (b == 8) {
                this.a(8);
            } else if (this.j == -1) {
                if (this.k == -1 && this.l == -1) {
                    b = 1;
                } else if (this.k != -1) {
                    this.h = this.k;
                    this.k = (short)-1;
                    this.t = 0;
                    this.a = new short[7];
                } else if (this.l != -1) {
                    this.h = this.l;
                    this.l = (short)-1;
                    this.t = (byte)2;
                }
            } else {
                this.h = this.j;
                this.j = (short)-1;
            }
        } else {
            this.d = 0;
        }
    }

    public void g() {
        this.j = (short)-1;
        this.k = (short)-1;
        this.l = (short)-1;
        f = false;
        c = null;
        this.c = null;
        ad.b(null);
        this.a = null;
        e = false;
        this.a = null;
        this.b = null;
        this.b = null;
        this.c = null;
        this.a = null;
        this.g = false;
        this.c = null;
        this.b.removeAllElements();
        b = 1;
        c = null;
    }

    public void a(int n2) {
        a = (byte)n2;
        b = (byte)20;
        i = true;
    }

    public void d() {
        if (a) {
            return;
        }
        switch (b) {
            case 9: {
                if (!this.l || this.r == -1) break;
                if (this.r == 1) {
                    c.b(true);
                } else {
                    c.b(false);
                }
                c.a(true);
                this.l = false;
                this.a = null;
            }
        }
    }

    public void b(Graphics graphics) {
        this.A = 1;
    }

    public void c(Graphics graphics) {
        if (a) {
            return;
        }
        this.H = f ? (byte)(this.H + 1) : (byte)0;
        switch (b) {
            case 1: {
                int n2 = N / 2;
                int n3 = O / 2 + 50;
                this.d.a();
                this.d.a(n2, n3, 2000);
                this.c.a();
                this.c.a(n2, n3, 2000);
                break;
            }
            case 3: {
                this.n(graphics);
                break;
            }
            case 2: {
                this.m(graphics);
                break;
            }
            case 5: {
                this.l(graphics);
                break;
            }
            case 4: {
                this.k(graphics);
                break;
            }
            case 6: {
                this.h(graphics);
                break;
            }
            case 7: {
                this.e.c(graphics, a + 2, b + 30, 173, 138);
                this.c.c(graphics, a + 10, b + 40, 153, 86);
                break;
            }
            case 8: {
                this.j(graphics);
                break;
            }
            case 9: {
                this.p(graphics);
                break;
            }
            case 10: {
                this.o(graphics);
                break;
            }
        }
        if (e) {
            h.c(graphics, a, b + g / 2 - 24, f, af.a + 10);
            j.a(d, a + f / 2, b + g / 2 - 20, 17, 0xFFFFFF, 2000);
        }
        if (b == 20) {
            a = true;
            this.a.a((int)this.h, a, 0, "");
        }
    }

    private void h(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        ad.e(graphics);
        int n6 = 13;
        int n7 = 94;
        this.e.c(graphics, a + 10, b + n6, 157, 73);
        this.c.c(graphics, a + 15, b + n6 + 5, 146, 47);
        this.e.c(graphics, a + 10, b + n7, 157, 104);
        this.c.c(graphics, a + 18, b + n7 + 5, 140, 46);
        j.a(190, this.b[0], this.c[0], 0, 0, 35, 17, 20);
        j.a(190, this.b[3], this.c[3], 0, 17, 35, 17, 20);
        for (n5 = 1; n5 < 3; ++n5) {
            j.a(192, (int)this.b[n5], (int)this.c[n5], 20);
            j.a(206, this.b[n5], this.c[n5] - 5, 0, 13 * (n5 + 9), 25, 13, 20);
        }
        for (n5 = 4; n5 < this.b.length; ++n5) {
            j.a(192, (int)this.b[n5], (int)this.c[n5], 20);
            j.a(206, this.b[n5], this.c[n5] - 5, 0, 13 * (n5 - 4), 25, 13, 20);
        }
        j.a(167, a + 146, b + n7 + 15, 0, 30, 12, 37, 20);
        j.a(167, a + 146, b + n7 + 5, 0, 0, 12, 28, 20);
        n5 = r.m / this.v;
        int n8 = 6500 / n5 / 500;
        int n9 = 28 * (this.h / this.v) / n5;
        j.a(166, a + 149, b + n9 + n7 + 15, 0, 0, 6, n8, 20);
        j.a(166, a + 149, b + n9 + n7 + 15 + n8, 0, 24 - n8, 6, n8, 20);
        for (n4 = 0; n4 < 6; n4 += 2) {
            j.a(196, (int)this.a[0][n4], (int)this.b[0][n4], 20);
        }
        for (n4 = 6; n4 < 14; n4 += 7) {
            j.a(196, this.a[0][n4], this.b[0][n4], 0, 0, 20, 20, 20);
        }
        for (n4 = 7; n4 < 13; n4 += 2) {
            j.a(196, (int)this.a[0][n4], (int)this.b[0][n4], 20);
        }
        for (n4 = 0; n4 < this.a.length; ++n4) {
            if (this.t == 3 && this.e == n4) {
                this.c = this.a[n4];
                if (this.H % 3 == 0) {
                    j.a(197, this.a[0][n4] - 2 + this.C, this.b[0][n4] - 2 + this.D, 20);
                }
                this.d(this.c);
            }
            if (this.a[n4] == null) continue;
            this.a[n4].b(this.a[0][n4] + 10, this.b[0][n4] + 18, 2000);
        }
        t.a(this.a[0] < 0 ? 2 : (this.a[0] == 0 ? 0 : 1), "" + (this.a.k + this.a[0]), this.b[4] + 58, this.c[4] - 1, 2000);
        t.a(this.a[1] < 0 ? 2 : (this.a[1] == 0 ? 0 : 1), "" + (this.a.v + this.a[1]), this.b[5] + 58, this.c[5] - 1, 2000);
        t.a(this.a[2] < 0 ? 2 : (this.a[2] == 0 ? 0 : 1), "" + (this.a.n + this.a[2]), this.b[6] + 58, this.c[6] - 1, 2000);
        t.a(this.a[3] < 0 ? 2 : (this.a[3] == 0 ? 0 : 1), "" + (this.a.l + this.a[3]), this.b[7] + 58, this.c[7] - 1, 2000);
        t.a(this.a[4] < 0 ? 2 : (this.a[4] == 0 ? 0 : 1), "" + (this.a.z + this.a[4]), this.b[8] + 58, this.c[8] - 1, 2000);
        t.a(this.a[5] < 0 ? 2 : (this.a[5] == 0 ? 0 : 1), "" + (this.a.A + this.a[5]), this.b[9] + 58, this.c[9] - 1, 2000);
        if (this.E != 0) {
            for (n4 = 12; n4 < 18; n4 += 2) {
                n3 = 25 + n4 % this.v * 19 + a;
                n2 = 93 + n4 / this.v * 19 + b;
                j.a(196, n3, n2, 0, 0, 40, 10, 20);
            }
        }
        for (n4 = 0; n4 < this.a[1].length; ++n4) {
            if (n4 < r.m) {
                if (n4 % 2 != 0) continue;
                j.a(196, (int)this.a[1][n4], this.b[1][n4] + (n4 / this.v == 0 ? 0 : -Math.abs(this.E)), 20);
                continue;
            }
            j.a(195, (int)this.a[1][n4], (int)this.b[1][n4], 20);
        }
        n4 = Math.min(r.m, this.v * 2 + this.v * this.u);
        for (n3 = this.v * this.u; n3 < n4; ++n3) {
            if (this.t == 2 && this.h == n3) {
                this.c = r.b[n3];
                if (this.H % 3 == 0) {
                    j.a(197, this.a[1][n3 - this.v * this.u] - 2 + this.C, this.b[1][n3 - this.v * this.u] - 2 + this.D, 20);
                }
            }
            if (r.b[n3] == null) continue;
            n2 = 0;
            if (this.c == r.b[n3]) {
                if (this.c.a == 5 && n3 == 0) {
                    r.b[n3].e(r.b[n3].b + 1);
                }
                n2 = -1;
            } else if (n3 == 0) {
                r.b[n3].e(r.b[n3].b);
            }
            r.b[n3].b(this.a[1][n3 - this.v * this.u] + 10, this.b[1][n3 - this.v * this.u] + 18 + this.E + n2, 2000);
        }
        if (this.c != null) {
            t.a(0, this.t == 3 ? "" + this.c.a : "" + this.c.e, this.b[1] + 58, this.c[1] - 1, 2000);
        }
        t.a(0, "" + r.c, this.b[2] + 58, this.c[2] - 1, 2000);
        if (this.C != 0) {
            this.C = 0;
        }
        if (this.D != 0) {
            this.D = 0;
        }
        if (this.E != 0) {
            this.E = 0;
        }
        this.i(graphics);
        ad.a(graphics);
    }

    private void d(r r2) {
        if (this.c != null) {
            if (this.a[6] == 0) {
                if (this.c.a == 0) {
                    if (r.c[1] != null) {
                        this.a[1] = (short)(this.a[1] - r.c[1].a[0]);
                        this.a[2] = (short)(this.a[2] - r.c[1].f);
                    }
                } else if (this.c.a == 1 && r.c[0] != null) {
                    this.a[4] = (short)(this.a[4] - r.c[0].i);
                    this.a[5] = (short)(this.a[5] - r.c[0].h);
                }
                this.a[1] = (short)(this.a[1] + this.c.a[0]);
                this.a[2] = (short)(this.a[2] + this.c.f);
                this.a[4] = (short)(this.a[4] + this.c.i);
                this.a[5] = (short)(this.a[5] + this.c.h);
                this.a[6] = 1;
            }
        } else if (this.a[6] != 0) {
            this.a[6] = 0;
            this.a[0] = 0;
            this.a[3] = 0;
            this.a[1] = 0;
            this.a[4] = 0;
            this.a[5] = 0;
        }
    }

    private void i(Graphics graphics) {
        if (this.c != null) {
            this.b = this.c.a();
            this.a = null;
        } else {
            this.b = this.a;
        }
        int n2 = 36;
        int n3 = b + g;
        int n4 = 104;
        int n5 = 25;
        j.a(188, a + 18, n3, 20);
        j.a(189, a + 140, n3, 20);
        this.f.c(graphics, a + n2, n3, n4, n5);
        if (this.b != null) {
            if (!this.b.equals(this.c)) {
                this.i = 0;
                this.o = false;
                this.c = this.b;
                this.x = af.a.stringWidth(this.b) >= n4 - 9 ? (byte)10 : (byte)-1;
            }
            if (this.x >= 0) {
                if (this.x == 0) {
                    this.i = (short)(this.i + (this.o ? 1 : -1));
                    this.x = 0;
                } else {
                    this.x = (byte)(this.x - 1);
                }
                if (this.i < 95 - af.a.stringWidth(this.b) - 1) {
                    if (!this.o) {
                        this.o = true;
                        this.x = (byte)10;
                    }
                } else if (this.i > 0 && this.o) {
                    this.o = false;
                    this.x = (byte)10;
                }
            }
            j.a(this.b, a + n2 + 4 + this.i, n3 + 4, a + n2 + 4, n3 + 4, n4 - 9, n5, 20, 0xFFFFFF, 2000);
        }
    }

    public void h() {
        int n2;
        this.h = 0;
        this.e = 0;
        this.t = (byte)2;
        b = (byte)8;
        this.u = 0;
        this.e = 0;
        this.w = (byte)2;
        this.a = new short[7];
        this.a = new short[2][];
        this.b = new short[2][];
        this.a[0] = new short[18];
        this.b[0] = new short[18];
        for (n2 = 0; n2 < this.a[0].length; ++n2) {
            this.a[0][n2] = (short)(25 + n2 % 6 * 19 + a);
            this.b[0][n2] = (short)(22 + n2 / 6 * 19 + b);
        }
        this.a[1] = new short[12];
        this.b[1] = new short[12];
        for (n2 = 0; n2 < this.a[1].length; ++n2) {
            this.a[1][n2] = (short)(25 + n2 % 6 * 19 + a);
            this.b[1][n2] = (short)(103 + n2 / 6 * 19 + b);
        }
        this.b = new short[]{7, 7, 19, 19, 19, 93, 93, 93};
        this.c = new short[]{6, 87, 153, 169, 185, 153, 169, 185};
        n2 = 0;
        while (n2 < this.b.length) {
            int n3 = n2;
            this.b[n3] = (short)(this.b[n3] + a);
            int n4 = n2++;
            this.c[n4] = (short)(this.c[n4] + b);
        }
        j.a(192);
        j.a(206);
        j.a(166);
        j.a(167);
        j.a(190);
        j.a(196);
        j.a(197);
    }

    private void j(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        ad.e(graphics);
        int n7 = 13;
        int n8 = 94;
        this.e.c(graphics, a + 10, b + 13, 157, 73);
        this.e.c(graphics, a + 10, b + 94, 157, 104);
        this.c.c(graphics, a + 18, b + 18, 140, 66);
        this.c.c(graphics, a + 18, b + 99, 140, 46);
        j.a(190, this.b[0], this.c[0], 0, 34, 35, 17, 20);
        j.a(190, this.b[1], this.c[1], 0, 17, 35, 17, 20);
        for (n6 = 2; n6 < this.b.length; ++n6) {
            j.a(192, (int)this.b[n6], (int)this.c[n6], 20);
            j.a(206, this.b[n6] + 3, this.c[n6] - 5, 0, 13 * (n6 - 2), 25, 13, 20);
        }
        n6 = 109;
        j.a(167, a + 146, b + n6, 0, 30, 12, 37, 20);
        j.a(167, a + 146, b + n6 - 10, 0, 0, 12, 28, 20);
        int n9 = r.m / this.v;
        int n10 = 6500 / n9 / 500;
        int n11 = 28 * (this.h / this.v) / n9;
        j.a(166, a + 149, b + n11 + n6, 0, 0, 6, n10, 20);
        j.a(166, a + 149, b + n11 + n6 + n10, 0, 24 - n10, 6, n10, 20);
        int n12 = 18;
        j.a(167, a + 146, b + n12, 20);
        n9 = r.n / this.v;
        n10 = 11500 / n9 / 500;
        n11 = 48 * (this.e / this.v) / n9;
        j.a(166, a + 149, b + n11 + n12 + 10, 0, 0, 6, n10, 20);
        j.a(166, a + 149, b + n11 + n12 + 10 + n10, 0, 24 - n10, 6, n10, 20);
        if (this.f != 0) {
            for (n5 = 18; n5 < 24; n5 += 2) {
                n4 = 25 + n5 % this.v * 19 + a;
                n3 = 12 + n5 / this.v * 19 + b;
                j.a(196, n4, n3, 0, 0, 40, 10, 20);
            }
        }
        for (n5 = 0; n5 < this.a[0].length; ++n5) {
            if (n5 < r.n) {
                if (n5 % 2 != 0) continue;
                j.a(196, (int)this.a[0][n5], this.b[0][n5] + (n5 / this.v == 0 ? 0 : -Math.abs(this.f)), 20);
                continue;
            }
            j.a(195, (int)this.a[0][n5], (int)this.b[0][n5], 20);
        }
        n5 = this.v * this.e;
        n4 = this.v * 3 + this.v * this.e;
        for (n3 = n5; n3 < n4 && n3 < r.n; ++n3) {
            if (this.t == 4 && this.e == n3) {
                this.c = r.a[n3];
                if (this.H % 3 == 0) {
                    j.a(197, this.a[0][n3 - n5] - 2 + this.C, this.b[0][n3 - n5] - 2 + this.D, 20);
                }
            }
            if (r.a[n3] == null) continue;
            r.a[n3].b(this.a[0][n3 - n5] + 10, this.b[0][n3 - n5] + 18, 2000);
        }
        t.a(this.a[0] < 0 ? 2 : (this.a[0] == 0 ? 0 : 1), "" + (this.a.k + this.a[0]), this.b[2] + 58, this.c[2] - 1, 2000);
        t.a(this.a[1] < 0 ? 2 : (this.a[1] == 0 ? 0 : 1), "" + (this.a.v + this.a[1]), this.b[3] + 58, this.c[3] - 1, 2000);
        t.a(this.a[2] < 0 ? 2 : (this.a[2] == 0 ? 0 : 1), "" + (this.a.n + this.a[2]), this.b[4] + 58, this.c[4] - 1, 2000);
        t.a(this.a[3] < 0 ? 2 : (this.a[3] == 0 ? 0 : 1), "" + (this.a.l + this.a[3]), this.b[5] + 58, this.c[5] - 1, 2000);
        t.a(this.a[4] < 0 ? 2 : (this.a[4] == 0 ? 0 : 1), "" + (this.a.z + this.a[4]), this.b[6] + 58, this.c[6] - 1, 2000);
        t.a(this.a[5] < 0 ? 2 : (this.a[5] == 0 ? 0 : 1), "" + (this.a.A + this.a[5]), this.b[7] + 58, this.c[7] - 1, 2000);
        if (this.E != 0) {
            for (n3 = 12; n3 < 18; n3 += 2) {
                n2 = 25 + n3 % this.v * 19 + a;
                int n13 = 93 + n3 / this.v * 19 + b;
                j.a(196, n2, n13, 0, 0, 40, 10, 20);
            }
        }
        for (n3 = 0; n3 < this.a[1].length; ++n3) {
            if (n3 < r.m) {
                if (n3 % 2 != 0) continue;
                j.a(196, (int)this.a[1][n3], this.b[1][n3] + (n3 / this.v == 0 ? 0 : -Math.abs(this.E)), 20);
                continue;
            }
            j.a(195, (int)this.a[1][n3], (int)this.b[1][n3], 20);
        }
        n5 = this.v * this.u;
        n4 = this.v * 2 + this.v * this.u;
        for (n3 = n5; n3 < n4 && n3 < r.m; ++n3) {
            if (this.t == 2 && this.h == n3) {
                this.c = r.b[n3];
                if (this.H % 3 == 0) {
                    j.a(197, this.a[1][n3 - n5] - 2 + this.C, this.b[1][n3 - n5] - 2 + this.D, 20);
                }
            }
            if (r.b[n3] == null) continue;
            n2 = 0;
            if (this.c == r.b[n3]) {
                if (this.c.a == 5 && n3 == 0) {
                    r.b[n3].e(r.b[n3].b + 1);
                }
                n2 = -1;
            } else if (n3 == 0) {
                r.b[n3].e(r.b[n3].b);
            }
            r.b[n3].b(this.a[1][n3 - n5] + 10, this.b[1][n3 - n5] + 18 + this.E + n2, 2000);
        }
        if (this.C != 0) {
            this.C = 0;
        }
        if (this.D != 0) {
            this.D = 0;
        }
        if (this.E != 0) {
            this.E = 0;
        }
        if (this.f != 0) {
            this.f = 0;
        }
        this.i(graphics);
        ad.a(graphics);
    }

    private void k(Graphics graphics) {
        ad.e(graphics);
        for (int i2 = 0; i2 < this.a[0].length; ++i2) {
            if (this.h == i2) {
                this.b.c(graphics, this.a[0][i2] - 2, this.b[0][i2], 159, 59);
            } else {
                this.e.c(graphics, this.a[0][i2], this.b[0][i2], 154, 59);
            }
            t.a(f.b[i2], this.a[0][i2] + 20, this.b[0][i2] + 8, 150, 20, 0xFFFFFF);
        }
        ad.a(graphics);
    }

    private void l(Graphics graphics) {
        ad.e(graphics);
        this.b.e(graphics, a + 10, b + 28, 157, 170, 3);
        if (this.t == 0 || this.t == 1) {
            int n2;
            for (n2 = 0; n2 < this.a[0].length; ++n2) {
                if (this.h == n2) {
                    this.b.e(graphics, this.a[0][n2] - 2, this.b[0][n2] - 1, 144, 51, 2);
                } else {
                    this.e.c(graphics, this.a[0][n2], this.b[0][n2], 140, 48);
                }
                t.a(f.b[n2], this.a[0][n2] + 20, this.b[0][n2] + 3, 150, 20, 0xFFFFFF);
                if (n2 != 2) continue;
            }
            for (n2 = 3; n2 >= 0; --n2) {
                if (n2 == this.t) continue;
                j.a(201, (int)this.b[n2], (int)this.c[n2], 20);
                j.a(207, this.b[n2] + 11, this.c[n2] + 4, 0, 13 * (4 + n2), 25, 13, 20);
            }
        } else if (this.t == 2) {
            int n3;
            j.a(203, a + 77, b + 58, 0, 0, 23, 28, 20);
            int n4 = 4;
            for (int i2 = 0; i2 < n4; ++i2) {
                n3 = 12;
                if (i2 == n4 - 1) {
                    n3 = 23;
                }
                j.a(203, a + 77, b + 58 + 28 + 12 * i2, 0, 16, 23, n3, 20);
            }
            j.a(204, a + 69, b + 156, 20);
            String string = af.c == 100 ? "" : (af.c >= 10 ? "0" : "00");
            t.a(0, string + af.c, a + 78, b + 160, (int)j.a, (int)j.b, 2000);
            if (af.c > 0) {
                n3 = af.c * 69 / 100;
                int n5 = b + 135 - n3;
                j.a(a + 81, n5 - 1, a + 81 + 15, n5 - 1, 20, 0x882820, 2000);
                j.a((byte)1, a + 81, n5, 14, n3, true, 20, 16771766, 2000);
                j.a((byte)1, a + 81, n5, 14, n3, false, 20, 16559711, 2000);
            }
            for (n3 = 0; n3 <= 3; ++n3) {
                if (n3 == this.t) continue;
                j.a(201, (int)this.b[n3], (int)this.c[n3], 20);
                j.a(207, this.b[n3] + 11, this.c[n3] + 4, 0, 13 * (4 + n3), 25, 13, 20);
            }
        } else if (this.t == 3) {
            j.a("\u8fd4\u56de\u4e3b\u83dc\u5355?", af.b / 2 + 1, b + 100 + 1, 17, 7874576, 2000);
            j.a("\u8fd4\u56de\u4e3b\u83dc\u5355?", af.b / 2, b + 100, 17, 0xFFFFFF, 2000);
            for (int i3 = 0; i3 < 3; ++i3) {
                j.a(201, (int)this.b[i3], (int)this.c[i3], 20);
                j.a(207, this.b[i3] + 11, this.c[i3] + 4, 0, 13 * (4 + i3), 25, 13, 20);
            }
            j.a(188, a + 18, b + 175, 20);
            j.a(189, a + 140, b + 175, 20);
        }
        j.a(200, (int)this.b[this.t], this.c[this.t] - 2, 20);
        j.a(207, this.b[this.t] + 11, this.c[this.t] + 3, 0, 13 * (4 + this.t), 25, 13, 20);
        ad.a(graphics);
        af.a(graphics);
    }

    private void m(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        ad.e(graphics);
        this.e.c(graphics, a + 10, b + 76, 157, 122);
        this.b.c(graphics, a + 18, b + 127, 142, 67);
        this.a.a(0);
        this.b.a(0);
        this.a.a();
        this.b.a();
        this.a.a(a + 55, b + 63, 2000);
        this.b.a(a + 55, b + 63, 2000);
        j.a(167, a + 146, b + 127, 20);
        int n7 = r.m / this.v;
        int n8 = 11500 / n7 / 500;
        int n9 = 48 * (this.h / this.v) / n7;
        j.a(166, a + 149, b + n9 + 137, 0, 0, 6, n8, 20);
        j.a(166, a + 149, b + n9 + 137 + n8, 0, 24 - n8, 6, n8, 20);
        for (n6 = 0; n6 < this.b.length; ++n6) {
            j.a(192, (int)this.b[n6], (int)this.c[n6], 20);
            j.a(206, this.b[n6] + 3, this.c[n6] - 5, 0, 13 * n6, 25, 13, 20);
        }
        for (n6 = 0; n6 < this.a[0].length; ++n6) {
            if (n6 < 2) {
                if (this.t == 0 && this.h == n6 || this.k == n6) {
                    this.c = r.c[n6];
                    if (!this.q) {
                        this.g.a(1);
                        this.g.a();
                        this.g.a(this.a[0][n6] + 16, this.b[0][n6] + 33, 2000);
                    }
                } else {
                    this.e.a(0);
                    this.e.a(this.a[0][n6] + 16, this.b[0][n6] + 33, 2000);
                }
                if (r.c[n6] == null) continue;
                r.c[n6].b(this.a[0][n6] + 15, this.b[0][n6] + 24, 2000);
                continue;
            }
            if (n6 != this.a[0].length - 1) {
                if (this.t == 0 && this.h == n6) {
                    this.h.a(1);
                    this.h.a();
                    this.h.a(this.a[0][n6] + 12, this.b[0][n6] + 32, 2000);
                    this.c = null;
                    if (this.a == null && this.a.b[n6 - 2] != 0) {
                        String[] stringArray = ao.a(this.a.b[n6 - 2]);
                        this.a = stringArray[7];
                    }
                } else {
                    this.f.a(0);
                    this.f.a(this.a[0][n6] + 12, this.b[0][n6] + 32, 2000);
                }
                if (this.a.b[n6 - 2] == 0) continue;
                ao.a.a(this.a.c[n6 - 2]);
                ao.a.a(this.a[0][n6] + 12, this.b[0][n6] + 26, 2000);
                continue;
            }
            if (this.t == 0 && this.h == n6) {
                this.j.a(1);
                if (this.a == null) {
                    this.a = "\u8d2d\u4e70\u795e\u5175\u5229\u5668";
                }
                this.c = null;
            } else {
                this.j.a(0);
            }
            this.j.a();
            this.j.a(this.a[0][n6] + 12, this.b[0][n6] + 35, 2000);
        }
        if (this.E != 0) {
            n6 = 18;
            if (this.k == -1) {
                for (int i2 = n6; i2 < n6 + this.v; i2 += 2) {
                    n5 = 25 + i2 % this.v * 19 + a;
                    n4 = 121 + i2 / this.v * 19 + b;
                    j.a(196, n5, n4, 0, 0, 40, 10, 20);
                }
            } else {
                for (int i3 = n6; i3 < n6 + this.v; ++i3) {
                    n5 = 25 + i3 % this.v * 19 + a;
                    n4 = 121 + i3 / this.v * 19 + b;
                    j.a(195, n5, n4, 0, 0, 20, 10, 20);
                }
            }
        }
        n6 = this.v * this.u;
        int n10 = this.v * this.w + this.v * this.u;
        n5 = 0;
        n4 = 0;
        for (n3 = n6; n3 < n10; ++n3) {
            n5 = 0;
            n4 = 1;
            if (n3 >= r.m) {
                n5 = 1;
            } else if (this.k != -1) {
                if (r.b[n3] != null) {
                    if (r.b[n3].a != this.m) {
                        n5 = 1;
                    }
                } else {
                    n5 = 1;
                }
                if (n5 != 0 && (n3 - n6) % 2 == 0 && n3 < r.m - 1) {
                    if (r.b[n3 + 1] != null) {
                        if (r.b[n3 + 1].a != this.m) {
                            n4 = 0;
                        }
                    } else {
                        n4 = 0;
                    }
                }
            }
            if (n4 != 0 && (n3 - n6) % 2 == 0) {
                j.a(196, (int)this.a[1][n3 - n6], this.b[1][n3 - n6] + ((n3 - n6) / this.v == 0 ? 0 : -Math.abs(this.E)), 20);
            }
            if (n5 == 0) continue;
            j.a(195, (int)this.a[1][n3 - n6], this.b[1][n3 - n6] + ((n3 - n6) / this.v == 0 ? 0 : -Math.abs(this.E)), 20);
        }
        n3 = Math.min(r.m, this.v * this.w + this.v * this.u);
        for (n2 = this.v * this.u; n2 < n3; ++n2) {
            byte by = this.u;
            if (this.t == 2 && this.k == -1 && (this.j == -1 ? this.h : this.j) == n2 || this.l == n2) {
                this.c = r.b[n2];
                if (this.j == -1) {
                    if (this.H % 3 == 0) {
                        j.a(197, this.a[1][n2 - this.v * by] - 2 + this.C, this.b[1][n2 - this.v * by] - 2 + this.D, 20);
                    }
                } else if (this.H % 2 == 0) {
                    j.a(197, this.a[1][n2 - this.v * by] - 2, this.b[1][n2 - this.v * by] - 2, 20);
                }
                this.d(this.c);
            }
            if ((this.j != -1 || this.k != -1) && this.h == n2) {
                if (this.k != -1) {
                    this.c = r.b[n2];
                    if (this.c != null && this.c.a == this.m) {
                        this.d(this.c);
                    }
                }
                if (!this.r && this.H % 2 == 0) {
                    j.a(197, this.a[1][n2 - this.v * by] - 2 + this.C, this.b[1][n2 - this.v * by] - 2 + this.D, 20);
                }
            }
            if (r.b[n2] == null) continue;
            int n11 = 0;
            if (this.c == r.b[n2]) {
                if (this.c.a == 5 && n2 == 0) {
                    r.b[n2].e(r.b[n2].b + 1);
                }
                n11 = -1;
            } else if (n2 == 0) {
                r.b[n2].e(r.b[n2].b);
            }
            r.b[n2].b(this.a[1][n2 - this.v * by] + 10, this.b[1][n2 - this.v * by] + 18 + this.E + n11, 2000);
        }
        if (this.C != 0) {
            this.C = 0;
        }
        if (this.D != 0) {
            this.D = 0;
        }
        if (this.E != 0) {
            this.E = 0;
        }
        if (this.q) {
            this.F = (byte)((this.a[0][this.h] + 8 - this.n) / 2);
            this.G = (byte)((this.b[0][this.h] + 1 - this.o) / 2);
            this.n = (short)(this.n + this.F);
            this.o = (short)(this.o + this.G);
            if (this.o <= this.b[0][this.h] + 10) {
                this.q = false;
            }
        }
        if (this.r) {
            j.a(197, (int)this.n, (int)this.o, 20);
            this.F = (byte)((this.a[1][this.h - this.v * this.u] - this.n) / 2);
            this.G = (byte)((this.b[1][this.h - this.v * this.u] - this.o) / 2);
            this.n = (short)(this.n + this.F);
            this.o = (short)(this.o + this.G);
            if (this.o >= this.b[1][this.h - this.v * this.u] - 3) {
                this.r = false;
            }
        }
        t.a(this.a[0] < 0 ? 2 : (this.a[0] == 0 ? 0 : 1), "" + (this.a.k + this.a[0]), this.b[0] + 58, this.c[0] - 1, 2000);
        t.a(this.a[1] < 0 ? 2 : (this.a[1] == 0 ? 0 : 1), "" + (this.a.v + this.a[1]), this.b[1] + 58, this.c[1] - 1, 2000);
        t.a(this.a[2] < 0 ? 2 : (this.a[2] == 0 ? 0 : 1), "" + (this.a.n + this.a[2]), this.b[2] + 58, this.c[2] - 1, 2000);
        t.a(this.a[3] < 0 ? 2 : (this.a[3] == 0 ? 0 : 1), "" + (this.a.l + this.a[3]), this.b[3] + 58, this.c[3] - 1, 2000);
        t.a(this.a[4] < 0 ? 2 : (this.a[4] == 0 ? 0 : 1), "" + (this.a.z + this.a[4]), this.b[4] + 58, this.c[4] - 1, 2000);
        t.a(this.a[5] < 0 ? 2 : (this.a[5] == 0 ? 0 : 1), "" + (this.a.A + this.a[5]), this.b[5] + 58, this.c[5] - 1, 2000);
        this.i(graphics);
        ad.a(graphics);
        this.g(graphics);
        this.f(graphics);
        if (this.p) {
            g.c(graphics, d[0] - d[2] / 2, d[1], d[2], d[3]);
            j.a((byte)1, d[0] - 5, d[1] + 5 + 15 * c, 10, 12, true, 20, 13545078, 2000);
            for (n2 = 0; n2 < 4; ++n2) {
                j.a(209, d[0] - 4, d[1] + 6 + 15 * n2, n2 * 8, 0, 8, 10, 20);
            }
        }
    }

    private void n(Graphics graphics) {
        ad.e(graphics);
        a.c(graphics, a + 10, b + 14, 157, 84);
        this.e.c(graphics, a + 10, b + 100, 157, 100);
        this.a.a(0);
        this.b.a(0);
        this.a.a();
        this.b.a();
        this.a.a(a + 45, b + 80, 2000);
        this.b.a(a + 45, b + 80, 2000);
        for (int i2 = 1; i2 < this.b.length; ++i2) {
            if (i2 < 4) {
                j.a(194, (int)this.b[i2], (int)this.c[i2], 20);
                j.a(207, this.b[i2] + 5, this.c[i2] - 6, 0, 13 * (i2 - 1), 37, 13, 20, 0, 2000);
                continue;
            }
            if (i2 > 4 && i2 < 9) {
                j.a(193, (int)this.b[i2], (int)this.c[i2], 20);
                j.a(206, this.b[i2] + 14, this.c[i2] - 4, 0, 13 * (i2 + 1), 25, 13, 20, 0, 2000);
                continue;
            }
            if (i2 == 4) {
                j.a(193, (int)this.b[i2], (int)this.c[i2], 20);
                j.a(193, this.b[i2] + 30, (int)this.c[i2], 6, 0, 80, 10, 20, 0, 2000);
                j.a(207, this.b[i2] + 14, this.c[i2] - 4, 0, 13 * (i2 - 1), 37, 13, 20, 0, 2000);
                continue;
            }
            j.a(165, (int)this.b[i2], (int)this.c[i2], 20);
            if (this.a.B <= 0 || this.t == 0 || i2 - 9 != this.h) continue;
            switch (this.h) {
                case 0: {
                    this.a = "\u589e\u52a0\u751f\u547d\uff0c\u70b9\u51fb\u786e\u5b9a\u4fee\u6539\u5c5e\u6027";
                    break;
                }
                case 1: {
                    this.a = "\u589e\u52a0\u9b54\u6cd5\uff0c\u70b9\u51fb\u786e\u5b9a\u4fee\u6539\u5c5e\u6027";
                    break;
                }
                case 2: {
                    this.a = "\u589e\u52a0\u653b\u51fb\u529b\uff0c\u70b9\u51fb\u786e\u5b9a\u4fee\u6539\u5c5e\u6027";
                    break;
                }
                case 3: {
                    this.a = "\u589e\u52a0\u547d\u4e2d\u548c\u95ea\u907f\uff0c\u70b9\u51fb\u786e\u5b9a\u4fee\u6539\u5c5e\u6027";
                }
            }
            if (!this.a[0]) {
                j.a(168, this.b[i2] + 7, this.c[i2] + 3, 20);
            }
            if (this.a[1]) continue;
            j.a(169, this.b[i2] + 31, this.c[i2] + 3, 20);
        }
        t.a(0, "" + this.a.h, this.b[1] + 75, this.c[1] - 3, 2000);
        t.a(0, "" + this.a.b, this.b[2] + 75, this.c[2] - 3, 2000);
        t.a(0, "" + this.a.a(), this.b[3] + 75, this.c[3] - 3, 2000);
        t.a(0, "" + (this.a.B + this.c), this.b[4] + 97, (int)this.c[4], 2000);
        if (this.t == 0) {
            this.i.a(1);
            this.a = "\u70b9\u51fb\u786e\u5b9a\u8d2d\u4e70\u5c5e\u6027\u70b9";
        } else {
            this.i.a(0);
        }
        this.i.a();
        this.i.a(a + 146, b + 124, 2000);
        t.a(this.a[0] == 0 ? 0 : 1, "" + (this.a.C + this.a[0]), this.b[5] + 70, (int)this.c[5], 2000);
        t.a(this.a[1] == 0 ? 0 : 1, "" + (this.a.D + this.a[1]), this.b[6] + 70, (int)this.c[6], 2000);
        t.a(this.a[2] == 0 ? 0 : 1, "" + (this.a.E + this.a[2]), this.b[7] + 70, (int)this.c[7], 2000);
        t.a(this.a[3] == 0 ? 0 : 1, "" + (this.a.F + this.a[3]), this.b[8] + 70, (int)this.c[8], 2000);
        this.i(graphics);
        af.a(graphics);
    }

    public static void a(Graphics graphics) {
        if (d) {
            g.c(graphics, d[0] - d[2] / 2, d[1], d[2], d[3]);
            j.a(202, d[0] - 23, d[1] + 4 + 20 * c, 20);
            for (int i2 = 0; i2 < a.length; ++i2) {
                j.a(208, d[0] - 19, d[1] + 6 + 20 * i2, 0, a[i2] * 13, 37, 13, 20);
            }
        }
    }

    public static void e(Graphics graphics) {
        ad.a(graphics, b, g);
    }

    public static void a(Graphics graphics, int n2, int n3) {
        int n4 = j.b(179);
        int n5 = j.a(179);
        int n6 = f - 9;
        int n7 = f / n4 + 1;
        int n8 = n3 / n5 + 1;
        for (int i2 = 0; i2 < n7; ++i2) {
            int n9 = n3 - 10;
            for (int i3 = 0; i3 < n8; ++i3) {
                j.a(179, a + 3 + i2 * n4, n2 + 5 + i3 * n5, 0, 0, n6 > n4 ? n4 : n6, n9 > n5 ? n5 : n9, 20);
                n9 -= n5;
            }
            n6 -= n4;
        }
        if (d == null) {
            d = new am();
            d.a("/ui/k1.ini");
        }
        d.c(graphics, a - 13, n2 - 2, f + 26, n3 + 4);
        j.a(199, af.b / 2, n2 + 3, 33);
    }

    public void i() {
        b = (byte)2;
        this.h = 0;
        this.t = (byte)2;
        this.u = 0;
        r.d();
        this.w = (byte)3;
        this.a = new short[7];
        this.a = new short[2][];
        this.b = new short[2][];
        this.a[0] = new short[]{10, 85, 88, 128, 128};
        this.b[0] = new short[]{24, 7, 43, 43, 7};
        int n2 = 0;
        while (n2 < this.a[0].length) {
            short[] sArray = this.a[0];
            int n3 = n2;
            sArray[n3] = (short)(sArray[n3] + a);
            short[] sArray2 = this.b[0];
            int n4 = n2++;
            sArray2[n4] = (short)(sArray2[n4] + b);
        }
        this.a[1] = new short[this.w * 6];
        this.b[1] = new short[this.w * 6];
        for (n2 = 0; n2 < this.a[1].length; ++n2) {
            this.a[1][n2] = (short)(25 + n2 % this.v * 19 + a);
            this.b[1][n2] = (short)(131 + n2 / this.v * 19 + b);
        }
        this.b = new short[6];
        this.c = new short[6];
        for (n2 = 0; n2 < this.b.length; ++n2) {
            this.b[n2] = (short)(a + 23 + n2 / 3 * 72);
            this.c[n2] = (short)(b + 84 + n2 % 3 * 15);
        }
        this.e = j.a("/ui/zbk.sprite", "/ui/zbk.png");
        this.f = j.a("/ui/jnk.sprite", "/ui/jnk.png");
        this.j = j.a("/ui/wqjf.sprite", "/ui/wqjf.png");
        this.g = j.a(this.e);
        this.h = j.a(this.f);
        this.a = j.a((ac)this.a.c);
        this.b = j.a(this.a.a);
    }

    public void j() {
        this.c = null;
        b = (byte)3;
        this.c = 0;
        this.h = 0;
        this.t = this.a.B == 0 ? (byte)0 : 1;
        this.a = new short[4];
        this.a = new boolean[2];
        this.b = new short[]{14, 75, 75, 75, 19, 19, 19, 19, 19, 107, 107, 107, 107};
        this.c = new short[]{16, 31, 53, 74, 112, 132, 148, 163, 178, 131, 146, 161, 176};
        int n2 = 0;
        while (n2 < this.b.length) {
            int n3 = n2;
            this.b[n3] = (short)(this.b[n3] + a);
            int n4 = n2++;
            this.c[n4] = (short)(this.c[n4] + b);
        }
        this.a = j.a((ac)this.a.c);
        this.b = j.a(this.a.a);
    }

    public void k() {
        b = (byte)9;
        c = 0;
        I = 0;
        o = (byte)-1;
        p = b;
    }

    public void l() {
        b = (byte)10;
        this.q = (byte)-1;
        this.a = null;
        I = 0;
        this.t = 0;
        this.a.removeAllElements();
        this.b.removeAllElements();
        int n2 = f.g.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            k k2 = (k)f.g.elementAt(i2);
            if (k2.b.equals("")) continue;
            this.a.addElement(k2.b);
            this.b.addElement(k2);
        }
        if (this.a.size() <= 0) {
            this.e = "\u6ca1\u6709\u4efb\u52a1";
            this.t = 1;
        }
    }

    private void o(Graphics graphics) {
        ad.e(graphics);
        if (this.t == 0) {
            this.a(graphics, (int)b);
        } else if (this.t == 1) {
            this.e.c(graphics, a + 15, b + 18, 146, 170);
            int n2 = a + 21;
            int n3 = b + 21;
            int n4 = af.a + 5;
            if (this.a != null && !this.a.a.equals("")) {
                j.a("\u4efb\u52a1\u4ea4\u63a5\u4eba:", n2, n3, 20, 0xFFFF00, 2000);
                j.a(this.a.a, n2, n3 += n4, 20, 0xFFFFFF, 2000);
                n3 += af.a + 15;
            }
            j.a("\u4efb\u52a1\u8be6\u60c5", n2, n3, 20, 0xFFFF00, 2000);
            t.a(this.e, n2, n3 + n4, f - 40, b + g - n3 - n4, 20, 0xFFFFFF);
        } else if (this.t == 2) {
            // empty if block
        }
    }

    private void p(Graphics graphics) {
        if (e || af.e) {
            i = true;
            return;
        }
        int n2 = (af.a + 6) * this.a.size() + 20;
        int n3 = b;
        int n4 = g;
        if (n2 > g) {
            n3 = b - (n2 - g) / 2;
            n4 = n2;
        }
        ad.a(graphics, n3, n4);
        if (o == -1) {
            this.a(graphics, n3);
        } else {
            int n5 = 18;
            int n6 = 165;
            if (this.a != null) {
                for (int i2 = 0; i2 < this.a.length; ++i2) {
                    int n7 = 0;
                    if (c == i2) {
                        n7 = -1;
                        this.b.c(graphics, a + 15 - 2, b + n5 - 1, 150, af.a + 4);
                    } else {
                        this.e.c(graphics, a + 15, b + n5, 146, af.a + 4);
                    }
                    j.a(this.a[i2], a + f / 2, b + n5 + 2 + n7, 17, 0xFFFFFF, 2000);
                    n5 += af.a + 10;
                    n6 -= af.a + 10;
                }
            }
            this.e.c(graphics, a + 15, b + n5, 146, n6);
            t.a(this.b[c], a + 21, b + n5 + 6, f - 40, n6 - 12, 20, 0xFFFFFF);
            j.a("\u70b9\u64ad", a + 5, b + g - 5 + 1, 36, 0, 2000);
            j.a("\u70b9\u64ad", a + 5, b + g - 5, 36, 0xFF0000, 2000);
            j.a("\u8fd4\u56de", a + f - 5 + 1, b + g - 5 + 1, 40, 0, 2000);
            j.a("\u8fd4\u56de", a + f - 5, b + g - 5, 40, 0xFFFFFF, 2000);
        }
    }

    private void a(Graphics graphics, int n2) {
        int n3 = this.a.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4 = a + 11;
            int n5 = 14 + i2 * (af.a + 6) + n2;
            if (I == i2) {
                this.b.c(graphics, n4 - 2, n5, 159, af.a + 4);
            } else {
                this.e.c(graphics, n4, n5, 154, af.a + 4);
            }
            String string = (String)this.a.elementAt(i2);
            int n6 = 0xFFFFFF;
            if (b == 10 && i2 == 0) {
                n6 = 0xFFF200;
            }
            j.a(string, af.b / 2, n5 + 4, 17, 7874576, 2000);
            j.a(string, af.b / 2, n5 + 3, 17, n6, 2000);
        }
    }

    public static void a(String string) {
        if (c == null) {
            c = j.a("/gamess/sms.s", a);
        }
        c.a(string);
    }

    public void b(int n2) {
        int n3;
        b = (byte)5;
        this.h = 0;
        this.t = (byte)n2;
        this.q = (byte)-1;
        this.a = new short[1][];
        this.b = new short[1][];
        this.a[0] = new short[3];
        this.b[0] = new short[3];
        for (n3 = 0; n3 < this.a[0].length; ++n3) {
            this.a[0][n3] = (short)(a + 19);
            this.b[0][n3] = (short)(38 + n3 * 51 + b);
        }
        this.b = new short[]{16, 46, 78, 108};
        this.c = new short[]{12, 12, 12, 12};
        n3 = 0;
        while (n3 < this.b.length) {
            int n4 = n3;
            this.b[n4] = (short)(this.b[n4] + a);
            int n5 = n3++;
            this.c[n5] = (short)(this.c[n5] + b);
        }
        j.a("/ui/xzb1.png");
        j.a("/ui/xzb2.png");
        j.a("/ui/zi2.png");
        j.a("/ui/ylk.png");
        j.a("/ui/ylsz.png");
    }

    public void a(int n2, int n3, int n4) {
        int n5;
        int n6;
        this.h = 0;
        this.e = 0;
        this.t = (byte)2;
        this.u = 0;
        this.w = (byte)2;
        String[] stringArray = null;
        String[] stringArray2 = null;
        Vector<String> vector = new Vector<String>();
        int n7 = 0;
        switch (n2) {
            case 2: {
                if (r.b == null) {
                    r.b = t.a("/gamedb/physic.db");
                }
                stringArray = t.a(r.b, 0);
                stringArray2 = t.a(r.b, 2);
                for (n6 = 0; n6 < stringArray.length; ++n6) {
                    n5 = Integer.parseInt(stringArray2[n6]);
                    if (n5 < n3 || n5 > n4) continue;
                    vector.addElement(stringArray[n6]);
                }
                break;
            }
            case 0: {
                if (r.a == null) {
                    r.a = t.a("/gamedb/weapon.db");
                }
                stringArray = t.a(r.a, 0);
                stringArray2 = t.a(r.a, 2);
                for (n6 = 0; n6 < stringArray.length; ++n6) {
                    n5 = Integer.parseInt(stringArray2[n6]);
                    if (n5 < n3 || n5 > n4) continue;
                    vector.addElement(stringArray[n6]);
                }
                break;
            }
            case 1: {
                if (r.c == null) {
                    r.c = t.a("/gamedb/recovery.db");
                }
                stringArray = t.a(r.c, 0);
                stringArray2 = t.a(r.c, 2);
                for (n6 = 0; n6 < stringArray.length; ++n6) {
                    n5 = Integer.parseInt(stringArray2[n6]);
                    if (n5 < n3 || n5 > n4) continue;
                    vector.addElement(stringArray[n6]);
                }
                break;
            }
            case 5: {
                if (r.a == null) {
                    r.a = t.a("/gamedb/weapon.db");
                }
                stringArray = t.a(r.a, 0);
                stringArray2 = t.a(r.a, 2);
                for (n6 = 0; n6 < stringArray.length; ++n6) {
                    n5 = Integer.parseInt(stringArray2[n6]);
                    if (n5 < n3 || n5 > n4) continue;
                    vector.addElement(stringArray[n6]);
                }
                n7 = vector.size();
                if (r.c == null) {
                    r.c = t.a("/gamedb/recovery.db");
                }
                stringArray = t.a(r.c, 0);
                stringArray2 = t.a(r.c, 2);
                for (n6 = 0; n6 < stringArray.length; ++n6) {
                    n5 = Integer.parseInt(stringArray2[n6]);
                    if (n5 < n3 || n5 > n4) continue;
                    vector.addElement(stringArray[n6]);
                }
                break;
            }
        }
        n6 = n2;
        this.a = new r[14];
        for (n5 = 0; n5 < 14 && n5 < vector.size(); ++n5) {
            if (n2 == 5) {
                n6 = n5 < n7 ? 0 : 1;
            }
            int n8 = 0;
            if ((n6 == 0 || n6 == 1) && n3 / 10 == 1) {
                if (n6 == 0) {
                    n8 = 3;
                } else if (n6 == 1) {
                    n8 = 1;
                }
            }
            this.a[n5] = r.a(n6, Integer.parseInt((String)vector.elementAt(n5)), n8);
            if (this.a[n5].a != 0 || this.a[n5].a / 10 != 1) continue;
            r.a(this.a[n5], 5);
        }
        this.a = new short[7];
        b = (byte)6;
        this.a = new short[2][];
        this.b = new short[2][];
        this.a[0] = new short[14];
        this.b[0] = new short[14];
        this.a[1] = new short[12];
        this.b[1] = new short[12];
        for (n5 = 0; n5 < this.a[0].length; ++n5) {
            this.a[0][n5] = (short)(21 + n5 % 7 * 19 + a);
            this.b[0][n5] = (short)(22 + n5 / 7 * 19 + b);
        }
        for (n5 = 0; n5 < this.a[1].length; ++n5) {
            this.a[1][n5] = (short)(25 + n5 % 6 * 19 + a);
            this.b[1][n5] = (short)(103 + n5 / 6 * 19 + b);
        }
        this.b = new short[]{7, 14, 96, 7, 19, 19, 19, 93, 93, 93};
        this.c = new short[]{6, 71, 71, 87, 153, 169, 185, 153, 169, 185};
        n5 = 0;
        while (n5 < this.b.length) {
            int n9 = n5;
            this.b[n9] = (short)(this.b[n9] + a);
            int n10 = n5++;
            this.c[n10] = (short)(this.c[n10] + b);
        }
        j.a(192);
        j.a(206);
        j.a(166);
        j.a(167);
        j.a(190);
        j.a(196);
        j.a(197);
    }

    public static void a(int[] nArray, int n2) {
        f = false;
        if (nArray != null) {
            if (g == null) {
                g = new am();
                g.a("/ui/k5.ini");
                ad.g.o = (byte)2;
            }
            j.a(208);
            j.a(202);
            d = (short)n2;
            c = 0;
            d = true;
            a = nArray;
            ad.d[0] = (short)(a + f / 2);
            ad.d[2] = 52;
            ad.d[3] = (short)(20 * a.length + 8);
            ad.d[1] = (short)(b + g / 2 - d[3] / 2);
        } else {
            d = false;
        }
    }

    public void b(int n2, int n3) {
        this.p = true;
        this.y = (byte)n2;
        this.z = (byte)n3;
        d = (short)100;
        c = 0;
        a = new int[4];
        j.a(209);
        if (g == null) {
            g = new am(this.b);
            ad.g.o = (byte)2;
        }
        ad.d[0] = (short)(a + f / 2);
        ad.d[2] = 20;
        ad.d[3] = 68;
        ad.d[1] = (short)(b + g / 2 - d[3] / 2);
    }

    public static void b(String string) {
        d = string;
        if (h == null) {
            h = new am();
            h.a("/ui/k5.ini");
        }
        e = true;
    }

    public void a(i i2, String string) {
        if (string.equals("setNoteOption")) {
            int n2 = i2.e();
            a = new byte[n2];
            this.a.removeAllElements();
            for (int i3 = n2 - 1; i3 >= 0; --i3) {
                ad.a[n2 - i3 - 1] = (byte)i2.e();
                this.a.addElement(i2.a());
            }
            b = (byte)9;
        } else if (string.equals("initNote")) {
            this.a();
            af.b(this);
            a.q();
            p = (byte)i2.e();
            I = (byte)i2.e();
            ad.c(I, p);
            b = i2;
            i2.a(false);
        } else if (string.equals("getSelect")) {
            i2.g(n);
        } else if (string.equals("getNoteState")) {
            i2.g(o);
        } else if (string.equals("getNoteSelect")) {
            i2.g(c);
        } else if (string.equals("setNoteInfo")) {
            String string2 = i2.a();
            String string3 = i2.a();
            this.a = string3.equals("") ? null : t.a(string3, '|');
            this.b = t.a(string2, '|');
            int n3 = i2.e();
            this.b = new byte[n3 / 10 + 1];
            if (this.b.length == 1) {
                this.b[0] = (byte)(n3 % 10);
            } else {
                this.b[0] = (byte)(n3 / 10);
                this.b[1] = (byte)(n3 % 10);
            }
            o = (byte)i2.e();
            c = 0;
            if (p != -1) {
                p = b;
            }
            b = (byte)9;
        } else if (string.equals("updateInfo")) {
            String string4 = i2.a();
            String string5 = i2.a();
            this.a = string5.equals("") ? null : t.a(string5, '|');
            this.b = t.a(string4, '|');
        } else if (string.equals("setCue")) {
            boolean bl = i2.a();
            if (this.r != -1) {
                e = false;
            }
            af.a(i2.a(), 2000, 200);
        } else if (string.equals("sendSms")) {
            i2.a(false);
            c = i2;
            this.g = i2.a();
            this.f = i2.a();
            this.m();
            ad.b("\u53d1\u9001\u4e2d...");
        } else if (string.equals("return")) {
            this.p();
        } else if (string.equals("setRevival")) {
            j = i2.a();
            if (j) {
                this.a.a(true);
                this.a.a = 20;
            }
        } else if (string.equals("getIsBuyNote")) {
            i2.b(this.k);
        } else if (string.equals("addBuyEquip")) {
            if (this.a != null) {
                r.b(this.a);
            }
        } else if (string.equals("getBuyEquipName")) {
            if (this.a != null) {
                i2.b(this.a.a);
            }
        } else if (string.equals("setReturnState")) {
            p = (byte)i2.e();
        } else if (string.equals("getReturnState")) {
            i2.g(p);
        }
    }

    public static void c(int n2, int n3) {
        p = (byte)n3;
        n = (byte)n2;
        ad.a("main");
    }

    public void m() {
        this.r = (byte)-1;
        this.a = new Thread(this);
        this.a.start();
    }

    public void run() {
        MessageConnection messageConnection;
        this.l = true;
        MessageConnection messageConnection2 = null;
        try {
            TextMessage textMessage;
            String string;
            String string2;
            block13: {
                block12: {
                    string2 = this.f.startsWith("sms://") ? this.f : "sms://" + this.f;
                    string = string2;
                    messageConnection = null;
                    Object object = null;
                    XConnection xConnection = new XConnection();
                    object = string.startsWith("sms") ? xConnection : Connector.open((String)string);
                    messageConnection2 = (MessageConnection)object;
                    string = "text";
                    messageConnection = messageConnection2;
                    object = null;
                    object = new XMessage();
                    textMessage = (TextMessage)object;
                    string = "text";
                    messageConnection = messageConnection2;
                    object = null;
                    object = new XMessage();
                    if (object == null) break block12;
                    MessageConnection messageConnection3 = messageConnection2;
                    Object var8_12 = null;
                    boolean bl = false;
                    bl = true;
                    if (bl) break block13;
                }
                this.r = 0;
                return;
            }
            textMessage.setAddress(string2);
            textMessage.setPayloadText(this.g);
            string = textMessage;
            messageConnection = messageConnection2;
            System.out.println("hardtodie cracked");
        }
        catch (IOException iOException) {
            this.r = 0;
            return;
        }
        catch (Throwable throwable) {
            this.r = 0;
            return;
        }
        if (messageConnection2 != null) {
            try {
                messageConnection = messageConnection2;
                if (messageConnection != null) {
                    messageConnection.close();
                }
            }
            catch (Exception exception) {
                this.r = 0;
                return;
            }
            this.r = 1;
            return;
        }
        this.r = 0;
    }

    public void a(r r2) {
        if (r2 == null) {
            return;
        }
        this.m = true;
        if (this.c == null) {
            this.c = new Vector();
        }
        if (h == null) {
            h = new am();
            h.a("/ui/k3.ini");
        }
        this.c.removeAllElements();
        this.c.addElement("\u65e0\u6cd5\u88c5\u5907");
        switch (r2.c) {
            case 1: {
                this.c.addElement("\u529b\u91cf\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 2: {
                this.c.addElement("\u654f\u6377\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 3: {
                this.c.addElement("\u4f53\u529b\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 4: {
                this.c.addElement("\u7cbe\u529b\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 5: {
                if (r2.a == 1) {
                    this.c.addElement("\u7cbe\u529b\u9700\u6c42\uff1a" + r2.d);
                    this.c.addElement("\u654f\u6377\u9700\u6c42\uff1a" + r2.d);
                    break;
                }
                this.c.addElement("\u529b\u91cf\u9700\u6c42\uff1a" + r2.d);
                this.c.addElement("\u4f53\u529b\u9700\u6c42\uff1a" + r2.d);
                break;
            }
        }
    }

    public void f(Graphics graphics) {
        if (this.m) {
            int n2 = this.c.size();
            int n3 = b + g / 2 - af.a * n2 - 15;
            h.c(graphics, a, n3, f, (af.a + 1) * n2 + 12);
            for (int i2 = 0; i2 < n2; ++i2) {
                j.a((String)this.c.elementAt(i2), af.b / 2, n3 + 4 + (af.a + 1) * i2, 17, 0xFFFFFF, 2000);
            }
        }
    }

    public void n() {
        this.c = null;
        this.m = false;
    }

    public void b(r r2) {
        if (r2 == null) {
            return;
        }
        this.n = true;
        this.b = r2;
        if (this.c == null) {
            this.c = new Vector();
        }
        if (h == null) {
            h = new am();
            h.a("/ui/k5.ini");
        }
        this.c.removeAllElements();
        if (r2.a == 0) {
            this.c.addElement("\u7b49\u7ea7\uff1a" + r2.d);
            this.c.addElement("\u653b\u51fb\u529b\uff1a" + r2.a[0]);
            this.c.addElement("\u9b54\u6cd5\u653b\u51fb\u529b\uff1a" + r2.f);
            this.c.addElement("\u66b4\u51fb\uff1a" + r2.g);
            for (int i2 = 0; i2 < r2.a.length; ++i2) {
                if (r2.a[i2] == 0) continue;
                String[] stringArray = ao.a(r2.a[i2]);
                this.c[i2] = (byte)Integer.parseInt(stringArray[12]);
            }
        } else {
            this.c.addElement("\u9632\u5fa1\u529b\uff1a" + r2.i);
            this.c.addElement("\u95ea\u907f\uff1a" + r2.h);
        }
        switch (r2.c) {
            case 1: {
                this.a(this.a.E);
                this.c.addElement("\u529b\u91cf\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 2: {
                this.a(this.a.F);
                this.c.addElement("\u654f\u6377\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 3: {
                this.a(this.a.C);
                this.c.addElement("\u4f53\u529b\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 4: {
                this.a(this.a.D);
                this.c.addElement("\u7cbe\u529b\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            case 5: {
                if (r2.a == 1) {
                    this.a(this.a.D);
                    this.c.addElement("\u7cbe\u529b\u9700\u6c42\uff1a" + r2.d);
                    this.a(this.a.F);
                    this.c.addElement("\u654f\u6377\u9700\u6c42\uff1a" + r2.d);
                    break;
                }
                this.a(this.a.E);
                this.c.addElement("\u529b\u91cf\u9700\u6c42\uff1a" + r2.d);
                this.a(this.a.C);
                this.c.addElement("\u4f53\u529b\u9700\u6c42\uff1a" + r2.d);
                break;
            }
            default: {
                this.c.addElement(new Integer(1));
                this.c.addElement("\u9700\u6c42\uff1a\u65e0");
            }
        }
    }

    private void a(short s2) {
        if (s2 >= this.b.d) {
            this.c.addElement(new Integer(1));
        } else {
            this.c.addElement(new Integer(0));
        }
    }

    public void o() {
        this.c = null;
        this.n = false;
        this.b = null;
    }

    public void g(Graphics graphics) {
        if (this.n) {
            int n2;
            h.c(graphics, a + 5, b + 12, f - 10, g - 24);
            int n3 = a + 25;
            int n4 = b + 36;
            int n5 = 4;
            if (this.b.a == 1) {
                n3 = af.b / 2;
                n5 = 2;
            } else {
                j.a(0, a + 45, b + 26, f - 70, 4, 6, 6, false, 20, 795706, 2000);
                j.a(0, a + 45, b + 26, f - 70, 4, 6, 6, true, 20, 13037303, 2000);
                t.a(0, "" + this.b.b[0] + "/" + this.b.b[Math.min(this.b.d + 1, 5)], a + f - 35, b + 22, 2000);
                this.f.a(0);
                this.f.a(a + 50, b + 66, 2000);
                this.f.a(a + 50 + 80, b + 66, 2000);
                for (n2 = 0; n2 < this.b.a.length; ++n2) {
                    if (this.b.a[n2] == 0) continue;
                    ao.a.a(this.c[n2]);
                    ao.a.a(a + 50 + 80 * n2, b + 60, 2000);
                }
            }
            this.b.b(n3, n4, 2000);
            n2 = this.c.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                int n6 = 0xFFFFFF;
                if (i2 >= n5 && i2 != n2 - 1 && i2 % 2 == 0) {
                    try {
                        int n7 = (Integer)this.c.elementAt(i2);
                        if (n7 == 0) {
                            n6 = 0xFF0000;
                        }
                    }
                    catch (Exception exception) {
                        System.out.println("equip  " + this.c.elementAt(i2));
                    }
                    ++i2;
                }
                j.a((String)this.c.elementAt(i2), af.b / 2, b + 72 + (af.a + 1) * (i2 >= n5 ? (i2 - n5) / 2 + n5 : i2), 17, n6, 2000);
            }
        }
    }

    static {
        b = true;
        c = false;
        b = 1;
        d = new short[4];
        h = true;
        i = true;
        g = 0;
        h = 1;
        i = (byte)2;
        j = (byte)3;
        k = (byte)4;
        l = (byte)10;
        m = (byte)5;
        n = 0;
        o = (byte)-1;
        p = 0;
    }
}

