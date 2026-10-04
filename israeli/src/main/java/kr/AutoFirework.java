/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1304
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 *  net.minecraft.class_9334
 */
package kr;

import java.util.Objects;
import kr.BooleanSetting;
import kr.ElytraGlide;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.ItemUseReturnEvent;
import kr.KeybindSetting;
import kr.KryptonClient;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_9334;

public class AutoFirework
extends Module {
    public KeybindSetting rd;
    public NumberSetting wb;
    public BooleanSetting ks;
    public NumberSetting oht;
    public boolean at;
    public boolean tg;
    public int dk;
    public int fd;
    public int nm;
    public int jl;

    public AutoFirework() {
        super("Auto Firework", "Switches to a firework and uses it when you press a bind.", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Firework");
        String var2 = "Auto Firework";
        boolean var14 = false;
        StringBuilder var31 = new StringBuilder("Switches to a firework and uses it when you press a bind.");
        var10001 = false;
        var10002 = new StringBuilder("Activate Key");
        this.rd = new KeybindSetting("Activate Key", -1, false);
        var10001 = false;
        var10002 = new StringBuilder("Delay");
        this.wb = new NumberSetting("Delay", 0.0, 20.0, 0.0, 1.0);
        var10001 = false;
        var10002 = new StringBuilder("Switch Back");
        this.ks = new BooleanSetting("Switch Back", true);
        var10001 = false;
        var10002 = new StringBuilder("Switch Delay");
        NumberSetting var11 = new NumberSetting("Switch Delay", 0.0, 20.0, 0.0, 1.0);
        boolean var24 = false;
        var31 = new StringBuilder("Delay after using firework before switching back.");
        NumberSetting var10000 = this.oht = var11.oih("Delay after using firework before switching back.");
        BooleanSetting var12 = this.ks;
        Objects.requireNonNull(var12);
        var10000.visible(var12::ax);
        this.addSettings(this.rd, this.wb, this.ks, this.oht);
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
        block19: {
            int var2 = 561129078;
            if (this.mc.field_1755 != null) break block19;
            var2 = -2066111728;
            block11: while (true) {
                block20: {
                    switch ((var2 ^ 0x7F5D24C) + 660598310 + 757787881 - 594973668 - 1837293442 + 1348317634) {
                        case -1759802681: {
                            if (this.jl > 0) {
                                --this.jl;
                                return;
                            }
                            var2 = 403369108;
                            continue block11;
                        }
                        case -1541027043: {
                            return;
                        }
                        default: {
                            if (!this.tg) {
                                this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                                this.tg = true;
                            }
                            var2 = 836865083;
                            continue block11;
                        }
                        case -886593052: {
                            this.vw();
                            break;
                        }
                        case 268590589: {
                            if (!this.mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833) || this.mc.field_1724.method_31548().method_7391().method_31574(class_1802.field_8639) || this.mc.field_1724.method_6047().method_7909().method_57347().method_57832(class_9334.field_50075) || this.mc.field_1724.method_6047().method_58694(class_9334.field_54196) != null) break block20;
                            this.at = true;
                            break block20;
                        }
                        case 725941838: {
                            if (!this.at) break;
                            if (this.fd == -1) {
                                this.fd = this.mc.field_1724.method_31548().method_67532();
                            }
                            var2 = 1480403667;
                            continue block11;
                        }
                        case 871258179: {
                            if (this.mc.field_1724 != null && InputUtil.mc(this.rd.fh()) && (KryptonClient.euq.bs.is(ElytraGlide.class).isEnabled() || this.mc.field_1724.method_6128())) {
                                var2 = -68774178;
                                continue block11;
                            }
                            break block20;
                        }
                        case 968139845: {
                            if (this.dk < this.wb.fzg()) {
                                ++this.dk;
                                return;
                            }
                            var2 = -1597825880;
                            continue block11;
                        }
                        case 1241741282: {
                            if (!this.ks.ax()) {
                                var2 = -1328725451;
                                continue block11;
                            }
                            this.st();
                            break;
                        }
                        case 1941443082: {
                            if (!InventoryUtil.vzb(class_1802.field_8639)) {
                                this.vw();
                                return;
                            }
                            var2 = 573593750;
                            continue block11;
                        }
                    }
                    var2 = -1748802562;
                    continue;
                }
                var2 = 278935215;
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
        this.dk = 0;
        this.nm = 0;
        this.jl = 4;
        this.at = false;
        this.tg = false;
    }

    @EventHandler
    public void da(ItemUseReturnEvent var1) {
        int var2 = -1828180482;
        if (this.mc.field_1724.method_6047().method_31574(class_1802.field_8639)) {
            this.tg = true;
        }
        var2 = -2034558229;
        block3: while (true) {
            switch (((var2 ^ 0x42291F7D) + 749931698 - 10710295 ^ 0x68412B48 ^ 0x40C216A0) - 1146434121) {
                default: {
                    if (this.jl > 0) {
                        var1.li();
                    }
                    var2 = -1947980222;
                    continue block3;
                }
                case -1727350039: 
            }
            break;
        }
    }
}

