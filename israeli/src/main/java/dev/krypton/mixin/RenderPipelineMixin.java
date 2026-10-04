/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.krypton.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import kr.LineSmoothPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={RenderPipeline.class})
public abstract class RenderPipelineMixin
implements LineSmoothPipeline {
    @Unique
    private boolean lineSmooth;

    @Override
    public void obu(boolean var1) {
        this.lineSmooth = var1;
    }

    @Override
    public boolean up() {
        return this.lineSmooth;
    }
}

