/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.Std140Builder
 *  net.minecraft.class_11280$class_11281
 */
package kr;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;

public class BlurUboData
implements class_11280.class_11281 {
    public float vbqg;
    public float dsl;
    public float reo;

    public void method_71104(ByteBuffer var1) {
        Std140Builder.intoBuffer((ByteBuffer)var1).putVec2(this.vbqg, this.dsl).putFloat(this.reo);
    }

    public boolean equals(Object var1) {
        return false;
    }
}

