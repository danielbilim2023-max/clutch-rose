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
import kr.BlurSampleData;
import net.minecraft.class_11280;

public class BlurSampleUbo {
    public static int aa;
    public static BlurSampleData vs;
    public static class_11280 gq;

    public static void kz() {
        gq.method_71100();
    }

    public static GpuBufferSlice kh(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
        BlurSampleUbo.vs.sto = var0;
        BlurSampleUbo.vs.wo = var1;
        BlurSampleUbo.vs.ljs = var2;
        BlurSampleUbo.vs.gdj = var3;
        BlurSampleUbo.vs.amx = var4;
        BlurSampleUbo.vs.gwt = var5;
        BlurSampleUbo.vs.ifj = var6;
        BlurSampleUbo.vs.agn = var7;
        BlurSampleUbo.vs.cju = var8;
        BlurSampleUbo.vs.hml = var9;
        BlurSampleUbo.vs.mhf = var10;
        return gq.method_71102((class_11280.class_11281)vs);
    }

    static {
        class_11280 var10000;
        aa = new Std140SizeCalculator().putVec4().putVec4().putVec4().get();
        vs = new BlurSampleData();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Krypton - BlurSample UBO");
        gq = var10000 = new class_11280("Krypton - BlurSample UBO", aa, 256);
    }
}

