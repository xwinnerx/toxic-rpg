/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class o
extends v {
    private static byte a;
    public static Image a;
    private static short a;
    private static short b;
    private static short c;
    public static ac a;
    private static byte b;
    private short d;
    private short e;
    private short f;

    public o(int n2, int n3) {
        super(n2, n3);
    }

    public void a(Image image, int n2, int n3, int n4) {
        a = 1;
        a = image;
        a = (short)n2;
        b = (short)n3;
        c = (short)n4;
        if (image == null) {
            a = 0;
        }
    }

    public void a() {
        a = (byte)3;
    }

    public void a(ac ac2, int n2, int n3) {
        a = ac2;
        a = (short)n2;
        b = (short)n3;
        b = (byte)(a.g() - 1);
        a = (byte)2;
        if (ac2 == null) {
            a = 0;
        }
    }

    public void a(int n2, int n3, int n4) {
        this.d = (short)n2;
        this.e = (short)n3;
        this.f = (short)n4;
    }

    public void b() {
        if (a == 3) {
            if (ap.b(262144)) {
                af.c = (byte)50;
                this.a.a(this.h, 0, 0, null);
            } else if (ap.b(524288)) {
                af.c = 0;
                this.a.a(this.h, 0, 0, null);
            }
        }
    }

    public void c() {
        a = null;
        a = null;
    }

    public void d() {
        if (a == 1) {
            if ((c = (short)(c - 1)) < 0) {
                this.a.a(this.h, 0, 0, null);
            }
        } else if (a == 2) {
            a.a();
            if (a.e() >= b) {
                this.a.a(this.h, 0, 0, null);
            }
        } else if (a == 3) {
            // empty if block
        }
    }

    public void b(Graphics graphics) {
    }

    public void c(Graphics graphics) {
        graphics.setClip(0, 0, (int)af.b, (int)af.c);
        graphics.setColor((int)this.d, (int)this.e, (int)this.f);
        graphics.fillRect(0, 0, (int)af.b, (int)af.c);
        if (a == 1) {
            graphics.drawImage(a, (int)a, (int)b, 3);
        } else if (a == 2) {
            a.b(a, b);
        } else if (a == 3) {
            graphics.setColor(-1);
            graphics.drawString("http://zelew.com\u6cfd\u4e50\u7834\u89e3\u5206\u4eab", af.b / 2, af.c / 2, 33);
            graphics.drawString("\u662f", 5, af.c - 5, 36);
            graphics.drawString("\u5426", af.b - 5, af.c - 5, 40);
        }
    }
}

