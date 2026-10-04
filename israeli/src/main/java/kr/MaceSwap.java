/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1893
 *  net.minecraft.class_3489
 */
package kr;

import java.util.Objects;
import kr.AttackEvent;
import kr.BooleanSetting;
import kr.EnchantmentUtil;
import kr.EventHandler;
import kr.InventoryUtil;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_3489;

public class MaceSwap
extends Module {
    public BooleanSetting xt;
    public BooleanSetting rca;
    public BooleanSetting kw;
    public BooleanSetting bcu;
    public BooleanSetting ks;
    public NumberSetting oht;
    public boolean at;
    public int fd;
    public int nm;

    public MaceSwap() {
        super("Mace Swap", "Switches to a mace when attacking.", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Mace Swap");
        String var2 = "Mace Swap";
        boolean var17 = false;
        StringBuilder var38 = new StringBuilder("Switches to a mace when attacking.");
        var10001 = false;
        var10002 = new StringBuilder("Wind Burst");
        this.xt = new BooleanSetting("Wind Burst", true);
        var10001 = false;
        var10002 = new StringBuilder("Breach");
        this.rca = new BooleanSetting("Breach", true);
        var10001 = false;
        var10002 = new StringBuilder("Only Sword");
        this.kw = new BooleanSetting("Only Sword", false);
        var10001 = false;
        var10002 = new StringBuilder("Only Axe");
        this.bcu = new BooleanSetting("Only Axe", false);
        var10001 = false;
        var10002 = new StringBuilder("Switch Back");
        this.ks = new BooleanSetting("Switch Back", true);
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        NumberSetting var10000 = this.oht = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        BooleanSetting var15 = this.ks;
        Objects.requireNonNull(var15);
        var10000.visible(var15::ax);
        this.addSettings(this.xt, this.rca, this.kw, this.bcu, this.ks, this.oht);
    }

    @Override
    public void onEnable() {
        this.vw();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        int var2 = 1460655790;
        if (this.mc.field_1755 == null) {
            var2 = 1864420416;
            block5: while (true) {
                switch (var2 + 2103966669 - 883592554 + 207439502 ^ 0x46A6196E ^ 0x76C6CE3 ^ 0x5FAF2E82) {
                    case -631317954: {
                        if (this.mc.field_1724 == null) {
                            return;
                        }
                        var2 = -243096585;
                        continue block5;
                    }
                    case 227094893: {
                        this.vw();
                        break;
                    }
                    case 1073827366: {
                        return;
                    }
                    default: {
                        if (!this.at) break;
                        if (!this.ks.ax()) {
                            var2 = -1093552783;
                            continue block5;
                        }
                        this.st();
                    }
                }
                var2 = 155803704;
            }
        }
    }

    @EventHandler
    public void dws(AttackEvent var1) {
        block13: {
            int var2 = 1754565700;
            if (this.mc.field_1724 == null) break block13;
            var2 = 609379186;
            block9: while (true) {
                block14: {
                    switch (((var2 ^ 0x1930031C) + 1003354774 ^ 0x663BD75C) - 310195627 - 1124764334 ^ 0x5EF15548) {
                        case -1754095945: {
                            if (!this.rb()) {
                                return;
                            }
                            var2 = -1147580658;
                            continue block9;
                        }
                        case -1377322382: {
                            if (this.xt.ax()) {
                                InventoryUtil.dfs(var0 -> EnchantmentUtil.cb(var0, class_1893.field_50159));
                            }
                            var2 = 1086938301;
                            continue block9;
                        }
                        case -1064986534: {
                            if (!this.rca.ax()) break block14;
                            InventoryUtil.dfs(var0 -> EnchantmentUtil.cb(var0, class_1893.field_50158));
                            break block14;
                        }
                        case 188804295: {
                            if (!this.xt.ax() && !this.rca.ax()) break;
                            var2 = -337150683;
                            continue block9;
                        }
                        case 1010140371: {
                            if (this.fd == -1) {
                                this.fd = this.mc.field_1724.method_31548().method_67532();
                            }
                            var2 = -739049664;
                            continue block9;
                        }
                        case 1439839261: {
                            if (this.xt.ax() && this.rca.ax()) break;
                            var2 = -2012956926;
                            continue block9;
                        }
                        case 1531177291: {
                            InventoryUtil.vzb(class_1802.field_49814);
                            break block14;
                        }
                        default: {
                            this.at = true;
                            return;
                        }
                    }
                    var2 = 402895734;
                    continue;
                }
                var2 = -1328617485;
            }
        }
    }

    public boolean rb() {
        boolean var10000;
        int var2;
        block14: {
            block13: {
                var2 = -410081544;
                class_1799 var1 = this.mc.field_1724.method_6047();
                var2 = !this.kw.ax() || !this.bcu.ax() ? 208023804 : (!var1.method_31573(class_3489.field_42611) && !var1.method_31573(class_3489.field_42612) ? -1528569364 : 1845809450);
                block10: while (true) {
                    switch (((var2 - 542364543 ^ 0x4B23D0AB) + 2006684879 + 1624060124 ^ 0x20C489B8) - 1011523374) {
                        case -1362543757: {
                            var10000 = false;
                            break block10;
                        }
                        case -1040917531: {
                            var10000 = true;
                            break block13;
                        }
                        case -533090451: {
                            if (this.bcu.ax() && !var1.method_31573(class_3489.field_42612)) {
                                var2 = -660524732;
                                continue block10;
                            }
                            var2 = -1714425877;
                            continue block10;
                        }
                        case -306086756: {
                            var10000 = true;
                            break block10;
                        }
                        default: {
                            if (this.kw.ax() && !var1.method_31573(class_3489.field_42611)) {
                                return false;
                            }
                            var2 = 1229956434;
                            continue block10;
                        }
                        case 1284345499: {
                            var10000 = false;
                            break block13;
                        }
                    }
                    break;
                }
                var2 = -992273262;
                break block14;
            }
            var2 = -54277021;
        }
        switch (var2 + 338027189 - 1313033923 - 1466492192 - 1648002101 + 574187701 + 190474954) {
            default: {
                return var10000;
            }
            case 915851903: 
        }
        return var10000;
    }

    public void st() {
        if (this.nm < this.oht.fzg()) {
            ++this.nm;
        } else {
            InventoryUtil.vtj(this.fd);
            this.vw();
        }
    }

    public void vw() {
        this.fd = -1;
        this.nm = 0;
        this.at = false;
    }
}

