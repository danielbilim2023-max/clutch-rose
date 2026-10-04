/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 */
package kr;

import kr.BooleanSetting;
import kr.ItemSetting;
import kr.ItemWidget;
import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleButton;
import kr.RenderContext;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;

public class ItemToggleWidget
extends SettingWidget {
    public BooleanSetting knf;
    public ItemSetting mr;
    public int loi = 13;
    public float ce = 3.0f;
    public KryptonColor aet = new KryptonColor(100, 100, 110);
    public KryptonColor yq = new KryptonColor(40, 40, 45);
    public KryptonColor wsl = new KryptonColor(30, 30, 35);
    public KryptonColor ajn = new KryptonColor(60, 60, 65);
    public float lb = 0.002f;
    public float yf = 0.0f;

    public ItemToggleWidget(ModuleButton var1, BooleanSetting var2, ItemSetting var3, int var4) {
        super(var1, var2, var4);
        this.knf = var2;
        this.mr = var3;
        this.yf = var2.ax() ? 1.0f : 0.0f;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        float var5 = var4 * 0.05f;
        float var6 = this.knf.ax() ? 1.0f : 0.0f;
        this.yf = (float)MathUtil.wvk(this.yf, var6, 0.002f, var5);
        this.yf = (float)MathUtil.vwr(this.yf, 0.0, 1.0);
        int var7 = this.qrn() + this.mmf() + this.krs + this.oq() / 2 - 6;
        var1.gh(this.knf.getName(), this.xpx() + 27, var7, SettingWidget.ka);
        this.txq(var1);
        this.qzd(var1);
    }

    public void txq(RenderContext var1) {
        int var2 = this.xpx() + 8;
        int var3 = this.qrn() + this.mmf() + this.krs + this.oq() / 2 - 6;
        var1.ncd(this.aet, var2, var3, var2 + 13, var3 + 13, 3.0, 3.0, 3.0, 3.0);
        var1.ncd(this.yq, var2 + 1, var3 + 1, var2 + 13 - 1, var3 + 13 - 1, 2.5, 2.5, 2.5, 2.5);
        if (this.yf > 0.01f) {
            KryptonColor var4 = new KryptonColor((float)this.kvk.jtr(), (float)this.kvk.kj(), (float)this.kvk.lgv(), 255.0f * this.yf);
            float var5 = 9.0f;
            float var6 = (float)(var2 + 2) + var5 * (1.0f - this.yf) / 2.0f;
            float var7 = (float)(var3 + 2) + var5 * (1.0f - this.yf) / 2.0f;
            var1.ncd(var4, var6, var7, var6 + var5 * this.yf, var7 + var5 * this.yf, 1.5, 1.5, 1.5, 1.5);
            if (this.yf > 0.7f) {
                float var8 = (this.yf - 0.7f) * 3.33f;
                var1.ncd(new KryptonColor((float)this.kvk.jtr(), (float)this.kvk.kj(), (float)this.kvk.lgv(), 40.0f * var8), var2 - 1, var3 - 1, var2 + 13 + 1, var3 + 13 + 1, 3.5, 3.5, 3.5, 3.5);
            }
        }
    }

    public void qzd(RenderContext var1) {
        int var7 = -737500679;
        int var2 = 22;
        int var3 = this.xpx() + this.jh() - var2 - 8;
        int var4 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var5 = var4 - var2 / 2;
        var1.fhp(this.wsl, var3, var5, var3 + var2, var5 + var2, 6.0);
        var1.fzq(this.ajn, var3, var5, var3 + var2, var5 + var2, 6.0, 6.0, 6.0, 6.0, 1.0);
        class_1792 var6 = this.mr.lpw();
        if (var6 != null && var6 != class_1802.field_8162) {
            RenderContext.yrv(var1.sds(), new class_1799((class_1935)var6), var3 + 3, var5 + 3);
            var7 = 925296517;
        } else {
            var7 = 1485056734;
        }
        while (true) {
            switch ((var7 + 0xF4FFA4F + 1569741542 ^ 0x3148FBFD ^ 0x794D121A) + 202322399 - 1636720025) {
                default: {
                    return;
                }
                case 937573946: 
            }
            var1.gh("?", var3 + var2 / 2 - 3, var5 + 4, new KryptonColor(150, 150, 150, 200));
            var7 = 925296517;
        }
    }

    public boolean ibh(double var1, double var3) {
        int var5 = 22;
        int var6 = this.xpx() + this.jh() - var5 - 8;
        int var7 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var8 = var7 - var5 / 2;
        return var1 >= (double)var6 && var1 <= (double)(var6 + var5) && var3 >= (double)var8 && var3 <= (double)(var8 + var5);
    }

    @Override
    public void yz(class_11908 var1) {
        if (this.zhk && this.luu.zo && var1.method_74228() == 259) {
            this.knf.obi(this.knf.xpn());
        }
        super.yz(var1);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        int var3 = -711214076;
        if (this.gxu(var1.comp_4798(), var1.comp_4799())) {
            if (var1.method_74245() == 0) {
                if (this.ibh(var1.comp_4798(), var1.comp_4799())) {
                    this.lr.method_1507(ItemWidget.hul(this.mr));
                    var3 = 874904450;
                } else {
                    var3 = -172615797;
                }
            } else {
                var3 = 874904450;
            }
        } else {
            var3 = 874904450;
        }
        block3: while (true) {
            switch (((var3 + 787432291 ^ 0x7C88F9BC) + 506901281 - 539830975 ^ 0x6F516C5A) + 1939817601) {
                default: {
                    this.knf.smi();
                    var3 = 874904450;
                    continue block3;
                }
                case -426416030: 
            }
            break;
        }
        super.yr(var1, var2);
    }

    @Override
    public void zxs() {
        super.zxs();
        this.yf = this.knf.ax() ? 1.0f : 0.0f;
    }
}

