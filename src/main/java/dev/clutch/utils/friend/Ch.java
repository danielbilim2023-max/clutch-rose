package dev.clutch.utils.friend;

import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.misc.Lp;
import dev.clutch.utils.render.gl.Vg;
import dev.clutch.utils.IMinecraft;

import dev.clutch.manager.rotation.RotationMode;
@Environment(EnvType.CLIENT)
public class Ch implements Vg {
   public Vec2f rotate;
   private float f397;
   private int f398;
   private int f399 = 0;
   private boolean f395;
   private float f394;
   private LivingEntity f391;
   private Vec3d f401;
   private Vec3d f400;
   private boolean f396;
   private float f392;
   private float f393;

   public static Vec2f getRotations(double x, double y, double z) {
      if (IMinecraft.EventItemUse.player == null) {
         return Vec2f.ZERO;
      } else {
         double v6 = x - IMinecraft.EventItemUse.player.getX();
         double v8 = y - IMinecraft.EventItemUse.player.getEyeY();
         double v10 = z - IMinecraft.EventItemUse.player.getZ();
         double v12 = (double)MathHelper.sqrt((float)(v6 * v6 + v10 * v10));

         double v19 = MathHelper.atan2(v10, v6) * (180.0 / Math.PI) - 90.0;

         float v14 = (float)v19;
         float v15 = (float)(-MathHelper.atan2(v8, v12) * (180.0 / Math.PI));
         return new Vec2f(v14, v15);
      }
   }

   private boolean m450(Vec3d dir, double range, Box box) {
      if (IMinecraft.EventItemUse.player == null) {
         return false;
      } else {
         Vec3d result = IMinecraft.EventItemUse.player.getEyePos();

         Vec3d v5 = result;
         if (!box.contains(v5)) {

            Vec3d temp2 = v5.add(dir.multiply(range));

            if (!box.raycast(v5, temp2).isPresent()) {
               return false;
            }
         }

         return true;
      }
   }

   private Vec3d m449(Entity target, double distance) {
      float v4 = 0.005F;
      float v5 = 0.015F;
      float v6 = 0.0015F;
      float v7 = 0.015F;
      double v8 = target.getBoundingBox().getLengthX();
      double v10 = target.getBoundingBox().getLengthY();
      double v12 = target.getBoundingBox().getLengthZ();
      if (this.f401.equals(Vec3d.ZERO)) {
         this.f401 = new Vec3d(m452(-0.02, 0.02), m452(-0.02, 0.02), m452(-0.02, 0.02));
      }

      if (this.f400.equals(Vec3d.ZERO)) {
         this.f400 = new Vec3d(0.0, v10 * 0.5, 0.0);
      }

      this.f400 = this.f400.add(this.f401);
      double v14 = (v8 - 0.1) / 2.0;
      double v16 = (v12 - 0.1) / 2.0;
      if (this.f400.x >= v14) {
         this.f401 = new Vec3d(-m452((double)v4, (double)v5), this.f401.getY(), this.f401.getZ());
      } else if (this.f400.x <= -v14) {
         this.f401 = new Vec3d(m452((double)v4, (double)v5), this.f401.getY(), this.f401.getZ());
      }

      if (this.f400.y >= v10 * 0.75) {
         this.f401 = new Vec3d(this.f401.getX(), -m452((double)v6, (double)v7), this.f401.getZ());
      } else if (this.f400.y <= v10 * 0.3) {
         double temp3 = this.f401.getX();

         Vec3d temp1 = new Vec3d(temp3, m452((double)v6, (double)v7), this.f401.getZ());
         this.f401 = temp1;
      }

      if (this.f400.z >= v16) {
         this.f401 = new Vec3d(this.f401.getX(), this.f401.getY(), -m452((double)v4, (double)v5));
      } else if (this.f400.z <= -v16) {
         this.f401 = new Vec3d(this.f401.getX(), this.f401.getY(), m452((double)v4, (double)v5));
      }

      if (IMinecraft.EventItemUse.player != null && !this.m450(IMinecraft.EventItemUse.player.getRotationVector(), distance, target.getBoundingBox())) {
         float v18 = (float)(v8 / 2.0) * 0.8F;

         for (float v19 = -v18; v19 <= v18; v19 += 0.1F) {
            float v20 = -v18;

            while (v20 <= v18) {
               for (float v21 = (float)(v10 * 0.9); (double)v21 >= v10 * 0.3; v21 -= 0.1F) {
                  Vec3d v22 = new Vec3d(target.getX() + (double)v19, target.getY() + (double)v21, target.getZ() + (double)v20);
                  Vec2f v23 = getRotations(v22);
                  Vec3d v24 = m451(v23.y, v23.x);
                  if (this.m450(v24, distance, target.getBoundingBox())) {
                     this.f400 = new Vec3d((double)v19, (double)v21, (double)v20);
                     return target.getEntityPos().add(this.f400);
                  }
               }

               v20 += 0.1F;
            }
         }
      }

      return target.getEntityPos().add(this.f400);
   }

   private float m453() {
      try {
         float v1 = Lp.getGCDValue();
         if (v1 > 0.0F) {
            return v1;
         }
      } catch (Exception v4) {
      }

      return 0.15F;
   }

   private static double m452(double min, double max) {
      double result = ThreadLocalRandom.current().nextDouble() * (max - min);

      return result + min;
   }

   @Override
   public void reset() {
      this.f391 = null;
      this.f394 = 0.0F;
      this.f395 = false;

      this.f397 = 0.0F;
      this.f398 = 0;
      this.f399 = 0;
      this.f396 = IMinecraft.EventItemUse.player != null;
      this.f400 = Vec3d.ZERO;
      this.f401 = Vec3d.ZERO;
      if (IMinecraft.EventItemUse.player != null) {
         this.f392 = IMinecraft.EventItemUse.player.getYaw();
         this.f393 = IMinecraft.EventItemUse.player.getPitch();
      } else {
         this.f392 = 0.0F;
         this.f393 = 0.0F;
      }
   }

   private static Vec3d m451(float pitch, float yaw) {
      float v2 = -yaw * (float) (Math.PI / 180.0) - (float) Math.PI;
      float v3 = -pitch * (float) (Math.PI / 180.0);

      float v4 = MathHelper.cos((double)v2);
      float v5 = MathHelper.sin((double)v2);
      float v6 = -MathHelper.cos((double)v3);
      double v10 = (double)v3;

      float v7 = MathHelper.sin(v10);
      return new Vec3d((double)(v5 * v6), (double)v7, (double)(v4 * v6));
   }

   @Override
   public void onRotation(AttackAura aura, LivingEntity target, float[] ranges, boolean canAttack) {
      if (IMinecraft.EventItemUse.player != null) {
         if (target == null) {
            this.reset();
         } else {
            if (this.f399 > 0) {
               this.f399--;
            }

            if (IMinecraft.EventItemUse.player.isBlocking()) {
               this.rotate = new Vec2f(IMinecraft.EventItemUse.player.getYaw(), IMinecraft.EventItemUse.player.getPitch());
               this.f392 = this.rotate.x;
               this.f393 = this.rotate.y;
            } else {
               if (!this.f396) {
                  this.f392 = IMinecraft.EventItemUse.player.getYaw();
                  this.f393 = IMinecraft.EventItemUse.player.getPitch();
                  this.f396 = true;
               }

               if (this.f391 != target) {
                  this.f391 = target;
                  this.f394 = 0.0F;
                  this.f395 = false;
                  this.f398 = 0;
               }

               boolean v5 = IMinecraft.EventItemUse.player.getAttackCooldownProgress(1.0F) > 0.9F && this.f399 <= 1;
               int v6 = 12;

               for (int v7 = 0; v7 < v6; v7++) {
                  this.f398++;
                  this.f397 = (float)((Math.sin((double)this.f398 * 0.17) * 0.12 + (Math.random() * 0.08 - 0.04)) * 0.7F);
                  Vec3d v8 = this.m448(target);
                  Vec2f v9 = getRotations(v8);
                  float v10 = v9.x;
                  float v11 = v9.y;
                  float v12 = Math.abs(MathHelper.wrapDegrees(v10 - this.f392));
                  if (!this.f395) {
                     float v13 = 0.0055F;
                     if (v12 > 60.0F) {
                        v13 += 0.028800001F;
                     } else if (v12 > 30.0F) {
                        v13 += 0.014400001F;
                     } else {
                        v13 += 0.0072000003F;
                     }

                     if (v5) {
                        v13 += 0.012857143F;
                     }

                     this.f394 = this.f394 + v13 * (1.6F + this.f397);
                     if (this.f394 >= 0.22F) {
                        this.f395 = true;
                     }
                  } else {
                     float v28 = v5 ? 0.045F : 0.008F;
                     this.f394 = this.f394 - v28 * (2.1F + this.f397);
                     if (this.f394 <= -0.04F) {
                        this.f395 = false;
                     }
                  }

                  float v29 = MathHelper.clamp(this.f394, 0.0F, IMinecraft.EventItemUse.player.isGliding() ? 0.38F : 0.26F);
                  if (v5) {
                     float result = v29 + 0.1F;
                     float v34;
                     if (IMinecraft.EventItemUse.player.isGliding()) {

                        v34 = 0.46F;
                     } else {
                        v34 = 0.34F;
                     }

                     v29 = Math.min(result, v34);
                  }

                  v29 += this.f397 * 0.5F;
                  if (this.f398 % (7) == 0) {
                     v29 += 0.03F;
                  }

                  float v14 = MathHelper.wrapDegrees(v10 - this.f392);
                  float v15 = v11 - this.f393;
                  float v16 = IMinecraft.EventItemUse.player.isGliding() ? 42.0F : (v5 ? 28.0F : 20.0F);
                  float v17 = IMinecraft.EventItemUse.player.isGliding() ? 12.0F : (v5 ? 4.5F : 2.8F);
                  v14 = MathHelper.clamp(v14, -v16, v16);
                  v15 = MathHelper.clamp(v15, -v17, v17);
                  float v18 = v29 * 0.28F;
                  float v19 = v29 * (0.85F + this.f397 * 0.4F);

                  float v20 = this.f392 + v14 * v19;
                  float v21 = this.f393 + v15 * v18;
                  float v22 = this.m453();
                  if (v22 > 0.0F) {
                     v20 = this.f392 + (float)Math.round((v20 - this.f392) / v22) * v22;
                     v21 = this.f393 + (float)Math.round((v21 - this.f393) / v22) * v22;
                  }

                  v21 = MathHelper.clamp(v21, -89.0F, 89.0F);
                  this.f392 = v20;
                  this.f393 = v21;
               }

               float v26 = IMinecraft.EventItemUse.player.isGliding() && target.isGliding() ? 360.0F : 180.0F;
               RotationMode.update(new Rotation(this.f392, this.f393), v26, v26, v26, v26, 0, 1, false);
               AttackAura.lastYaw = this.f392;
               AttackAura.lastPitch = this.f393;
               this.rotate = new Vec2f(this.f392, this.f393);
            }
         }
      }
   }

   private Vec3d m448(LivingEntity target) {
      int v3 = -1448408570;
      int v4 = 397765041;

      Vec3d v2 = this.m449(target, 128.0);
      if (v2 == null) {
         v2 = target.getBoundingBox().getCenter();
      }

      return v2;
   }

   @Override
   public void onAttack() {
      int temp1 = 10;

      this.f399 = temp1;
   }

   public static Vec2f getRotations(Vec3d vec3d) {

      return getRotations(vec3d.x, vec3d.y, vec3d.z);
   }

   public Ch() {
      this.rotate = Vec2f.ZERO;
      this.f400 = Vec3d.ZERO;
      this.f401 = Vec3d.ZERO;
   }

   
}
