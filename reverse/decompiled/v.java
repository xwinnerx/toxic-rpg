/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public abstract class v {
    public static short N;
    public static short O;
    public byte A = 1;
    public byte B;
    public boolean J = true;
    public boolean K = true;
    public boolean L = true;
    protected int h;
    protected e a;

    public abstract void c(Graphics var1);

    public abstract void b(Graphics var1);

    public abstract void d();

    public abstract void b();

    public v(int n2, int n3) {
        N = (short)n2;
        O = (short)n3;
    }

    public void d(Graphics graphics) {
        switch (this.A) {
            case 0: {
                this.b(graphics);
                break;
            }
            case 1: {
                this.c(graphics);
            }
        }
    }

    public void u() {
        switch (this.A) {
            case 0: {
                break;
            }
            case 1: {
                this.d();
            }
        }
    }

    public void h(int n2) {
        this.h = n2;
    }

    public void a(e e2) {
        this.a = e2;
    }

    public void i(int n2) {
        this.B = 0;
        this.A = (byte)n2;
    }
}

