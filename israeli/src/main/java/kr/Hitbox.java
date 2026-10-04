/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 */
package kr;

import kr.BooleanSetting;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.TargetingMarginEvent;
import net.minecraft.class_1657;

public class Hitbox
extends Module {
    public NumberSetting oux;
    public BooleanSetting orb;

    public Hitbox() {
        super("HitBox", "Expands a player's hitbox.", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("HitBox");
        String var2 = "HitBox";
        boolean var8 = false;
        StringBuilder var18 = new StringBuilder("Expands a player's hitbox.");
        var10001 = false;
        var10002 = new StringBuilder("Expand");
        this.oux = new NumberSetting("Expand", 0.0, 2.0, 0.5, 0.05);
        var10001 = false;
        var10002 = new StringBuilder("Enable Render");
        this.orb = new BooleanSetting("Enable Render", true);
        this.addSettings(this.orb, this.oux);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void ag(TargetingMarginEvent var1) {
        if (var1.wzr instanceof class_1657) {
            var1.de.setReturnValue((Object)Float.valueOf((float)this.oux.apn()));
        }
    }

    public double dp() {
        return !this.orb.ax() ? 0.0 : this.oux.apn();
    }
}

