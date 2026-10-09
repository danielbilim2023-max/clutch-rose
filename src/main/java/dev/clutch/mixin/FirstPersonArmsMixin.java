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
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.render.SeeHands;
import dev.clutch.utils.HandLog;
import net.minecraft.registry.Registries;

/**
 * First-person arms port (logic 1:1 from firstpersonarms-fabric).
 *
 * Vanilla renders the main hand always but the off hand ONLY when holding
 * something. This draws the bare off arm when it is empty, with proper
 * equip + swing offsets so it feels natural.
 */
@Environment(EnvType.CLIENT)
@Mixin(HeldItemRenderer.class)
public abstract class FirstPersonArmsMixin {
   @Shadow
   private float equipProgressOffHand;
   @Shadow
   private float lastEquipProgressOffHand;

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
      String mainId = Registries.ITEM.getId(player.getStackInHand(Hand.MAIN_HAND).getItem()).toString();
      String offId = Registries.ITEM.getId(player.getStackInHand(Hand.OFF_HAND).getItem()).toString();
      HandLog.log("seehands-state", 3000L, "[SeeHands] tail: enabled=" + (cfg != null && cfg.isEnabled())
         + " fp=" + MinecraftClient.getInstance().options.getPerspective().isFirstPerson()
         + " main=" + mainId + " off=" + offId);
      if (cfg == null || !cfg.isEnabled()) {
         HandLog.log("seehands-skip", 3000L, "[SeeHands] SKIP: module disabled");
         return;
      }
      if (!MinecraftClient.getInstance().options.getPerspective().isFirstPerson()) return;
      if (player == null) return;

      Arm mainArm = player.getMainArm();
      Arm offArm = mainArm == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
      if (offArm == Arm.LEFT && !cfg.showLeft.getValue()) return;
      if (offArm == Arm.RIGHT && !cfg.showRight.getValue()) return;

      ItemStack offStack = player.getStackInHand(Hand.OFF_HAND);
      if (!offStack.isEmpty()) {
         HandLog.log("seehands-nonempty", 3000L, "[SeeHands] SKIP: off hand holds " + offId + " (vanilla/HMI owns it)");
         return;
      }

      ItemStack mainStack = player.getStackInHand(Hand.MAIN_HAND);
      if (mainStack.isOf(Items.FILLED_MAP)) return;

      float equipProgress = MathHelper.lerp(tickProgress, this.lastEquipProgressOffHand, this.equipProgressOffHand);

      HandLog.log("seehands-render", 3000L, "[SeeHands] RENDER bare off arm: arm=" + offArm + " equip=" + equipProgress);
      matrices.push();
      this.applyEquipOffset(matrices, offArm, equipProgress);
      this.applySwingOffset(matrices, offArm, 0.0F);
      this.renderArm(matrices, queue, light, offArm);
      matrices.pop();
   }
}
