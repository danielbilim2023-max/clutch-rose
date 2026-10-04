/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 */
package kr;

import kr.ColorUtil;
import kr.FontRenderer;
import kr.InputUtil;
import kr.KeybindSetting;
import kr.KryptonColor;
import kr.MathUtil;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class KeybindWidget
extends SettingWidget {
    public static KryptonColor trx = new KryptonColor(255, 255, 255);
    public static KryptonColor sqg = new KryptonColor(60, 60, 65);
    public static KryptonColor mzw = new KryptonColor(80, 80, 85);
    public static float yvw = 4.0f;
    public static float gob = 0.35f;
    public static int fej = 80;
    public static int ead = 16;
    public KeybindSetting kzs;
    public float eft = 0.0f;

    public KeybindWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.kzs = (KeybindSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        String var21;
        float var5 = var4 * 0.05f;
        float var6 = this.kzs.uct() ? 1.0f : 0.0f;
        this.eft = (float)MathUtil.wvk(this.eft, var6, 0.35f, var5);
        var1.gh(this.svl.getName(), this.xpx() + 5, this.qrn() + this.mmf() + this.krs + 9, SettingWidget.ka);
        if (this.kzs.uct()) {
            boolean var10000 = false;
            StringBuilder var10001 = new StringBuilder("Listening...");
            var21 = "Listening...";
        } else {
            var21 = InputUtil.zbg(this.kzs.fh());
        }
        String var7 = var21;
        double var8 = var1.yuj(var7);
        int var10 = 20;
        int var11 = (int)Math.max(80.0, var8 + 16.0);
        int var12 = this.xpx() + this.jh() - var11 - 5;
        int var13 = this.qrn() + this.mmf() + this.krs + (this.oq() - var10) / 2;
        KryptonColor var14 = ColorUtil.jyq(sqg, mzw, this.eft);
        var1.ncd(var14, var12, var13, var12 + var11, var13 + var10, 4.0, 4.0, 4.0, 4.0);
        float var15 = Math.max(this.eft * 0.7f, this.huo(var2, var3, var12, var13, var11, var10) ? 0.2f : 0.0f);
        if (var15 > 0.0f) {
            KryptonColor var16 = new KryptonColor((float)this.kvk.jtr(), (float)this.kvk.kj(), (float)this.kvk.lgv(), (float)this.kvk.ly() * var15);
            var1.ncd(var16, var12, var13, var12 + var11, var13 + var10, 4.0, 4.0, 4.0, 4.0);
        }
        KryptonColor var19 = ColorUtil.jyq(SettingWidget.ka, trx, this.eft);
        var1.gh(var7, (double)var12 + ((double)var11 - var8) / 2.0, var13 + (var10 - 8) / 2 - 3, var19);
        if (this.kzs.uct()) {
            float var17 = (float)Math.abs(Math.sin((double)System.currentTimeMillis() / 500.0)) * 0.3f;
            KryptonColor var18 = new KryptonColor((float)this.kvk.jtr(), (float)this.kvk.kj(), (float)this.kvk.lgv(), (float)this.kvk.ly() * var17);
            var1.ncd(var18, var12, var13, var12 + var11, var13 + var10, 4.0, 4.0, 4.0, 4.0);
        }
    }

    public boolean huo(double var1, double var3, int var5, int var6, int var7, int var8) {
        return var1 >= (double)var5 && var1 <= (double)(var5 + var7) && var3 >= (double)var6 && var3 <= (double)(var6 + var8);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void yr(class_11909 var1, boolean var2) {
        var10 = -1667133742;
        if (this.kzs.uct()) {
            var10000 = false;
            var10001 = new StringBuilder("Listening...");
            var13 = "Listening...";
        } else {
            var13 = InputUtil.zbg(this.kzs.fh());
        }
        var3 = var13;
        var4 = FontRenderer.nkq().vzf(var3);
        var6 = 20;
        var7 = (int)Math.max(80.0, var4 + 16.0);
        var8 = this.xpx() + this.jh() - var7 - 5;
        var9 = this.qrn() + this.mmf() + this.krs + (this.oq() - var6) / 2;
        if (!this.huo(var1.comp_4798(), var1.comp_4799(), var8, var9, var7, var6)) ** GOTO lbl21
        if (this.kzs.uct()) {
            var10 = 1012218431;
        } else {
            if (var1.method_74245() == 0) {
                this.kzs.tkb();
                this.kzs.fin(true);
            }
lbl21:
            // 4 sources

            var10 = -317319848;
        }
        block4: while (true) {
            switch (((var10 + 1859498046 + 1198382885 ^ 1707674607) - 1546219016 ^ 1733774674) + 718210222) {
                case -2024923707: {
                    if (this.kzs.og()) {
                        this.luu.btm.setKeybind(var1.method_74245());
                    }
                    var10 = 1300079361;
                    continue block4;
                }
                default: {
                    this.kzs.zzu(var1.method_74245());
                    this.kzs.fin(false);
                    var10 = -317319848;
                    continue block4;
                }
                case 939462860: 
            }
            break;
        }
        super.yr(var1, var2);
    }

    @Override
    public void yz(class_11908 var1) {
        int var2 = 773206807;
        if (this.kzs.uct()) {
            if (var1.method_74228() == 256) {
                this.kzs.fin(false);
                var2 = -354627089;
            } else {
                var2 = 1635251822;
            }
        } else {
            var2 = -354627089;
        }
        block6: while (true) {
            switch ((var2 ^ 0x16858DBC) - 1159862668 - 408979314 - 1695226358 - 904729112 + 1201006802) {
                case -955410536: {
                    if (var1.method_74228() == 259) {
                        if (this.kzs.og()) {
                            this.luu.btm.setKeybind(-1);
                        }
                        var2 = -843429391;
                        continue block6;
                    }
                    var2 = 1071181360;
                    continue block6;
                }
                default: {
                    this.kzs.zzu(-1);
                    this.kzs.fin(false);
                    var2 = -354627089;
                    continue block6;
                }
                case 1265924121: {
                    super.yz(var1);
                    return;
                }
                case 1750907664: {
                    this.kzs.zzu(var1.method_74228());
                    this.kzs.fin(false);
                    var2 = -354627089;
                    continue block6;
                }
                case 2021162834: 
            }
            if (this.kzs.og()) {
                this.luu.btm.setKeybind(var1.method_74228());
            }
            var2 = 264508150;
        }
    }

    @Override
    public void zxs() {
        super.zxs();
        this.eft = 0.0f;
    }
}

