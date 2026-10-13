package dev.clutch.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventBlockBreak;
import dev.clutch.event.impl.EventStartMining;
import dev.clutch.event.impl.EventStopMining;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.BlockHitResult;
import dev.clutch.Client;
import dev.clutch.module.impl.combat.AutoSafeAnchor;
import dev.clutch.module.impl.combat.AutoHitCrystal;
import dev.clutch.module.impl.misc.PlacementOptimizer;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
@Mixin({ClientPlayerInteractionManager.class})
public class ClientPlayerInteractionManagerMixin {
   @ModifyVariable(
      method = {"method_2896"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private BlockHitResult optimizePlacementHit(BlockHitResult hit, @Local(argsOnly = true) Hand hand) {
      if (Client.get() == null || Client.get().moduleManager() == null) {
         return hit;
      }

      PlacementOptimizer optimizer = Client.get().moduleManager().get(PlacementOptimizer.class);
      return optimizer == null ? hit : optimizer.optimizeHit(hand, hit);
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void onBlockInteraction(ClientPlayerEntity player, Hand hand, BlockHitResult hit,
      CallbackInfoReturnable<ActionResult> cir) {
      if (player != IMinecraft.EventItemUse.player || Client.get() == null || Client.get().moduleManager() == null) {
         return;
      }

      AutoSafeAnchor module = Client.get().moduleManager().get(AutoSafeAnchor.class);
      if (module != null && module.isEnabled()) {
         module.onBlockInteraction(hand, hit);
      }

      AutoHitCrystal autoHitCrystal = Client.get().moduleManager().get(AutoHitCrystal.class);
      if (autoHitCrystal != null && autoHitCrystal.isEnabled()) {
         autoHitCrystal.onBlockInteraction(hand, hit);
      }
   }

   @Inject(
      method = {"method_2910"},
      at = {@At("HEAD")}
   )
   private void onStartBlockBreaking(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
      new EventStartMining(pos).hook();
   }

   @Inject(
      method = {"method_2925"},
      at = {@At("HEAD")}
   )
   private void onCancelBlockBreaking(CallbackInfo ci) {
      new EventStopMining().hook();
   }

   @Inject(
      method = {"method_2919"},
      at = {@At("RETURN")}
   )
   public void interactItemHook(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      if (cir.getReturnValue() instanceof Success success && !success.swingSource().equals(SwingSource.CLIENT)) {
         EventBlockBreak event = new EventBlockBreak((byte)0);
         event.hook();
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
      Event event = new Event(target);
      event.hook();
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_2897"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void stopUsingItemHook(CallbackInfo ci) {
      EventBlockBreak event = new EventBlockBreak((byte)2);
      event.hook();
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_2919"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void gameModeHook(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      EventBlockBreak event = new EventBlockBreak((byte)-1);
      event.hook();
      if (event.isCancelled()) {
         cir.setReturnValue(ActionResult.PASS);
      }
   }
}
