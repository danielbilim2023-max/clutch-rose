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
import kr.BlurTexture;
import kr.CustomVertexFormats;
import kr.EffectChain;
import kr.GlassUbo;
import kr.KryptonColor;
import kr.RenderPipelines;
import kr.VertexBuilder;
import net.minecraft.class_310;
import net.minecraft.class_332;

public class DrawHelper {
    public static KryptonColor uol = new KryptonColor(18, 18, 22, 180);
    public static KryptonColor fkx = new KryptonColor(255, 255, 255, 140);
    public static KryptonColor cm = new KryptonColor(255, 255, 255, 25);
    public static int zhr = 4;
    public static float ixd = 4.0f;
    public static VertexBuilder zx;
    private static int diagCount;

    public static void jqv(class_332 var0, double var1, double var3, double var5, double var7, double var9) {
        DrawHelper.vrx(var0, var1, var3, var5, var7, var9, var9, var9, var9, uol, fkx, cm, 2.0, true);
    }

    public static void bnq(class_332 var0, double var1, double var3, double var5, double var7, double var9, KryptonColor var11) {
        DrawHelper.vrx(var0, var1, var3, var5, var7, var9, var9, var9, var9, var11, fkx, cm, 2.0, true);
    }

    public static void vrx(class_332 var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, KryptonColor var17, KryptonColor var18, KryptonColor var19, double var20, boolean var22) {
        DrawHelper.gi(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var18, var19, var20, var22, false);
    }

    public static void vhu(class_332 var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, KryptonColor var17, KryptonColor var18, KryptonColor var19, double var20) {
        DrawHelper.gi(var0, var1, var3, var5, var7, var9, var11, var13, var15, var17, var18, var19, var20, true, true);
    }

    public static void gi(class_332 var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, KryptonColor var17, KryptonColor var18, KryptonColor var19, double var20, boolean var22, boolean var23) {
        if (var5 < var1) {
            double var24 = var1;
            var1 = var5;
            var5 = var24;
        }
        if (var7 < var3) {
            double var38 = var3;
            var3 = var7;
            var7 = var38;
        }
        double var39 = var5 - var1;
        double var26 = var7 - var3;
        if (!(var39 <= 0.0) && !(var26 <= 0.0)) {
            boolean var29;
            GpuTextureView var28 = null;
            if (var22) {
                GpuTextureView gpuTextureView = var28 = var23 ? BlurTexture.rdt() : BlurTexture.bbq(zhr, ixd);
            }
            if (var28 == null) {
                var28 = BlurTexture.fallback();
            }
            boolean bl = var29 = var28 != null;
            if (var28 == null) {
                var28 = BlurTexture.mn();
            }
            class_310 var30 = class_310.method_1551();
            float var31 = var30.method_1522().field_1482;
            float var32 = var30.method_1522().field_1481;
            if (!(var31 <= 0.0f) && !(var32 <= 0.0f)) {
                if (zx == null) {
                    zx = new VertexBuilder(CustomVertexFormats.qmk, VertexFormat.class_5596.field_27379, 4, 6);
                }
                zx.zag();
                int var33 = zx.dky(var1, var3).zea();
                int var34 = zx.dky(var1, var7).zea();
                int var35 = zx.dky(var5, var7).zea();
                int var36 = zx.dky(var5, var3).zea();
                zx.uhx(var33, var34, var35, var36);
                zx.zfy();
                if (diagCount < 40) {
                    ++diagCount;
                    StackTraceElement[] var40x = Thread.currentThread().getStackTrace();
                    String var41x = "?";
                    for (StackTraceElement var42x : var40x) {
                        String var43x = String.valueOf(var42x);
                        if (!var43x.contains("kr.Hud.") || var43x.contains("kr.Hud.pb(")) continue;
                        var41x = var43x;
                        break;
                    }
                    String var44x = BlurTexture.describe(var28);
                    System.err.println("[Krypton] glass draw#" + diagCount + " from=" + var41x + " rect=[" + var1 + "," + var3 + "," + var5 + "," + var7 + "] radii=[" + var9 + "," + var11 + "," + var13 + "," + var15 + "] tint=" + var17.kfl + "," + var17.smq + "," + var17.gx + "," + var17.qg + " rimW=" + var20 + " fb=" + var31 + "x" + var32 + " hasBlur=" + var29 + " tex=" + var44x + " viewNull=" + (var28 == null) + " nni=" + zx.nni());
                }
                GpuBufferSlice var37 = GlassUbo.cgk((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, (float)var11, (float)var13, (float)var15, var17, var18, var19, (float)var20, var31, var32, var29);
                if (var28 != null) {
                    EffectChain var10000 = EffectChain.hxu().yc(var30.method_1522()).hi(RenderPipelines.vrvh).v(zx);
                    boolean var10001 = false;
                    StringBuilder var10002 = new StringBuilder("GlassData");
                    var10000 = var10000.aq("GlassData", var37);
                    var10001 = false;
                    var10002 = new StringBuilder("u_BlurTex");
                    var10000.h("u_BlurTex", var28, BlurTexture.bkq()).jg();
                }
            }
        }
    }
}

