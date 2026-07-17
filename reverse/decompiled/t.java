/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 */
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Font;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t {
    public static boolean a = true;
    public static boolean b = true;
    public static boolean c = true;
    public static boolean d = false;
    private static Random a = new Random();
    public static int[] a = new int[8];
    public static int a = 7;
    public static int b = 7;
    static short a = (short)1024;
    public static short b = 0;
    public static String a = "";
    public static Vector a;
    public static short c;
    public static byte a;
    static u a;
    static String b;

    public static int a(int n2) {
        int n3 = 1;
        if ((n2 %= 1000) < 0) {
            n2 += 1000;
        }
        if (n2 > 250) {
            if (n2 < 500) {
                n2 = 500 - n2;
            } else if (n2 < 750) {
                n3 = -1;
                n2 -= 500;
            } else {
                n3 = -1;
                n2 = 1000 - n2;
            }
        }
        n2 = n2 * 3141 * 2 / 1000;
        int n4 = n2 * n2 / 1000;
        long l2 = n2 * 1000000 + n2 * (-n4 / 6 * 1000 + n4 * n4 / 120);
        return (int)(l2 / 1005000L) * n3;
    }

    public static int b(int n2) {
        return t.a(n2 + 250);
    }

    public static final int c(int n2) {
        long l2 = 0L;
        if (n2 > 0) {
            l2 = 1L;
            l2 = (l2 + (long)n2 / l2) / 2L;
            while (l2 * l2 > (long)n2) {
                l2 = (l2 + (long)n2 / l2) / 2L;
            }
        }
        return (int)l2;
    }

    public static void a(int n2, String string, int n3, int n4, int n5, int n6, int n7) {
        char[] cArray = string.toCharArray();
        int n8 = cArray.length;
        for (int i2 = 0; i2 < n8; ++i2) {
            t.a(a[n2], cArray[i2] - 48, n3 + i2 * n5, n4, n5, n6, n7);
        }
    }

    public static void a(int n2, String string, int n3, int n4, int n5) {
        t.b(n2, string, n3, n4, a, b, n5);
    }

    public static void b(int n2, String string, int n3, int n4, int n5, int n6, int n7) {
        char[] cArray = string.toCharArray();
        int n8 = cArray.length;
        int n9 = 0;
        for (int i2 = n8 - 1; i2 >= 0; --i2) {
            t.a(a[n2], cArray[i2] - 48, n3 - n9++ * n5, n4, n5, n6, n7);
        }
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (n3 == -1) {
            n3 = 10;
        } else if (n3 == -5) {
            n3 = 10;
        } else if (n3 == -11) {
            n3 = 11;
        } else if (n3 < 0 || n3 > 9) {
            af.a("paintOneNum wrong :" + n3);
        }
        j.a(n2, n4, n5, n3 * n6, 0, n6, n7, 20, 0, n8);
    }

    public static int d(int n2) {
        return Math.abs(a.nextInt()) % n2;
    }

    public static int a(int n2, int n3) {
        return t.d(Math.abs(n3 - n2) + 1) + Math.min(n2, n3);
    }

    public static String[] a(String string, char c2) {
        int n2;
        if (string == null) {
            return null;
        }
        Vector<String> vector = new Vector<String>();
        int n3 = 0;
        int n4 = string.length();
        for (n2 = 0; n2 < n4; ++n2) {
            if (string.charAt(n2) == c2) {
                if (n2 - n3 >= 1) {
                    vector.addElement(string.substring(n3, n2));
                }
                n3 = n2 + 1;
                continue;
            }
            if (n2 != n4 - 1) continue;
            vector.addElement(string.substring(n3, n4));
        }
        n2 = vector.size();
        if (n2 == 0) {
            return null;
        }
        String[] stringArray = new String[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = (String)vector.elementAt(i2);
        }
        return stringArray;
    }

    public static int a(String[] stringArray) {
        int n2 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n3 = af.a.stringWidth(stringArray[i2]);
            if (n3 <= n2) continue;
            n2 = n3;
        }
        return n2;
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
        int n4;
        int n5;
        int n6 = inputStream.read();
        if ((n6 | (n5 = inputStream.read()) | (n4 = inputStream.read()) | (n3 = inputStream.read())) < 0) {
            throw new EOFException();
        }
        if (n2 == 0) {
            return (n6 << 24) + (n5 << 16) + (n4 << 8) + (n3 << 0);
        }
        return (n6 << 0) + (n5 << 8) + (n4 << 16) + (n3 << 24);
    }

    public static int b(InputStream inputStream, int n2) {
        int n3;
        int n4 = inputStream.read();
        if ((n4 | (n3 = inputStream.read())) < 0) {
            throw new EOFException();
        }
        if (n2 == 0) {
            return (n4 << 8) + (n3 << 0);
        }
        return (n4 << 0) + (n3 << 8);
    }

    public static String a(InputStream inputStream, int n2) {
        try {
            switch (n2) {
                case 0: {
                    StringBuffer stringBuffer = new StringBuffer();
                    int n3 = t.a(inputStream);
                    stringBuffer.setLength(n3);
                    for (int i2 = 0; i2 < n3; ++i2) {
                        char c2 = (char)t.b(inputStream, 1);
                        stringBuffer.setCharAt(i2, c2);
                    }
                    return stringBuffer.toString();
                }
            }
            af.a("\u4e0d\u652f\u6301\u7684\u683c\u5f0f:" + n2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            af.a("\u5b57\u7b26\u4e32\u683c\u5f0f\u9519\u8bef:" + n2);
        }
        return null;
    }

    public static void a(String string, Font font, int n2, int n3, Vector vector) {
        char[] cArray = string.toCharArray();
        int n4 = 0;
        int n5 = -1;
        int n6 = 0;
        int n7 = 0;
        for (int i2 = 0; i2 < cArray.length; ++i2) {
            char c2 = cArray[i2];
            n7 += font.charWidth(c2);
            if (c2 == '\n') {
                vector.addElement(new String(cArray, n4, i2 - n4));
                n5 = -1;
                n4 = i2 + 1;
                n7 = 0;
                n2 = n3;
                i2 = n4;
                continue;
            }
            if (n7 >= n2 && i2 > 0) {
                if (n5 == -1) {
                    vector.addElement(new String(cArray, n4, --i2 - n4));
                    n4 = i2;
                    n7 = 0;
                } else {
                    n7 -= n6;
                    vector.addElement(new String(cArray, n4, n5 - n4));
                    n4 = n5 + 1;
                    n5 = -1;
                }
                n2 = n3;
                continue;
            }
            if (c2 != ' ' && c2 != '\t') continue;
            n5 = i2;
            n6 = n7;
        }
        vector.addElement(new String(cArray, n4, cArray.length - n4));
    }

    public static final void a(String string, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8;
        int n9;
        if (string == null) {
            return;
        }
        if (!a.equals(string)) {
            b = (short)n3;
            a = string;
            c = 0;
            a = null;
        }
        int n10 = n2;
        int n11 = n3;
        if (n6 == 17) {
            n10 = n2 - n4 / 2 + 1;
        }
        int n12 = string.length();
        int n13 = af.a + 1;
        int n14 = 0;
        int n15 = 0;
        int n16 = b;
        int n17 = 0;
        int n18 = n6;
        boolean bl = false;
        a = 0;
        if (a == null) {
            a = new Vector();
            for (n9 = 0; n9 < n12; ++n9) {
                if (n9 < n12 - 2) {
                    n8 = 0;
                    if (string.substring(n9, n9 + 2).equals("/n")) {
                        a.addElement(string.substring(n15, n9));
                        a.addElement("" + n6);
                        n8 = 1;
                    }
                    if (string.substring(n9, n9 + 2).equals("/m")) {
                        a.addElement(string.substring(n15, n9));
                        a.addElement("" + n6);
                        n8 = 1;
                        n6 = 17;
                    }
                    if (n8 != 0) {
                        n15 = n9 += 2;
                        if (n9 < n12 - 3) {
                            n14 = af.a.stringWidth(string.substring(n9 + 2, n9 + 3));
                        }
                    }
                }
                if ((n14 += af.a.stringWidth(string.substring(n9, n9 + 1))) >= n4) {
                    a.addElement(string.substring(n15, n9));
                    a.addElement("" + n6);
                    n15 = n9;
                    n14 = af.a.stringWidth(string.substring(n9, n9 + 1));
                    if (n6 != n18) {
                        n6 = n18;
                    }
                }
                if (n9 != n12 - 1) continue;
                a.addElement(string.substring(n15, n12));
                a.addElement("" + n6);
            }
        }
        if (a != null) {
            n9 = a.size();
            for (n8 = 0; n8 < n9; n8 += 2) {
                j.a((String)a.elementAt(n8), n2, n16, n10, n11, n4, n5, Integer.parseInt((String)a.elementAt(n8 + 1)), n7, 2000);
                a = (byte)(a + 1);
                if (n16 >= n3 && n8 == n9 - 2 && (n17 += n13) + n13 <= n5) {
                    bl = true;
                }
                n16 += n13;
            }
        }
        c = (short)(c + 1);
        if (n17 + n13 * 2 > n5 && !bl && c > 20) {
            b = (short)(b - 1);
            c = (short)20;
        } else if (n17 <= n5 && c > 25 + Math.abs(b) / 2) {
            b = (short)n3;
            c = 0;
        }
    }

    public static final void a(String string, int n2, int n3, int n4, int n5, int n6) {
        b = (short)n3;
        t.a(string, n2, n3, n4, (int)af.c, n5, n6);
    }

    public static final void a(String string, int n2, Vector vector) {
        if (string == null || vector == null) {
            return;
        }
        int n3 = string.length();
        int n4 = af.a + 1;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        for (int i2 = 0; i2 < n3 && !string.endsWith("/n"); ++i2) {
            if (i2 < n3 - 2 && string.substring(i2, i2 + 2).equals("/n")) {
                vector.addElement(string.substring(n6, i2));
                n6 = i2 += 2;
                n7 += n4;
                if (i2 + 3 >= n3) break;
                n5 = af.a.stringWidth(string.substring(i2 + 2, i2 + 3));
            }
            if ((n5 += af.a.stringWidth(string.substring(i2, i2 + 1))) >= n2) {
                vector.addElement(string.substring(n6, i2));
                n6 = i2;
                n7 += n4;
                if (i2 >= n3 - 1) break;
                n5 = af.a.stringWidth(string.substring(i2, i2 + 1));
            }
            if (i2 != n3 - 1) continue;
            vector.addElement(string.substring(n6, n3));
            break;
        }
    }

    public static void a(i i2) {
        d.a.removeAllElements();
        if (i2 == null) {
            return;
        }
        h.a(i2);
    }

    public static void a() {
        d.a.removeAllElements();
        h.b();
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (n4 == 0 || n5 == 0 || n8 == 0 || n9 == 0) {
            return false;
        }
        return n2 <= n6 + n8 && n6 <= n2 + n4 && n3 <= n7 + n9 && n7 <= n3 + n5;
    }

    public static boolean a(ac ac2, ac ac3, int n2, int n3) {
        short[] sArray = ac2.a(n2);
        short[] sArray2 = ac3.a(n3);
        if (sArray == null || sArray2 == null || sArray[2] == 0 || sArray[3] == 0 || sArray2[2] == 0 || sArray2[3] == 0) {
            return false;
        }
        return t.a(sArray[0] + ac2.a(), sArray[1] + ac2.b(), sArray[2], sArray[3], sArray2[0] + ac3.a(), sArray2[1] + ac3.b(), sArray2[2], sArray2[3]);
    }

    public static void b() {
        a = null;
        b = "";
    }

    public static u a(String string) {
        if (string == null) {
            return null;
        }
        try {
            a = null;
            a = u.a(string);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return a;
    }

    public static String[] a(u u2, String string) {
        String[] stringArray = null;
        if (u2 == null || string == null) {
            return null;
        }
        try {
            stringArray = u2.a(string);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return stringArray;
    }

    public static String[] a(u u2, int n2) {
        String[] stringArray = null;
        if (u2 == null || n2 < 0) {
            return null;
        }
        try {
            int n3 = u2.a();
            stringArray = new String[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                String[] stringArray2 = u2.a(i2);
                if (stringArray2 == null || n2 >= stringArray2.length) continue;
                stringArray[i2] = stringArray2[n2];
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return stringArray;
    }

    public static final int[] a(String[] stringArray) {
        if (stringArray != null) {
            int[] nArray = new int[stringArray.length];
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                nArray[i2] = Integer.parseInt(stringArray[i2]);
            }
            return nArray;
        }
        return null;
    }

    static {
        a = 0;
        b = "";
    }
}

