package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.render.ThreeDHands;

/**
 * Applies 3D Hands' scale/offset around the whole first-person hand pass.
 *
 * <p>Uses HEAD/RETURN on {@code HeldItemRenderer.renderItem} rather than wrapping HMI's
 * {@code renderFirstPersonItem} invocation, so it cannot conflict with HMI's own {@code @Redirect}
 * on that instruction.</p>
 */
@Environment(EnvType.CLIENT)
@Mixin(HeldItemRenderer.class)
public abstract class ThreeDHandsTransformMixin {
   @Unique
   private boolean clutch$handTransformPushed;

   @Inject(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At("HEAD")}
   )
   private void clutch$beginHandTransform(
      float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, ClientPlayerEntity player, int light,
      CallbackInfo ci
   ) {
      this.clutch$handTransformPushed = false;
      ThreeDHands module = ThreeDHands.INSTANCE;
      if (module == null || !module.isEnabled()) return;

      matrices.push();
      matrices.translate(module.offsetX.getValue(), module.offsetY.getValue(), module.offsetZ.getValue());
      float scale = Math.max(0.1F, module.scale.getValue());
      matrices.scale(scale, scale, scale);
      this.clutch$handTransformPushed = true;
   }

   @Inject(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At("RETURN")}
   )
   private void clutch$endHandTransform(
      float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, ClientPlayerEntity player, int light,
      CallbackInfo ci
   ) {
      if (this.clutch$handTransformPushed) {
         matrices.pop();
         this.clutch$handTransformPushed = false;
      }
   }
}
