/*
 * Decompiled with CFR 0.152.
 */
import java.io.EOFException;
import java.io.InputStream;
import java.util.Hashtable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u {
    protected int a;
    protected int b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;
    protected int g;
    protected int h;
    protected int i;
    protected byte[] a;
    protected String[] a;
    protected Hashtable a;
    protected Object[] a;

    private u() {
    }

    public static u a(String string) {
        InputStream inputStream = string.getClass().getResourceAsStream(string);
        if (inputStream == null) {
            return null;
        }
        try {
            int n2 = u.a(inputStream, 0);
            int n3 = u.a(inputStream);
            int n4 = u.a(inputStream);
            int n5 = (n4 & 0x80) >> 7;
            int n6 = n4 & 0xF;
            int n7 = u.b(inputStream, n5);
            int n8 = u.a(inputStream);
            int n9 = u.a(inputStream);
            int n10 = u.a(inputStream, n5);
            if (n2 != 17474) {
                u u2 = null;
                return u2;
            }
            if (n6 != 1) {
                u u3 = null;
                return u3;
            }
            if (n3 != 1) {
                u u4 = null;
                return u4;
            }
            if (n8 < 0 || n8 >= n9) {
                u u5 = null;
                return u5;
            }
            byte[] byArray = new byte[n9];
            String[] stringArray = new String[n9];
            Object[] objectArray = new Object[n9];
            block22: for (int i2 = 0; i2 < n9; ++i2) {
                byArray[i2] = (byte)u.a(inputStream);
                stringArray[i2] = u.a(inputStream, n5, n6);
                switch (byArray[i2]) {
                    case 1: {
                        objectArray[i2] = new byte[n10];
                        continue block22;
                    }
                    case 2: {
                        objectArray[i2] = new short[n10];
                        continue block22;
                    }
                    case 3: {
                        objectArray[i2] = new int[n10];
                        continue block22;
                    }
                    case 4: {
                        objectArray[i2] = new String[n10];
                        continue block22;
                    }
                    default: {
                        u u6 = null;
                        return u6;
                    }
                }
            }
            Hashtable<Object, Integer> hashtable = new Hashtable<Object, Integer>(n10);
            String string2 = null;
            Integer n11 = null;
            for (int i3 = 0; i3 < n10; ++i3) {
                block24: for (int i4 = 0; i4 < n9; ++i4) {
                    Object object = objectArray[i4];
                    switch (byArray[i4]) {
                        case 1: {
                            Object[] objectArray2 = (byte[])object;
                            objectArray2[i3] = (byte)u.a(inputStream);
                            if (i4 != n8) continue block24;
                            string2 = "" + objectArray2[i3];
                            n11 = new Integer(i3);
                            continue block24;
                        }
                        case 2: {
                            Object[] objectArray2 = (short[])object;
                            objectArray2[i3] = (short)u.a(inputStream, n5);
                            if (i4 != n8) continue block24;
                            string2 = "" + objectArray2[i3];
                            n11 = new Integer(i3);
                            continue block24;
                        }
                        case 3: {
                            Object[] objectArray2 = (int[])object;
                            objectArray2[i3] = u.b(inputStream, n5);
                            if (i4 != n8) continue block24;
                            string2 = "" + objectArray2[i3];
                            n11 = new Integer(i3);
                            continue block24;
                        }
                        case 4: {
                            Object[] objectArray2 = (String[])object;
                            objectArray2[i3] = (byte)u.a(inputStream, n5, n6);
                            if (i4 != n8) continue block24;
                            string2 = (String)objectArray2[i3];
                            n11 = new Integer(i3);
                            continue block24;
                        }
                    }
                }
                hashtable.put(string2, n11);
            }
            u u7 = new u();
            if (u7 != null) {
                u7.a = n2;
                u7.b = n4;
                u7.c = n7;
                u7.d = n3;
                u7.e = n8;
                u7.f = n9;
                u7.g = n10;
                u7.h = n5;
                u7.i = n6;
                u7.a = byArray;
                u7.a = stringArray;
                u7.a = hashtable;
                u7.a = objectArray;
                u u8 = u7;
                return u8;
            }
        }
        catch (Exception exception) {
            throw exception;
        }
        finally {
            inputStream.close();
        }
        return null;
    }

    public void a() {
        this.a = null;
        this.a = null;
        this.a.clear();
        this.a = null;
    }

    public int a() {
        return this.g;
    }

    public String[] a(int n2) {
        String[] stringArray = new String[this.f];
        block6: for (int i2 = 0; i2 < this.f; ++i2) {
            Object object = this.a[i2];
            switch (this.a[i2]) {
                case 1: {
                    Object[] objectArray = (byte[])object;
                    stringArray[i2] = "" + (objectArray[n2] & 0xFF);
                    continue block6;
                }
                case 2: {
                    Object[] objectArray = (short[])object;
                    stringArray[i2] = "" + (objectArray[n2] & 0xFFFF);
                    continue block6;
                }
                case 3: {
                    Object[] objectArray = (int[])object;
                    stringArray[i2] = "" + (objectArray[n2] & 0xFFFFFFFF);
                    continue block6;
                }
                case 4: {
                    Object[] objectArray = (String[])object;
                    stringArray[i2] = (String)objectArray[n2];
                }
            }
        }
        return stringArray;
    }

    public String[] a(String string) {
        Integer n2 = (Integer)this.a.get(string);
        if (n2 != null) {
            int n3 = n2;
            return this.a(n3);
        }
        return null;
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

    public static String a(InputStream inputStream, int n2, int n3) {
        if (n3 != 0 && n3 == 1) {
            int n4 = u.a(inputStream, n2);
            int n5 = n4 / 2;
            char[] cArray = new char[n5];
            for (int i2 = 0; i2 < n5; ++i2) {
                cArray[i2] = (char)u.a(inputStream, n2);
            }
            return new String(cArray);
        }
        throw new IllegalArgumentException();
    }
}

