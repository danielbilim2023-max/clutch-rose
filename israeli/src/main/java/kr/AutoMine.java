/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.util.Objects;
import kr.AutoEat;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldHelper;
import kr.WorldTickEvent;

public class AutoMine
extends Module {
    public BooleanSetting zh;
    public NumberSetting jqq;
    public NumberSetting sxn;

    public AutoMine() {
        super("Auto Mine", "Module that allows players to automatically mine", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Mine");
        String var3 = "Auto Mine";
        boolean var13 = false;
        StringBuilder var26 = new StringBuilder("Module that allows players to automatically mine");
        var10001 = false;
        var10002 = new StringBuilder("Lock View");
        this.zh = new BooleanSetting("Lock View", true);
        var10001 = false;
        var10002 = new StringBuilder("Pitch");
        this.jqq = new NumberSetting("Pitch", -180.0, 180.0, 0.0, 0.1);
        var10001 = false;
        var10002 = new StringBuilder("Yaw");
        this.sxn = new NumberSetting("Yaw", -180.0, 180.0, 0.0, 0.1);
        NumberSetting var10000 = this.jqq;
        BooleanSetting var10 = this.zh;
        Objects.requireNonNull(var10);
        var10000.visible(var10::ax);
        var10000 = this.sxn;
        BooleanSetting var11 = this.zh;
        Objects.requireNonNull(var11);
        var10000.visible(var11::ax);
        this.addSettings(this.zh, this.jqq, this.sxn);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        if (this.mc.field_1724 != null) {
            super.onDisable();
            WorldHelper.rvz(false, false);
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var7 = 1882240927;
        AutoEat var2 = (AutoEat)KryptonClient.euq.bs.is(AutoEat.class);
        if (!var2.isEnabled() || !var2.kzi()) {
            var7 = 529767863;
            while (true) {
                switch (((var7 - 936214205 ^ 0x68650261) + 374867678 + 855755556 ^ 0x44A5D332) - 871446481) {
                    case 1324714159: {
                        return;
                    }
                }
                WorldHelper.rvz(true, false);
                if (this.zh.ax()) {
                    float var3 = this.mc.field_1724.method_36454();
                    float var4 = this.mc.field_1724.method_36455();
                    float var5 = this.sxn.ati();
                    float var6 = this.jqq.ati();
                    if (var3 != var5 || var4 != var6) {
                        this.mc.field_1724.method_36456(var5);
                        this.mc.field_1724.method_36457(var6);
                    }
                }
                var7 = 1280950926;
            }
        }
    }
}

