package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.combat.AntiBot;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "TargetStrafe",
   desc = "Orbits around the nearest combat target",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class TargetStrafe extends Module {
   public ModeSetting mode = new ModeSetting(this, "Mode", "Circle", "Face", "Corner");
   public SliderSetting strafeDistance = new SliderSetting(this, "Strafe Distance", 3.0F, 0.0F, 6.0F, 0.1F);
   public SliderSetting strafeSpeed = new SliderSetting(this, "Strafe Speed", 0.5F, 0.0F, 2.0F, 0.1F);
   public BooleanSetting reverse = new BooleanSetting(this, "Reverse", false);
   public BooleanSetting timerReverse = new BooleanSetting(this, "Timer Reverse", false);
   public BooleanSetting sprint = new BooleanSetting(this, "Sprint", true);
   public BooleanSetting onlyInCombat = new BooleanSetting(this, "Only In Combat", false);
   public BooleanSetting behindTarget = new BooleanSetting(this, "Behind Target", false);
   public BooleanSetting faceTarget = new BooleanSetting(this, "Face Target", true);

   private int cornerIndex;
   private boolean flipped;
   private long lastFlip;

   public TargetStrafe() {
      this.cornerIndex = 0;
      this.flipped = false;
      this.lastFlip = System.currentTimeMillis();
   }

   private int getDirection() {
      int dir = this.reverse.getValue() ? -1 : 1;
      if (this.timerReverse.getValue() && System.currentTimeMillis() - this.lastFlip >= 3000L) {
         this.flipped = !this.flipped;
         this.lastFlip = System.currentTimeMillis();
      }
      return this.flipped ? -dir : dir;
   }

   private boolean isValidTarget(LivingEntity entity) {
      if (entity == null || !entity.isAlive() || entity.isRemoved()) {
         return false;
      }
      if (entity instanceof ClientPlayerEntity) {
         return false;
      }
      if (entity instanceof ArmorStandEntity) {
         return false;
      }
      if (EventItemUse.player.distanceTo(entity) > 6.0F) {
         return false;
      }
      if (entity instanceof PlayerEntity player) {
         if (AntiBot.getInstance() != null && AntiBot.getInstance().isBot(player)) {
            return false;
         }
         if (Client.get().friendManager().isFriend(player.getName().getString())) {
            return false;
         }
         if (player.isCreative()) {
            return false;
         }
      }
      return true;
   }

   private LivingEntity resolveTarget() {
      LivingEntity nearest = null;
      double best = Double.MAX_VALUE;
      for (Entity entity : EventItemUse.world.getEntities()) {
         if (entity instanceof LivingEntity living && entity != EventItemUse.player && this.isValidTarget(living)) {
            double dist = EventItemUse.player.distanceTo(entity);
            if (dist < best) {
               best = dist;
               nearest = living;
            }
         }
      }
      return nearest;
   }

   private void steerInput(double destX, double destZ) {
      double dx = destX - EventItemUse.player.getX();
      double dz = destZ - EventItemUse.player.getZ();
      float destYaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
      float diff = MathHelper.wrapDegrees(destYaw - EventItemUse.player.getYaw());
      EventItemUse.options.forwardKey.setPressed(diff >= -67.5F && diff <= 67.5F);
      EventItemUse.options.backKey.setPressed(diff <= -112.5F || diff >= 112.5F);
      EventItemUse.options.leftKey.setPressed(diff >= 22.5F && diff <= 157.5F);
      EventItemUse.options.rightKey.setPressed(diff <= -22.5F && diff >= -157.5F);
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null) {
         return;
      }
      if (EventItemUse.currentScreen != null) {
         return;
      }
      LivingEntity target = this.resolveTarget();
      if (target == null || !target.isAlive() || target.isRemoved()) {
         return;
      }
      if (EventItemUse.player.distanceTo(target) > 6.0F) {
         return;
      }
      if (this.onlyInCombat.getValue() && (AttackAura.target == null || !AttackAura.target.isAlive())) {
         return;
      }

      double tx = target.getX();
      double tz = target.getZ();
      if (this.behindTarget.getValue()) {
         double rad = Math.toRadians(target.getYaw());
         tx = tx + Math.sin(rad) * this.strafeDistance.getValue().doubleValue();
         tz = tz - Math.cos(rad) * this.strafeDistance.getValue().doubleValue();
      }

      double px = EventItemUse.player.getX();
      double pz = EventItemUse.player.getZ();
      double speed = this.strafeSpeed.getValue().doubleValue();
      int dir = this.getDirection();
      double vx;
      double vz;
      double destX;
      double destZ;

      if (this.mode.is("Corner")) {
         double d = this.strafeDistance.getValue().doubleValue();
         double[][] corners = {{d, d}, {d, -d}, {-d, -d}, {-d, d}};
         this.cornerIndex = this.cornerIndex % corners.length;
         destX = tx + corners[this.cornerIndex][0];
         destZ = tz + corners[this.cornerIndex][1];
         double cdx = destX - px;
         double cdz = destZ - pz;
         double distSq = cdx * cdx + cdz * cdz;
         if (distSq <= 0.25) {
            this.cornerIndex = (this.cornerIndex + 1) % corners.length;
            destX = tx + corners[this.cornerIndex][0];
            destZ = tz + corners[this.cornerIndex][1];
            cdx = destX - px;
            cdz = destZ - pz;
         }
         double len = Math.sqrt(cdx * cdx + cdz * cdz);
         if (len < 1.0E-4) {
            return;
         }
         vx = cdx / len * speed;
         vz = cdz / len * speed;
      } else {
         double dx = px - tx;
         double dz = pz - tz;
         double dist = Math.sqrt(dx * dx + dz * dz);
         if (dist < 1.0E-4) {
            return;
         }
         double nx = dx / dist;
         double nz = dz / dist;
         vx = -nz * dir * speed;
         vz = nx * dir * speed;
         double radial = dist - this.strafeDistance.getValue().doubleValue();
         double correction = MathHelper.clamp(radial * 0.5, -speed, speed);
         vx += nx * correction;
         vz += nz * correction;
         if (this.mode.is("Face")) {
            destX = tx + nx * this.strafeDistance.getValue().doubleValue();
            destZ = tz + nz * this.strafeDistance.getValue().doubleValue();
         } else {
            destX = px + vx;
            destZ = pz + vz;
         }
      }

      EventItemUse.player.setVelocity(vx, EventItemUse.player.getVelocity().y, vz);

      if (this.faceTarget.getValue()) {
         this.steerInput(destX, destZ);
      }
      if (this.sprint.getValue() && EventItemUse.player.isOnGround()) {
         EventItemUse.player.setSprinting(true);
      }
   }

   @Override
   public void onDisable() {
      this.cornerIndex = 0;
      this.flipped = false;
      this.lastFlip = System.currentTimeMillis();
      super.onDisable();
   }
}
