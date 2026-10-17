package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.render.SeeHands;
import net.minecraft.registry.Registries;

@Environment(EnvType.CLIENT)
@Mixin(HeldItemRenderer.class)
public abstract class FirstPersonArmsMixin {
   @Shadow
   protected abstract void renderArm(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, Arm arm);

   @Shadow
   protected abstract void applySwingOffset(MatrixStack matrices, Arm arm, float swingProgress);

   @Shadow
   protected abstract void applyEquipOffset(MatrixStack matrices, Arm arm, float equipProgress);

   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("TAIL")
   )
   private void clutch$renderEmptyOffArm(
      float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, ClientPlayerEntity player, int light, CallbackInfo ci
   ) {
      SeeHands cfg = SeeHands.get();
      if (cfg == null || !cfg.isEnabled()) return;
      if (!MinecraftClient.getInstance().options.getPerspective().isFirstPerson()) return;
      if (player == null) return;

      Arm mainArm = player.getMainArm();
      Arm offArm  = mainArm == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
      if (offArm == Arm.LEFT  && !cfg.showLeft.getValue())  return;
      if (offArm == Arm.RIGHT && !cfg.showRight.getValue()) return;

      // Only draw when off hand is empty — vanilla owns it otherwise
      ItemStack offStack = player.getStackInHand(Hand.OFF_HAND);
      if (!offStack.isEmpty()) return;

      // Skip map (uses both hands differently)
      if (player.getStackInHand(Hand.MAIN_HAND).isOf(Items.FILLED_MAP)) return;

      float scale = cfg.armScale.getValue();

      matrices.push();
      // Force equipProgress=1.0 so arm is FULLY ON SCREEN (not slid down)
      this.applyEquipOffset(matrices, offArm, 1.0F);
      this.applySwingOffset(matrices, offArm, 0.0F);
      // Y-only scale = arm looks LONGER, not just bigger
      if (scale != 1.0F) {
         matrices.scale(1.0F, scale, 1.0F);
      }
      this.renderArm(matrices, queue, light, offArm);
      matrices.pop();
   }
}
