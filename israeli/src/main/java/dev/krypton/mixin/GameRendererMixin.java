/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.class_11228
 *  net.minecraft.class_11246
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_4184
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  net.minecraft.class_757
 *  net.minecraft.class_758
 *  net.minecraft.class_758$class_4596
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package dev.krypton.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import kr.EventBus;
import kr.Freecam;
import kr.KryptonClient;
import kr.KryptonScreenRenderer;
import kr.RenderPipelines;
import kr.RenderState;
import kr.WorldRenderEvent;
import net.minecraft.class_11228;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={class_757.class})
public abstract class GameRendererMixin {
    @Shadow
    @Final
    class_11246 field_59966;
    @Shadow
    @Final
    private class_4184 field_18765;
    @Shadow
    @Final
    private class_310 field_4015;
    @Shadow
    @Final
    private class_11228 field_59965;
    @Shadow
    @Final
    private class_758 field_60793;
    @Unique
    private RenderState renderer;

    @Shadow
    protected abstract void method_3186(class_4587 var1, float var2);

    @Shadow
    protected abstract void method_3198(class_4587 var1, float var2);

    @Inject(method={"method_3188"}, at={@At(value="INVOKE_STRING", target="Lnet/minecraft/class_3695;method_15405(Ljava/lang/String;)V", args={"ldc=hand"})}, locals=LocalCapture.CAPTURE_FAILEXCEPTION)
    private void onRenderWorld(class_9779 var1, CallbackInfo var2, @Local(ordinal=0) Matrix4f var3, @Local(ordinal=1) Matrix4f var4, @Local(ordinal=0) float var5, @Local class_4587 var6) {
        if (KryptonClient.lr != null && KryptonClient.lr.field_1687 != null && KryptonClient.lr.field_1724 != null) {
            if (this.renderer == null) {
                this.renderer = new RenderState(RenderPipelines.jzm, RenderPipelines.jjm);
            }
            RenderSystem.getModelViewStack().pushMatrix().mul((Matrix4fc)var4);
            ((class_4587)KryptonClient.wwv).method_22903();
            this.method_3198((class_4587)KryptonClient.wwv, this.field_18765.method_55437());
            if (((Boolean)KryptonClient.lr.field_1690.method_42448().method_41753()).booleanValue()) {
                this.method_3186((class_4587)KryptonClient.wwv, this.field_18765.method_55437());
            }
            Matrix4f var7 = new Matrix4f((Matrix4fc)((class_4587)KryptonClient.wwv).method_23760().method_23761()).invert();
            RenderSystem.getModelViewStack().mul((Matrix4fc)var7);
            ((class_4587)KryptonClient.wwv).method_22909();
            RenderState.kfv(var3, new Matrix4f((Matrix4fc)var4).mul((Matrix4fc)var7));
            this.renderer.htr();
            EventBus.ae(new WorldRenderEvent(var6, this.renderer, var5, this.field_18765.method_71156().field_1352, this.field_18765.method_71156().field_1351, this.field_18765.method_71156().field_1350));
            this.renderer.otr(var6);
            RenderSystem.getModelViewStack().popMatrix();
        }
    }

    @Inject(method={"method_3202"}, at={@At(value="HEAD")}, cancellable=true)
    private void onShouldRenderBlockOutline(CallbackInfoReturnable<Boolean> var1) {
        if (((Freecam)KryptonClient.euq.xp().is(Freecam.class)).isEnabled()) {
            var1.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_3192"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift=At.Shift.AFTER)})
    private void onRenderGui(class_9779 var1, boolean var2, CallbackInfo var3) {
        class_437 class_4372 = this.field_4015.field_1755;
        if (class_4372 instanceof KryptonScreenRenderer) {
            KryptonScreenRenderer var4 = (KryptonScreenRenderer)class_4372;
            this.field_59966.method_70926();
            int var8 = (int)this.field_4015.field_1729.method_68879(this.field_4015.method_22683());
            int var6 = (int)this.field_4015.field_1729.method_68883(this.field_4015.method_22683());
            class_332 var7 = new class_332(this.field_4015, this.field_59966, var8, var6);
            var4.qpp(var7, var8, var6, var1.method_60636());
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.field_4015.method_1522().method_30278(), 1.0);
            this.field_59965.method_70890(this.field_60793.method_71109(class_758.class_4596.field_60101));
            this.field_59965.method_70879();
        }
    }
}

