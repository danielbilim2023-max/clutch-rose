/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1657
 *  net.minecraft.class_1802
 */
package kr;

import java.util.Objects;
import kr.BooleanSetting;
import kr.EventHandler;
import kr.InputUtil;
import kr.InventoryUtil;
import kr.KeybindSetting;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import kr.WorldTickEvent;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1802;

public class KeyPearl
extends Module {
    public KeybindSetting rd;
    public NumberSetting wb;
    public BooleanSetting ks;
    public NumberSetting oht;
    public BooleanSetting oau;
    public boolean at;
    public boolean tg;
    public int dk;
    public int fd;
    public int nm;

    public KeyPearl() {
        super("Key Pearl", "Switches to an ender pearl and throws it when you press a bind", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Key Pearl");
        String var2 = "Key Pearl";
        boolean var17 = false;
        StringBuilder var34 = new StringBuilder("Switches to an ender pearl and throws it when you press a bind");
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
        boolean var27 = false;
        var34 = new StringBuilder("Delay after throwing pearl before switching back");
        this.oht = var11.oih("Delay after throwing pearl before switching back");
        var10001 = false;
        var10002 = new StringBuilder("Silent Switch");
        BooleanSetting var14 = new BooleanSetting("Silent Switch", false);
        boolean var31 = false;
        var34 = new StringBuilder("Prevents Switching to another slot when throwing pearls.");
        this.oau = var14.aud("Prevents Switching to another slot when throwing pearls.");
        NumberSetting var10000 = this.oht;
        BooleanSetting var15 = this.ks;
        Objects.requireNonNull(var15);
        var10000.visible(var15::ax);
        this.addSettings(this.rd, this.wb, this.ks, this.oht, this.oau);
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
        int var3 = 8591958;
        if (this.mc.field_1755 == null) {
            var3 = -1797328919;
            block8: while (true) {
                switch (((var3 - 359177458 ^ 0x67F26293 ^ 0x55DAD38F) - 1616484727 ^ 0x7ABDAB5) + 1440263604) {
                    case -606183394: {
                        return;
                    }
                    case -274820566: {
                        InventoryUtil.vzb(class_1802.field_8634);
                        if (this.dk < this.wb.fzg()) {
                            ++this.dk;
                            return;
                        }
                        var3 = 919695941;
                        continue block8;
                    }
                    case -227510448: {
                        this.vw();
                        break;
                    }
                    case 187022881: {
                        if (!this.tg) {
                            class_1269 var2 = this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, class_1268.field_5808);
                            if (var2.method_23665() && var2.method_23665() && !this.oau.ax()) {
                                this.mc.field_1724.method_6104(class_1268.field_5808);
                            }
                            this.tg = true;
                        }
                        var3 = 612721098;
                        continue block8;
                    }
                    case 598367422: {
                        if (!this.at) break;
                        if (this.fd == -1) {
                            this.fd = this.mc.field_1724.method_31548().method_67532();
                        }
                        var3 = -497547752;
                        continue block8;
                    }
                    case 826913964: {
                        if (!this.ks.ax()) {
                            var3 = -551175506;
                            continue block8;
                        }
                        this.st();
                        break;
                    }
                    default: {
                        if (InputUtil.mc(this.rd.fh())) {
                            this.at = true;
                        }
                        var3 = 778394396;
                        continue block8;
                    }
                }
                var3 = -443985860;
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
        this.at = false;
        this.tg = false;
    }
}

