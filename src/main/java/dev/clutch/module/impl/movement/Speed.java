package dev.clutch.module.impl.movement;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.media.Jr;
import dev.clutch.utils.media.Kr;
import dev.clutch.utils.media.Or;
import dev.clutch.event.impl.EventMove;
import dev.clutch.event.impl.EventPlayerLook;
import dev.clutch.event.impl.EventStep;

import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Speed",
   desc = "Increases player speed",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class Speed extends Module {
   public ModeSetting type = new ModeSetting(this, "Mode", "Vanilla", "Meta");
   private int groundTicks;
   public SliderSetting speed = new SliderSetting(this, "Speed", 1.0F, 0.3F, 2.0F, 0.1F).setVisible(() -> {

      return this.type.is("Vanilla");
   });
   private int ticks = 0;
   public StopWatch timerUtil;
   public float tick;

   private boolean canUseRW() {
      return EventItemUse.player != null
         && EventItemUse.world != null
         && EventItemUse.player.networkHandler != null
         && Kr.isMoving()
         && !EventItemUse.player.hasVehicle()
         && !EventItemUse.player.getAbilities().flying;
   }

   @Override
   public void onDisable() {
      RenderTickCounter v2 = EventItemUse.getRenderTickCounter();

      if (v2 instanceof Jr v1) {
         v1.setSpeed(1.0F);
      }

      this.resetRWState(true);

      Or.tick = 20.0F;
      super.onDisable();
      
   }

   private void handleRW() {
      if (EventItemUse.getRenderTickCounter() instanceof Jr v1) {
         long v11 = this.timerUtil.getTime();
         float v5;
         if (v11 < -1493469864561042131L + 1493469864561042231L) {
            boolean v4 = true;
            v5 = 1.15F;
         } else {
            long v16;
            int result = (v16 = v11 - (3981225954516448183L + -3981225954516447683L)) == 0L ? 0 : (v16 < 0L ? -1 : 1);

            if (result < 0) {
               v5 = 1.4F;
            } else {
               long v17;
               result = (v17 = v11 - (-9174008796733353585L + 9174008796733354105L)) == 0L ? 0 : (v17 < 0L ? -1 : 1);

               if (result < 0) {
                  v5 = 1.6F;
               } else if (v11 < -6993455270303521336L + 6993455270303521876L) {
                  boolean v12 = false;
                  v5 = 0.25F;
               } else {
                  this.timerUtil.reset();
                  boolean v13 = true;
                  v5 = 0.5F;
               }
            }
         }

         v1.setSpeed(v5);
         double v6 = 0.03;
      }
   }

   public Speed() {
      this.groundTicks = 0;
      this.tick = 1.0F;
      this.timerUtil = new StopWatch();
   }

   @Override
   public void onEnable() {
      this.resetRWState(true);
      super.onEnable();

      
   }

   @EventTarget
   public void onEvent(EventStep e) {
      if (this.type.is("RW")) {

         
      }
   }

   private void resetRWState(boolean resetTimer) {
      this.ticks = 0;

      this.groundTicks = 0;

      if (resetTimer) {
         EventItemUse.player.speed = 0.0F;
      }
   }

   @EventTarget
   public void onEvent(EventPlayerLook e) {
   }

   @EventTarget
   public void onEvent(EventMove event) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (this.type.is("Grim Box") && !EventItemUse.player.isSubmergedInWater()) {
            double v2 = 0.02F;
            if (v2 <= 0.0) {
               return;
            }

            Entity v4 = null;
            double v5 = Double.MAX_VALUE;
            double v7 = 0.1F;

            for (Entity v10 : EventItemUse.world.getEntities()) {
               if (v10 != EventItemUse.player) {
                  if (v10 == AttackAura.target) {
                     double v11 = v10.getX() - EventItemUse.player.getX();
                     double v13 = v10.getZ() - EventItemUse.player.getZ();
                     double v15 = v11 * v11 + v13 * v13;
                     if (v15 <= v7 && v15 < v5) {
                        v5 = v15;

                        v4 = v10;
                     }
                  }

                  if (v4 != null) {
                     double[] v26 = this.getDirectionToPoint(EventItemUse.player.getEntityPos(), v4.getEntityPos(), v2);
                     EventItemUse.player.addVelocity(v26[0], 0.0, v26[1]);
                  }
               }
            }
         }

         if (this.type.is("Meta")) {
            if (EventItemUse.player.hasStatusEffect(StatusEffects.SLOWNESS)) {
               return;
            }

            String v20 = EventItemUse.player.getOffHandStack().getName().getString();
            byte[] v3 = v20.getBytes(StandardCharsets.UTF_8);
            String v21 = Arrays.toString(v3);
            boolean v22 = v21.equals("[-48, -88, -48, -80, -47, -128, 32, 75, 73, 78, 71]");
            boolean v6 = v21.equals(
               "[-48, -94, -48, -72, -48, -77, -47, -128, -48, -72, -48, -67, -48, -67, -48, -80, -47, -113, 32, -48, -77, -48, -66, -48, -69, -48, -66, -48, -78, -48, -80]"
            );
            StatusEffectInstance v23 = EventItemUse.player.getStatusEffect(StatusEffects.SPEED);

            boolean v8 = EventItemUse.player.hasStatusEffect(StatusEffects.SPEED);
            boolean v24 = EventItemUse.player.isOnGround();
            float v25 = (float)EventItemUse.player.fallDistance;
            if (v8 && v23 != null && v23.getAmplifier() == 2 && v25 <= 0.2F && !v24) {
               Kr.setSpeed(v22 ? 0.72F : (v6 ? 0.7F : 0.58F));
            } else {
               label186: {
                  if (v8) {

                     if (v23 != null && v23.getAmplifier() == 2 && v24) {
                        Kr.setSpeed(v22 ? 0.5 : (v6 ? 0.49F : 0.42F));
                        break label186;
                     }
                  }

                  if (v8 && v23 != null && v23.getAmplifier() == 3 && v25 <= 0.2F && !v24) {
                     Kr.setSpeed(0.7F);
                  } else if (v8 && v23 != null && v23.getAmplifier() == 3 && v24) {
                     Kr.setSpeed(0.49F);
                  } else if (v8 && v23 != null && v23.getAmplifier() == 1 && v25 <= 0.2F && !v24) {
                     Kr.setSpeed(0.52F);
                  } else if (v8 && v23 != null && v23.getAmplifier() == 1 && v24) {
                     Kr.setSpeed(0.36F);
                  } else if (v25 <= 0.2F && !v24 || v25 <= 0.2F && v8) {
                     Kr.setSpeed(0.36F);
                  }
               }
            }
         }

         if (this.type.is("Vanilla") && !EventItemUse.player.isSubmergedInWater()) {
            if (EventItemUse.player.isOnGround()) {
               Kr.setSpeed(0.3F);
            } else {
               Kr.setSpeed((double)this.speed.getValue().floatValue());
            }
         }

         if (this.type.is("RW")) {
            this.handleRW();
         }
      }
   }

   private double[] getDirectionToPoint(Vec3d from, Vec3d To, double spd) {
      double v5 = To.x - from.x;
      double v7 = To.z - from.z;
      double v9 = Math.sqrt(v5 * v5 + v7 * v7);
      if (v9 == 0.0) {

         return new double[]{0.0, 0.0};
      } else {
         double[] result = new double[2];

         result[0] = v5 / v9 * spd;

         result[1] = v7 / v9 * spd;
         return result;
      }
   }

   
}
