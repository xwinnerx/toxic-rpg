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
public class ae {
    private byte[][] a;
    private byte a;
    private byte b;
    private short a;
    private short b;
    public static boolean a = true;
    public static boolean b = false;
    public int a = 8000;
    public boolean c;
    boolean d;
    int b;
    int c;

    public void a(int n2, int n3) {
        this.c = n2 % 2 == 0;
        this.d = n2 < 2;
        this.a = (byte)16;
        this.b = (byte)16;
        a = false;
        b = false;
        this.a = (short)(af.b / this.a + 2);
        this.b = (short)(af.c / this.a + 1);
        this.a = new byte[this.a][this.b];
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            for (int i3 = 0; i3 < this.a[i2].length; ++i3) {
                this.a[i2][i3] = this.c ? this.a : (byte)0;
            }
        }
        this.b = 0;
        this.a = n3;
    }

    public void a(Graphics graphics, int n2, int n3, int n4) {
        int n5 = 0;
        switch (n4) {
            case 1: 
            case 2: {
                n5 = 2;
                graphics.fillRect(n2 += (this.a - n5) / 2, n3 += (this.b - n5) / 2, 2, 2);
                ++this.c;
                break;
            }
            case 3: 
            case 4: {
                n5 = 4;
                graphics.fillRect((n2 += (this.a - n5) / 2) + 1, n3 += (this.b - n5) / 2, 2, 4);
                graphics.fillRect(n2, n3 + 1, 4, 2);
                ++this.c;
                ++this.c;
                break;
            }
            case 5: 
            case 6: {
                n5 = 6;
                graphics.fillRect((n2 += (this.a - n5) / 2) + 2, n3 += (this.b - n5) / 2, 2, 6);
                graphics.fillRect(n2, n3 + 2, 6, 2);
                graphics.fillRect(n2 + 1, n3 + 1, 4, 4);
                ++this.c;
                ++this.c;
                ++this.c;
                break;
            }
            case 7: 
            case 8: {
                n5 = 8;
                graphics.fillRect((n2 += (this.a - n5) / 2) + 3, n3 += (this.b - n5) / 2, 2, 8);
                graphics.fillRect(n2, n3 + 3, 8, 2);
                graphics.fillRect(n2 + 1, n3 + 1, 6, 6);
                ++this.c;
                ++this.c;
                ++this.c;
                break;
            }
            case 9: 
            case 10: {
                n5 = 10;
                graphics.fillRect((n2 += (this.a - n5) / 2) + 3, n3 += (this.b - n5) / 2, 3, 9);
                graphics.fillRect(n2, n3 + 3, 9, 3);
                graphics.fillRect(n2 + 1, n3 + 1, 7, 7);
                ++this.c;
                ++this.c;
                ++this.c;
                break;
            }
            case 11: 
            case 12: 
            case 13: {
                n5 = 13;
                graphics.fillArc(n2 += (this.a - n5) / 2, n3 += (this.b - n5) / 2, 13, 13, 0, 360);
                ++this.c;
            }
        }
        if (n4 > 13) {
            graphics.fillRect(n2, n3, 16, 16);
            ++this.c;
        }
    }

    public void a() {
        if (!a) {
            ++this.b;
            if (this.c) {
                if (this.a[this.a - 1][0] <= 0) {
                    a = true;
                }
            } else if (this.a[this.a - 1][0] >= this.a) {
                a = true;
            }
        }
    }

    public void a(Graphics graphics) {
        this.c = 0;
        graphics.setColor(0);
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            for (int i3 = 0; i3 < this.a[i2].length; ++i3) {
                int n2 = this.d ? this.a * i2 : af.b + 16 - this.a * i2;
                int n3 = this.b * i3;
                if (this.b > i2) {
                    if (this.c) {
                        byte[] byArray = this.a[i2];
                        int n4 = i3;
                        byArray[n4] = (byte)(byArray[n4] - 1);
                        if (this.a[i2][i3] == 0) {
                            continue;
                        }
                    } else {
                        byte[] byArray = this.a[i2];
                        int n5 = i3;
                        byArray[n5] = (byte)(byArray[n5] + 1);
                    }
                    this.a(graphics, n2, n3 - this.a / 2, this.a[i2][i3]);
                    this.a(graphics, n2 - (this.a + this.a / 2), n3, this.a[i2][i3]);
                    continue;
                }
                if (!this.c) continue;
                this.a(graphics, n2, n3 - this.a / 2, this.a);
                this.a(graphics, n2 - (this.a + this.a / 2), n3, this.a);
            }
        }
    }
}

