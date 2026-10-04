/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_329
 *  net.minecraft.class_332
 *  net.minecraft.class_9779
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.InventoryProtector;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_329.class})
public class InGameHudHotbarMixin {
    @Inject(method={"method_1759"}, at={@At(value="HEAD")})
    private void krypton$hotbarHead(class_332 var1, class_9779 var2, CallbackInfo var3) {
        InventoryProtector.hotbarActive = true;
    }

    @Inject(method={"method_1759"}, at={@At(value="TAIL")})
    private void krypton$hotbarTail(class_332 var1, class_9779 var2, CallbackInfo var3) {
        InventoryProtector.hotbarActive = false;
    }
}

