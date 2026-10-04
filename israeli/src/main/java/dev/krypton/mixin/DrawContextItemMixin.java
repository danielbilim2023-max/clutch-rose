/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1799
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.InventoryProtector;
import kr.KryptonClient;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_332.class})
public class DrawContextItemMixin {
    private static boolean hideHotbarItem(class_1799 var0) {
        InventoryProtector mod;
        if (var0 == null || var0.method_7960()) {
            return false;
        }
        if (!InventoryProtector.active()) {
            return false;
        }
        try {
            KryptonClient m = KryptonClient.euq;
            mod = (InventoryProtector)m.xp().is(InventoryProtector.class);
            if (mod == null) {
                return false;
            }
        }
        catch (Throwable ignored) {
            return false;
        }
        boolean all = false;
        try {
            all = mod.hideAll != null && mod.hideAll.ax();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!all && !InventoryProtector.shouldHide(var0)) {
            return false;
        }
        if (InventoryProtector.hotbarActive) {
            return mod.hideHotbar.ax();
        }
        return mod.hideInventory.ax() && InventoryProtector.isCursorStack(var0);
    }

    @Inject(method={"method_51423"}, at={@At(value="HEAD")}, cancellable=true)
    private void krypton$hideHotbarItem(class_1309 var1, class_1799 var2, int var3, int var4, int var5, CallbackInfo var6) {
        if (DrawContextItemMixin.hideHotbarItem(var2)) {
            var6.cancel();
        }
    }

    @Inject(method={"method_51431"}, at={@At(value="HEAD")}, cancellable=true)
    private void krypton$hideHotbarOverlay(class_327 var1, class_1799 var2, int var3, int var4, CallbackInfo var5) {
        if (DrawContextItemMixin.hideHotbarItem(var2)) {
            var5.cancel();
        }
    }
}

