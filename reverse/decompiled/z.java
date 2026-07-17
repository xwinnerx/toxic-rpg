/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import basic.BeginMidlet;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class z
extends v
implements y {
    private byte b;
    byte a;
    short a;
    private byte c;
    private byte d;
    private i a;
    public static String a;
    private String b;
    private short f;
    private short g;
    private byte e;
    private short h;
    private boolean c;
    private boolean d;
    private byte f;
    private byte g;
    private String c;
    private ac a;
    private am a = 0;
    private am b;
    private am c;
    public static short b;
    public static short c;
    public static short d;
    public static short e;
    public static boolean a;
    public static boolean b;

    public z(int n2, int n3) {
        super(n2, n3);
        this.a("init");
    }

    public void a() {
        this.c = 0;
        this.b = (byte)2;
        this.a = null;
        this.h = 0;
        this.a = j.a("/mainmenu.sprite", "/mainmenu.png");
        this.a = new am();
        this.a.a("/ui/k2.ini");
        this.b = new am();
        this.b.a("/ui/k3.ini");
        this.b.o = (byte)4;
        this.c = new am();
        this.c.a("/ui/k5.ini");
        this.c.o = (byte)3;
        this.a = 0;
    }

    public void b() {
        if (this.c) {
            return;
        }
        switch (this.b) {
            case 1: {
                if (b || this.a <= 6 || !ap.a()) break;
                this.b = (byte)2;
                j.c(117);
                ap.a = 0;
                break;
            }
            case 2: {
                if (ap.b(16896)) {
                    this.c = this.c < this.a - 1 ? (byte)(this.c + 1) : (byte)0;
                    this.a.a(this.c);
                    break;
                }
                if (ap.b(8200)) {
                    this.c = this.c > 0 ? (byte)(this.c - 1) : (byte)(this.a - 1);
                    this.a.a(this.c);
                    break;
                }
                if (!ap.b(393280)) break;
                this.a("main");
                if (this.c != 0) break;
                break;
            }
            case 3: {
                if (ad.d) {
                    ad.f();
                    if (ap.b(393280)) {
                        if (ad.d != 0) break;
                        if (ad.c == 0) {
                            af.a.a(this.d);
                            this.c();
                        }
                        if (ad.c == 1) {
                            this.a("newGame");
                        }
                        ad.a(null, 0);
                        break;
                    }
                    if (!ap.b(524288)) break;
                    ad.a(null, 0);
                    break;
                }
                if (ap.b(16896)) {
                    if (this.d < 2) {
                        this.d = (byte)(this.d + 1);
                        break;
                    }
                    this.d = 0;
                    break;
                }
                if (ap.b(8200)) {
                    if (this.d > 0) {
                        this.d = (byte)(this.d - 1);
                        break;
                    }
                    this.d = (byte)2;
                    break;
                }
                if (ap.b(393280)) {
                    if (f.b[this.d].equals("")) {
                        this.a("newGame");
                        break;
                    }
                    int[] nArray = new int[]{12, 13, 1};
                    ad.a(nArray, 0);
                    break;
                }
                if (!ap.b(524288)) break;
                this.a(2, true);
                break;
            }
            case 6: {
                break;
            }
            case 4: {
                if (!ap.b(524288)) break;
                this.a(2, true);
                break;
            }
            case 5: {
                if (ap.b(262144)) {
                    this.a(2, true);
                    break;
                }
                if (!ap.b(524288)) break;
                BeginMidlet.a();
                break;
            }
            case 7: {
                if (ap.b(262144)) {
                    BeginMidlet.a("http://" + BeginMidlet.a().getAppProperty("WelUrl"), true);
                    break;
                }
                if (!ap.b(524288)) break;
                BeginMidlet.a();
            }
        }
    }

    public void a(String string) {
        if (this.a == null) {
            this.a = j.a(a, this);
        }
        this.a.a(string);
    }

    public void c() {
        this.a = null;
        this.a = null;
        this.a.a(this.h, 0, 0, "");
        this.b = 0;
        af.d();
        j.c(52);
        j.c(9);
        j.c(51);
        j.c(59);
    }

    public void d() {
    }

    public void b(Graphics graphics) {
    }

    public void a(short s2, int n2, int n3) {
        if (!b) {
            b = true;
            d = (short)n2;
            e = (short)n3;
            b = (short)5;
            c = s2;
        }
    }

    public void c(Graphics graphics) {
        if (this.b == 1) {
            if (!a) {
                int n2 = j.b(51);
                this.a((short)51, af.b / 2 - n2 / 2, af.c / 2 - 50);
            } else if (e >= 10) {
                e = (short)(e - 5);
            } else {
                int n3;
                int n4;
                if (this.a == 0) {
                    b = false;
                    af.d();
                    af.a("/music/menu.mid", -1);
                    this.c = false;
                    this.a = 1;
                }
                if (!af.a(graphics, 117, af.b / 2 - (n4 = j.b(117)) / 2, 0, 15, 0)) {
                    this.a = this.a < 50 ? (byte)(this.a + 1) : (byte)(this.a - 40);
                }
                if (this.a > 2 && this.a % 10 > 1) {
                    n3 = 10;
                    j.a("http://zelew.com\u6cfd\u4e50\u7834\u89e3\u5206\u4eab", af.b / 2 - 1, af.c - n3, 33, 0, 2000);
                    j.a("http://zelew.com\u6cfd\u4e50\u7834\u89e3\u5206\u4eab", af.b / 2, af.c - n3 - 1, 33, 0, 2000);
                    j.a("http://zelew.com\u6cfd\u4e50\u7834\u89e3\u5206\u4eab", af.b / 2 + 1, af.c - n3, 33, 0, 2000);
                    j.a("http://zelew.com\u6cfd\u4e50\u7834\u89e3\u5206\u4eab", af.b / 2, af.c - n3 + 1, 33, 0, 2000);
                    j.a("http://zelew.com\u6cfd\u4e50\u7834\u89e3\u5206\u4eab", af.b / 2, af.c - n3, 33, 0xFFFFFF, 2000);
                }
                n3 = 5;
                j.a(51, af.b / 2, n3, 17);
            }
        } else {
            int n5;
            int n6;
            int n7 = j.b(9);
            int n8 = j.a(9);
            int n9 = af.b / n7 + 2;
            int n10 = af.c / n8 + 2;
            for (n6 = 0; n6 < n9; ++n6) {
                for (n5 = 0; n5 < n10; ++n5) {
                    j.a(9, this.f + n7 * n6 + (n5 % 2 == this.e ? 0 : -n7 / 2), this.g + n8 * (n5 - 1), 20);
                }
            }
            this.f = (short)(this.f - n7 / 15);
            this.g = (short)(this.g + n8 / 15);
            if (this.g >= n8) {
                this.e = (byte)(this.e ^ 1);
                this.f = 0;
                this.g = 0;
            }
            if (this.c) {
                this.h = (short)(this.h + (this.d ? this.g : -this.g));
                this.g = (byte)(this.g + 10);
                if (this.d) {
                    if (this.h >= 0) {
                        this.h = 0;
                        this.c = false;
                        this.f = 0;
                    }
                } else if (this.h < -af.b) {
                    this.h = -af.b;
                    this.c = false;
                    this.f = 0;
                }
            }
            if (this.b == 2 || this.c) {
                if (this.a.b()) {
                    this.a.a(this.c + this.a);
                }
                if (!this.c) {
                    this.a.a();
                }
                this.a.a(af.b / 2 + this.h, af.c / 2, 2000);
            }
            if (this.b == 3 || this.f == 3) {
                n6 = (af.b - 176) / 2;
                n5 = 56;
                int n11 = n6;
                if (this.c) {
                    n11 = n6 + this.h + af.b;
                }
                this.c.c(graphics, n11, n5, 176, 208);
                for (int i2 = 0; i2 < 3; ++i2) {
                    int n12 = n11 + 11;
                    int n13 = n5 + 14 + i2 * 61;
                    if (this.d == i2) {
                        this.b.c(graphics, n12 - 2, n13, 159, 59);
                        j.a(38, n11 - 7, n13 + 13, 0, 0, 10, 33, 20, 0, 2000);
                        j.a(38, n11 + 173, n13 + 13, 10, 0, 10, 33, 20, 0, 2000);
                    } else {
                        this.a.c(graphics, n12, n13, 154, 59);
                    }
                    if (f.b[i2].equals("")) {
                        j.a("\u65b0\u6e38\u620f", n12 + 73, n13 + 20, 17, 0xFFFFFF, 2000);
                        continue;
                    }
                    t.a(f.b[i2], n12 + 20, n13 + 8, 150, 20, 0xFFFFFF);
                }
                ad.a(graphics);
                j.a(188, 2, af.c - 2, 36);
                j.a(189, af.b - 2, af.c - 2, 40);
            }
            if (this.b == 4 || this.f == 4) {
                n6 = 20;
                if (this.c) {
                    n6 = 20 + this.h + af.b;
                }
                t.a(this.b, n6, 30, af.b - 40, af.c - 60, 20, 0xFFFFFF);
            }
            if (this.b == 5 || this.f == 5) {
                n6 = 0;
                if (this.c) {
                    n6 = this.h + af.b;
                }
                this.a("\u786e\u5b9a\u9000\u51fa", af.b / 2 + n6, af.c / 2, 33, 0xFFFFFF, 2000, 0);
                this.a("\u5426", 5 + n6, af.c - 5, 36, 0xFFFFFF, 2000, 0);
                this.a("\u662f", af.b - 5 + n6, af.c - 5, 40, 0xFFFFFF, 2000, 0);
            }
            if (this.b == 7) {
                n6 = 0;
                if (this.c) {
                    n6 = this.h + af.b;
                }
                this.a("\u66f4\u591a\u52b2\u7206\u514d\u8d39\u6e38\u620f", af.b / 2 + n6, af.c / 2 - af.a / 2, 33, 0xFFFFFF, 2000, 0);
                this.a("\u5e94\u7528\u8bf7\u786e\u8ba4\u8fdb\u5165", af.b / 2 + n6, af.c / 2 + af.a / 2 + 2, 33, 0xFFFFFF, 2000, 0);
                this.a("\u786e\u8ba4", 5 + n6, af.c - 5, 36, 0xFFFFFF, 2000, 0);
                this.a("\u9000\u51fa", af.b - 5 + n6, af.c - 5, 40, 0xFFFFFF, 2000, 0);
            }
        }
    }

    public void a(i i2, String string) {
        if (string.equals("setMore")) {
            boolean bl = i2.a();
            this.c = i2.a();
            if (bl) {
                this.a(6, false);
            } else {
                BeginMidlet.a(this.c, true);
            }
        } else if (string.equals("getSelect")) {
            i2.g(this.c);
        } else if (string.equals("clearMenu")) {
            this.c();
        } else if (string.equals("setState")) {
            int n2 = i2.e();
            this.a(n2, false);
        } else if (string.equals("getState")) {
            i2.g(this.b);
        } else if (string.equals("setMenuNum")) {
            this.a = (short)i2.e();
        } else if (string.equals("setText")) {
            this.a(4, false);
            this.b = i2.a();
        } else if (string.equals("isChuMo")) {
            i2.b(false);
        }
    }

    private void a(int n2, boolean bl) {
        this.f = this.b;
        this.b = (byte)n2;
        this.d = bl;
        this.c = true;
        this.g = (byte)10;
    }

    private void a(String string, int n2, int n3, int n4, int n5, int n6, int n7) {
        j.a(string, n2 + 1, n3, n4, n7, n6);
        j.a(string, n2, n3, n4, n5, n6);
    }
}

