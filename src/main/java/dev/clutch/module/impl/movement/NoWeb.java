package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Kp;
import dev.clutch.event.impl.EventTick;

import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "No Web",
   desc = "No idea how to explain what this does",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class NoWeb extends Module {
   @EventTarget
   public void onEvent(EventTick e) {
      if (!Kp.nullCheck()) {

         if (Kp.isPlayerInWeb()) {
            double[] v2 = Kp.calculateDirection(0.5);
            ClientPlayerEntity v6 = EventItemUse.player;

            double v7 = v2[0];
            double temp2;
            if (EventItemUse.options.jumpKey.isPressed()) {
               temp2 = 1.2;
            } else {

               temp2 = EventItemUse.options.sneakKey.isPressed() ? -2.0 : 0.0;
            }

            v6.setVelocity(v7, temp2, v2[1]);
         }
      }
   }

   
}
