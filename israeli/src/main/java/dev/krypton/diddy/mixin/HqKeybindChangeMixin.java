/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.diddy.mixin;

import dev.krypton.diddy.DiddyEntrypoint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets={"kr/KeybindSetting"}, priority=2000)
public abstract class HqKeybindChangeMixin {
    @Inject(method={"zzu"}, at={@At(value="TAIL")}, require=0)
    private void krypton$syncKeybindSetting(int var1, CallbackInfo var2) {
        DiddyEntrypoint.syncKeybindOwner(this);
        DiddyEntrypoint.saveConfig();
    }
}

