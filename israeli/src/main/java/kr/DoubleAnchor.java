/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1661
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2246
 *  net.minecraft.class_239
 *  net.minecraft.class_3965
 */
package kr;

import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldHelper;
import kr.WorldTickEvent;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_239;
import net.minecraft.class_3965;

public class DoubleAnchor
extends Module {
    public KeybindSetting vi;
    public NumberSetting duo;
    public NumberSetting mt;
    public int ut;
    public int pr;
    public boolean qqh;

    public DoubleAnchor() {
        super("Double Anchor", "Automatically Places 2 anchors", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Double Anchor");
        String var2 = "Double Anchor";
        boolean var11 = false;
        StringBuilder var25 = new StringBuilder("Automatically Places 2 anchors");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        KeybindSetting var5 = new KeybindSetting("Activate Key", 71, false);
        boolean var15 = false;
        var25 = new StringBuilder("Key that starts double anchoring");
        this.vi = var5.cs("Key that starts double anchoring");
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        this.duo = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Totem Slot");
        this.mt = new NumberSetting("Totem Slot", 1.0, 9.0, 1.0, 1.0);
        this.ut = 0;
        this.pr = 0;
        this.qqh = false;
        this.addSettings(this.duo, this.mt, this.vi);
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
        int var4 = 1768737824;
        if (this.mc.field_1755 == null) {
            var4 = -1349873949;
            block19: while (true) {
                switch ((var4 - 1072807893 ^ 0x39D7FA11) - 1807492196 - 1304758189 ^ 0x3664FBB6 ^ 0x3FF62FD1) {
                    default: {
                        if (this.mc.field_1724 == null) {
                            return;
                        }
                        var4 = -1610837525;
                        continue block19;
                    }
                    case -1446432879: {
                        if (!this.uqo()) {
                            return;
                        }
                        var4 = -991722968;
                        continue block19;
                    }
                    case -66044048: {
                        class_3965 var2;
                        class_239 class_2392 = this.mc.field_1765;
                        if (class_2392 instanceof class_3965 && !WorldHelper.zz((var2 = (class_3965)class_2392).method_17777(), class_2246.field_10124)) {
                            var4 = -835688102;
                            block20: while (true) {
                                switch (var4 + 295327463 + 1583513254 - 326073869 ^ 0x7AFBF413 ^ 0x4A587EE7 ^ 0x361A62F6) {
                                    case -1057309047: {
                                        if (this.pr != 9) {
                                            var4 = 181949409;
                                            continue block20;
                                        }
                                        WorldHelper.cy(var2, true);
                                        break;
                                    }
                                    case -938366040: {
                                        if (this.pr != 5) {
                                            var4 = -888254849;
                                            continue block20;
                                        }
                                        WorldHelper.cy(var2, true);
                                        WorldHelper.cy(var2, true);
                                        break;
                                    }
                                    case -907348321: {
                                        if (this.pr != 0) {
                                            var4 = -106725779;
                                            continue block20;
                                        }
                                        InventoryUtil.vzb(class_1802.field_23141);
                                        break;
                                    }
                                    case -872574903: {
                                        if (this.pr != 4) {
                                            var4 = 1914367018;
                                            continue block20;
                                        }
                                        InventoryUtil.vzb(class_1802.field_23141);
                                        break;
                                    }
                                    default: {
                                        if (this.pr != 2) {
                                            var4 = -138783740;
                                            continue block20;
                                        }
                                        InventoryUtil.vzb(class_1802.field_8801);
                                        break;
                                    }
                                    case -608220673: {
                                        ++this.pr;
                                        return;
                                    }
                                    case 413220133: {
                                        if (this.pr != 7) {
                                            var4 = -252977254;
                                            continue block20;
                                        }
                                        WorldHelper.cy(var2, true);
                                        break;
                                    }
                                    case 555896317: {
                                        if (this.pr != 6) {
                                            var4 = -1047822937;
                                            continue block20;
                                        }
                                        InventoryUtil.vzb(class_1802.field_8801);
                                        break;
                                    }
                                    case 738470104: {
                                        if (this.ut < this.duo.fzg()) {
                                            ++this.ut;
                                            return;
                                        }
                                        var4 = 1925564189;
                                        continue block20;
                                    }
                                    case 1270931224: {
                                        if (this.pr != 8) {
                                            var4 = 1773534987;
                                            continue block20;
                                        }
                                        InventoryUtil.vtj(this.mt.fzg() - 1);
                                        break;
                                    }
                                    case 1351171567: {
                                        if (this.pr != 1) {
                                            var4 = 1853343972;
                                            continue block20;
                                        }
                                        WorldHelper.cy(var2, true);
                                        break;
                                    }
                                    case 1392395142: {
                                        if (this.pr != 3) {
                                            var4 = 1891049675;
                                            continue block20;
                                        }
                                        WorldHelper.cy(var2, true);
                                        break;
                                    }
                                    case 1641825123: {
                                        if (this.pr != 10) break;
                                        this.qqh = false;
                                        this.pr = 0;
                                        this.nz();
                                        return;
                                    }
                                }
                                var4 = -2139534723;
                            }
                        }
                        this.qqh = false;
                        this.nz();
                        return;
                    }
                    case 171432022: 
                }
                if (!this.qqh && !this.ej()) {
                    return;
                }
                var4 = -691688178;
            }
        }
    }

    public boolean uqo() {
        int var6 = 1473069389;
        class_1661 var1 = this.mc.field_1724.method_31548();
        boolean var2 = false;
        boolean var3 = false;
        int var4 = 0;
        block7: while (true) {
            var6 = 1032380366;
            block8: while (true) {
                switch (((var6 + 1644996697 + 1397033684 ^ 0x29EDBDE8) + 627034945 ^ 0x7AFC3EDB) - 1353194569) {
                    case -1299315112: {
                        return false;
                    }
                    case -931142918: {
                        if (var2 && var3) {
                            return true;
                        }
                        var6 = -935970396;
                        continue block8;
                    }
                }
                if (var4 < 9) {
                    class_1799 var5 = var1.method_5438(var4);
                    if (var5.method_7909().equals(class_1802.field_23141)) {
                        var2 = true;
                    }
                    var6 = -837741844;
                    while (true) {
                        switch ((var6 ^ 0x4025ADB1) - 457073516 ^ 0x42C45750 ^ 0x10343575 ^ 0x1D6B6606 ^ 0x3646622) {
                            case -1879387228: {
                                ++var4;
                                continue block7;
                            }
                        }
                        if (var5.method_7909().equals(class_1802.field_8801)) {
                            var3 = true;
                        }
                        var6 = -1637762912;
                    }
                }
                var6 = 1648662674;
            }
            break;
        }
    }

    public boolean ej() {
        int var2 = 648911439;
        int var1 = this.vi.fh();
        var2 = var1 != -1 && InputUtil.mc(var1) ? -1549698242 : 1723660848;
        switch ((var2 + 331310046 + 470398259 + 1018649580 + 1459393106 ^ 0x702A52A9) - 2051465487) {
            default: {
                this.qqh = true;
                return true;
            }
            case -540446009: 
        }
        this.nz();
        return false;
    }

    public void nz() {
        this.ut = 0;
    }
}

