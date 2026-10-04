/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldTickEvent;

public class Sprint
extends Module {
    public Sprint() {
        super("Sprint", "Module that automatically sprints for you", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Sprint");
        String var2 = "Sprint";
        boolean var4 = false;
        StringBuilder var10 = new StringBuilder("Module that automatically sprints for you");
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
    public void gd(WorldTickEvent var1) {
        int var2 = -1620206844;
        if (this.mc.field_1724 != null) {
            var2 = 1388880992;
            while (true) {
                switch (((var2 + 1913772935 ^ 0x3B88A783) - 1753141241 + 1146224954 ^ 0x65BD4132) + 2049210285) {
                    default: {
                        return;
                    }
                    case 952090692: 
                }
                if (this.mc.field_1724.field_6250 > 0.0f) {
                    this.mc.field_1690.field_1867.method_23481(true);
                }
                var2 = -1042742505;
            }
        }
    }
}

