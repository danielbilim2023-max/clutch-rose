/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.FontManager;
import kr.KryptonColor;
import kr.KryptonPlus;
import kr.VanillaFontRenderer;

public interface FontRenderer {
    public static FontRenderer nkq() {
        return KryptonPlus.mct.ax() ? FontManager.jgt : VanillaFontRenderer.oei;
    }

    public void oc(double var1);

    public void dk(double var1, boolean var3, boolean var4);

    default public void rzn(double var1) {
        this.dk(var1, false, false);
    }

    default public void znx() {
        this.dk(1.0, false, false);
    }

    default public void bsn() {
        this.dk(1.0, false, true);
    }

    public double ua(String var1, int var2, boolean var3);

    default public double vy(String var1, boolean var2) {
        return this.ua(var1, var1.length(), var2);
    }

    default public double vzf(String var1) {
        return this.ua(var1, var1.length(), false);
    }

    public double nlr(boolean var1);

    default public double jcx() {
        return this.nlr(false);
    }

    public double jq(String var1, double var2, double var4, KryptonColor var6, boolean var7);

    default public double ghq(String var1, double var2, double var4, KryptonColor var6) {
        return this.jq(var1, var2, var4, var6, false);
    }

    public boolean to();

    public void bj();
}

