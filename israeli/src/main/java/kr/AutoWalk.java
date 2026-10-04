/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.EnumSetting;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.MoveDirection;
import kr.WorldTickEvent;

public class AutoWalk
extends Module {
    public EnumSetting kl;

    public AutoWalk() {
        super("Auto Walk", "Automatically walks in a chosen direction", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Walk");
        String var2 = "Auto Walk";
        boolean var7 = false;
        StringBuilder var18 = new StringBuilder("Automatically walks in a chosen direction");
        var10001 = false;
        var10002 = new StringBuilder("Direction");
        EnumSetting<MoveDirection> var5 = new EnumSetting<MoveDirection>("Direction", MoveDirection.fb, MoveDirection.class);
        boolean var11 = false;
        var18 = new StringBuilder("The direction to walk in");
        this.kl = var5.nx("The direction to walk in");
        this.addSettings(this.kl);
    }

    @Override
    public void onDisable() {
        super.onDisable();
        if (this.mc.field_1724 != null) {
            this.mc.field_1690.field_1894.method_23481(false);
            this.mc.field_1690.field_1881.method_23481(false);
            this.mc.field_1690.field_1913.method_23481(false);
            this.mc.field_1690.field_1849.method_23481(false);
        }
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = -2016640647;
        if (this.mc.field_1724 != null) {
            var2 = 163735228;
            block13: while (true) {
                switch (var2 - 378578949 + 1770942355 + 928867461 - 1895007663 + 1149980406 ^ 0x285BD10) {
                    case -1550034207: {
                        this.mc.field_1690.field_1913.method_23481(true);
                        break;
                    }
                    case -723135934: {
                        this.mc.field_1690.field_1849.method_23481(true);
                        break;
                    }
                    case 608416323: {
                        this.mc.field_1690.field_1894.method_23481(true);
                        break;
                    }
                    case 972685793: {
                        return;
                    }
                    case 1578278681: {
                        this.mc.field_1690.field_1881.method_23481(true);
                        break;
                    }
                    default: {
                        switch (this.kl.ew().ordinal() + 868036712 + 64579070 + 1067852203 + 822667210 + 1318897727 - 168685676) {
                            case -321620050: {
                                var2 = -925689351;
                                continue block13;
                            }
                            case -321620049: {
                                var2 = -22795089;
                                continue block13;
                            }
                            case -321620048: {
                                var2 = 1126625943;
                                continue block13;
                            }
                            case -321620047: {
                                var2 = 2020440568;
                                continue block13;
                            }
                        }
                    }
                }
                var2 = -577976425;
            }
        }
    }
}

