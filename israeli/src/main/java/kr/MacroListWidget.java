/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.KryptonColor;
import kr.MacroEditorScreen;
import kr.MacroListSetting;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class MacroListWidget
extends SettingWidget {
    public MacroListSetting rvm;
    public KryptonColor zbf = new KryptonColor(120, 210, 255);
    public KryptonColor ury = new KryptonColor(30, 30, 35);
    public KryptonColor uph = new KryptonColor(60, 60, 65);
    public float ce = 4.0f;

    public MacroListWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.rvm = (MacroListSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + 9;
        String var15 = this.rvm.getName();
        String var7 = var15 + ":";
        var1.gh(var7, var5, var6, SettingWidget.ka);
        String var16 = this.rvm.getName();
        StringBuilder var10000 = new StringBuilder().append(var16);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(": ");
        String var8 = var10000.append(": ").toString();
        double var9 = (double)var5 + var1.yuj(var8) + 5.0;
        int var11 = (int)((double)this.jh() - var9 + (double)this.xpx() - 5.0);
        int var12 = var6 - 2;
        int var13 = 18;
        var1.ncd(this.uph, var9, var12, var9 + (double)var11, var12 + var13, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(this.ury, var9 + 1.0, var12 + 1, var9 + (double)var11 - 1.0, var12 + var13 - 1, 3.5, 3.5, 3.5, 3.5);
        String var18 = this.rvm.fm() != 1 ? "s" : "";
        int var17 = this.rvm.fm();
        var10000 = new StringBuilder().append(var17);
        var10001 = false;
        var10002 = new StringBuilder(" macro");
        String var14 = var10000.append(" macro").append(var18).toString();
        var1.gh(var14, var9 + 4.0, var12 + 3, this.kvk);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new MacroEditorScreen(this, this.rvm));
        }
        super.yr(var1, var2);
    }
}

