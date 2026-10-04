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
import kr.BlurUboData;
import net.minecraft.class_11280;

public class BlurUbo {
    public static int aa;
    public static BlurUboData ec;
    public static class_11280 gq;

    public static void tw() {
        gq.method_71100();
    }

    public static GpuBufferSlice ta(float var0, float var1, float var2) {
        BlurUbo.ec.vbqg = var0;
        BlurUbo.ec.dsl = var1;
        BlurUbo.ec.reo = var2;
        return gq.method_71102((class_11280.class_11281)ec);
    }

    static {
        class_11280 var10000;
        aa = new Std140SizeCalculator().putVec2().putFloat().get();
        ec = new BlurUboData();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Krypton - Blur UBO");
        gq = var10000 = new class_11280("Krypton - Blur UBO", aa, 64);
    }
}

