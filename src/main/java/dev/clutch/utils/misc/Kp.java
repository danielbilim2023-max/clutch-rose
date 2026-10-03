package dev.clutch.utils.misc;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Vector2f;
import org.joml.Vector4f;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.PacketUtil;

@Environment(EnvType.CLIENT)
public final class Kp implements IMinecraft {
   public static Vec3d getClosestVec(Vec3d vec, Entity entity) {
      return getClosestVec(vec, entity.getBoundingBox());
   }

   public static Vec3d getClosestVec(Entity entity) {
      Vec3d v1 = EventItemUse.player.getEyePos();
      int v2 = 1201896466;

      return getClosestVec(v1, entity).subtract(v1);
   }

   public static boolean validDistance(Entity entity, float distance, boolean smart) {
      return getStrictDistance(entity) < (double)distance;
   }

   public static Rotation cameraAngle() {
      Rotation result = new Rotation(EventItemUse.player.getYaw(), EventItemUse.player.getPitch());
      return result;
   }

   public static Vector4f calculateRotationFromCamera(LivingEntity target) {
      float v1 = EventItemUse.getRenderTickCounter().getTickProgress(false);
      Vec3d v2 = EventItemUse.player.getCameraPosVec(v1);
      Vec3d result = getClosestTargetPoint(target).subtract(v2);

      Vec3d v3 = result;
      float v4 = MathHelper.wrapDegrees((float)(Math.toDegrees(Math.atan2(v3.z, v3.x)) - 90.0));
      double v11 = v3.x * v3.x;

      float v5 = (float)(-Math.toDegrees(Math.atan2(v3.y, Math.sqrt(v11 + v3.z * v3.z))));
      float v6 = MathHelper.wrapDegrees(v4 - EventItemUse.player.getYaw());
      float v7 = v5 - EventItemUse.player.getPitch();
      return new Vector4f(v4, v5, v6, v7);
   }

   public static Vec2f getVecTAKSA1(Vec3d targetedEntity) {
      double v1 = targetedEntity.getX();
      double v3 = targetedEntity.getY();
      double v5 = targetedEntity.getZ();
      double v7 = v1 - EventItemUse.player.getX();
      double temp1 = EventItemUse.player.getY();
      double temp2 = (double)EventItemUse.player.getEyeHeight(EventItemUse.player.getPose());

      double v9 = v3 - (temp1 + temp2);
      double result = v5 - EventItemUse.player.getZ();

      double v11 = result;
      double v13 = Math.sqrt(v7 * v7 + v11 * v11);
      float v15 = (float)Math.toDegrees(Math.atan2(v11, v7)) - 90.0F;
      float v16 = (float)(-Math.toDegrees(Math.atan2(v9, v13)));
      Vec2f v20 = new Vec2f(v15, v16);
      return v20;
   }

   public static float interpolate(double oldValue, double newValue, double interpolationValue) {
      double result = oldValue + (newValue - oldValue) * interpolationValue;
      int v6 = 1436632502;

      return (float)result;
   }

   public static boolean isPlayerInWeb() {
      Box v0 = EventItemUse.player.getBoundingBox();
      BlockPos v1 = EventItemUse.player.getBlockPos();
      Stream<BlockPos> result = m1517(v1).stream();

      return result.anyMatch(pos -> m1516(v0, pos));
   }

   public static Vec3d getVector(LivingEntity target) {
      double v1 = (double)(target.getWidth() / 2.0F);
      double v3 = MathHelper.clamp(target.getEyeY() - target.getY(), 0.0, (double)target.getHeight());

      double v11 = EventItemUse.player.getX();

      double v5 = MathHelper.clamp(v11 - target.getX(), -v1, v1);
      double v7 = MathHelper.clamp(EventItemUse.player.getZ() - target.getZ(), -v1, v1);
      return new Vec3d(
         target.getX() - EventItemUse.player.getX() + v5,
         target.getY() - EventItemUse.player.getEyeY() + v3,
         target.getZ() - EventItemUse.player.getZ() + v7
      );
   }

   public static double getStrictDistance(Entity entity) {
      return getClosestVec(entity).length();
   }

   public static double calculateFOVFromCamera(LivingEntity target) {
      Vector4f v1 = calculateRotationFromCamera(target);

      float v2 = v1.z;
      float v3 = v1.w;
      return Math.sqrt((double)(v2 * v2 + v3 * v3));
   }

   public static float[] getMovementFromKeys() {
      float v0 = 0.0F;
      float v1 = 0.0F;
      Window v2 = EventItemUse.getWindow();
      if (InputUtil.isKeyPressed(v2, EventItemUse.options.forwardKey.getDefaultKey().getCode())) {
         v0++;
      }

      Key temp1 = EventItemUse.options.backKey.getDefaultKey();

      if (InputUtil.isKeyPressed(v2, temp1.getCode())) {
         v0--;
      }

      int v6 = EventItemUse.options.leftKey.getDefaultKey().getCode();

      if (InputUtil.isKeyPressed(v2, v6)) {
         v1++;
      }

      if (InputUtil.isKeyPressed(v2, EventItemUse.options.rightKey.getDefaultKey().getCode())) {
         v1--;
      }

      float[] result = new float[]{v0, 0.0F};

      result[1] = v1;
      return result;
   }

   public static float wrapAngleTo180(float angle) {
      angle %= 360.0F;

      if (angle >= 180.0F) {
         angle -= 360.0F;
         
      }

      if (angle < -180.0F) {
         angle += 360.0F;
      }

      return angle;
   }

   public static Vec3d getClosestTargetPoint(Vec3d vec, Entity entity, float point) {
      if (entity == null) {
         return Vec3d.ZERO;
      } else {
         Box v3 = entity.getBoundingBox().expand((double)(-point));
         Vec3d v4 = v3.getCenter();
         Vec3d v5 = null;
         double v6 = Double.MAX_VALUE;

         for (double v8 = 0.0; v8 <= (v3.maxX - v3.minX) / 2.0; v8 += 0.1) {
            for (double v10 = 0.0; v10 <= (v3.maxY - v3.minY) / 2.0; v10 += 0.1) {
               for (double v12 = 0.0; v12 <= (v3.maxZ - v3.minZ) / 2.0; v12 += 0.1) {
                  for (int v17 : new int[]{-1, 1}) {
                     for (int v21 : new int[]{-1, 1}) {
                        int[] v22 = new int[]{-1, 1};

                        for (int v25 : v22) {
                           double v26 = v4.x + (double)v17 * v8;
                           double v28 = v4.y + (double)v21 * v10;
                           double v30 = v4.z + (double)v25 * v12;
                           Vec3d v32 = new Vec3d(v26, v28, v30);
                           Vector2f v33 = calculate(v32);
                           HitResult v34 = Np.calculateRayTrace(6.0, v33.x, v33.y, EventItemUse.player, false);
                           if (v34 instanceof EntityHitResult) {
                              EntityHitResult v35 = (EntityHitResult)v34;
                              if (v35.getEntity().equals(entity)) {
                                 double v36 = vec.distanceTo(v32);
                                 if (v36 < v6) {
                                    v6 = v36;
                                    v5 = v32;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (v5 != null) {
            return v5;
         } else {
            double v39 = PacketUtil.clamp(vec.x, v3.minX, v3.maxX);
            double v40 = PacketUtil.clamp(vec.y, v3.minY, v3.maxY);
            double v41 = PacketUtil.clamp(vec.z, v3.minZ, v3.maxZ);
            return new Vec3d(v39, v40, v41);
         }
      }
   }

   public static Vec3d getClosestTargetPoint(Entity entity) {
      int v2 = -40497445;

      float v1 = EventItemUse.getRenderTickCounter().getTickProgress(false);
      return getClosestTargetPoint(EventItemUse.player.getCameraPosVec(v1), entity, Math.min(entity.getWidth(), entity.getHeight()) / 4.0F);
   }

   public static double[] calculateDirection(float forward, float sideways, double distance) {
      float v4 = EventItemUse.player.getYaw();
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

   public static Vec3d getNearestPoint(LivingEntity entity) {
      Vec3d v1 = EventItemUse.player.getEyePos();
      double temp2 = MathHelper.clamp(v1.x, entity.getBoundingBox().minX, entity.getBoundingBox().maxX);
      double temp3 = v1.y;
      Box temp4 = entity.getBoundingBox();

      Vec3d result = new Vec3d(
         temp2,
         MathHelper.clamp(temp3, temp4.minY, entity.getBoundingBox().maxY),
         MathHelper.clamp(v1.z, entity.getBoundingBox().minZ, entity.getBoundingBox().maxZ)
      );
      return result;
   }

   public static Vec3d getVector4(LivingEntity target) {
      double v1 = (double)(target.getWidth() / 2.0F);

      double v3 = MathHelper.clamp(target.getY() - 6.0, 0.0, (double)target.getHeight());
      double v5 = MathHelper.clamp(EventItemUse.player.getX() - target.getX(), -v1, v1);
      double v7 = MathHelper.clamp(EventItemUse.player.getZ() - target.getZ(), -v1, v1);
      Vec3d result = new Vec3d(target.getX() - EventItemUse.player.getX() + v5,
         target.getY() - EventItemUse.player.getY() - 0.8F,
         target.getZ() - EventItemUse.player.getZ() + v7);
      return result;
   }

   @Generated
   private Kp() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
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

      return Math.toRadians((double)rotationYaw);
   }

   public static boolean collideWith(LivingEntity entity, float grow) {
      Box v2 = EventItemUse.player.getBoundingBox();
      Box v3 = entity.getBoundingBox().expand((double)grow, 0.0, (double)grow);
      if (v2.maxX > v3.minX && v2.maxY > v3.minY && v2.maxZ > v3.minZ && v2.minX < v3.maxX) {

         if (v2.minY < v3.maxY) {
            double v8;
            int result = (v8 = v2.minZ - v3.maxZ) == 0.0 ? 0 : (v8 < 0.0 ? -1 : 1);

            if (result < 0) {
               return true;
            }
         }
      }

      return false;
   }

   public static Vector2f calculate(Vec3d fromVec, Vec3d toVec) {
      double v2 = 180.0 / Math.PI;

      Vec3d v4 = toVec.subtract(fromVec);
      double v5 = Math.hypot(v4.x, v4.z);
      double v11 = MathHelper.atan2(v4.z, v4.x);

      float v7 = (float)(v11 * (180.0 / Math.PI)) - 90.0F;
      float v8 = (float)(-(MathHelper.atan2(v4.y, v5) * (180.0 / Math.PI)));
      return new Vector2f(v7, v8);
   }

   public static Vec3d getVector3(LivingEntity target) {
      double v1 = MathHelper.clamp(target.getY() - target.getY(), 0.0, (double)target.getHeight());
      double v3 = MathHelper.clamp(EventItemUse.player.getX() - target.getX(), 0.0, 0.0);
      double v5 = MathHelper.clamp(EventItemUse.player.getZ() - target.getZ(), 0.0, 0.0);
      double temp2 = target.getX() - EventItemUse.player.getX() + v3;
      double temp3 = target.getY() - EventItemUse.player.getY() - 0.8F;
      double temp4 = target.getZ() - EventItemUse.player.getZ();

      Vec3d result = new Vec3d(temp2, temp3, temp4);
      return result;
   }

   public static boolean nullCheck() {
      if (EventItemUse.player != null) {
         if (EventItemUse.world != null) {
            return false;
         }

         
      }

      return true;
   }

   public static Rotation getOffset(Rotation deltaToTarget, float progress) {
      float v2;
      float v3;
      float v4;
      float v5;
      float v6;
      float v7;
      boolean result;
      label46: {
         v2 = 3.0F;
         v3 = 1.0F - (float)Math.cos((double)progress * Math.PI);
         v4 = Math.signum(deltaToTarget.getYaw());
         v5 = Math.signum(deltaToTarget.getPitch());
         v6 = 0.0F;
         v7 = 0.0F;
         if (Math.abs(deltaToTarget.getYaw()) < 1.5F) {

            if (Math.abs(deltaToTarget.getYaw()) > 10.0F) {
               result = true;
               break label46;
            }
         }

         result = false;
      }

      boolean v8 = result;
      if (v8) {
         v6 = v5 * v2 * (1.0F - progress);
         v7 = 0.0F;
      } else if (v5 > 0.0F && v4 >= 0.0F) {
         v6 = -v2 * (1.0F - progress);
         v7 = -v2 * v3;
      } else if (v5 > 0.0F && v4 < 0.0F) {
         v6 = v2 * (1.0F - progress);
         v7 = -v2 * v3;
      } else if (v5 < 0.0F && v4 >= 0.0F) {
         v6 = -v2 * (1.0F - progress);
         v7 = v2 * v3;
      } else if (v5 < 0.0F && v4 < 0.0F) {
         v6 = v2 * (1.0F - progress);
         v7 = v2 * v3;
      }

      return new Rotation(v6, v7);
   }

   private static boolean m1516(Box playerBox, BlockPos pos) {
      boolean result = EventItemUse.world.getBlockState(pos).isOf(Blocks.COBWEB);

      if (!result) {
         return false;
      } else {
         Box v6 = new Box(pos);
         Box v2 = v6;

         return playerBox.intersects(v2);
      }
   }

   public static BlockHitResult raycast(Vec3d start, Vec3d end, ShapeType shapeType, Entity entity) {
      ClientWorld result = EventItemUse.world;
      RaycastContext temp1 = new RaycastContext(start, end, shapeType, FluidHandling.NONE, entity);
      return result.raycast(temp1);
   }

   private static List<BlockPos> m1517(BlockPos center) {
      ArrayList v1 = new ArrayList();

      for (int v2 = center.getX() - 2; v2 <= center.getX() + 2; v2++) {
         for (int v3 = center.getY() - 1; v3 <= center.getY() + 4; v3++) {
            for (int v4 = center.getZ() - 2; v4 <= center.getZ() + 2; v4++) {
               v1.add(new BlockPos(v2, v3, v4));
            }
         }
      }

      return v1;
   }

   public static float getAngleDiff(float targetYaw, float currentYaw) {
      float v2 = targetYaw - currentYaw;

      while (v2 <= -180.0F) {
         v2 += 360.0F;
      }

      while (true) {
         int v3 = 1108475263;

         if (!(v2 > 180.0F)) {
            return Math.abs(v2);
         }

         v2 -= 360.0F;
      }
   }

   public static Vec3d getClosestVec(Vec3d vec, Box AABB) {
      Vec3d _tmp;
      double temp2 = PacketUtil.clamp(vec.x, AABB.minX, AABB.maxX);
         _tmp = new Vec3d(temp2, PacketUtil.clamp(vec.y, AABB.minY, AABB.maxY), PacketUtil.clamp(vec.z, AABB.minZ, AABB.maxZ));
      return _tmp;
   }

   public static float calculateCorrectYawOffset(float yaw) {
      double v1 = EventItemUse.player.getX() - EventItemUse.player.lastX;
      double v3 = EventItemUse.player.getZ() - EventItemUse.player.lastZ;
      float v5 = (float)(v1 * v1 + v3 * v3);
      float v6 = EventItemUse.player.lastBodyYaw;
      float v7 = v6;
      if (v5 > 0.0025000002F) {
         v7 = (float)MathHelper.atan2(v3, v1) * 180.0F / (float) Math.PI - 90.0F;
      }

      if (EventItemUse.player != null && EventItemUse.player.handSwingProgress > 0.0F) {
         v7 = yaw;
      }

      float v8 = MathHelper.wrapDegrees(yaw - (v6 + MathHelper.wrapDegrees(v7 - v6) * 0.3F));
      v8 = MathHelper.clamp(v8, -15.0F, 15.0F);

      v6 = yaw - v8;
      if (v8 * v8 > 2500.0F) {
         v6 += v8 * 0.2F;
      }

      return v6;
   }

   public static double[] calculateDirection(double distance) {
      float[] v2 = getMovementFromKeys();
      float result = v2[0];
      float temp1 = v2[1];

      return calculateDirection(result, temp1, distance);
   }

   public static Vector2f calculate(Vec3d toVec) {
      Vec3d result = EventItemUse.player.getEntityPos();
      double temp2 = EventItemUse.player.getEyeY();

      int v1 = -1306773806;

      return calculate(result.add(0.0, temp2, 0.0), toVec);
   }

   public static Vec3d getVector2(LivingEntity target) {
      double v1 = MathHelper.clamp(target.getEyeY() - target.getY(), 0.0, (double)target.getHeight());
      double result = EventItemUse.player.getX() - target.getX();

      double v3 = MathHelper.clamp(result, 0.0, 0.0);
      double v5 = MathHelper.clamp(EventItemUse.player.getZ() - target.getZ(), 0.0, 0.0);
      return new Vec3d(
         target.getX() - EventItemUse.player.getX() + v3,
         target.getY() - EventItemUse.player.getEyeY() + v1,
         target.getZ() - EventItemUse.player.getZ() + v5
      );
   }

   
}
