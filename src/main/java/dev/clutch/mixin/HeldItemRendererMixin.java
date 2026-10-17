package dev.clutch.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import dev.clutch.mixin.HeldItemRendererAccessor;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.render.GlassHands;
import dev.clutch.module.impl.render.NoRender;
import dev.clutch.module.impl.render.Hands;
import dev.clutch.module.impl.render.ItemInspect;
import dev.clutch.module.impl.render.SwingAnimation;
import dev.clutch.screen.GuiCheckBox;
import dev.clutch.event.impl.EventMotion;
import dev.clutch.event.impl.EventPacket;
import dev.clutch.event.impl.EventEntityRender;

import dev.clutch.command.Command;
import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
@Mixin({HeldItemRenderer.class})
public abstract class HeldItemRendererMixin {
   @Shadow
   private float equipProgressMainHand;
   @Shadow
   private float lastEquipProgressMainHand;

   @WrapWithCondition(
      method = {"method_3222"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22907(Lorg/joml/Quaternionfc;)V",
         ordinal = 1
      )}
   )
   private boolean cancelMapRotationX(MatrixStack matrices, Quaternionfc quaternion) {
      return false;
   }

   @WrapWithCondition(
      method = {"method_3222"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22907(Lorg/joml/Quaternionfc;)V",
         ordinal = 2
      )}
   )
   private boolean cancelMapRotationY(MatrixStack matrices, Quaternionfc quaternion) {
      return false;
   }

   @WrapOperation(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22907(Lorg/joml/Quaternionfc;)V",
         ordinal = 0
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_759;method_33303(Lnet/minecraft/class_746;)Lnet/minecraft/class_759$class_5773;"
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_759$class_5773;field_28387:Z"
         )
      )}
   )
   private void replacePitchRotation(MatrixStack matrices, Quaternionfc quaternion, Operation<Void> original, @Local(ordinal = 3) float h) {
      if (!NoRender.getInstance().removeCamreZalupa.getValue()) {
         float cameraPitch = MinecraftClient.getInstance().gameRenderer.getCamera().getPitch();
         matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees((cameraPitch - h) * 0.1F));
      }
   }

   @WrapOperation(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22907(Lorg/joml/Quaternionfc;)V",
         ordinal = 1
      )},
      slice = {@Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_759;method_33303(Lnet/minecraft/class_746;)Lnet/minecraft/class_759$class_5773;"
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_759$class_5773;field_28387:Z"
         )
      )}
   )
   private void replaceYawRotation(MatrixStack matrices, Quaternionfc quaternion, Operation<Void> original, @Local(ordinal = 4) float i) {
      if (!NoRender.getInstance().removeCamreZalupa.getValue()) {
         float cameraYaw = MinecraftClient.getInstance().gameRenderer.getCamera().getYaw();
         matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((cameraYaw - i) * 0.1F));
      }
   }

   @ModifyExpressionValue(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_759$class_5773;field_28387:Z"
      )}
   )
   private boolean clutch$showEditorMainHand(boolean original) {
      return GuiCheckBox.getInstance().isActive() || original;
   }

   @ModifyExpressionValue(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_759$class_5773;field_28388:Z"
      )}
   )
   private boolean clutch$showEditorOffHand(boolean original) {
      return GuiCheckBox.getInstance().isActive() || original;
   }

   @ModifyArg(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
         ordinal = 0
      ),
      index = 5
   )
   private ItemStack clutch$useEditorMainHandItem(ItemStack original) {
      if (!GuiCheckBox.getInstance().isActive()) {
         return original;
      } else {
         ClientPlayerEntity player = MinecraftClient.getInstance().player;
         return player == null ? original : GuiCheckBox.getInstance().previewStackFor(player.getMainArm());
      }
   }

   @ModifyArg(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
         ordinal = 0
      ),
      index = 6
   )
   private float clutch$fixEquipProgressForAutoTool(float original) {
      return original;
   }

   @Inject(
      method = {"method_3220"},
      at = {@At("TAIL")}
   )
   private void clutch$keepEquipProgressOnSilentAutoTool(CallbackInfo ci) {
   }

   @ModifyArg(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
         ordinal = 1
      ),
      index = 5
   )
   private ItemStack clutch$useEditorOffHandItem(ItemStack original) {
      if (!GuiCheckBox.getInstance().isActive()) {
         return original;
      } else {
         ClientPlayerEntity player = MinecraftClient.getInstance().player;
         return player == null ? original : GuiCheckBox.getInstance().previewStackFor(player.getMainArm().getOpposite());
      }
   }

   @Inject(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At("HEAD")}
   )
   private void onRenderItemPre(
      float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, ClientPlayerEntity player, int light, CallbackInfo ci
   ) {
      GuiCheckBox editor = GuiCheckBox.getInstance();
      if (editor.isActive()) {
         editor.captureBeforeHands();
      } else {
         GlassHands glassHands = GlassHands.getInstance();
         if (glassHands != null && glassHands.isEnabled()) {
            new EventMotion(EventMotion.bc.PRE, matrices, tickProgress).hook();
         }
      }
   }

   @Inject(
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"},
      at = {@At("TAIL")}
   )
   private void onRenderItemPost(
      float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, ClientPlayerEntity player, int light, CallbackInfo ci
   ) {
      if (!GuiCheckBox.getInstance().isActive()) {
         GlassHands glassHands = GlassHands.getInstance();
         if (glassHands != null && glassHands.isEnabled()) {
            new EventMotion(EventMotion.bc.POST, matrices, tickProgress).hook();
         }
      }
   }

   @Inject(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22903()V",
         shift = Shift.AFTER,
         ordinal = 0
      )}
   )
   private void onRenderFirstPersonItem(
      AbstractClientPlayerEntity player,
      float tickProgress,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack item,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int light,
      CallbackInfo ci
   ) {
      Arm arm = hand == Hand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
      EventEntityRender event = new EventEntityRender(matrices, hand, arm);
      event.hook();
      if (!item.isEmpty()) {
         Hands hands = Hands.get();
          if (hands != null) {
             hands.applyHandTranslation(matrices, arm);
          }
       }
    }

   @Inject(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22903()V",
         shift = Shift.AFTER,
         ordinal = 0
      )}
   )
   private void onInspectItem(
      AbstractClientPlayerEntity player,
      float tickProgress,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack item,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int light,
      CallbackInfo ci
   ) {
      try {
         ItemInspect inspect = ItemInspect.get();
         if (inspect != null && inspect.isEnabled() && player != null) {
            inspect.tick(player);
            if (!ItemInspect.meshWanted(hand, item)) {
               ItemInspect.apply(matrices, hand, item);
            }
         }
      } catch (Throwable e) {
         ItemInspect.logStatic("onInspectItem failed: " + e);
         e.printStackTrace();
      }
   }

   @WrapOperation(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
      )}
   )
   private void clutch$renderKnifeMesh(HeldItemRenderer instance, LivingEntity entity, ItemStack stack, ItemDisplayContext mode, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, Operation<Void> original) {
      try {
         if (ItemInspect.meshWantedMode(mode, stack)) {
            ItemInspect inspect = ItemInspect.get();
            if (inspect != null && inspect.isEnabled()) {
               // 1. Render the vanilla skinned arm FIRST in a clean push/pop
               //    so it uses the already-set first-person hand transforms
               try {
                  net.minecraft.client.network.ClientPlayerEntity player = MinecraftClient.getInstance().player;
                  if (player != null) {
                     matrices.push();
                     ((HeldItemRendererAccessor) instance).invokeRenderArm(matrices, orderedRenderCommandQueue, light, player.getMainArm());
                     matrices.pop();
                  }
               } catch (Throwable armErr) {
                  ItemInspect.logStatic("arm render failed: " + armErr);
               }
               // 2. Draw knife mesh (handles its own transforms internally)
               matrices.push();
               inspect.drawMesh(matrices);
               matrices.pop();
               return;
            }
         }
      } catch (Throwable e) {
         ItemInspect.logStatic("knife wrap failed, falling back to vanilla: " + e);
      }
      original.call(instance, entity, stack, mode, matrices, orderedRenderCommandQueue, light);
   }

   @WrapWithCondition(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3224(Lnet/minecraft/class_4587;Lnet/minecraft/class_1306;F)V",
         ordinal = 4
      )}
   )
   private boolean cancelEquipOffsetForCustomAnim(HeldItemRenderer instance, MatrixStack matrices, Arm arm, float equipProgress) {
      if (arm != MinecraftClient.getInstance().player.getMainArm()) {
         return true;
      } else {
         SwingAnimation hands = SwingAnimation.get();
         return hands != null && hands.isEnabled() && hands.auraCheck() ? hands.swingMode.is("Off") : true;
      }
   }

   @WrapOperation(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_65816(FLnet/minecraft/class_4587;ILnet/minecraft/class_1306;)V"
      )}
   )
   private void handAnimationHook(
      HeldItemRenderer instance,
      float swingProgress,
      MatrixStack matrices,
      int armX,
      Arm arm,
      Operation<Void> original,
      @Local(ordinal = 0,argsOnly = true) AbstractClientPlayerEntity player,
      @Local(ordinal = 0,argsOnly = true) Hand hand,
      @Local(ordinal = 3,argsOnly = true) float equipProgress,
      @Local(ordinal = 0,argsOnly = true) ItemStack item
   ) {
      if (item.getItem() instanceof CrossbowItem) {
         original.call(new Object[]{instance, swingProgress, matrices, armX, arm});
      } else {
         EventPacket event = new EventPacket(matrices, hand, swingProgress, equipProgress, arm);
         event.hook();
         if (!event.isCancelled()) {
            original.call(new Object[]{instance, swingProgress, matrices, armX, arm});
         }
      }
   }

   @Inject(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
         ordinal = 0
      )}
   )
   public void injectBeforeRenderCrossBowItem(
      AbstractClientPlayerEntity player,
      float tickProgress,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack item,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int light,
      CallbackInfo ci
   ) {
      Hands viewModel = Hands.get();
      if (viewModel.shouldApplyTransforms()) {
         boolean isMainHand = hand == Hand.MAIN_HAND;
         Arm arm = isMainHand ? player.getMainArm() : player.getMainArm().getOpposite();
         viewModel.applyHandScale(matrices, arm);
         GuiCheckBox.getInstance().updateHandBounds(arm, matrices);
      }
   }

   @Inject(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
         ordinal = 1
      )}
   )
   public void injectBeforeRenderItem(
      AbstractClientPlayerEntity player,
      float tickDelta,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack item,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int light,
      CallbackInfo ci
   ) {
      Hands viewModel = Hands.get();
      if (viewModel.shouldApplyTransforms()) {
         boolean isMainHand = hand == Hand.MAIN_HAND;
         Arm arm = isMainHand ? player.getMainArm() : player.getMainArm().getOpposite();
         viewModel.applyHandScale(matrices, arm);
         GuiCheckBox.getInstance().updateHandBounds(arm, matrices);
      }
   }
}
