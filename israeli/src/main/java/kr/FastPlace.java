/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1747
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1811
 *  net.minecraft.class_9334
 */
package kr;

import kr.BooleanSetting;
import kr.EventHandler;
import kr.ItemUseReturnEvent;
import kr.Module;
import kr.ModuleCategory;
import kr.NumberSetting;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1811;
import net.minecraft.class_9334;

public class FastPlace
extends Module {
    public BooleanSetting otc;
    public BooleanSetting avo;
    public BooleanSetting yaa;
    public NumberSetting wb;

    public FastPlace() {
        super("Fast Place", "Spams use action.", -1, ModuleCategory.MISC);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Fast Place");
        String var2 = "Fast Place";
        boolean var12 = false;
        StringBuilder var27 = new StringBuilder("Spams use action.");
        var10001 = false;
        var10002 = new StringBuilder("Only XP");
        this.otc = new BooleanSetting("Only XP", false);
        var10001 = false;
        var10002 = new StringBuilder("Blocks");
        this.avo = new BooleanSetting("Blocks", true);
        var10001 = false;
        var10002 = new StringBuilder("Items");
        this.yaa = new BooleanSetting("Items", true);
        var10001 = false;
        var10002 = new StringBuilder("Delay");
        this.wb = new NumberSetting("Delay", 0.0, 10.0, 0.0, 1.0);
        this.avo.visible(() -> !this.otc.ax());
        this.yaa.visible(() -> !this.otc.ax());
        this.addSettings(this.otc, this.avo, this.yaa, this.wb);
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
    public void da(ItemUseReturnEvent var1) {
        int var6 = -1911808128;
        class_1799 var2 = this.mc.field_1724.method_6047();
        class_1799 var3 = this.mc.field_1724.method_6079();
        class_1792 var4 = var2.method_7909();
        class_1792 var5 = this.mc.field_1724.method_6079().method_7909();
        if (var2.method_31574(class_1802.field_8287) || var3.method_31574(class_1802.field_8287) || !this.otc.ax()) {
            var6 = -1347587113;
            block11: while (true) {
                switch (var6 + 1177737346 + 800294109 + 876855916 + 1085128146 - 169878805 ^ 0x2F031128) {
                    case -2060280309: {
                        if (!(var4 instanceof class_1811) && !(var5 instanceof class_1811)) {
                            var6 = 1323825646;
                            continue block11;
                        }
                        var6 = 602020283;
                        continue block11;
                    }
                    case -1928858241: {
                        if (!(var2.method_31574(class_1802.field_23141) || var2.method_31574(class_1802.field_8801) || var3.method_31574(class_1802.field_23141) || var3.method_31574(class_1802.field_8801))) {
                            var6 = -914762085;
                            continue block11;
                        }
                        var6 = 812103538;
                        continue block11;
                    }
                    case -1359645797: {
                        if (this.avo.ax()) break;
                        return;
                    }
                    case -1083818633: {
                        if (this.otc.ax()) break;
                        if (!(var4 instanceof class_1747) && !(var5 instanceof class_1747)) {
                            var6 = -2004457516;
                            continue block11;
                        }
                        var6 = -1589728725;
                        continue block11;
                    }
                    case 10265438: {
                        var1.yrb = this.wb.fzg();
                        return;
                    }
                    case 283880921: {
                        if (var5.method_57347().method_58694(class_9334.field_50075) != null) {
                            return;
                        }
                        var6 = -1051907121;
                        continue block11;
                    }
                    case 551562556: {
                        if (var4.method_57347().method_58694(class_9334.field_50075) != null) {
                            return;
                        }
                        var6 = 1597047913;
                        continue block11;
                    }
                    case 731562859: {
                        return;
                    }
                    default: {
                        return;
                    }
                    case 1178415476: {
                        if (this.yaa.ax()) break;
                        return;
                    }
                }
                var6 = 791380876;
            }
        }
    }
}

