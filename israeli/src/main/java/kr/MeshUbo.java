/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.buffers.Std140SizeCalculator
 *  net.minecraft.class_11280
 *  net.minecraft.class_11280$class_11281
 *  org.joml.Matrix4f
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import kr.MeshUboData;
import net.minecraft.class_11280;
import org.joml.Matrix4f;

public class MeshUbo {
    public static int aa;
    public static MeshUboData vfy;
    public static class_11280 gq;

    public static void axww() {
        gq.method_71100();
    }

    public static GpuBufferSlice ukx(Matrix4f var0, Matrix4f var1) {
        MeshUbo.vfy.zl = var0;
        MeshUbo.vfy.vtb = var1;
        return gq.method_71102((class_11280.class_11281)vfy);
    }

    static {
        class_11280 var10000;
        aa = new Std140SizeCalculator().putMat4f().putMat4f().get();
        vfy = new MeshUboData();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Krypton - Mesh UBO");
        gq = var10000 = new class_11280("Krypton - Mesh UBO", aa, 512);
    }
}

