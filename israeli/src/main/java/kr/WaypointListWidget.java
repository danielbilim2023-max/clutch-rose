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
import kr.WaypointListSetting;
import kr.WaypointScreen;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class WaypointListWidget
extends SettingWidget {
    public WaypointListSetting rvm;
    public KryptonColor zbf = new KryptonColor(120, 210, 255);
    public KryptonColor ury = new KryptonColor(30, 30, 35);
    public KryptonColor uph = new KryptonColor(60, 60, 65);

    public WaypointListWidget(ModuleButton var1, Setting var2, int var3) {
        super(var1, var2, var3);
        this.rvm = (WaypointListSetting)var2;
    }

    @Override
    public void vk(RenderContext var1, int var2, int var3, float var4) {
        int var5 = this.xpx() + 5;
        int var6 = this.qrn() + this.mmf() + this.krs + 9;
        String var7 = this.rvm.getName() + ":";
        var1.gh(var7, var5, var6, SettingWidget.ka);
        double var9 = (double)var5 + var1.yuj(var7) + 5.0;
        int var11 = (int)((double)this.jh() - var9 + (double)this.xpx() - 5.0);
        int var12 = var6 - 2;
        int var13 = 18;
        var1.ncd(this.uph, var9, var12, var9 + (double)var11, var12 + var13, 4.0, 4.0, 4.0, 4.0);
        var1.ncd(this.ury, var9 + 1.0, var12 + 1, var9 + (double)var11 - 1.0, var12 + var13 - 1, 3.5, 3.5, 3.5, 3.5);
        int count = 0;
        try {
            count = this.rvm.jk().size();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        String var14 = count + (count == 1 ? " waypoint" : " waypoints");
        var1.gh(var14, var9 + 4.0, var12 + 3, this.kvk);
    }

    @Override
    public void yr(class_11909 var1, boolean var2) {
        if (this.gxu(var1.comp_4798(), var1.comp_4799()) && var1.method_74245() == 0) {
            this.lr.method_1507((class_437)new WaypointScreen(this, this.rvm));
        }
        super.yr(var1, var2);
    }
}

