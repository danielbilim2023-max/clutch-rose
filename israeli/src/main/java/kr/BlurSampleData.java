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

public class BlurSampleData
implements class_11280.class_11281 {
    public float sto;
    public float wo;
    public float ljs;
    public float gdj;
    public float amx;
    public float gwt;
    public float ifj;
    public float agn;
    public float cju;
    public float hml;
    public float mhf;

    public void method_71104(ByteBuffer var1) {
        Std140Builder.intoBuffer((ByteBuffer)var1).putVec4(this.sto, this.wo, this.ljs, this.gdj).putVec4(this.amx, this.gwt, this.ifj, this.agn).putVec4(this.cju, this.hml, this.mhf, 0.0f);
    }

    public boolean equals(Object var1) {
        return false;
    }
}

