/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class am {
    public byte a;
    private int a;
    public static byte b = 0;
    public static byte c = 1;
    public static byte d = (byte)2;
    public static byte e = (byte)3;
    public static byte f = 0;
    public static byte g = 1;
    public static byte h = (byte)2;
    public static byte i = (byte)3;
    public static byte j = 0;
    public static byte k = 1;
    public static byte l = (byte)2;
    public static byte m = (byte)3;
    public static byte n = (byte)4;
    public short[][] a;
    private short a;
    private short b;
    private short c;
    private short d;
    private short e;
    private short f;
    private short g;
    private short h;
    public short[][] b;
    private short i;
    private short j;
    private short k;
    private short l;
    public byte o = 1;
    public int[] a = 0;
    private byte p;
    private int[] b;
    private int b = new int[0];

    public am() {
    }

    public am(am am2) {
        if (am2.a == 0) {
            this.a = 0;
            this.a = am2.a;
            this.a = am2.a;
            this.b = am2.b;
            this.o = am2.o;
        } else if (am2.a == 1) {
            this.a = 1;
            this.p = am2.p;
            this.b = am2.b;
            this.o = am2.o;
            this.b = am2.b;
        } else if (am2.a == 2) {
            this.a = (byte)2;
            this.p = am2.p;
            this.b = am2.b;
            this.o = am2.o;
            this.b = am2.b;
        }
        this.a = am2.a;
    }

    public void a(String string) {
        int n2;
        int n3;
        this.a = 0;
        a a2 = j.a(string);
        String string2 = a2.a("Image", "a");
        this.a = j.a(string2);
        if (this.a == -1) {
            return;
        }
        this.a = new short[4][4];
        for (n3 = 0; n3 < this.a.length; ++n3) {
            for (n2 = 0; n2 < 4; ++n2) {
                this.a[n3][n2] = (short)a2.a("A" + n3 + n2, 0);
            }
        }
        this.b = new short[4][5];
        for (n3 = 0; n3 < this.b.length; ++n3) {
            for (n2 = 0; n2 < 5; ++n2) {
                this.b[n3][n2] = (short)a2.a("B" + n3 + n2, 0);
            }
        }
        this.o = (byte)a2.a("ISGROUND", 0);
        this.a = new int[4];
        for (n3 = 0; n3 < this.a.length; ++n3) {
            this.a[n3] = Integer.parseInt(a2.a("C" + n3, "0"), 16);
        }
    }

    public void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        this.a(n2, n3, n4, n5);
        this.b(graphics, n2, n3, n4, n5, n6);
        this.c(graphics, n2, n3, n4, n5, n6);
        this.a(graphics, n6);
    }

    public void b(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        int n7 = n2;
        int n8 = n3;
        if (this.o != 0 && this.o != 10) {
            j.a((byte)1, n2 + this.b[f][n] + this.b[f][l], n3 + this.b[g][n] + this.b[g][m], n4 - this.b[f][l] - this.b[f][n] - this.b[h][l] - this.b[h][n], n5 - this.b[g][m] - this.b[g][n] - this.b[i][m] - this.b[i][n], true, 20, this.a[this.o - 1], n6);
        }
    }

    public void a(Graphics graphics, int n2) {
        j.a(this.a, (int)this.a, (int)this.b, this.a[b], 20, 0, n2);
        j.a(this.a, (int)this.c, (int)this.d, this.a[c], 20, 0, n2);
        j.a(this.a, (int)this.e, (int)this.f, this.a[d], 20, 0, n2);
        j.a(this.a, (int)this.g, (int)this.h, this.a[e], 20, 0, n2);
    }

    public void c(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        int n7;
        int n8;
        int n9;
        int n10 = n2;
        int n11 = n3;
        n2 += this.b[f][n];
        int n12 = n3 + this.a[b][m];
        for (n9 = 0; n9 < this.i; ++n9) {
            j.a(this.a, n2, n12, this.b[f], 20, 0, n6);
            n12 += this.b[f][m];
        }
        j.a(this.a, n2, n12, (int)this.b[f][j], (int)this.b[f][k], (int)this.b[f][l], this.d - n12, 20, 0, n6);
        n2 = n10;
        n3 += this.b[g][n];
        n9 = n2 + this.a[b][l];
        for (n8 = 0; n8 < this.j; ++n8) {
            j.a(this.a, n9, n3, this.b[g], 20, 0, n6);
            n9 += this.b[g][l];
        }
        j.a(this.a, n9, n3, (int)this.b[g][j], (int)this.b[g][k], this.e - n9, (int)this.b[g][m], 20, 0, n6);
        n3 = n11;
        n3 -= this.b[i][n];
        n8 = n2 + this.a[c][l];
        for (n7 = 0; n7 < this.k; ++n7) {
            j.a(this.a, n8, n3 + n5 - this.b[i][m], this.b[i], 20, 0, n6);
            n8 += this.b[i][l];
        }
        j.a(this.a, n8, n3 + n5 - this.b[i][m], (int)this.b[i][j], (int)this.b[i][k], this.g - n8, (int)this.b[i][m], 20, 0, n6);
        n3 = n11;
        n2 = n10;
        n2 -= this.b[h][n];
        n7 = n3 + this.a[d][m];
        for (int i2 = 0; i2 < this.l; ++i2) {
            j.a(this.a, n2 + n4 - this.b[h][l], n7, this.b[h], 20, 0, n6);
            n7 += this.b[h][m];
        }
        j.a(this.a, n2 + n4 - this.b[h][l], n7, (int)this.b[h][j], (int)this.b[h][k], (int)this.b[h][l], this.h - n7, 20, 0, n6);
    }

    private void a(int n2, int n3, int n4, int n5) {
        this.a = (short)n2;
        this.b = (short)n3;
        this.c = (short)n2;
        this.d = (short)(n3 + n5 - this.a[c][m]);
        this.e = (short)(n2 + n4 - this.a[d][l]);
        this.f = (short)n3;
        this.g = (short)(n2 + n4 - this.a[e][l]);
        this.h = (short)(n3 + n5 - this.a[e][m]);
        this.i = (short)((n5 - this.a[b][m] - this.a[c][m]) / this.b[f][m]);
        this.j = (short)((n4 - this.a[b][l] - this.a[d][l]) / this.b[g][l]);
        this.k = (short)((n4 - this.a[c][l] - this.a[d][l]) / this.b[i][l]);
        this.l = (short)((n5 - this.a[d][m] - this.a[e][l]) / this.b[h][m]);
    }

    public void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setClip(n2, n3, n4 + 1, n5 + 1);
        if (this.o != 0) {
            j.a((byte)1, n2 + this.p, n3 + this.p, n4 - this.p, n5 - this.p, true, 20, this.b, 2000);
        }
        for (int i2 = 0; i2 < this.p; ++i2) {
            j.a((byte)1, n2 + i2, n3 + i2, n4 - 1 - i2 * 2, n5 - 1 - i2 * 2, false, 20, this.b[i2], 2000);
        }
    }

    public void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (this.o != 0) {
            j.a((byte)1, n2 + 1, n3 + 1, n4 - 2, n5 - 2, true, 20, this.b, 2000);
        }
        j.a((byte)1, n2, n3 + 1, n4, n5 - 2, false, 20, this.b[0], 2000);
        j.a((byte)1, n2 + 1, n3, n4 - 2, n5, false, 20, this.b[1], 2000);
    }

    public void c(Graphics graphics, int n2, int n3, int n4, int n5) {
        this.d(graphics, n2, n3, n4, n5, 2000);
    }

    public void d(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        switch (this.a) {
            case 0: {
                this.a(graphics, n2, n3, n4, n5, n6);
                break;
            }
            case 1: {
                this.a(graphics, n2, n3, n4, n5);
                break;
            }
            case 2: {
                this.b(graphics, n2, n3, n4, n5);
            }
        }
        graphics.setClip(0, 0, (int)af.b, (int)af.c);
    }

    public void e(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        byte by = this.o;
        this.o = (byte)n6;
        this.c(graphics, n2, n3, n4, n5);
        this.o = by;
    }
}

