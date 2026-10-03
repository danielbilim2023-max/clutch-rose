package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventStep;

@ModuleAnnotation(
   name = "No Slot Change",
   desc = "Prevents the server from swapping your items",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class NoSlotChange extends Module {
   @EventTarget
   public void onEvent(EventStep e) {
      if (e.getPacket() instanceof UpdateSelectedSlotS2CPacket) {

         e.setCancelled(true);
      }
   }

   
}
