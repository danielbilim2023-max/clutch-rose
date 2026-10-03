package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventMove;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "Air Stuck",
   category = Category.MOVEMENT,
   desc = "Freezing player mid-air"
)
@Environment(EnvType.CLIENT)
public class AirStuck extends Module {
   @EventTarget
   public void onMotion(EventMove eventMotion) {
      if (!EventItemUse.player.isOnGround()) {

         eventMotion.ground(false);
      }
   }

   public static AirStuck getInstance() {

      AirStuck result = Uq.get(AirStuck.class);

      return result;
   }

   @EventTarget
   public void onPacket(EventStep e) {
      if (!EventItemUse.player.isOnGround() && e.getPacket() instanceof PlayerMoveC2SPacket) {
         e.cancel();
         
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {

      if (!EventItemUse.player.isOnGround()) {

         EventItemUse.player.setVelocity(0.0, 0.0, 0.0);
      }
   }

   
}
