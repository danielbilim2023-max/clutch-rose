/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 */
package kr;

import kr.BooleanSetting;
import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class BooleanWidget
extends SettingWidget {
    public BooleanSetting qr;
    public float ce = 3.0f;
    public KryptonColor aet = new KryptonColor(100, 100, 110);
    public KryptonColor yq = new KryptonColor(40, 40, 45);
    public int loi = 13;
    public float lb = 0.002f;
    public float yf = 0.0f;

    public BooleanWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.qr = (BooleanSetting)var2;
        this.yf = this.qr.ax() ? 1.0f : 0.0f;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        float var5 = var4 * 0.05f;
        float var6 = this.qr.ax() ? 1.0f : 0.0f;
        this.yf = (float)MathUtil.wvk(this.yf, var6, 0.002f, var5);
        this.yf = (float)MathUtil.vwr(this.yf, 0.0, 1.0);
        int var7 = this.qrn() + this.mmf() + this.krs + this.oq() / 2 - 6;
        var1.gh(this.qr.getName(), this.xpx() + 27, var7, SettingWidget.ka);
        this.ozs(var1);
    }

    public void ozs(RenderContext var1) {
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

    @Override
    public void yz(class_11908 var1) {
        if (this.zhk && this.luu.zo && var1.method_74228() == 259) {
            this.qr.obi(this.qr.xpn());
        }
        super.yz(var1);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.qr.smi();
        }
        super.yr(var1, var2);
    }

    @Override
    public void zxs() {
        super.zxs();
        this.yf = this.qr.ax() ? 1.0f : 0.0f;
    }
}

