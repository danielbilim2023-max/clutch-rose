/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderPass
 *  net.minecraft.class_10865
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package dev.krypton.mixin;

import com.mojang.blaze3d.systems.RenderPass;
import kr.RenderPassHook;
import net.minecraft.class_10865;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={class_10865.class})
public abstract class GlBackendMixin
implements RenderPassHook {
    @Unique
    private int x;
    @Unique
    private int y;
    @Unique
    private int width;
    @Unique
    private int height;
    @Unique
    private boolean set;

    @Override
    public void ola(int var1, int var2, int var3, int var4) {
        this.x = var1;
        this.y = var2;
        this.width = var3;
        this.height = var4;
        this.set = true;
    }

    @Override
    public void ni() {
        this.set = false;
    }

    @Override
    @Deprecated
    public void lv(RenderPass var1) {
        if (this.set) {
            var1.enableScissor(this.x, this.y, this.width, this.height);
        }
    }
}

