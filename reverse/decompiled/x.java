/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class x {
    public boolean e;
    public short o;
    public short p;
    public short q;
    public short r;
    public short s;
    public byte j;
    public byte k;
    public byte l = (byte)-1;
    public short t;
    public short u;
    public f a;
    public ac c;
    public byte m;
    public short v;
    public short w;
    public short x;
    public boolean f;
    public boolean g = true;
    public byte n = (byte)6;
    public byte o = (byte)6;
    public boolean h;
    public short y = (short)-1;
    public byte p = (byte)-1;
    public byte q;
    public byte r;

    public x(f f2) {
        this.a = f2;
    }

    public void c(int n2, int n3) {
        this.o = (short)n2;
        this.p = (short)n3;
    }

    public int b() {
        return this.o / 16;
    }

    public int c() {
        return this.p / 16;
    }

    public int d() {
        return this.c.c();
    }

    public void e(int n2) {
        if (n2 >= this.c.d()) {
            System.out.println("\u52a8\u4f5c\u8bbe\u7f6e\u9519\u8bef  " + this + " " + n2);
            return;
        }
        this.c.a(n2);
    }

    public void e() {
        if (this.c != null) {
            this.c.a();
            if (this.p != -1 && this.c.c()) {
                this.c.a(this.p);
                this.p = (byte)-1;
            }
        }
    }

    public void d(int n2, int n3) {
        if (this.c != null) {
            if (this.h) {
                this.c.a(n2, n3 + this.r, this.y);
            } else {
                this.c.b(n2, n3 + this.r);
            }
        }
    }

    public void b(int n2, int n3, int n4) {
        if (this.c != null) {
            this.c.a(n2, n3, n4);
        }
    }
}

