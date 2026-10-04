/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import kr.BlurSampleUbo;
import kr.BlurTexture;
import kr.CustomVertexFormats;
import kr.EffectChain;
import kr.RenderPipelines;
import kr.VertexBuilder;
import net.minecraft.class_310;
import net.minecraft.class_332;

public class BlurRenderer {
    public static int zhr = 4;
    public static float ixd = 4.0f;
    public static VertexBuilder zx;

    public static void sqt(class_332 var0, double var1, double var3, double var5, double var7) {
        BlurRenderer.yes(var0, var1, var3, var5, var7, 0.0, 0.0, 0.0, 0.0, 1.0f, false);
    }

    public static void ytl(class_332 var0, double var1, double var3, double var5, double var7, double var9) {
        BlurRenderer.yes(var0, var1, var3, var5, var7, var9, var9, var9, var9, 1.0f, false);
    }

    public static void tef(class_332 var0, double var1, double var3, double var5, double var7, double var9, float var11) {
        BlurRenderer.yes(var0, var1, var3, var5, var7, var9, var9, var9, var9, var11, false);
    }

    public static void pir(class_332 var0, double var1, double var3, double var5, double var7, double var9, float var11) {
        BlurRenderer.yes(var0, var1, var3, var5, var7, var9, var9, var9, var9, var11, true);
    }

    public static void yes(class_332 var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, float var17, boolean var18) {
        if (var5 < var1) {
            double var19 = var1;
            var1 = var5;
            var5 = var19;
        }
        if (var7 < var3) {
            double var32 = var3;
            var3 = var7;
            var7 = var32;
        }
        double var33 = var5 - var1;
        double var21 = var7 - var3;
        if (!(var33 <= 0.0) && !(var21 <= 0.0)) {
            GpuTextureView var23;
            GpuTextureView gpuTextureView = var23 = var18 ? BlurTexture.rdt() : BlurTexture.bbq(zhr, ixd);
            if (var23 == null) {
                var23 = BlurTexture.fallback();
            }
            if (var23 != null) {
                class_310 var24 = class_310.method_1551();
                float var25 = var24.method_1522().field_1482;
                float var26 = var24.method_1522().field_1481;
                if (!(var25 <= 0.0f) && !(var26 <= 0.0f)) {
                    if (zx == null) {
                        zx = new VertexBuilder(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379, 4, 6);
                    }
                    zx.zag();
                    int var27 = zx.dky(var1, var3).zea();
                    int var28 = zx.dky(var1, var7).zea();
                    int var29 = zx.dky(var5, var7).zea();
                    int var30 = zx.dky(var5, var3).zea();
                    zx.uhx(var27, var28, var29, var30);
                    zx.zfy();
                    GpuBufferSlice var31 = BlurSampleUbo.kh((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, (float)var11, (float)var13, (float)var15, var25, var26, Math.max(0.0f, Math.min(1.0f, var17)));
                    EffectChain var10000 = EffectChain.hxu().yc(var24.method_1522()).hi(RenderPipelines.ngk).v(zx);
                    boolean var10001 = false;
                    StringBuilder var10002 = new StringBuilder("BlurSampleData");
                    var10000 = var10000.aq("BlurSampleData", var31);
                    var10001 = false;
                    var10002 = new StringBuilder("u_BlurTex");
                    var10000.h("u_BlurTex", var23, BlurTexture.bkq()).jg();
                }
            }
        }
    }
}

