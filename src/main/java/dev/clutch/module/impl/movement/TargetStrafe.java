package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventPlayerLook;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.impl.combat.AntiBot;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "TargetStrafe",
   desc = "Advanced target strafe with input and motion modes",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class TargetStrafe extends Module {
   public ModeSetting mode = new ModeSetting(this, "Mode", "Input", "Motion");
   public ModeSetting style = new ModeSetting(this, "Style", "Circle", "Behind", "Corner", "Timed Orbit");
   public SliderSetting strafeDistance = new SliderSetting(this, "Distance", 2.5F, 0.5F, 6.0F, 0.1F);
   public SliderSetting targetRange = new SliderSetting(this, "Target Range", 12.0F, 6.0F, 30.0F, 1.0F);
   public SliderSetting strafeSpeed = new SliderSetting(this, "Speed", 0.5F, 0.1F, 2.0F, 0.05F);
   public BooleanSetting reverse = new BooleanSetting(this, "Reverse", false);
   public BooleanSetting timerReverse = new BooleanSetting(this, "Timer Reverse", false);
   public SliderSetting switchInterval = new SliderSetting(this, "Switch Interval", 3.0F, 0.5F, 10.0F, 0.5F);
   public BooleanSetting autoJump = new BooleanSetting(this, "Auto Jump", true);
   public BooleanSetting onlyWhenMoving = new BooleanSetting(this, "Only When Moving", false);
   public BooleanSetting onlyInCombat = new BooleanSetting(this, "Only In Combat", true);
   public BooleanSetting behindSway = new BooleanSetting(this, "Behind Sway", true);
   public BooleanSetting sprint = new BooleanSetting(this, "Sprint", true);
   public BooleanSetting faceTarget = new BooleanSetting(this, "Face Target", false);
   public SliderSetting turnSpeed = new SliderSetting(this, "Turn speed", 0.4F, 0.1F, 1.0F, 0.05F)
      .setVisible(() -> this.faceTarget.getValue());

   public static LivingEntity currentTarget = null;
   private int cornerIndex;

   public TargetStrafe() {
      this.cornerIndex = 0;
   }

   private int getDirection() {
      int dir = this.reverse.getValue() ? -1 : 1;
      if (this.timerReverse.getValue()) {
         long interval = (long)(this.switchInterval.getValue().floatValue() * 1000.0F);
         if (interval <= 0L) {
            interval = 3000L;
         }
         if ((System.currentTimeMillis() / interval % 2L) == 0L) {
            dir = -dir;
         }
      }
      return dir;
   }

   private boolean isMovementKeyPressed() {
      if (EventItemUse.options == null) {
         return false;
      }
      return EventItemUse.options.forwardKey.isPressed()
         || EventItemUse.options.backKey.isPressed()
         || EventItemUse.options.leftKey.isPressed()
         || EventItemUse.options.rightKey.isPressed();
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
      if (EventItemUse.player.distanceTo(entity) > this.targetRange.getValue()) {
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
      if (AttackAura.target != null && this.isValidTarget(AttackAura.target)) {
         return AttackAura.target;
      }
      if (this.onlyInCombat.getValue()) {
         return null;
      }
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

   private Vec3d[] getCorners(Vec3d targetPos, Vec3d playerPos, double dist) {
      return new Vec3d[]{
         new Vec3d(targetPos.x - dist, playerPos.y, targetPos.z - dist),
         new Vec3d(targetPos.x - dist, playerPos.y, targetPos.z + dist),
         new Vec3d(targetPos.x + dist, playerPos.y, targetPos.z + dist),
         new Vec3d(targetPos.x + dist, playerPos.y, targetPos.z - dist)
      };
   }

   private Vec3d computeDestination(LivingEntity target, Vec3d playerPos, Vec3d targetPos, double radius, int dir, double speed) {
      if (this.style.is("Behind")) {
         float targetYaw = target.getYaw();
         double destX;
         double destZ;
         if (this.behindSway.getValue()) {
            double sway = Math.cos((double)System.currentTimeMillis() / 500.0) * radius * (double)dir;
            destX = targetPos.x - Math.sin(Math.toRadians((double)targetYaw)) * radius + Math.cos(Math.toRadians((double)targetYaw)) * sway;
            destZ = targetPos.z + Math.cos(Math.toRadians((double)targetYaw)) * radius + Math.sin(Math.toRadians((double)targetYaw)) * sway;
         } else {
            destX = targetPos.x - Math.sin(Math.toRadians((double)targetYaw)) * radius * (double)dir;
            destZ = targetPos.z + Math.cos(Math.toRadians((double)targetYaw)) * radius * (double)dir;
         }
         return new Vec3d(destX, playerPos.y, destZ);
      } else if (this.style.is("Corner")) {
         Vec3d[] corners = this.getCorners(targetPos, playerPos, radius);
         if (playerPos.distanceTo(corners[this.cornerIndex]) < 0.5) {
            this.cornerIndex = (this.cornerIndex + dir + corners.length) % corners.length;
         }
         return corners[this.cornerIndex];
      } else if (this.style.is("Timed Orbit")) {
         double period = 3600.0;
         double cycle = (double)(System.currentTimeMillis() % 3600L) / period * 2.0 * Math.PI;
         double angle = dir > 0 ? cycle : 2.0 * Math.PI - cycle;
         double destX = targetPos.x + Math.cos(angle) * radius;
         double destZ = targetPos.z + Math.sin(angle) * radius;
         return new Vec3d(destX, playerPos.y, destZ);
      } else {
         // Circle (Polar orbit with radial convergence)
         double angle = Math.atan2(playerPos.z - targetPos.z, playerPos.x - targetPos.x);
         angle += (double)dir * (speed / Math.max(playerPos.distanceTo(targetPos), radius));
         double destX = targetPos.x + radius * Math.cos(angle);
         double destZ = targetPos.z + radius * Math.sin(angle);
         return new Vec3d(destX, playerPos.y, destZ);
      }
   }

   @EventTarget
   public void onInput(EventPlayerLook event) {
      if (!this.mode.is("Input")) {
         return;
      }
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.currentScreen != null) {
         currentTarget = null;
         return;
      }
      LivingEntity target = this.resolveTarget();
      currentTarget = target;
      if (target == null) {
         return;
      }
      if (this.onlyWhenMoving.getValue() && !this.isMovementKeyPressed()) {
         return;
      }

      Vec3d playerPos = EventItemUse.player.getEntityPos();
      Vec3d targetPos = target.getEntityPos();
      double radius = this.strafeDistance.getValue().doubleValue();
      int dir = this.getDirection();
      double speed = this.strafeSpeed.getValue().doubleValue();

      Vec3d dest = this.computeDestination(target, playerPos, targetPos, radius, dir, speed);
      Vec3d dirVec = dest.subtract(playerPos).normalize();
      float targetAngle = (float)Math.toDegrees(Math.atan2(dirVec.z, dirVec.x)) - 90.0F;
      float diff = MathHelper.wrapDegrees(targetAngle - EventItemUse.player.getYaw());

      float fwd;
      float str;

      if (diff >= -22.5F && diff < 22.5F) {
         fwd = 1.0F;
         str = 0.0F;
      } else if (diff >= 22.5F && diff < 67.5F) {
         fwd = 1.0F;
         str = -1.0F;
      } else if (diff >= 67.5F && diff < 112.5F) {
         fwd = 0.0F;
         str = -1.0F;
      } else if (diff >= 112.5F && diff < 157.5F) {
         fwd = -1.0F;
         str = -1.0F;
      } else if (diff >= -67.5F && diff < -22.5F) {
         fwd = 1.0F;
         str = 1.0F;
      } else if (diff >= -112.5F && diff < -67.5F) {
         fwd = 0.0F;
         str = 1.0F;
      } else if (diff >= -157.5F && diff < -112.5F) {
         fwd = -1.0F;
         str = 1.0F;
      } else {
         fwd = -1.0F;
         str = 0.0F;
      }

      event.setForward(fwd);
      event.setStrafe(str);

      if (this.autoJump.getValue() && EventItemUse.player.isOnGround()) {
         event.setJump(true);
      }
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.currentScreen != null) {
         currentTarget = null;
         return;
      }
      LivingEntity target = this.resolveTarget();
      currentTarget = target;
      if (target == null) {
         return;
      }

      if (this.mode.is("Motion")) {
         if (this.onlyWhenMoving.getValue() && !this.isMovementKeyPressed()) {
            return;
         }

         if (this.autoJump.getValue() && EventItemUse.player.isOnGround()) {
            EventItemUse.player.jump();
         }

         Vec3d playerPos = EventItemUse.player.getEntityPos();
         Vec3d targetPos = target.getEntityPos();
         double radius = this.strafeDistance.getValue().doubleValue();
         int dir = this.getDirection();
         // Legit cap: vanilla sprint is ~0.28 blocks/tick. Direct setVelocity
         // above that can never match Grim's simulation - use Input mode
         // (vanilla physics) for anything faster.
         double speed = Math.min(this.strafeSpeed.getValue().doubleValue(), 0.28D);

         Vec3d dest = this.computeDestination(target, playerPos, targetPos, radius, dir, speed);
         Vec3d dirVec = dest.subtract(playerPos).normalize();
         float moveYaw = (float)Math.toDegrees(Math.atan2(dirVec.z, dirVec.x)) - 90.0F;

         double vx = -Math.sin(Math.toRadians((double)moveYaw)) * speed;
         double vz = Math.cos(Math.toRadians((double)moveYaw)) * speed;
         EventItemUse.player.setVelocity(vx, EventItemUse.player.getVelocity().y, vz);
      }

      // Face the target through the shared rotation engine (the same path
      // KillAura-style rotations use): capped per-tick turns quantized to
      // real sensitivity steps, arbitrated by priority. Priority 1 sits below
      // combat aim, so the aura takes over while attacking and the strafe
      // resumes after - no fighting, no snaps, no pixel steps.
      if (this.faceTarget.getValue()) {
         double dx = target.getX() - EventItemUse.player.getX();
         double dz = target.getZ() - EventItemUse.player.getZ();
         if (dx * dx + dz * dz > 1.0E-6D) {
            float targetYaw = (float)Math.toDegrees(Math.atan2(-dx, dz));
            float speed = 10.0F + this.turnSpeed.getValue() * 50.0F;
            RotationMode.update(
               new Rotation(targetYaw, EventItemUse.player.getPitch()),
               speed, speed, speed, speed, 2, 1, false);
         }
      }

      // Only sprint when actually moving forward like vanilla would. Forcing
      // sprint while strafing sideways is a permanent Simulation mismatch.
      if (this.sprint.getValue() && EventItemUse.player.isOnGround() && EventItemUse.options.forwardKey.isPressed()) {
         EventItemUse.player.setSprinting(true);
      }
   }

   @Override
   public void onDisable() {
      this.cornerIndex = 0;
      currentTarget = null;
      super.onDisable();
   }
}
