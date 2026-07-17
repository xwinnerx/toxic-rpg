/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class j
implements ah {
    static Hashtable a = new Hashtable();
    static Hashtable b = new Hashtable();
    public static Random a = new Random();
    public static s a = f.a;
    private static Image[][] a = new Image[ah.c.length][10];
    public static byte a = (byte)7;
    public static byte b = (byte)7;
    static int a = 0;
    public static int[] a = new int[350];
    public static short a = 0;
    static short[] a = new short[350];
    static short[] b = new short[350];
    static short[] c = new short[350];
    static short[] d = new short[350];
    static short[] e = new short[350];
    static short[] f = new short[350];
    static short[] g = new short[350];
    static short[] h = new short[350];
    static short[] i = new short[350];
    static short[] j = new short[350];
    static short[] k = new short[350];
    static short[] l = new short[350];
    static int[] b = new int[350];
    static int[] c = new int[350];
    static boolean[] a = new boolean[350];
    static int[] d = new int[350];
    static String[] a = new String[350];
    static byte[] a = new byte[350];
    private static DataInputStream a;
    private static String a;
    private static int b;
    private static Hashtable c;
    public static boolean a;
    public static Vector a;
    public static int[] e;

    public static a a(String string) {
        if (Runtime.getRuntime().freeMemory() < 51200L) {
            a.clear();
        }
        if (a.containsKey(string)) {
            return (a)a.get(string);
        }
        a a2 = new a();
        a2.a(string);
        a.put(string, a2);
        return a2;
    }

    public static i a(String string, y y2) {
        i i2 = null;
        try {
            i2 = h.a().a(string, y2);
        }
        catch (Exception exception) {
            af.a("\u8f7d\u5165\u811a\u672c\u9519\u8bef:" + string);
            exception.printStackTrace();
        }
        return i2;
    }

    public static ac a(ac ac2) {
        ac ac3 = null;
        if (ac2 != null) {
            ac3 = new ac(ac2);
        }
        return ac3;
    }

    public static ac a(String string, String string2) {
        if (Runtime.getRuntime().freeMemory() < 51200L) {
            b.clear();
        }
        ac ac2 = null;
        if (b.containsKey(string)) {
            ac2 = new ac((ac)b.get(string));
            ac2.a(string2);
            j.a(string2);
        } else {
            try {
                ac2 = new ac();
                ac2.a(string, string2);
                j.a(string2);
                b.put(string, ac2);
            }
            catch (Exception exception) {
                af.a("Resource getKSprite wrong sprite : " + string + " png:" + string2);
                exception.printStackTrace();
            }
        }
        return ac2;
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        j.a(n2, n3, n4, n5, n6, n7, n8, n9, 0, 2000);
    }

    public static void a(int n2, int n3, int n4, int n5) {
        int n6 = j.a(n2).getWidth();
        int n7 = j.a(n2).getHeight();
        j.a(n2, n3, n4, 0, 0, n6, n7, n5, 0, 2000);
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = j.a(n2).getWidth();
        int n9 = j.a(n2).getHeight();
        j.a(n2, n3, n4, 0, 0, n8, n9, n5, n6, n7);
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (j.a(n2, n3, n4, n4, n6)) {
            j.a[j.a] = 3;
            j.e[j.a] = (short)n2;
            j.f[j.a] = (short)n3;
            j.g[j.a] = (short)n4;
            j.h[j.a] = (short)n5;
            j.b[j.a] = n6;
            j.d[j.a] = n7;
            j.k[j.a] = (short)n8;
            j.f();
        }
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11) {
        if (j.a(n3, n4, n7, n8, n9)) {
            j.l[j.a] = (short)n2;
            j.e[j.a] = (short)n3;
            j.f[j.a] = (short)n4;
            j.a[j.a] = (short)n5;
            j.b[j.a] = (short)n6;
            j.c[j.a] = (short)n7;
            j.d[j.a] = (short)n8;
            j.b[j.a] = n9;
            j.c[j.a] = n10;
            j.k[j.a] = (short)n11;
            j.a[j.a] = 5;
            j.f();
        }
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, boolean bl) {
        if (j.a(n3, n4, n6, n7, n8)) {
            j.l[j.a] = (short)n2;
            j.e[j.a] = (short)n3;
            j.f[j.a] = (short)n4;
            j.a[j.a] = (short)n5;
            j.c[j.a] = (short)n6;
            j.d[j.a] = (short)n7;
            j.b[j.a] = n8;
            j.c[j.a] = n9;
            j.k[j.a] = (short)n10;
            j.a[j.a] = 6;
            j.a[j.a] = bl;
            j.f();
        }
    }

    public static void a(int n2, int n3, int n4, short[] sArray, int n5, int n6, int n7) {
        j.a(n2, n3, n4, (int)sArray[0], (int)sArray[1], (int)sArray[2], (int)sArray[3], n5, n6, n7);
    }

    public static void a(byte by, int n2, int n3, int n4, int n5, boolean bl, int n6, int n7, int n8) {
        if (j.a(n2, n3, n4, n5, n6)) {
            j.a[j.a] = by;
            j.e[j.a] = (short)n2;
            j.f[j.a] = (short)n3;
            j.g[j.a] = (short)n4;
            j.h[j.a] = (short)n5;
            j.b[j.a] = n6;
            j.d[j.a] = n7;
            j.a[j.a] = bl;
            j.k[j.a] = (short)n8;
            j.f();
        }
    }

    public static void a(String string, int n2, int n3, int n4, int n5, int n6) {
        j.a[j.a] = 4;
        j.a[j.a] = string;
        j.e[j.a] = (short)n2;
        j.f[j.a] = (short)n3;
        j.a[j.a] = 0;
        j.b[j.a] = 0;
        j.c[j.a] = 0;
        j.d[j.a] = 0;
        j.b[j.a] = n4;
        j.d[j.a] = n5;
        j.k[j.a] = (short)n6;
        j.f();
    }

    public static void a(String string, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        j.a[j.a] = 4;
        j.a[j.a] = string;
        j.e[j.a] = (short)n2;
        j.f[j.a] = (short)n3;
        j.a[j.a] = (short)n4;
        j.b[j.a] = (short)n5;
        j.c[j.a] = (short)n6;
        j.d[j.a] = (short)n7;
        j.b[j.a] = n8;
        j.d[j.a] = n9;
        j.k[j.a] = (short)n10;
        j.f();
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl, int n9, int n10, int n11) {
        if (j.a(n3, n4, n5, n6, n9)) {
            j.a[j.a] = (byte)n2;
            j.e[j.a] = (short)n3;
            j.f[j.a] = (short)n4;
            j.g[j.a] = (short)n5;
            j.h[j.a] = (short)n6;
            j.i[j.a] = (short)n7;
            j.j[j.a] = (short)n8;
            j.a[j.a] = bl;
            j.b[j.a] = n9;
            j.d[j.a] = n10;
            j.k[j.a] = (short)n11;
            j.f();
        }
    }

    private static Image c(String string) {
        try {
            return Image.createImage((String)("/" + string + ".png"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void b(String string) {
        if (a == null || !a.equals(string)) {
            a = new DataInputStream("a".getClass().getResourceAsStream("/" + string));
            a = string;
            b = 0;
            j.a(a);
            return;
        }
    }

    private static int a(DataInputStream dataInputStream) {
        int[] nArray = null;
        try {
            int n2 = dataInputStream.readByte();
            short s2 = dataInputStream.readShort();
            if (!c.containsKey(a)) {
                nArray = new int[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    dataInputStream.readUTF();
                    nArray[i2] = dataInputStream.readInt();
                }
                c.put(a, nArray);
            } else {
                dataInputStream.skip(s2 - 3);
            }
            return s2;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return 0;
        }
    }

    private static Image d(String string) {
        String[] stringArray = t.a(string, '|');
        String string2 = ah.b[Integer.parseInt(stringArray[1])];
        int n2 = Integer.parseInt(stringArray[2]);
        int n3 = Integer.parseInt(stringArray[3]);
        a = null;
        j.b(string2);
        try {
            int[] nArray = (int[])c.get(a);
            if (n2 > 0 && b < nArray[n2 - 1]) {
                a.skip(nArray[n2 - 1] - 0);
            }
            int n4 = 0;
            n4 = n2 != 0 ? nArray[n2] - nArray[n2 - 1] : nArray[n2];
            String string3 = a.readUTF();
            int n5 = a.readInt();
            int n6 = a.readInt();
            byte[] byArray = new byte[n6];
            a.read(byArray, 0, byArray.length);
            b = nArray[n2];
            stringArray = t.a(ah.c[n3], '|');
            n2 = Integer.parseInt(stringArray[2]);
            stringArray = null;
            n4 = n2 != 0 ? nArray[n2] - nArray[n2 - 1] : nArray[n2];
            byte[] byArray2 = new byte[ah.c.length + ah.b.length + n4];
            if (n2 > 0 && b < nArray[n2 - 1]) {
                b = (int)((long)b + a.skip(nArray[n2 - 1] - b));
            }
            a.read(byArray2, ah.c.length, n4);
            a = null;
            System.arraycopy(ah.c, 0, byArray2, 0, ah.c.length);
            System.arraycopy(ah.b, 0, byArray2, ah.c.length + n4, ah.b.length);
            int n7 = 41;
            System.arraycopy(byArray, 0, byArray2, n7, byArray.length);
            return Image.createImage((byte[])byArray2, (int)0, (int)byArray2.length);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    private static Image a(String string, boolean bl) {
        String[] stringArray = t.a(string, '|');
        String string2 = ah.b[Integer.parseInt(stringArray[1])];
        int n2 = Integer.parseInt(stringArray[2]);
        try {
            j.b(string2);
            int[] nArray = (int[])c.get(a);
            int n3 = 0;
            n3 = n2 != 0 ? nArray[n2] - nArray[n2 - 1] : nArray[n2];
            byte[] byArray = new byte[ah.c.length + ah.b.length + n3];
            if (n2 > 0 && b < nArray[n2 - 1]) {
                a.skip(nArray[n2 - 1] - b);
            }
            a.read(byArray, ah.c.length, n3);
            b = nArray[n2];
            System.arraycopy(ah.c, 0, byArray, 0, ah.c.length);
            System.arraycopy(ah.b, 0, byArray, ah.c.length + n3, ah.b.length);
            Image image = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
            if (bl) {
                a.close();
                a = null;
            }
            return image;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static void a(Vector vector) {
        int n2;
        int n3;
        int n4 = vector.size();
        short[] sArray = new short[n4];
        for (n3 = 0; n3 < n4; ++n3) {
            sArray[n3] = (short)Integer.parseInt(vector.elementAt(n3).toString());
        }
        for (n2 = 1; n2 < n4; ++n2) {
            if (sArray[n2] >= sArray[n2 - 1]) continue;
            n3 = sArray[n2];
            int n5 = n2 - 1;
            do {
                sArray[n5 + 1] = sArray[n5];
            } while (--n5 >= 0 && n3 < sArray[n5]);
            sArray[n5 + 1] = n3;
        }
        for (n2 = 0; n2 < sArray.length; ++n2) {
            j.a((int)sArray[n2], n2 == sArray.length - 1);
        }
        vector.removeAllElements();
        a = false;
    }

    public static void a(Graphics graphics) {
        j.b();
        int n2 = 0;
        int n3 = 0;
        if (a != null) {
            n2 = j.a.c;
            n3 = j.a.d;
        }
        for (int i2 = 0; i2 < a; ++i2) {
            j.a(graphics, a[i2], n2, n3);
        }
        j.e();
    }

    private static void e() {
        a = 0;
        a = 0;
    }

    public static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl) {
        if (n6 <= 0 || n7 <= 0 || n4 < 0 || n5 < 0) {
            return;
        }
        if (n4 + n6 > image.getWidth()) {
            n6 = image.getWidth() - n4;
        }
        if (n5 + n7 > image.getHeight()) {
            n7 = image.getHeight() - n5;
        }
        if (!bl) {
            n9 = 0;
        }
        graphics.drawRegion(image, n4, n5, n6, n7, n9, n2, n3, n8);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        Image image = j.a(n2);
        j.a(graphics, image, n3, n4, n5, n6, n7, n8, n9, n10, true);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4) {
        int n5 = f[n2] - n4;
        int n6 = e[n2] - n3;
        switch (a[n2]) {
            case 2: {
                if (b[n2] != 20) {
                    n5 -= h[n2];
                }
                graphics.setColor(d[n2]);
                if (a[n2]) {
                    graphics.fillArc(n6, n5, (int)g[n2], (int)h[n2], (int)i[n2], (int)j[n2]);
                    break;
                }
                graphics.drawArc(n6, n5, (int)g[n2], (int)h[n2], (int)i[n2], (int)j[n2]);
                break;
            }
            case 5: {
                j.a(graphics, (int)l[n2], n6, n5, (int)a[n2], (int)b[n2], (int)c[n2], (int)d[n2], b[n2], c[n2]);
                break;
            }
            case 6: {
                j.a(graphics, j.a((int)l[n2], (int)a[n2], c[n2], a[n2]), n6, n5, 0, 0, (int)c[n2], d[n2], b[n2], c[n2], a[n2]);
                break;
            }
            case 3: {
                graphics.setColor(d[n2]);
                graphics.drawLine(n6, n5, g[n2] - n3, h[n2] - n4);
                break;
            }
            case 1: {
                if (b[n2] == 36) {
                    n5 -= h[n2];
                } else if (b[n2] == 33) {
                    n5 -= h[n2];
                    n6 -= g[n2] / 2;
                } else if (b[n2] == 17) {
                    n6 -= g[n2] / 2;
                }
                graphics.setColor(d[n2]);
                if (a[n2]) {
                    graphics.fillRect(n6, n5, (int)g[n2], (int)h[n2]);
                    break;
                }
                graphics.drawRect(n6, n5, (int)g[n2], (int)h[n2]);
                break;
            }
            case 0: {
                if (b[n2] != 20) {
                    n5 -= h[n2];
                }
                graphics.setColor(d[n2]);
                if (a[n2]) {
                    graphics.fillRoundRect(n6, n5, (int)g[n2], (int)h[n2], (int)i[n2], (int)j[n2]);
                    break;
                }
                graphics.drawRoundRect(n6, n5, (int)g[n2], (int)h[n2], (int)i[n2], (int)j[n2]);
                break;
            }
            case 4: {
                int n7 = graphics.getClipX();
                int n8 = graphics.getClipY();
                int n9 = graphics.getClipWidth();
                int n10 = graphics.getClipHeight();
                if (c[n2] != 0 && d[n2] != 0) {
                    graphics.setClip((int)a[n2], (int)b[n2], (int)c[n2], (int)d[n2]);
                }
                int n11 = 0;
                graphics.setColor(d[n2]);
                graphics.drawString(a[n2], n6, n5 + n11, b[n2]);
                graphics.setClip(n7, n8, n9, n10);
            }
        }
    }

    public static short a(String string) {
        if (string.endsWith(".plte")) {
            string = string.substring(0, string.length() - 5);
        }
        if (string.endsWith(".png")) {
            string = string.substring(0, string.length() - 4);
        }
        if (string.startsWith("/")) {
            string = string.substring(1, string.length());
        }
        string = string.trim();
        for (int i2 = 0; i2 < ah.c.length; ++i2) {
            int n2;
            if (ah.c[i2].equals(string)) {
                return (short)i2;
            }
            if (!(ah.c[i2].startsWith(string) ? (n2 = ah.c[i2].indexOf("|")) == string.length() : ah.c[i2].endsWith("/" + string))) continue;
            return (short)i2;
        }
        System.out.println("[Cant Find String in Array] " + string + "len" + string.length());
        return -1;
    }

    public static Image a(String string) {
        return j.a(j.a(string));
    }

    public static Image a(int n2, boolean bl) {
        Image image = a[n2][0];
        if (image == null) {
            System.out.println("img    " + n2);
            if (ah.d[n2] == 1) {
                j.a[n2][0] = j.c(ah.c[n2]);
            } else if (ah.d[n2] == 2) {
                j.a[n2][0] = j.b(ah.c[n2]);
            } else if (ah.d[n2] == 4) {
                j.a[n2][0] = j.a(ah.c[n2], bl);
            } else if (ah.d[n2] == 5) {
                j.a[n2][0] = j.d(ah.c[n2]);
            }
            image = a[n2][0];
        }
        return image;
    }

    public static void a() {
        a = true;
        a.removeAllElements();
    }

    public static void a(String string) {
        if (a) {
            j.a(j.a(string));
        }
    }

    public static void a(int n2) {
        if (a) {
            int n3 = a.size();
            for (int i2 = n3 - 1; i2 >= 0; --i2) {
                String string = (String)a.elementAt(i2);
                if (!string.equals("" + n2)) continue;
                return;
            }
            a.addElement("" + n2);
        }
    }

    public static void b(int n2) {
        int n3 = a.size();
        for (int i2 = n3 - 1; i2 >= 0; --i2) {
            String string = (String)a.elementAt(i2);
            if (!string.equals("" + n2)) continue;
            a.removeElementAt(i2);
            break;
        }
    }

    public static Image a(int n2) {
        return j.a(n2, true);
    }

    public static Image b(String string) {
        Image image = null;
        try {
            int n2 = 0;
            InputStream inputStream = "a".getClass().getResourceAsStream("/" + string + ".plte");
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            String string2 = dataInputStream.readUTF();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            byte[] byArray = new byte[n4];
            dataInputStream.read(byArray, 0, byArray.length);
            inputStream.close();
            InputStream inputStream2 = "a".getClass().getResourceAsStream("/" + ah.c[j.a(string2)] + ".png");
            byte[] byArray2 = new byte[n3];
            inputStream2.read(byArray2);
            n2 = 41;
            System.arraycopy(byArray, 0, byArray2, n2, byArray.length);
            byArray = null;
            image = Image.createImage((byte[])byArray2, (int)0, (int)byArray2.length);
            inputStream2.close();
            byArray2 = null;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return image;
    }

    public static int a(int n2) {
        return j.a(n2).getHeight();
    }

    public static int b(int n2) {
        return j.a(n2).getWidth();
    }

    public static void c(int n2) {
        j.a[n2] = null;
        j.a[n2] = new Image[10];
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        return n2 <= n6 + n8 && n6 <= n2 + n4 && n3 <= n7 + n9 && n7 <= n3 + n5;
    }

    public static final boolean a(int n2, int n3, int n4, int n5, int n6) {
        short s2 = af.b;
        short s3 = af.c;
        int n7 = 0;
        int n8 = 0;
        switch (n6) {
            case 20: {
                break;
            }
            case 36: {
                n3 -= n5;
                break;
            }
            case 3: {
                n3 -= n5 / 2;
                n2 -= n4 / 2;
            }
        }
        return j.a(n2, n3, n4, n5, n7, n8, s2, s3);
    }

    private static void f() {
        int[] nArray = a;
        short s2 = a;
        a = (short)(s2 + 1);
        nArray[s2] = a++;
        if (a == 350) {
            a = 0;
        }
    }

    public static void b() {
        for (int i2 = 1; i2 < a; ++i2) {
            if (k[a[i2]] >= k[a[i2 - 1]]) continue;
            int n2 = a[i2];
            int n3 = i2 - 1;
            do {
                j.a[n3 + 1] = a[n3];
            } while (--n3 >= 0 && k[n2] < k[a[n3]]);
            j.a[n3 + 1] = n2;
        }
    }

    public static void b(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (e == null) {
            j.c();
        }
        int n10 = n7;
        int n11 = n8;
        for (int i2 = 0; i2 < n11; ++i2) {
            j.a(n2, n3 + (2000 - n9) * j.c((n9 * 360 / 1000 + i2 * 10) % 360) / 2000, n4 + i2, 0, i2, n10, 1, 20, 0, 2000);
        }
    }

    public static void c() {
        e = new int[361];
        j.e[0] = 100;
        j.e[22] = 92;
        j.e[45] = 70;
        j.e[68] = 37;
        j.e[90] = 0;
        j.e[112] = -37;
        j.e[135] = -70;
        j.e[158] = -92;
        j.e[180] = -100;
        j.e[202] = -92;
        j.e[225] = -70;
        j.e[248] = -37;
        j.e[270] = 0;
        j.e[292] = 37;
        j.e[315] = 70;
        j.e[338] = 92;
        j.e[360] = 100;
        j.b(0, 22);
        j.b(22, 45);
        j.b(45, 68);
        j.b(68, 90);
        j.b(90, 112);
        j.b(112, 135);
        j.b(135, 158);
        j.b(158, 180);
        j.b(180, 202);
        j.b(202, 225);
        j.b(225, 248);
        j.b(248, 270);
        j.b(270, 292);
        j.b(292, 315);
        j.b(315, 338);
        j.b(338, 360);
    }

    private static void b(int n2, int n3) {
        int n4 = 0;
        int n5 = e[n2];
        int n6 = e[n3];
        int n7 = n3 - n2;
        for (n4 = n2 + 1; n4 < n3; ++n4) {
            j.e[n4] = n5 + (n6 - n5) * (n4 - n2) / n7;
        }
    }

    public static int c(int n2) {
        if (n2 < 360 && n2 >= 0) {
            return e[n2];
        }
        return 0;
    }

    public static void d() {
        a.clear();
    }

    public static Image a(int n2, int n3, int n4, boolean bl) {
        if (bl || n4 == 0) {
            return a[n2][n3];
        }
        int n5 = a[n2].length / 8;
        Image image = a[n2][n3 + n5 * n4];
        if (image != null) {
            return image;
        }
        switch (n4) {
            case 2: {
                image = j.a(a[n2][n3], n4);
                break;
            }
            case 1: {
                image = j.a(a[n2][n3], n4);
                break;
            }
            case 3: {
                image = j.a(a[n2][n3], n4);
                break;
            }
            case 4: {
                image = j.a(a[n2][n3], n4);
                break;
            }
            case 5: {
                image = j.a(a[n2][n3], n4);
            }
        }
        if (image == null) {
            return a[n2][n3];
        }
        j.a[n2][n3 + n5 * n4] = image;
        return image;
    }

    public static Image a(Image image, int n2) {
        return Image.createImage((Image)image, (int)0, (int)0, (int)image.getWidth(), (int)image.getHeight(), (int)n2);
    }

    public static void a(int n2, int n3) {
        Image image = j.a(n2);
        int n4 = image.getWidth() / n3;
        int n5 = n4 * (image.getHeight() / n3);
        j.a[n2] = new Image[n5 * 8];
        for (int i2 = 0; i2 < n5; ++i2) {
            int n6 = i2 % n4 * n3;
            int n7 = i2 / n4 * n3;
            j.a[n2][i2] = Image.createImage((Image)image, (int)n6, (int)n7, (int)n3, (int)n3, (int)0);
        }
    }

    static {
        a = "";
        b = 0;
        c = new Hashtable();
        a = new Vector();
        e = null;
    }
}

