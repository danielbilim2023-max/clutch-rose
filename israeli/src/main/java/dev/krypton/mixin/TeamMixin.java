/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_268
 *  net.minecraft.class_270
 *  net.minecraft.class_5250
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.mixin;

import kr.FakeStats;
import kr.KryptonClient;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_270;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_268.class})
public class TeamMixin {
    @Inject(method={"method_1142(Lnet/minecraft/class_270;Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;"}, at={@At(value="RETURN")}, cancellable=true)
    private static void onDecorateName(class_270 var0, class_2561 var1, CallbackInfoReturnable<class_5250> var2) {
        class_5250 var4;
        class_2561 var5;
        FakeStats var3 = (FakeStats)KryptonClient.euq.bs.is(FakeStats.class);
        if (var3 != null && var3.isEnabled() && (var5 = var3.ln((class_2561)(var4 = (class_5250)var2.getReturnValue()))) != var4) {
            var2.setReturnValue((Object)((class_5250)var5));
        }
    }
}

