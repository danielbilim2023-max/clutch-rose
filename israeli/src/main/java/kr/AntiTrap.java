/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_1299
 *  net.minecraft.class_638
 */
package kr;

import dev.krypton.nativ.Loader;
import java.util.ArrayList;
import kr.EntitySpawnEvent;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.Setting;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_638;

public class AntiTrap
extends Module {
    public AntiTrap() {
        super("Anti Trap", "Module that helps you escape Polish traps", -1, ModuleCategory.DONUT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Anti Trap");
        String var2 = "Anti Trap";
        boolean var4 = false;
        StringBuilder var9 = new StringBuilder("Module that helps you escape Polish traps");
        this.addSettings(new Setting[0]);
    }

    @Override
    public native void onEnable();

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @EventHandler
    public void vab(EntitySpawnEvent var1) {
        if (this.cd(var1.rx.method_11169())) {
            var1.li();
        }
    }

    public void toi() {
        class_638 var1 = this.mc.field_1687;
        if (var1 != null) {
            ArrayList<class_1297> var2 = new ArrayList<class_1297>();
            var1.method_18112().forEach(var2x -> {
                if (var2x != null && this.cd(var2x.method_5864())) {
                    var2.add((class_1297)var2x);
                }
            });
            var2.forEach(var0 -> {
                if (!var0.method_31481()) {
                    var0.method_5650(class_1297.class_5529.field_26999);
                }
            });
        }
    }

    public boolean cd(class_1299 var1) {
        int var2 = -1847909596;
        var2 = var1 != null && (var1.equals(class_1299.field_6131) || var1.equals(class_1299.field_6126)) ? 483215857 : 715030736;
        return switch (((var2 ^ 0xBFF7A8B) - 1987807508 - 93985542 ^ 0x75F5C5D5) + 996507771 + 1487265877) {
            case -2097894523 -> true;
            default -> false;
        };
    }

    public static native void guard();

    static {
        Loader.init(AntiTrap.class);
    }
}

