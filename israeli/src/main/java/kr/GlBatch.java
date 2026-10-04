/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.class_12137
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_3532
 */
package kr;

import com.mojang.blaze3d.textures.GpuTextureView;
import kr.EffectChain;
import kr.KryptonColor;
import kr.RenderPipelines;
import kr.Vec2;
import kr.VertexBuilder;
import net.minecraft.class_12137;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;

public class GlBatch {
    public static GlBatch so;
    public static GlBatch tug;
    public VertexBuilder sqq;
    public VertexBuilder rb;
    public boolean djk;
    public boolean ron = false;

    public GlBatch(boolean var1) {
        this.djk = var1;
        this.sqq = new VertexBuilder(var1 ? RenderPipelines.nl : RenderPipelines.mfh);
        this.rb = new VertexBuilder(RenderPipelines.qkn);
    }

    public static void smv() {
        so = new GlBatch(false);
        tug = new GlBatch(true);
    }

    public static void scl(double var0, double var2, double var4, double var6, int var8) {
        KryptonColor var9 = new KryptonColor(var8);
        if (var9.qg != 0) {
            boolean var10 = so.bsw();
            if (!var10) {
                so.ceb();
            }
            so.ejsz(var0, var2, var4 - var0, var6 - var2, var9);
            if (!var10) {
                so.xrk();
            }
        }
    }

    public static void tia(double var0, double var2, double var4, double var6, KryptonColor var8) {
        GlBatch.scl(var0, var2, var4, var6, var8.lil());
    }

    public static void amr(class_332 var0, KryptonColor var1, double var2, double var4, double var6, double var8, double var10) {
        GlBatch.vsp(var0, var1, var2, var4, var6, var8, var10, var10, var10, var10);
    }

    public static void vsp(class_332 var0, KryptonColor var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
        if (var1.qg != 0) {
            if (var6 < var2) {
                double var18 = var2;
                var2 = var6;
                var6 = var18;
            }
            if (var8 < var4) {
                double var41 = var4;
                var4 = var8;
                var8 = var41;
            }
            double var42 = var6 - var2;
            double var20 = var8 - var4;
            if (!(var42 <= 0.0) && !(var20 <= 0.0)) {
                double var22 = Math.min(var42, var20) / 2.0;
                var10 = GlBatch.rkk(var10, var22);
                var12 = GlBatch.rkk(var12, var22);
                var14 = GlBatch.rkk(var14, var22);
                var16 = GlBatch.rkk(var16, var22);
                KryptonColor var24 = new KryptonColor(var1.kfl, var1.smq, var1.gx, var1.qg);
                int var25 = (int)Math.ceil(var4);
                int var26 = (int)Math.floor(var8);
                boolean var27 = so.bsw();
                if (!var27) {
                    so.ceb();
                }
                for (int var28 = var25; var28 < var26; ++var28) {
                    double var29 = (double)var28 + 0.5;
                    double var31 = GlBatch.vev(var2, var4, var8, var29, var10, var14);
                    double var33 = GlBatch.cjj(var6, var4, var8, var29, var12, var16);
                    int var35 = (int)Math.ceil(var31);
                    int var36 = (int)Math.floor(var33);
                    if (var36 <= var35) continue;
                    so.ejsz(var35, var28, var36 - var35, 1.0, var24);
                }
                if (!var27) {
                    so.xrk();
                }
            }
        }
    }

    public static void rty(class_332 var0, KryptonColor var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18) {
        if (var1.qg != 0 && !(var18 <= 0.0)) {
            if (var6 < var2) {
                double var20 = var2;
                var2 = var6;
                var6 = var20;
            }
            if (var8 < var4) {
                double var68 = var4;
                var4 = var8;
                var8 = var68;
            }
            double var69 = var6 - var2;
            double var22 = var8 - var4;
            if (!(var69 <= 0.0) && !(var22 <= 0.0)) {
                var18 = Math.min(var18, Math.min(var69, var22) / 2.0);
                double var24 = Math.min(var69, var22) / 2.0;
                var10 = GlBatch.rkk(var10, var24);
                var12 = GlBatch.rkk(var12, var24);
                var14 = GlBatch.rkk(var14, var24);
                var16 = GlBatch.rkk(var16, var24);
                double var26 = var2 + var18;
                double var28 = var4 + var18;
                double var30 = var6 - var18;
                double var32 = var8 - var18;
                if (!(var30 <= var26) && !(var32 <= var28)) {
                    double var34 = Math.max(0.0, var10 - var18);
                    double var36 = Math.max(0.0, var12 - var18);
                    double var38 = Math.max(0.0, var14 - var18);
                    double var40 = Math.max(0.0, var16 - var18);
                    KryptonColor var42 = new KryptonColor(var1.kfl, var1.smq, var1.gx, var1.qg);
                    int var43 = (int)Math.ceil(var4);
                    int var44 = (int)Math.floor(var8);
                    int var45 = (int)Math.ceil(var28);
                    int var46 = (int)Math.floor(var32);
                    boolean var47 = so.bsw();
                    if (!var47) {
                        so.ceb();
                    }
                    for (int var48 = var43; var48 < var44; ++var48) {
                        double var49 = (double)var48 + 0.5;
                        double var51 = GlBatch.vev(var2, var4, var8, var49, var10, var14);
                        double var53 = GlBatch.cjj(var6, var4, var8, var49, var12, var16);
                        int var55 = (int)Math.ceil(var51);
                        int var56 = (int)Math.floor(var53);
                        if (var56 <= var55) continue;
                        if (var48 >= var45 && var48 < var46) {
                            double var57 = GlBatch.vev(var26, var28, var32, var49, var34, var38);
                            double var59 = GlBatch.cjj(var30, var28, var32, var49, var36, var40);
                            int var61 = (int)Math.ceil(var57);
                            int var62 = (int)Math.floor(var59);
                            if (var61 > var55) {
                                so.ejsz(var55, var48, Math.min(var61, var56) - var55, 1.0, var42);
                            }
                            if (var56 <= var62) continue;
                            so.ejsz(Math.max(var62, var55), var48, var56 - Math.max(var62, var55), 1.0, var42);
                            continue;
                        }
                        so.ejsz(var55, var48, var56 - var55, 1.0, var42);
                    }
                    if (!var47) {
                        so.xrk();
                    }
                } else {
                    GlBatch.vsp(var0, var1, var2, var4, var6, var8, var10, var12, var14, var16);
                }
            }
        }
    }

    public static void chs(class_332 var0, KryptonColor var1, double var2, double var4, double var6) {
        if (var1.qg != 0 && !(var6 <= 0.0)) {
            KryptonColor var8 = new KryptonColor(var1.kfl, var1.smq, var1.gx, var1.qg);
            int var9 = (int)Math.ceil(var4 - var6);
            int var10 = (int)Math.floor(var4 + var6);
            double var11 = var6 * var6;
            boolean var13 = so.bsw();
            if (!var13) {
                so.ceb();
            }
            for (int var14 = var9; var14 < var10; ++var14) {
                double var15 = (double)var14 + 0.5 - var4;
                double var17 = var11 - var15 * var15;
                if (var17 <= 0.0) continue;
                double var19 = Math.sqrt(var17);
                int var21 = (int)Math.ceil(var2 - var19);
                int var22 = (int)Math.floor(var2 + var19);
                if (var22 <= var21) continue;
                so.ejsz(var21, var14, var22 - var21, 1.0, var8);
            }
            if (!var13) {
                so.xrk();
            }
        }
    }

    public static void uiw(class_332 var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
        int var18 = var1 >> 24 & 0xFF;
        if (var18 != 0) {
            if (var6 < var2) {
                double var19 = var2;
                var2 = var6;
                var6 = var19;
            }
            if (var8 < var4) {
                double var45 = var4;
                var4 = var8;
                var8 = var45;
            }
            double var46 = var6 - var2;
            double var21 = var8 - var4;
            if (!(var46 <= 0.0) && !(var21 <= 0.0)) {
                double var23 = Math.min(var46, var21) / 2.0;
                var10 = GlBatch.rkk(var10, var23);
                var12 = GlBatch.rkk(var12, var23);
                var14 = GlBatch.rkk(var14, var23);
                var16 = GlBatch.rkk(var16, var23);
                int var25 = var1 >> 16 & 0xFF;
                int var26 = var1 >> 8 & 0xFF;
                int var27 = var1 & 0xFF;
                KryptonColor var28 = new KryptonColor(var25, var26, var27, var18);
                int var29 = (int)Math.ceil(var4);
                int var30 = (int)Math.floor(var8);
                boolean var31 = so.bsw();
                if (!var31) {
                    so.ceb();
                }
                for (int var32 = var29; var32 < var30; ++var32) {
                    double var33 = (double)var32 + 0.5;
                    double var35 = GlBatch.vev(var2, var4, var8, var33, var10, var14);
                    double var37 = GlBatch.cjj(var6, var4, var8, var33, var12, var16);
                    int var39 = (int)Math.ceil(var35);
                    int var40 = (int)Math.floor(var37);
                    if (var40 <= var39) continue;
                    so.ejsz(var39, var32, var40 - var39, 1.0, var28);
                }
                if (!var31) {
                    so.xrk();
                }
            }
        }
    }

    public static void mhq(class_332 var0, int var1, double var2, double var4, double var6) {
        int var8 = var1 >> 24 & 0xFF;
        if (var8 != 0 && !(var6 <= 0.0)) {
            int var9 = var1 >> 16 & 0xFF;
            int var10 = var1 >> 8 & 0xFF;
            int var11 = var1 & 0xFF;
            KryptonColor var12 = new KryptonColor(var9, var10, var11, var8);
            int var13 = (int)Math.ceil(var4 - var6);
            int var14 = (int)Math.floor(var4 + var6);
            double var15 = var6 * var6;
            boolean var17 = so.bsw();
            if (!var17) {
                so.ceb();
            }
            for (int var18 = var13; var18 < var14; ++var18) {
                double var19 = (double)var18 + 0.5 - var4;
                double var21 = var15 - var19 * var19;
                if (var21 <= 0.0) continue;
                double var23 = Math.sqrt(var21);
                int var25 = (int)Math.ceil(var2 - var23);
                int var26 = (int)Math.floor(var2 + var23);
                if (var26 <= var25) continue;
                so.ejsz(var25, var18, var26 - var25, 1.0, var12);
            }
            if (!var17) {
                so.xrk();
            }
        }
    }

    public static double vev(double var0, double var2, double var4, double var6, double var8, double var10) {
        if (var8 > 0.0 && var6 < var2 + var8) {
            double var20 = var0 + var8;
            double var21 = var2 + var8;
            double var22 = var6 - var21;
            double var23 = Math.sqrt(Math.max(0.0, var8 * var8 - var22 * var22));
            return var20 - var23;
        }
        if (var10 > 0.0 && var6 > var4 - var10) {
            double var12 = var0 + var10;
            double var14 = var4 - var10;
            double var16 = var6 - var14;
            double var18 = Math.sqrt(Math.max(0.0, var10 * var10 - var16 * var16));
            return var12 - var18;
        }
        return var0;
    }

    public static double cjj(double var0, double var2, double var4, double var6, double var8, double var10) {
        if (var8 > 0.0 && var6 < var2 + var8) {
            double var20 = var0 - var8;
            double var21 = var2 + var8;
            double var22 = var6 - var21;
            double var23 = Math.sqrt(Math.max(0.0, var8 * var8 - var22 * var22));
            return var20 + var23;
        }
        if (var10 > 0.0 && var6 > var4 - var10) {
            double var12 = var0 - var10;
            double var14 = var4 - var10;
            double var16 = var6 - var14;
            double var18 = Math.sqrt(Math.max(0.0, var10 * var10 - var16 * var16));
            return var12 + var18;
        }
        return var0;
    }

    public static double rkk(double var0, double var2) {
        return Double.isNaN(var0) ? 0.0 : class_3532.method_15350((double)var0, (double)0.0, (double)var2);
    }

    public void kik(double var1) {
        this.sqq.htv = var1;
    }

    public void ceb() {
        this.sqq.zag();
        this.rb.zag();
    }

    public void kgk() {
        this.sqq.zfy();
        this.rb.zfy();
    }

    public void mxl() {
        this.ron = true;
        this.ceb();
    }

    public void svl() {
        this.ron = false;
        this.xrk();
    }

    public boolean bsw() {
        return this.ron;
    }

    public void xrk() {
        this.fgk(null, null, null);
    }

    public void kli(GpuTextureView var1, class_12137 var2) {
        if (!this.djk) {
            boolean var5 = false;
            StringBuilder var10 = new StringBuilder("Tried to render with a texture with a non-textured Renderer2D");
            IllegalStateException var10000 = new IllegalStateException("Tried to render with a texture with a non-textured Renderer2D");
            throw var10000;
        }
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("u_Texture");
        this.fgk("u_Texture", var1, var2);
    }

    public void fgk(String var1, GpuTextureView var2, class_12137 var3) {
        if (this.rb.qsw()) {
            this.rb.zfy();
        }
        if (this.sqq.qsw()) {
            this.sqq.zfy();
        }
        EffectChain.hxu().yc(class_310.method_1551().method_1522()).hi(RenderPipelines.qkn).v(this.rb).jg();
        EffectChain.hxu().yc(class_310.method_1551().method_1522()).hi(this.djk ? RenderPipelines.nl : RenderPipelines.mfh).v(this.sqq).h(var1, var2, var3).jg();
    }

    public void hjs(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13) {
        this.sqq.hks();
        this.sqq.jj(this.sqq.dky(var1, var3).arf(var13).zea(), this.sqq.dky(var5, var7).arf(var13).zea(), this.sqq.dky(var9, var11).arf(var13).zea());
    }

    public void xxr(double var1, double var3, double var5, double var7, KryptonColor var9) {
        this.rb.nc();
        this.rb.rlw(this.rb.dky(var1, var3).arf(var9).zea(), this.rb.dky(var5, var7).arf(var9).zea());
    }

    public void skq(double var1, double var3, double var5, double var7, KryptonColor var9) {
        this.rb.fyg(4, 8);
        int var10 = this.rb.dky(var1, var3).arf(var9).zea();
        int var11 = this.rb.dky(var1, var3 + var7).arf(var9).zea();
        int var12 = this.rb.dky(var1 + var5, var3 + var7).arf(var9).zea();
        int var13 = this.rb.dky(var1 + var5, var3).arf(var9).zea();
        this.rb.rlw(var10, var11);
        this.rb.rlw(var11, var12);
        this.rb.rlw(var12, var13);
        this.rb.rlw(var13, var10);
    }

    public void yil(double var1, double var3, double var5, double var7, KryptonColor var9, KryptonColor var10, KryptonColor var11, KryptonColor var12) {
        this.sqq.asd();
        this.sqq.uhx(this.sqq.dky(var1, var3).arf(var9).zea(), this.sqq.dky(var1, var3 + var7).arf(var12).zea(), this.sqq.dky(var1 + var5, var3 + var7).arf(var11).zea(), this.sqq.dky(var1 + var5, var3).arf(var10).zea());
    }

    public void ejsz(double var1, double var3, double var5, double var7, KryptonColor var9) {
        this.yil(var1, var3, var5, var7, var9, var9, var9, var9);
    }

    public void nyc(double var1, double var3, double var5, double var7, KryptonColor var9) {
        this.sqq.asd();
        this.sqq.uhx(this.sqq.dky(var1, var3).dky(0.0, 0.0).arf(var9).zea(), this.sqq.dky(var1, var3 + var7).dky(0.0, 1.0).arf(var9).zea(), this.sqq.dky(var1 + var5, var3 + var7).dky(1.0, 1.0).arf(var9).zea(), this.sqq.dky(var1 + var5, var3).dky(1.0, 0.0).arf(var9).zea());
    }

    public void rfi(double var1, double var3, double var5, double var7, Vec2 var9, KryptonColor var10) {
        this.sqq.asd();
        this.sqq.uhx(this.sqq.dky(var1, var3).dky(var9.oqw, var9.dtj).arf(var10).zea(), this.sqq.dky(var1, var3 + var7).dky(var9.oqw, var9.xqgr).arf(var10).zea(), this.sqq.dky(var1 + var5, var3 + var7).dky(var9.lpa, var9.xqgr).arf(var10).zea(), this.sqq.dky(var1 + var5, var3).dky(var9.lpa, var9.dtj).arf(var10).zea());
    }

    public void ucz(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, KryptonColor var19) {
        this.sqq.asd();
        double var20 = Math.toRadians(var9);
        double var22 = Math.cos(var20);
        double var24 = Math.sin(var20);
        double var26 = var1 + var5 / 2.0;
        double var28 = var3 + var7 / 2.0;
        double var30 = (var1 - var26) * var22 - (var3 - var28) * var24 + var26;
        double var32 = (var3 - var28) * var22 + (var1 - var26) * var24 + var28;
        int var34 = this.sqq.dky(var30, var32).dky(var11, var13).arf(var19).zea();
        double var35 = (var1 - var26) * var22 - (var3 + var7 - var28) * var24 + var26;
        double var37 = (var3 + var7 - var28) * var22 + (var1 - var26) * var24 + var28;
        int var39 = this.sqq.dky(var35, var37).dky(var11, var17).arf(var19).zea();
        double var40 = (var1 + var5 - var26) * var22 - (var3 + var7 - var28) * var24 + var26;
        double var42 = (var3 + var7 - var28) * var22 + (var1 + var5 - var26) * var24 + var28;
        int var44 = this.sqq.dky(var40, var42).dky(var15, var17).arf(var19).zea();
        double var45 = (var1 + var5 - var26) * var22 - (var3 - var28) * var24 + var26;
        double var47 = (var3 - var28) * var22 + (var1 + var5 - var26) * var24 + var28;
        int var49 = this.sqq.dky(var45, var47).dky(var15, var13).arf(var19).zea();
        this.sqq.uhx(var34, var39, var44, var49);
    }

    public void ioi(double var1, double var3, double var5, double var7, double var9, Vec2 var11, KryptonColor var12) {
        this.ucz(var1, var3, var5, var7, var9, var11.oqw, var11.dtj, var11.lpa, var11.xqgr, var12);
    }
}

