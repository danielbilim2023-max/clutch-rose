/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1937
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_2818
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.mixin;

import kr.BlockUpdateEvent;
import kr.EventBus;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_2818.class})
public class WorldChunkMixin {
    @Shadow
    @Final
    class_1937 field_12858;

    @Inject(method={"method_12010"}, at={@At(value="TAIL")})
    private void onSetBlockState(class_2338 var1, class_2680 var2, int var3, CallbackInfoReturnable<class_2680> var4) {
        if (this.field_12858.method_8608()) {
            EventBus.ae(new BlockUpdateEvent(var1, (class_2680)var4.getReturnValue(), var2));
        }
    }
}

