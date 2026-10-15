package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.module.impl.render.Optimization;
import dev.clutch.module.impl.combat.CrystalOptimizer;

@Environment(EnvType.CLIENT)
@Mixin({EntityRenderManager.class})
public class EntityCullingMixin {
   @Inject(
      method = {"method_3950"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void clutch$perfCull(Entity entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
      if (CrystalOptimizer.shouldHide(entity)) {
         cir.setReturnValue(false);
         return;
      }
      if (!Optimization.performanceMode) return;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc == null || mc.player == null || entity == null || entity == mc.player) return;
      double dx = entity.getX() - mc.player.getX();
      double dy = entity.getY() - mc.player.getY();
      double dz = entity.getZ() - mc.player.getZ();
      if (dx * dx + dy * dy + dz * dz > 4096.0D) {
         cir.setReturnValue(false);
      }
   }
}
