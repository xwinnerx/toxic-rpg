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
public class c {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    Image a;
    int g;
    int h;
    int i;
    int j;
    Graphics a;
    int k;
    int l;
    int m;
    int n;
    s a;
    int o;
    int p;
    int q;
    int r;
    boolean a;

    public void a() {
        this.q = this.a.a(0).a();
        this.r = this.a.a(0).b();
        this.o = this.a.a(0).c();
        this.p = this.a.a(0).d();
        this.e = -1;
        this.f = -1;
        this.c = -1;
        this.d = -1;
    }

    public c(s s2) {
        this.a = s2;
        this.a();
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public void a(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public void a(int n2, int n3, int n4, int n5) {
        this.k = n2;
        this.l = n3;
        this.m = n4;
        this.n = n5;
    }

    public void b(int n2, int n3) {
        this.i = n2 / this.o + 1;
        if (n2 % this.o != 0) {
            ++this.i;
        }
        this.j = n3 / this.p + 1;
        if (n3 % this.p != 0) {
            ++this.j;
        }
        this.g = this.i * this.o;
        this.h = this.j * this.p;
        this.a = Image.createImage((int)this.g, (int)this.h);
        this.a = this.a.getGraphics();
    }

    public void b() {
        int n2 = this.a / this.o;
        int n3 = this.b / this.p;
        int n4 = this.c / this.o;
        int n5 = this.d / this.p;
        if (n2 == this.e && n3 == this.f) {
            this.c = this.a;
            this.d = this.b;
            return;
        }
        if (this.e == -1 && this.f == -1 || Math.abs(n2 - n4) >= this.i || Math.abs(n3 - n5) >= this.j) {
            this.b(n2, n3, n2 + this.i, n3 + this.j);
        } else {
            int n6;
            int n7 = this.a >= this.c ? n4 : n2;
            int n8 = this.b >= this.d ? n5 : n3;
            int n9 = n2 + n4 - n7;
            int n10 = n3 + n5 - n8;
            int n11 = this.c < this.a ? n7 + this.i : n7;
            if (n11 == (n6 = n11 - n7 + n9)) {
                if (this.a > this.c) {
                    --n11;
                } else if (this.a < this.c) {
                    ++n6;
                }
            }
            int n12 = this.d <= this.b ? n10 : n8;
            int n13 = n12 + this.j;
            this.b(n11, n12, n6, n13);
            n11 = n9;
            n6 = n7 + this.i;
            n12 = this.d < this.b ? n8 + this.j : n8;
            int n14 = n13 = this.d < this.b ? n10 + this.j : n10;
            if (n12 == n13) {
                if (this.b > this.d) {
                    --n12;
                } else if (this.b < this.d) {
                    ++n13;
                }
            }
            this.b(n11, n12, n6, n13);
        }
        this.e = n2;
        this.f = n3;
        this.c = this.a;
        this.d = this.b;
    }

    public void b(int n2, int n3, int n4, int n5) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n3 < 0) {
            n3 = 0;
        }
        if (n4 > this.q) {
            n4 = this.q;
        }
        if (n5 > this.r) {
            n5 = this.r;
        }
        if (n2 == n4 || n3 == n5) {
            return;
        }
        for (int i2 = n2; i2 < n4; ++i2) {
            for (int i3 = n3; i3 < n5; ++i3) {
                int n6 = i2 * this.o % this.g;
                int n7 = i3 * this.p % this.h;
                w w2 = this.a.a(0);
                int n8 = w2.c();
                int n9 = w2.d();
                int n10 = w2.a(i2, i3);
                int n11 = w2.a(n10);
                this.a.setColor(0);
                this.a.setClip(n6, n7, n8, n9);
                this.a.fillRect(n6, n7, n8, n9);
                this.a.setClip(0, 0, this.g, this.h);
                if (n11 <= 0) continue;
                ag ag2 = this.a.a(n11 - 1);
                int n12 = w2.b(n10) - 1;
                int n13 = w2.c(n10);
                if (ag2 == null) continue;
                ag2.a(this.a, n6, n7, n12, n13);
            }
        }
    }

    public void a(Graphics graphics) {
        int n2 = this.a % this.g;
        int n3 = this.b % this.h;
        int n4 = this.g - n2;
        int n5 = this.g - n4;
        int n6 = this.h - n3;
        int n7 = this.h - n6;
        this.a(graphics, 0, 0, n4, n6, -n2, -n3);
        this.a(graphics, n4, 0, n5, n6, n4, -n3);
        this.a(graphics, 0, n6, n4, n7, -n2, n6);
        this.a(graphics, n4, n6, n5, n7, n4, n6);
    }

    public void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (n2 < this.k) {
            n4 = n4 - this.k + n2;
            n2 = this.k;
        }
        if (n3 < this.l) {
            n5 = n5 - this.l + n3;
            n3 = this.l;
        }
        if (n2 + n4 > this.k + this.m) {
            n4 = this.k + this.m - n2;
        }
        if (n3 + n5 > this.l + this.n) {
            n5 = this.l + this.n - n3;
        }
        if (n4 <= 0 || n5 <= 0) {
            return;
        }
        graphics.drawImage(this.a, n6, n7, 20);
    }
}

