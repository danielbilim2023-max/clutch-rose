/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1304
 *  net.minecraft.class_1657
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_304
 *  net.minecraft.class_3675$class_306
 */
package kr;

import kr.EventHandler;
import kr.InventoryUtil;
import kr.ItemUseEvent;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldTickEvent;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_3675;

public class ElytraGlide
extends Module {
    public boolean pc;
    public boolean von;
    public boolean gxc;

    public ElytraGlide() {
        super("Elytra Glide", "Starts flying when attempting to use a firework", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Elytra Glide");
        String var2 = "Elytra Glide";
        boolean var4 = false;
        StringBuilder var11 = new StringBuilder("Starts flying when attempting to use a firework");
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
        int var3 = -1360543874;
        if (this.mc.field_1755 == null) {
            var3 = 1199935102;
            block6: while (true) {
                switch (((var3 ^ 0x2371FDA0 ^ 0x1A391A5D) + 583313194 ^ 0x2800CC28) - 1098644322 ^ 0x5EC9FA4B) {
                    case -131449322: {
                        if (!this.pc) break;
                        if (this.von) {
                            int var2 = this.mc.field_1724.method_31548().method_67532();
                            if (!this.mc.field_1724.method_6047().method_31574(class_1802.field_8639) && !InventoryUtil.vzb(class_1802.field_8639)) {
                                return;
                            }
                            this.mc.field_1761.method_2919((class_1657)this.mc.field_1724, this.mc.field_1724.method_6058());
                            this.mc.field_1724.method_31548().method_61496(var2);
                            this.von = false;
                            this.pc = false;
                            return;
                        }
                        var3 = 1360801110;
                        continue block6;
                    }
                    case 56150417: {
                        class_304.method_1416((class_3675.class_306)this.mc.field_1690.field_1903.method_1429(), (boolean)true);
                        this.gxc = true;
                        this.von = true;
                        break;
                    }
                    case 383720296: {
                        if (this.gxc) {
                            this.gxc = false;
                            class_304.method_1416((class_3675.class_306)this.mc.field_1690.field_1903.method_1429(), (boolean)false);
                            return;
                        }
                        var3 = -1529730160;
                        continue block6;
                    }
                    default: {
                        if (!this.mc.field_1724.method_24828()) {
                            var3 = -1392387049;
                            continue block6;
                        }
                        class_304.method_1416((class_3675.class_306)this.mc.field_1690.field_1903.method_1429(), (boolean)true);
                        this.gxc = true;
                        break;
                    }
                    case 1906845433: {
                        return;
                    }
                }
                var3 = 256936687;
            }
        }
    }

    @EventHandler
    public void lrl(ItemUseEvent var1) {
        class_1799 var2 = this.mc.field_1724.method_6047();
        if (var2.method_7909().equals(class_1802.field_8639) && this.mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833) && !this.mc.field_1724.method_6128()) {
            this.pc = true;
        }
    }
}

