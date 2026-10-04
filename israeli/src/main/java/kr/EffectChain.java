/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.RenderPass
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5595
 *  net.minecraft.class_12137
 *  net.minecraft.class_243
 *  net.minecraft.class_276
 *  net.minecraft.class_3545
 *  net.minecraft.class_4587
 *  net.minecraft.class_9848
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.HashMap;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import kr.FullscreenQuad;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.MeshUbo;
import kr.RenderState;
import kr.VertexBuilder;
import net.minecraft.class_12137;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_3545;
import net.minecraft.class_4587;
import net.minecraft.class_9848;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;

public class EffectChain {
    public static EffectChain ek = new EffectChain();
    public static boolean jf;
    public HashMap<String, Object> ba = new HashMap();
    public HashMap<String, Object> hmb = new HashMap();
    public GpuTextureView cb;
    public GpuTextureView se;
    public KryptonColor wm;
    public RenderPipeline br;
    @Nullable
    public VertexBuilder zx;
    @Nullable
    public GpuBuffer aq;
    @Nullable
    public GpuBuffer r;
    public Matrix4f jq;

    public static EffectChain hxu() {
        if (!jf) {
            jf = true;
            return ek;
        }
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("Previous instance of MeshRenderer was not ended");
        IllegalStateException var10000 = new IllegalStateException("Previous instance of MeshRenderer was not ended");
        throw var10000;
    }

    public static void oiw() {
        class_243 var0 = KryptonClient.lr.field_1773.method_19418().method_71156();
        RenderSystem.getModelViewStack().translate(0.0f, (float)(-var0.field_1351), 0.0f);
    }

    public EffectChain cx(GpuTextureView var1, GpuTextureView var2) {
        this.cb = var1;
        this.se = var2;
        return this;
    }

    public EffectChain yc(class_276 var1) {
        this.cb = var1.method_71639();
        this.se = var1.method_71640();
        return this;
    }

    public EffectChain rg(KryptonColor var1) {
        this.wm = var1;
        return this;
    }

    public EffectChain hi(RenderPipeline var1) {
        this.br = var1;
        return this;
    }

    public EffectChain ye(GpuBuffer var1, GpuBuffer var2) {
        this.aq = var1;
        this.r = var2;
        return this;
    }

    public EffectChain v(VertexBuilder var1) {
        this.zx = var1;
        return this;
    }

    public EffectChain qm(VertexBuilder var1, Matrix4f var2) {
        this.zx = var1;
        return this.sk(var2);
    }

    public EffectChain xq(VertexBuilder var1, class_4587 var2) {
        this.zx = var1;
        return this.hq(var2);
    }

    public EffectChain sk(Matrix4f var1) {
        this.jq = var1;
        return this;
    }

    public EffectChain hq(class_4587 var1) {
        this.jq = var1.method_23760().method_23761();
        return this;
    }

    public EffectChain ey() {
        return this.ye(FullscreenQuad.tps, FullscreenQuad.xq);
    }

    public EffectChain aq(String var1, GpuBufferSlice var2) {
        this.ba.put(var1, var2);
        return this;
    }

    public EffectChain h(String var1, GpuTextureView var2, class_12137 var3) {
        if (var1 != null && var2 != null && var3 != null) {
            this.hmb.put(var1, new class_3545((Object)var2, (Object)var3));
        }
        return this;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void jg() {
        try {
            int var1;
            if (this.zx != null && this.zx.qsw()) {
                this.zx.zfy();
            }
            int n = this.zx != null ? this.zx.nni() : (var1 = (int)(this.r != null ? this.r.size() / 4L : -1L));
            if (var1 > 0) {
                if (RenderState.nnb || this.jq != null) {
                    RenderSystem.getModelViewStack().pushMatrix();
                }
                if (this.jq != null) {
                    RenderSystem.getModelViewStack().mul((Matrix4fc)this.jq);
                }
                if (RenderState.nnb) {
                    EffectChain.oiw();
                }
                GpuBuffer var2 = this.zx != null ? this.zx.oxq() : this.aq;
                GpuBuffer var3 = this.zx != null ? this.zx.voj() : this.r;
                OptionalInt var4 = this.wm != null ? OptionalInt.of(class_9848.method_61324((int)this.wm.qg, (int)this.wm.kfl, (int)this.wm.smq, (int)this.wm.gx)) : OptionalInt.empty();
                Matrix4f var5 = RenderState.rpq;
                Matrix4fStack var6 = RenderSystem.getModelViewStack();
                GpuBufferSlice var7 = MeshUbo.ukx(var5, (Matrix4f)var6);
                RenderPass var8 = this.se != null && this.br.wantsDepthTexture() ? RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> {
                    boolean var10000 = false;
                    StringBuilder var10001x = new StringBuilder("Krypton MeshRenderer");
                    return "Krypton MeshRenderer";
                }, this.cb, var4, this.se, OptionalDouble.empty()) : RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> {
                    boolean var10000 = false;
                    StringBuilder var10001x = new StringBuilder("Krypton MeshRenderer");
                    return "Krypton MeshRenderer";
                }, this.cb, var4);
                var8.setPipeline(this.br);
                boolean var10001 = false;
                StringBuilder var10002 = new StringBuilder("MeshData");
                var8.setUniform("MeshData", var7);
                for (String var10 : this.ba.keySet()) {
                    var8.setUniform(var10, (GpuBufferSlice)this.ba.get(var10));
                }
                for (String var12 : this.hmb.keySet()) {
                    var8.bindTexture(var12, (GpuTextureView)((class_3545)this.hmb.get(var12)).method_15442(), (class_12137)((class_3545)this.hmb.get(var12)).method_15441());
                }
                var8.setVertexBuffer(0, var2);
                var8.setIndexBuffer(var3, VertexFormat.class_5595.field_27373);
                var8.drawIndexed(0, 0, var1, 1);
                var8.close();
                if (RenderState.nnb || this.jq != null) {
                    RenderSystem.getModelViewStack().popMatrix();
                }
            }
        }
        finally {
            this.cb = null;
            this.se = null;
            this.wm = null;
            this.br = null;
            this.zx = null;
            this.aq = null;
            this.r = null;
            this.jq = null;
            this.ba.clear();
            this.hmb.clear();
            jf = false;
        }
    }
}

