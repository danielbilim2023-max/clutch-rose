/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package kr;

import kr.ColorUtil;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.KryptonPlus;
import kr.ModScreen;
import kr.RenderContext;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public abstract class KryptonScreen
extends class_437
implements ModScreen {
    public static KryptonColor wzll = new KryptonColor(30, 30, 35, 240);
    public static KryptonColor coe = new KryptonColor(40, 40, 45, 255);
    public static KryptonColor syn = new KryptonColor(245, 245, 245);
    public static KryptonColor ymy = new KryptonColor(245, 245, 245);
    public static KryptonColor wce = new KryptonColor(60, 60, 65, 255);
    public String dqv;
    public int jld;
    public int hiqd;

    public KryptonScreen(String var1) {
        super((class_2561)class_2561.method_43473());
        this.dqv = var1;
    }

    public abstract int rvj();

    public abstract int hc();

    public int yfv() {
        return 30;
    }

    public String rnw() {
        return this.dqv;
    }

    public abstract void pn(RenderContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8);

    public void method_25394(class_332 var1, int var2, int var3, float var4) {
        RenderContext var5 = RenderContext.wca;
        var5.tne(var1);
        var2 = this.rpx(var2);
        var3 = this.rpx(var3);
        int var6 = KryptonClient.lr.method_22683().method_4489();
        int var7 = KryptonClient.lr.method_22683().method_4506();
        var5.wte(0.0, 0.0, var6, var7, new KryptonColor(0, 0, 0, KryptonPlus.qw.ax() ? 180 : 0));
        int var8 = this.rvj();
        int var9 = this.hc();
        this.jld = (var6 - var8) / 2;
        this.hiqd = (var7 - var9) / 2;
        int var10 = this.yfv();
        var5.ncd(wzll, this.jld, this.hiqd, this.jld + var8, this.hiqd + var9, 8.0, 8.0, 8.0, 8.0);
        var5.ncd(coe, this.jld, this.hiqd, this.jld + var8, this.hiqd + var10, 8.0, 8.0, 0.0, 0.0);
        var5.wte(this.jld, this.hiqd + var10, this.jld + var8, this.hiqd + var10 + 1, ColorUtil.ruo(255, 1));
        String var11 = this.rnw();
        double var12 = var5.yuj(var11);
        var5.gh(var11, (double)(this.jld + var8 / 2) - var12 / 2.0, this.hiqd + (var10 - 14) / 2, syn);
        int var14 = this.hiqd + var10 + 1;
        int var15 = var9 - var10 - 1;
        this.pn(var5, this.jld, var14, var8, var15, var2, var3, var4);
        var5.edi();
    }

    public int rpx(double var1) {
        return (int)(var1 * (double)KryptonClient.lr.method_22683().method_4495());
    }

    public boolean dgj(double var1, double var3, int var5, int var6, int var7, int var8) {
        return var1 >= (double)var5 && var1 <= (double)(var5 + var7) && var3 >= (double)var6 && var3 <= (double)(var6 + var8);
    }

    public void soa(RenderContext var1, String var2, KryptonColor var3, int var4, int var5, int var6, int var7) {
        var1.ncd(var3, var4, var5, var4 + var6, var5 + var7, 5.0, 5.0, 5.0, 5.0);
        double var8 = var1.yuj(var2);
        var1.gh(var2, (double)(var4 + var6 / 2) - var8 / 2.0, var5 + (var7 - 14) / 2, ymy);
    }

    public KryptonColor zep() {
        return ColorUtil.ruo(255, 1);
    }

    public void method_25420(class_332 var1, int var2, int var3, float var4) {
    }

    public boolean method_25422() {
        return false;
    }
}

