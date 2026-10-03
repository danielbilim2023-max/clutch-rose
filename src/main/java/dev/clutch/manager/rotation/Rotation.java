package dev.clutch.manager.rotation;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector2f;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public class Rotation implements IMinecraft {
   public float pitch;
   public float yaw;

   @Generated
   public void setPitch(float pitch) {

      this.pitch = pitch;
   }

   @Generated
   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public static float cameraYaw() {
      float result = EventItemUse.gameRenderer.getCamera().getYaw();
      int temp1;
      if (EventItemUse.options.getPerspective().isFrontView()) {
         temp1 = 180;
      } else {
         temp1 = 0;

         
      }

      result = MathHelper.wrapDegrees(result + (float)temp1);

      return result;
   }

   public Rotation(Entity entity) {
      this.yaw = entity.getYaw();
      this.pitch = entity.getPitch();
   }

   @Generated
   public float getPitch() {

      return this.pitch;
   }

   public float getDelta(Rotation target) {
      float v2 = MathHelper.wrapDegrees(target.yaw - this.yaw);
      float v3 = target.pitch - this.pitch;

      return (float)Math.hypot((double)Math.abs(v2), (double)Math.abs(v3));
   }

   public static float cameraPitch() {
      byte v1;
      if (EventItemUse.options.getPerspective().isFrontView()) {

         v1 = -1;
      } else {
         v1 = 1;
      }

      return (float)v1 * EventItemUse.gameRenderer.getCamera().getPitch();
   }

   public double getDeltaDouble(Rotation target) {
      double v2 = (double)MathHelper.wrapDegrees(target.yaw - this.yaw);

      double v4 = (double)MathHelper.wrapDegrees(target.pitch - this.pitch);
      return Math.hypot(v2, v4);
   }

   public Rotation(float yawN, float pitchN) {
      this.yaw = yawN;
      this.pitch = pitchN;
   }

   public static Vector2f camera() {
      Vector2f result = new Vector2f(cameraYaw(), cameraPitch());

      return result;
   }

   @Generated
   public float getYaw() {

      return this.yaw;
   }

   
}
