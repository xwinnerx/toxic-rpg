/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class w {
    int a;
    int b;
    int c;
    int d;
    short[] a;

    public w(int n2, int n3, int n4, int n5, short[] sArray) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.a = sArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static w a(String string) {
        InputStream inputStream = "".getClass().getResourceAsStream(string);
        if (inputStream == null) {
            return null;
        }
        try {
            w w2;
            if (t.a(inputStream, 0) != 1112293721) {
                w w3 = null;
                return w3;
            }
            if (t.a(inputStream) != 3) {
                w w4 = null;
                return w4;
            }
            int n2 = t.b(inputStream, 1);
            int n3 = t.b(inputStream, 1);
            int n4 = t.b(inputStream, 1);
            int n5 = t.b(inputStream, 1);
            int n6 = n4 * n5;
            short[] sArray = new short[n6];
            for (int i2 = 0; i2 < n6; ++i2) {
                sArray[i2] = (short)t.b(inputStream, 1);
            }
            w w5 = w2 = new w(n2, n3, n4, n5, sArray);
            return w5;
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
        return null;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public int a(int n2, int n3) {
        if (n2 < 0 || n2 >= this.c || n3 < 0 || n3 >= this.d) {
            throw new IndexOutOfBoundsException();
        }
        return this.a[n3 * this.c + n2];
    }

    public int a(int n2) {
        return n2 >> 12 & 0xF;
    }

    public int b(int n2) {
        return n2 >> 0 & 0x1FF;
    }

    public int c(int n2) {
        return n2 >> 9 & 7;
    }

    public int b(int n2, int n3) {
        return this.a(this.a(n2, n3)) - 1;
    }

    public int c(int n2, int n3) {
        return this.b(this.a(n2, n3)) - 1;
    }
}

