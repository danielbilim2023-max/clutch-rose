/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1304
 *  net.minecraft.class_1657
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 */
package kr;

import java.util.Objects;
import java.util.function.Predicate;
import kr.BooleanSetting;
import kr.EnchantmentUtil;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class ElytraSwap
extends Module {
    public KeybindSetting rd;
    public NumberSetting wb;
    public BooleanSetting ks;
    public NumberSetting oht;
    public BooleanSetting wxi;
    public NumberSetting va;
    public boolean at;
    public boolean tg;
    public boolean li;
    public int dk;
    public int nm;
    public int fjh;
    public int fd;

    public ElytraSwap() {
        super("Elytra Swap", "Seamlessly swap between an Elytra and a Chestplate with a configurable keybinding", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Elytra Swap");
        String var3 = "Elytra Swap";
        boolean var21 = false;
        StringBuilder var42 = new StringBuilder("Seamlessly swap between an Elytra and a Chestplate with a configurable keybinding");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        this.rd = new KeybindSetting("Activate Key", 71, false);
        var10001 = false;
        var10002 = new StringBuilder("Delay");
        this.wb = new NumberSetting("Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Switch Back");
        this.ks = new BooleanSetting("Switch Back", true);
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        this.oht = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Move to slot");
        BooleanSetting var14 = new BooleanSetting("Move to slot", true);
        boolean var33 = false;
        var42 = new StringBuilder("If elytra is not in hotbar it will move it from inventory to preferred slot");
        this.wxi = var14.aud("If elytra is not in hotbar it will move it from inventory to preferred slot");
        var10001 = false;
        var10002 = new StringBuilder("Elytra Slot");
        NumberSetting var17 = new NumberSetting("Elytra Slot", 1.0, 9.0, 9.0, 1.0);
        boolean var37 = false;
        var42 = new StringBuilder("Your preferred elytra slot");
        this.va = var17.oih("Your preferred elytra slot");
        NumberSetting var10000 = this.oht;
        BooleanSetting var18 = this.ks;
        Objects.requireNonNull(var18);
        var10000.visible(var18::ax);
        var10000 = this.va;
        BooleanSetting var19 = this.wxi;
        Objects.requireNonNull(var19);
        var10000.visible(var19::ax);
        this.addSettings(this.rd, this.wb, this.ks, this.oht, this.wxi, this.va);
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
        block37: {
            int var6 = -1274020741;
            if (this.mc.field_1755 != null) break block37;
            var6 = 386299880;
            block19: while (true) {
                block38: {
                    block0 : switch (var6 ^ 0x7C0A98D7 ^ 0x7930FA00 ^ 0x4D1F5F80 ^ 0x2B84877D ^ 0x37220927 ^ 0x869A6D5) {
                        case -1391298153: {
                            if (!this.at) break;
                            if (this.fd == -1) {
                                this.fd = this.mc.field_1724.method_31548().method_67532();
                            }
                            var6 = 518724383;
                            continue block19;
                        }
                        case 102389464: {
                            Predicate<class_1792> var3;
                            class_1799 var2 = this.mc.field_1724.method_6118(class_1304.field_6174);
                            Predicate<class_1792> predicate = var3 = var2.method_31574(class_1802.field_8833) ? EnchantmentUtil::eq : var0 -> var0.equals(class_1802.field_8833);
                            if (!this.li) {
                                if (!InventoryUtil.qzk(var3)) {
                                    if (!this.wxi.ax()) {
                                        this.vw();
                                        return;
                                    }
                                    var6 = 343146184;
                                } else {
                                    var6 = 2027632335;
                                }
                            } else {
                                var6 = 1440529315;
                            }
                            block20: while (true) {
                                switch (var6 + 2110267441 + 1949474134 + 990367218 + 645206622 + 736318134 ^ 0x6DA81809) {
                                    case -1784791211: {
                                        this.li = true;
                                        var6 = 1440529315;
                                        continue block20;
                                    }
                                    case -1687606053: {
                                        if (this.ks.ax()) {
                                            this.st();
                                            break block0;
                                        }
                                        var6 = -860497868;
                                        continue block20;
                                    }
                                    case -1197493191: {
                                        if (!this.tg) {
                                            this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                                            this.mc.field_1724.method_6104(class_1268.field_5808);
                                            this.tg = true;
                                        }
                                        var6 = 2003190853;
                                        continue block20;
                                    }
                                    default: {
                                        int var4 = -1;
                                        int var5 = 9;
                                        block21: while (true) {
                                            var6 = 115662772;
                                            block22: while (true) {
                                                switch ((var6 ^ 0x4DCAF162 ^ 0x7D3EC895 ^ 0x63C2C766) - 1335038791 + 1007942651 + 734347047) {
                                                    default: {
                                                        if (var4 == -1) {
                                                            this.vw();
                                                            return;
                                                        }
                                                        var6 = -578445551;
                                                        continue block22;
                                                    }
                                                    case -1493595813: {
                                                        this.mc.field_1761.method_2906(this.mc.field_1724.field_7512.field_7763, var4, this.va.fzg() - 1, class_1713.field_7791, (class_1657)this.mc.field_1724);
                                                        this.dk = 0;
                                                        return;
                                                    }
                                                    case 1766257905: {
                                                        ++var5;
                                                        continue block21;
                                                    }
                                                    case 1847085312: 
                                                }
                                                if (var5 < 35) {
                                                    if (!var3.test(this.mc.field_1724.method_31548().method_5438(var5).method_7909())) {
                                                        var6 = 37106567;
                                                        continue;
                                                    }
                                                    var4 = var5;
                                                }
                                                var6 = 720372859;
                                            }
                                            break;
                                        }
                                    }
                                    case 565760200: 
                                }
                                break;
                            }
                            this.vw();
                            break;
                        }
                        default: {
                            if (this.fjh <= 0) {
                                var6 = 1669113087;
                                continue block19;
                            }
                            --this.fjh;
                            break block38;
                        }
                        case 1066840359: {
                            if (!InputUtil.mc(this.rd.fh())) break block38;
                            this.at = true;
                            this.fjh = 4;
                            break block38;
                        }
                        case 1107365575: {
                            if (this.dk < this.wb.fzg()) {
                                ++this.dk;
                                return;
                            }
                            var6 = 1525695232;
                            continue block19;
                        }
                        case 1263401793: {
                            return;
                        }
                        case 1273782832: {
                            if (this.mc.field_1724 == null) {
                                return;
                            }
                            var6 = 1122670109;
                            continue block19;
                        }
                    }
                    var6 = 396881561;
                    continue;
                }
                var6 = -235377585;
            }
        }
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
        this.dk = 0;
        this.at = false;
        this.tg = false;
        this.li = false;
    }
}

