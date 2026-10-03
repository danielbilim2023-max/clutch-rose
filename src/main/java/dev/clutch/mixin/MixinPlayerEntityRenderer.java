package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.player.AutoTool;
import dev.clutch.utils.helper.La;
import dev.clutch.utils.helper.Pa;
import dev.clutch.module.impl.render.NameTag;
import dev.clutch.utils.render.sr;

@Environment(EnvType.CLIENT)
@Mixin({PlayerEntityRenderer.class})
public class MixinPlayerEntityRenderer {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void onInit(Context ctx, boolean slim, CallbackInfo ci) {
      PlayerEntityRenderer renderer = (PlayerEntityRenderer)(Object)this;
      renderer.addFeature(new sr(renderer));
   }

   @Inject(
      method = {"method_62604"},
      at = {@At("TAIL")}
   )
   private void onUpdateRenderState(PlayerLikeEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
      if (state instanceof Pa carrier) {
         carrier.clutch$setEmotePose(La.INSTANCE.poseFor(player.getUuid()));
      }

      if (player == MinecraftClient.getInstance().player && AutoTool.isSilentActive()) {
         ItemStack visual = AutoTool.getVisualItem();
         if (visual != null) {
            Arm mainArm = player.getMainArm();
            if (mainArm == Arm.RIGHT) {
               state.rightHandItem = visual;
               MinecraftClient.getInstance().getItemModelManager().updateForLivingEntity(state.rightHandItemState, visual, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, player);
            } else {
               state.leftHandItem = visual;
               MinecraftClient.getInstance().getItemModelManager().updateForLivingEntity(state.leftHandItemState, visual, ItemDisplayContext.THIRD_PERSON_LEFT_HAND, player);
            }
         }
      }

      NameTag esp = NameTag.get();
      if (esp != null && esp.isEnabled() && esp.player.getValue()) {
         if (esp.ignoreNaked.getValue() && player instanceof PlayerEntity p && !NameTag.hasArmor(p)) {
            return;
         }

         state.playerName = null;
         state.displayName = null;
      }
   }
}
