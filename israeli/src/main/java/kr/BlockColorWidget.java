/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.BlockColorScreen;
import kr.BlockColorSetting;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class BlockColorWidget
extends SettingWidget {
    public BlockColorSetting zzk;

    public BlockColorWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.zzk = (BlockColorSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var7 = var6 - 4;
        int var8 = this.zzk.gwo().size();
        String var12 = this.zzk.getName();
        StringBuilder var10000 = new StringBuilder().append(var12);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(": ");
        String var9 = var10000.append(": ").toString();
        var1.gh(var9, var5, var7, SettingWidget.ka);
        double var10 = (double)var5 + var1.yuj(var9);
        int var13 = var8;
        StringBuilder var15 = new StringBuilder().append(var13);
        boolean var17 = false;
        StringBuilder var22 = new StringBuilder(" blocks");
        var1.gh(var15.append(" blocks").toString(), var10, var7, this.kvk);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new BlockColorScreen(this, this.zzk));
        }
        super.yr(var1, var2);
    }
}

