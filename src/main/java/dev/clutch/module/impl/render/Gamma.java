package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.effect.StatusEffects;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "Gamma",
   desc = "Full brightness (Fullbright)",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Gamma extends Module {
   @Override
   public void onDisable() {
      super.onDisable();
      if (EventItemUse.worldRenderer != null) {
         EventItemUse.worldRenderer.reload();

         
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null) {

         EventItemUse.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
      }
   }

   @Override
   public void onEnable() {

      super.onEnable();

      if (EventItemUse.worldRenderer != null) {
         EventItemUse.worldRenderer.reload();
      }
   }

   
}
