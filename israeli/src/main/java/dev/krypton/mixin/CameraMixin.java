/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.class_1297
 *  net.minecraft.class_1937
 *  net.minecraft.class_4184
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package dev.krypton.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import kr.FreeLook;
import kr.Freecam;
import kr.KryptonClient;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={class_4184.class})
public class CameraMixin {
    @Shadow
    private boolean field_18719;
    @Unique
    private float tickDelta;

    @Inject(method={"method_19321"}, at={@At(value="HEAD")})
    private void onUpdateHead(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
        this.tickDelta = var5;
    }

    @ModifyArgs(method={"method_19321"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19327(DDD)V"))
    private void update(Args var1) {
        Freecam var2 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
        if (var2.isEnabled()) {
            var1.set(0, (Object)var2.lh(this.tickDelta));
            var1.set(1, (Object)var2.tx(this.tickDelta));
            var1.set(2, (Object)var2.osc(this.tickDelta));
        }
    }

    @ModifyArgs(method={"method_19321"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19325(FF)V"))
    private void onUpdateSetRotationArgs(Args var1) {
        Freecam var2 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
        FreeLook var3 = (FreeLook)KryptonClient.euq.bs.is(FreeLook.class);
        if (var3.isEnabled()) {
            var1.set(0, (Object)Float.valueOf(var3.bmd));
            var1.set(1, (Object)Float.valueOf(var3.beu));
        }
        if (var2.isEnabled()) {
            var1.set(0, (Object)Float.valueOf((float)var2.ykl(this.tickDelta)));
            var1.set(1, (Object)Float.valueOf((float)var2.fue(this.tickDelta)));
        }
    }

    @ModifyArgs(method={"method_19321"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19327(DDD)V"))
    private void onUpdateSetPosArgs(Args var1, @Local(argsOnly=true) float var2) {
        Freecam var3 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
        if (var3.isEnabled()) {
            var1.set(0, (Object)var3.lh(var2));
            var1.set(1, (Object)var3.tx(var2));
            var1.set(2, (Object)var3.osc(var2));
        }
    }

    @Inject(method={"method_19321"}, at={@At(value="TAIL")})
    private void onUpdateTail(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
        Freecam var7 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
        if (var7.isEnabled()) {
            this.field_18719 = true;
        }
    }

    @Inject(method={"method_19318"}, at={@At(value="HEAD")}, cancellable=true)
    private void onClipToSpaceHead(float var1, CallbackInfoReturnable<Float> var2) {
        Freecam var3 = (Freecam)KryptonClient.euq.bs.is(Freecam.class);
        if (var3.isEnabled()) {
            var2.setReturnValue((Object)Float.valueOf(0.0f));
        } else {
            FreeLook var4 = (FreeLook)KryptonClient.euq.bs.is(FreeLook.class);
            if (var4.isEnabled() && var4.eo.ax()) {
                var2.setReturnValue((Object)Float.valueOf(var1));
            }
        }
    }
}

