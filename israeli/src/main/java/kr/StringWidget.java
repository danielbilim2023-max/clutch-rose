/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_437
 */
package kr;

import kr.KryptonColor;
import kr.ModuleButton;
import kr.RenderContext;
import kr.Setting;
import kr.SettingWidget;
import kr.StringEditorScreen;
import kr.StringSetting;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class StringWidget
extends SettingWidget {
    public StringSetting mza;
    public KryptonColor ury = new KryptonColor(30, 30, 35);
    public KryptonColor uph = new KryptonColor(60, 60, 65);
    public float ce = 4.0f;
    public int yl = 7;

    public StringWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.mza = (StringSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + 9;
        String var16 = this.mza.getName();
        String var7 = var16 + ":";
        var1.gh(var7, var5, var6, SettingWidget.ka);
        String var17 = this.mza.getName();
        StringBuilder var10000 = new StringBuilder().append(var17);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder(": ");
        String var8 = var10000.append(": ").toString();
        double var9 = (double)var5 + var1.yuj(var8) + 5.0;
        int var11 = (int)((double)this.jh() - var9 + (double)this.xpx() - 5.0);
        int var12 = var6 - 2;
        int var13 = 18;
        var1.ncd(this.uph, var9, var12, var9 + (double)var11, var12 + var13, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(this.ury, var9 + 1.0, var12 + 1, var9 + (double)var11 - 1.0, var12 + var13 - 1, 3.5, 3.5, 3.5, 3.5);
        String var14 = this.mza.kk();
        String var15 = this.ha(var14);
        var1.gh(var15, var9 + 4.0, var12 + 3, this.kvk);
    }

    public String ha(String var1) {
        int var3 = -1233472867;
        if (var1.isEmpty()) {
            boolean var5 = false;
            StringBuilder var8 = new StringBuilder("...");
            return "...";
        }
        var3 = 423466607;
        while (true) {
            switch ((var3 - 29803971 ^ 0x5FF3D96A) - 2126846967 - 1289209232 - 1646989644 ^ 0x2F20CB3) {
                default: {
                    String var2 = var1.substring(0, 4);
                    StringBuilder var10000 = new StringBuilder().append(var2);
                    boolean var10001 = false;
                    StringBuilder var10002 = new StringBuilder("...");
                    return var10000.append("...").toString();
                }
                case 407837248: 
            }
            if (var1.length() <= 7) {
                return var1;
            }
            var3 = -1221249125;
        }
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new StringEditorScreen(this, this.mza));
        }
        super.yr(var1, var2);
    }
}

