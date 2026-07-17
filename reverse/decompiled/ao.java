/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ao {
    public static String[] a = new String[]{"/skill", "/skill2", "/skill3", "/skill4", "/skill5", "/skill6", "/skill7", "/skill8", "/skill9", "/skill10", "/skill11", "/skill12", "/skill13"};
    public static ac a = j.a("/skill_icon.sprite", "/skill_icon.png");
    public boolean a;
    public byte a;
    public f a;
    public byte b;
    public String a;
    public byte c;
    public byte d;
    public short a;
    public short b;
    public String b;
    public static u a;
    public byte e;
    public x[] a;
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public byte f;
    public byte g;
    public byte h;
    public short c;
    public byte i;
    public boolean b;
    public al a;
    private short[] a;
    private short e;
    private short f = 1;
    public ac b;
    public byte[] d;
    private byte[] e;
    private byte k = 0;
    private byte l;
    private short g;
    private short h;
    private byte m;
    private static byte n;
    private static short i;
    private static short j;
    public byte j;
    public short d;
    public static Hashtable a;
    Hashtable b = true;

    public ao(f f2, al al2) {
        this.a = f2;
        this.a = al2;
    }

    public static String[] a(int n2) {
        String[] stringArray = null;
        if (a == null) {
            a = t.a("/gamedb/skill.db");
        }
        stringArray = t.a(a, "" + n2);
        return stringArray;
    }

    public void a(int n2) {
        this.a = true;
        this.b = (byte)n2;
        String[] stringArray = ao.a(n2);
        this.a = stringArray[1];
        this.a = (byte)Integer.parseInt(stringArray[2]);
        this.d = (byte)Integer.parseInt(stringArray[3]);
        this.c = (byte)Integer.parseInt(stringArray[4]);
        this.a = (short)Integer.parseInt(stringArray[5]);
        this.b = (short)Integer.parseInt(stringArray[6]);
        this.b = stringArray[7];
        this.e = (byte)Integer.parseInt(stringArray[8]);
        String[] stringArray2 = t.a(stringArray[9], '|');
        if (this.e == 13 || this.e == 17 || this.e == 18 || this.e == 19 || this.e == 25) {
            int n3;
            String[] stringArray3 = t.a(stringArray2[0], ',');
            this.a = new byte[stringArray3.length];
            for (n3 = 0; n3 < stringArray3.length; ++n3) {
                this.a[n3] = (byte)Integer.parseInt(stringArray3[n3]);
            }
            stringArray3 = t.a(stringArray2[1], ',');
            this.e = new byte[stringArray3.length];
            for (n3 = 0; n3 < stringArray3.length; ++n3) {
                this.e[n3] = (byte)Integer.parseInt(stringArray3[n3]);
            }
        } else {
            String[] stringArray4 = t.a(stringArray2[stringArray2.length == 1 ? 0 : (int)(this.a.j % stringArray2.length)], ',');
            this.a = new byte[0];
            for (int i2 = 0; i2 < stringArray4.length; ++i2) {
                int n4 = stringArray4[i2].indexOf("*");
                if (n4 != -1) {
                    int n5 = Integer.parseInt(stringArray4[i2].substring(0, n4));
                    int n6 = Integer.parseInt(stringArray4[i2].substring(n4 + 1, stringArray4[i2].length()));
                    for (int i3 = 0; i3 < n6; ++i3) {
                        byte[] byArray = new byte[this.a.length + 1];
                        System.arraycopy(this.a, 0, byArray, 0, this.a.length);
                        byArray[byArray.length - 1] = (byte)n5;
                        this.a = byArray;
                    }
                    continue;
                }
                byte[] byArray = new byte[this.a.length + 1];
                System.arraycopy(this.a, 0, byArray, 0, this.a.length);
                byArray[byArray.length - 1] = (byte)Integer.parseInt(stringArray4[i2]);
                this.a = byArray;
            }
        }
        this.j = (byte)Integer.parseInt(stringArray[12]);
        this.d = (short)(Integer.parseInt(stringArray[11]) * 2);
        this.a(this.e, stringArray[10]);
    }

    public void a(int n2, String string) {
        int n3;
        int n4;
        this.b = new Hashtable();
        String[] stringArray = t.a(string, ',');
        for (n4 = 0; n4 < stringArray.length; ++n4) {
            int n5 = stringArray[n4].indexOf("=");
            if (n5 == -1) continue;
            String string2 = stringArray[n4].substring(0, n5);
            Integer n6 = Integer.valueOf(stringArray[n4].substring(n5 + 1, stringArray[n4].length()));
            string2 = string2.trim();
            this.b.put(string2, n6);
        }
        n4 = this.a("spx", 0);
        this.f = (byte)this.a("num", 1);
        if (n2 == 17 || n2 == 18 || n2 == 19) {
            this.m = (byte)((this.a.p - 26 + 60) / 80 + 1);
            this.f = (byte)(this.f * this.m);
        }
        this.b = this.a("t", 1) == 1;
        this.g = (byte)this.a("s", 0);
        this.k = (byte)this.a("tre", 0);
        this.h = (byte)this.a("d", 0);
        this.c = (short)this.a("time", 0);
        this.f = (short)this.a("r", 0);
        this.a = new x[this.f];
        ac ac2 = j.a(a[n4] + ".sprite", a[n4]);
        for (n3 = 0; n3 < this.f; ++n3) {
            this.a[n3] = new x(this.a);
            this.a[n3].m = (byte)7;
            this.a[n3].c = j.a(ac2);
            if (this.e == 25) {
                if (t.d(2) < 1) {
                    this.a[n3].e(this.a[0]);
                } else {
                    this.a[n3].e(this.e[0]);
                }
            } else if ((n2 == 17 || n2 == 18 || n2 == 19) && n3 >= this.f / this.m) {
                this.a[n3].e(this.e[0]);
            } else {
                this.a[n3].e(this.a[0]);
            }
            this.a[n3].c.a = false;
            this.a[n3].n = 0;
            this.a[n3].o = 0;
        }
        this.b = new byte[this.f];
        this.c = new byte[this.f];
        n3 = (byte)this.a("effspx", -1);
        this.d = new byte[2];
        this.d[0] = (byte)this.a("ea1", -1);
        this.d[1] = (byte)this.a("ea2", -1);
        if (n3 != -1) {
            this.b = j.a(a[n3] + ".sprite", a[n3]);
            int n7 = this.a("effact", 5);
            this.b.a(n7);
            this.b.a = false;
        }
        switch (n2) {
            case 1: {
                if (this.a.j < 2) {
                    this.a[0].c(this.a.o ? 1 : 0, this.a.p + (this.a.j == false ? -40 : 36));
                    break;
                }
                this.a[0].c(this.a.o + (this.a.j == 2 ? -40 : 40), this.a.p ? 1 : 0);
                break;
            }
            case 2: 
            case 7: {
                if (this.a.j == true) {
                    this.a[0].o = this.g;
                } else if (this.a.j == false) {
                    this.a[0].o = -this.g;
                } else if (this.a.j == 2) {
                    this.a[0].n = -this.g;
                } else if (this.a.j == 3) {
                    this.a[0].n = this.g;
                }
                int n8 = 0;
                if (n2 == 7) {
                    n8 = 20;
                }
                if (this.a.j < 2) {
                    this.a[0].c(this.a.o ? 1 : 0, this.a.p + (this.a.j == false ? -40 : 36));
                    break;
                }
                this.a[0].c(this.a.o + (this.a.j == 2 ? -30 - n8 : 30 + n8), this.a.p ? 1 : 0);
                break;
            }
            case 11: {
                this.a[0].c(this.a.o ? 1 : 0, this.a.p ? 1 : 0);
                break;
            }
            case 3: {
                int n9 = af.b / this.f;
                for (int i2 = 0; i2 < this.f; ++i2) {
                    int n10 = t.a(-5, 5);
                    this.a[i2].c(20 + n9 * i2 + n10 + f.a.d(), af.c + f.a.e() + (i2 <= this.f / 2 ? -i2 : i2 + 1 - this.f) * 16);
                    this.a[i2].o = -this.g;
                }
                break;
            }
            case 27: {
                int n11;
                int n12;
                int n13 = this.f / 2;
                int n14 = af.b / n13;
                for (n12 = 0; n12 < n13; ++n12) {
                    n11 = t.a(-5, 5);
                    this.a[n12].c(20 + n14 * n12 + n11 + f.a.d(), af.c + f.a.e() + 60 + (n12 <= n13 / 2 ? -n12 : n12 + 1 - n13) * 16);
                    this.a[n12].o = -this.g;
                }
                for (n12 = n13; n12 < this.f; ++n12) {
                    n11 = t.a(-5, 5);
                    this.a[n12].c(20 + n14 * (n12 - n13) + n11 + f.a.d(), f.a.e() - 60 + (n12 - n13 <= n13 / 2 ? n12 - n13 : -(n12 - 2 * n13 + 1)) * 16);
                    this.a[n12].o = this.g;
                }
                break;
            }
            case 23: {
                int n15;
                int n16 = 30;
                this.g = this.h == 0 ? (byte)60 : (byte)-60;
                int n17 = af.c * this.h;
                for (n15 = 0; n15 < this.f / 2; ++n15) {
                    this.a[n15].c(40 + n16 * n15 + f.a.d(), n17 + f.a.e() - 10);
                }
                for (n15 = this.f / 2; n15 < this.f; ++n15) {
                    this.a[n15].c(40 + n16 * (n15 - this.f / 2) + f.a.d(), n17 + f.a.e() - 40);
                    this.c[n15] = 4;
                }
                break;
            }
            case 29: {
                int n18 = 40;
                i = f.a.o;
                j = f.a.p;
                n = (byte)t.a(60, 120);
                for (int i3 = 0; i3 < this.f; ++i3) {
                    this.a[i3].c(i - 60 + n18 * (i3 % 4), j - n + i3 / 4 * 60);
                }
                break;
            }
            case 30: {
                int n19;
                int n20 = 30;
                this.g = (byte)60;
                for (n19 = 0; n19 < this.f / 2; ++n19) {
                    this.a[n19].c(i - 60 + n20 * n19, j - n);
                }
                for (n19 = this.f / 2; n19 < this.f; ++n19) {
                    this.a[n19].c(i - 60 + n20 * (n19 - this.f / 2), j - n);
                    this.c[n19] = 4;
                }
                break;
            }
            case 4: {
                this.a = new short[this.f];
                for (int i4 = 0; i4 < this.f; ++i4) {
                    this.a[i4] = (short)(i4 * (360 / this.f));
                }
                break;
            }
            case 22: {
                int n21;
                this.e = this.f;
                this.a = new short[this.f];
                int n22 = this.f / 2;
                for (n21 = 0; n21 < n22; ++n21) {
                    this.a[n21] = (short)(n21 * (360 / n22));
                }
                for (n21 = n22; n21 < this.f; ++n21) {
                    this.a[n21] = (short)((n21 - n22) * (360 / n22));
                    this.c[n21] = 15;
                }
                break;
            }
            case 21: {
                int n23;
                int n24;
                int n25;
                int n26 = this.a("1c", 6);
                this.a = new short[n26];
                for (n25 = 0; n25 < n26; ++n25) {
                    this.a[n25] = (short)(n25 * (360 / n26));
                }
                for (n25 = 0; n25 < n26; ++n25) {
                    n24 = t.a(1000 * this.a[n25] / 360) * this.f / 1000;
                    n23 = t.b(1000 * this.a[n25] / 360) * this.f / 1000;
                    this.a[n25].c(this.a.o + n24, this.a.p + n23);
                }
                this.f = (short)(this.f + 12);
                this.a = new short[this.f - n26];
                for (n25 = n26; n25 < this.f; ++n25) {
                    this.a[n25 - n26] = (short)((n25 - n26) * (360 / (this.f - n26)));
                }
                for (n25 = n26; n25 < this.f; ++n25) {
                    n24 = t.a(1000 * this.a[n25 - n26] / 360) * this.f / 1000;
                    n23 = t.b(1000 * this.a[n25 - n26] / 360) * this.f / 1000;
                    this.a[n25].c(this.a.o + n24, this.a.p + n23);
                    this.c[n25] = 5;
                }
                break;
            }
            case 5: {
                byte by = 0;
                byte by2 = 0;
                int n27 = this.a("i", 10);
                if (this.a.j == true) {
                    by2 = this.g;
                } else if (this.a.j == false) {
                    by2 = -this.g;
                } else if (this.a.j == 2) {
                    by = -this.g;
                } else if (this.a.j == 3) {
                    by = this.g;
                }
                int n28 = 0;
                int n29 = 0;
                if (this.a.j == true) {
                    n28 = this.a.o;
                    n29 = this.a.p + 10;
                } else if (this.a.j == false) {
                    n28 = this.a.o;
                    n29 = this.a.p - this.a.r * 2;
                } else if (this.a.j == 2) {
                    n28 = this.a.o - this.a.q;
                    n29 = this.a.p - 5;
                } else if (this.a.j == 3) {
                    n28 = this.a.o + this.a.q;
                    n29 = this.a.p - 5;
                }
                for (int i5 = 0; i5 < this.f; ++i5) {
                    this.a[i5].c(n28, n29);
                    this.a[i5].n = by;
                    this.a[i5].o = by2;
                    int n30 = i5;
                    this.c[n30] = (byte)(this.c[n30] + n27 * i5);
                }
                break;
            }
            case 6: 
            case 19: {
                int n31 = this.f;
                if (this.e == 19) {
                    n31 /= this.m;
                }
                this.l = (byte)t.c(n31);
                int n32 = 0;
                while (n32 < n31) {
                    int n33 = t.a(-40, 40);
                    this.a[n32].c(60 + (af.b - 60) / this.l * (n32 % this.l) + n33 + f.a.d(), 60 + (af.c - 60) / this.l * (n32 / this.l) + n33 + f.a.e());
                    int n34 = n32++;
                    this.c[n34] = (byte)(this.c[n34] + t.a(0, 8));
                }
                break;
            }
            case 9: 
            case 25: {
                int n35 = t.c(this.f);
                int n36 = af.b / n35;
                int n37 = af.c / n35;
                int n38 = -this.h * af.b * 1 / 3;
                for (int i6 = 0; i6 < this.f; ++i6) {
                    this.a[i6].t = (short)(n38 + n36 / 2 + i6 % n35 * n36 + t.a(-n36 / 2, n36 / 2) + f.a.d());
                    this.a[i6].u = (short)(n37 / 2 + n37 * (i6 / n35) + t.a(-n37 / 3, n37 / 3) + f.a.e());
                    this.a[i6].c(this.a[i6].t, this.a[i6].u - af.c / 2);
                    if (this.h != 0) {
                        this.a[i6].n = (byte)(this.h * (t.d(20) + this.g) / 2);
                    }
                    this.a[i6].o = (byte)(t.d(15) + this.g);
                    int n39 = i6;
                    this.c[n39] = (byte)(this.c[n39] + (i6 % 3 + 1) * t.a(3, 10));
                }
                break;
            }
            case 8: 
            case 18: {
                int n40 = this.a("i", 5);
                int n41 = 30;
                int n42 = 0;
                int n43 = 0;
                if (this.a.j == true) {
                    n42 = this.a.o;
                    n43 = this.a.p + 20;
                } else if (this.a.j == false) {
                    n42 = this.a.o;
                    n43 = this.a.p - 25;
                } else if (this.a.j == 2) {
                    n42 = this.a.o - 32;
                    n43 = this.a.p - 5;
                } else if (this.a.j == 3) {
                    n42 = this.a.o + 32;
                    n43 = this.a.p - 5;
                }
                int n44 = this.f;
                if (this.e == 18) {
                    n44 /= this.m;
                }
                for (int i7 = 0; i7 < n44; ++i7) {
                    if (this.a.j == true) {
                        this.a[i7].c(n42, n43 + n41 * i7);
                    } else if (this.a.j == false) {
                        this.a[i7].c(n42, n43 - n41 * i7);
                    } else if (this.a.j == 2) {
                        this.a[i7].c(n42 - n41 * i7, n43);
                    } else if (this.a.j == 3) {
                        this.a[i7].c(n42 + n41 * i7, n43);
                    }
                    int n45 = i7;
                    this.c[n45] = (byte)(this.c[n45] + n40 * i7);
                }
                break;
            }
            case 10: {
                int n46;
                int[] nArray = new int[this.f];
                int[] nArray2 = new int[this.f];
                boolean bl = false;
                byte by = 0;
                if (f.j) {
                    for (n46 = 0; n46 < f.b.size(); ++n46) {
                        aj aj2 = (aj)f.b.elementAt(n46);
                        if (aj2 == null || aj2.b != 0 || aj2.k == 5 || f.a((x)aj2)) continue;
                        if (this.a.j == true) {
                            if (aj2.p >= this.a.p) {
                                bl = true;
                            }
                        } else if (this.a.j == false) {
                            if (aj2.p <= this.a.p) {
                                bl = true;
                            }
                        } else if (this.a.j == 2) {
                            if (aj2.o < this.a.o) {
                                bl = true;
                            }
                        } else if (this.a.j == 3 && aj2.o >= this.a.o) {
                            bl = true;
                        }
                        if (!bl) continue;
                        nArray[by] = aj2.o;
                        nArray2[by] = aj2.p + 1;
                        if (++by >= this.f) break;
                        bl = false;
                    }
                }
                if (by == 0) {
                    if (this.a.j == true) {
                        nArray[by] = this.a.o ? 1 : 0;
                        nArray2[by] = this.a.p + 30;
                    } else if (this.a.j == false) {
                        nArray[by] = this.a.o ? 1 : 0;
                        nArray2[by] = this.a.p - 30;
                    } else if (this.a.j == 2) {
                        nArray[by] = this.a.o - 40;
                        nArray2[by] = this.a.p ? 1 : 0;
                    } else if (this.a.j == 3) {
                        nArray[by] = this.a.o + 40;
                        nArray2[by] = this.a.p ? 1 : 0;
                    }
                }
                for (n46 = 0; n46 < this.f; ++n46) {
                    this.a[n46].c(nArray[n46], nArray2[n46]);
                    this.c[n46] = 3;
                }
                break;
            }
            case 12: 
            case 13: {
                this.a = new short[this.f];
                for (int i8 = 0; i8 < this.f; ++i8) {
                    this.a[i8] = (short)(i8 * (360 / this.f) - 180);
                    int n47 = t.a(1000 * this.a[i8] / 360) * this.f / 1000;
                    int n48 = t.b(1000 * this.a[i8] / 360) * this.f / 1000;
                    this.a[i8].c(this.a.o + n47, this.a.p + n48);
                    this.c[i8] = (byte)(i8 * 3);
                }
                this.g = (short)(this.a.o ? 1 : 0);
                this.h = (short)(this.a.p ? 1 : 0);
                if (n2 != 13) break;
                break;
            }
            case 14: 
            case 16: 
            case 17: {
                int n49;
                int n50 = this.f;
                if (this.e == 17) {
                    n50 /= this.m;
                }
                this.a = new short[n50];
                this.f = (short)this.a("r", 80);
                int n51 = this.a("isd", 0);
                this.g = (short)(this.a.o ? 1 : 0);
                this.h = (short)(this.a.p ? 1 : 0);
                if (n51 != 0) {
                    n49 = 10;
                    if (this.a.j == true) {
                        this.h = (short)(this.h + this.f);
                    } else if (this.a.j == false) {
                        this.h = (short)(this.h - (this.f + this.a.c.n() + n49 * 2));
                    } else if (this.a.j == 2) {
                        this.g = (short)(this.g - (this.f + this.a.q + n49));
                        this.h = (short)(this.h - 16);
                    } else if (this.a.j == 3) {
                        this.g = (short)(this.g + (this.f + this.a.q + n49));
                        this.h = (short)(this.h - 16);
                    }
                    this.e = 1;
                } else {
                    this.e = (short)20;
                }
                for (n49 = 0; n49 < n50; ++n49) {
                    this.a[n49] = (short)(n49 * (360 / n50));
                    int n52 = t.a(1000 * this.a[n49] / 360) * t.a(this.e, (int)this.f) / 1000;
                    int n53 = t.b(1000 * this.a[n49] / 360) * t.a(this.e, (int)this.f) / 1000;
                    this.a[n49].c(this.g + n52, this.h + n53);
                    if (this.e != 16) continue;
                    this.a[n49].c(this.g + n52, this.h + n53 - 80);
                    this.a[n49].u = (short)(this.h + n53);
                    this.a[n49].o = (byte)(t.d(10) + this.g);
                }
                break;
            }
            case 15: {
                int n54 = this.f / 2;
                int n55 = 0;
                this.g = 0;
                this.h = 0;
                n55 = this.h == 1 ? af.b / n54 : af.c / n54;
                for (int i9 = 0; i9 < this.f; ++i9) {
                    int n56 = 0;
                    int n57 = 0;
                    if (i9 % 2 == 0) {
                        n56 = -30;
                        n57 = -30;
                        if (this.h == 1) {
                            this.a[i9].o = this.g;
                        } else {
                            this.a[i9].n = this.g;
                        }
                    } else {
                        n56 = af.b + 30;
                        n57 = af.c + 30;
                        if (this.h == 1) {
                            this.a[i9].o = -this.g;
                        } else {
                            this.a[i9].n = -this.g;
                        }
                    }
                    this.a[i9].c(this.h == 1 ? 30 + i9 * n55 : n56 + f.a.d(), this.h == 1 ? n57 : 30 + i9 * n55 + f.a.e());
                    this.c[i9] = 2;
                }
                break;
            }
            case 20: {
                int n58 = 0;
                int n59 = 0;
                int n60 = 0;
                if (this.a.j == true) {
                    n58 = this.a.o;
                    n59 = this.a.p + 20;
                    n60 = 270;
                } else if (this.a.j == false) {
                    n58 = this.a.o;
                    n59 = this.a.p - this.a.r * 2;
                    n60 = 90;
                } else if (this.a.j == 2) {
                    n58 = this.a.o - this.a.q / 2 - 20;
                    n59 = this.a.p - 5;
                    n60 = 180;
                } else if (this.a.j == 3) {
                    n58 = this.a.o + this.a.q / 2 + 20;
                    n59 = this.a.p - 5;
                    n60 = 0;
                }
                int n61 = 0;
                int n62 = this.f - 1;
                while (n61 < this.f) {
                    this.a[n61].e(this.a[n61 % this.a.length]);
                    this.a[n61].c(n58, n59);
                    this.c[n61] = (byte)(n62 % this.a.length * 1);
                    ++n61;
                    --n62;
                }
                this.a = new short[this.f / this.a.length];
                for (n61 = 0; n61 < this.f / this.a.length; ++n61) {
                    this.a[n61] = (short)(n60 + (n61 + 1) * (180 / (this.f / this.a.length + 1)));
                    if (this.a[n61] >= 360) {
                        int n63 = n61;
                        this.a[n63] = (short)(this.a[n63] - 360);
                    }
                    n62 = t.a(1000 * this.a[n61] / 360) * 60 / 1000;
                    int n64 = t.b(1000 * this.a[n61] / 360) * 60 / 1000;
                    this.a[n61 * this.a.length + this.a.length - 1].t = (short)(this.a[n61 * this.a.length + this.a.length - 1].o + n62);
                    this.a[n61 * this.a.length + this.a.length - 1].u = (short)(this.a[n61 * this.a.length + this.a.length - 1].p + n64);
                }
                break;
            }
            case 26: {
                for (int i10 = 0; i10 < this.f; ++i10) {
                    if (this.h == 1) {
                        if (i10 % 4 < 2) {
                            this.a[i10].c(this.a.o + (i10 % 4 == 0 ? 30 + 20 * (i10 / 4) : 0), this.a.p + (i10 % 4 == 0 ? 0 : 30 + 20 * (i10 / 4)));
                        } else {
                            this.a[i10].c(this.a.o + (i10 % 4 == 2 ? -30 - 20 * (i10 / 4) : 0), this.a.p + (i10 % 4 == 2 ? 0 : -30 - 20 * (i10 / 4)));
                        }
                    } else if (i10 % 4 < 2) {
                        this.a[i10].c(this.a.o + 25 + 20 * (i10 / 4), this.a.p - 5 + (i10 % 4 == 0 ? 1 : -1) * (25 + 20 * (i10 / 4)));
                    } else {
                        this.a[i10].c(this.a.o - 25 - 20 * (i10 / 4), this.a.p - 5 + (i10 % 4 == 2 ? -1 : 1) * (25 + 20 * (i10 / 4)));
                    }
                    this.c[i10] = (byte)(i10 / 4 * 1);
                }
                break;
            }
            case 28: {
                int n65;
                int n66;
                int n67 = t.c(this.f);
                int n68 = af.b / n67;
                int n69 = af.c / (n67 + 1);
                int[] nArray = new int[this.f];
                int[] nArray3 = new int[this.f];
                for (n66 = 0; n66 < this.f; ++n66) {
                    nArray[n66] = n68 / 2 + n66 % n67 * n68 + t.a(-n68 / 3, n68 / 3) + f.a.d();
                    nArray3[n66] = n69 + n69 * (n66 / n67) + t.a(-n69 / 3, n69 / 3) + f.a.e();
                }
                n66 = 0;
                if (f.j) {
                    n65 = 0;
                    while (true) {
                        if (n65 >= f.b.size()) break;
                        aj aj3 = (aj)f.b.elementAt(n65);
                        if (aj3 != null && aj3.b == 0 && aj3.k != 5) {
                            if (!f.a((x)aj3)) {
                                nArray[n66] = aj3.o;
                                nArray3[n66] = aj3.p + 1;
                                if (++n66 >= this.f) break;
                            }
                        }
                        ++n65;
                    }
                }
                for (n65 = 0; n65 < this.f; ++n65) {
                    this.a[n65].c(nArray[n65], nArray3[n65]);
                    int n70 = n65;
                    this.c[n70] = (byte)(this.c[n70] + n65 * 4);
                }
                break;
            }
        }
        this.b.clear();
        this.b = null;
    }

    public void a() {
        int n2;
        int n3;
        int n4;
        if (!this.a) {
            return;
        }
        this.i = (byte)(this.i + 1);
        block0 : switch (this.e) {
            case 4: {
                for (n4 = 0; n4 < this.f; ++n4) {
                    if (this.a[n4] == null || this.b[n4] == this.a.length - 1) continue;
                    n3 = t.a(1000 * this.a[n4] / 360) * this.f / 1000;
                    int n5 = t.b(1000 * this.a[n4] / 360) * this.f / 1000;
                    this.a[n4].c(this.a.o + n3, this.a.p + n5);
                    int n6 = n4;
                    this.a[n6] = (short)(this.a[n6] + this.g);
                    if (this.g > 0) {
                        if (this.a[n4] < 360) continue;
                        int n7 = n4;
                        this.a[n7] = (short)(this.a[n7] - 360);
                        continue;
                    }
                    if (this.a[n4] > 0) continue;
                    int n8 = n4;
                    this.a[n8] = (short)(this.a[n8] + 360);
                }
                break;
            }
            case 22: {
                if (this.c[this.f / 2] == 0) {
                    this.e = (short)(this.e + 3);
                }
                for (n4 = 0; n4 < this.f; ++n4) {
                    if (this.a[n4] == null || this.b[n4] == this.a.length - 1) continue;
                    short s2 = this.f;
                    int n9 = this.g;
                    if (n4 >= this.f / 2) {
                        if (this.c[n4] != 0) break;
                        s2 = this.e;
                        n9 = -this.g + 5;
                    }
                    n2 = t.a(1000 * this.a[n4] / 360) * s2 / 1000;
                    int n10 = t.b(1000 * this.a[n4] / 360) * s2 / 1000;
                    this.a[n4].c(this.a.o + n2, this.a.p + n10);
                    int n11 = n4;
                    this.a[n11] = (short)(this.a[n11] + n9);
                    if (n9 > 0) {
                        if (this.a[n4] < 360) continue;
                        int n12 = n4;
                        this.a[n12] = (short)(this.a[n12] - 360);
                        continue;
                    }
                    if (this.a[n4] > 0) continue;
                    int n13 = n4;
                    this.a[n13] = (short)(this.a[n13] + 360);
                }
                this.f = (short)(this.f + 3);
                break;
            }
            case 12: {
                if (this.i == this.c) {
                    f.a(2, 1, 0);
                }
                if (this.i <= this.c) break;
                for (n4 = 0; n4 < this.f; ++n4) {
                    if (this.a[n4] == null || this.b[n4] == this.a.length - 1) continue;
                    int n14 = t.a(1000 * this.a[n4] / 360) * this.f / 1000;
                    int n15 = t.b(1000 * this.a[n4] / 360) * this.f / 1000;
                    this.a[n4].c(this.g + n14, this.h + n15);
                    int n16 = n4;
                    this.a[n16] = (short)(this.a[n16] + this.g);
                    if (this.g > 0) {
                        if (this.a[n4] < 360) continue;
                        int n17 = n4;
                        this.a[n17] = (short)(this.a[n17] - 360);
                        continue;
                    }
                    if (this.a[n4] > 0) continue;
                    int n18 = n4;
                    this.a[n18] = (short)(this.a[n18] + 360);
                }
                this.f = (short)(this.f - 3);
                break;
            }
            case 7: {
                if (this.a[0] == null) break;
                n4 = 0;
                while (true) {
                    if (n4 >= f.b.size()) break block0;
                    aj aj2 = (aj)f.b.elementAt(n4);
                    if (aj2.d != 4 && aj2.o < this.a[0].o + this.f && aj2.o > this.a[0].o - this.f && aj2.p - 20 > this.a[0].p - 20 - this.f && aj2.p - 20 < this.a[0].p - 20 + this.f) {
                        aj2.c = 0;
                        aj2.f = 0;
                        aj2.a(false);
                        if (aj2.o > this.a[0].o + 10) {
                            this.a.a((x)aj2, -6, 0, false);
                        } else if (aj2.o < this.a[0].o - 10) {
                            this.a.a((x)aj2, 6, 0, false);
                        }
                        if (aj2.p > this.a[0].p + 10) {
                            this.a.a((x)aj2, 0, -6, false);
                        } else if (aj2.p < this.a[0].p - 10) {
                            this.a.a((x)aj2, 0, 6, false);
                        }
                    }
                    ++n4;
                }
            }
            case 15: {
                for (n4 = 0; n4 < this.f; ++n4) {
                    if (this.a[n4] == null) continue;
                    byte by = (byte)t.d(6);
                    if (this.h == 1) {
                        if (this.i % 2 == 0) {
                            this.a[n4].n = by;
                            continue;
                        }
                        this.a[n4].n = -by;
                        continue;
                    }
                    this.a[n4].o = this.i % 2 == 0 ? by : (byte)(-by);
                }
                break;
            }
            case 17: 
            case 18: 
            case 19: {
                for (n4 = this.f / this.m; n4 < this.f * 2 / this.m; ++n4) {
                    if (this.a[n4] == null) continue;
                    this.a[n4].c(this.a[n4 - this.f / this.m].o, this.a[n4 - this.f / this.m].p - 26);
                    this.c[n4] = this.c[n4 - this.f / this.m];
                }
                for (n4 = this.f * 2 / this.m; n4 < this.f; ++n4) {
                    if (this.a[n4] == null) continue;
                    this.a[n4].c(this.a[n4 - this.f / this.m].o, this.a[n4 - this.f / this.m].p - 80);
                    this.c[n4] = this.c[n4 - this.f / this.m];
                }
                break;
            }
            case 20: {
                block19: for (n4 = 0; n4 < this.f / this.a.length; ++n4) {
                    if (this.a[n4 * this.a.length + this.a.length - 1] == null) continue;
                    this.a[n4 * this.a.length + this.a.length - 1].n = (byte)((this.a[n4 * this.a.length + this.a.length - 1].t - this.a[n4 * this.a.length + this.a.length - 1].o) / 5);
                    this.a[n4 * this.a.length + this.a.length - 1].o = (byte)((this.a[n4 * this.a.length + this.a.length - 1].u - this.a[n4 * this.a.length + this.a.length - 1].p) / 5);
                    if (Math.abs(this.a[n4 * this.a.length + this.a.length - 1].n) > 5 || Math.abs(this.a[n4 * this.a.length + this.a.length - 1].o) > 5) continue;
                    int n19 = 0;
                    while (true) {
                        if (n19 >= f.b.size()) continue block19;
                        aj aj3 = (aj)f.b.elementAt(n19);
                        if (aj3 != null) {
                            if (!f.a((x)aj3)) {
                                this.a[n4 * this.a.length + this.a.length - 1].t = aj3.o;
                                this.a[n4 * this.a.length + this.a.length - 1].u = aj3.p;
                                continue block19;
                            }
                        }
                        ++n19;
                    }
                }
                break;
            }
            case 10: {
                if (this.i != 1) break;
                f.G = true;
                f.f = this.a.a + 1;
                f.g = 0xFFFFFF;
                break;
            }
            case 26: {
                if (this.i != 1) break;
                f.a(1, 3, 1);
                break;
            }
            case 1: {
                if (this.a[0] == null) break;
                n4 = f.b.size();
                for (int i2 = n4 - 1; i2 >= 0; --i2) {
                    aj aj4 = (aj)f.b.elementAt(i2);
                    if (aj4.o >= this.a[0].o + this.f || aj4.o <= this.a[0].o - this.f || aj4.p - 20 <= this.a[0].p - 20 - this.f || aj4.p - 20 >= this.a[0].p - 20 + this.f) continue;
                    aj4.c = 0;
                    aj4.f = 0;
                    if (aj4.o > this.a[0].o + 10) {
                        aj4.o = (short)(aj4.o - 6);
                    } else if (aj4.o < this.a[0].o - 10) {
                        aj4.o = (short)(aj4.o + 6);
                    }
                    if (aj4.p > this.a[0].p) {
                        aj4.p = (short)(aj4.p - 6);
                        break block0;
                    }
                    if (aj4.p >= this.a[0].p - 10) break block0;
                    aj4.p = (short)(aj4.p + 6);
                    break block0;
                }
                break;
            }
        }
        n4 = 0;
        for (n3 = 0; n3 < this.f; ++n3) {
            if (this.a[n3] == null) {
                ++n4;
                continue;
            }
            if (this.c[n3] != 0) {
                int n20 = n3;
                this.c[n20] = (byte)(this.c[n20] - 1);
                this.a[n3].c.a = false;
                continue;
            }
            this.a[n3].e();
            this.a[n3].c.a = true;
            this.a[n3].o = (short)(this.a[n3].o + this.a[n3].n);
            this.a[n3].p = (short)(this.a[n3].p + this.a[n3].o);
            if (this.e == 20) {
                if (n3 % this.a.length != this.a.length - 1) {
                    if (this.a[n3 + 1] == null) {
                        this.a[n3] = null;
                        continue;
                    }
                    this.a[n3].c(this.a[n3 + 1].o, this.a[n3 + 1].p);
                    continue;
                }
                if (this.a[n3].n != 0 || this.a[n3].o != 0) continue;
                this.a[n3] = null;
                continue;
            }
            if (this.e == 16) {
                if (this.b[n3] == 0) {
                    if (this.a[n3].p < this.a[n3].u) continue;
                    int n21 = n3;
                    this.b[n21] = (byte)(this.b[n21] + 1);
                    this.a[n3].e(this.a[this.b[n3]]);
                    this.a[n3].o = 0;
                    continue;
                }
                if (!this.a[n3].c.c()) continue;
                if (this.i > this.c) {
                    this.a[n3].c = null;
                    this.a[n3] = null;
                    continue;
                }
                int n22 = n3;
                this.b[n22] = (byte)(this.b[n22] - 1);
                this.a[n3].p = (short)(this.a[n3].u - af.c / 2);
                this.a[n3].e(this.a[this.b[n3]]);
                this.a[n3].o = (byte)(t.d(10) + this.g);
                continue;
            }
            if (this.e == 9 || this.e == 25) {
                if (this.b[n3] == 0) {
                    if (this.a[n3].p < this.a[n3].u) continue;
                    f.a(this.k, 2, 0);
                    int n23 = n3;
                    this.b[n23] = (byte)(this.b[n23] + 1);
                    this.a[n3].e(this.a[this.b[n3]]);
                    if (this.e == 25 && t.d(2) < 1) {
                        this.a[n3].e(this.e[this.b[n3]]);
                    }
                    this.a[n3].n = 0;
                    this.a[n3].o = 0;
                    continue;
                }
                if (!this.a[n3].c.c()) continue;
                if (this.i > this.c) {
                    this.a[n3].c = null;
                    this.a[n3] = null;
                    continue;
                }
                int n24 = n3;
                this.b[n24] = (byte)(this.b[n24] - 1);
                this.a[n3].t = (short)(this.a[n3].t + t.a(-20, 20));
                this.a[n3].u = (short)(this.a[n3].u + t.a(-20, 20));
                this.a[n3].c(this.a[n3].t, this.a[n3].u - af.c / 2);
                this.a[n3].e(this.a[this.b[n3]]);
                if (this.e == 25 && t.d(2) < 1) {
                    this.a[n3].e(this.e[this.b[n3]]);
                }
                if (this.h != 0) {
                    this.a[n3].n = (byte)(this.h * (t.d(10) + this.g) / 2);
                }
                this.a[n3].o = (byte)(t.d(15) + this.g);
                continue;
            }
            if (this.e == 12) {
                if (this.i < this.c) {
                    if (!this.a[n3].c.c()) continue;
                    this.b[n3] = 1;
                    this.a[n3].e(this.a[this.b[n3]]);
                    continue;
                }
            } else if (this.e == 23 || this.e == 30) {
                if (this.a[n3].c.e() < 3) {
                    f.a(1, 2, 0);
                }
            } else if (this.e == 21) {
                if (n3 == this.f - 1 && this.a[n3].c.e() < 3) {
                    f.a(1, 2, 0);
                }
            } else if (this.e == 10) {
                if (this.a[n3].c.e() < 2) {
                    f.a(1, 2, 0);
                }
            } else if (this.e == 28 && this.b[n3] == 1 && this.a[n3].c.e() < 2) {
                f.a(1, 4, 0);
            }
            if (!this.a[n3].c.c()) continue;
            if (this.e != 2 && this.e != 12) {
                f.a(this.k, 2, 0);
            }
            int n25 = n3;
            this.b[n25] = (byte)(this.b[n25] + 1);
            if (this.b[n25] < this.a.length) {
                if (this.e == 2 && this.b[n3] == this.a.length - 1) {
                    f.a(this.k, 2, 0);
                }
                this.a[n3].e(this.a[this.b[n3]]);
                continue;
            }
            if (this.e == 13) {
                this.c[n3] = 127;
                ++n4;
                continue;
            }
            if (this.c == 0 || this.i > this.c) {
                this.b(n3);
                continue;
            }
            this.b[n3] = 0;
            this.a[n3].e(this.a[0]);
            if (this.e == 23 || this.e == 30) {
                this.a[n3].p = (short)(this.a[n3].p + this.g);
                continue;
            }
            if (this.e == 14) {
                int n26 = t.a(1000 * this.a[n3] / 360) * t.a(this.e, (int)this.f) / 1000;
                n2 = t.b(1000 * this.a[n3] / 360) * t.a(this.e, (int)this.f) / 1000;
                this.a[n3].c(this.g + n26, this.h + n2);
                continue;
            }
            if (this.e == 6) {
                int n27 = t.a(-40, 40);
                this.a[n3].c(60 + (af.b - 60) / this.l * (n3 % this.l) + n27 + f.a.d(), 60 + (af.c - 60) / this.l * (n3 / this.l) + n27 + f.a.e());
                continue;
            }
            if (this.e != 19) continue;
            if (n3 >= this.f / this.m) {
                this.a[n3].e(this.e[0]);
                continue;
            }
            int n28 = t.a(-40, 40);
            this.a[n3].c(60 + (af.b - 60) / this.l * (n3 % this.l) + n28 + f.a.d(), 60 + (af.c - 60) / this.l * (n3 / this.l) + n28 + f.a.e());
        }
        if (n4 == this.f) {
            if (this.e == 13 && this.a != this.e) {
                this.a = this.e;
                n3 = 0;
                int n29 = 0;
                while (true) {
                    if (n29 >= f.b.size() || n3 >= this.f) break;
                    aj aj5 = (aj)f.b.elementAt(n29);
                    if (aj5 != null) {
                        if (!f.a((x)aj5)) {
                            this.b[n3] = 0;
                            this.c[n3] = 0;
                            this.a[n3].c(aj5.o, aj5.p);
                            this.a[n3].c.a(this.a[0]);
                            ++n3;
                        }
                    }
                    ++n29;
                }
                for (n29 = n3; n29 < this.f; ++n29) {
                    this.a[n29].c = null;
                    this.a[n29] = null;
                }
                if (n3 == 0) {
                    this.a = false;
                }
            } else if (this.b != null) {
                this.b.a();
                if (this.b.c()) {
                    f.a(0, 2, 0);
                    this.a = false;
                }
            } else {
                f.a(0, 2, 0);
                this.a = false;
            }
        }
    }

    public void a(Graphics graphics) {
        if (this.b != null) {
            this.b.b();
        }
        if (!this.a || this.b) {
            return;
        }
        for (int i2 = 0; i2 < this.f; ++i2) {
            if (this.a[i2] == null) continue;
            this.a[i2].d(this.a[i2].o - f.a.d(), this.a[i2].p - f.a.e());
        }
    }

    public int a(String string, int n2) {
        Object v2;
        if (this.b != null && (v2 = this.b.get(string)) != null) {
            return (Integer)v2;
        }
        return n2;
    }

    public void b(int n2) {
        if (this.a[n2] != null) {
            if (this.e == 1) {
                if (this.b != null) {
                    this.b.a(this.a[n2].o - f.a.d(), this.a[n2].p - f.a.e());
                    this.b.a = true;
                }
            } else if (this.e == 12 && n2 == 0 && this.b != null) {
                f.a(this.k, 4, 0);
                this.b.a(this.a[n2].o - f.a.d(), this.a[n2].p - f.a.e() + 30);
                this.b.a = true;
            }
            this.a[n2].c = null;
            this.a[n2] = null;
        }
    }

    static {
        a = new Hashtable();
    }
}

