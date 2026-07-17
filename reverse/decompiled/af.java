/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.media.Manager
 *  javax.microedition.media.MediaException
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 */
import basic.BeginMidlet;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class af
extends Canvas
implements e,
Runnable,
y {
    private final int k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    public static short a = (short)80;
    private static long b;
    private static long c;
    public static final Font a;
    public static final byte a;
    public static final byte b;
    private static Thread a;
    public static short b;
    public static short c;
    private static af a;
    private static Vector c;
    private static o a;
    private static z a;
    private static b a;
    private static ae a;
    private static ar a;
    public static f a;
    public static ad a;
    private static h a;
    public static i a;
    private static i e;
    private static i f;
    public static i b;
    public static i c;
    private static d a;
    private static p a;
    public static short d;
    public static boolean a;
    public static int a;
    public static Vector a;
    static int[] a;
    static int[] b;
    public static boolean b;
    static int b;
    static short e;
    static short f;
    private static boolean h;
    private static boolean i;
    private static i g;
    private static ac a;
    private static Vector d;
    private static String[] a;
    private short j;
    private short k = 1001;
    private static boolean j;
    private short l = 1002;
    private byte e;
    private byte f;
    private static Player a;
    public static String a;
    private static boolean k;
    public static byte c;
    private static VolumeControl a;
    private static byte g;
    int c;
    public static boolean c;
    public static boolean d;
    public static short g;
    r[] a;
    r[] b;
    r[] c = 0;
    byte[] a;
    int d;
    int e;
    int f;
    int g;
    public static i d;
    public static am a;
    public static Vector b;
    public static byte d;
    public static boolean e;
    private static short m;
    static short h;
    static short i;
    int h = 0xFFFFFF;
    static long a;
    static int i;
    static int j;
    public static boolean f;
    public static boolean g;

    public af() {
        this.m = 1101;
        this.n = 1201;
        this.o = 1301;
        this.p = 1501;
        this.q = 1560;
        this.r = 1701;
        this.setFullScreenMode(true);
        b = (short)240;
        c = (short)320;
        this.a();
        a = h.a();
        a.a(this, "main");
        a = new d();
        a.a(a, "temp");
        a = new f(b, b);
        a.a(a, "map");
        a.h(1201);
        a.a(this);
        a = new p();
        a.a(a, "event");
        a = new ar(b, c);
        a.h(1560);
        a.a(this);
        a.a(a, "bm");
        a = new ad(b, c, this);
        a.a(176, 208);
        a.h(1701);
        a.a(this);
        a.a(a, "note");
        a = new b(b, c);
        a.h(1301);
        a.a(this);
        c = new Vector();
        a = this;
        i i2 = j.a("/gamess/begin.s", this);
        i2.a("main");
        f.r();
    }

    public void a() {
        a a2 = j.a("/config.ini");
        int n2 = 20;
        ap.a = new int[n2];
        for (int i2 = n2 - 1; i2 > -1; --i2) {
            ap.a[i2] = a2.a("" + i2, 0);
        }
        t.a = a2.a("isSay", 1) == 1;
        t.b = a2.a("isDead", 1) == 1;
        t.c = a2.a("isMinus", 1) == 1;
        t.d = true;
    }

    private void u() {
        int n2;
        for (n2 = 0; n2 < 3; ++n2) {
            t.a[n2] = 185 + n2;
        }
        for (n2 = 3; n2 < t.a.length - 1; ++n2) {
            t.a[n2] = 40 + (n2 - 3);
        }
        t.a[t.a.length - 1] = 17;
    }

    public static void b() {
        a.a();
    }

    public static af a() {
        return a;
    }

    public void c() {
        if (a == null) {
            a = new Thread(this);
            a.start();
        }
    }

    public static void a(String string) {
        t.a(string, a, (int)b, (int)b, a);
    }

    protected void paint(Graphics graphics) {
        int n2;
        graphics.setColor(0);
        graphics.fillRect(0, 0, (int)b, (int)c);
        graphics.setFont(a);
        for (int i2 = n2 = c.size() - 1; i2 >= 0; --i2) {
            v v2 = (v)c.elementAt(i2);
            if (!v2.J) continue;
            v2.d(graphics);
        }
        this.c(graphics);
        af.a(graphics);
        this.b(graphics);
        j.a(graphics);
        if (z.b) {
            graphics.setColor(0);
            graphics.fillRect(0, 0, (int)b, (int)c);
            if (!af.a(graphics, z.c, z.d, z.e, 5, 0)) {
                z.a = true;
            }
        }
        this.a(graphics, e, f);
        if (b.b) {
            a.d(graphics);
        }
        if (a != null && !ae.b && af.a.A == 1) {
            if (a != null) {
                a.a();
                a.a(graphics);
            }
            if (ae.a) {
                if (e != null) {
                    e.a(true);
                    e = null;
                    af.r();
                }
                if (af.a.c) {
                    a = null;
                }
            }
        }
    }

    public static void d() {
        a = null;
        b = null;
    }

    public static void a(int n2) {
        if (a == null) {
            Image image = j.a(n2);
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            a = new int[n3 * n4];
            image.getRGB(a, 0, n3, 0, 0, n3, n4);
            b = new int[a.length];
            System.arraycopy(a, 0, b, 0, a.length);
            int n5 = 0;
            while (n5 < a.length) {
                int n6 = n5++;
                b[n6] = b[n6] & 0xFFFFFF;
            }
        }
    }

    public static boolean a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        if (a == null) {
            af.a(n2);
        }
        boolean bl = false;
        int n7 = j.b(n2);
        int n8 = j.a(n2);
        for (int i2 = 0; i2 < a.length; ++i2) {
            int n9 = (b[i2] & 0xFF000000) >>> 24;
            int n10 = (a[i2] & 0xFF000000) >>> 24;
            if (n9 >= n10) continue;
            af.b[i2] = n9 + n5 << 24 | b[i2] & 0xFFFFFF;
            bl = true;
        }
        if (b != null) {
            graphics.drawRGB(b, 0, n7 - n6, n3, n4, n7, n8, true);
        }
        return bl;
    }

    private void b(Graphics graphics) {
        if (h) {
            int n2;
            boolean bl = false;
            if (!i && ap.b(2)) {
                bl = true;
            }
            this.j = (short)(this.j - 2);
            int n3 = d.size();
            if (this.j + a * n3 < this.l + a) {
                if (j) {
                    bl = true;
                } else if (a.c() == this.f) {
                    bl = true;
                } else {
                    this.l = (short)-1000;
                    this.e = (byte)(this.e + 1);
                    if (this.e != 1) {
                        a.a(a.c() + 1);
                    } else {
                        this.a(this.e, a[this.e]);
                    }
                }
            }
            if (bl) {
                if (g != null) {
                    g.a(true);
                    g = null;
                }
                h = false;
                j = false;
                a = null;
                j.c(151);
                d.removeAllElements();
                return;
            }
            j.a((byte)1, 0, 0, b, c, true, 20, 0, 2000);
            if (this.e > 0 && a != null) {
                j.a((byte)1, b / 2, c / 2 - 95, 160, 90, true, 17, 14007390, 2000);
                n2 = 15;
                a.a();
                a.a(b / 2, c / 2 + n2, 2000);
                if (a.c() % 2 == 1 && a.b()) {
                    a.a(a.c() + 1);
                    this.a(this.e, a[this.e]);
                }
            }
            n3 = d.size();
            n2 = this.l + (a + 1) * 3;
            for (int i2 = n3 - 1; i2 >= 0; --i2) {
                String string = (String)d.elementAt(i2);
                int n4 = this.j + (a + 1) * i2;
                int n5 = n4 <= n2 ? 0xFFFFFF - 0x111111 * Math.min((n2 - n4) / 3, 15) : 0xFFFFFF;
                j.a(string, b / 2, n4, 0, (int)this.l, (int)b, (int)this.k, 17, n5, 2000);
            }
            if (!i) {
                j.a("0\u952e\u8df3\u8fc7", b - 2, c - 2, 40, 0xFFFFFF, 2000);
            }
        }
    }

    private void c(Graphics graphics) {
        if (e) {
            if (b.size() <= 0) {
                return;
            }
            if (a != null) {
                a.c(graphics, i, h, m, (Integer)b.elementAt(d * 2 + 1) + 10);
            } else {
                graphics.setColor(0);
                graphics.fillRect((int)i, (int)h, (int)m, a + 10);
            }
            t.a((String)b.elementAt(d * 2), b / 2, h + 5, 170, 17, this.h);
        }
    }

    public static void a(int n2, int n3) {
        b = true;
        b = 300;
        e = (short)n2;
        f = (short)n3;
    }

    private void a(Graphics graphics, int n2, int n3) {
        if (!b || Math.abs(b) > 400) {
            b = false;
            return;
        }
        if (b >= 150 && b <= 170) {
            a = (short)200;
            b -= 5;
        } else {
            a = (short)80;
            b -= 30;
        }
        for (int i2 = 0; i2 < 12; ++i2) {
            if (i2 == 0 || i2 == 6) continue;
            int n4 = i2 * 30;
            int n5 = t.a(1000 * n4 / 360) * b / 1000;
            int n6 = t.b(1000 * n4 / 360) * b / 1000;
            if (Math.abs(n5) < 5 || Math.abs(n6) < 5) continue;
            graphics.setColor(0xFFCCCC);
            graphics.drawLine(n2 + n5 / 2, n3 + n6 / 2, n5 + n2, n6 + n3);
            graphics.drawLine(n2 + n5 / 2, n3 + n6 / 2, n5 + n2 + 2, n6 + n3 + 3);
            graphics.drawLine(n2 + n5 / 2, n3 + n6 / 2, n5 + n2 + 1, n6 + n3 + 3);
            graphics.setColor(0xFFFFFF);
            graphics.drawLine(n2 + n5 / 2, n3 + n6 / 2, n5 + n2 + 1, n6 + n3 + 1);
            graphics.drawLine(n2 + n5 / 2, n3 + n6 / 2, n5 + n2 + 2, n6 + n3 + 2);
        }
    }

    private void a(int n2, String string) {
        if (n2 == 0) {
            this.l = (short)20;
            this.j = (short)(c - 20);
            this.k = (short)(c - 40);
        } else {
            this.l = (short)(c / 2 + 30);
            this.j = (short)(c - 20);
            this.k = (short)(c / 2 - 50);
        }
        d = new Vector();
        t.a(string, b, d);
    }

    public static void a(String string, int n2) {
        if (string == null || string.equals("")) {
            return;
        }
        if (a != null) {
            try {
                a.stop();
                a.close();
                a = null;
            }
            catch (MediaException mediaException) {
                mediaException.printStackTrace();
            }
        }
        a = string;
        g = (byte)n2;
        k = true;
    }

    public static void b(int n2) {
        if (n2 != 0) {
            c = (byte)n2;
            if (a != null) {
                a.setLevel(n2);
            } else {
                k = true;
            }
        } else {
            af.c(0);
        }
    }

    public static void c(int n2) {
        try {
            if (a != null) {
                a.close();
                a = null;
                a = null;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        c = (byte)n2;
        k = false;
    }

    public void run() {
        while (true) {
            long l2 = System.currentTimeMillis();
            try {
                if (k && c != 0) {
                    InputStream inputStream = this.getClass().getResourceAsStream(a);
                    a = Manager.createPlayer((InputStream)inputStream, (String)"audio/midi");
                    if (a.getState() == 100) {
                        a.realize();
                    }
                    if (a.getState() == 200) {
                        a.prefetch();
                    }
                    a.setLoopCount((int)g);
                    a.start();
                    a = (VolumeControl)a.getControl("VolumeControl");
                    a.setLevel((int)c);
                    k = false;
                }
            }
            catch (MediaException mediaException) {
            }
            catch (IOException iOException) {
                // empty catch block
            }
            this.e();
            this.repaint();
            b = System.currentTimeMillis() - l2;
            if (b < (long)a) {
                try {
                    c = (long)a - b - 2L;
                    if (c < 0L) {
                        c = 0L;
                    }
                    Thread.sleep(c);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
            } else if (b > (long)a) {
                // empty if block
            }
            if (BeginMidlet.c) {
                if (BeginMidlet.a) {
                    this.g();
                }
                BeginMidlet.a().c();
                if (!BeginMidlet.a) continue;
                af.c(0);
                BeginMidlet.a().b();
                continue;
            }
            if (!BeginMidlet.a) continue;
            af.c(0);
            this.g();
            BeginMidlet.a().b();
        }
    }

    public void keyPressed(int n2) {
        ap.a |= 1;
        for (int i2 = ((int[])(ap.a &= 0xFFFFFFFE)).length - 1; i2 > 0; --i2) {
            if (ap.a[i2] != n2) continue;
            ap.a |= 1 << i2;
            break;
        }
    }

    public void keyReleased(int n2) {
        this.c = n2;
        for (int i2 = ((int[])(ap.a |= 1)).length - 1; i2 > 0; --i2) {
            if (ap.a[i2] != n2) continue;
            ap.a &= ~(1 << i2);
            break;
        }
    }

    public void e() {
        if (BeginMidlet.b) {
            if (--j < 0 && ap.b()) {
                BeginMidlet.b = false;
                af.a(a, -1);
                af.p();
                ap.a = 0;
            }
            return;
        }
        af.b();
        if (ae.a) {
            for (int i2 = c.size() - 1; i2 >= 0; --i2) {
                v v2 = (v)c.elementAt(i2);
                if (v2.K) {
                    v2.u();
                }
                if (i2 != 0 || !v2.L || b.b) continue;
                v2.b();
            }
        }
        if (e) {
            af.f();
        }
        if (b.b) {
            a.d();
            a.b();
        }
    }

    public static void f() {
        if (i != 0 && System.currentTimeMillis() - a >= (long)i) {
            a = System.currentTimeMillis();
            af.p();
        }
        if (System.currentTimeMillis() - a >= (long)j && ap.b(131136)) {
            a = System.currentTimeMillis();
            af.p();
        }
    }

    public static void a(v v2) {
        c.removeElement(v2);
    }

    public static void b(v v2) {
        if (c.contains(v2)) {
            c.removeElement(v2);
        }
        c.insertElementAt(v2, 0);
    }

    public static boolean a(v v2) {
        return c.contains(v2);
    }

    public void g() {
        Thread.yield();
    }

    public void d(int n2) {
        if (a == null) {
            a = new ae();
        }
        a.a(n2, 8000);
        af.q();
    }

    public void h() {
        if (a == null) {
            a = new ar(b, c);
            a.h(1560);
            a.a(this);
            a.a(a, "bm");
        }
        a.a();
        ae.b = true;
        af.b(a);
    }

    public static void i() {
        a.a();
        ad.b = 1;
        af.q();
        af.b(a);
    }

    public static void a(int n2, int n3, int n4) {
        a.a();
        a.a(n2, n3, n4);
        af.q();
        af.b(a);
    }

    public static void j() {
        c = new Vector();
    }

    public void b(String string) {
        a.e();
        String[] stringArray = t.a(string, ',');
        a.b(t.a(stringArray) + 16, Math.max(20, a + 2));
        a.a((b - af.a.a) / 2, (c - af.a.b * stringArray.length) / 2);
        a.a(stringArray);
        b.c = (byte)8;
        b.e = (byte)2;
    }

    public void a(String string, int n2, int n3, boolean bl) {
        if (n2 != -1) {
            d = true;
            g = (short)n2;
            a.b(g, n3);
        } else {
            d = false;
        }
        a.a();
        if (b.a == null) {
            b.a = j.a("/ui/next.sprite", "/ui/next.png");
        }
        int n4 = 0;
        n4 = c - b.b * 3 - 5 - 16;
        if (bl) {
            n4 = 5;
        }
        a.a(4, n4, b - 8, b.b * 3 + 16, 3);
        a.a(string);
        b.c = (byte)8;
        b.e = 1;
        a.f();
        af.q();
    }

    public void k() {
        if (a == null) {
            a = new o(b, b);
            a.h(1001);
            a.a(this);
        }
        af.b(a);
    }

    public static void l() {
        af.a.B = (short)10;
        af.b(a);
        a = (short)80;
    }

    public void m() {
        if (a == null) {
            a = new z(b, b);
            a.h(1101);
            a.a(this);
            a.a(a, "menu");
        }
        af.a("/music/menu.mid", -1);
        a.a();
        af.j();
        af.b(a);
    }

    public void a(int n2, int n3, int n4, String string) {
        if (n2 == 1001) {
            if (f != null) {
                f.a(true);
            }
        } else if (n2 == 1002) {
            if (f != null) {
                f.a(true);
                f = null;
            }
            af.a(a);
            a.c();
            a = null;
        } else if (n2 == 1101) {
            a.c();
            this.u();
            if (n3 == 0) {
                af.a(a);
            }
        } else if (n2 == 1301) {
            if (a != null) {
                a.a(true);
            }
            if (n3 == 1) {
                if (d) {
                    if (g == 0) {
                        f.a.d(null);
                    } else {
                        al al2 = (al)f.a((int)g, f.a);
                        if (al2 != null) {
                            al2.d(null);
                        }
                    }
                    d = false;
                }
            } else {
                d = (short)n4;
            }
            af.r();
            b.c();
        } else if (n2 == 1501) {
            if (e != null) {
                e.a(true);
            }
        } else if (n2 == 1560) {
            af.a(a);
        } else if (n2 == 1701) {
            af.a(a);
            a.g();
            if (n3 == 1) {
                this.m();
            } else if (n3 == 6) {
                if (b != null) {
                    b.a(true);
                    b = null;
                }
            } else if (n3 == 8 && c != null) {
                c.a(true);
                c = null;
            }
            af.r();
        }
    }

    public void n() {
        a.p();
        f.r();
        r.c();
        f.g.removeAllElements();
        f.h.removeAllElements();
        p.a();
        f.c = false;
        f.d = false;
        f.e = false;
        f.f = false;
    }

    public void a(i i2, String string) {
        if (string.equals("say")) {
            if (!t.a) {
                return;
            }
            a = i2;
            a.a(false);
            int n2 = i2.e();
            int n3 = i2.e();
            String string2 = i2.a();
            this.a(string2, n3, n2, false);
        } else if (string.equals("sayUp")) {
            if (!t.a) {
                return;
            }
            a = i2;
            a.a(false);
            int n4 = i2.e();
            int n5 = i2.e();
            String string3 = i2.a();
            this.a(string3, n5, n4, true);
        } else if (string.equals("return")) {
            if (a != null) {
                a.a();
            }
        } else if (string.equals("showMap")) {
            af.l();
        } else if (string.equals("toSelect")) {
            a = i2;
            a.a(false);
            String string4 = i2.a();
            this.b(string4);
            af.q();
        } else if (string.equals("toSelectSay")) {
            a = i2;
            a.a(false);
            String string5 = i2.a();
            String string6 = i2.a();
            this.b(string5);
            this.a(string6, -1, 0, false);
            b.e = (byte)3;
        } else if (string.equals("getSelect")) {
            i2.g(d);
        } else if (string.equals("toEffect")) {
            e = i2;
            e.a(false);
            int n6 = i2.e();
            this.d(n6);
        } else if (string.equals("clearScript")) {
            t.a(i2);
        } else if (string.equals("initGame")) {
            this.n();
        } else if (string.equals("toBigMap")) {
            i2.a(false);
            a.n();
            af.a(a);
            ar.a = i2;
            this.h();
        } else if (string.equals("addSpriteLogo")) {
            int n7 = i2.e();
            a.h(n7);
            String string7 = i2.a();
            String string8 = i2.a();
            a.a(j.a(string8, string7), b / 2, c / 2 + 25);
            i2.a(false);
            f = i2;
        } else if (string.equals("addImageLogo")) {
            int n8 = i2.e();
            a.h(n8);
            int n9 = i2.e();
            String string9 = i2.a();
            a.a(j.a(string9), b / 2, c / 2, n9);
            i2.a(false);
            f = i2;
        } else if (string.equals("addMusicLogo")) {
            int n10 = i2.e();
            a.h(n10);
            a.a();
            i2.a(false);
            f = i2;
        } else if (string.equals("setLogoBgColor")) {
            int n11 = i2.e();
            int n12 = i2.e();
            int n13 = i2.e();
            a.a(n13, n12, n11);
        } else if (string.equals("toLogo")) {
            f = i2;
            this.k();
        } else if (string.equals("toMenu")) {
            String string10;
            a = null;
            z.a = string10 = i2.a();
            this.m();
        } else if (string.equals("loadMusic")) {
            af.a(i2.a(), -1);
        } else if (string.equals("gameExit")) {
            BeginMidlet.a();
            BeginMidlet.a();
        } else if (string.equals("toCue")) {
            boolean bl = i2.a();
            int n14 = i2.e();
            int n15 = i2.e();
            String string11 = i2.a();
            af.a(string11, n15, n14);
            if (!bl) {
                i2.a(false);
                d = i2;
            }
        } else if (string.equals("gainProp")) {
            int n16 = i2.e();
            int n17 = i2.e();
            int n18 = i2.e();
            int n19 = i2.e();
            r r2 = r.a(n19, n18, n17);
            int n20 = 0;
            for (int i3 = 0; i3 < n16; ++i3) {
                if (!r.c(r2)) continue;
                f.a(r2, true);
                ++n20;
            }
            i2.g(n20);
        } else if (string.equals("removeProp")) {
            int n21 = i2.e();
            int n22 = i2.e();
            int n23 = i2.e();
            for (int i4 = 0; i4 < n21; ++i4) {
                r.a(n23, n22);
            }
        } else if (string.equals("addEquip")) {
            int n24 = i2.e();
            int n25 = i2.e();
            int n26 = i2.e();
            int n27 = i2.e();
            r r3 = r.a(n27, n26, n25);
            r.a(r3, n24);
            r.b(r3);
        } else if (string.equals("addMoney")) {
            int n28 = i2.e();
            r.a(n28);
        } else if (string.equals("minusMoney")) {
            int n29 = i2.e();
            r.a(-n29);
        } else if (string.equals("getMoney")) {
            i2.g(r.c);
        } else if (string.equals("bagIsFull")) {
            i2.b(r.a());
        } else if (string.equals("getPropSurplus")) {
            i2.g(r.a());
        } else if (string.equals("getPropNum")) {
            int n30 = i2.e();
            int n31 = i2.e();
            i2.g(r.a(n31, n30));
        } else if (string.equals("randomNum")) {
            int n32 = i2.e();
            int n33 = i2.e();
            i2.g(t.a(n33, n32));
        } else if (string.equals("toBuyMenu")) {
            boolean bl = i2.a();
            int n34 = i2.e();
            int n35 = i2.e();
            int n36 = i2.e();
            af.a(n36, n35, n34);
            if (bl) {
                b = null;
            } else {
                b = i2;
                i2.a(false);
            }
        } else if (string.equals("toDepotMenu")) {
            boolean bl = i2.a();
            a.a();
            a.h();
            af.b(a);
            if (!bl) {
                c = i2;
                i2.a(false);
            } else {
                c = null;
                ad.f = true;
            }
        } else if (string.equals("toNoteMenu")) {
            af.o();
        } else if (string.equals("addDepot")) {
            int n37 = i2.e();
            int n38 = i2.e();
            int n39 = i2.e();
            r r4 = r.a(n39, n38, n37);
            r.a(r4);
        } else if (string.equals("isHaveEquip")) {
            int n40 = i2.e();
            int n41 = i2.e();
            for (int i5 = 0; i5 < r.c.length; ++i5) {
                if (r.c[i5] == null || r.c[i5].a != n41 || r.c[i5].s != n40) continue;
                i2.b(true);
                return;
            }
            i2.b(false);
        } else if (string.equals("saveProp")) {
            r.d = true;
            this.a = r.b;
            this.b = r.c;
            this.c = r.a;
            this.a = f.a.b;
            this.d = r.c;
            this.f = r.f;
            this.e = r.e;
            this.g = r.g;
            r.b = new r[18];
            r.c = new r[2];
            r.a = new r[18];
            f.a.b = new byte[2];
            r.c = 0;
            r.f = 0;
            r.e = 0;
            r.g = 0;
        } else if (string.equals("revertProp")) {
            r.d = false;
            r.b = this.a;
            r.c = this.b;
            r.a = this.c;
            f.a.b = this.a;
            r.c = this.d;
            r.f = this.f;
            r.e = this.e;
            r.g = this.g;
            this.a = null;
            this.b = null;
            this.c = null;
            this.a = null;
        } else if (string.equals("clearProp")) {
            r.a = new r[r.n];
            r.b = new r[r.m];
            r.c = new r[2];
            r.c = 0;
            r.e = 0;
            r.f = 0;
            r.g = 0;
            r.b[0] = r.a(5, 0, 0);
            r.b[1] = r.a(6, 0, 0);
        } else if (string.equals("enlargeProp")) {
            r.d(i2.e());
            a.q();
        } else if (string.equals("addGameNum")) {
            int n42 = i2.e();
            r.f = (byte)(r.f + n42 * 6);
            r.d(n42);
            a.q();
        } else if (string.equals("setMoneyLimit")) {
            int n43;
            r.b = i2.e();
            for (n43 = 0; n43 < r.m; ++n43) {
                if (r.b[n43] == null || r.b[n43].a != 4) continue;
                r.b[n43] = null;
            }
            n43 = r.c;
            r.c = 0;
            r.f = 0;
            r.a(n43);
            a.q();
        } else if (string.equals("getMoneyLimit")) {
            i2.g(r.b);
        } else if (string.equals("setStart")) {
            int n44 = i2.e();
            a = new String[n44];
            for (int i6 = n44 - 1; i6 >= 0; --i6) {
                af.a[i6] = i2.a();
            }
            String string12 = i2.a();
            String string13 = i2.a();
            a = j.a(string13, string12);
            this.f = (byte)4;
            this.e = 1;
            this.a(this.e, a[this.e]);
            h = true;
            i = false;
            g = i2;
            g.a(false);
        } else if (string.equals("subtitles")) {
            a = new String[1];
            af.a[0] = i2.a();
            this.e = 0;
            this.a(0, a[0]);
            h = true;
            i = false;
            j = true;
            g = i2;
            g.a(false);
        } else if (string.equals("setOver")) {
            int n45 = i2.e();
            a = new String[n45];
            for (int i7 = n45 - 1; i7 >= 0; --i7) {
                af.a[i7] = i2.a();
            }
            String string14 = i2.a();
            String string15 = i2.a();
            a = j.a(string15, string14);
            a.a(6);
            this.f = (byte)(a.d() - 1);
            i = true;
            this.e = 1;
            this.a(this.e, a[this.e]);
            h = true;
            g = i2;
            g.a(false);
        } else if (string.equals("gridNum")) {
            i2.g(r.m / 6);
        } else if (string.equals("getGameNum")) {
            i2.g(r.f / 6);
        } else if (string.equals("setMoneyMultiple")) {
            r.h = (byte)i2.e();
            a.q();
        } else if (string.equals("setExpMultiple")) {
            r.g = (byte)i2.e();
            f.q();
        } else if (string.equals("getMoneyMultiple")) {
            i2.g(r.h);
        } else if (string.equals("getExpMultiple")) {
            i2.g(r.g);
        } else if (string.equals("setDropMultiple")) {
            r.i = (byte)i2.e();
            f.q();
        } else if (string.equals("getDropMultiple")) {
            i2.g(r.i);
        } else if (string.equals("getMoneyMax")) {
            i2.g(r.d);
        } else if (string.equals("getEquipMax")) {
            i2.b(r.a);
        } else if (string.equals("setEquipMax")) {
            r.a = i2.a();
            f.q();
        } else if (string.equals("getMinMoney")) {
            i2.g(r.f);
        } else if (string.equals("getRevert")) {
            i2.b(r.b);
        } else if (string.equals("setRevert")) {
            r.b = i2.a();
            f.q();
        } else if (string.equals("getNum")) {
            i2.g(99999);
        }
    }

    public static void o() {
        if (!c.contains(a)) {
            a.a();
            a.k();
            af.b(a);
            af.q();
        }
    }

    public static void a(String string, int n2, int n3) {
        String string2;
        if (b.size() > 1 && (string2 = (String)b.elementAt(b.size() - 2)).equals(string)) {
            return;
        }
        e = true;
        af.c(string);
        a = System.currentTimeMillis();
        i = n2;
        j = n3;
    }

    public static void p() {
        if ((d = (byte)(d + 1)) >= b.size() / 2) {
            e = false;
            d = 0;
            b.removeAllElements();
        }
        if (d != null) {
            d.a(true);
            d = null;
        }
    }

    public static void c(String string) {
        h = (short)(c / 2 - 24);
        i = (short)((b - m) / 2);
        if (a == null) {
            a = new am();
            a.a("/ui/k5.ini");
        }
        int n2 = string.length();
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 < n2 - 2) {
                if (string.substring(i2, i2 + 2).equals("/n")) {
                    if ((i2 += 2) < n2 - 3) {
                        n3 = a.stringWidth(string.substring(i2 + 2, i2 + 3));
                    }
                    ++n4;
                }
                if (string.substring(i2, i2 + 2).equals("/m")) {
                    if ((i2 += 2) < n2 - 3) {
                        n3 = a.stringWidth(string.substring(i2 + 2, i2 + 3));
                    }
                    ++n4;
                }
            }
            if ((n3 += a.stringWidth(string.substring(i2, i2 + 1))) >= 170) {
                n3 = a.stringWidth(string.substring(i2, i2 + 1));
                ++n4;
            }
            if (i2 != n2 - 1) continue;
            ++n4;
            break;
        }
        b.addElement(string);
        b.addElement(new Integer(n4 * (a + 1)));
    }

    public static void q() {
        if (!g) {
            c = f.r;
            f.r = false;
            g = true;
        }
    }

    public static void r() {
        if (g) {
            f.r = c;
            g = false;
        }
    }

    public static void d(String string) {
        af.c(string);
        f = true;
        af.q();
    }

    public static void a(boolean bl) {
        f = false;
        b.removeAllElements();
        if (bl) {
            af.r();
        }
    }

    public static void a(Graphics graphics) {
        if (!f) {
            return;
        }
        int n2 = (Integer)b.elementAt(1) + 10 + a + 4;
        if (a != null) {
            a.c(graphics, i, h, m, n2);
        }
        t.a((String)b.elementAt(d * 2), b / 2, h + 5, 170, 17, 0xFFFFFF);
        j.a("\u786e\u5b9a", i + 5, h + n2 - 3, 36, 0xFFFFFF, 2000);
        j.a("\u53d6\u6d88", i + m - 5, h + n2 - 3, 40, 0xFFFFFF, 2000);
    }

    public void s() {
    }

    public void t() {
        if (ad.b != 9 && !BeginMidlet.b) {
            BeginMidlet.b = true;
            d = null;
            d = 0;
            b.removeAllElements();
            ap.a = 0;
            af.a("\u6682\u505c", 0, 5);
            af.c(c);
        }
    }

    public void showNotify() {
        this.s();
    }

    public void hideNotify() {
        this.t();
    }

    static {
        a = Font.getFont((int)0, (int)0, (int)8);
        a = (byte)a.getHeight();
        b = (byte)a.stringWidth("\u5bbd");
        a = true;
        a = 0;
        a = new Vector();
        b = false;
        b = 300;
        a = "";
        k = false;
        b = new Vector();
        m = (short)176;
        h = 0;
        i = 0;
        g = false;
    }
}

