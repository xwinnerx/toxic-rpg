/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class a {
    Hashtable a;
    byte a = (byte)-1;

    public void a() {
        this.a.clear();
        this.a = (byte)-1;
    }

    public boolean a(InputStream inputStream) {
        this.a();
        if (inputStream == null) {
            return false;
        }
        try {
            String string;
            while ((string = this.a(inputStream)) != null) {
                int n2;
                if (string.equals("") || string.charAt(0) == ';' || (n2 = string.indexOf("=")) == -1) continue;
                String string2 = string.substring(0, n2);
                String string3 = string.substring(n2 + 1, string.length());
                string2 = string2.trim();
                string3 = string3.trim();
                this.a.put(string2, string3);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean a(String string) {
        InputStream inputStream = this.getClass().getResourceAsStream(string);
        if (inputStream == null) {
            af.a("KConfig open() can not found !" + string);
            return false;
        }
        boolean bl = this.a(inputStream);
        try {
            inputStream.close();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return bl;
    }

    private String a(InputStream inputStream) {
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = inputStream.read();
        int n3 = 0;
        if (n2 == -1) {
            return null;
        }
        if (this.a == -1) {
            if (n2 == 255) {
                inputStream.skip(1L);
                n2 = inputStream.read();
                n3 = inputStream.read();
                this.a = 1;
            } else {
                this.a = 0;
            }
        } else if (this.a == 1) {
            n3 = inputStream.read();
        }
        block0 : switch (this.a) {
            case 0: {
                while (n2 != -1) {
                    if (n2 == 13) {
                        inputStream.skip(1L);
                        break block0;
                    }
                    stringBuffer.append((char)n2);
                    n2 = inputStream.read();
                }
                break;
            }
            case 1: {
                while (n2 != -1 && n3 != -1) {
                    if (n2 == 13 && n3 == 0) {
                        inputStream.skip(2L);
                        break block0;
                    }
                    stringBuffer.append((char)(n2 & 0xFF | (n3 & 0xFF) << 8));
                    n2 = inputStream.read();
                    n3 = inputStream.read();
                }
                break;
            }
            case 2: {
                break;
            }
            default: {
                return null;
            }
        }
        return stringBuffer.toString();
    }

    public int a(String string, int n2) {
        String string2 = (String)this.a.get(string);
        if (string2 == null) {
            return n2;
        }
        return Integer.parseInt(string2);
    }

    public String a(String string, String string2) {
        String string3 = (String)this.a.get(string);
        if (string3 == null) {
            return string2;
        }
        return string3;
    }
}

