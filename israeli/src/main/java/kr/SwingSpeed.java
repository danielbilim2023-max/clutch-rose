/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;

public class SwingSpeed
extends Module {
    public NumberSetting xk;

    public SwingSpeed() {
        super("SwingSpeed", "Modifies your swing animation speed (visual only)", -1, ModuleCategory.RENDER);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("SwingSpeed");
        String var2 = "SwingSpeed";
        boolean var7 = false;
        StringBuilder var18 = new StringBuilder("Modifies your swing animation speed (visual only)");
        var10001 = false;
        var10002 = new StringBuilder("Speed");
        NumberSetting var5 = new NumberSetting("Speed", 1.0, 20.0, 15.0, 1.0);
        boolean var11 = false;
        var18 = new StringBuilder("Swing animation speed");
        this.xk = var5.oih("Swing animation speed");
        this.addSettings(this.xk);
    }

    public int sh() {
        return 21 - this.xk.fzg();
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }
}

