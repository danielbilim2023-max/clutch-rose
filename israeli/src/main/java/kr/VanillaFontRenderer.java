/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_327$class_6415
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_9799
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 */
package kr;

import com.mojang.blaze3d.systems.RenderSystem;
import kr.FontRenderer;
import kr.KryptonClient;
import kr.KryptonColor;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_9799;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

public class VanillaFontRenderer
implements FontRenderer {
    public static VanillaFontRenderer oei = new VanillaFontRenderer();
    public class_9799 zt = new class_9799(2048);
    public class_4597.class_4598 ody = class_4597.method_22991((class_9799)this.zt);
    public class_4587 vtg = new class_4587();
    public Matrix4f bio = new Matrix4f();
    public double ix = 2.0;
    public boolean suo;
    public boolean us;
    public double htv = 1.0;

    @Override
    public void oc(double var1) {
        this.htv = var1;
    }

    @Override
    public double ua(String var1, int var2, boolean var3) {
        if (var1.isEmpty()) {
            return 0.0;
        }
        if (var2 != var1.length()) {
            var1 = var1.substring(0, var2);
        }
        return (double)(KryptonClient.lr.field_1772.method_1727(var1) + (var3 ? 1 : 0)) * this.ix;
    }

    @Override
    public double nlr(boolean var1) {
        return (double)(9 + (var1 ? 1 : 0)) * this.ix;
    }

    @Override
    public void dk(double var1, boolean var3, boolean var4) {
        if (this.us) {
            this.us = false;
        }
        this.ix = var1 * 2.0;
        this.us = true;
    }

    @Override
    public double jq(String var1, double var2, double var4, KryptonColor var6, boolean var7) {
        boolean var8 = this.us;
        if (!var8) {
            this.znx();
        }
        var2 += 0.5 * this.ix;
        var4 += 0.5 * this.ix;
        int var9 = var6.qg;
        var6.qg = (int)((double)var6.qg / 255.0 * this.htv * 255.0);
        Matrix4f var10 = this.bio;
        if (this.suo) {
            this.vtg.method_22903();
            this.vtg.method_22905((float)this.ix, (float)this.ix, 1.0f);
            var10 = this.vtg.method_23760().method_23761();
        }
        KryptonClient.lr.field_1772.method_27521(var1, (float)(var2 / this.ix), (float)(var4 / this.ix), var6.jrs(), var7, var10, (class_4597)this.ody, class_327.class_6415.field_33993, 0, 0xF000F0);
        double var11 = var2 / this.ix + (double)KryptonClient.lr.field_1772.method_1727(var1);
        if (this.suo) {
            this.vtg.method_22909();
        }
        var6.qg = var9;
        if (!var8) {
            this.bj();
        }
        return (var11 - 1.0) * this.ix;
    }

    @Override
    public boolean to() {
        return this.us;
    }

    @Override
    public void bj() {
        if (!this.us) {
            return;
        }
        Matrix4fStack var1 = RenderSystem.getModelViewStack();
        var1.pushMatrix();
        if (!this.suo) {
            var1.scale((float)this.ix, (float)this.ix, 1.0f);
        }
        this.ody.method_22993();
        var1.popMatrix();
        this.ix = 2.0;
        this.us = false;
    }
}

