/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.GlBatch;
import kr.KryptonColor;

public class DrawExtras {
    public static void jmo(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, KryptonColor var16, KryptonColor var17, double var18) {
        if (!(var18 <= 0.0)) {
            if (var4 < var0) {
                double var20 = var0;
                var0 = var4;
                var4 = var20;
            }
            if (var6 < var2) {
                double var70 = var2;
                var2 = var6;
                var6 = var70;
            }
            double var71 = var4 - var0;
            double var22 = var6 - var2;
            if (!(var71 <= 0.0) && !(var22 <= 0.0)) {
                var18 = Math.min(var18, Math.min(var71, var22) / 2.0);
                double var24 = Math.min(var71, var22) / 2.0;
                var8 = Math.max(0.0, Math.min(var8, var24));
                var10 = Math.max(0.0, Math.min(var10, var24));
                var12 = Math.max(0.0, Math.min(var12, var24));
                var14 = Math.max(0.0, Math.min(var14, var24));
                double var26 = var0 + var18;
                double var28 = var2 + var18;
                double var30 = var4 - var18;
                double var32 = var6 - var18;
                double var34 = Math.max(0.0, var8 - var18);
                double var36 = Math.max(0.0, var10 - var18);
                double var38 = Math.max(0.0, var12 - var18);
                double var40 = Math.max(0.0, var14 - var18);
                int var42 = (int)Math.ceil(var2);
                int var43 = (int)Math.floor(var6);
                int var44 = (int)Math.ceil(var28);
                int var45 = (int)Math.floor(var32);
                boolean var46 = GlBatch.so.bsw();
                if (!var46) {
                    GlBatch.so.ceb();
                }
                for (int var47 = var42; var47 < var43; ++var47) {
                    double var48 = (double)var47 + 0.5;
                    double var50 = (var48 - var2) / var22;
                    KryptonColor var52 = DrawExtras.bhv(var16, var17, (float)var50);
                    double var53 = DrawExtras.qab(var0, var2, var6, var48, var8, var12);
                    double var55 = DrawExtras.lfa(var4, var2, var6, var48, var10, var14);
                    int var57 = (int)Math.ceil(var53);
                    int var58 = (int)Math.floor(var55);
                    if (var58 <= var57) continue;
                    if (var47 >= var44 && var47 < var45) {
                        double var59 = DrawExtras.qab(var26, var28, var32, var48, var34, var38);
                        double var61 = DrawExtras.lfa(var30, var28, var32, var48, var36, var40);
                        int var63 = (int)Math.ceil(var59);
                        int var64 = (int)Math.floor(var61);
                        if (var63 > var57) {
                            GlBatch.so.ejsz(var57, var47, Math.min(var63, var58) - var57, 1.0, var52);
                        }
                        if (var58 <= var64) continue;
                        GlBatch.so.ejsz(Math.max(var64, var57), var47, var58 - Math.max(var64, var57), 1.0, var52);
                        continue;
                    }
                    GlBatch.so.ejsz(var57, var47, var58 - var57, 1.0, var52);
                }
                if (!var46) {
                    GlBatch.so.xrk();
                }
            }
        }
    }

    public static void lwi(double var0, double var2, double var4, double var6, double var8, KryptonColor var10, KryptonColor var11, double var12) {
        DrawExtras.jmo(var0, var2, var4, var6, var8, var8, var8, var8, var10, var11, var12);
    }

    public static KryptonColor bhv(KryptonColor var0, KryptonColor var1, float var2) {
        if (var2 < 0.0f) {
            var2 = 0.0f;
        } else if (var2 > 1.0f) {
            var2 = 1.0f;
        }
        int var3 = (int)((float)var0.kfl + (float)(var1.kfl - var0.kfl) * var2);
        int var4 = (int)((float)var0.smq + (float)(var1.smq - var0.smq) * var2);
        int var5 = (int)((float)var0.gx + (float)(var1.gx - var0.gx) * var2);
        int var6 = (int)((float)var0.qg + (float)(var1.qg - var0.qg) * var2);
        return new KryptonColor(var3, var4, var5, var6);
    }

    public static double qab(double var0, double var2, double var4, double var6, double var8, double var10) {
        if (var6 < var2 + var8) {
            double var14 = var2 + var8 - var6;
            return var0 + var8 - Math.sqrt(Math.max(0.0, var8 * var8 - var14 * var14));
        }
        if (var6 > var4 - var10) {
            double var12 = var6 - (var4 - var10);
            return var0 + var10 - Math.sqrt(Math.max(0.0, var10 * var10 - var12 * var12));
        }
        return var0;
    }

    public static double lfa(double var0, double var2, double var4, double var6, double var8, double var10) {
        if (var6 < var2 + var8) {
            double var14 = var2 + var8 - var6;
            return var0 - var8 + Math.sqrt(Math.max(0.0, var8 * var8 - var14 * var14));
        }
        if (var6 > var4 - var10) {
            double var12 = var6 - (var4 - var10);
            return var0 - var10 + Math.sqrt(Math.max(0.0, var10 * var10 - var12 * var12));
        }
        return var0;
    }
}

