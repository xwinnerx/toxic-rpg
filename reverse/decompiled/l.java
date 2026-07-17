/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class l {
    byte a;
    volatile int a;
    volatile int b;
    volatile String a;

    public String a() {
        String string = "";
        if (this.a == 0) {
            string = string + this.a;
        } else if (this.a == 1) {
            string = string + this.b;
        } else if (this.a == 2) {
            string = string + this.a;
        }
        this.a = (byte)2;
        this.a = string;
        return string;
    }
}

