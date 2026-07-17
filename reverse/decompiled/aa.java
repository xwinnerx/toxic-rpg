/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aa {
    short a;
    short b;
    short c;
    String a;

    public aa(int n2, int n3, int n4, String string) {
        this.a = (short)n2;
        this.b = (short)n3;
        this.c = (short)n4;
        this.a = string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static aa[] a(String string) {
        if (string == null) {
            return null;
        }
        InputStream inputStream = "".getClass().getResourceAsStream(string);
        if (inputStream == null) {
            return null;
        }
        try {
            if (t.a(inputStream, 0) != 1111840325) {
                aa[] aaArray = null;
                return aaArray;
            }
            if (t.a(inputStream) != 1) {
                aa[] aaArray = null;
                return aaArray;
            }
            int n2 = t.b(inputStream, 1);
            aa[] aaArray = new aa[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = t.b(inputStream, 1);
                int n4 = t.b(inputStream, 1);
                int n5 = t.b(inputStream, 1);
                String string2 = t.a(inputStream, 0);
                string2 = s.a + string2;
                aaArray[i2] = new aa(n3, n4, n5, string2);
            }
            aa[] aaArray2 = aaArray;
            return aaArray2;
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
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public String a() {
        return this.a;
    }
}

