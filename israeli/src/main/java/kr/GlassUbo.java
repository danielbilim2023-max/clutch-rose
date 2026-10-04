/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.buffers.Std140SizeCalculator
 *  net.minecraft.class_11280
 *  net.minecraft.class_11280$class_11281
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import kr.GlassUboData;
import kr.KryptonColor;
import net.minecraft.class_11280;

public class GlassUbo {
    public static int aa;
    public static GlassUboData gzz;
    public static class_11280 gq;

    public static void ny() {
        gq.method_71100();
    }

    public static GpuBufferSlice cgk(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, KryptonColor var8, KryptonColor var9, KryptonColor var10, float var11, float var12, float var13, boolean var14) {
        GlassUbo.gzz.sto = var0;
        GlassUbo.gzz.wo = var1;
        GlassUbo.gzz.ljs = var2;
        GlassUbo.gzz.gdj = var3;
        GlassUbo.gzz.amx = var4;
        GlassUbo.gzz.gwt = var5;
        GlassUbo.gzz.ifj = var6;
        GlassUbo.gzz.agn = var7;
        GlassUbo.gzz.sji = var8;
        GlassUbo.gzz.rax = var9;
        GlassUbo.gzz.tgl = var10;
        GlassUbo.gzz.ga = var11;
        GlassUbo.gzz.cju = var12;
        GlassUbo.gzz.hml = var13;
        GlassUbo.gzz.hua = var14 ? 1.0f : 0.0f;
        return gq.method_71102((class_11280.class_11281)gzz);
    }

    static {
        class_11280 var10000;
        aa = new Std140SizeCalculator().putVec4().putVec4().putVec4().putVec4().putVec4().putVec4().get();
        gzz = new GlassUboData();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Krypton - Glass UBO");
        gq = var10000 = new class_11280("Krypton - Glass UBO", aa, 256);
    }
}

