/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.diddy.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={"kr/ClickGuiScreen"}, priority=2000)
public abstract class VpInputMixin {
    @Inject(method={"method_25421"}, at={@At(value="HEAD")}, cancellable=true)
    private void krypton$doNotPauseGame(CallbackInfoReturnable<Boolean> var1) {
        var1.setReturnValue((Object)false);
    }
}

