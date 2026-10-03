package dev.clutch.manager.rotation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import dev.clutch.event.EventTarget;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.ItemUtil;
import dev.clutch.event.impl.EventPlayerInput;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventRaytrace;
import dev.clutch.event.impl.EventRenderModel;

@Environment(EnvType.CLIENT)
public class AngleHelper extends Ud {
   public static boolean active;
   public static boolean forced;
   public static float freePitch;
   public static float freeYaw;

   @EventTarget
   public void onEvent(EventRaytrace event) {
      if (active) {
         event.setYaw(freeYaw);
         event.setPitch(freePitch);
      } else {
         freeYaw = event.getYaw();
         float result = event.getPitch();

         freePitch = result;
      }
   }

   @EventTarget
   public void onEvent(EventRenderModel event) {
      ItemUtil.tick();


      
   }

   @EventTarget
   public void onPacket(EventStep e) {
      ItemUtil.packet(e);

      
   }

   @EventTarget
   public void onEvent(EventPlayerInput event) {
      if (active) {

         double v6 = event.getYaw();
         double v7 = event.getPitch();

         this.m202(v6, v7);
         event.cancel();
      }
   }

   public static void setActive(boolean value) {
      if (!value) {

         if (forced) {
            return;
         }
      }

      active = value;
   }

   private void m202(double targetYaw, double targetPitch) {
      freePitch = MathHelper.clamp((float)((double)freePitch + targetPitch * 0.15), -90.0F, 90.0F);
      float result = (float)((double)freeYaw + targetYaw * 0.15);

      freeYaw = result;
   }

   
}
