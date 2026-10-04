/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_10366
 *  net.minecraft.class_11278
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package kr;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.krypton.mixin.ProjectionMatrix2Accessor;
import kr.DirectionUtil;
import kr.EffectChain;
import kr.EspStyle;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.VertexBuilder;
import net.minecraft.class_10366;
import net.minecraft.class_11278;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class RenderState {
    public static Matrix4f rpq;
    public static Matrix4f wpj;
    public static class_11278 pta;
    public static Matrix4f vtb;
    public static Vector4f rnn;
    public static class_243 oeg;
    public static boolean nnb;
    public VertexBuilder rb;
    public VertexBuilder sqq;
    public RenderPipeline obe;
    public RenderPipeline lume;
    private static final Vector3f mykyOut;

    public RenderState(RenderPipeline var1, RenderPipeline var2) {
        this.rb = new VertexBuilder(var1);
        this.sqq = new VertexBuilder(var2);
        this.obe = var1;
        this.lume = var2;
    }

    public static void sf() {
        float var0 = KryptonClient.lr.method_22683().method_4489();
        float var1 = KryptonClient.lr.method_22683().method_4506();
        RenderSystem.setProjectionMatrix((GpuBufferSlice)pta.method_71092(var0, var1), (class_10366)class_10366.field_54953);
        rpq.set((Matrix4fc)((ProjectionMatrix2Accessor)pta).krypton$callGetMatrix(var0, var1));
        nnb = false;
    }

    public static void win() {
        float var0 = KryptonClient.lr.method_22683().method_4489() / KryptonClient.lr.method_22683().method_4495();
        float var1 = KryptonClient.lr.method_22683().method_4506() / KryptonClient.lr.method_22683().method_4495();
        RenderSystem.setProjectionMatrix((GpuBufferSlice)pta.method_71092(var0, var1), (class_10366)class_10366.field_54953);
        rpq.set((Matrix4fc)((ProjectionMatrix2Accessor)pta).krypton$callGetMatrix(var0, var1));
        nnb = true;
    }

    public static Vector3f myky(double var0, double var2, double var4) {
        class_243 var6 = KryptonClient.lr.field_1773.method_19418().method_71156();
        rnn.set((float)(var0 - var6.field_1352), (float)(var2 - var6.field_1351), (float)(var4 - var6.field_1350), 1.0f);
        rnn.mul((Matrix4fc)vtb);
        rnn.mul((Matrix4fc)wpj);
        if (RenderState.rnn.w <= 0.0f) {
            return null;
        }
        float var7 = 1.0f / RenderState.rnn.w;
        float var8 = RenderState.rnn.x * var7;
        float var9 = RenderState.rnn.y * var7;
        float var10 = KryptonClient.lr.method_22683().method_4495();
        float var11 = (var8 * 0.5f + 0.5f) * (float)KryptonClient.lr.method_22683().method_4489() / var10;
        float var12 = (1.0f - (var9 * 0.5f + 0.5f)) * (float)KryptonClient.lr.method_22683().method_4506() / var10;
        return mykyOut.set(var11, var12, RenderState.rnn.z * var7);
    }

    public static void kfv(Matrix4f var0, Matrix4f var1) {
        rpq.set((Matrix4fc)var0);
        wpj.set((Matrix4fc)var0);
        vtb.set((Matrix4fc)var1);
        Matrix4f var2 = new Matrix4f((Matrix4fc)var0).invert();
        Matrix4f var3 = new Matrix4f((Matrix4fc)var1).invert();
        Vector4f var4 = new Vector4f(0.0f, 0.0f, 0.0f, 1.0f).mul((Matrix4fc)var2).mul((Matrix4fc)var3);
        var4.div(var4.w);
        class_243 var5 = KryptonClient.lr.field_1773.method_19418().method_71156();
        oeg = new class_243(var5.field_1352 + (double)var4.x, var5.field_1351 + (double)var4.y, var5.field_1350 + (double)var4.z);
    }

    public void htr() {
        this.rb.zag();
        this.sqq.zag();
    }

    public void otr(class_4587 var1) {
        EffectChain.hxu().yc(class_310.method_1551().method_1522()).hi(this.obe).xq(this.rb, var1).jg();
        EffectChain.hxu().yc(class_310.method_1551().method_1522()).hi(this.lume).xq(this.sqq, var1).jg();
    }

    public void fzs(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13, KryptonColor var14) {
        this.rb.nc();
        this.rb.rlw(this.rb.gqf(var1, var3, var5).arf(var13).zea(), this.rb.gqf(var7, var9, var11).arf(var14).zea());
    }

    public void aen(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13) {
        this.fzs(var1, var3, var5, var7, var9, var11, var13, var13);
    }

    public void kcp(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13, int var14) {
        this.rb.fyg(8, 24);
        int var15 = this.rb.gqf(var1, var3, var5).arf(var13).zea();
        int var16 = this.rb.gqf(var1, var3, var11).arf(var13).zea();
        int var17 = this.rb.gqf(var7, var3, var5).arf(var13).zea();
        int var18 = this.rb.gqf(var7, var3, var11).arf(var13).zea();
        int var19 = this.rb.gqf(var1, var9, var5).arf(var13).zea();
        int var20 = this.rb.gqf(var1, var9, var11).arf(var13).zea();
        int var21 = this.rb.gqf(var7, var9, var5).arf(var13).zea();
        int var22 = this.rb.gqf(var7, var9, var11).arf(var13).zea();
        if (var14 == 0) {
            this.rb.rlw(var15, var19);
            this.rb.rlw(var16, var20);
            this.rb.rlw(var17, var21);
            this.rb.rlw(var18, var22);
            this.rb.rlw(var15, var16);
            this.rb.rlw(var17, var18);
            this.rb.rlw(var15, var17);
            this.rb.rlw(var16, var18);
            this.rb.rlw(var19, var20);
            this.rb.rlw(var21, var22);
            this.rb.rlw(var19, var21);
            this.rb.rlw(var20, var22);
        } else {
            if (DirectionUtil.fcx(var14, (byte)32) && DirectionUtil.fcx(var14, (byte)8)) {
                this.rb.rlw(var15, var19);
            }
            if (DirectionUtil.fcx(var14, (byte)32) && DirectionUtil.fcx(var14, (byte)16)) {
                this.rb.rlw(var16, var20);
            }
            if (DirectionUtil.fcx(var14, (byte)64) && DirectionUtil.fcx(var14, (byte)8)) {
                this.rb.rlw(var17, var21);
            }
            if (DirectionUtil.fcx(var14, (byte)64) && DirectionUtil.fcx(var14, (byte)16)) {
                this.rb.rlw(var18, var22);
            }
            if (DirectionUtil.fcx(var14, (byte)32) && DirectionUtil.fcx(var14, (byte)4)) {
                this.rb.rlw(var15, var16);
            }
            if (DirectionUtil.fcx(var14, (byte)64) && DirectionUtil.fcx(var14, (byte)4)) {
                this.rb.rlw(var17, var18);
            }
            if (DirectionUtil.fcx(var14, (byte)8) && DirectionUtil.fcx(var14, (byte)4)) {
                this.rb.rlw(var15, var17);
            }
            if (DirectionUtil.fcx(var14, (byte)16) && DirectionUtil.fcx(var14, (byte)4)) {
                this.rb.rlw(var16, var18);
            }
            if (DirectionUtil.fcx(var14, (byte)32) && DirectionUtil.fcx(var14, (byte)2)) {
                this.rb.rlw(var19, var20);
            }
            if (DirectionUtil.fcx(var14, (byte)64) && DirectionUtil.fcx(var14, (byte)2)) {
                this.rb.rlw(var21, var22);
            }
            if (DirectionUtil.fcx(var14, (byte)8) && DirectionUtil.fcx(var14, (byte)2)) {
                this.rb.rlw(var19, var21);
            }
            if (DirectionUtil.fcx(var14, (byte)16) && DirectionUtil.fcx(var14, (byte)2)) {
                this.rb.rlw(var20, var22);
            }
        }
    }

    public void qn(int var1, int var2, int var3, KryptonColor var4, int var5) {
        this.kcp(var1, var2, var3, var1 + 1, var2 + 1, var3 + 1, var4, var5);
    }

    public void jtg(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19, double var21, double var23, KryptonColor var25, KryptonColor var26, KryptonColor var27, KryptonColor var28) {
        this.sqq.asd();
        this.sqq.uhx(this.sqq.gqf(var1, var3, var5).arf(var28).zea(), this.sqq.gqf(var7, var9, var11).arf(var25).zea(), this.sqq.gqf(var13, var15, var17).arf(var26).zea(), this.sqq.gqf(var19, var21, var23).arf(var27).zea());
    }

    public void mmj(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19, double var21, double var23, KryptonColor var25) {
        this.jtg(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var25, var25, var25);
    }

    public void tep(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13) {
        this.mmj(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13);
    }

    public void gvb(double var1, double var3, double var5, double var7, double var9, KryptonColor var11) {
        this.mmj(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11);
    }

    public void nk(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13, KryptonColor var14) {
        this.jtg(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var13, var14, var14);
    }

    public void uem(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19, double var21, double var23, KryptonColor var25, KryptonColor var26, EspStyle var27) {
        if (var27.qg()) {
            this.rb.fyg(4, 8);
            int var28 = this.rb.gqf(var1, var3, var5).arf(var26).zea();
            int var29 = this.rb.gqf(var7, var9, var11).arf(var26).zea();
            int var30 = this.rb.gqf(var13, var15, var17).arf(var26).zea();
            int var31 = this.rb.gqf(var19, var21, var23).arf(var26).zea();
            this.rb.rlw(var28, var29);
            this.rb.rlw(var29, var30);
            this.rb.rlw(var30, var31);
            this.rb.rlw(var31, var28);
        }
        if (var27.bhr()) {
            this.mmj(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
        }
    }

    public void rvr(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13, KryptonColor var14, EspStyle var15) {
        this.uem(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var14, var15);
    }

    public void hx(double var1, double var3, double var5, double var7, double var9, KryptonColor var11, KryptonColor var12, EspStyle var13) {
        this.uem(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11, var12, var13);
    }

    public void rcj(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13, int var14) {
        this.sqq.fyg(8, 36);
        int var15 = this.sqq.gqf(var1, var3, var5).arf(var13).zea();
        int var16 = this.sqq.gqf(var1, var3, var11).arf(var13).zea();
        int var17 = this.sqq.gqf(var7, var3, var5).arf(var13).zea();
        int var18 = this.sqq.gqf(var7, var3, var11).arf(var13).zea();
        int var19 = this.sqq.gqf(var1, var9, var5).arf(var13).zea();
        int var20 = this.sqq.gqf(var1, var9, var11).arf(var13).zea();
        int var21 = this.sqq.gqf(var7, var9, var5).arf(var13).zea();
        int var22 = this.sqq.gqf(var7, var9, var11).arf(var13).zea();
        if (var14 == 0) {
            this.sqq.uhx(var15, var16, var20, var19);
            this.sqq.uhx(var17, var21, var22, var18);
            this.sqq.uhx(var15, var19, var21, var17);
            this.sqq.uhx(var16, var18, var22, var20);
            this.sqq.uhx(var15, var17, var18, var16);
            this.sqq.uhx(var19, var20, var22, var21);
        } else {
            if (DirectionUtil.fcx(var14, (byte)32)) {
                this.sqq.uhx(var15, var16, var20, var19);
            }
            if (DirectionUtil.fcx(var14, (byte)64)) {
                this.sqq.uhx(var17, var21, var22, var18);
            }
            if (DirectionUtil.fcx(var14, (byte)8)) {
                this.sqq.uhx(var15, var19, var21, var17);
            }
            if (DirectionUtil.fcx(var14, (byte)16)) {
                this.sqq.uhx(var16, var18, var22, var20);
            }
            if (DirectionUtil.fcx(var14, (byte)4)) {
                this.sqq.uhx(var15, var17, var18, var16);
            }
            if (DirectionUtil.fcx(var14, (byte)2)) {
                this.sqq.uhx(var19, var20, var22, var21);
            }
        }
    }

    public void jr(int var1, int var2, int var3, KryptonColor var4, int var5) {
        this.rcj(var1, var2, var3, var1 + 1, var2 + 1, var3 + 1, var4, var5);
    }

    public void vqo(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13, KryptonColor var14, EspStyle var15, int var16) {
        if (var15.qg()) {
            this.kcp(var1, var3, var5, var7, var9, var11, var14, var16);
        }
        if (var15.bhr()) {
            this.rcj(var1, var3, var5, var7, var9, var11, var13, var16);
        }
    }

    public void sqd(class_2338 var1, KryptonColor var2, KryptonColor var3, EspStyle var4, int var5) {
        if (var4.qg()) {
            this.kcp(var1.method_10263(), var1.method_10264(), var1.method_10260(), var1.method_10263() + 1, var1.method_10264() + 1, var1.method_10260() + 1, var3, var5);
        }
        if (var4.bhr()) {
            this.rcj(var1.method_10263(), var1.method_10264(), var1.method_10260(), var1.method_10263() + 1, var1.method_10264() + 1, var1.method_10260() + 1, var2, var5);
        }
    }

    public void tqic(class_238 var1, KryptonColor var2, KryptonColor var3, EspStyle var4, int var5) {
        if (var4.qg()) {
            this.kcp(var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1324, var3, var5);
        }
        if (var4.bhr()) {
            this.rcj(var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1324, var2, var5);
        }
    }

    static {
        class_11278 var10000;
        rpq = new Matrix4f();
        wpj = new Matrix4f();
        mykyOut = new Vector3f();
        boolean var10002 = false;
        StringBuilder var10003 = new StringBuilder("krypton-projection-matrix");
        pta = var10000 = new class_11278("krypton-projection-matrix", -10.0f, 100.0f, true);
        vtb = new Matrix4f();
        rnn = new Vector4f();
        nnb = true;
    }
}

