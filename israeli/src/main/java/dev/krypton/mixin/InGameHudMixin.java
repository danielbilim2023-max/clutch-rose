/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_329
 *  net.minecraft.class_332
 *  net.minecraft.class_9779
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.EventBus;
import kr.Hud;
import kr.HudDragHandler;
import kr.HudRenderEvent;
import kr.KryptonClient;
import kr.ModScreen;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_329.class})
public class InGameHudMixin {
    @Inject(method={"method_1753"}, at={@At(value="HEAD")})
    private void onRenderHud(class_332 var1, class_9779 var2, CallbackInfo var3) {
        HudRenderEvent var4 = new HudRenderEvent(var1, var2.method_60637(true));
        EventBus.ae(var4);
        HudDragHandler.ao(var1);
    }

    @Inject(method={"method_1765"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderStatusEffects(class_332 var1, class_9779 var2, CallbackInfo var3) {
        Hud var4 = (Hud)KryptonClient.euq.xp().is(Hud.class);
        if (var4 != null && var4.isEnabled()) {
            var3.cancel();
        }
    }

    @Inject(method={"method_1736"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderCrosshair(class_332 var1, class_9779 var2, CallbackInfo var3) {
        if (KryptonClient.lr.field_1755 instanceof ModScreen) {
            var3.cancel();
        }
    }
}

