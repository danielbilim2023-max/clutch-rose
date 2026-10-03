package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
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
import dev.clutch.utils.misc.Kp;
import dev.clutch.utils.misc.Pp;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.impl.movement.Sprint;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "TriggerBot",
   desc = "Automatically attacks the target you are aiming at",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class TriggerBot extends Module {
   public BooleanSetting player;
   public BooleanSetting smartCrit;
   public BooleanSetting hitOfBlock;
   public static LivingEntity targets = null;
   public BooleanSetting golyPlayer;
   public ModeSetting typeSprint;
   public BooleanSetting friend;
   public SliderSetting preRange;
   public SliderSetting attackRange = new SliderSetting(this, "Attack range", 3.0F, 2.5F, 5.0F, 0.1F);
   public BooleanSetting mobs;
   public BooleanSetting nohitead;

   public TriggerBot() {
      this.preRange = new SliderSetting(this, "Detection range", 1.0F, 0.0F, 3.0F, 0.1F);
      this.player = new BooleanSetting(this, "Attack players", true);
      this.golyPlayer = new BooleanSetting(this, "Attack unarmored players", true);
      this.mobs = new BooleanSetting(this, "Attack mobs", false);
      this.friend = new BooleanSetting(this, "Attack friends", false);
      this.typeSprint = new ModeSetting(this, "Sprint mode", "Packet", "Silent", "Legit");
      this.smartCrit = new BooleanSetting(this, "Smart crits", false);
      this.hitOfBlock = new BooleanSetting(this, "Hit through blocks", false);
      this.nohitead = new BooleanSetting(this, "Do not hit while eating", false);
   }

   @EventTarget
   public void onUpdate(EventTick eventUpdate) {
      if (EventItemUse.player != null) {
         if (EventItemUse.world != null) {
            if (this.nohitead.getValue()) {

               boolean v6 = EventItemUse.player.isUsingItem();

               if (v6) {
                  return;
               }
            }

            LivingEntity v2 = this.resolveTarget();
            if (v2 == null) {
               return;
            }

            if (!this.isValidTarget(v2)) {
               return;
            }

            targets = v2;
            this.attackEntity(v2);
            return;
         }

         
      }
   }

   public float[] getRanges() {
      float[] result = new float[2];

      result[0] = this.attackRange.getValue();
      result[1] = this.preRange.getValue();
      return result;
   }

   private boolean isValidTarget(LivingEntity target) {
      if (target instanceof PlayerEntity v2) {
         if (!this.player.getValue()) {
            return false;
         }

         Client result = Client.get();

         if (result.friendManager().isFriend(v2.getName().getString()) && !this.friend.getValue()) {
            return false;
         }

         if (v2.getArmorVisibility() <= 0.0F && !this.golyPlayer.getValue()) {
            return false;
         }

         if (v2.isCreative()) {
            return false;
         }
      }

      return !(target instanceof MobEntity) || this.mobs.getValue();
   }

   public void attackEntity(LivingEntity target) {
      if (!(Kp.getStrictDistance(target) >= (double)this.attackRange.getValue().floatValue())) {
         float[] result = new float[]{this.attackRange.getValue(), this.preRange.getValue(), 0.0F};

         result[2] = this.attackRange.getValue() + this.preRange.getValue();
         float[] v2 = result;
         Pp.antiMissesHittingUpdate(target, false, true, false);
         boolean v3 = Pp.shouldAttack(target, true, true, true, 0L, v2);
         if (v3) {
            Runnable[] v4 = Pp.hitShieldBreakTaskForUse(target, true);
            Runnable[] v5 = Pp.resetShieldSilentTaskForUse(true);
            Runnable[] v6 = Pp.skipSilentSprintingTaskForUse(this.typeSprint.is("Packet") || this.typeSprint.is("Silent"));
            Runnable v7 = () -> {
               v6[0].run();

               v5[0].run();
               v4[0].run();
               
            };
            Runnable v8 = () -> {

               v4[1].run();
               v5[1].run();

               v6[1].run();
            };
            Pp.useEntity(target, v7, v8, Hand.MAIN_HAND, false);
         }
      }
   }

   private LivingEntity resolveTarget() {
      if (!this.hitOfBlock.getValue()) {
         if (EventItemUse.crosshairTarget instanceof EntityHitResult result) {

            EntityHitResult v20 = result;
            return v20.getEntity() instanceof LivingEntity v22 ? v22 : null;
         } else {
            return null;
         }
      } else {
         Vec3d v1 = EventItemUse.player.getEyePos();
         Vec3d v2 = EventItemUse.player.getRotationVec(1.0F).normalize();
         LivingEntity v3 = null;
         double v4 = Double.MAX_VALUE;
         double v6 = Math.toRadians(10.0);

         for (Entity v9 : EventItemUse.world.getEntities()) {
            if (v9 instanceof LivingEntity) {
               LivingEntity v10 = (LivingEntity)v9;
               if (!(v9 instanceof ClientPlayerEntity) && v9.isAlive()) {
                  double v11 = (double)EventItemUse.player.distanceTo(v9);
                  if (!(v11 > (double)this.attackRange.getValue().floatValue())) {
                     Vec3d v13 = v9.getEyePos().subtract(v1).normalize();
                     double v14 = MathHelper.clamp(v2.dotProduct(v13), -1.0, 1.0);
                     double v16 = Math.acos(v14);
                     if (v16 <= v6 && v16 < v4) {
                        v4 = v16;
                        v3 = v10;
                     }
                  }
               }
            }
         }

         return v3;
      }
   }

   
}
