/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  org.lwjgl.BufferUtils
 */
package kr;

import java.nio.ByteBuffer;
import kr.EffectChain;
import kr.FontPage;
import kr.FontRenderer;
import kr.FontScanner;
import kr.FontSource;
import kr.KryptonColor;
import kr.RenderPipelines;
import kr.VertexBuilder;
import net.minecraft.class_310;
import org.lwjgl.BufferUtils;

public class CustomFont
implements FontRenderer {
    public static KryptonColor dxi = new KryptonColor(60, 60, 60, 180);
    public FontSource kj;
    public VertexBuilder zx = new VertexBuilder(RenderPipelines.rmu);
    public FontPage[] cl;
    public FontPage frc;
    public boolean us;
    public boolean uv;
    public double le = 1.0;
    public double ix = 1.0;

    public CustomFont(FontSource var1) {
        this.kj = var1;
        byte[] var2 = FontScanner.txl(var1.xf());
        ByteBuffer var3 = BufferUtils.createByteBuffer((int)var2.length).put(var2).flip();
        this.cl = new FontPage[5];
        for (int var4 = 0; var4 < this.cl.length; ++var4) {
            this.cl[var4] = new FontPage(var3, (int)Math.round(27.0 * ((double)var4 * 0.5 + 1.0)));
        }
    }

    @Override
    public void oc(double var1) {
        this.zx.htv = var1;
    }

    @Override
    public void dk(double var1, boolean var3, boolean var4) {
        if (this.us) {
            this.us = false;
        }
        if (!var3) {
            this.zx.zag();
        }
        if (var4) {
            this.frc = this.cl[this.cl.length - 1];
        } else {
            double var5 = Math.floor(var1 * 10.0) / 10.0;
            int var7 = var5 >= 3.0 ? 5 : (var5 >= 2.5 ? 4 : (var5 >= 2.0 ? 3 : (var5 >= 1.5 ? 2 : 1)));
            this.frc = this.cl[var7 - 1];
        }
        this.us = true;
        this.uv = var3;
        this.le = (double)this.frc.aul() / 27.0;
        this.ix = 1.0 + (var1 - this.le) / this.le;
    }

    @Override
    public double ua(String var1, int var2, boolean var3) {
        if (var1.isEmpty()) {
            return 0.0;
        }
        FontPage var4 = this.us ? this.frc : this.cl[0];
        return (var4.uwz(var1, var2) + (double)(var3 ? 1 : 0)) * this.ix / 1.5;
    }

    @Override
    public double nlr(boolean var1) {
        FontPage var2 = this.us ? this.frc : this.cl[0];
        return (double)(var2.aul() + 1 + (var1 ? 1 : 0)) * this.ix / 1.5;
    }

    @Override
    public double jq(String var1, double var2, double var4, KryptonColor var6, boolean var7) {
        double var9;
        boolean var8 = this.us;
        if (!var8) {
            this.znx();
        }
        if (var7) {
            int var11 = CustomFont.dxi.qg;
            CustomFont.dxi.qg = (int)((double)var6.qg / 255.0 * (double)var11);
            var9 = this.frc.xdg(this.zx, var1, var2 + this.le * this.ix / 1.5, var4 + this.le * this.ix / 1.5, dxi, this.ix / 1.5);
            this.frc.xdg(this.zx, var1, var2, var4, var6, this.ix / 1.5);
            CustomFont.dxi.qg = var11;
        } else {
            var9 = this.frc.xdg(this.zx, var1, var2, var4, var6, this.ix / 1.5);
        }
        if (!var8) {
            this.bj();
        }
        return var9;
    }

    @Override
    public boolean to() {
        return this.us;
    }

    @Override
    public void bj() {
        if (!this.us) {
            StringBuilder var11 = new StringBuilder("\u867a\uea7a\ue67a\ue87a\ude7a\uda7a\ua87a\uca7a\uf07a\ue87a\ua47a\uca7a\udc7a\uc87a\uca7a\ue47a\uca7a\ue47a\u5c7a\uca7a\udc7a\uc87a\u507a\u527a\u407a\uc67a\uc27a\ud87a\ud87a\uca7a\uc87a\u407a\uee7a\ud27a\ue87a\ud07a\ude7a\uea7a\ue87a\u407a\uc67a\uc27a\ud87a\ud87a\ud27a\udc7a\uce7a\u407a\uc47a\uca7a\uce7a\ud27a\udc7a\u507a\u527a");
            for (int var4 = 0; var4 < 55; ++var4) {
                int var16 = var11.charAt(var4) ^ 0xA2 ^ 0xD8;
                char var19 = (char)((((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xC000) >> 14 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 2) & 0xFC00) >> 10 | ((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xC000) >> 14 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 2) << 6);
                var11.setCharAt(var4, (char)((((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xC000) >> 14 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 2) & 0xFC00) >> 10 | ((((var16 & 0xFFFE) >> 1 | var16 << 15) & 0xC000) >> 14 | ((var16 & 0xFFFE) >> 1 | var16 << 15) << 2) << 6));
            }
            RuntimeException var1 = new RuntimeException(var11.toString());
            throw var1;
        }
        if (!this.uv) {
            this.zx.zfy();
            EffectChain var10000 = EffectChain.hxu().yc(class_310.method_1551().method_1522()).hi(RenderPipelines.rmu).v(this.zx);
            boolean var10001 = false;
            StringBuilder var10002 = new StringBuilder("u_Texture");
            var10000.h("u_Texture", this.frc.txx.method_71659(), this.frc.txx.method_75484()).jg();
        }
        this.us = false;
        this.ix = 1.0;
    }

    public void sue() {
        for (FontPage var4 : this.cl) {
            var4.txx.close();
        }
    }
}

