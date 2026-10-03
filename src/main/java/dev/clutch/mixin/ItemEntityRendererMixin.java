package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.render.ItemPhysics;
import dev.clutch.utils.render.is;

import dev.clutch.module.impl.player.AutoTool;
import dev.clutch.command.Command;
@Environment(EnvType.CLIENT)
@Mixin({ItemEntityRenderer.class})
public abstract class ItemEntityRendererMixin {
   private static final float TUMBLE_SPIN_DEGREES = 300.0F;
   private static final float FLAT_ROTATION_DEGREES = 90.0F;
   private static final float GROUND_EPSILON = 0.002F;

   @Inject(
      method = {"method_62470"},
      at = {@At("TAIL")}
   )
   private void captureOnGround(ItemEntity entity, ItemEntityRenderState state, float tickDelta, CallbackInfo AutoTool) {
      if (state instanceof is access) {
         access.setOnGround(entity.isOnGround());
      }
   }

   @Redirect(
      method = {"method_3996"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_46416(FFF)V"
      )
   )
   private void skipHoverTranslate(
      MatrixStack matrices,
      float x,
      float y,
      float z,
      ItemEntityRenderState state,
      MatrixStack matricesArg,
      OrderedRenderCommandQueue queue,
      CameraRenderState cameraState
   ) {
      if (!physicsApplies(state)) {
         matrices.translate(x, y, z);
      }
   }

   @Redirect(
      method = {"method_3996"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22907(Lorg/joml/Quaternionfc;)V"
      )
   )
   private void applyPhysicsTransform(
      MatrixStack matrices,
      Quaternionfc spinRotation,
      ItemEntityRenderState state,
      MatrixStack matricesArg,
      OrderedRenderCommandQueue queue,
      CameraRenderState cameraState
   ) {
      if (!physicsApplies(state)) {
         matrices.multiply(spinRotation);
      } else {
         Box box;
         float yaw;
         boolean result;
         label20: {
            box = state.itemRenderState.getModelBoundingBox();
            yaw = (float)((state.seed % 720) % 360);
            if (state instanceof is access && access.isOnGround()) {
               result = true;
               break label20;
            }

            result = false;
         }

         boolean onGround = result;
         if (onGround) {
            matrices.translate(0.0F, (float)box.maxZ + 0.002F, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
         } else {
            float centerY = (float)((box.minY + box.maxY) * 0.5);
            float halfHeight = (float)((box.maxY - box.minY) * 0.5);
            float spin = ItemEntity.getRotation(state.age, state.uniqueOffset);
            matrices.translate(0.0F, halfHeight, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(spin * 300.0F));
            matrices.translate(0.0F, -centerY, 0.0F);
         }
      }
   }

   @Unique
   private static boolean physicsApplies(ItemEntityRenderState state) {
      ItemPhysics itemPhysics = ItemPhysics.get();
      return itemPhysics != null && itemPhysics.isEnabled() && !state.itemRenderState.isEmpty();
   }
}
