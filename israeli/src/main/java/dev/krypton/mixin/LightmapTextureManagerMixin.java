/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.GpuTexture
 *  net.minecraft.class_3695
 *  net.minecraft.class_765
 *  net.minecraft.class_9848
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import kr.Fullbright;
import kr.KryptonClient;
import net.minecraft.class_3695;
import net.minecraft.class_765;
import net.minecraft.class_9848;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_765.class})
public abstract class LightmapTextureManagerMixin {
    @Shadow
    @Final
    private GpuTexture field_57927;

    @Inject(method={"method_3313"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_3695;method_15396(Ljava/lang/String;)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void update$skip(float var1, CallbackInfo var2, @Local class_3695 var3) {
        if (((Fullbright)KryptonClient.euq.bs.is(Fullbright.class)).isEnabled()) {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.field_57927, class_9848.method_61324((int)255, (int)255, (int)255, (int)255));
            var3.method_15407();
            var2.cancel();
        }
    }
}

