/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class al
extends x
implements y {
    public boolean l = false;
    public i a;
    public String b;
    private static byte a;
    private i b;
    private boolean a;
    private String[] a = true;
    private byte b;
    private byte c;
    private byte d;
    private byte e;
    public short R;
    public short S;
    public boolean m = true;
    public Vector b;
    public byte[] d;
    private byte f;
    private byte g;
    private boolean b = true;
    public ac h;
    public byte C;
    public short T = 0;
    public byte D;
    public byte E;
    public byte F;
    public byte G;
    public byte H;
    public boolean n;
    public byte I;
    public byte J = (byte)-1;
    public boolean o;
    public byte K;
    public byte L = (byte)10;
    public boolean p;
    public boolean q;
    public ac i;
    public ac j;
    public short U;
    public boolean r;
    public ac k;

    public al(f f2) {
        super(f2);
    }

    public void l(int n2) {
        this.k = (ac)((byte)n2);
    }

    public void d(ac ac2) {
        this.h = ac2;
        if (this.h != null) {
            this.h.a(this.h.d() - 1);
        }
    }

    public void m(int n2) {
        if (this.h != null) {
            this.C = (byte)n2;
        } else {
            af.a("setLookAction wrong: null");
        }
    }

    public void b(int n2, int n3) {
        this.h.a();
        this.h.a(n2, n3 - this.T, n3);
        if (this.h.b()) {
            this.h.a(this.C);
        }
    }

    public void d(int n2, int n3) {
        if (this.o) {
            if (this.K > this.L) {
                if (this.p) {
                    return;
                }
                this.o = false;
            }
            this.K = (byte)(this.K + 1);
            if (this.K % 2 == 1) {
                return;
            }
        }
        super.d(n2, n3);
        if (this.k != null) {
            this.k.a();
            this.k.b(n2, n3);
        }
        if (this.c != null) {
            this.T = (short)this.c.n();
        }
        if (this.h != null) {
            this.b(n2, n3);
        } else if (this.k == false && f.a != this && this.j != null) {
            this.j.a();
            this.j.a(n2, n3 - this.T - 5, n3);
        }
    }

    public void e() {
        super.e();
        switch (this.k) {
            case 1: {
                this.a();
                this.f(this.t, this.u);
                break;
            }
            case 0: {
                this.f = 0;
                this.d();
                break;
            }
            case 30: {
                this.f = 1;
                this.f();
                break;
            }
            case 40: {
                this.f = 1;
                switch (this.j) {
                    case 0: {
                        this.e(6);
                        this.p = (short)(this.p - this.o);
                        break;
                    }
                    case 1: {
                        this.e(4);
                        this.p = (short)(this.p + this.o);
                        break;
                    }
                    case 2: {
                        this.e(5);
                        this.o = (short)(this.o - this.n);
                        break;
                    }
                    case 3: {
                        this.e(7);
                        this.o = (short)(this.o + this.n);
                    }
                }
                this.f(this.t, this.u);
                if (this.q) break;
                if (f.b == null) break;
                f.b.a(true);
                f.b = null;
                break;
            }
            case 10: {
                if (this.n) {
                    if (this.J == -1) {
                        this.c.b(this.c.g() - 1);
                        if (this.k != null) {
                            this.k.b(this.k.g() - 1);
                        }
                    } else {
                        this.e(this.J);
                        this.k = (ac)false;
                        this.J = (byte)-1;
                    }
                    this.E = (byte)(this.E + 1);
                    break;
                }
                if (this.H >= this.G) {
                    this.e(this.D);
                    if (this.F != 0 || this.I == 1) {
                        if (!this.c.c()) break;
                        if (this.I == 0) {
                            this.E = (byte)(this.E + 1);
                            if (this.E < this.F) break;
                            if (this.j == true) {
                                this.e(0);
                            } else if (this.j == false) {
                                this.e(2);
                            } else if (this.j == 2) {
                                this.e(1);
                            } else if (this.j == 3) {
                                this.e(3);
                            }
                            this.E = 0;
                            this.H = 0;
                            break;
                        }
                        this.I = (byte)(this.I - 1);
                        break;
                    }
                    if (!this.c.b()) break;
                    this.n = true;
                    break;
                }
                this.H = (byte)(this.H + 1);
            }
        }
    }

    private void a() {
        switch (this.j) {
            case 0: {
                this.e(6);
                ((f)((Object)this.a)).a(this, 0, -this.o, false);
                if (this.f != 0 || this.l == -1) break;
                this.e(this.l == 2 ? 5 : 7);
                ((f)((Object)this.a)).a(this, this.l == 2 ? -this.n : this.n, 0, false);
                break;
            }
            case 1: {
                this.e(4);
                ((f)((Object)this.a)).a(this, 0, this.o ? 1 : 0, false);
                if (this.f != 0 || this.l == -1) break;
                this.e(this.l == 2 ? 5 : 7);
                ((f)((Object)this.a)).a(this, this.l == 2 ? -this.n : this.n, 0, false);
                break;
            }
            case 2: {
                this.e(5);
                ((f)((Object)this.a)).a(this, -this.n, 0, false);
                if (this.f != 0 || this.l == -1) break;
                this.e(!this.l ? 6 : 4);
                ((f)((Object)this.a)).a(this, 0, !this.l ? -this.o : this.o, false);
                break;
            }
            case 3: {
                this.e(7);
                ((f)((Object)this.a)).a(this, this.n ? 1 : 0, 0, false);
                if (this.f != 0 || this.l == -1) break;
                this.e(!this.l ? 6 : 4);
                ((f)((Object)this.a)).a(this, 0, !this.l ? -this.o : this.o, false);
            }
        }
    }

    public void d() {
        if (this.m && (this.f = (byte)(this.f - 1)) <= 0) {
            byte by;
            byte[] byArray = (byte[])this.b.elementAt(this.g * 2 + 1);
            if (byArray.length > 0 && (by = byArray[t.d(byArray.length)]) != this.g) {
                this.g = by;
                this.b((String)this.b.elementAt(this.g * 2));
                this.f = (byte)Math.abs(this.d[this.g]);
                this.b = false;
                return;
            }
            if (this.d[this.g] >= 0 || this.b) {
                this.g = (byte)(this.g + 1);
                if (this.g >= this.d.length) {
                    this.g = 0;
                }
                this.b((String)this.b.elementAt(this.g * 2));
                this.f = (byte)Math.abs(this.d[this.g]);
                this.b = false;
            } else {
                String string = (String)this.b.elementAt(this.g * 2);
                StringBuffer stringBuffer = new StringBuffer();
                int n2 = string.length();
                for (int i2 = n2 - 1; i2 >= 0; i2 -= 2) {
                    char c2 = string.charAt(i2 - 1);
                    switch (c2) {
                        case 'L': 
                        case 'l': {
                            c2 = 'R';
                            break;
                        }
                        case 'R': 
                        case 'r': {
                            c2 = 'L';
                            break;
                        }
                        case 'U': 
                        case 'u': {
                            c2 = 'D';
                            break;
                        }
                        case 'D': 
                        case 'd': {
                            c2 = 'U';
                        }
                    }
                    stringBuffer.append(c2);
                    stringBuffer.append(string.charAt(i2));
                }
                this.b(stringBuffer.toString());
                this.f = (byte)Math.abs(this.d[this.g]);
                this.b = true;
            }
        }
    }

    public void f() {
        if (this.c == 1) {
            if (this.b >= this.a.length) {
                this.j = (ac)this.d;
                this.a(true);
                if (this.b != null) {
                    this.b.a(true);
                    if (this.m == 3) {
                        f.a = ((f)((Object)this.a)).g;
                    }
                }
                this.a = null;
                return;
            }
            char c2 = this.a[this.b].charAt(0);
            char c3 = this.a[this.b].charAt(1);
            int n2 = c3 - 48;
            if (n2 < 0 || n2 > 9) {
                af.a("routeLogic step wrong:" + this.a[this.b]);
                return;
            }
            switch (c2) {
                case 'L': 
                case 'l': {
                    if (n2 == 0) {
                        if (this.a) {
                            this.e(1);
                        }
                        this.b = (byte)(this.b + 1);
                        break;
                    }
                    if (this.a) {
                        this.e(5);
                        this.j = (ac)2;
                    } else {
                        this.e(7);
                    }
                    this.e(this.o - n2 * 16, this.p ? 1 : 0);
                    this.c = (byte)2;
                    break;
                }
                case 'R': 
                case 'r': {
                    if (n2 == 0) {
                        if (this.a) {
                            this.e(3);
                        }
                        this.b = (byte)(this.b + 1);
                        break;
                    }
                    if (this.a) {
                        this.e(7);
                        this.j = (ac)3;
                    } else {
                        this.e(5);
                    }
                    this.e(this.o + n2 * 16, this.p ? 1 : 0);
                    this.c = (byte)2;
                    break;
                }
                case 'U': 
                case 'u': {
                    if (n2 == 0) {
                        if (this.a) {
                            this.e(2);
                        }
                        this.b = (byte)(this.b + 1);
                        break;
                    }
                    if (this.a) {
                        this.e(6);
                        this.j = (ac)false;
                    } else {
                        this.e(4);
                    }
                    this.e(this.o ? 1 : 0, this.p - n2 * 16);
                    this.c = (byte)2;
                    break;
                }
                case 'D': 
                case 'd': {
                    if (n2 == 0) {
                        if (this.a) {
                            this.e(0);
                        }
                        this.b = (byte)(this.b + 1);
                        break;
                    }
                    if (this.a) {
                        this.e(4);
                        this.j = (ac)true;
                    } else {
                        this.e(6);
                    }
                    this.e(this.o ? 1 : 0, this.p + n2 * 16);
                    this.c = (byte)2;
                    break;
                }
                default: {
                    af.a("routeLogic dir wrong:" + this.a[this.b]);
                }
            }
            this.e = (byte)this.j;
        } else if (this.c == 2) {
            this.j = (ac)this.e;
            boolean bl = this.o;
            boolean bl2 = this.p;
            if (this.o < this.t) {
                this.o = (short)Math.min(this.o + this.n, this.t);
            } else if (this.o > this.t) {
                this.o = (short)Math.max(this.o - this.n, this.t);
            }
            if (this.p < this.u) {
                this.p = (short)Math.min(this.u, this.p + this.o);
            } else if (this.p > this.u) {
                this.p = (short)Math.max(this.u, this.p - this.o);
            }
            if (this.m) {
                boolean bl3 = false;
                if (f.a == this) {
                    this.j = (ac)((byte)(f.a.j ^ 1));
                    bl3 = true;
                }
                if (f.a(this, f.a)) {
                    bl3 = true;
                } else {
                    this.d = (byte)this.j;
                    if (this.j == true) {
                        this.e(4);
                    } else if (this.j == false) {
                        this.e(6);
                    } else if (this.j == 2) {
                        this.e(5);
                    } else if (this.j == 3) {
                        this.e(7);
                    }
                }
                if (bl3) {
                    this.o = bl;
                    this.p = bl2;
                    if (this.j == true) {
                        this.e(0);
                    } else if (this.j == false) {
                        this.e(2);
                    } else if (this.j == 2) {
                        this.e(1);
                    } else if (this.j == 3) {
                        this.e(3);
                    }
                }
            }
            if (this.o == this.t && this.p == this.u) {
                this.b = (byte)(this.b + 1);
                this.c = 1;
            }
        }
    }

    public void e(int n2, int n3) {
        this.t = (short)n2;
        this.u = (short)n3;
    }

    public void a(i i2) {
        this.a = i2;
    }

    public void a(String string) {
        this.b = string;
    }

    public boolean a(String string) {
        if (this.a == null && this.b != null && !this.b.equals("")) {
            this.a(j.a(this.b, (y)((Object)this.a)));
        }
        if (this.a != null) {
            this.a.a(string);
            return true;
        }
        return false;
    }

    public void a(i i2, String string) {
        if (string.equals("addToMap")) {
            f.a(this);
        } else if (string.equals("initKSpriteX")) {
            String string2 = i2.a();
            String string3 = i2.a();
            this.c = (byte)j.a(string3, string2);
            j.a(string2);
        } else if (string.equals("faceToPlayer")) {
            this.j = (ac)((byte)(a ^ 1));
            switch (a) {
                case 1: {
                    this.e(2);
                    break;
                }
                case 0: {
                    this.e(0);
                    break;
                }
                case 2: {
                    this.e(3);
                    break;
                }
                case 3: {
                    this.e(1);
                }
            }
        } else if (string.equals("backToPlayer")) {
            this.e(a);
        } else if (string.equals("setAction")) {
            this.e(i2.e());
        } else if (string.equals("getId")) {
            i2.g(this.s);
        } else if (string.equals("setRoute")) {
            this.a = i2.a();
            boolean bl = i2.a();
            String string4 = i2.a();
            this.b(string4);
            if (bl) {
                this.b = i2;
                this.b.a(false);
            } else {
                this.b = null;
            }
        } else if (!string.equals("moveTo") && string.equals("setSpeed")) {
            this.o = (byte)i2.e();
            this.n = (byte)i2.e();
        }
    }

    public void a(String string, int n2, byte[] byArray) {
        if (this.b == null) {
            this.b = new Vector();
            this.d = new byte[0];
            this.f = (byte)Math.abs(n2);
        }
        this.m = true;
        this.b.addElement(string);
        this.b.addElement(byArray);
        byte[] byArray2 = this.d;
        this.d = new byte[this.b.size() / 2];
        System.arraycopy(byArray2, 0, this.d, 0, byArray2.length);
        this.d[this.d.length - 1] = (byte)n2;
    }

    private void b(String string) {
        int n2 = string.length();
        if (n2 % 2 != 0) {
            af.a("setRoute wrong:" + string);
            return;
        }
        int n3 = n2 / 2;
        this.a = new String[n3];
        for (int i2 = 0; i2 < n3; ++i2) {
            this.a[i2] = string.substring(i2 * 2, i2 * 2 + 2);
        }
        this.b = 0;
        this.c = 1;
        this.d = (byte)this.j;
        this.l(30);
    }

    public void f(int n2, int n3) {
        if (this.q) {
            if (this.o - n2 <= -(this.q / 2)) {
                this.j = (ac)3;
            } else if (this.o - n2 > this.q / 2) {
                this.j = (ac)2;
            } else if (this.p - n3 <= -(this.r / 2)) {
                this.j = (ac)true;
            } else if (this.p - n3 > this.r / 2) {
                this.j = (ac)false;
            } else {
                this.q = false;
                this.a(true);
            }
            if (this.f == 0) {
                this.a(true);
            }
        }
    }

    public void a(boolean bl) {
        if (this.k == true || bl) {
            this.l(0);
            if (this.j == true) {
                this.e(0);
            } else if (this.j == false) {
                this.e(2);
            } else if (this.j == 2) {
                this.e(1);
            } else if (this.j == 3) {
                this.e(3);
            }
        }
    }

    public void g(int n2, int n3) {
        this.n = (byte)n2;
        this.o = (byte)n3;
    }

    public void c(int n2, int n3, int n4) {
        this.F = (byte)n2;
        this.G = (byte)n3;
        this.D = (byte)n4;
        this.E = 0;
        this.H = this.G;
        this.n = false;
        this.I = 0;
        this.J = (byte)-1;
        this.e(this.D);
        this.l(10);
    }

    public void e(ac ac2) {
        if (this.j == null || ac2 == null) {
            this.j = ac2;
        }
    }

    public void e(int n2) {
        if (n2 >= this.c.d()) {
            return;
        }
        this.c.a(n2);
        if (this.k != null) {
            this.k.a(n2);
        }
    }
}

