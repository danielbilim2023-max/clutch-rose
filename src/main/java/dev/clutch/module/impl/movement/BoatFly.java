package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventRenderModel;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SliderSetting;

/** Gives the ridden boat free three-dimensional movement while preserving normal controls. */
@ModuleAnnotation(
   name = "Boat Fly",
   category = Category.MOVEMENT,
   desc = "Fly freely while riding a boat"
)
@Environment(EnvType.CLIENT)
public final class BoatFly extends Module {
   public final SliderSetting speed = new SliderSetting(this, "Speed", 1.0F, 0.1F, 5.0F, 0.1F);
   public final SliderSetting verticalSpeed = new SliderSetting(this, "Vertical speed", 0.5F, 0.1F, 5.0F, 0.1F);
   private AbstractBoatEntity activeBoat;

   @EventTarget
   public void onTick(EventRenderModel event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.currentScreen != null) {
         restoreBoat();
         return;
      }

      Entity vehicle = EventItemUse.player.getVehicle();
      if (!(vehicle instanceof AbstractBoatEntity boat)) {
         restoreBoat();
         return;
      }

      if (activeBoat != boat) {
         restoreBoat();
         activeBoat = boat;
      }

      boat.setNoGravity(true);
      boat.setYaw(EventItemUse.player.getYaw());
      boat.setPitch(0.0F);

      float forward = key(EventItemUse.options != null && EventItemUse.options.forwardKey.isPressed(),
         EventItemUse.options != null && EventItemUse.options.backKey.isPressed());
      float strafe = key(EventItemUse.options != null && EventItemUse.options.rightKey.isPressed(),
         EventItemUse.options != null && EventItemUse.options.leftKey.isPressed());
      double horizontalSpeed = speed.getValue().doubleValue();
      double length = Math.sqrt((double)forward * forward + (double)strafe * strafe);
      if (length > 1.0D) {
         forward /= (float)length;
         strafe /= (float)length;
      }

      double yaw = Math.toRadians((double)EventItemUse.player.getYaw());
      double x = (-Math.sin(yaw) * (double)forward + Math.cos(yaw) * (double)strafe) * horizontalSpeed;
      double z = (Math.cos(yaw) * (double)forward + Math.sin(yaw) * (double)strafe) * horizontalSpeed;
      double y = 0.0D;
      if (EventItemUse.options != null) {
         if (EventItemUse.options.jumpKey.isPressed()) {
            y = verticalSpeed.getValue().doubleValue();
         } else if (EventItemUse.options.sneakKey.isPressed()) {
            y = -verticalSpeed.getValue().doubleValue();
         }
      }

      boat.setVelocity(x, y, z);
      boat.velocityDirty = true;
   }

   private static float key(boolean positive, boolean negative) {
      return positive == negative ? 0.0F : positive ? 1.0F : -1.0F;
   }

   private void restoreBoat() {
      if (activeBoat != null) {
         activeBoat.setNoGravity(false);
         activeBoat.velocityDirty = true;
         activeBoat = null;
      }
   }

   @Override
   protected void onDisable() {
      restoreBoat();
   }
}
