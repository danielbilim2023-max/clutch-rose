/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.Std140Builder
 *  net.minecraft.class_11280$class_11281
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package kr;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class MeshUboData
implements class_11280.class_11281 {
    public Matrix4f zl;
    public Matrix4f vtb;

    public void method_71104(ByteBuffer var1) {
        Std140Builder.intoBuffer((ByteBuffer)var1).putMat4f((Matrix4fc)this.zl).putMat4f((Matrix4fc)this.vtb);
    }

    public boolean equals(Object var1) {
        return false;
    }
}

