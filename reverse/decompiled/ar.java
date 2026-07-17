/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ar
extends v
implements y {
    private Vector a;
    private Vector b;
    private am a;
    private short[] a;
    private short[] b;
    private short[] c;
    private byte a;
    private short a;
    private short b;
    boolean a = new Vector();
    boolean b;
    public static i a;
    public static ac a;
    private byte b = new Vector();

    public ar(int n2, int n3) {
        super(n2, n3);
        this.a = new short[this.a];
        this.b = new short[this.a];
        this.a = new am();
        this.a.a("/ui/k6.ini");
        this.c = new short[]{87, 157, 107, 82, 28, 22, 162, 17, 178, 145, 27, 105};
    }

    public void b() {
        if (this.a) {
            return;
        }
        switch (this.A) {
            case 0: {
                break;
            }
            case 1: {
                int n2 = 12;
                if (ap.a(32800)) {
                    if (this.a <= 20) break;
                    this.a = (short)(this.a - n2);
                    break;
                }
                if (ap.a(65664)) {
                    if (this.a >= af.b - 20) break;
                    this.a = (short)(this.a + n2);
                    break;
                }
                if (ap.a(8200)) {
                    if (this.b <= 20) break;
                    this.b = (short)(this.b - n2);
                    break;
                }
                if (ap.a(16896)) {
                    if (this.b >= af.c - 20) break;
                    this.b = (short)(this.b + n2);
                    break;
                }
                if (!ap.b(131136) || this.b == -1) break;
                if (a != null) {
                    a.a(true);
                    a = null;
                }
                this.b = true;
            }
        }
    }

    public void a() {
        this.B = 0;
        this.i(0);
        this.a = false;
        this.b = false;
    }

    public void b(Graphics graphics) {
        switch (this.B) {
            case 0: {
                if (this.a == null) {
                    this.a = new am();
                    this.a.a("/ui/k6.ini");
                }
                j.a("/map.png");
                j.a("/hand.png");
                if (a == null) {
                    a = j.a("/yumao.sprite", "/yumao.png");
                }
                this.b = 0;
                this.a = this.a[this.b];
                this.b = this.b[this.b];
                this.a = false;
                this.b = false;
                break;
            }
            case 5: {
                j.a(77);
                int n2 = this.a.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    int n3 = (Integer)this.a.elementAt(i2);
                    j.a(n3);
                }
                break;
            }
            case 11: {
                this.A = 1;
            }
        }
        this.B = (byte)(this.B + 1);
        if (this.B > 11) {
            this.B = (byte)11;
        }
        j.a(170, af.b / 2, af.c - 10, 33);
        j.a((byte)1, af.b / 2 - 55, af.c - 18, this.B * 10, 2, true, 20, 5497087, 2000);
        j.a(af.b / 2 - 55, af.c - 18, af.b / 2 - 55 + this.B * 10, af.c - 18, 20, 1934065, 2000);
        String string = "" + (this.B * 9 + 1) + "%";
        t.a(0, string, af.b / 2 + 10, af.c - 30, 2000);
    }

    public void a(i i2, String string) {
        if (string.equals("getMapIndex")) {
            i2.g(this.b);
        } else if (string.equals("addMapIcon")) {
            String string2 = i2.a();
            int n2 = i2.e();
            String string3 = i2.a();
            if (this.a.size() < this.a) {
                this.a[this.a.size()] = this.c[n2 * 2];
                this.b[this.a.size()] = this.c[n2 * 2 + 1];
                short s2 = j.a(string3);
                this.a.addElement(new Integer(s2));
                this.b.addElement(string2);
            }
        }
    }

    public void d() {
        if (this.a) {
            return;
        }
        this.b = (byte)-1;
        int n2 = this.a.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!t.a(this.a, this.b, 20, 20, this.a[i2], this.b[i2], 60, 40)) continue;
            this.b = (byte)i2;
            break;
        }
    }

    public void c(Graphics graphics) {
        if (this.a) {
            return;
        }
        j.a(77, af.b / 2, 0, 17);
        int n2 = this.a.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = (Integer)this.a.elementAt(i2);
            if (i2 == this.b) {
                j.a(n3, this.a[i2] - 10, this.b[i2] - 10, 0, 0, 2001);
                continue;
            }
            a.a();
            a.a(this.a[i2] + 10, this.b[i2] + 50, 2000);
        }
        if (this.b != -1) {
            this.a.c(graphics, this.a[this.b] - 14, this.b[this.b] - 14, 86, 56);
        }
        j.a(35, (int)this.a, (int)this.b, 0, 0, 2001);
        this.a.c(graphics, 0, 260, af.b, 60);
        if (this.b != -1) {
            String string = (String)this.b.elementAt(this.b);
            t.a(string, 8, 265, af.b - 16, 50, 20, 0xFFFFFF);
        }
        if (this.b) {
            this.a = true;
            this.c();
            af.a(this);
        }
    }

    public void c() {
        this.a = new Vector();
        this.b = new Vector();
        j.c(77);
        int n2 = this.a.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = (Integer)this.a.elementAt(i2);
            j.c(n3);
        }
        this.a = null;
        a = null;
    }
}

