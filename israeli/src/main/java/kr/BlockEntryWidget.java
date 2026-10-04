/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.BlockEntrySetSetting;
import kr.ModuleButton;
import kr.OreSelectScreen;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class BlockEntryWidget
extends SettingWidget {
    public BlockEntrySetSetting nrn;

    public BlockEntryWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.nrn = (BlockEntrySetSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var7 = var6 - 4;
        int var8 = this.nrn.he().size();
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Ores: ");
        var1.gh("Ores: ", var5, var7, SettingWidget.ka);
        double var10000 = var5;
        boolean var13 = false;
        StringBuilder var19 = new StringBuilder("Ores: ");
        double var9 = var10000 + var1.yuj("Ores: ");
        var1.gh(String.valueOf(var8), var9, var7, this.kvk);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new OreSelectScreen(this, this.nrn));
        }
        super.yr(var1, var2);
    }
}

