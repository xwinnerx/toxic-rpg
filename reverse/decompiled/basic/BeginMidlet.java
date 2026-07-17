/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.ConnectionNotFoundException
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
package basic;

import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BeginMidlet
extends MIDlet {
    private static BeginMidlet a;
    public af a;
    private static int a;
    public static boolean a;
    public static boolean b;
    public static String a;
    public static boolean c;

    public BeginMidlet() {
        a = this;
        if (this.a == null) {
            this.a = new af();
        }
        b = false;
        Display.getDisplay((MIDlet)this).setCurrent((Displayable)this.a);
        this.a.c();
    }

    protected void startApp() {
        if (a == 1) {
            this.a.s();
        }
    }

    protected void pauseApp() {
        this.a.t();
    }

    protected void destroyApp(boolean bl) {
        this.notifyDestroyed();
    }

    public static final BeginMidlet a() {
        return a;
    }

    public static void a() {
        a = true;
    }

    public static void a(String string, boolean bl) {
        c = true;
        a = string;
        a = true;
    }

    public void b() {
        try {
            a.destroyApp(true);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void c() {
        c = false;
        try {
            this.platformRequest(a);
        }
        catch (ConnectionNotFoundException connectionNotFoundException) {
            connectionNotFoundException.printStackTrace();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        a = 1;
        a = false;
        b = true;
    }
}

