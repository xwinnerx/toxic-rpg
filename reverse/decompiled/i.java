/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class i {
    y a;
    private byte c;
    public byte a;
    public int a;
    public long a;
    public int b;
    public String a;
    public byte b;
    private byte d;
    public l[] a;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public l a;
    public l b;
    public l c;
    public as a;
    public byte[] a;
    public int j;
    private l d;
    private l e;
    private n a;
    private n b;
    private n c = (byte)50;
    private boolean a;
    private boolean b;
    public Vector a = new l();

    public i(y y2) {
        this.b = new l();
        this.c = new l();
        this.d = new l();
        this.e = new l();
        this.a = new n(this);
        this.b = new n(this);
        this.c = new n(this);
        this.a = new Vector();
        this.a = y2;
        this.e();
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public void a(int n2) {
        this.d = (byte)n2;
    }

    public int a() {
        return this.d;
    }

    public void b(int n2) {
        this.b = (byte)n2;
    }

    public int b() {
        return this.b;
    }

    public void a() {
        switch (this.a) {
            case 1: {
                this.b();
                break;
            }
            case 2: {
                this.b = false;
                while (this.a && this.a == 2) {
                    this.c();
                    if (!this.b) continue;
                    return;
                }
                break;
            }
            case 3: {
                this.d();
            }
        }
    }

    public void b() {
        if (System.currentTimeMillis() - this.a > (long)this.b) {
            this.a = (byte)2;
        }
    }

    public void c(int n2) {
        this.a = 1;
        this.a = System.currentTimeMillis();
        this.b = n2;
    }

    public void c() {
        if (this.f < this.g) {
            this.d(this.f);
            ++this.f;
        } else {
            this.a = (byte)3;
        }
    }

    public void d(int n2) {
        this.a = this.a.a[n2];
        this.j = 0;
        byte by = this.a();
        switch (by) {
            case 0: {
                this.i();
                this.j();
                this.f();
                this.h();
                break;
            }
            case 1: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a == 2 ? this.d.a() + this.e.a() : (this.e.a == 2 ? this.d.a() + this.e.a() : (this.e.a += this.d.a));
                this.h();
                break;
            }
            case 2: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a - this.e.a;
                this.h();
                break;
            }
            case 3: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a *= this.d.a;
                this.h();
                break;
            }
            case 4: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a / this.e.a;
                this.h();
                break;
            }
            case 5: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a % this.e.a;
                this.h();
                break;
            }
            case 6: {
                break;
            }
            case 7: {
                this.i();
                this.b = this.a;
                this.f();
                this.b = new n(this);
                this.e.a ^= 0xFFFFFFFF;
                this.h();
                break;
            }
            case 8: {
                this.i();
                this.b = this.a;
                this.f();
                this.b = new n(this);
                ++this.e.a;
                this.h();
                break;
            }
            case 9: {
                this.i();
                this.b = this.a;
                this.f();
                this.b = new n(this);
                --this.e.a;
                this.h();
                break;
            }
            case 10: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a & this.e.a;
                this.h();
                break;
            }
            case 11: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a | this.e.a;
                this.h();
                break;
            }
            case 12: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a ^ this.e.a;
                this.h();
                break;
            }
            case 13: {
                this.i();
                this.g();
                this.d.a ^= 0xFFFFFFFF;
                break;
            }
            case 14: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a << this.e.a;
                this.h();
                break;
            }
            case 15: {
                this.i();
                this.j();
                this.g();
                this.f();
                this.e.a = this.d.a >> this.e.a;
                this.h();
                break;
            }
            case 16: {
                break;
            }
            case 17: {
                break;
            }
            case 18: {
                break;
            }
            case 19: {
                this.i();
                this.g();
                this.f(this.d.a);
                --this.f;
                break;
            }
            case 20: {
                this.i();
                this.j();
                this.k();
                this.g();
                this.f();
                if (this.d.a != this.e.a) break;
                this.f(this.c.l);
                --this.f;
                break;
            }
            case 21: {
                this.i();
                this.j();
                this.k();
                this.g();
                this.f();
                if (this.d.a == this.e.a) break;
                this.f(this.c.l);
                --this.f;
                break;
            }
            case 22: {
                this.i();
                this.j();
                this.k();
                this.g();
                this.f();
                if (this.d.a <= this.e.a) break;
                this.f(this.c.l);
                --this.f;
                break;
            }
            case 23: {
                this.i();
                this.j();
                this.k();
                this.g();
                this.f();
                if (this.d.a >= this.e.a) break;
                this.f(this.c.l);
                --this.f;
                break;
            }
            case 24: {
                this.i();
                this.j();
                this.k();
                this.g();
                this.f();
                if (this.d.a < this.e.a) break;
                this.f(this.c.l);
                --this.f;
                break;
            }
            case 25: {
                this.i();
                this.j();
                this.k();
                this.g();
                this.f();
                if (this.d.a > this.e.a) break;
                this.f(this.c.l);
                --this.f;
                break;
            }
            case 26: {
                this.i();
                this.g();
                this.a(this.d);
                break;
            }
            case 27: {
                this.i();
                this.e = this.a();
                this.h();
                break;
            }
            case 28: {
                this.i();
                this.e(this.a.j);
                --this.f;
                break;
            }
            case 29: {
                this.l();
                --this.f;
                break;
            }
            case 30: {
                this.i();
                int n3 = this.a.e.indexOf("_");
                if (n3 == -1) {
                    this.a.a(this, this.a.e);
                    break;
                }
                String string = this.a.e.substring(0, n3);
                String string2 = this.a.e.substring(n3 + 1, this.a.e.length());
                h.a().a(this, string, string2);
                break;
            }
            case 31: {
                this.i();
                this.g();
                this.c(this.d.a);
                break;
            }
            case 32: {
                break;
            }
            case 38: {
                this.i();
                this.a(this.a.b, this.a.c);
                --this.f;
                break;
            }
            default: {
                af.a("\u6ca1\u6709\u6b64\u547d\u4ee4");
            }
        }
    }

    public byte a() {
        byte by = this.a[this.j];
        ++this.j;
        return by;
    }

    public int c() {
        byte by = this.a[this.j];
        byte by2 = this.a[this.j + 1];
        this.j += 2;
        return ((by & 0xFF) << 8) + ((by2 & 0xFF) << 0);
    }

    public void d() {
    }

    public void e() {
        this.a = new l[this.c];
        for (int i2 = 0; i2 < this.c; ++i2) {
            this.a[i2] = new l();
        }
        this.a = (byte)3;
        this.a = 1;
        this.h = 0;
        this.a = true;
    }

    public void f() {
        switch (this.b.a) {
            case 1: {
                this.e.a = 0;
                this.e.a = this.b.b;
                break;
            }
            case 2: {
                this.e.a = 1;
                this.e.b = this.b.c;
                break;
            }
            case 3: {
                this.e.a = (byte)2;
                this.e.a = this.b.a;
                break;
            }
            case 4: {
                this.e.a = this.a[this.b.d].a;
                this.e.a = this.a[this.b.d].a;
                this.e.b = this.a[this.b.d].b;
                this.e.a = this.a[this.b.d].a;
                break;
            }
            case 5: {
                this.e.a = this.a[this.b.e].a;
                this.e.a = this.a[this.b.e].a;
                this.e.b = this.a[this.b.e].b;
                this.e.a = this.a[this.b.e].a;
                break;
            }
            case 6: {
                this.e.a = h.a[this.b].a[this.b.f].a;
                this.e.a = h.a[this.b].a[this.b.f].a;
                this.e.b = h.a[this.b].a[this.b.f].b;
                this.e.a = h.a[this.b].a[this.b.f].a;
                break;
            }
            case 7: {
                this.e.a = h.a[this.b].a[this.b.g].a;
                this.e.a = h.a[this.b].a[this.b.g].a;
                this.e.b = h.a[this.b].a[this.b.g].b;
                this.e.a = h.a[this.b].a[this.b.g].a;
                break;
            }
            case 8: 
            case 20: {
                this.e.a = this.a[this.c - this.b.h].a;
                this.e.a = this.a[this.c - this.b.h].a;
                this.e.b = this.a[this.c - this.b.h].b;
                this.e.a = this.a[this.c - this.b.h].a;
                break;
            }
            case 9: {
                this.e.a = this.a[this.c - this.b.i].a;
                this.e.a = this.a[this.c - this.b.i].a;
                this.e.b = this.a[this.c - this.b.i].b;
                this.e.a = this.a[this.c - this.b.i].a;
                break;
            }
            case 10: {
                int n2 = h.b(this.b.b);
                int n3 = h.a[n2].b(this.b.c);
                this.e.a = h.a[n2].a[n3].a;
                this.e.a = h.a[n2].a[n3].a;
                this.e.b = h.a[n2].a[n3].b;
                this.e.a = h.a[n2].a[n3].a;
                break;
            }
            case 11: {
                int n4 = h.b(this.b.b);
                int n5 = h.a[n4].b(this.b.c);
                this.e.a = h.a[n4].a[n5 += this.b.k].a;
                this.e.a = h.a[n4].a[n5].a;
                this.e.b = h.a[n4].a[n5].b;
                this.e.a = h.a[n4].a[n5].a;
                break;
            }
            case 12: {
                break;
            }
            case 13: {
                break;
            }
            case 15: {
                this.e.a = this.a.a;
                this.e.a = this.a.a;
                this.e.b = this.a.b;
                this.e.a = this.a.a;
                break;
            }
            case 16: {
                this.e.a = this.b.a;
                this.e.a = this.b.a;
                this.e.b = this.b.b;
                this.e.a = this.b.a;
                break;
            }
            case 17: {
                this.e.a = this.c.a;
                this.e.a = this.c.a;
                this.e.b = this.c.b;
                this.e.a = this.c.a;
            }
        }
    }

    public void g() {
        switch (this.a.a) {
            case 1: {
                this.d.a = 0;
                this.d.a = this.a.b;
                break;
            }
            case 2: {
                this.d.a = 1;
                this.d.b = this.a.c;
                break;
            }
            case 3: {
                this.d.a = (byte)2;
                this.d.a = this.a.a;
                break;
            }
            case 4: {
                this.d.a = this.a[this.a.d].a;
                this.d.a = this.a[this.a.d].a;
                this.d.b = this.a[this.a.d].b;
                this.d.a = this.a[this.a.d].a;
                break;
            }
            case 5: {
                this.d.a = this.a[this.a.e].a;
                this.d.a = this.a[this.a.e].a;
                this.d.b = this.a[this.a.e].b;
                this.d.a = this.a[this.a.e].a;
                break;
            }
            case 6: {
                this.d.a = h.a[this.b].a[this.a.f].a;
                this.d.a = h.a[this.b].a[this.a.f].a;
                this.d.b = h.a[this.b].a[this.a.f].b;
                this.d.a = h.a[this.b].a[this.a.f].a;
                break;
            }
            case 7: {
                this.d.a = h.a[this.b].a[this.a.g].a;
                this.d.a = h.a[this.b].a[this.a.g].a;
                this.d.b = h.a[this.b].a[this.a.g].b;
                this.d.a = h.a[this.b].a[this.a.g].a;
                break;
            }
            case 8: 
            case 20: {
                this.d.a = this.a[this.c - this.a.h].a;
                this.d.a = this.a[this.c - this.a.h].a;
                this.d.b = this.a[this.c - this.a.h].b;
                this.d.a = this.a[this.c - this.a.h].a;
                break;
            }
            case 9: {
                this.d.a = this.a[this.c - this.a.i].a;
                this.d.a = this.a[this.c - this.a.i].a;
                this.d.b = this.a[this.c - this.a.i].b;
                this.d.a = this.a[this.c - this.a.i].a;
                break;
            }
            case 10: {
                int n2 = h.b(this.a.b);
                int n3 = h.a[n2].b(this.a.c);
                this.d.a = h.a[n2].a[n3].a;
                this.d.a = h.a[n2].a[n3].a;
                this.d.b = h.a[n2].a[n3].b;
                this.d.a = h.a[n2].a[n3].a;
                break;
            }
            case 11: {
                int n4 = h.b(this.a.b);
                int n5 = h.a[n4].b(this.a.c);
                this.d.a = h.a[n4].a[n5 += this.a.k].a;
                this.d.a = h.a[n4].a[n5].a;
                this.d.b = h.a[n4].a[n5].b;
                this.d.a = h.a[n4].a[n5].a;
                break;
            }
            case 12: {
                break;
            }
            case 13: {
                break;
            }
            case 15: {
                this.d.a = this.a.a;
                this.d.a = this.a.a;
                this.d.b = this.a.b;
                this.d.a = this.a.a;
                break;
            }
            case 16: {
                this.d.a = this.b.a;
                this.d.a = this.b.a;
                this.d.b = this.b.b;
                this.d.a = this.b.a;
                break;
            }
            case 17: {
                this.d.a = this.c.a;
                this.d.a = this.c.a;
                this.d.b = this.c.b;
                this.d.a = this.c.a;
                break;
            }
            case 19: {
                this.d.a = 0;
                this.d.a = this.a.l;
                break;
            }
            default: {
                af.a("createVarFirst()" + this.a.a);
            }
        }
    }

    public void h() {
        switch (this.a.a) {
            case 4: {
                this.a[this.a.d].a = this.e.a;
                this.a[this.a.d].a = this.e.a;
                this.a[this.a.d].b = this.e.b;
                this.a[this.a.d].a = this.e.a;
                break;
            }
            case 5: {
                this.a[this.a.e].a = this.e.a;
                this.a[this.a.e].a = this.e.a;
                this.a[this.a.e].b = this.e.b;
                this.a[this.a.e].a = this.e.a;
                break;
            }
            case 6: {
                h.a[this.b].a[this.a.f].a = this.e.a;
                h.a[this.b].a[this.a.f].a = this.e.a;
                h.a[this.b].a[this.a.f].b = this.e.b;
                h.a[this.b].a[this.a.f].a = this.e.a;
                break;
            }
            case 7: {
                h.a[this.b].a[this.a.g].a = this.e.a;
                h.a[this.b].a[this.a.g].a = this.e.a;
                h.a[this.b].a[this.a.g].b = this.e.b;
                h.a[this.b].a[this.a.g].a = this.e.a;
                break;
            }
            case 8: 
            case 20: {
                this.a[this.c - this.a.h].a = this.e.a;
                this.a[this.c - this.a.h].a = this.e.a;
                this.a[this.c - this.a.h].b = this.e.b;
                this.a[this.c - this.a.h].a = this.e.a;
                break;
            }
            case 9: {
                this.a[this.c - this.a.i].a = this.e.a;
                this.a[this.c - this.a.i].a = this.e.a;
                this.a[this.c - this.a.i].b = this.e.b;
                this.a[this.c - this.a.i].a = this.e.a;
                break;
            }
            case 10: {
                int n2 = h.b(this.a.b);
                int n3 = h.a[n2].b(this.a.c);
                h.a[n2].a[n3].a = this.e.a;
                h.a[n2].a[n3].a = this.e.a;
                h.a[n2].a[n3].b = this.e.b;
                h.a[n2].a[n3].a = this.e.a;
                break;
            }
            case 11: {
                int n4 = h.b(this.a.b);
                int n5 = h.a[n4].b(this.a.c);
                h.a[n4].a[n5 += this.a.k].a = this.e.a;
                h.a[n4].a[n5].a = this.e.a;
                h.a[n4].a[n5].b = this.e.b;
                h.a[n4].a[n5].a = this.e.a;
                break;
            }
            case 15: {
                this.a.a = this.e.a;
                this.a.a = this.e.a;
                this.a.b = this.e.b;
                this.a.a = this.e.a;
                break;
            }
            case 16: {
                this.b.a = this.e.a;
                this.b.a = this.e.a;
                this.b.b = this.e.b;
                this.b.a = this.e.a;
                break;
            }
            case 17: {
                this.c.a = this.e.a;
                this.c.a = this.e.a;
                this.c.b = this.e.b;
                this.c.a = this.e.a;
                break;
            }
            default: {
                af.a("moveVarSecondToVarFirst()" + this.a.a);
            }
        }
    }

    public void i() {
        this.a.a = this.a();
        switch (this.a.a) {
            case 4: {
                this.a.d = this.c();
                break;
            }
            case 5: {
                this.a.e = this.c();
                this.a.e += this.d();
                break;
            }
            case 6: {
                this.a.f = this.c();
                break;
            }
            case 7: {
                this.a.g = this.c();
                this.a.g += this.d();
                break;
            }
            case 8: 
            case 20: {
                this.a.h = this.c();
                break;
            }
            case 9: {
                this.a.i = this.c();
                this.a.i += this.d();
                break;
            }
            case 10: {
                int n2 = this.c();
                this.a.b = h.a[this.d].a[n2];
                byte by = this.a();
                int n3 = this.c();
                this.a.c = h.a[this.d].c[n3];
                break;
            }
            case 11: {
                int n4 = this.c();
                this.a.b = h.a[this.d].c[n4];
                byte by = this.a();
                int n5 = this.c();
                this.a.d = h.a[this.d].c[n5];
                this.a.g = this.d();
                break;
            }
            case 19: {
                this.a.l = this.c();
                break;
            }
            case 18: {
                int n6 = this.c();
                this.a.e = h.a[this.d].c[n6];
                break;
            }
            case 1: {
                this.a.b = this.c();
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                int n7 = this.c();
                this.a.a = h.a[this.d].c[n7];
                break;
            }
            case 15: {
                break;
            }
            case 16: {
                break;
            }
            case 17: {
                break;
            }
            case 12: {
                this.a.j = this.c();
                break;
            }
            default: {
                af.a("OPFIRST TYPE UNKONW");
            }
        }
    }

    public void j() {
        this.b.a = this.a();
        switch (this.b.a) {
            case 1: {
                this.b.b = this.c();
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                int n2 = this.c();
                this.b.a = h.a[this.d].c[n2];
                break;
            }
            case 4: {
                this.b.d = this.c();
                break;
            }
            case 5: {
                this.b.e = this.c();
                this.b.e += this.d();
                break;
            }
            case 6: {
                this.b.f = this.c();
                break;
            }
            case 7: {
                this.b.g = this.c();
                this.b.g += this.d();
                break;
            }
            case 8: 
            case 20: {
                this.b.h = this.c();
                break;
            }
            case 9: {
                this.b.i = this.c();
                this.b.i += this.d();
                break;
            }
            case 12: {
                this.b.j = this.c();
                break;
            }
            case 10: {
                int n3 = this.c();
                this.b.b = h.a[this.d].a[n3];
                byte by = this.a();
                int n4 = this.c();
                this.b.c = h.a[this.d].c[n4];
                break;
            }
            case 11: {
                int n5 = this.c();
                this.b.b = h.a[this.d].c[n5];
                byte by = this.a();
                int n6 = this.c();
                this.b.d = h.a[this.d].c[n6];
                this.b.g = this.d();
                break;
            }
            case 19: {
                this.b.l = this.c();
                break;
            }
            case 18: {
                int n7 = this.c();
                this.b.e = h.a[this.d].c[n7];
                break;
            }
            case 15: {
                break;
            }
            case 16: {
                break;
            }
            case 17: {
                break;
            }
            default: {
                af.a("OPSECOND TYPE UNKONW");
            }
        }
    }

    public void k() {
        this.c.a = this.a();
        switch (this.c.a) {
            case 19: {
                this.c.l = this.c();
                break;
            }
            default: {
                af.a("OPTHIRD TYPE UNKONW");
            }
        }
    }

    public int d() {
        byte by = this.a();
        if (by == 15) {
            return this.a.a;
        }
        if (by == 16) {
            return this.b.a;
        }
        if (by == 17) {
            return this.c.a;
        }
        int n2 = this.c();
        int n3 = this.a(by, n2);
        return n3;
    }

    public int a(int n2, int n3) {
        if (n2 == 1) {
            return n3;
        }
        if (n2 == 4) {
            return this.a[n3].a;
        }
        if (n2 == 6) {
            return h.a[this.b].a[n3].a;
        }
        if (n2 == 8) {
            return this.a[this.c - n3].a;
        }
        return -1;
    }

    public void a(String string, String string2) {
        if (this.h > 0) {
            this.c += 3;
            this.a[this.c].a = this.d;
            this.a[this.c - 1].a = this.e;
            this.a[this.c - 2].a = this.f;
        }
        int n2 = h.b(string);
        int n3 = h.a[n2].a(string2);
        this.a = h.a[n2].a[n3];
        this.c += this.a.a;
        this.d = n2;
        this.i = this.a.a;
        ++this.h;
        this.d = n2;
        this.e = n3;
        this.f = 0;
        this.g = h.a[n2].a[n3].a.length;
        this.a = (byte)2;
    }

    public void e(int n2) {
        if (this.h > 0) {
            this.c += 3;
            this.a[this.c].a = this.d;
            this.a[this.c - 1].a = this.e;
            this.a[this.c - 2].a = this.f;
        }
        this.a = h.a[this.b].a[n2];
        this.c += this.a.a;
        this.d = this.b;
        this.i = this.a.a;
        ++this.h;
        this.e = n2;
        this.f = 0;
        this.g = h.a[this.b].a[n2].a.length;
        this.a = (byte)2;
    }

    public void a(String string) {
        int n2 = this.a(string);
        if (n2 == -1) {
            af.a("\u811a\u672c\u6ca1\u6709\u8fd9\u4e2a\u65b9\u6cd5" + string);
            return;
        }
        this.e(n2);
    }

    public void l() {
        --this.h;
        if (this.h < 1) {
            this.a = (byte)3;
            this.f = 0;
            this.g = 0;
            this.c = 3;
            return;
        }
        this.c -= this.i;
        int n2 = this.a[this.c].a;
        int n3 = this.a[this.c - 1].a;
        int n4 = this.a[this.c - 2].a;
        this.c -= 3;
        this.a = h.a[n2].a[n3];
        this.i = this.a.a;
        this.d = n2;
        this.e = n3;
        this.f = n4 + 1;
        this.g = h.a[n2].a[n3].a.length;
        this.a = (byte)2;
    }

    public int a(String string) {
        int n2 = h.a[this.b].a.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!h.a[this.b].a[i2].a.equals(string)) continue;
            return i2;
        }
        return -1;
    }

    public void a(l l2) {
        l l3 = new l();
        l3.a = l2.a;
        l3.a = l2.a;
        l3.b = l2.b;
        l3.a = l2.a;
        this.a.addElement(l3);
    }

    public l a() {
        int n2 = this.a.size() - 1;
        l l2 = (l)this.a.elementAt(n2);
        this.a.removeElementAt(n2);
        l l3 = new l();
        l3.a = l2.a;
        l3.a = l2.a;
        l3.b = l2.b;
        l3.a = l2.a;
        return l3;
    }

    public int e() {
        this.e = this.a();
        return this.e.a;
    }

    public boolean a() {
        this.e = this.a();
        return this.e.a != 0;
    }

    public String a() {
        this.e = this.a();
        if (this.e.a == 0) {
            this.e.a = this.e.a + "";
        } else if (this.e.a == 1) {
            this.e.a = this.e.b + "";
        }
        return this.e.a;
    }

    public void f(int n2) {
        this.f = n2;
    }

    public void g(int n2) {
        this.c.a = 0;
        this.c.a = n2;
    }

    public void b(boolean bl) {
        this.c.a = 0;
        this.c.a = bl ? 1 : 0;
    }

    public void b(String string) {
        this.c.a = (byte)2;
        this.c.a = string;
    }
}

