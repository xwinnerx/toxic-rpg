/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.InputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ac {
    private short i;
    private short j;
    public boolean a;
    public static final byte[][] a = new byte[][]{{0, 1, 2, 3, 4, 5, 6, 7}, {1, 0, 3, 2, 5, 4, 7, 6}, {2, 3, 0, 1, 6, 7, 4, 5}, {3, 2, 1, 0, 7, 6, 5, 4}, {4, 6, 5, 7, 0, 2, 1, 3}, {5, 7, 4, 6, 1, 3, 0, 2}, {6, 4, 7, 5, 2, 0, 3, 1}, {7, 5, 6, 4, 3, 1, 2, 0}};
    public static final byte[][] b = new byte[][]{{6, 5, 2, 1}, {7, 4, 3, 0}, {4, 7, 0, 3}, {5, 6, 1, 2}, {1, 2, 5, 6}, {0, 3, 4, 7}, {3, 0, 7, 4}, {2, 1, 6, 5}};
    public String a;
    public String b;
    public short a;
    short[][] a;
    short b;
    short[][] b;
    short c;
    short[][] c;
    short d;
    short e;
    short f;
    boolean b;
    public short[] a;
    long a;
    boolean c;
    boolean d;
    short g;
    short h;
    boolean e;
    boolean f;
    public byte a;
    public byte b;
    public boolean g;

    public ac() {
        this.b = this.a = 1;
        this.g = true;
    }

    public ac(ac ac2) {
        this.b = this.a = 1;
        this.g = true;
        this.b = ac2.b;
        this.d = ac2.d;
        this.c = ac2.c;
        this.c = ac2.c;
        this.b = ac2.b;
        this.b = ac2.b;
        this.a = ac2.a;
        this.a = ac2.a;
        this.b = ac2.b;
        this.a = ac2.a;
        this.a = true;
    }

    public void a(int n2, int n3) {
        this.i = (short)n2;
        this.j = (short)n3;
    }

    public void a(short[] sArray) {
        this.a = sArray;
    }

    public void a(String string, String string2) {
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            this.a = string;
            this.b = string2;
            this.a = j.a(this.b);
            InputStream inputStream = "a".getClass().getResourceAsStream(string);
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            int n6 = dataInputStream.readInt();
            if (n6 != 1397772888) {
                throw new Exception("invalid SpriteX format\n");
            }
            byte by = dataInputStream.readByte();
            if (by != 34) {
                throw new Exception("version no matching\n");
            }
            byte by2 = dataInputStream.readByte();
            if ((by2 & 1) != 1) {
                throw new Exception("byte sequence error\n");
            }
            if ((by2 & 2) != 0) {
                this.b = true;
            }
            this.d = (short)dataInputStream.readInt();
            if (!this.b) {
                this.c = new short[this.d][4];
                for (n5 = 0; n5 < this.d; ++n5) {
                    this.c[n5][0] = dataInputStream.readShort();
                    this.c[n5][1] = dataInputStream.readShort();
                    this.c[n5][2] = dataInputStream.readShort();
                    this.c[n5][3] = dataInputStream.readShort();
                }
            }
            this.c = (short)dataInputStream.readInt();
            this.b = new short[this.c][];
            for (n5 = 0; n5 < this.c; ++n5) {
                int n7 = dataInputStream.readInt();
                int n8 = dataInputStream.readInt();
                int n9 = dataInputStream.readInt();
                n4 = 8 + n7 * 4 + n8 * 4 + n9 * 2;
                this.b[n5] = new short[n4];
                this.b[n5][0] = (short)n4;
                this.b[n5][1] = (short)n7;
                this.b[n5][2] = (short)n8;
                this.b[n5][3] = (short)n9;
                this.b[n5][4] = dataInputStream.readShort();
                this.b[n5][5] = dataInputStream.readShort();
                this.b[n5][6] = dataInputStream.readShort();
                this.b[n5][7] = dataInputStream.readShort();
                n3 = 8;
                for (n2 = 0; n2 < n7; ++n2) {
                    this.b[n5][0 + n3] = dataInputStream.readShort();
                    this.b[n5][1 + n3] = dataInputStream.readShort();
                    this.b[n5][2 + n3] = dataInputStream.readShort();
                    this.b[n5][3 + n3] = dataInputStream.readShort();
                    n3 += 4;
                }
                for (n2 = 0; n2 < n8; ++n2) {
                    this.b[n5][0 + n3] = dataInputStream.readShort();
                    this.b[n5][1 + n3] = dataInputStream.readShort();
                    this.b[n5][2 + n3] = dataInputStream.readShort();
                    this.b[n5][3 + n3] = dataInputStream.readShort();
                    n3 += 4;
                }
                for (n2 = 0; n2 < n9; ++n2) {
                    this.b[n5][0 + n3] = dataInputStream.readShort();
                    this.b[n5][1 + n3] = dataInputStream.readShort();
                    n3 += 2;
                }
            }
            this.b = (short)dataInputStream.readInt();
            this.a = new short[this.b][];
            for (n5 = 0; n5 < this.b; ++n5) {
                int n10 = dataInputStream.readInt();
                byte by3 = dataInputStream.readByte();
                n4 = by3 == 1 ? 4 + n10 * 2 : 4 + n10;
                this.a[n5] = new short[n4];
                this.a[n5][0] = (short)n4;
                this.a[n5][1] = (short)n10;
                this.a[n5][2] = by3;
                this.a[n5][3] = (short)dataInputStream.readInt();
                n3 = 4;
                if (by3 == 1) {
                    for (n2 = 0; n2 < n10; ++n2) {
                        this.a[n5][n3] = dataInputStream.readShort();
                        this.a[n5][n3 + 1] = dataInputStream.readShort();
                        n3 += 2;
                    }
                    continue;
                }
                for (n2 = 0; n2 < n10; ++n2) {
                    this.a[n5][n3] = dataInputStream.readShort();
                    ++n3;
                }
            }
            this.a = true;
            inputStream.close();
        }
        catch (Exception exception) {
            System.out.println("Resource getKSprite wrong sprite : " + string + " png:" + string2);
            exception.printStackTrace();
        }
    }

    public boolean a() {
        return !this.d;
    }

    public int a() {
        return this.i;
    }

    public int b() {
        return this.j;
    }

    public void a(int n2) {
        if (n2 == this.e) {
            return;
        }
        if (n2 < 0 || n2 >= this.b) {
            throw new IndexOutOfBoundsException();
        }
        this.e = (short)n2;
        this.f = 0;
        this.c = false;
        this.g = true;
        this.e = false;
        this.f = false;
        this.b = this.a;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.b;
    }

    public void b(int n2) {
        if (n2 < 0 || n2 >= this.g()) {
            throw new IndexOutOfBoundsException();
        }
        this.f = (short)n2;
        this.c = false;
    }

    public int e() {
        return this.f;
    }

    private void c() {
        this.f = (short)((this.f + 1) % this.g());
        this.c = false;
    }

    public boolean b() {
        return this.f == this.g() - 1;
    }

    public boolean c() {
        if (this.b > 0) {
            if (this.g() == 1) {
                if (this.f) {
                    this.e = true;
                    this.f = false;
                } else {
                    this.f = true;
                }
            } else if (this.f >= this.g() - 1) {
                this.e = true;
            }
        }
        if (this.e && this.f == 0) {
            this.e = false;
            this.b = (byte)(this.b - 1);
            if (this.b <= 0) {
                this.b = this.a;
                return true;
            }
        }
        return false;
    }

    private void a(long l2) {
        if (!this.a()) {
            return;
        }
        if (this.d()) {
            int n2;
            if (!this.c) {
                this.c = true;
                this.a = l2;
            }
            if (l2 - this.a >= (long)(n2 = this.h())) {
                this.c();
                this.a = l2;
            }
        } else {
            if (!this.c) {
                this.c = true;
            }
            if (this.g) {
                this.g = false;
            } else {
                this.c();
            }
        }
    }

    public void a() {
        if (!this.a()) {
            return;
        }
        this.a(System.currentTimeMillis());
    }

    public int f() {
        if (this.d()) {
            return this.a[this.e][4 + this.f * 2];
        }
        return this.a[this.e][4 + this.f];
    }

    public int g() {
        return this.a[this.e][1];
    }

    public short[] a() {
        short[] sArray = new short[4];
        int n2 = this.f();
        short s2 = this.b[n2][2];
        short s3 = this.b[n2][1];
        if (s2 != 0) {
            int n3 = 8 + s3 * 4;
            System.arraycopy(this.b[n2], n3, sArray, 0, sArray.length);
        }
        return sArray;
    }

    public short[] a(int n2) {
        short[] sArray = new short[4];
        int n3 = this.f();
        short s2 = this.b[n3][2];
        short s3 = this.b[n3][1];
        if (n2 >= s2) {
            return null;
        }
        if (s2 != 0) {
            int n4 = 8 + s3 * 4 + n2 * 4;
            System.arraycopy(this.b[n3], n4, sArray, 0, sArray.length);
        }
        return sArray;
    }

    private boolean d() {
        return this.a[this.e][2] == 1;
    }

    public int h() {
        return this.a[this.e][4 + this.f * 2 + 1];
    }

    public int i() {
        return this.b[this.f()][4] + this.j;
    }

    public int j() {
        return this.b[this.f()][5] + this.j;
    }

    public int k() {
        return this.b[this.f()][6] + this.i;
    }

    public int l() {
        return this.b[this.f()][7] + this.i;
    }

    public int m() {
        return this.l() - this.k();
    }

    public int n() {
        return this.j() - this.i();
    }

    public void b(int n2, int n3) {
        this.a(n2, n3, n3);
    }

    public void a(int n2, int n3, int n4) {
        if (this.g) {
            this.g = false;
        }
        this.i = (short)n2;
        this.j = (short)n3;
        if (this.a) {
            n2 -= this.g;
            n3 -= this.h;
            n4 -= this.h;
            int n5 = this.f();
            int n6 = this.b[n5][1];
            int n7 = 8;
            for (int i2 = 0; i2 < n6; ++i2) {
                short s2 = this.b[n5][0 + n7];
                int n8 = this.b[n5][1 + n7] + n2;
                int n9 = this.b[n5][2 + n7] + n3;
                short s3 = this.b[n5][3 + n7];
                short s4 = this.c[s2][0];
                short s5 = this.c[s2][1];
                short s6 = this.c[s2][2];
                int n10 = this.c[s2][3];
                if (this.a != null) {
                    int n11 = n9 + n10 > this.a[3] ? this.a[3] - n9 : n10;
                    j.a((int)this.a, n8, n9, (int)s4, (int)s5, (int)s6, n11, 20, (int)s3, n4);
                } else {
                    j.a((int)this.a, n8, n9, (int)s4, (int)s5, (int)s6, n10, 20, (int)s3, n4);
                }
                n7 += 4;
            }
        }
    }

    public void b() {
        this.b(this.i, this.j);
    }

    public void a(String string) {
        this.b = string;
        this.a = j.a(string);
    }

    public boolean a(ac ac2) {
        short[] sArray = this.a();
        short[] sArray2 = ac2.a();
        if (sArray[2] == 0 || sArray[3] == 0 || sArray2[2] == 0 || sArray2[3] == 0) {
            return false;
        }
        return t.a(this.i + sArray[0], this.j + sArray[1], sArray[2], sArray[3], ac2.i + sArray2[0], ac2.j + sArray2[1], sArray2[2], sArray2[3]);
    }

    public boolean a(int n2, int n3, int n4, int n5, int n6) {
        short[] sArray = this.a(n2);
        if (sArray == null || sArray[2] == 0 || sArray[3] == 0 || n5 == 0 || n6 == 0) {
            return false;
        }
        return t.a(this.i + sArray[0], this.j + sArray[1], sArray[2], sArray[3], n3, n4, n5, n6);
    }
}

