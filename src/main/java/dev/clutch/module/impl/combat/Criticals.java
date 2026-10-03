package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "Criticals",
   desc = "No description",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class Criticals extends Module {
   public static Criticals getInstance() {
      Module result = Uq.get(Criticals.class);

      return (Criticals)result;
   }

   public boolean canCritical() {
      if (this.isEnabled()) {
         double v5;
         int result = (v5 = EventItemUse.player.fallDistance - 0.0) == 0.0 ? 0 : (v5 < 0.0 ? -1 : 1);

         if (result <= 0) {

            if (!EventItemUse.player.isOnGround()) {
               return true;
            }
         }
      }

      return false;
   }

   @EventTarget
   public void onEvent(EventTick e) {
      if (EventItemUse.player != null) {
         float result = EventItemUse.player.getAttackCooldownProgress(2.0F);

         if (result >= 1.0F && EventItemUse.player.isOnGround() && AttackAura.target != null) {

            EventItemUse.player.setVelocity(EventItemUse.player.getVelocity().x, 0.04, EventItemUse.player.getVelocity().z);
            EventItemUse.player.velocityDirty = true;
         }
      }
   }

   
}
