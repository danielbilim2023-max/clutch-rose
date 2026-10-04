/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_1799
 *  net.minecraft.class_332
 *  org.joml.Matrix3x2fStack
 */
package kr;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import kr.FontBaker;
import kr.FontRenderer;
import kr.GlBatch;
import kr.KryptonClient;
import kr.KryptonColor;
import kr.RenderPassHook;
import kr.RenderState;
import kr.ScissorRect;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public class RenderContext {
    public static RenderContext wca = new RenderContext();
    public Deque xgz = new ArrayDeque();
    public List<Runnable> lbe = new ArrayList<Runnable>();
    public Deque hj = new ArrayDeque();
    public class_332 hx;
    public double yxx = 1.0;
    public boolean yty;
    public boolean at;

    public static void yrv(class_332 var0, class_1799 var1, int var2, int var3) {
        RenderContext.uhd(var0, var1, var2, var3, 1.0f, true);
    }

    public static void uhd(class_332 var0, class_1799 var1, int var2, int var3, float var4, boolean var5) {
        if (var1 != null && !var1.method_7960()) {
            Matrix3x2fStack var6 = var0.method_51448();
            var6.pushMatrix();
            if (var5) {
                var6.scale(1.0f / (float)KryptonClient.lr.method_22683().method_4495());
            }
            var6.scale(var4, var4);
            int var7 = (int)((float)var2 / var4);
            int var8 = (int)((float)var3 / var4);
            var0.method_51427(var1, var7, var8);
            var6.popMatrix();
        }
    }

    public static void kbj(class_332 var0, class_1799 var1, int var2, int var3, int var4, float var5) {
        if (var1 != null && !var1.method_7960()) {
            int var6 = (int)(16.0f * var5);
            int var7 = (var4 - var6) / 2;
            int var8 = (var4 - var6) / 2;
            RenderContext.uhd(var0, var1, var2 + var7, var3 + var8, var5, true);
        }
    }

    public void tne(class_332 var1) {
        if (this.at) {
            boolean var10002 = false;
            StringBuilder var10003 = new StringBuilder("GuiRenderer.begin() called while already active");
            IllegalStateException var10000 = new IllegalStateException("GuiRenderer.begin() called while already active");
            throw var10000;
        }
        this.hx = var1;
        this.at = true;
        this.yxx = 1.0;
        this.hj.clear();
        this.xgz.clear();
        this.yty = false;
        this.lbe.clear();
        RenderState.sf();
        FontRenderer.nkq().znx();
        GlBatch.so.mxl();
    }

    public void edi() {
        if (!this.at) {
            boolean var10002 = false;
            StringBuilder var10003 = new StringBuilder("GuiRenderer.end() called while not active");
            IllegalStateException var10000 = new IllegalStateException("GuiRenderer.end() called while not active");
            throw var10000;
        }
        while (!this.xgz.isEmpty()) {
            this.jia();
        }
        GlBatch.so.svl();
        for (Runnable var2 : this.lbe) {
            var2.run();
        }
        this.lbe.clear();
        FontRenderer.nkq().bj();
        RenderState.win();
        this.hx = null;
        this.at = false;
    }

    public class_332 sds() {
        return this.hx;
    }

    public void tmg(double var1) {
        this.hj.push(this.yxx);
        this.has(this.yxx * var1);
    }

    public void gy() {
        if (this.hj.isEmpty()) {
            this.has(1.0);
        } else {
            this.has((Double)this.hj.pop());
        }
    }

    public double nug() {
        return this.yxx;
    }

    public void has(double var1) {
        this.yxx = Math.max(0.0, Math.min(1.0, var1));
        GlBatch.so.kik(this.yxx);
        FontRenderer.nkq().oc(this.yxx);
    }

    public void yg(double var1, double var3, double var5, double var7) {
        double var9 = var1;
        double var11 = var3;
        double var13 = var5;
        double var15 = var7;
        if (!this.xgz.isEmpty()) {
            ScissorRect var17 = (ScissorRect)this.xgz.peek();
            double var18 = var17.qhp + var17.zew;
            double var20 = var17.ip + var17.xy;
            double var22 = var9 + var13;
            double var24 = var11 + var15;
            var9 = Math.max(var9, var17.qhp);
            var11 = Math.max(var11, var17.ip);
            var22 = Math.min(var22, var18);
            var24 = Math.min(var24, var20);
            var13 = Math.max(0.0, var22 - var9);
            var15 = Math.max(0.0, var24 - var11);
        }
        GlBatch.so.svl();
        FontRenderer.nkq().bj();
        ScissorRect var26 = new ScissorRect(var9, var11, var13, var15);
        this.xgz.push(var26);
        this.zsni(var26);
        FontRenderer.nkq().znx();
        GlBatch.so.mxl();
    }

    public void jia() {
        if (!this.xgz.isEmpty()) {
            GlBatch.so.svl();
            FontRenderer.nkq().bj();
            this.xgz.pop();
            if (this.xgz.isEmpty()) {
                this.ujf();
            } else {
                this.zsni((ScissorRect)this.xgz.peek());
            }
            FontRenderer.nkq().znx();
            GlBatch.so.mxl();
        }
    }

    public void zsni(ScissorRect var1) {
        int var2 = KryptonClient.lr.method_22683().method_4506();
        int var3 = (int)var1.qhp;
        int var4 = var2 - (int)(var1.ip + var1.xy);
        int var5 = Math.max(0, (int)var1.zew);
        int var6 = Math.max(0, (int)var1.xy);
        RenderPassHook var7 = (RenderPassHook)RenderSystem.getDevice();
        if (this.yty) {
            var7.ni();
        }
        var7.ola(var3, var4, var5, var6);
        this.yty = true;
    }

    public void ujf() {
        if (this.yty) {
            RenderPassHook var1 = (RenderPassHook)RenderSystem.getDevice();
            var1.ni();
            this.yty = false;
        }
    }

    public void kyn(Runnable var1) {
        this.lbe.add(var1);
    }

    public void nat(double var1, double var3, double var5, double var7, KryptonColor var9) {
        KryptonColor var10 = this.re(var9);
        if (var10.qg != 0) {
            GlBatch.so.ejsz(var1, var3, var5, var7, var10);
        }
    }

    public void drk(double var1, double var3, double var5, double var7, KryptonColor var9, KryptonColor var10, KryptonColor var11, KryptonColor var12) {
        GlBatch.so.yil(var1, var3, var5, var7, this.re(var9), this.re(var10), this.re(var11), this.re(var12));
    }

    public void fhp(KryptonColor var1, double var2, double var4, double var6, double var8, double var10) {
        GlBatch.amr(this.hx, this.re(var1), var2, var4, var6, var8, var10);
    }

    public void ncd(KryptonColor var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
        GlBatch.vsp(this.hx, this.re(var1), var2, var4, var6, var8, var10, var12, var14, var16);
    }

    public void ddr(int var1, double var2, double var4, double var6, double var8, double var10) {
        GlBatch.amr(this.hx, this.re(new KryptonColor(var1)), var2, var4, var6, var8, var10);
    }

    public void afk(int var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
        GlBatch.uiw(this.hx, this.re(new KryptonColor(var1)).lil(), var2, var4, var6, var8, var10, var12, var14, var16);
    }

    public void fzq(KryptonColor var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18) {
        GlBatch.rty(this.hx, this.re(var1), var2, var4, var6, var8, var10, var12, var14, var16, var18);
    }

    public void hkp(KryptonColor var1, double var2, double var4, double var6) {
        GlBatch.chs(this.hx, this.re(var1), var2, var4, var6);
    }

    public void uan(int var1, double var2, double var4, double var6) {
        GlBatch.mhq(this.hx, this.re(new KryptonColor(var1)).lil(), var2, var4, var6);
    }

    public void wte(double var1, double var3, double var5, double var7, KryptonColor var9) {
        GlBatch.tia(var1, var3, var5, var7, this.re(var9));
    }

    public void zl(double var1, double var3, double var5, double var7, int var9) {
        GlBatch.scl(var1, var3, var5, var7, this.re(new KryptonColor(var9)).lil());
    }

    public void izy(double var1, double var3, double var5, double var7, KryptonColor var9) {
        GlBatch.so.xxr(var1, var3, var5, var7, this.re(var9));
    }

    public void nw(double var1, double var3, double var5, double var7, KryptonColor var9) {
        GlBatch.so.skq(var1, var3, var5, var7, this.re(var9));
    }

    public void owf(double var1, double var3, double var5, double var7, double var9, double var11, KryptonColor var13) {
        GlBatch.so.hjs(var1, var3, var5, var7, var9, var11, this.re(var13));
    }

    public double sxz(String var1, double var2, double var4, KryptonColor var6, boolean var7) {
        return FontRenderer.nkq().jq(var1, var2, var4, this.re(var6), var7);
    }

    public double gh(String var1, double var2, double var4, KryptonColor var6) {
        return this.sxz(var1, var2, var4, var6, false);
    }

    public double yuj(String var1) {
        return FontRenderer.nkq().vzf(var1);
    }

    public double sqz() {
        return FontRenderer.nkq().jcx();
    }

    public void xc(String var1, double var2, double var4, double var6, KryptonColor var8) {
        if (FontBaker.kd(var1)) {
            KryptonColor var9 = this.re(var8);
            this.kyn(() -> FontBaker.uk(var1, var2, var4, var6, var9));
        }
    }

    public void kro(class_1799 var1, int var2, int var3) {
        class_332 var4 = this.hx;
        this.kyn(() -> RenderContext.yrv(var4, var1, var2, var3));
    }

    public void zvk(class_1799 var1, int var2, int var3, float var4, boolean var5) {
        class_332 var6 = this.hx;
        this.kyn(() -> RenderContext.uhd(var6, var1, var2, var3, var4, var5));
    }

    public void wah(class_1799 var1, int var2, int var3, int var4, float var5) {
        class_332 var6 = this.hx;
        this.kyn(() -> RenderContext.kbj(var6, var1, var2, var3, var4, var5));
    }

    public KryptonColor re(KryptonColor var1) {
        return this.yxx >= 1.0 ? var1 : new KryptonColor(var1.kfl, var1.smq, var1.gx, (int)((double)var1.qg * this.yxx));
    }
}

