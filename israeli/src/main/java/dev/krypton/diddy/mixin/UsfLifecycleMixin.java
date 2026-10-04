/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package dev.krypton.diddy.mixin;

import dev.krypton.diddy.DiddyEntrypoint;
import java.util.List;
import java.util.function.BiConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets={"kr/Module"}, priority=2000)
public abstract class UsfLifecycleMixin {
    @Shadow
    public List toggleListeners;
    @Shadow
    public boolean enabled;

    @Shadow
    public abstract void onEnable();

    @Shadow
    public abstract void onDisable();

    @Overwrite
    public void setEnabled(boolean var1) {
        if (this.enabled != var1) {
            this.enabled = var1;
            if (!DiddyEntrypoint.shouldSkipModuleLifecycle(this)) {
                try {
                    if (var1) {
                        this.onEnable();
                    } else {
                        this.onDisable();
                    }
                }
                catch (Throwable var7) {
                    DiddyEntrypoint.fallbackModuleLifecycle(this, var1);
                }
            }
            if (this.toggleListeners != null) {
                for (Object var3 : this.toggleListeners) {
                    if (!(var3 instanceof BiConsumer)) continue;
                    BiConsumer var4 = (BiConsumer)var3;
                    try {
                        var4.accept(this, var1);
                    }
                    catch (Throwable throwable) {}
                }
            }
            DiddyEntrypoint.saveConfig();
        }
    }
}

