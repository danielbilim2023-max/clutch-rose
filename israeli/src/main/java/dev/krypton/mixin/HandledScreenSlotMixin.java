/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1661
 *  net.minecraft.class_1735
 *  net.minecraft.class_332
 *  net.minecraft.class_465
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.InventoryProtector;
import kr.KryptonClient;
import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_332;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_465.class})
public class HandledScreenSlotMixin {
    @Inject(method={"method_2385"}, at={@At(value="HEAD")}, cancellable=true)
    private void krypton$hideInventorySlot(class_332 var1, class_1735 var2, int var3, int var4, CallbackInfo var5) {
        if (var2 == null || var2.field_7871 == null) {
            return;
        }
        if (!(var2.field_7871 instanceof class_1661)) {
            return;
        }
        if (!InventoryProtector.active()) {
            return;
        }
        try {
            KryptonClient m = KryptonClient.euq;
            InventoryProtector mod = (InventoryProtector)m.xp().is(InventoryProtector.class);
            if (mod == null || !mod.hideInventory.ax()) {
                return;
            }
        }
        catch (Throwable ignored) {
            return;
        }
        if (InventoryProtector.hideStack(var2.method_7677())) {
            var5.cancel();
        }
    }
}

