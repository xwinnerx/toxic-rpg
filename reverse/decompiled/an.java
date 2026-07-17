/*
 * Decompiled with CFR 0.152.
 */
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class an {
    public static boolean a = true;
    public static String a = "";
    private static boolean c = true;
    protected int a;
    protected int b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;
    protected int[] a;
    protected int[] b;
    protected int[] c;
    protected int[] d;
    protected boolean b;
    protected String b;
    protected InputStream a;
    protected int g;
    public static Hashtable a = new Hashtable();
    static Vector a = new Vector();

    private an() {
    }

    public static an a(String string) {
        if (string == null || string.length() < 2) {
            return null;
        }
        Object var1_1 = null;
        InputStream inputStream = null;
        inputStream = string.getClass().getResourceAsStream(string);
        if (inputStream == null) {
            return null;
        }
        try {
            int n2;
            int n3 = an.a(inputStream, 0);
            int n4 = an.a(inputStream);
            int n5 = an.a(inputStream);
            int n6 = (n5 & 0x80) >> 7;
            int n7 = (n5 & 0x40) >> 6;
            int n8 = n5 & 0xF;
            int n9 = an.b(inputStream, n6);
            int n10 = an.b(inputStream, n6);
            int n11 = an.b(inputStream, n6);
            if (n3 != 21059) {
                return null;
            }
            if (n8 != 1) {
                return null;
            }
            if (n4 != 1) {
                return null;
            }
            int[] nArray = new int[n11];
            int[] nArray2 = new int[n11];
            int[] nArray3 = new int[n11];
            int[] nArray4 = new int[n11];
            for (n2 = 0; n2 < n11; ++n2) {
                nArray[n2] = an.b(inputStream, n6);
            }
            for (n2 = 0; n2 < n11; ++n2) {
                nArray2[n2] = an.b(inputStream, n6);
                nArray3[n2] = an.b(inputStream, n6);
                nArray4[n2] = an.b(inputStream, n6);
            }
            an an2 = new an();
            if (an2 != null) {
                an2.a = n3;
                an2.b = n4;
                an2.c = n5;
                an2.d = n9;
                an2.e = n10;
                an2.f = n11;
                an2.a = nArray;
                an2.b = nArray2;
                an2.c = nArray3;
                an2.d = nArray4;
                an2.b = n7 == 1;
                an2.b = string;
                an2.a = inputStream;
                an2.g = 0;
                return an2;
            }
        }
        catch (Exception exception) {
            inputStream.close();
            throw exception;
        }
        return null;
    }

    public void a() {
        if (this.b == null) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.b = null;
        this.g = 0;
        if (this.a != null) {
            this.a.close();
        }
        this.a = null;
    }

    /*
     * Unable to fully structure code
     */
    public void b() {
        if (this.b == null) {
            return;
        }
        if (this.a == null) {
            return;
        }
        if (an.c) {
            try {
                this.a.reset();
            }
            catch (IOException var1_1) {
                an.c = false;
                this.a.close();
                this.a = this.b.getClass().getResourceAsStream(this.b);
                if (this.a != null) ** GOTO lbl21
                throw new IOException();
            }
        } else {
            if (this.a != null) {
                this.a.close();
                this.a = null;
            }
            this.a = this.b.getClass().getResourceAsStream(this.b);
            if (this.a == null) {
                throw new IOException();
            }
        }
lbl21:
        // 4 sources

        this.a.skip(16 + this.f * 16);
        this.g = 0;
    }

    public int a(String string) {
        int n2;
        string = string.toUpperCase();
        int n3 = string.hashCode();
        int n4 = n2 = (n3 & Integer.MAX_VALUE) % this.f;
        while (this.a[n4] != n3 && this.a[n4 = (n4 + 1) % this.f] != n3) {
            if (n4 != n2) continue;
            return -1;
        }
        return n4;
    }

    public byte[] a(String string) {
        return this.a(string, a);
    }

    public byte[] a(String string, boolean bl) {
        if (bl) {
            int n2 = this.a(string);
            System.out.println("name     " + string);
            System.out.println("index     " + n2);
            if (n2 == -1) {
                return null;
            }
            int n3 = this.b[n2];
            int n4 = this.c[n2];
            int n5 = this.d[n2];
            int n6 = n3 - this.g;
            if (n6 < 0) {
                try {
                    this.b();
                    this.a.skip(n3);
                    this.g = n3;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            } else {
                this.g += n6;
                this.a.skip(n6);
            }
            byte[] byArray = new byte[n4];
            if (byArray == null) {
                return null;
            }
            this.g += n4;
            if (this.a.read(byArray, 0, byArray.length) != n4) {
                return null;
            }
            return byArray;
        }
        InputStream inputStream = string.getClass().getResourceAsStream(string);
        if (inputStream == null) {
            return null;
        }
        byte[] byArray = new byte[inputStream.available()];
        inputStream.read(byArray, 0, byArray.length);
        inputStream.close();
        return byArray;
    }

    public static int a(InputStream inputStream) {
        int n2 = inputStream.read();
        if (n2 < 0) {
            throw new EOFException();
        }
        return n2;
    }

    public static int a(InputStream inputStream, int n2) {
        int n3;
        int n4 = inputStream.read();
        if ((n4 | (n3 = inputStream.read())) < 0) {
            throw new EOFException();
        }
        if (n2 == 0) {
            return (n4 & 0xFF) << 8 | (n3 & 0xFF) << 0;
        }
        return (n4 & 0xFF) << 0 | (n3 & 0xFF) << 8;
    }

    public static int b(InputStream inputStream, int n2) {
        int n3;
        int n4;
        int n5;
        int n6 = inputStream.read();
        if ((n6 | (n5 = inputStream.read()) | (n4 = inputStream.read()) | (n3 = inputStream.read())) < 0) {
            throw new EOFException();
        }
        if (n2 == 0) {
            return (n6 & 0xFF) << 24 | (n5 & 0xFF) << 16 | (n4 & 0xFF) << 8 | (n3 & 0xFF) << 0;
        }
        return (n6 & 0xFF) << 0 | (n5 & 0xFF) << 8 | (n4 & 0xFF) << 16 | (n3 & 0xFF) << 24;
    }
}

