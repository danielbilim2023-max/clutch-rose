package dev.clutch.utils.misc;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4d;
import org.joml.Vector4f;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public final class Zq implements IMinecraft {
   private static final double NEAR_PLANE = 0.05;

   public static Vector4d getVector4D(Entity ent) {
      Vector4d result = getVector4D(ent, EventItemUse.getRenderTickCounter().getTickProgress(true));

      return result;
   }

   public static double centerX(Vector4d vec) {

      return vec.x + (vec.z - vec.x) / 2.0;
   }

   private static boolean m1648(Vec3d point, Vec3d cameraPos, Camera camera) {
      double v3 = point.x - cameraPos.x;
      double v5 = point.y - cameraPos.y;
      double v7 = point.z - cameraPos.z;
      double v9 = (double)camera.getYaw();
      double v11 = (double)camera.getPitch();
      double v13 = Math.toRadians(v9);
      double v15 = Math.toRadians(v11);
      double v17 = Math.cos(v15);
      double v19 = -Math.sin(v13) * v17;
      double v21 = -Math.sin(v15);
      double v23 = Math.cos(v13) * v17;
      double v25 = v19 * v3 + v21 * v5 + v23 * v7;
      boolean result;
      if (v25 > -10.0) {
         result = true;
         
      } else {
         result = false;
      }

      return result;
   }

   private static Matrix4d m1642(Matrix4f mat) {
      Matrix4d v1 = new Matrix4d();
      v1.m00((double)mat.m00()).m01((double)mat.m01()).m02((double)mat.m02()).m03((double)mat.m03());
      v1.m10((double)mat.m10()).m11((double)mat.m11()).m12((double)mat.m12()).m13((double)mat.m13());

      v1.m20((double)mat.m20()).m21((double)mat.m21()).m22((double)mat.m22()).m23((double)mat.m23());

      v1.m30((double)mat.m30()).m31((double)mat.m31()).m32((double)mat.m32()).m33((double)mat.m33());
      return v1;
   }

   @Generated
   private Zq() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static boolean isInFrontOfCamera(Vec3d worldPos) {
      Camera v1 = EventItemUse.gameRenderer.getCamera();
      if (v1 != null && v1.isReady()) {
         Vec3d temp1 = v1.getCameraPos();
         int v2 = 2076889222;

         return m1648(worldPos, temp1, v1);
      } else {
         return false;
      }
   }

   public static boolean cantSee(Vector4d vec) {
      if (vec == null) {
         return true;
      } else {
         double v1 = (double)EventItemUse.getWindow().getFramebufferWidth() / 2.0;
         double v3 = (double)EventItemUse.getWindow().getFramebufferHeight() / 2.0;
         if (!Double.isNaN(vec.x) && !Double.isNaN(vec.y) && !Double.isNaN(vec.z) && !Double.isNaN(vec.w)) {
            if (!Double.isInfinite(vec.x) && !Double.isInfinite(vec.y)) {

               if (!Double.isInfinite(vec.z) && !Double.isInfinite(vec.w)) {
                  if (!(vec.z < -v1) && !(vec.x > v1 * 2.0)) {
                     if (!(vec.w < -v3) && !(vec.y > v3 * 2.0)) {
                        return false;
                     }

                     return true;
                  }

                  return true;
               }
            }

            return true;
         } else {
            return true;
         }
      }
   }

   public static Vec3d worldSpaceToScreenSpace(Vec3d pos) {
      Camera v1 = EventItemUse.getEntityRenderDispatcher().camera;
      if (v1 == null) {
         return Vec3d.ZERO;
      } else {
         int v2 = EventItemUse.getWindow().getFramebufferHeight();
         int[] v3 = new int[]{0, 0, EventItemUse.getWindow().getFramebufferWidth(), v2};
         Vector3f v4 = new Vector3f();
         double v5 = pos.x - v1.getCameraPos().x;
         double v7 = pos.y - v1.getCameraPos().y;
         double v9 = pos.z - v1.getCameraPos().z;
         Vector4f v11 = new Vector4f((float)v5, (float)v7, (float)v9, 1.0F);
         v11.mul(vs.zs.lastWorldSpaceMatrix);
         Matrix4f v12 = new Matrix4f(vs.zs.lastProjMat);
         Matrix4f v13 = new Matrix4f(vs.zs.lastModMat);
         v12.mul(v13).project(v11.x(), v11.y(), v11.z(), v3, v4);
         double temp2 = (double)v4.x;

         Vec3d result = new Vec3d(temp2, (double)v4.y, (double)v4.z);
         return result;
      }
   }

   private static double m1646(double x, double screenW) {
      double result = -screenW * 2.0;

      return Math.max(result, Math.min(screenW * 3.0, x));
   }

   public static Vec2f fromVec3d(Vec3d vector) {
      double temp2 = Math.toDegrees(Math.atan2(vector.z, vector.x));

      float v4 = (float)MathHelper.wrapDegrees(temp2 - 90.0);
      double temp3 = Math.atan2(vector.y, Math.hypot(vector.x, vector.z));

      Vec2f result = new Vec2f(v4, (float)(-Math.toDegrees(temp3)));
      return result;
   }

   public static double getDistanceToGround() {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         for (double v0 = EventItemUse.player.getY(); v0 > 0.0; v0 -= 0.1) {
            if (!EventItemUse.world.getBlockState(EventItemUse.player.getBlockPos().down((int)(EventItemUse.player.getY() - v0 + 1.0))).isAir()) {
               double result = EventItemUse.player.getY() - v0;

               return result;
            }
         }

         return 256.0;
      } else {
         return 256.0;
      }
   }

   private static double m1647(double y, double screenH) {

      double result = -screenH;

      return Math.max(result * 2.0, Math.min(screenH * 3.0, y));
   }

   public static boolean canSee(Vec3d vec3d) {
      Camera v1 = EventItemUse.gameRenderer.getCamera();
      if (v1 == null) {

         return false;
      } else {
         Vec2f v2 = fromVec3d(vec3d.subtract(v1.getCameraPos()));

         boolean v6;
         if ((
               !(Math.abs(MathHelper.wrapDegrees(v2.x - v1.getYaw())) < 90.0F)
                  || !(Math.abs(MathHelper.wrapDegrees(v2.y - v1.getPitch())) < 60.0F)
            )
            && !canSee(new Box(BlockPos.ofFloored(vec3d)))) {
            v6 = false;
            
         } else {
            v6 = true;
         }

         return v6;
      }
   }

   public static Vec3d interpolate(Entity entity) {
      float v1 = EventItemUse.getRenderTickCounter().getTickProgress(true);
      int v2 = 315143412;
      return entity.getLerpedPos(v1);
   }

   private static Vec3d m1645(Zq.Ar clip, int[] viewport, int displayHeight, double scale) {
      double v5 = clip.w();
      if (Math.abs(v5) < 1.0E-14) {
         return new Vec3d((double)viewport[2] / scale / 2.0, (double)displayHeight / scale / 2.0, 0.0);
      } else {
         double v7 = 1.0 / v5;
         double v9 = clip.x * v7;
         double v11 = clip.y * v7;
         double v13 = clip.z * v7;

         double v15 = (v9 * 0.5 + 0.5) * (double)viewport[2] / scale;
         double v17 = ((double)displayHeight - (v11 * 0.5 + 0.5) * (double)viewport[3]) / scale;

         double v19 = v13 * 0.5 + 0.5;
         return new Vec3d(v15, v17, v5 > 0.0 ? v19 : -1.0);
      }
   }

   public static boolean canSee(Box box) {
      if (box != null && EventItemUse.gameRenderer != null) {
         Camera v1 = EventItemUse.gameRenderer.getCamera();
         if (v1 != null && v1.isReady()) {
            Vec3d v2 = v1.getCameraPos();
            Matrix4f v3 = new Matrix4f().rotation(v1.getRotation());
            Matrix4f v4 = EventItemUse.gameRenderer.getBasicProjectionMatrix(((Integer)EventItemUse.options.getFov().getValue()).floatValue());
            Frustum result = new Frustum(v3, v4);

            Frustum v5 = result;

            v5.setPosition(v2.x, v2.y, v2.z);
            return v5.isVisible(box);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static Vector4d getVector4D(Entity ent, float tickDelta) {
      if (ent == null) {
         return null;
      } else {
         Camera v2 = EventItemUse.getEntityRenderDispatcher().camera;
         if (v2 == null) {
            return null;
         } else {
            Vec3d v3 = v2.getCameraPos();
            Vec3d v4 = ent.getLerpedPos(tickDelta);
            Vec3d v5 = ent.getEntityPos();
            Box v6 = ent.getBoundingBox().offset(v4.subtract(v5));
            Vec3d v7 = v6.getCenter();
            double v8 = m1643(v7, v3);
            if (v8 < -5.0) {
               return null;
            } else {
               int v10 = EventItemUse.getWindow().getFramebufferHeight();
               int[] v11 = new int[]{0, 0, EventItemUse.getWindow().getFramebufferWidth(), v10};
               double v12 = 2.0;
               double v14 = (double)EventItemUse.getWindow().getFramebufferWidth() / 2.0;
               double v16 = (double)EventItemUse.getWindow().getFramebufferHeight() / 2.0;
               Vec3d[] result = new Vec3d[8];
               result[0] = new Vec3d(v6.minX, v6.minY, v6.minZ);
               result[1] = new Vec3d(v6.minX, v6.minY, v6.maxZ);
               result[2] = new Vec3d(v6.maxX, v6.minY, v6.minZ);
               result[3] = new Vec3d(v6.maxX, v6.minY, v6.maxZ);
               result[4] = new Vec3d(v6.minX, v6.maxY, v6.minZ);
               result[5] = new Vec3d(v6.minX, v6.maxY, v6.maxZ);
               result[6] = new Vec3d(v6.maxX, v6.maxY, v6.minZ);
               result[7] = new Vec3d(v6.maxX, v6.maxY, v6.maxZ);

               Vec3d[] v18 = result;
               int[][] v62 = new int[12][];
               v62[0] = new int[]{0, 1};
               v62[1] = new int[]{0, 2};
               v62[2] = new int[]{1, 3};
               v62[3] = new int[]{2, 3};
               v62[4] = new int[]{4, 5};
               v62[5] = new int[]{4, 6};
               v62[6] = new int[]{5, 7};
               v62[7] = new int[]{6, 7};
               v62[8] = new int[]{0, 4};

               v62[9] = new int[]{1, 5};
               v62[10] = new int[]{2, 6};
               v62[11] = new int[]{3, 7};
               int[][] v19 = v62;
               Zq.Ar[] v20 = new Zq.Ar[8];

               for (int v21 = 0; v21 < 8; v21++) {
                  v20[v21] = m1644(v18[v21], v3);
                  if (v20[v21] == null) {
                     return null;
                  }
               }

               double v51 = Double.MAX_VALUE;
               double v23 = Double.MAX_VALUE;
               double v25 = -Double.MAX_VALUE;
               double v27 = -Double.MAX_VALUE;
               int v29 = 0;

               for (int v30 = 0; v30 < 8; v30++) {
                  Zq.Ar v31 = v20[v30];
                  if (v31.viewZ() > 0.05) {
                     v29++;
                     Vec3d v32 = m1645(v31, v11, v10, v12);
                     double v33 = m1646(v32.x, v14);
                     double v35 = m1647(v32.y, v16);
                     v51 = Math.min(v51, v33);
                     v23 = Math.min(v23, v35);
                     v25 = Math.max(v25, v33);
                     v27 = Math.max(v27, v35);
                  }
               }

               for (int[] v59 : v19) {
                  Zq.Ar v34 = v20[v59[0]];
                  Zq.Ar v60 = v20[v59[1]];
                  boolean v36 = v34.viewZ() > 0.05;

                  boolean v37 = v60.viewZ() > 0.05;
                  if (v36 != v37) {
                     double v38 = v60.viewZ() - v34.viewZ();
                     if (!(Math.abs(v38) < 1.0E-14)) {
                        double v40 = (0.05 - v34.viewZ()) / v38;
                        v40 = Math.max(0.0, Math.min(1.0, v40));
                        Zq.Ar v42 = new Zq.Ar(
                           v34.x + v40 * (v60.x - v34.x),
                           v34.y + v40 * (v60.y - v34.y),
                           v34.z + v40 * (v60.z - v34.z),
                           v34.w() + v40 * (v60.w() - v34.w()),
                           0.05
                        );
                        Vec3d v43 = m1645(v42, v11, v10, v12);
                        double v44 = m1646(v43.x, v14);
                        double v46 = m1647(v43.y, v16);
                        v51 = Math.min(v51, v44);
                        v23 = Math.min(v23, v46);
                        v25 = Math.max(v25, v44);
                        v27 = Math.max(v27, v46);
                     }
                  }
               }

               if (v29 == 0 && v51 == Double.MAX_VALUE) {
                  return null;
               } else if (!(v25 <= v51) && !(v27 <= v23)) {
                  v51 = Math.max(-v14, v51);
                  v23 = Math.max(-v16, v23);
                  v25 = Math.min(v14 * 2.0, v25);
                  v27 = Math.min(v16 * 2.0, v27);
                  return new Vector4d(v51, v23, v25, v27);
               } else {
                  return null;
               }
            }
         }
      }
   }

   private static Zq.Ar m1644(Vec3d pos, Vec3d cameraPos) {
      double v2 = pos.x - cameraPos.x;
      double v4 = pos.y - cameraPos.y;
      double v6 = pos.z - cameraPos.z;
      Matrix4d v8 = m1642(vs.zs.lastWorldSpaceMatrix);
      Vector4d v9 = new Vector4d(v2, v4, v6, 1.0);
      v8.transform(v9);
      Matrix4d v10 = m1642(vs.zs.lastProjMat);
      Matrix4d v11 = m1642(vs.zs.lastModMat);
      Matrix4d v12 = new Matrix4d(v10).mul(v11);
      double result = v12.m00() * v9.x;

      double v13 = result + v12.m10() * v9.y + v12.m20() * v9.z + v12.m30() * v9.w;
      double v15 = v12.m01() * v9.x + v12.m11() * v9.y + v12.m21() * v9.z + v12.m31() * v9.w;
      double v17 = v12.m02() * v9.x + v12.m12() * v9.y + v12.m22() * v9.z + v12.m32() * v9.w;
      double v19 = v12.m03() * v9.x + v12.m13() * v9.y + v12.m23() * v9.z + v12.m33() * v9.w;
      return new Zq.Ar(v13, v15, v17, v19, -v9.z);
   }

   public static Vec3d interpolate(Entity entity, float tickDelta) {

      return entity.getLerpedPos(tickDelta);
   }

   private static double m1643(Vec3d pos, Vec3d cameraPos) {

      double v2 = pos.x - cameraPos.x;
      double v4 = pos.y - cameraPos.y;

      double v6 = pos.z - cameraPos.z;
      Matrix4d v8 = m1642(vs.zs.lastWorldSpaceMatrix);
      Vector4d v9 = new Vector4d(v2, v4, v6, 1.0);
      v8.transform(v9);
      return -v9.z;
   }

   @Environment(EnvType.CLIENT)
   private static record Ar(double x, double y, double z, double w, double viewZ)  {
    }
}
