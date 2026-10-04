/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.KryptonColor;
import kr.KryptonPlus;
import kr.MathUtil;

public class ColorUtil {
    public static KryptonColor ruo(int var0, int var1) {
        KryptonColor var2 = KryptonPlus.duf.m();
        int var3 = var2.kfl;
        int var4 = var2.smq;
        int var5 = var2.gx;
        if (KryptonPlus.uqa.ax()) {
            return ColorUtil.qje(var1, var0);
        }
        return KryptonPlus.lis.ax() ? ColorUtil.plz(new KryptonColor(var3, var4, var5, var0), var1, 20) : new KryptonColor(var3, var4, var5, var0);
    }

    public static KryptonColor qje(int var0, int var1) {
        KryptonColor var2 = KryptonColor.rqtv((float)((System.currentTimeMillis() * 3L + (long)(var0 * 175)) % 7200L) / 7200.0f, 0.6f, 1.0f);
        return new KryptonColor(var2.kfl, var2.smq, var2.gx, var1);
    }

    public static KryptonColor plz(KryptonColor var0, int var1, int var2) {
        float[] var3 = new float[3];
        KryptonColor.xxy(var0.kfl, var0.smq, var0.gx, var3);
        float var4 = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0f + (float)var1 / (float)var2 * 2.0f) % 2.0f - 1.0f);
        var3[2] = 0.25f + 0.75f * var4 % 2.0f;
        int var5 = KryptonColor.dag(var3[0], var3[1], var3[2]);
        return new KryptonColor(var5 >> 16 & 0xFF, var5 >> 8 & 0xFF, var5 & 0xFF, var0.qg);
    }

    public static KryptonColor vb(float var0, KryptonColor var1, KryptonColor var2) {
        return new KryptonColor((int)MathUtil.vep(var0, var2.kfl, var1.kfl), (int)MathUtil.vep(var0, var2.smq, var1.smq), (int)MathUtil.vep(var0, var2.gx, var1.gx));
    }

    public static KryptonColor wzv(float var0, int var1, KryptonColor var2) {
        return new KryptonColor(var2.kfl, var2.smq, var2.gx, (int)MathUtil.vep(var0, var2.qg, var1));
    }

    public static KryptonColor jyq(KryptonColor var0, KryptonColor var1, float var2) {
        int var3 = ColorUtil.pc(Math.round((float)var0.kfl + var2 * (float)(var1.kfl - var0.kfl)), 0, 255);
        int var4 = ColorUtil.pc(Math.round((float)var0.smq + var2 * (float)(var1.smq - var0.smq)), 0, 255);
        int var5 = ColorUtil.pc(Math.round((float)var0.gx + var2 * (float)(var1.gx - var0.gx)), 0, 255);
        int var6 = ColorUtil.pc(Math.round((float)var0.qg + var2 * (float)(var1.qg - var0.qg)), 0, 255);
        return new KryptonColor(var3, var4, var5, var6);
    }

    public static int pc(int var0, int var1, int var2) {
        return Math.max(var1, Math.min(var2, var0));
    }

    public static int td(int var0, int var1, float var2) {
        int var3 = var0 >> 24 & 0xFF;
        int var4 = var1 >> 24 & 0xFF;
        int var5 = var0 >> 16 & 0xFF;
        int var6 = var1 >> 16 & 0xFF;
        int var7 = var0 >> 8 & 0xFF;
        int var8 = var1 >> 8 & 0xFF;
        int var9 = var0 & 0xFF;
        int var10 = var1 & 0xFF;
        int var11 = ColorUtil.pc(Math.round((float)var3 + var2 * (float)(var4 - var3)), 0, 255);
        int var12 = ColorUtil.pc(Math.round((float)var5 + var2 * (float)(var6 - var5)), 0, 255);
        int var13 = ColorUtil.pc(Math.round((float)var7 + var2 * (float)(var8 - var7)), 0, 255);
        int var14 = ColorUtil.pc(Math.round((float)var9 + var2 * (float)(var10 - var9)), 0, 255);
        return var11 << 24 | var12 << 16 | var13 << 8 | var14;
    }
}

