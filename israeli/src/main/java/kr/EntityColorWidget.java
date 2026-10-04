/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.EntityColorSetting;
import kr.MobColorScreen;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class EntityColorWidget
extends SettingWidget {
    public EntityColorSetting lm;

    public EntityColorWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.lm = (EntityColorSetting)var2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        var12 = 312335112;
        var5 = this.xpx() + 5;
        var6 = this.qrn() + this.mmf() + this.krs + this.oq() / 2;
        var7 = var6 - 4;
        var8 = this.lm.gwo().size();
        var10000 = this.lm.getName();
        var11 = var8;
        var10 = var10000;
        var15 = new StringBuilder().append(var10);
        var10001 = 0;
        var10002 = new StringBuilder("\uf779\uf5b9");
        block6: while (true) {
            var12 = 1410841298;
            while (true) {
                block9: {
                    switch ((var12 + 1335167220 + 140967796 ^ 438008377) - 568786887 + 1072889255 - 1122687462) {
                        case -1859527427: {
                            var16 = var10002;
                            if (var10001 < 2) {
                                var24 = var10002.charAt(var10001) ^ 134;
                                var25 = (char)((((var24 & 65504) >> 5 | var24 << 11) + 26 ^ 130) + 223);
                                var10002.setCharAt(var10001, (char)((((var24 & 65504) >> 5 | var24 << 11) + 26 ^ 130) + 223));
                                ++var10001;
                                continue block6;
                            }
                            var12 = -371710814;
                            break;
                        }
                        default: {
                            var16 = var10002;
                            if (var10001 >= 5) ** GOTO lbl37
                            var19 = var10002.charAt(var10001) ^ 137 ^ 122;
                            var10005 = (var19 & 65520) >> 4;
                            var20 = ((var19 & 65520) >> 4 | var19 << 12) ^ 190;
                            var29 = ((((var19 & 65520) >> 4 | var19 << 12) ^ 190) & 65408) >> 7;
                            var21 = (char)((((var10005 | var19 << 12) ^ 190) & 65408) >> 7 | (((var19 & 65520) >> 4 | var19 << 12) ^ 190) << 9);
                            var10002.setCharAt(var10001, (char)(var29 | var20 << 9));
                            ++var10001;
                            break block9;
lbl37:
                            // 1 sources

                            var12 = 410870180;
                        }
                    }
                    switch (((var12 ^ 599714697) - 2026326756 ^ 1087831590 ^ 360782579 ^ 1800019897) - 867982657) {
                        case -920295708: {
                            var9 = var15.append(var16.toString()).toString();
                            var1.gh(var9, var5, var7, SettingWidget.ka);
                            return;
                        }
                    }
                    var15 = var15.append(var16.toString()).append(var11);
                    var10001 = 0;
                    var10002 = new StringBuilder("\u0b12\u6310\u7310\u1b10\u9310");
                }
                var12 = -1544808114;
            }
            break;
        }
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new MobColorScreen(this.lm));
        }
        super.yr(var1, var2);
    }
}

