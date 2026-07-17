/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class d
implements y {
    public static String a = "";
    public static Vector a;

    public d() {
        a = new Vector();
    }

    public ab a() {
        int n2 = a.size();
        if (n2 < 1) {
            return null;
        }
        ab ab2 = (ab)a.elementAt(n2 - 1);
        a.removeElementAt(n2 - 1);
        return ab2;
    }

    public void a(ab ab2) {
        if (ab2 == null) {
            af.a("addTemp() null");
            return;
        }
        a.addElement(ab2);
    }

    public void a(i i2, String string) {
        ab ab2;
        System.out.println("temp callApi:" + string);
        if (string.equals("loadMapScript")) {
            String string2;
            a = string2 = i2.a();
            i2.a(false);
            ab ab3 = new ab();
            ab3.a = i2;
            ab3.b = j.a(string2, ab3);
            this.a(ab3);
            ab3.b.a("main");
        } else if (string.equals("toScript")) {
            String string3 = i2.a();
            i2.a(false);
            ab ab4 = new ab();
            ab4.a = i2;
            ab4.b = j.a(string3, ab4);
            this.a(ab4);
            ab4.b.a("main");
        } else if (string.equals("returnScript") && (ab2 = this.a()) != null) {
            ab2.a.a(true);
        }
    }
}

