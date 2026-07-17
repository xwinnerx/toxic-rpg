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
public class ag {
    public int a;
    int b;
    int c;
    int d;
    int e;
    ai[] a;
    int[] a;

    public ag(int n2, int n3, int n4, int n5, int n6, ai[] aiArray) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.e = n6;
        this.a = aiArray;
        this.a = new int[aiArray.length];
        this.a();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static ag a(String string) {
        InputStream inputStream = "".getClass().getResourceAsStream(string);
        if (inputStream == null) {
            return null;
        }
        ag ag2 = null;
        try {
            short s2 = j.a(string);
            if (s2 == -1) {
                System.out.println("\u83b7\u53d6\u56fe\u7247\u9519\u8bef     " + string);
                ag ag3 = null;
                return ag3;
            }
            if (t.a(inputStream, 0) != 1112753492) {
                ag ag4 = null;
                return ag4;
            }
            if (t.a(inputStream) != 1) {
                ag ag5 = null;
                return ag5;
            }
            int n2 = t.b(inputStream, 1);
            int n3 = t.b(inputStream, 1);
            int n4 = t.b(inputStream, 1);
            int n5 = t.b(inputStream, 1);
            int n6 = t.a(inputStream, 1);
            ai[] aiArray = new ai[n6];
            for (int i2 = 0; i2 < n6; ++i2) {
                int[] nArray;
                int n7 = t.a(inputStream);
                int n8 = t.a(inputStream);
                int n9 = t.a(inputStream);
                int n10 = t.a(inputStream);
                int n11 = t.a(inputStream);
                int n12 = t.a(inputStream);
                if (n12 != 0) {
                    nArray = new int[n12];
                    for (int i3 = 0; i3 < n12; ++i3) {
                        nArray[i3] = t.a(inputStream, 1);
                    }
                } else {
                    nArray = null;
                }
                aiArray[i2] = new ai(n7, n8, n9, n10, n11, nArray);
            }
            ag2 = new ag(s2, n2, n3, n4, n5, aiArray);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        finally {
            try {
                inputStream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        return ag2;
    }

    public void a() {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2] = i2;
        }
    }

    public final ai a(int n2) {
        if (this.a == null) {
            return null;
        }
        if (n2 < 0 || n2 >= this.a.length) {
            return null;
        }
        return this.a[n2];
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6 = n4;
        if (n6 > this.a.length - 1 || n6 < 0) {
            return;
        }
        n6 = this.a[n6];
        int n7 = n6 % this.d * this.b;
        int n8 = n6 / this.d * this.c;
        if (graphics != null) {
            if (s.b) {
                j.a(graphics, j.a(this.a, n6, n5, false), n2, n3, 0, 0, this.b, this.c, 20, n5, false);
            } else {
                j.a(graphics, this.a, n2, n3, n7, n8, this.b, this.c, 20, n5);
            }
        } else if (s.b) {
            j.a(this.a, n2, n3, n6, this.b, this.c, 20, n5, n3 + this.a[n6].b * this.c, false);
        } else {
            j.a(this.a, n2, n3, n7, n8, this.b, this.c, 20, n5, n3 + this.a[n6].b * this.c);
        }
    }

    public void b() {
        j.c(this.a);
    }
}

