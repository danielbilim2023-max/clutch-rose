/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import kr.BlurSampleUbo;
import kr.BlurUbo;
import kr.GlassUbo;
import kr.MeshUbo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={RenderSystem.class})
public abstract class RenderSystemMixin {
    @Inject(method={"flipFrame"}, at={@At(value="TAIL")})
    private static void krypton$flipFrame(CallbackInfo var0) {
        MeshUbo.axww();
        BlurUbo.tw();
        BlurSampleUbo.kz();
        GlassUbo.ny();
    }
}

