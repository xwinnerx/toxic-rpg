/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class m {
    public byte a;
    private byte b;
    public String a;
    private InputStream a;
    private DataInputStream a;
    public String[] a;
    public l[] a;
    public ak[] a;
    public int a;
    public String[] b = 0;
    public as[] a;
    public String[] c;

    public void a(int n2) {
        this.b = (byte)n2;
    }

    public void a(String string) {
        int n2;
        if (t.d) {
            this.b(string);
            return;
        }
        System.out.println("[script] " + string);
        this.a = string;
        try {
            this.a = this.getClass().getResourceAsStream(string);
            this.a = new DataInputStream(this.a);
            if (this.a == null) {
                af.a("\u811a\u672c" + string + "\u6ca1\u6709\u627e\u5230");
                return;
            }
            int n3 = this.a.readInt();
            this.a = new String[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                this.a[n2] = this.a.readUTF();
                System.out.println(this.a[n2]);
            }
            n3 = this.a.readInt();
            this.a = new l[n3];
            this.a = new ak[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                this.a[n2] = new l();
                this.a[n2] = new ak(this);
                this.a[n2].a = this.a.readUTF();
                this.a[n2].a = this.a.readInt();
            }
            this.a = this.a.readInt();
            n3 = this.a.readInt();
            this.b = new String[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                this.b[n2] = this.a.readUTF();
            }
            n3 = this.a.readInt();
            this.c = new String[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                this.c[n2] = this.a.readUTF();
            }
            n3 = this.a.readInt();
            this.a = new as[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                this.a[n2] = new as();
                this.a[n2].a = this.a.readUTF();
                this.a[n2].a = this.a.readInt();
                int n4 = this.a.readInt();
                this.a[n2].a = new byte[n4][];
                for (int i2 = 0; i2 < n4; ++i2) {
                    int n5 = this.a.readInt();
                    this.a[n2].a[i2] = new byte[n5];
                    for (int i3 = 0; i3 < n5; ++i3) {
                        this.a[n2].a[i2][i3] = this.a.readByte();
                    }
                }
            }
            this.a.close();
            this.a = null;
            this.a = null;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        int n6 = this.a.length;
        for (n2 = 0; n2 < n6; ++n2) {
            h.a("/" + this.a[n2] + ".s");
        }
    }

    public void b(String string) {
        int n2;
        this.a = string;
        try {
            int n3;
            ByteArrayInputStream byteArrayInputStream = null;
            try {
                Object object;
                int n4 = string.indexOf(47, 1);
                String string2 = null;
                if (n4 == -1) {
                    string2 = "/ss.rc";
                } else {
                    object = t.a(string, '/');
                    string2 = "/" + object[0] + ".rc";
                }
                object = null;
                try {
                    object = an.a(string2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                if (object != null) {
                    byte[] byArray = ((an)object).a(string);
                    byteArrayInputStream = new ByteArrayInputStream(byArray);
                    ((an)object).a();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            this.a = new DataInputStream(byteArrayInputStream);
            if (this.a == null) {
                System.out.println("\u811a\u672c" + string + "\u6ca1\u6709\u627e\u5230");
                return;
            }
            n2 = this.a.readInt();
            this.a = new String[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                this.a[n3] = this.a.readUTF();
            }
            n2 = this.a.readInt();
            this.a = new l[n2];
            this.a = new ak[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                this.a[n3] = new l();
                this.a[n3] = new ak(this);
                this.a[n3].a = this.a.readUTF();
                this.a[n3].a = this.a.readInt();
            }
            this.a = this.a.readInt();
            n2 = this.a.readInt();
            this.b = new String[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                this.b[n3] = this.a.readUTF();
            }
            n2 = this.a.readInt();
            this.c = new String[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                this.c[n3] = this.a.readUTF();
            }
            n2 = this.a.readInt();
            this.a = new as[n2];
            for (n3 = 0; n3 < n2; ++n3) {
                this.a[n3] = new as();
                this.a[n3].a = this.a.readUTF();
                this.a[n3].a = this.a.readInt();
                int n5 = this.a.readInt();
                this.a[n3].a = new byte[n5][];
                for (int i2 = 0; i2 < n5; ++i2) {
                    int n6 = this.a.readInt();
                    this.a[n3].a[i2] = new byte[n6];
                    for (int i3 = 0; i3 < n6; ++i3) {
                        this.a[n3].a[i2][i3] = this.a.readByte();
                    }
                }
            }
            this.a = null;
            byteArrayInputStream = null;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        int n7 = this.a.length;
        for (n2 = 0; n2 < n7; ++n2) {
            h.a("/" + this.a[n2] + ".s");
        }
    }

    public i a(y y2, boolean bl) {
        if (bl) {
            this.b = (byte)(this.b + 1);
        }
        i i2 = new i(y2);
        i2.a = this.a;
        i2.b = this.a;
        i2.c = this.a;
        return i2;
    }

    public int a(String string) {
        int n2 = this.a.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.a[i2].a.equals(string)) continue;
            return i2;
        }
        return -1;
    }

    public int b(String string) {
        int n2 = this.a.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.a[i2].a.equals(string)) continue;
            return this.a[i2].a;
        }
        return -1;
    }
}

