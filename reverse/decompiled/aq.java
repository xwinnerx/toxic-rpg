/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.InvalidRecordIDException
 *  javax.microedition.rms.RecordStore
 *  javax.microedition.rms.RecordStoreException
 *  javax.microedition.rms.RecordStoreNotOpenException
 */
import java.io.EOFException;
import java.io.IOException;
import java.io.UTFDataFormatException;
import java.util.Hashtable;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class aq {
    protected String a;
    protected RecordStore a;
    protected int a;
    protected byte[] a;
    protected int b;
    protected int c;
    protected boolean a;
    protected static int d;
    private static Hashtable a;

    public void a() {
        a.remove(this.a);
    }

    public static void a(String string) {
        a.remove(string);
    }

    public void b(String string) {
        this.a = true;
        this.a = string;
        this.a = a.containsKey(string) ? (byte[])a.get(string) : new byte[1024];
        this.c = this.a.length;
    }

    private void d() {
        if (a.containsKey(this.a)) {
            a.remove(this.a);
        }
        a.put(this.a, this.a);
    }

    public boolean a(String string, int n2) {
        this.b();
        this.a = string = string + d;
        this.a = n2;
        try {
            if ((n2 & 4) != 0) {
                this.a = RecordStore.openRecordStore((String)string, (boolean)true);
                if (this.a.getNumRecords() > 0) {
                    this.a = this.a.getRecord(1);
                    this.c = this.a.length;
                } else {
                    this.a = new byte[1024];
                    this.a.addRecord(this.a, 0, 1);
                }
            } else {
                this.a = RecordStore.openRecordStore((String)string, (boolean)false);
                this.a = this.a.getRecord(1);
                this.c = this.a.length;
            }
        }
        catch (RecordStoreException recordStoreException) {
            return false;
        }
        return true;
    }

    public void b() {
        if (this.a != null) {
            this.c();
            try {
                this.a.closeRecordStore();
                this.a = null;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                recordStoreNotOpenException.printStackTrace();
            }
            catch (RecordStoreException recordStoreException) {
                recordStoreException.printStackTrace();
            }
        }
        if (this.a) {
            this.d();
        }
        this.a = null;
        this.a = 0;
        this.a = null;
        this.b = 0;
        this.c = 0;
    }

    public void c() {
        if (this.a != null) {
            try {
                this.a.setRecord(1, this.a, 0, this.c);
            }
            catch (InvalidRecordIDException invalidRecordIDException) {
                invalidRecordIDException.printStackTrace();
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                recordStoreNotOpenException.printStackTrace();
            }
            catch (RecordStoreException recordStoreException) {
                recordStoreException.printStackTrace();
            }
        }
    }

    public static boolean a(String string) {
        try {
            RecordStore.deleteRecordStore((String)(string + d));
        }
        catch (RecordStoreException recordStoreException) {
            return false;
        }
        return true;
    }

    public int a() {
        if (!(this.a != null && (this.a & 1) != 0 || this.a)) {
            throw new IOException();
        }
        if (this.b >= this.c) {
            return -1;
        }
        return this.a[this.b++] & 0xFF;
    }

    public void a(byte[] byArray, int n2, int n3) {
        if (!(this.a != null && (this.a & 1) != 0 || this.a)) {
            throw new IOException();
        }
        if (byArray == null) {
            throw new NullPointerException();
        }
        if (n2 < 0 || n2 > byArray.length || n3 < 0 || n2 + n3 > byArray.length || n2 + n3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (n3 == 0) {
            return;
        }
        int n4 = this.c - this.b;
        if (n4 < n3) {
            throw new EOFException();
        }
        System.arraycopy(this.a, this.b, byArray, n2, n3);
        this.b += n3;
    }

    public boolean a() {
        int n2 = this.a();
        if (n2 < 0) {
            throw new EOFException();
        }
        return n2 != 0;
    }

    public byte a() {
        int n2 = this.a();
        if (n2 < 0) {
            throw new EOFException();
        }
        return (byte)n2;
    }

    public short a() {
        return (short)this.b();
    }

    public int b() {
        int n2;
        int n3 = this.a();
        if ((n3 | (n2 = this.a())) < 0) {
            throw new EOFException();
        }
        return (n3 << 8) + (n2 << 0);
    }

    public int c() {
        int n2;
        int n3;
        int n4;
        int n5 = this.a();
        if ((n5 | (n4 = this.a()) | (n3 = this.a()) | (n2 = this.a())) < 0) {
            throw new EOFException();
        }
        return (n5 << 24) + (n4 << 16) + (n3 << 8) + (n2 << 0);
    }

    public String a() {
        int n2 = this.b();
        char[] cArray = new char[n2];
        byte[] byArray = new byte[n2];
        int n3 = 0;
        int n4 = 0;
        this.a(byArray, 0, n2);
        block5: while (n3 < n2) {
            int n5 = byArray[n3] & 0xFF;
            switch (n5 >> 4) {
                case 0: 
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: 
                case 7: {
                    ++n3;
                    cArray[n4++] = (char)n5;
                    continue block5;
                }
                case 12: 
                case 13: {
                    if ((n3 += 2) > n2) {
                        throw new UTFDataFormatException();
                    }
                    byte by = byArray[n3 - 1];
                    if ((by & 0xC0) != 128) {
                        throw new UTFDataFormatException();
                    }
                    cArray[n4++] = (char)((n5 & 0x1F) << 6 | by & 0x3F);
                    continue block5;
                }
                case 14: {
                    if ((n3 += 3) > n2) {
                        throw new UTFDataFormatException();
                    }
                    byte by = byArray[n3 - 2];
                    byte by2 = byArray[n3 - 1];
                    if ((by & 0xC0) != 128 || (by2 & 0xC0) != 128) {
                        throw new UTFDataFormatException();
                    }
                    cArray[n4++] = (char)((n5 & 0xF) << 12 | (by & 0x3F) << 6 | (by2 & 0x3F) << 0);
                    continue block5;
                }
            }
            throw new UTFDataFormatException();
        }
        return new String(cArray, 0, n4);
    }

    public void a(int n2) {
        if (!(this.a != null && (this.a & 2) != 0 || this.a)) {
            throw new IOException();
        }
        if (this.b >= this.a.length) {
            byte[] byArray = new byte[this.b + 1024];
            System.arraycopy(this.a, 0, byArray, 0, this.c);
            this.a = byArray;
        }
        this.a[this.b++] = (byte)n2;
        if (this.b > this.c) {
            this.c = this.b;
        }
    }

    public void a(byte[] byArray) {
        this.b(byArray, 0, byArray.length);
    }

    public void b(byte[] byArray, int n2, int n3) {
        if (!(this.a != null && (this.a & 2) != 0 || this.a)) {
            throw new IOException();
        }
        if (byArray == null) {
            throw new NullPointerException();
        }
        if (n2 < 0 || n2 > byArray.length || n3 < 0 || n2 + n3 > byArray.length || n2 + n3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (n3 == 0) {
            return;
        }
        if (this.b + n3 >= this.a.length) {
            byte[] byArray2 = new byte[this.b + (1024 > n3 ? 1024 : n3)];
            System.arraycopy(this.a, 0, byArray2, 0, this.c);
            this.a = byArray2;
        }
        System.arraycopy(byArray, n2, this.a, this.b, n3);
        this.b += n3;
        if (this.b > this.c) {
            this.c = this.b;
        }
    }

    public void a(boolean bl) {
        this.a(bl ? 1 : 0);
    }

    public void b(int n2) {
        this.a(n2);
    }

    public void c(int n2) {
        this.a(n2 >>> 8 & 0xFF);
        this.a(n2 >>> 0 & 0xFF);
    }

    public void d(int n2) {
        this.a(n2 >>> 24 & 0xFF);
        this.a(n2 >>> 16 & 0xFF);
        this.a(n2 >>> 8 & 0xFF);
        this.a(n2 >>> 0 & 0xFF);
    }

    public void c(String string) {
        char c2;
        int n2 = string.length();
        int n3 = 0;
        char[] cArray = new char[n2];
        int n4 = 0;
        string.getChars(0, n2, cArray, 0);
        for (int i2 = 0; i2 < n2; ++i2) {
            c2 = cArray[i2];
            if (c2 >= '\u0001' && c2 <= '\u007f') {
                ++n3;
                continue;
            }
            if (c2 > '\u07ff') {
                n3 += 3;
                continue;
            }
            n3 += 2;
        }
        if (n3 > 65535) {
            throw new UTFDataFormatException();
        }
        byte[] byArray = new byte[n3 + 2];
        byArray[n4++] = (byte)(n3 >>> 8 & 0xFF);
        byArray[n4++] = (byte)(n3 >>> 0 & 0xFF);
        for (int i3 = 0; i3 < n2; ++i3) {
            c2 = cArray[i3];
            if (c2 >= '\u0001' && c2 <= '\u007f') {
                byArray[n4++] = (byte)c2;
                continue;
            }
            if (c2 > '\u07ff') {
                byArray[n4++] = (byte)(0xE0 | c2 >> 12 & 0xF);
                byArray[n4++] = (byte)(0x80 | c2 >> 6 & 0x3F);
                byArray[n4++] = (byte)(0x80 | c2 >> 0 & 0x3F);
                continue;
            }
            byArray[n4++] = (byte)(0xC0 | c2 >> 6 & 0x1F);
            byArray[n4++] = (byte)(0x80 | c2 >> 0 & 0x3F);
        }
        this.a(byArray);
    }

    static {
        a = new Hashtable();
    }
}

