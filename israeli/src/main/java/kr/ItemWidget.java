/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_437
 */
package kr;

import kr.ItemSelectScreen;
import kr.ItemSetting;
import kr.KryptonColor;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_437;

public class ItemWidget
extends SettingWidget {
    public ItemSetting fda;
    public KryptonColor wsl = new KryptonColor(30, 30, 35);
    public KryptonColor ajn = new KryptonColor(60, 60, 65);
    public float ce = 4.0f;

    public ItemWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.fda = (ItemSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var18 = 2043049027;
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        int var7 = var6 - 8;
        String var16 = this.fda.getName();
        String var8 = var16 + ":";
        var1.gh(var8, var5, var7, SettingWidget.ka);
        String var17 = this.fda.getName();
        StringBuilder var10000 = new StringBuilder().append(var17);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(": ");
        String var9 = var10000.append(": ").toString();
        double var10 = (double)var5 + var1.yuj(var9) + 5.0;
        int var12 = 22;
        int var13 = 22;
        int var14 = var6 - var13 / 2;
        var1.ncd(this.wsl, var10, var14, var10 + (double)var12, var14 + var13, 4.0, 4.0, 4.0, 4.0);
        class_1792 var15 = this.fda.lpw();
        if (var15 != null) {
            if (var15 != class_1802.field_8162) {
                var1.kro(new class_1799((class_1935)var15), (int)(var10 + 3.0), var14 + 3);
                var18 = 814170953;
            } else {
                var18 = 1729109550;
            }
        } else {
            var18 = 1729109550;
        }
        while (true) {
            switch ((var18 ^ 0xD7BC17D) - 1235449474 + 619077741 ^ 0x17572BD4 ^ 0x3FFABB53 ^ 0x3D578908) {
                default: {
                    return;
                }
                case 1347735729: 
            }
            var1.gh("?", var10 + (double)(var12 / 2) - 1.0 - var1.yuj("?") / 2.0, var14 + 4, new KryptonColor(150, 150, 150, 200));
            var18 = 814170953;
        }
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new ItemSelectScreen(this.fda));
        }
        super.yr(var1, var2);
    }

    public static class_437 hul(ItemSetting var0) {
        return new ItemSelectScreen(var0);
    }
}

