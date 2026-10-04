/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package dev.krypton.mixin;

import kr.CapabilityTrackerExt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets={"com/mojang/blaze3d/opengl/GlStateManager$class_1018"})
public abstract class CapabilityTrackerMixin
implements CapabilityTrackerExt {
    @Shadow
    private boolean field_5051;

    @Shadow
    public abstract void method_4470(boolean var1);

    @Override
    public boolean ei() {
        return this.field_5051;
    }

    @Override
    public void gx(boolean var1) {
        this.method_4470(var1);
    }
}

