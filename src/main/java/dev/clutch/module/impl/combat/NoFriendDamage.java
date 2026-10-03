package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.FriendManager;
import dev.clutch.event.Event;

@ModuleAnnotation(
   name = "No Friend Damage",
   desc = "Prevents hitting friends",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class NoFriendDamage extends Module {
   @EventTarget
   public void onEvent(Event event) {
      FriendManager result = Client.get().friendManager();
      Entity temp1 = event.getTarget();

      if (result.isFriend(temp1.getName().getString())) {
         event.cancel();
         
      }
   }

   
}
