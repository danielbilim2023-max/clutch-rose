/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.EnchantmentSelectScreen;
import kr.KryptonColor;
import kr.ModuleButton;
import kr.MultiSelectSetting;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class MultiSelectWidget
extends SettingWidget {
    public MultiSelectSetting zcpg;
    public KryptonColor psx = new KryptonColor(100, 255, 100, 30);
    public KryptonColor zir = new KryptonColor(30, 30, 35);
    public KryptonColor gf = new KryptonColor(60, 60, 65);
    public float ce = 4.0f;

    public MultiSelectWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.zcpg = (MultiSelectSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var14;
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var7 = var6 - 8;
        String var19 = this.zcpg.getName();
        var1.gh(var19 + ":", var5, var7, SettingWidget.ka);
        String var20 = this.zcpg.getName();
        StringBuilder var10000 = new StringBuilder().append(var20);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(": ");
        String var8 = var10000.append(": ").toString();
        double var9 = (double)var5 + var1.yuj(var8) + 5.0;
        int var11 = 60;
        int var12 = 22;
        int var13 = var6 - var12 / 2;
        var1.ncd(this.gf, var9, var13, var9 + (double)var11, var13 + var12, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(this.zir, var9 + 1.0, var13 + 1, var9 + (double)var11 - 1.0, var13 + var12 - 1, 3.5, 3.5, 3.5, 3.5);
        int var21 = var14 = this.zcpg.he().size();
        var10000 = new StringBuilder().append(var21);
        var10001 = false;
        var10002 = new StringBuilder(" Sel");
        String var15 = var10000.append(" Sel").toString();
        KryptonColor var16 = var14 > 0 ? this.kvk : new KryptonColor(150, 150, 150, 200);
        double var17 = var1.yuj(var15);
        var1.gh(var15, var9 + (double)(var11 / 2) - var17 / 2.0, var13 + 4, var16);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new EnchantmentSelectScreen(this, this.zcpg));
        }
        super.yr(var1, var2);
    }
}

