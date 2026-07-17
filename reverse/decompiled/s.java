/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class s {
    public static String a;
    public static String b;
    private short c;
    private short d;
    public short a;
    public short b;
    public static boolean a;
    protected int a;
    protected int b;
    public int c;
    public int d;
    protected int e;
    protected int f;
    protected ag[] a;
    protected w[] a;
    protected aa[] a;
    g a;
    public static boolean b;
    public static c a;
    boolean c;
    a a;
    int g = 0;
    public byte a = 0;

    public void a(g g2) {
        this.a = g2;
    }

    public aa[] a() {
        return this.a;
    }

    public int a() {
        return this.a.length;
    }

    public static void a(s s2) {
        a = new c(s2);
        a.a(a);
        a.a(0, 0, Math.min(af.b, s2.a), Math.min(af.c, s2.b));
        a.b(af.b, af.c);
    }

    public static void b(s s2) {
        a.a(0, 0, Math.min(af.b, s2.a), Math.min(af.c, s2.b));
        a.a();
    }

    public boolean a(String string) {
        b = string;
        int n2 = string.lastIndexOf(47);
        a = null;
        a = n2 < 1 ? "" : string.substring(0, n2);
        this.a = new a();
        this.c = this.a.a(string);
        return this.c;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(int n2) {
        if (!this.c) return false;
        switch (n2) {
            case 0: {
                String string = this.a.a("NAME", null);
                if (string == null) {
                    af.a("\u627e\u4e0d\u5230\u5730\u56fe\u540d\u79f0\u5b57\u6bb5:" + b);
                    return false;
                }
                int n3 = 0;
                int n4 = 0;
                String string2 = this.a.a("SIZE", null);
                if (string2 == null) {
                    af.a("\u627e\u4e0d\u5230\u5730\u56fe\u5927\u5c0f\u5b57\u6bb5:" + b);
                    return false;
                }
                String[] stringArray = t.a(string2, ',');
                if (stringArray == null) {
                    af.a("\u89e3\u6790\u5730\u56fe\u5927\u5c0f\u5b57\u6bb5\u51fa\u9519:" + b);
                    return false;
                }
                n4 = Integer.parseInt(stringArray[0]);
                if (stringArray.length > 1) {
                    n3 = Integer.parseInt(stringArray[1]);
                }
                this.a = n4;
                this.b = n3;
                return true;
            }
            case 1: {
                String string = this.a.a("TILESET", null);
                if (string == null) {
                    af.a("\u627e\u4e0d\u5230\u56fe\u5757\u96c6\u5b57\u6bb5:" + b);
                    return false;
                }
                String[] stringArray = t.a(string, ',');
                if (stringArray == null) {
                    af.a("\u89e3\u6790\u56fe\u5757\u96c6\u5b57\u6bb5\u51fa\u9519:" + b);
                    return false;
                }
                ag[] agArray = new ag[stringArray.length];
                int n5 = 0;
                while (true) {
                    if (n5 >= stringArray.length) {
                        this.a = agArray;
                        return true;
                    }
                    agArray[n5] = ag.a("/map" + stringArray[n5]);
                    if (agArray[n5] == null) {
                        af.a("\u4e0d\u80fd\u52a0\u8f7d\u56fe\u5757\u96c6:" + b + "," + "/map" + stringArray[n5]);
                        return false;
                    }
                    ++n5;
                }
            }
            case 2: {
                String string = this.a.a("LAYER", null);
                if (string == null) {
                    af.a("\u627e\u4e0d\u5230\u56fe\u5c42\u5b57\u6bb5:" + b);
                    return false;
                }
                String[] stringArray = t.a(string, ',');
                if (stringArray == null) {
                    af.a("\u89e3\u6790\u56fe\u5c42\u5b57\u6bb5\u51fa\u9519:" + b);
                    return false;
                }
                w[] wArray = new w[stringArray.length];
                int n6 = 0;
                while (true) {
                    if (n6 >= stringArray.length) {
                        this.a = wArray;
                        return true;
                    }
                    wArray[n6] = w.a(a + stringArray[n6]);
                    if (wArray[n6] == null) {
                        af.a("\u4e0d\u80fd\u52a0\u8f7d\u56fe\u5c42:" + b + "," + a + stringArray[n6]);
                        return false;
                    }
                    ++n6;
                }
            }
            case 3: {
                String string = this.a.a("OBJECT", null);
                if (string == null) {
                    af.a("\u627e\u4e0d\u5230\u4e8b\u4ef6\u5b57\u6bb5:" + b);
                    return false;
                }
                String string3 = this.a.a("EVENT", null);
                if (string3 == null) {
                    af.a("\u627e\u4e0d\u5230\u4e8b\u4ef6\u5b57\u6bb5:" + b);
                    return false;
                }
                aa[] aaArray = aa.a(a + string3);
                InputStream inputStream = "".getClass().getResourceAsStream(a + string);
                if (inputStream != null) {
                    try {
                        if (t.a(inputStream, 0) != 1112490570) {
                            boolean bl = false;
                            return bl;
                        }
                        if (t.a(inputStream) != 1) {
                            boolean bl = false;
                            return bl;
                        }
                        int n7 = t.b(inputStream, 1);
                        for (int i2 = 0; i2 < n7; ++i2) {
                            int n8;
                            String string4;
                            int n9;
                            int n10;
                            int n11;
                            int n12 = t.a(inputStream);
                            if (this.a.a(n12, n11 = t.a(inputStream), n10 = t.b(inputStream, 1), n9 = t.b(inputStream, 1), string4 = t.a(inputStream, 0), n8 = t.a(inputStream, 1))) continue;
                            boolean bl = false;
                            return bl;
                        }
                    }
                    catch (IOException iOException) {
                        af.a("\u5bf9\u8c61\u52a0\u8f7d\u51fa\u9519:" + b + "," + a + string);
                    }
                    finally {
                        try {
                            inputStream.close();
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                        }
                    }
                }
                this.a = aaArray;
                return true;
            }
            case 4: {
                this.a = (short)(this.a * 16);
                this.b = (short)(this.b * 16);
                if (a == null) {
                    s.a(this);
                }
                s.b(this);
                return true;
            }
        }
        this.c = false;
        return true;
    }

    public void a() {
    }

    public void a(Graphics graphics) {
        int n2 = this.c / 16;
        int n3 = this.d / 16;
        int n4 = (this.c + this.e) / 16;
        int n5 = (this.d + this.f) / 16;
        n2 = Math.max(0, n2);
        n2 = Math.min(this.a - 1, n2);
        n4 = Math.max(0, n4);
        n4 = Math.min(this.a - 1, n4);
        n3 = Math.max(0, n3);
        n3 = Math.min(this.b - 1, n3);
        n5 = Math.max(0, n5);
        n5 = Math.min(this.b - 1, n5);
        int n6 = this.c + n2 * 16 - this.c;
        int n7 = this.d + n3 * 16 - this.d;
        graphics.clipRect((int)this.c, (int)this.d, this.e, this.f);
        if (a != null) {
            a.a(false);
            a.a(this.d(), this.e());
            a.b();
            if (this.a % 3 == 0 || this.a % 3 == 2) {
                a.a(graphics);
            }
        }
        this.a(graphics, n6, n7, n2, n3, n4, n5);
    }

    public void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = 0;
        ag ag2 = null;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        if (this.a == null) {
            return;
        }
        for (int i2 = 1; i2 < this.a.length; ++i2) {
            w w2 = this.a(i2);
            int n12 = w2.c();
            int n13 = w2.d();
            int n14 = n2;
            int n15 = n3;
            for (int i3 = n5; i3 <= n7; ++i3) {
                for (int i4 = n4; i4 <= n6; ++i4) {
                    n8 = w2.a(i4, i3);
                    n9 = w2.a(n8);
                    if (n9 == 0) {
                        n14 += n12;
                        continue;
                    }
                    ag2 = this.a(n9 - 1);
                    if (ag2 == null) {
                        n14 += n12;
                        continue;
                    }
                    n10 = w2.b(n8) - 1;
                    n11 = w2.c(n8);
                    ai ai2 = ag2.a(n10);
                    if (ai2 != null) {
                        int n16 = ai2.a();
                        if (this.a % 3 == 0 || this.a % 3 == 1) {
                            ag2.a(null, n14, n15, n10, n11);
                        }
                    }
                    n14 += n12;
                }
                n15 += n13;
                n14 = n2;
            }
        }
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public w a(int n2) {
        if (n2 < 0 || n2 > this.a.length) {
            throw new IndexOutOfBoundsException();
        }
        w w2 = this.a[n2];
        return w2;
    }

    public ag a(int n2) {
        if (this.a == null || n2 > this.a.length - 1) {
            return null;
        }
        int n3 = n2;
        return this.a[n3];
    }

    public ai a(int n2, int n3, int n4) {
        if (n2 < 0 || n2 > this.a.length) {
            throw new IndexOutOfBoundsException();
        }
        w w2 = this.a[n2];
        int n5 = w2.b(n3, n4);
        if (n5 >= 0) {
            ag ag2 = this.a(n5);
            if (ag2 == null) {
                return null;
            }
            int n6 = w2.c(n3, n4);
            if (n6 >= 0) {
                return ag2.a(n6);
            }
        }
        return null;
    }

    public void a(int n2, int n3) {
        if (n2 < 0) {
            this.c = 0;
        } else if (n2 + this.e > this.a) {
            this.c = this.a - this.e;
            if (this.c < 0) {
                this.c = 0;
            }
        } else {
            this.c = n2;
        }
        if (n3 < 0) {
            this.d = 0;
        } else if (n3 + this.f > this.b) {
            this.d = this.b - this.f;
            if (this.d < 0) {
                this.d = 0;
            }
        } else {
            this.d = n3;
        }
    }

    public void b(int n2, int n3) {
        this.e = n2 < 0 ? 0 : (n2 > this.a ? n2 : n2);
        this.f = n3 < 0 ? 0 : (n3 > this.b ? n3 : n3);
    }

    public void c(int n2, int n3) {
        this.a(this.c + n2, this.d + n3);
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.d;
    }

    public void a(int n2) {
        if (this.a == null) {
            return;
        }
        int n3 = this.a.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            this.a[i2].a += n2;
            if (b) {
                j.a(this.a[i2].a, 16);
                this.b(this.a[i2].a);
                continue;
            }
            j.a(this.a[i2].a);
        }
    }

    public void b() {
        a = null;
        if (this.a != null) {
            int n2 = this.a.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a[i2].b();
            }
        }
        this.a = null;
        this.a = null;
        this.a = null;
    }

    public void b(int n2) {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            w w2 = this.a[i2];
            for (int i3 = 0; i3 < w2.c; ++i3) {
                for (int i4 = 0; i4 < w2.d; ++i4) {
                    ag ag2;
                    int n3 = w2.a(i3, i4);
                    int n4 = w2.a(n3);
                    if (n4 == 0 || (ag2 = this.a(n4 - 1)) == null) continue;
                    int n5 = w2.b(n3) - 1;
                    int n6 = w2.c(n3);
                    ai ai2 = ag2.a(n5);
                    if (ai2 == null || n6 == 0 || n5 > ag2.a.length - 1 || n5 < 0) continue;
                    j.a(n2, ag2.a[n5], n6, false);
                }
            }
        }
    }

    static {
        a = false;
        b = false;
    }
}

