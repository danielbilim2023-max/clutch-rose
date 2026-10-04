/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.BooleanSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.StringSetting;

public class NameProtect
extends Module {
    public StringSetting tx;
    public BooleanSetting wbj;

    public NameProtect() {
        super("Name Protect", "Replaces your name with given one.", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Name Protect");
        String var2 = "Name Protect";
        boolean var10 = false;
        StringBuilder var24 = new StringBuilder("Replaces your name with given one.");
        var10001 = false;
        var10002 = new StringBuilder("Fake Name");
        String var5 = "Fake Name";
        boolean var14 = false;
        var24 = new StringBuilder("Player");
        this.tx = new StringSetting(var5, "Player");
        var10001 = false;
        var10002 = new StringBuilder("Hide Others Names");
        BooleanSetting var8 = new BooleanSetting("Hide Others Names", false);
        boolean var18 = false;
        var24 = new StringBuilder("Hides other players' nametags");
        this.wbj = var8.aud("Hides other players' nametags");
        this.addSettings(this.tx, this.wbj);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public String bw() {
        return this.tx.kk();
    }

    public boolean uhj() {
        return this.wbj.ax();
    }
}

