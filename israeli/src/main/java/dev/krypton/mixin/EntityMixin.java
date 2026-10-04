/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_238
 *  net.minecraft.class_4048
 *  net.minecraft.class_4050
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.krypton.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import kr.EntityPoseEvent;
import kr.EventBus;
import kr.Freecam;
import kr.KryptonClient;
import kr.RealHitbox;
import kr.TargetingMarginEvent;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1297.class})
public abstract class EntityMixin {
    @Shadow
    private class_4048 field_18065;

    @Inject(method={"method_5871"}, at={@At(value="HEAD")}, cancellable=true)
    private void getTargetingMargin(CallbackInfoReturnable<Float> var1) {
        EventBus.ae(new TargetingMarginEvent((class_1297)this, var1));
    }

    @Inject(method={"method_18376"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetPose(CallbackInfoReturnable<class_4050> var1) {
        EventBus.ae(new EntityPoseEvent((class_1297)this, var1));
    }

    @Inject(method={"method_5872"}, at={@At(value="HEAD")}, cancellable=true)
    private void updateChangeLookDirection(double var1, double var3, CallbackInfo var5) {
        Freecam var6;
        if (this == KryptonClient.lr.field_1724 && (var6 = (Freecam)KryptonClient.euq.bs.is(Freecam.class)).isEnabled()) {
            var6.bi(var1 * 0.15, var3 * 0.15);
            var5.cancel();
        }
    }

    @Inject(method={"method_33332"}, at={@At(value="HEAD")}, cancellable=true)
    private void calculateBoundingBox(CallbackInfoReturnable<class_238> var1) {
        EntityMixin entityMixin = this;
        if (entityMixin instanceof class_1309) {
            class_1657 var4;
            class_1309 var3 = (class_1309)entityMixin;
            if (var3 instanceof class_1657 && (var4 = (class_1657)var3).method_7340()) {
                return;
            }
            RealHitbox var5 = (RealHitbox)KryptonClient.euq.bs.is(RealHitbox.class);
            if (var5 == null || !var5.isEnabled()) {
                return;
            }
            var1.setReturnValue((Object)this.field_18065.method_30231(var3.field_6014, var3.field_6036, var3.field_5969));
        }
    }

    @ModifyReturnValue(method={"method_18376"}, at={@At(value="RETURN")})
    private class_4050 modifyGetPose(class_4050 var1) {
        if (this != KryptonClient.lr.field_1724) {
            return var1;
        }
        return var1 == class_4050.field_18081 && !KryptonClient.lr.field_1724.method_5715() ? class_4050.field_18076 : var1;
    }
}

