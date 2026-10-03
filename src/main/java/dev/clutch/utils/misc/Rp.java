package dev.clutch.utils.misc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityPose;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public final class Rp implements IMinecraft {
   private static double m1571(Vec3d first, Vec3d second) {
      double v2;
      double v4;
      double result = (v2 = first.x - second.x) * v2 + (v4 = first.y - second.y) * v4;
      int v8 = 466377993;

      double v6;
      return Math.sqrt(result + (v6 = first.z - second.z) * v6);
   }

   @Generated
   private Rp() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static HitResult traceBlock(Vec3d startVec, Vec3d endVec, ShapeType blockMode, FluidHandling fluidMode) {
      ClientWorld result = EventItemUse.world;
      RaycastContext temp1 = new RaycastContext(startVec, endVec, blockMode, fluidMode, EventItemUse.player);

      return result.raycast(temp1);
   }

   public static List<Vec3d> entityBoxVec3dsAlternate(Box aabb) {
      ArrayList v1 = new ArrayList();
      double v2 = 0.01F;
      int v4 = 17;
      byte v5 = 5;
      int v6 = 24;
      int v7 = 6;
      aabb = aabb.offset(-v2, -v2, -v2);
      double[] v8 = new double[]{aabb.maxX - aabb.minX, aabb.maxY - aabb.minY, (aabb.maxY - aabb.minY) / 1.05};
      double[] v9 = new double[]{aabb.minX + v8[0] / 2.0, aabb.minY, aabb.minZ + v8[0] / 2.0};
      double[] v10 = new double[]{aabb.minX, aabb.minY, aabb.minZ};
      double[] result = new double[]{aabb.maxX, aabb.maxY, 0.0};

      result[2] = aabb.maxZ;
      double[] v11 = result;
      double v44 = Math.sqrt(v8[0] * v8[0] + v8[0] * v8[0] + v8[0] * v8[0]);

      float v12 = (float)v44 / 2.0F;
      ClientPlayerEntity v13 = EventItemUse.player;
      if (v13 == null) {
         return null;
      } else {
         float v14 = (float)(
            (1.0 - Math.min(v13.getEntityPos().distanceTo(new Vec3d(v9[0], v9[1], v9[2])) / 5.0, 1.0))
               * Math.min(v13.getEntityPos().distanceTo(new Vec3d(v9[0], v13.getY(), v9[2])) / 0.6F, 1.0)
         );

         int v15 = lerp(v5, v4, v14);
         int v16 = lerp(v7, v6, v14);
         float v17 = 0.0F;
         int[] v18 = IntStream.range(0, v15).toArray();
         int v19 = v18.length;

         for (int v20 = 0; v20 < v19; v20++) {
            Integer v21 = v18[v20];
            boolean v22 = v21 == 0 || v21 == v15 - 1;
            double v23 = lerp(v10[0], v11[0], (double)((float)v21.intValue() / (float)(v15 - 1)));
            int[] v25 = IntStream.range(0, v15).toArray();
            int v26 = v25.length;

            for (int v27 = 0; v27 < v26; v27++) {
               Integer v28 = v25[v27];
               boolean v29 = v28 == 0 || v28 == v15 - 1;
               double v30 = lerp(v10[2], v11[2], (double)((float)v28.intValue() / (float)(v15 - 1)));
               int[] v32 = IntStream.range(0, v16).toArray();
               int v33 = v32.length;

               for (int v34 = 0; v34 < v33; v34++) {
                  Integer v35 = v32[v34];
                  boolean v36 = v35 == 0 || v35 == v16 - 1;
                  double v37 = lerp(v10[1], v11[1], (double)((float)v35.intValue() / (float)(v16 - 1)));
                  Vec3d v39 = new Vec3d(v23, v37, v30);
                  if ((v22 || v29 || v36)
                     && !(v13.getEntityPos().distanceTo(v39.add(0.0, (double)(-v13.getEyeHeight(EntityPose.STANDING)), 0.0)) < (double)v12)
                     && m1570(v13, v39, v17)
                     && !v1.add(v39)) {
                     break;
                  }
               }
            }
         }

         return v1;
      }
   }

   public static double lerp(double a, double b, double f) {

      double temp1 = f * (b - a);

      return a + temp1;
   }

   public static Vec3d getBestVector3dOnEntityBox(Box aabb, boolean alwaysMultipoints) {
      if (aabb == null) {
         return EventItemUse.player.getEyePos();
      } else {
         double[] v2 = new double[]{aabb.maxX - aabb.minX, aabb.maxY - aabb.minY, (aabb.maxY - aabb.minY) / 1.1F};
         double[] v3 = new double[]{aabb.minX + v2[0] / 2.0, aabb.minY, aabb.minZ + v2[0] / 2.0};
         double[] v4 = new double[]{EventItemUse.player.getY() - v3[1], m1567(EventItemUse.player, v3[0], v3[2])};
         double result = clamp(ap.BACK_OUT.ease((v4[1] - v2[0] / 2.0) / (5.0 + v2[0] / 2.0)), 0.1, 0.95);

         double v5 = result;
         double v7 = clamp(v5 * v5, 0.0, 1.0);
         double v9 = clamp(v2[2] / 2.0 * v7 + v2[2] / 2.0 * clamp(v4[0] + v7, 0.0, 1.0), 0.0, v2[2]);
         Vec3d v11 = new Vec3d(v3[0], v3[1] + v9, v3[2]);
         if (!alwaysMultipoints && !m1569(EventItemUse.player, v11)) {
            v11 = v11.add(0.0, -v9 / 2.0, 0.0);
         }

         if (!(v2[1] <= 1.0) && (alwaysMultipoints || !m1569(EventItemUse.player, v11))) {
            List<Vec3d> v12 = entityBoxVec3dsAlternate(aabb);
            float v13 = 1.0F - (float)Math.max(Math.min((v4[1] - 2.0) / 3.0, 1.0), 0.0);
            Vec3d v14 = new Vec3d(
               EventItemUse.player.getX(), EventItemUse.player.getY() + 0.6F + lerp(v9, v9 / 2.5, (double)v13), EventItemUse.player.getZ()
            );
            if (v12 != null && v12.size() > 1) {
               v12.sort(Comparator.comparing(vec3 -> {

                  return m1571(v14, vec3);
               }));
            }

            return v12 != null && !v12.isEmpty() ? (Vec3d)v12.getFirst() : v11;
         } else {
            return v11;
         }
      }
   }

   public static Vec3d getVecNewStatic(Box aabb) {
      if (aabb == null) {
         return EventItemUse.player.getEyePos();
      } else {

         double v1 = aabb.minX + (aabb.maxX - aabb.minX) / 2.0;
         double v3 = aabb.minY + (aabb.maxY - aabb.minY) / 2.0;
         double v5 = aabb.minZ + (aabb.maxZ - aabb.minZ) / 2.0;
         Vec3d v7 = new Vec3d(v1, v3 + 0.25, v5);
         if (!m1569(EventItemUse.player, v7)) {
            List<Vec3d> v8 = entityBoxVec3dsAlternate(aabb);
            if (v8 != null && !v8.isEmpty()) {
               v8.sort(Comparator.comparing(vec -> {
                  Vec3d temp1 = EventItemUse.player.getEyePos();

                  return vec.squaredDistanceTo(temp1);
               }));
               return (Vec3d)v8.get(0);
            }
         }

         return v7;
      }
   }

   private static boolean m1568(ClientPlayerEntity self, double x, double y, double z) {
      Vec3d result = new Vec3d(x, y, z);

      Vec3d v7 = result;
      return EventItemUse.world != null && traceBlock(self.getEyePos(), v7, ShapeType.COLLIDER, FluidHandling.NONE).getType() != Type.BLOCK;
   }

   private static boolean m1569(ClientPlayerEntity self, Vec3d vec) {
      Vec3d result = new Vec3d(self.getX(), self.getEyeY(), self.getZ());

      Vec3d v2 = result;
      int v3 = -773058585;
      int v6 = v3 * (v3 + 1);

      return EventItemUse.world != null && traceBlock(v2, vec, ShapeType.COLLIDER, FluidHandling.NONE).getType() != Type.BLOCK;
   }

   public static int lerp(int a, int b, float f) {
      float temp1 = f * (float)(b - a);

      return a + (int)temp1;
   }

   private static boolean m1570(ClientPlayerEntity selfEntity, Vec3d xyz, float scale) {
      boolean result;
      if (scale == 0.0F) {
         result = m1568(selfEntity, xyz.x, xyz.y, xyz.z);
         
      } else {
         result = m1568(selfEntity, xyz.x, xyz.y, xyz.z)
            && m1568(selfEntity, xyz.x, xyz.y + (double)scale, xyz.z)
            && m1568(selfEntity, xyz.x, xyz.y - (double)scale, xyz.z)
            && m1568(selfEntity, xyz.x + (double)scale, xyz.y, xyz.z)
            && m1568(selfEntity, xyz.x - (double)scale, xyz.y, xyz.z)
            && m1568(selfEntity, xyz.x, xyz.y, xyz.z + (double)scale)
            && m1568(selfEntity, xyz.x, xyz.y, xyz.z - (double)scale);
      }

      return result;
   }

   private static double m1567(ClientPlayerEntity self, double x, double z) {
      double v5 = self.getX() - x;
      double result = self.getZ();

      double v7 = result - z;
      int v9 = 1389278090;
      int v12 = v9 * (v9 + 1);

      return (double)MathHelper.sqrt((float)(v5 * v5 + v7 * v7));
   }

   public static Vec3d getBestVector3dOnEntityBox(Box aabb) {

      Vec3d result = getBestVector3dOnEntityBox(aabb, false);

      return result;
   }

   public static double clamp(double value, double min, double max) {
      double result = Math.min(max, Math.max(value, min));

      int v7 = 515126443;

      return result;
   }

   
}
