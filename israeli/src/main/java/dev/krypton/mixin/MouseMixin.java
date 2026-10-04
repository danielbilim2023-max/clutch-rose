/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1041
 *  net.minecraft.class_11909
 *  net.minecraft.class_11910
 *  net.minecraft.class_310
 *  net.minecraft.class_312
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.krypton.mixin;

import kr.CameraMode;
import kr.EventBus;
import kr.FreeLook;
import kr.KryptonClient;
import kr.MouseEvent;
import kr.MouseScrollEvent;
import net.minecraft.class_1041;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_312.class})
public abstract class MouseMixin {
    @Shadow
    @Final
    private class_310 field_1779;

    @Shadow
    public abstract double method_68879(class_1041 var1);

    @Shadow
    public abstract double method_68883(class_1041 var1);

    @Inject(method={"method_1601"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMouseButton(long var1, class_11910 var3, int var4, CallbackInfo var5) {
        if (var3.comp_4801() != -1) {
            class_11909 var6 = new class_11909(this.method_68879(this.field_1779.method_22683()), this.method_68883(this.field_1779.method_22683()), var3);
            MouseEvent var7 = new MouseEvent(var6, var1, var4);
            EventBus.ae(var7);
            if (var7.ay()) {
                var5.cancel();
            }
        }
    }

    @Inject(method={"method_1598"}, at={@At(value="HEAD")}, cancellable=true)
    private void onMouseScroll(long var1, double var3, double var5, CallbackInfo var7) {
        MouseScrollEvent var8 = new MouseScrollEvent(var5);
        EventBus.ae(var8);
        if (var8.ay()) {
            var7.cancel();
        }
    }

    @Redirect(method={"method_1606"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_746;method_5872(DD)V"))
    private void updateMouseChangeLookDirection(class_746 var1, double var2, double var4) {
        FreeLook var6 = (FreeLook)KryptonClient.euq.bs.is(FreeLook.class);
        if (var6 == null || !var6.isEnabled()) {
            var1.method_5872(var2, var4);
        } else if (var6.jw.zke(CameraMode.CAMERA)) {
            var6.bmd += (float)(var2 / (10.0 / var6.iaa.apn()));
            var6.beu += (float)(var4 / (10.0 / var6.iaa.apn()));
            if (Math.abs(var6.beu) > 90.0f) {
                var6.beu = var6.beu > 0.0f ? 90.0f : -90.0f;
            }
        } else {
            var1.method_5872(var2, var4);
        }
    }
}

