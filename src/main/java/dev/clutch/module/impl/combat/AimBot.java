package dev.clutch.module.impl.combat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.TridentItem;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.utils.misc.Lp;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Aim Bot",
   desc = "Auto-aim for bow and trident with target prediction and gravity compensation",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class AimBot extends Module {
   public BooleanSetting onlyWhenUsing = new BooleanSetting(this, "Only when charging", true);
   public BooleanSetting friendsSet;
   public SliderSetting predictMult;
   public SliderSetting smoothH;
   public SliderSetting range;
   public BooleanSetting playersSet = new BooleanSetting(this, "Attack players", true);
   private final Map<UUID, Vec3d[]> f309;
   public SliderSetting smoothV;
   public BooleanSetting mobsSet = new BooleanSetting(this, "Attack mobs", false);
   private LivingEntity f310;

   private boolean m394() {
      if (EventItemUse.player != null && EventItemUse.player.isUsingItem()) {
         Item v1 = EventItemUse.player.getActiveItem().getItem();
         if (!(v1 instanceof BowItem)) {

            if (!(v1 instanceof CrossbowItem) && !(v1 instanceof TridentItem)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private double m388(double fromY, double ux, double uz, float speed, double elevRad, double targetD) {
      double v12 = Math.cos(elevRad);
      double v14 = Math.sin(elevRad);
      double v16 = ux * v12 * (double)speed;
      double v18 = v14 * (double)speed;
      double v20 = uz * v12 * (double)speed;
      double v22 = 0.0;
      double v24 = fromY;
      double v26 = 0.0;
      double v28 = 0.0;
      int v30 = 0;

      while (v30 < 120) {
         double v31 = v22 + v16;
         double v33 = v24 + v18;
         double v35 = v26 + v20;
         v18 -= 0.05;

         v16 *= 0.99;
         v18 *= 0.99;
         v20 *= 0.99;
         double v37 = Math.sqrt(v31 * v31 + v35 * v35);
         if (v37 >= targetD) {

            double v39 = v28 < v37 ? (targetD - v28) / (v37 - v28) : 1.0;
            return v24 + (v33 - v24) * v39;
         }

         v22 = v31;
         v24 = v33;
         v26 = v35;
         v28 = v37;
         if (v18 < -3.0 && v37 < v37 + 0.01) {
            break;
         }

         v30++;
         
      }

      return Double.MIN_VALUE;
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         for (Entity v3 : EventItemUse.world.getEntities()) {
            if (v3 instanceof LivingEntity && !(v3 instanceof ClientPlayerEntity)) {
               UUID v4 = v3.getUuid();
               Vec3d v5 = v3.getEntityPos();
               Vec3d[] v6 = this.f309.computeIfAbsent(v4, k -> {
                  Vec3d[] result = new Vec3d[]{v5, null, null};

                  result[1] = v5;
                  result[2] = v5;
                  return result;
               });
               v6[2] = v6[1];
               v6[1] = v6[0];

               v6[0] = v5;
            }
         }

         if (this.onlyWhenUsing.getValue() && !this.m394()) {
            this.f310 = null;
         } else {
            if (this.f310 == null || !this.m396(this.f310)) {
               this.m395();
            }
         }
      }
   }

   public AimBot() {
      this.friendsSet = new BooleanSetting(this, "Attack friends", false);
      this.range = new SliderSetting(this, "Range", 30.0F, 5.0F, 80.0F, 1.0F);
      this.smoothH = new SliderSetting(this, "Horizontal smoothing", 0.15F, 0.01F, 1.0F, 0.01F);
      this.smoothV = new SliderSetting(this, "Vertical smoothing", 0.15F, 0.01F, 1.0F, 0.01F);
      this.predictMult = new SliderSetting(this, "Prediction strength", 1.0F, 0.0F, 2.0F, 0.05F);
      this.f309 = new HashMap<>();
   }

   private Vec3d m386(Vec3d from, Vec3d targetBase, Vec3d vel, float speed) {
      Vec3d v5 = targetBase;
      float result = this.predictMult.getValue();

      float v6 = result;

      for (int v7 = 0; v7 < 10; v7++) {
         AimBot.qg v8 = this.m387(from, v5, speed);
         if (v8 == null) {
            break;
         }

         double temp2 = (double)((float)v8.ticks * v6);

         Vec3d v9 = targetBase.add(vel.multiply(temp2));
         if (v9.squaredDistanceTo(v5) < 0.001) {
            break;
         }

         v5 = v9;
      }

      return v5;
   }

   @EventTarget
   public void onDisplay(EventReceivePacket event) {
      if (EventItemUse.player != null) {

         if (EventItemUse.world != null && this.f310 != null) {
            if (this.onlyWhenUsing.getValue() && !this.m394()) {
               return;
            }

            if (!this.m396(this.f310)) {
               this.f310 = null;
               return;
            }

            float v2 = this.m393();
            if (v2 <= 0.0F) {
               return;
            }

            Vec3d v3 = EventItemUse.player.getEyePos();
            Vec3d v4 = this.f310.getEntityPos();
            Vec3d v5 = v4.add(0.0, (double)this.f310.getHeight() * 0.2, 0.0);
            Vec3d v6 = this.m392(this.f310);
            Vec3d v7 = this.m386(v3, v5, v6, v2);
            v7 = this.m390(v3, v7, v2);
            float v8 = this.m391(v3, v7);
            AimBot.qg v9 = this.m387(v3, v7, v2);
            if (v9 == null) {
               return;
            }

            float v10 = EventItemUse.player.getYaw();
            float v11 = EventItemUse.player.getPitch();
            float v18 = MathHelper.wrapDegrees(v8 - v10);

            float v12 = v18;
            float v13 = v9.pitch - v11;
            Rotation v14 = new Rotation(
               Lp.applyGCD(v10 + v12 * this.smoothH.getValue(), v10), Lp.applyGCD(v11 + v13 * this.smoothV.getValue(), v11)
            );
            RotationMode.update(v14, 500.0F, 500.0F, 0, 20);
            return;
         }
      }
   }

   private float m391(Vec3d from, Vec3d To) {
      double result = -(To.x - from.x);

      return (float)Math.toDegrees(Math.atan2(result, To.z - from.z));
   }

   private boolean m396(LivingEntity entity) {
      if (entity instanceof ClientPlayerEntity) {
         return false;
      } else if (!entity.isAlive() || entity.isInvulnerable()) {
         return false;
      } else if (entity instanceof ArmorStandEntity) {
         return false;
      } else if (entity.squaredDistanceTo(EventItemUse.player) > (double)(this.range.getValue() * this.range.getValue())) {
         return false;
      } else {
         if (entity instanceof PlayerEntity v2) {
            if (!this.playersSet.getValue()) {
               return false;
            }

            if (v2.isCreative() || v2.isSpectator()) {
               return false;
            }

            if (!this.friendsSet.getValue() && Client.get().friendManager().isFriend(v2.getName().getString())) {
               return false;
            }
         } else {
            if (!(entity instanceof Monster) && !(entity instanceof SlimeEntity) && !(entity instanceof AnimalEntity)) {
               return false;
            }

            if (!this.mobsSet.getValue()) {

               return false;
            }
         }

         return true;
      }
   }

   @Override
   public void onDisable() {
      this.f310 = null;
      this.f309.clear();
      
   }

   private Vec3d m390(Vec3d from, Vec3d To, float speed) {
      AimBot.qg v4 = this.m387(from, To, speed);
      if (v4 == null) {

         return To;
      } else {
         int v5 = v4.ticks;
         double v6 = v5 > 0 ? (1.0 - Math.pow(0.99, (double)v5)) / 0.01 : 0.0;
         Vec3d v8 = EventItemUse.player.getVelocity();
         double v9 = v8.x * v6;
         double v11 = EventItemUse.player.isOnGround() ? 0.0 : v8.y * v6;

         double v13 = v8.z * v6;
         return To.subtract(v9, v11, v13);
      }
   }

   private float m393() {
      if (EventItemUse.player != null && EventItemUse.player.isUsingItem()) {
         Item v1 = EventItemUse.player.getActiveItem().getItem();
         int v2 = EventItemUse.player.getItemUseTime();
         if (v1 instanceof BowItem) {
            float result = (float)v2;

            result /= 20.0F;

            float v3 = result;
            v3 = (v3 * v3 + v3 * 2.0F) / 3.0F;
            v3 = Math.min(v3, 1.0F);
            return Math.max(v3, 0.2F) * 3.0F;
         } else if (v1 instanceof CrossbowItem) {
            return 3.15F;
         } else {
            return v1 instanceof TridentItem ? 2.5F : 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   private Vec3d m392(LivingEntity entity) {

      Vec3d[] v2 = this.f309.get(entity.getUuid());
      if (v2 == null) {
         return entity.getVelocity();
      } else {

         Vec3d result = v2[0];

         return result.subtract(v2[2]).multiply(0.5);
      }
   }

   private int m389(double ux, double uz, float speed, double elevRad, double targetD) {
      double result = Math.cos(elevRad);

      double v10 = result;
      double v12 = Math.sin(elevRad);
      double v14 = ux * v10 * (double)speed;
      double v28 = (double)speed;

      double v16 = v12 * v28;
      double v18 = uz * v10 * (double)speed;
      double v20 = 0.0;
      double v22 = 0.0;

      for (int v24 = 1; v24 <= 120; v24++) {
         v20 += v14;
         v22 += v18;
         v16 -= 0.05;
         v14 *= 0.99;
         v16 *= 0.99;
         v18 *= 0.99;
         if (Math.sqrt(v20 * v20 + v22 * v22) >= targetD) {
            return v24;
         }
      }

      return 40;
   }

   private void m395() {
      LivingEntity v1 = null;
      double v2 = Double.MAX_VALUE;
      Vec3d result = EventItemUse.player.getEyePos();

      Vec3d v4 = result;
      Vec3d v5 = EventItemUse.player.getRotationVec(1.0F).normalize();

      for (Entity v7 : EventItemUse.world.getEntities()) {
         if (v7 instanceof LivingEntity) {
            LivingEntity v8 = (LivingEntity)v7;
            if (this.m396(v8)) {
               Vec3d v9 = v8.getEntityPos().add(0.0, (double)v8.getHeight() * 0.2, 0.0);
               double v10 = Math.acos(MathHelper.clamp(v5.dotProduct(v9.subtract(v4).normalize()), -1.0, 1.0));

               if (v10 < v2) {
                  v2 = v10;
                  v1 = v8;
               }
            }
         }
      }

      this.f310 = v1;
   }

   private AimBot.qg m387(Vec3d from, Vec3d To, float speed) {
      double v4 = To.x - from.x;
      double v6 = To.y - from.y;
      double v8 = To.z - from.z;
      double v10 = Math.sqrt(v4 * v4 + v8 * v8);
      double v12 = v10 > 0.001 ? v4 / v10 : 0.0;
      double v14 = v10 > 0.001 ? v8 / v10 : 1.0;
      if (v10 < 0.3) {
         float v27 = v6 > 0.0 ? -89.0F : 89.0F;
         return new AimBot.qg(v27, 5);
      } else {
         double v16 = -1.5607963267948965;
         double v18 = 1.5607963267948965;

         if (this.m388(from.y, v12, v14, speed, Math.toRadians(75.0), v10) == Double.MIN_VALUE) {
            return null;
         } else {
            for (int v20 = 0; v20 < 40; v20++) {
               double v21 = (v16 + v18) * 0.5;
               double v23 = this.m388(from.y, v12, v14, speed, v21, v10);
               if (v23 == Double.MIN_VALUE) {
                  v16 = v21;
               } else if (v23 < To.y) {
                  v16 = v21;
               } else {
                  v18 = v21;
               }
            }

            double v28 = (v16 + v18) * 0.5;
            double v22 = this.m388(from.y, v12, v14, speed, v28, v10);
            if (v22 != Double.MIN_VALUE && !(Math.abs(v22 - To.y) > 2.0)) {
               float v24 = MathHelper.clamp((float)(-Math.toDegrees(v28)), -90.0F, 90.0F);
               int v25 = this.m389(v12, v14, speed, v28, v10);
               return new AimBot.qg(v24, v25);
            } else {
               return null;
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class qg {
      final float pitch;
      final int ticks;

      qg(float pitch, int ticks) {
         this.pitch = pitch;
         this.ticks = ticks;
      }

      
   }
}
