/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.ColorPickerScreen;
import kr.ColorSetting;
import kr.KryptonColor;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class ColorWidget
extends SettingWidget {
    public ColorSetting tsk;

    public ColorWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.tsk = (ColorSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var7 = var6 - 4;
        var1.gh(this.tsk.getName(), var5, var7, SettingWidget.ka);
        KryptonColor var8 = this.tsk.m();
        int var9 = 16;
        int var10 = this.xpx() + this.jh() - var9 - 8;
        int var11 = var6 - var9 / 2;
        var1.ncd(this.kvk, var10 - 1, var11 - 1, var10 + var9 + 1, var11 + var9 + 1, 3.0, 3.0, 3.0, 3.0);
        var1.ncd(new KryptonColor(var8.kfl, var8.smq, var8.gx), var10, var11, var10 + var9, var11 + var9, 2.0, 2.0, 2.0, 2.0);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new ColorPickerScreen(this, this.tsk));
        }
        super.yr(var1, var2);
    }
}

