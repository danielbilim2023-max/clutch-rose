/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_4048
 *  net.minecraft.class_4050
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.mixin;

import kr.KryptonClient;
import kr.StaticHitboxes;
import kr.SwingSpeed;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1309.class})
public abstract class LivingEntityMixin {
    @Inject(method={"method_55694"}, at={@At(value="HEAD")}, cancellable=true)
    private void getBaseDimensions(class_4050 var1, CallbackInfoReturnable<class_4048> var2) {
        LivingEntityMixin livingEntityMixin = this;
        if (livingEntityMixin instanceof class_1657) {
            class_1657 var3 = (class_1657)livingEntityMixin;
            if (var3.method_7340()) {
                return;
            }
            StaticHitboxes var5 = (StaticHitboxes)KryptonClient.euq.bs.is(StaticHitboxes.class);
            if (var5.isEnabled()) {
                var2.setReturnValue((Object)class_4048.method_18384((float)0.6f, (float)1.8f).method_55685(1.62f));
            }
        }
    }

    @Inject(method={"method_6028"}, at={@At(value="HEAD")}, cancellable=true)
    private void modifySwingDuration(CallbackInfoReturnable<Integer> var1) {
        SwingSpeed var4;
        class_1657 var2;
        LivingEntityMixin livingEntityMixin = this;
        if (livingEntityMixin instanceof class_1657 && (var2 = (class_1657)livingEntityMixin).method_7340() && KryptonClient.euq != null && KryptonClient.euq.bs != null && (var4 = (SwingSpeed)KryptonClient.euq.bs.is(SwingSpeed.class)) != null && var4.isEnabled()) {
            var1.setReturnValue((Object)var4.sh());
        }
    }
}

