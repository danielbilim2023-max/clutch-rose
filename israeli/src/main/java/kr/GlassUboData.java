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
import kr.KryptonColor;
import net.minecraft.class_11280;

public class GlassUboData
implements class_11280.class_11281 {
    public float sto;
    public float wo;
    public float ljs;
    public float gdj;
    public float amx;
    public float gwt;
    public float ifj;
    public float agn;
    public KryptonColor sji;
    public KryptonColor rax;
    public KryptonColor tgl;
    public float ga;
    public float cju;
    public float hml;
    public float hua;

    public void method_71104(ByteBuffer var1) {
        Std140Builder.intoBuffer((ByteBuffer)var1).putVec4(this.sto, this.wo, this.ljs, this.gdj).putVec4(this.amx, this.gwt, this.ifj, this.agn).putVec4((float)this.sji.kfl / 255.0f, (float)this.sji.smq / 255.0f, (float)this.sji.gx / 255.0f, (float)this.sji.qg / 255.0f).putVec4((float)this.rax.kfl / 255.0f, (float)this.rax.smq / 255.0f, (float)this.rax.gx / 255.0f, (float)this.rax.qg / 255.0f).putVec4((float)this.tgl.kfl / 255.0f, (float)this.tgl.smq / 255.0f, (float)this.tgl.gx / 255.0f, (float)this.tgl.qg / 255.0f).putVec4(this.ga, this.cju, this.hml, this.hua);
    }

    public boolean equals(Object var1) {
        return false;
    }
}

