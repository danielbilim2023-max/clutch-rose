/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.FontStyle;

public class FontDescriptor {
    public String yen;
    public FontStyle wyh;

    public FontDescriptor(String var1, FontStyle var2) {
        this.yen = var1;
        this.wyh = var2;
    }

    public String toString() {
        String var10000 = this.yen;
        String var2 = String.valueOf(this.wyh);
        String var1 = var10000;
        return var1 + " " + var2;
    }

    public boolean cfo(FontDescriptor var1) {
        if (this == var1) {
            return true;
        }
        return var1 != null && this.yen != null && this.wyh != null ? this.yen.equals(var1.yen) && this.wyh == var1.wyh : false;
    }

    public String ker() {
        return this.yen;
    }

    public FontStyle hps() {
        return this.wyh;
    }
}

