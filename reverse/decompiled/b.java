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
public class b
extends v {
    public static am a;
    public static ac a;
    public static final byte a;
    public static final byte b;
    private short c;
    private short d;
    private short e;
    private short f;
    private static byte g;
    private static byte h;
    private static byte i;
    private static byte[] a;
    private static char[] a;
    private static String a;
    private static byte j;
    private static byte k;
    private byte l = (byte)8;
    public static byte c;
    public static final int[] a;
    private byte[] b;
    public static byte d;
    public static byte e;
    public static boolean a;
    public static boolean b;
    public static boolean c;
    private static Vector c;
    private static am b;
    private short g;
    private short h;
    public short a;
    public short b;
    private byte m;
    public static Vector a;
    public static Vector b;
    static byte f;
    static int a;
    static boolean d;

    public void a(int n2, int n3, int n4, int n5, int n6) {
        this.c = (short)n2;
        this.d = (short)n3;
        this.e = (short)n4;
        this.f = (short)n5;
        g = (byte)n6;
    }

    public void a(String string) {
        int n2;
        c = false;
        b = true;
        d = false;
        j = (byte)((this.e - this.l * 2) / a);
        int n3 = string.indexOf(65306);
        if (n3 != -1) {
            a = string.substring(0, n3);
            string = string.substring(n3 + 1, string.length());
        } else {
            a = null;
        }
        StringBuffer stringBuffer = new StringBuffer(string);
        int n4 = stringBuffer.length();
        int[] nArray = new int[n4];
        for (int i2 = n4 - 1; i2 >= 0; --i2) {
            nArray[i2] = -1;
            if (stringBuffer.charAt(i2) != '\\') continue;
            stringBuffer.deleteCharAt(i2);
            nArray[i2] = -2;
            if (i2 + 1 >= n4) continue;
            nArray[i2 + 1] = -2;
            nArray[i2 + 2] = stringBuffer.charAt(i2) - 48;
            stringBuffer.deleteCharAt(i2);
        }
        Vector<Integer> vector = new Vector<Integer>();
        for (n2 = 0; n2 < n4; ++n2) {
            if (nArray[n2] == -2) continue;
            vector.addElement(new Integer(nArray[n2]));
        }
        this.b = new byte[vector.size()];
        n2 = -1;
        int n5 = 0;
        int n6 = this.b.length - 1;
        while (n5 < this.b.length) {
            this.b[n5] = ((Integer)vector.elementAt(n5)).byteValue();
            if (this.b[n5] != -1) {
                n2 = this.b[n5];
            } else {
                this.b[n5] = n2;
            }
            ++n5;
            --n6;
        }
        a = stringBuffer.toString().toCharArray();
        k = (byte)(a.length / j);
        if (a.length % j != 0) {
            k = (byte)(k + 1);
        }
        h = 1;
        i = 0;
        a = new byte[k];
    }

    public b(int n2, int n3) {
        super(n2, n3);
    }

    public void a() {
        if (a == null) {
            a = new am();
            a.a("/ui/k6.ini");
        }
    }

    public void a(Graphics graphics) {
        graphics.setClip(0, 0, (int)af.b, (int)af.c);
        int n2 = Math.min(i + h, k);
        int n3 = a[0];
        int n4 = i;
        int n5 = 0;
        while (n4 < n2) {
            for (int i2 = 0; i2 < a[n4]; ++i2) {
                if (n4 * j + i2 < this.b.length && this.b[n4 * j + i2] != -1) {
                    n3 = a[this.b[n4 * j + i2]];
                }
                graphics.setColor(n3);
                graphics.drawString("" + a[n4 * j + i2], this.c + this.l + i2 * a, this.d + this.l + n5 * b, 20);
                if (n4 * j + i2 < a.length - 1) continue;
                d = true;
                return;
            }
            ++n4;
            ++n5;
        }
        int n6 = n2 - 1;
        a[n6] = (byte)(a[n6] + 1);
        if (a[n2 - 1] >= j) {
            b.a[n2 - 1] = j;
            h = (byte)Math.min(h + 1, g);
        }
    }

    public void b() {
        if (c > 0 || c) {
            c = (byte)(c - 1);
            ap.a = 0;
            return;
        }
        switch (e) {
            case 1: {
                this.f();
                break;
            }
            case 2: {
                this.g();
                break;
            }
            case 3: {
                if (!d) {
                    this.f();
                    break;
                }
                if (!a) break;
                this.g();
                break;
            }
        }
    }

    private void f() {
        if (ap.b(131136) || ap.b(16896) || ap.b(8200) || ap.b(32800) || ap.b(65664)) {
            if (d) {
                if (e == 3) {
                    c = (byte)8;
                } else {
                    d = e;
                    e = (byte)4;
                }
            } else {
                try {
                    int n2 = i + h - 1;
                    if (n2 >= 0 && n2 < k) {
                        if (h == g && a[n2] >= j) {
                            if (i + g < k) {
                                i = (byte)(i + g);
                                h = 1;
                            }
                        } else if (h != g) {
                            h = g;
                            int n3 = Math.min(i + h, k);
                            for (int i2 = i; i2 < n3; ++i2) {
                                b.a[i2] = j;
                            }
                        }
                    }
                }
                catch (Exception exception) {
                    af.a(exception.toString());
                }
            }
        }
    }

    private void g() {
        if (ap.b(16896)) {
            this.m = (byte)(this.m + 1);
            if (this.m >= c.size()) {
                this.m = 0;
            }
        } else if (ap.b(8200)) {
            this.m = (byte)(this.m - 1);
            if (this.m < 0) {
                this.m = (byte)(c.size() - 1);
            }
        } else if (ap.b(131136)) {
            d = e;
            e = (byte)4;
        }
    }

    public static void c() {
        a.removeAllElements();
        b.removeAllElements();
        a = null;
        c.removeAllElements();
        b = false;
        j = 0;
        a = null;
        k = 0;
        a = new byte[0];
        h = 0;
        i = 0;
        a = false;
        e = 0;
    }

    public void d() {
        switch (e) {
            case 1: {
                ++a;
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                ++a;
                break;
            }
        }
    }

    public void b(Graphics graphics) {
        this.A = 1;
    }

    public void c(Graphics graphics) {
        if (c) {
            return;
        }
        switch (e) {
            case 1: {
                try {
                    if (a == null) break;
                    this.f(graphics);
                }
                catch (Exception exception) {
                    af.a("dug:" + exception.toString());
                }
                break;
            }
            case 2: {
                this.e(graphics);
                break;
            }
            case 3: {
                this.f(graphics);
                if (!d) break;
                if (!a) {
                    c = (byte)8;
                    a = true;
                }
                this.e(graphics);
                break;
            }
        }
        if (e == 4) {
            c = true;
            this.a.a((int)this.h, (int)d, (int)this.m, null);
            d = false;
        }
    }

    private void e(Graphics graphics) {
        int n2 = c.size();
        if (b != null) {
            b.d(graphics, this.g, this.h, this.a, n2 * this.b + 8, 2100);
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            String string = (String)c.elementAt(i2);
            if (i2 == this.m) {
                int n4 = j.b(202);
                int n5 = j.a(202);
                int n6 = (this.a - 8) / 2 + 1;
                int n7 = 0;
                int n8 = 0;
                if (n6 >= n4 - 1) {
                    n6 = n4 - 2;
                    n8 = (this.a - 8 - n6 * 2) / (n4 - 4) + 1;
                    n7 = n6;
                }
                int n9 = 4;
                j.a(202, this.g + 4, this.h + n9 + this.b * i2, 0, 0, n6, n5, 20, 0, 2100);
                for (int i3 = 0; i3 < n8; ++i3) {
                    j.a(202, this.g + 4 + n7, this.h + n9 + this.b * i2, 2, 0, n4 - 4, n5, 20, 0, 2100);
                    n7 += n4 - 4;
                }
                j.a(202, this.g + this.a - n6 - 4, this.h + n9 + this.b * i2, n4 - n6, 0, n6, n5, 20, 0, 2100);
                n3 = 0x400000;
            } else {
                n3 = 15856051;
                j.a(string, this.g + this.a / 2 + 1, this.h + i2 * this.b + 5, 17, 0, 2100);
            }
            j.a(string, this.g + this.a / 2, this.h + i2 * this.b + 4, 17, n3, 2100);
        }
    }

    private void f(Graphics graphics) {
        if (a != null) {
            a.d(graphics, this.c, this.d, this.e, this.f, 2100);
        } else {
            graphics.setClip((int)this.c, (int)this.d, (int)this.e, (int)this.f);
            graphics.setColor(0);
            graphics.fillRect((int)this.c, (int)this.d, (int)this.e, (int)this.f);
        }
        this.a(graphics);
        if (a != null) {
            a.a();
            a.a(this.c + this.e - 10, this.d + this.f - 8, 2100);
        }
        if (a != null) {
            a.d(graphics, this.c + 8, this.d - af.a - 2, af.a.stringWidth(a) + this.l * 4, b + this.l, 2100);
            j.a(a, this.c + this.l * 2 + 8, this.d - af.a + this.l / 2, 20, a[0], 2100);
        }
    }

    public void a(int n2, int n3) {
        this.g = (short)n2;
        this.h = (short)n3;
    }

    public void b(int n2, int n3) {
        this.a = (short)n2;
        this.b = (short)n3;
    }

    public static void e() {
        if (b == null) {
            b = new am();
            b = new am();
            b.a("/ui/k6.ini");
        }
        j.a(208);
        j.a(202);
    }

    public void a(String[] stringArray) {
        c = false;
        b = true;
        this.m = 0;
        if (stringArray == null) {
            af.a("addSelect wrong :null");
            return;
        }
        if (c != null) {
            c.removeAllElements();
        } else {
            c = new Vector();
        }
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            c.addElement(stringArray[i2]);
        }
    }

    static {
        a = (byte)(af.b + 1);
        b = (byte)(af.a + 2);
        a = new char[0];
        j = (byte)8;
        a = new int[]{0xFFFCCC, 0xFFFF00, 65535, 65280, 0xFF00FF, 0xC0C0C0, 65535, 0xFFFFFF, 0};
        c = new Vector();
        a = new Vector();
        b = new Vector();
        f = (byte)22;
    }
}

