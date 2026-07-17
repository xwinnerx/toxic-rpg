/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ai {
    byte a;
    byte b;
    byte c;
    byte d;
    byte e;
    int[] a;

    public ai(int n2, int n3, int n4, int n5, int n6, int[] nArray) {
        this.a = (byte)(n2 & 0xFF);
        this.b = (byte)(n3 & 0xFF);
        this.c = (byte)(n4 & 0xFF);
        this.d = (byte)(n5 & 0xFF);
        this.e = (byte)(n6 & 0xFF);
        this.a = nArray;
    }

    public final boolean a() {
        return this.a != 0;
    }

    public final int a() {
        return this.b & 0xFF;
    }
}

