/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_2824
 *  net.minecraft.class_2824$class_5908
 *  net.minecraft.class_310
 */
package kr;

import kr.EntityInteractHandler;
import kr.EventHandler;
import kr.Module;
import kr.ModuleCategory;
import kr.PacketSendEvent;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_310;

public class CrystalOptimizer
extends Module {
    public CrystalOptimizer() {
        super("Crystal Optimizer", "Makes your crystals disappear faster client-side so you can place crystals faster", -1, ModuleCategory.COMBAT);
        boolean var10001 = false;
        StringBuilder var10002 = new StringBuilder("Crystal Optimizer");
        String var2 = "Crystal Optimizer";
        boolean var4 = false;
        StringBuilder var9 = new StringBuilder("Makes your crystals disappear faster client-side so you can place crystals faster");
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
    public void arl(PacketSendEvent var1) {
        class_2596 class_25962 = var1.emx;
        if (class_25962 instanceof class_2824) {
            class_2824 var2 = (class_2824)class_25962;
            var2.method_34209((class_2824.class_5908)new EntityInteractHandler(this));
        }
    }

    public static class_310 xtg(CrystalOptimizer var0) {
        return var0.mc;
    }

    public static class_310 uo(CrystalOptimizer var0) {
        return var0.mc;
    }

    public static class_310 yus(CrystalOptimizer var0) {
        return var0.mc;
    }
}

