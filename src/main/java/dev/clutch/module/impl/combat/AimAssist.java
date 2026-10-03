package dev.clutch.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.misc.Lp;
import dev.clutch.utils.misc.Np;
import dev.clutch.utils.misc.Rp;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventPlayerInput;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Aim Assist",
   desc = "Automatically aims at enemies with human-like mouse movement",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class AimAssist extends Module {
   public SliderSetting neuroMaxMouse;
   public BooleanSetting onlyHelpToInput;
   public SliderSetting noiseStrength;
   private double f232;
   public ModeSetting mode = new ModeSetting(this, "Mode", "Normal", "Neuro");
   public static LivingEntity target;
   public SliderSetting speed;
   private double f231;
   private double f238;
   private int f236;
   private double f233;
   public SliderSetting speed2;
   private long f234;
   public SliderSetting speedRandomness;
   public SliderSetting neuroHumanity;
   public BooleanSetting friend;
   public BooleanSetting useNoise;
   private long f235;
   public BooleanSetting player = new BooleanSetting(this, "Attack players", true);
   private float f227;
   private double f229;
   public SliderSetting neuroReaction;
   public BooleanSetting DynamicSpeed;
   private double f230;
   private long f237;
   public SliderSetting attackSpeedBoost;
   public BooleanSetting mobs;
   private float f228;
   private double f239;
   public BooleanSetting golyPlayer = new BooleanSetting(this, "Attack unarmored players", true);
   public SliderSetting noiseSpeed;

   @EventTarget
   public void onEvent(EventTick eventUpdate) {
      label35: {
         if (target != null) {
            if (this.m250(target)) {
               break label35;
            }

            
         }

         this.m249();
      }

      if (AttackAura.get().typeRotation.is("TriggerBot") && AttackAura.get().isEnabled()) {
         target = AttackAura.target;
      }

      if (target == null || EventItemUse.player == null || EventItemUse.world == null) {
         target = null;
      }
   }

   public AimAssist() {
      this.mobs = new BooleanSetting(this, "Attack mobs", false);
      this.friend = new BooleanSetting(this, "Attack friends", false);
      this.speed = new SliderSetting(this, "Horizontal smoothness", 0.08F, 0.01F, 1.0F, 0.01F)
         .setVisible(() -> {

            return this.mode.is("Normal");
         });
      this.speed2 = new SliderSetting(this, "Vertical smoothness", 0.08F, 0.0F, 1.0F, 0.01F)
         .setVisible(() -> {
            Boolean result = this.mode.is("Normal");

            return result;
         });
      this.onlyHelpToInput = new BooleanSetting(
            this,
            "Smart stop (no jitter when locked on)",
            true
         )
         .setVisible(() -> {

            return this.mode.is("Normal");
         });
      this.DynamicSpeed = new BooleanSetting(this, "Smart speed (realism)", true)
         .setVisible(() -> {

            return this.mode.is("Normal");
         });
      this.attackSpeedBoost = new SliderSetting(
            this, "Aim correction on hit (multiplier)", 1.5F, 1.0F, 3.0F, 0.1F
         )
         .setVisible(() -> {

            boolean result;
            if (this.mode.is("Normal") && this.DynamicSpeed.getValue()) {
               result = true;
               
            } else {
               result = false;
            }

            return result;
         });
      this.speedRandomness = new SliderSetting(
            this, "Random speed variation", 0.02F, 0.0F, 0.1F, 0.01F
         )
         .setVisible(() -> this.mode.is("Normal") && this.DynamicSpeed.getValue());
      this.useNoise = new BooleanSetting(this, "Aim jitter (noise)", true).setVisible(() -> {
         return this.mode.is("Normal");
      });
      this.noiseStrength = new SliderSetting(this, "Jitter strength", 0.5F, 0.1F, 3.0F, 0.1F).setVisible(() -> {
         if (this.mode.is("Normal")) {
            boolean result = this.useNoise.getValue();

            if (result) {
               return true;
            }
         }

         return false;
      });
      this.noiseSpeed = new SliderSetting(this, "Jitter speed", 0.3F, 0.1F, 1.0F, 0.05F)
         .setVisible(() -> {
            boolean result;
            if (this.mode.is("Normal") && this.useNoise.getValue()) {
               result = true;

               
            } else {
               result = false;
            }

            return result;
         });
      this.neuroHumanity = new SliderSetting(this, "Neuro humanization", 0.65F, 0.0F, 1.0F, 0.05F)
         .setVisible(() -> {
            Boolean result = this.mode.is("Neuro");

            return result;
         });
      this.neuroReaction = new SliderSetting(this, "Neuro reaction", 120.0F, 20.0F, 300.0F, 10.0F)
         .setVisible(() -> {

            return this.mode.is("Neuro");
         });
      this.neuroMaxMouse = new SliderSetting(this, "Neuro mouse speed", 8.0F, 1.0F, 24.0F, 0.5F)
         .setVisible(() -> {

            return this.mode.is("Neuro");
         });
      this.f227 = 0.0F;
      this.f228 = 0.0F;
      this.f229 = 0.0;
      this.f230 = 0.0;
      this.f231 = 0.0;
      this.f232 = 0.5;
      this.f233 = 0.0;
      this.f234 = 0L;
      this.f235 = 0L;
      this.f236 = -1;
      this.f237 = 0L;
      this.f238 = 1.0;
      this.f239 = 0.0;
   }

   @EventTarget
   public void onLook(EventPlayerInput event) {
      if (!this.mode.is("Neuro") || target == null || EventItemUse.player == null || EventItemUse.world == null) {
         this.m248();
      } else if (!this.m250(target)) {
         target = null;
         this.m248();
      } else if (this.onlyHelpToInput.getValue() && Np.rayTraceEntity(EventItemUse.player.getYaw(), EventItemUse.player.getPitch(), 3.0, target)) {
         this.f229 *= 0.55;
         this.f230 *= 0.55;
      } else {
         long v2 = System.currentTimeMillis();
         if (target.getId() != this.f236) {
            this.f236 = target.getId();
            this.f235 = v2
               + this.neuroReaction.getValue().longValue()
               + ThreadLocalRandom.current().nextLong(-5800952339338189044L + 5800952339338189064L, -2950404462317344781L + 2950404462317344871L);
            this.f234 = 0L;
            this.f237 = v2;

            this.f238 = ThreadLocalRandom.current().nextBoolean() ? 1.0 : -1.0;
            this.f239 = ThreadLocalRandom.current().nextDouble(0.55, 1.35);
            this.f229 *= 0.25;
            this.f230 *= 0.25;
         }

         this.m247(target, v2);
         if (v2 >= this.f235) {
            Vec3d v4 = target.getEntityPos()
               .add(this.f231, (double)target.getHeight() * this.f232, this.f233)
               .subtract(EventItemUse.player.getEyePos());
            float v5 = (float)Math.toDegrees(Math.atan2(-v4.x, v4.z));
            float v6 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(v4.y, Math.hypot(v4.x, v4.z))), -90.0, 90.0);
            double v7 = (double)MathHelper.wrapDegrees(v5 - EventItemUse.player.getYaw());
            double v9 = (double)(v6 - EventItemUse.player.getPitch());
            double v11 = Math.hypot(v7, v9);
            if (v11 < 0.08) {
               this.f229 *= 0.62;
               this.f230 *= 0.62;
            } else {
               double v13 = (double)this.neuroHumanity.getValue().floatValue();
               double v15 = Math.max(1.0E-4, (double)Lp.getGCDValue());
               double v17 = v7 / v15;
               double v19 = v9 / v15;
               double v21 = MathHelper.clamp(v11 / 35.0, 0.18, 1.0);
               v21 = v21 * v21 * (3.0 - 2.0 * v21);
               double v23 = MathHelper.clamp(v11 / 8.0, 0.22, 1.0);
               double v25 = (0.07 + 0.21 * v21) * v23 * (1.0 - v13 * 0.28);
               double v27 = (double)this.neuroMaxMouse.getValue().floatValue() * (0.45 + v21 * 0.75);
               if (EventItemUse.player.handSwingProgress > 0.0F) {
                  v25 *= (double)this.attackSpeedBoost.getValue().floatValue();
                  v27 *= 1.25;
               }

               double v29 = (double)v2 / 1000.0;
               double v31 = this.useNoise.getValue() ? (double)this.noiseStrength.getValue().floatValue() * 0.035 * v13 : 0.0;
               double v33 = (Math.sin(v29 * 7.1) + Math.cos(v29 * 3.7)) * v31;

               double v35 = (Math.cos(v29 * 6.4) - Math.sin(v29 * 2.9)) * v31;
               double v37 = MathHelper.clamp(v11 / 90.0, 0.0, 1.0) * v13;
               v17 += Math.signum(v7) * v37 * 0.65;
               v19 += Math.signum(v9) * v37 * 0.35;
               double v39 = MathHelper.clamp((double)(v2 - this.f237) / 520.0, 0.0, 1.0);
               double v41 = Math.sin(v39 * Math.PI);
               double v43 = v41 * this.f239 * v13 * MathHelper.clamp(v11 / 22.0, 0.0, 1.0);
               if (v11 > 0.001) {
                  v17 += -v9 / v11 * v43 * this.f238;
                  v19 += v7 / v11 * v43 * 0.42 * this.f238;
               }

               double v45 = 0.24 + v21 * 0.3 + Math.sin((double)(v2 - this.f237) / 95.0) * 0.035 * v13;
               this.f229 = this.f229 + (v17 * v25 - this.f229) * v45;
               this.f230 = this.f230 + (v19 * v25 - this.f230) * v45 * 0.88;
               this.f229 = this.f229
                  + ThreadLocalRandom.current().nextDouble((double)(-this.speedRandomness.getValue()), (double)this.speedRandomness.getValue().floatValue())
                     * v13;
               this.f230 = this.f230
                  + ThreadLocalRandom.current().nextDouble((double)(-this.speedRandomness.getValue()), (double)this.speedRandomness.getValue().floatValue())
                     * v13;
               double v47 = MathHelper.clamp(this.f229 + v33, -v27, v27);
               double v49 = MathHelper.clamp(this.f230 + v35, -v27, v27);
               event.setYaw(event.getYaw() + v47);
               event.setPitch(event.getPitch() + v49);
            }
         }
      }
   }

   private void m248() {
      this.f229 = 0.0;
      this.f230 = 0.0;
      this.f236 = -1;
      this.f234 = 0L;
      this.f235 = 0L;
      this.f237 = 0L;

      this.f239 = 0.0;
   }

   @EventTarget
   public void onEvent(EventReceivePacket eventUpdate) {
      if (!this.mode.is("Neuro")) {
         if (target != null && EventItemUse.player != null && EventItemUse.world != null) {

            if (!this.onlyHelpToInput.getValue() || !Np.rayTraceEntity(EventItemUse.player.getYaw(), EventItemUse.player.getPitch(), 3.0, target)) {
               Vec3d v2 = Rp.getBestVector3dOnEntityBox(target.getBoundingBox(), false).subtract(EventItemUse.player.getEyePos()).normalize();
               if (this.useNoise.getValue()) {

                  float v3 = this.noiseStrength.getValue();
                  float v4 = this.noiseSpeed.getValue();
                  this.f227 = this.f227 + (float)ThreadLocalRandom.current().nextDouble((double)(-v4), (double)v4);
                  this.f228 = this.f228 + (float)ThreadLocalRandom.current().nextDouble((double)(-v4), (double)v4);
                  this.f227 = MathHelper.clamp(this.f227, -v3, v3);
                  this.f228 = MathHelper.clamp(this.f228, -v3, v3);
               } else {
                  this.f227 = 0.0F;
                  this.f228 = 0.0F;
               }

               float v15 = this.speed.getValue();
               float v17 = this.speed2.getValue();
               if (this.DynamicSpeed.getValue()) {
                  float v5 = (float)ThreadLocalRandom.current()
                     .nextDouble((double)(-this.speedRandomness.getValue()), (double)this.speedRandomness.getValue().floatValue());
                  v15 += v5;
                  v17 += v5;
                  if (EventItemUse.player.handSwingProgress > 0.0F) {
                     v15 *= this.attackSpeedBoost.getValue();
                     v17 *= this.attackSpeedBoost.getValue();
                  }

                  v15 = MathHelper.clamp(v15, 0.01F, 1.5F);
                  v17 = MathHelper.clamp(v17, 0.0F, 1.5F);
               }

               float v19 = (float)Math.toDegrees(Math.atan2(-v2.x, v2.z)) + this.f227;
               float v6 = EventItemUse.player.getYaw();
               float v7 = MathHelper.wrapDegrees(v19 - v6);
               float v8 = v6 + v7 * v15;
               EventItemUse.player.setYaw(Lp.applyGCD(v8, v6));
               float v9 = (float)MathHelper.clamp(
                     -Math.toDegrees(Math.atan2(v2.y, Math.hypot(v2.x, v2.z))), -90.0, 90.0
                  )
                  + this.f228;
               float v10 = EventItemUse.player.getPitch();
               float v11 = MathHelper.wrapDegrees(v9 - v10);
               float v12 = v10 + v11 * v17;
               EventItemUse.player.setPitch(Lp.applyGCD(v12, v10));
            }
         }
      }
   }

   private void m247(LivingEntity entity, long now) {
      if (now >= this.f234) {
         double v4 = (double)this.neuroHumanity.getValue().floatValue();
         double v6 = (double)entity.getWidth() * 0.5;
         this.f231 = ThreadLocalRandom.current().nextDouble(-v6, v6) * 0.55 * v4;
         this.f232 = ThreadLocalRandom.current().nextDouble(0.38, 0.82);

         double v11 = ThreadLocalRandom.current().nextDouble(-v6, v6);

         this.f233 = v11 * 0.55 * v4;
         this.f234 = now + ThreadLocalRandom.current().nextLong(-2063435339196867069L + 2063435339196867209L, -7764516939945135394L + 7764516939945135754L);
      }
   }

   private void m249() {
      LivingEntity v1 = null;
      double v2 = Double.MAX_VALUE;

      Vec3d v4 = EventItemUse.player.getEyePos();
      Vec3d v5 = EventItemUse.player.getRotationVec(1.0F).normalize();

      for (Object v16 : EventItemUse.world.getEntities()) {

         Entity v7 = (Entity)v16;
         boolean v17 = v7 instanceof LivingEntity;

         if (v17) {
            LivingEntity v8 = (LivingEntity)v7;
            if (this.m250(v8)) {
               Vec3d v9 = v8.getEntityPos().add(0.0, (double)v8.getHeight() * 0.5, 0.0);
               Vec3d v10 = v9.subtract(v4).normalize();
               double v11 = Math.acos(MathHelper.clamp(v5.dotProduct(v10), -1.0, 1.0));
               if (v11 < v2) {
                  v2 = v11;
                  v1 = v8;
               }
            }
         }
      }

      target = v1;
   }

   private boolean m250(LivingEntity entity) {
      if (entity instanceof ClientPlayerEntity) {
         return false;
      } else if (EventItemUse.player.distanceTo(entity) > 6.0F) {
         return false;
      } else if (!EventItemUse.player.canSee(entity)) {
         return false;
      } else {
         if (entity instanceof PlayerEntity) {

            PlayerEntity v2 = (PlayerEntity)entity;
            if (Client.get().friendManager().isFriend(v2.getName().getString()) && !this.friend.getValue()) {
               return false;
            }
         }

         if (entity instanceof PlayerEntity && !this.player.getValue()) {
            return false;
         } else if (entity instanceof PlayerEntity && entity.getArmorVisibility() <= 0.0F && !this.golyPlayer.getValue()) {
            return false;
         } else if (entity instanceof PlayerEntity && ((PlayerEntity)entity).isCreative()) {
            return false;
         } else if ((entity instanceof Monster || entity instanceof SlimeEntity || entity instanceof VillagerEntity || entity instanceof AnimalEntity)
            && !this.mobs.getValue()) {
            return false;
         } else {
            if (!entity.isInvulnerable() && entity.isAlive()) {
               boolean v6 = entity instanceof ArmorStandEntity;

               if (!v6) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   
}
