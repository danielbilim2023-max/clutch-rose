package dev.clutch.utils.media;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.IMinecraft;
import dev.clutch.event.impl.EventPlayerLook;

@Environment(EnvType.CLIENT)
public final class Kr implements IMinecraft {
   public static void setSpeed(double speed) {
      if (EventItemUse.player != null) {
         float v2 = EventItemUse.player.getYaw();
         double v3 = Math.toRadians((double)v2);
         double v5 = 0.0;
         double v7 = 0.0;
         Vec2f v9 = EventItemUse.player.input.getMovementInput();

         float v10 = v9.y;
         float v11 = v9.x;
         if (v10 > 0.0F) {
            v5 -= Math.sin(v3) * speed;
            v7 += Math.cos(v3) * speed;
         }

         if (v10 < 0.0F) {
            v5 += Math.sin(v3) * speed;
            v7 -= Math.cos(v3) * speed;
         }

         if (v11 > 0.0F) {
            v5 += Math.cos(v3) * speed;
            v7 += Math.sin(v3) * speed;
         }

         if (v11 < 0.0F) {
            v5 -= Math.cos(v3) * speed;
            v7 -= Math.sin(v3) * speed;
         }

         if (v11 > 0.0F && v10 > 0.0F) {
            v5 = Math.cos(Math.toRadians((double)(v2 + 45.0F))) * speed;
            double result = Math.toRadians((double)(v2 + 45.0F));

            v7 = Math.sin(result) * speed;
         }

         if (v11 < 0.0F && v10 > 0.0F) {
            v5 = -Math.cos(Math.toRadians((double)(v2 - 45.0F))) * speed;
            v7 = -Math.sin(Math.toRadians((double)(v2 - 45.0F))) * speed;
         }

         if (v11 > 0.0F && v10 < 0.0F) {
            v5 = -Math.cos(Math.toRadians((double)(v2 + 135.0F))) * speed;
            v7 = -Math.sin(Math.toRadians((double)(v2 + 135.0F))) * speed;
         }

         if (v11 < 0.0F && v10 < 0.0F) {
            float v15 = v2 - 135.0F;

            v5 = Math.cos(Math.toRadians((double)v15)) * speed;
            v7 = Math.sin(Math.toRadians((double)(v2 - 135.0F))) * speed;
         }

         EventItemUse.player.setVelocity(v5, EventItemUse.player.getVelocity().y, v7);
      }
   }

   public static void fixMovementTest(EventPlayerLook event, float yaw, float targetYaw) {
      float v3 = event.getForward();
      float v4 = event.getStrafe();
      double v5 = MathHelper.wrapDegrees(Math.toDegrees(direction(EventItemUse.player.isGliding() ? yaw : targetYaw, v3, v4)));

      if (v3 != 0.0F || v4 != 0.0F) {
         float v7 = 0.0F;
         float v8 = 0.0F;
         float v9 = Float.MAX_VALUE;

         for (float v10 = -1.0F; v10 <= 1.0F; v10++) {
            for (float v11 = -1.0F; v11 <= 1.0F; v11++) {
               if (v11 != 0.0F || v10 != 0.0F) {
                  double v12 = MathHelper.wrapDegrees(Math.toDegrees(direction(yaw, v10, v11)));
                  double v14 = Math.abs(v5 - v12);
                  if (v14 < (double)v9) {
                     v9 = (float)v14;

                     v7 = v10;
                     v8 = v11;
                  }
               }
            }
         }

         event.setForward(v7);
         event.setStrafe(v8);
      }
   }

   @Generated
   private Kr() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static PlayerInput getDirectionalInputForDegrees(PlayerInput input, double dgs, float deadAngle) {
      boolean v4 = input.forward();
      boolean v5 = input.backward();
      boolean v6 = input.left();
      boolean v7 = input.right();

      if (dgs >= (double)(-90.0F + deadAngle) && dgs <= (double)(90.0F - deadAngle)) {
         v4 = true;
      } else if (dgs < (double)(-90.0F - deadAngle) || dgs > (double)(90.0F + deadAngle)) {
         v5 = true;
      }

      if (dgs >= (double)(0.0F + deadAngle) && dgs <= (double)(180.0F - deadAngle)) {
         v7 = true;
      } else if (dgs >= (double)(-180.0F + deadAngle) && dgs <= (double)(0.0F - deadAngle)) {

         v6 = true;
      }

      return new PlayerInput(v4, v5, v6, v7, input.jump(), input.sneak(), input.sprint());
   }

   public static float[] getMovementFromKeys() {
      float v0 = 0.0F;
      float v1 = 0.0F;
      if (InputUtil.isKeyPressed(EventItemUse.getWindow(), EventItemUse.options.forwardKey.getDefaultKey().getCode())) {
         v0++;
      }

      if (InputUtil.isKeyPressed(EventItemUse.getWindow(), EventItemUse.options.backKey.getDefaultKey().getCode())) {
         v0--;
      }

      Window result = EventItemUse.getWindow();
      int temp1 = EventItemUse.options.leftKey.getDefaultKey().getCode();

      if (InputUtil.isKeyPressed(result, temp1)) {
         v1++;
      }

      if (InputUtil.isKeyPressed(EventItemUse.getWindow(), EventItemUse.options.rightKey.getDefaultKey().getCode())) {
         v1--;
      }

      return new float[]{v0, v1};
   }

   public static double[] calculateDirection(float forward, float sideways, double distance) {
      float result = EventItemUse.player.getYaw();

      float v4 = result;
      if (forward != 0.0F) {
         if (sideways > 0.0F) {
            v4 += forward > 0.0F ? -45.0F : 45.0F;
         } else if (sideways < 0.0F) {
            v4 += forward > 0.0F ? 45.0F : -45.0F;
         }

         sideways = 0.0F;
         forward = forward > 0.0F ? 1.0F : -1.0F;
      }

      double v5 = Math.sin(Math.toRadians((double)(v4 + 90.0F)));
      double v7 = Math.cos(Math.toRadians((double)(v4 + 90.0F)));
      double v9 = (double)forward * distance * v7 + (double)sideways * distance * v5;
      double v11 = (double)forward * distance * v5 - (double)sideways * distance * v7;
      return new double[]{v9, v11};
   }

   public static double[] calculateDirection(double distance) {
      float[] v2 = getMovementFromKeys();

      return calculateDirection(v2[0], v2[1], distance);
   }

   public static PlayerInput getDirectionalInputForDegrees(PlayerInput input, double dgs) {
      return getDirectionalInputForDegrees(input, dgs, 20.0F);
   }

   public static boolean isMoving() {
      if (EventItemUse.player == null) {
         return false;
      } else {
         Vec2f result = EventItemUse.player.input.getMovementInput();

         if (result.y == 0.0F) {

            if (EventItemUse.player.input.getMovementInput().x == 0.0F) {
               return false;
            }
         }

         return true;
      }
   }

   public static void fixMovement(EventPlayerLook event, float yaw, float targetYaw) {
      float v3 = event.getForward();
      float v4 = event.getStrafe();
      float result = EventItemUse.player.isGliding() ? yaw : targetYaw;

      double v5 = MathHelper.wrapDegrees(Math.toDegrees(direction(result, v3, v4)));
      if (v3 == 0.0F) {

         if (v4 == 0.0F) {
            return;
         }
      }

      float v7 = 0.0F;
      float v8 = 0.0F;
      float v9 = Float.MAX_VALUE;

      for (float v10 = -1.0F; v10 <= 1.0F; v10++) {
         float v11 = -1.0F;

         while (true) {

            if (!(v11 <= 1.0F)) {
               break;
            }

            if (v11 != 0.0F || v10 != 0.0F) {
               double v12 = MathHelper.wrapDegrees(Math.toDegrees(direction(yaw, v10, v11)));
               double v14 = Math.abs(v5 - v12);
               if (v14 < (double)v9) {
                  v9 = (float)v14;
                  v7 = v10;
                  v8 = v11;
               }
            }

            v11++;
         }
      }

      event.setForward(v7);
      event.setStrafe(v8);
   }

   public static double getDegreesRelativeToView(Vec3d positionRelativeToPlayer, float yaw) {
      float v2 = (float)Math.atan2(-positionRelativeToPlayer.x, positionRelativeToPlayer.z);
      double result = Math.toRadians((double)MathHelper.wrapDegrees(yaw));

      double v3 = result;
      result = (double)v2;

      return Math.toDegrees(MathHelper.wrapDegrees(result - v3));
   }

   public static float getDirection() {
      float v0 = EventItemUse.player.getYaw();
      float v1 = 0.0F;
      if (EventItemUse.player.input.playerInput.forward()) {
         v1 = 1.0F;
      }

      if (EventItemUse.player.input.playerInput.backward()) {
         v1 = -1.0F;
      }

      if (v1 == 0.0F) {
         if (EventItemUse.player.input.playerInput.left()) {
            v0 -= 90.0F;
         }

         if (EventItemUse.player.input.playerInput.right()) {

            v0 += 90.0F;
         }
      } else {
         if (EventItemUse.player.input.playerInput.left()) {
            v0 -= 45.0F * v1;
         }

         if (EventItemUse.player.input.playerInput.right()) {
            v0 += 45.0F * v1;
         }
      }

      if (v1 < 0.0F) {
         v0 -= 180.0F;
      }

      return (float)Math.toRadians((double)v0);
   }

   public static void targetMovement() {
      float[] v0 = getMovementFromKeys();
      float v1 = v0[0];
      float v2 = v0[1];
      if (v1 != 0.0F || v2 != 0.0F) {
         Box v3 = AttackAura.target.getBoundingBox();
         double v4 = MathHelper.lerp(Math.random(), v3.minX, v3.maxX);
         double v6 = MathHelper.lerp(Math.random(), v3.minY, v3.maxY);

         double v8 = MathHelper.lerp(Math.random(), v3.minZ, v3.maxZ);
         v6 = MathHelper.clamp(v6, AttackAura.target.getY() + 0.2, AttackAura.target.getY() + (double)AttackAura.target.getHeight() - 0.2);
         Vec3d v10 = new Vec3d(v4, v6, v8);
         Vec3d v11 = v10.subtract(EventItemUse.player.getEyePos()).normalize();
         float v12 = (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(v11.z, v11.x)) - 90.0);
         double v13 = MathHelper.wrapDegrees(Math.toDegrees(direction(EventItemUse.player.isFlyingVehicle() ? EventItemUse.player.getYaw() : v12, v1, v2)));
         float v15 = 0.0F;
         float v16 = 0.0F;
         float v17 = Float.MAX_VALUE;

         for (float v18 = -1.0F; v18 <= 1.0F; v18++) {
            for (float v19 = -1.0F; v19 <= 1.0F; v19++) {
               if (v19 != 0.0F || v18 != 0.0F) {
                  double v20 = MathHelper.wrapDegrees(Math.toDegrees(direction(EventItemUse.player.getYaw(), v18, v19)));
                  double v22 = Math.abs(v13 - v20);
                  if (v22 < (double)v17) {
                     v17 = (float)v22;
                     v15 = v18;
                     v16 = v19;
                  }
               }
            }
         }

         EventItemUse.options.forwardKey.setPressed(v15 > 0.0F);
         EventItemUse.options.backKey.setPressed(v15 < 0.0F);
         EventItemUse.options.leftKey.setPressed(v16 > 0.0F);
         EventItemUse.options.rightKey.setPressed(v16 < 0.0F);
      }
   }

   public static double direction(float rotationYaw, float moveForward, float moveStrafing) {
      if (moveForward < 0.0F) {
         rotationYaw += 180.0F;
      }

      float v3 = 1.0F;

      if (moveForward < 0.0F) {
         v3 = -0.5F;
      }

      if (moveForward > 0.0F) {
         v3 = 0.5F;
      }

      if (moveStrafing > 0.0F) {
         rotationYaw -= 90.0F * v3;
      }

      if (moveStrafing < 0.0F) {
         rotationYaw += 90.0F * v3;
      }

      double result = Math.toRadians((double)rotationYaw);

      return result;
   }

   
}
