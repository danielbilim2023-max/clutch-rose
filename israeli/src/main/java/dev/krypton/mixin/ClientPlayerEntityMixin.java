/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import com.mojang.authlib.GameProfile;
import kr.EventBus;
import kr.MovementPacketsEvent;
import kr.PlayerTickEvent;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_746.class})
public class ClientPlayerEntityMixin
extends class_742 {
    @Shadow
    @Final
    protected class_310 field_3937;

    public ClientPlayerEntityMixin(class_638 var1, GameProfile var2) {
        super(var1, var2);
    }

    @Inject(method={"method_3136"}, at={@At(value="HEAD")})
    private void onSendMovementPackets(CallbackInfo var1) {
        EventBus.ae(new MovementPacketsEvent());
    }

    @Inject(method={"method_5773"}, at={@At(value="HEAD")})
    private void onPlayerTick(CallbackInfo var1) {
        EventBus.ae(new PlayerTickEvent());
    }
}

