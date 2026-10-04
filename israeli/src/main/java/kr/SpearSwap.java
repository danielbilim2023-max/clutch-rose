/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1893
 *  net.minecraft.class_3489
 *  net.minecraft.class_5321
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
import net.minecraft.class_5321;

public class SpearSwap
extends Module {
    public BooleanSetting rzc;
    public BooleanSetting yg;
    public BooleanSetting kw;
    public BooleanSetting bcu;
    public BooleanSetting ks;
    public NumberSetting oht;
    public boolean at;
    public int fd;
    public int nm;

    public SpearSwap() {
        super("Spear Swap", "Switches to a spear when attacking.", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Spear Swap");
        String var2 = "Spear Swap";
        boolean var17 = false;
        StringBuilder var36 = new StringBuilder("Switches to a spear when attacking.");
        var10001 = false;
        var10002 = new StringBuilder("Lunge");
        this.rzc = new BooleanSetting("Lunge", true);
        var10001 = false;
        var10002 = new StringBuilder("Sharpness");
        this.yg = new BooleanSetting("Sharpness", false);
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
        NumberSetting var10000 = this.oht = new NumberSetting("Switch Delay", 0.0, 20.0, 1.0, 1.0);
        BooleanSetting var15 = this.ks;
        Objects.requireNonNull(var15);
        var10000.visible(var15::ax);
        this.addSettings(this.rzc, this.yg, this.kw, this.bcu, this.ks, this.oht);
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
        int var2 = -1830747589;
        if (this.mc.field_1755 == null) {
            var2 = -1978440751;
            block5: while (true) {
                switch (var2 - 29166135 + 475833354 + 517793996 - 182885793 - 1041046896 + 1652819920) {
                    case -723227204: {
                        return;
                    }
                    case -647481777: {
                        this.vw();
                        break;
                    }
                    case -585092305: {
                        if (this.mc.field_1724 == null) {
                            return;
                        }
                        var2 = -627809182;
                        continue block5;
                    }
                    default: {
                        if (!this.at) break;
                        if (!this.ks.ax()) {
                            var2 = -2040830223;
                            continue block5;
                        }
                        this.st();
                    }
                }
                var2 = -2116575650;
            }
        }
    }

    @EventHandler
    public void dws(AttackEvent var1) {
        int var2 = 2137401818;
        if (this.mc.field_1724 != null) {
            var2 = -1430624760;
            block8: while (true) {
                switch ((var2 + 1246113012 ^ 0x4A459B9) + 1223009667 - 471418239 + 2066975271 - 1945915374) {
                    case -1499227414: {
                        if (!this.rzc.ax() || !this.yg.ax()) {
                            var2 = -305729656;
                            continue block8;
                        }
                        if (this.gt(class_1893.field_63420) || this.gt(class_1893.field_9118)) break;
                        this.jjk();
                        break;
                    }
                    case -1161450738: {
                        if (!this.yg.ax()) {
                            var2 = -1908974806;
                            continue block8;
                        }
                        if (this.gt(class_1893.field_9118)) break;
                        this.jjk();
                        break;
                    }
                    case -1048374888: {
                        if (this.fd == -1) {
                            this.fd = this.mc.field_1724.method_31548().method_67532();
                        }
                        var2 = 733883424;
                        continue block8;
                    }
                    case 282946532: {
                        this.jjk();
                        break;
                    }
                    case 631793026: {
                        if (!this.rb()) {
                            return;
                        }
                        var2 = 1066729966;
                        continue block8;
                    }
                    default: {
                        this.at = true;
                        return;
                    }
                    case 1890377730: {
                        if (!this.rzc.ax()) {
                            var2 = 941628532;
                            continue block8;
                        }
                        if (this.gt(class_1893.field_63420)) break;
                        this.jjk();
                    }
                }
                var2 = -775495289;
            }
        }
    }

    public boolean gt(class_5321 var1) {
        return InventoryUtil.dfs(var2 -> this.gl((class_1799)var2) && EnchantmentUtil.cb(var2, var1));
    }

    public void jjk() {
        int var1 = -754830065;
        if (!InventoryUtil.vzb(class_1802.field_63390)) {
            var1 = -947178907;
            block7: while (true) {
                switch ((var1 + 1672468449 - 451982599 ^ 0x4B68A680) + 1987654863 - 1549054179 + 2004463747) {
                    case -1574128579: {
                        if (InventoryUtil.vzb(class_1802.field_63388)) {
                            return;
                        }
                        var1 = 2104126873;
                        continue block7;
                    }
                    default: {
                        if (InventoryUtil.vzb(class_1802.field_63389)) {
                            return;
                        }
                        var1 = -2084645111;
                        continue block7;
                    }
                    case 414421970: {
                        if (InventoryUtil.vzb(class_1802.field_63387)) {
                            return;
                        }
                        var1 = 321369716;
                        continue block7;
                    }
                    case 517958498: {
                        if (InventoryUtil.vzb(class_1802.field_63386)) {
                            return;
                        }
                        var1 = -1515525601;
                        continue block7;
                    }
                    case 916512488: {
                        if (InventoryUtil.vzb(class_1802.field_63385)) {
                            return;
                        }
                        var1 = 1231627086;
                        continue block7;
                    }
                    case 1793004823: 
                }
                break;
            }
            InventoryUtil.vzb(class_1802.field_63384);
            return;
        }
    }

    public boolean gl(class_1799 var1) {
        int var2 = 548514879;
        var2 = !var1.method_31574(class_1802.field_63384) && !var1.method_31574(class_1802.field_63385) && !var1.method_31574(class_1802.field_63386) && !var1.method_31574(class_1802.field_63387) && !var1.method_31574(class_1802.field_63388) && !var1.method_31574(class_1802.field_63389) && !var1.method_31574(class_1802.field_63390) ? -732909698 : -686531683;
        return switch ((var2 ^ 0x24EFC215) + 190209519 - 1793068112 - 1532101632 ^ 0x6CE6E90C ^ 0x574707BC) {
            default -> true;
            case 239228346 -> false;
        };
    }

    public boolean rb() {
        boolean var10000;
        int var2;
        block18: {
            block17: {
                var2 = -1294350291;
                class_1799 var1 = this.mc.field_1724.method_6047();
                if (this.gl(var1)) {
                    return false;
                }
                var2 = 2035912985;
                block11: while (true) {
                    switch ((var2 - 1421928383 + 1060726196 ^ 0x1113F0A7) + 768006382 + 198158343 - 1790938075) {
                        case -839109797: {
                            var10000 = true;
                            break block17;
                        }
                        case -102408883: {
                            if (this.bcu.ax() && !var1.method_31573(class_3489.field_42612)) {
                                var2 = -2020614928;
                                continue block11;
                            }
                            var2 = 62804209;
                            continue block11;
                        }
                        case 161666987: {
                            var10000 = true;
                            break block11;
                        }
                        case 336796523: {
                            if (this.kw.ax() && !var1.method_31573(class_3489.field_42611)) {
                                return false;
                            }
                            var2 = 1336220319;
                            continue block11;
                        }
                        default: {
                            var10000 = false;
                            break block11;
                        }
                        case 837984092: {
                            var10000 = false;
                            break block17;
                        }
                        case 1100543171: {
                            if (this.kw.ax() && this.bcu.ax()) {
                                if (!var1.method_31573(class_3489.field_42611) && !var1.method_31573(class_3489.field_42612)) {
                                    var2 = 1591633219;
                                    continue block11;
                                }
                                var2 = 1096782913;
                                continue block11;
                            }
                            var2 = 1773623553;
                            continue block11;
                        }
                    }
                    break;
                }
                var2 = 966119690;
                break block18;
            }
            var2 = -14970489;
        }
        switch ((var2 + 116988160 - 429816292 + 497119425 ^ 0x48B58992 ^ 0x5EA0A59C) - 1354154953) {
            default: {
                return var10000;
            }
            case 30279968: 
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

