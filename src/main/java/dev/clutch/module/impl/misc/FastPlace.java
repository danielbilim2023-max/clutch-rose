package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.mixin.MinecraftClientAccessor;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SliderSetting;

/** Lowers Minecraft's client-side use cooldown while placing blocks. */
@ModuleAnnotation(
   name = "Fast Place",
   category = Category.OTHER,
   desc = "Places blocks with an adjustable client-side delay"
)
@Environment(EnvType.CLIENT)
public final class FastPlace extends Module {
   /** Number of game ticks between placement attempts; zero is the fastest setting. */
   public final SliderSetting delay = new SliderSetting(this, "Delay (ticks)", 0.0F, 0.0F, 4.0F, 1.0F);

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.currentScreen != null
         || !(EventItemUse.crosshairTarget instanceof BlockHitResult)
         || !holdingBlock()) {
         return;
      }

      MinecraftClientAccessor client = (MinecraftClientAccessor)EventItemUse;
      int configuredDelay = Math.max(0, Math.min(4, delay.getValue().intValue()));
      if (client.clutch$getItemUseCooldown() > configuredDelay) {
         client.clutch$setItemUseCooldown(configuredDelay);
      }
   }

   private boolean holdingBlock() {
      ItemStack mainHand = EventItemUse.player.getMainHandStack();
      ItemStack offHand = EventItemUse.player.getOffHandStack();
      return mainHand.getItem() instanceof BlockItem || offHand.getItem() instanceof BlockItem;
   }
}
