/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 *  net.minecraft.class_465
 */
package kr;

import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.WorldTickEvent;
import net.minecraft.class_1657;
import net.minecraft.class_465;

public class AutoJumpReset
extends Module {
    public AutoJumpReset() {
        super("Auto Jump Reset", "Automatically jumps when taking knockback", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Auto Jump Reset");
        String var2 = "Auto Jump Reset";
        boolean var4 = false;
        StringBuilder var10 = new StringBuilder("Automatically jumps when taking knockback");
    }

    @EventHandler
    public void gd(WorldTickEvent var1) {
        if (!(this.mc.field_1755 instanceof class_465 || this.mc.field_1724.method_6039() || this.mc.field_1724.method_6115() || this.mc.field_1724.method_5799() || !(this.mc.field_1724.method_6065() instanceof class_1657) || !this.mc.field_1724.method_6065().method_24828() || this.mc.field_1724.method_6065().field_6235 <= 0 || this.mc.field_1724.method_6065().field_6235 >= 10 || this.mc.field_1724.method_6065().field_6235 != this.mc.field_1724.method_6065().field_6254 - 1 || this.mc.field_1724.method_6065().method_5809())) {
            this.mc.field_1724.method_6043();
        }
    }
}

