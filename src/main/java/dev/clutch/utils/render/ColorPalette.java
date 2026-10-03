package dev.clutch.utils.render;

import java.security.SecureRandom;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.IMinecraft;

import dev.clutch.utils.misc.Kp;
import dev.clutch.utils.misc.Jp;
import dev.clutch.utils.misc.Op;
import dev.clutch.utils.misc.Np;
@Environment(EnvType.CLIENT)
public final class ColorPalette implements IMinecraft {
   private static boolean f1257;
   public static long hitCounterCPSBypass;
   private static final SecureRandom secureRandom = new SecureRandom();
   private static final Op cooldownTimer = new Op();
   private static MinecraftClient EventItemUse() {
      return MinecraftClient.getInstance();
   }
   private static int f1258;

   public static boolean cpsBypassTrigger() {

      return hitCounterCPSBypass % (2202846400228454750L + -2202846400228454743L) == -4405196371130115034L + 4405196371130115037L;
   }

   public static float msCooldownPC01() {
      long result = cooldownTimer.elapsedTime();

      float v3 = (float)result;

      float v4 = v3 / (float)getMsCooldown();

      return Math.min(v4, 1.0F);
   }

   public static Runnable[] skipSilentSprintingTaskForUse(boolean enabled) {
      Runnable[] v1 = new Runnable[]{() -> {
      }, () -> {
      }};
      if (enabled && EventItemUse().player != null) {
         if (EventItemUse().player.isSprinting()) {

            if (!EventItemUse().player.isOnGround() && !Jp.hasMovementRestrictions()) {
               v1[0] = () -> {
                  boolean var10000x = AttackAura.get().typeSprint.is("Silent");

                  if (var10000x) {
                     EventItemUse().options.sprintKey.setPressed(false);
                     
                  } else {
                     EventItemUse().options.sprintKey.setPressed(false);
                     EventItemUse().player.setSprinting(false);
                  }
               };
               Runnable temp2 = () -> {
                  EventItemUse().options.sprintKey.setPressed(true);

                  EventItemUse().player.setSprinting(true);
               };

               v1[1] = temp2;
            }
         }

         return v1;
      } else {
         return v1;
      }
   }

   public static boolean msCooldownReached(long msOffset) {
      Op result = cooldownTimer;
      long temp1 = getMsCooldown();

      return result.finished((double)(temp1 + msOffset));
   }

   public static boolean randomBoolean(int chance010) {
      float result = (float)secureRandom.nextInt(chance010 + 1);

      return result >= 1.0F * (1.0F / Math.max((float)chance010, 1.0F));
   }

   public static boolean useEntity(LivingEntity livingIn, Runnable preHit, Runnable postHit, Hand hand, boolean cpsBypass) {
      if (preHit != null) {
         preHit.run();
      }

      if (livingIn != null && EventItemUse().interactionManager != null && EventItemUse().player != null) {
         EventItemUse().interactionManager.attackEntity(EventItemUse().player, livingIn);

         if (hand != null) {
            EventItemUse().player.swingHand(hand);
         }

         if (cpsBypass) {
            hitCounterCPSBypassNext();
         } else {
            hitCounterCPSBypassReset();
         }

         cooldownTimer.reset();
      }

      if (postHit != null) {

         postHit.run();
      }

      return livingIn != null;
   }

   private static int m1497() {
      return 3;
   }

   public static boolean isBestMomentToHit(boolean fallCheck) {
      if (EventItemUse().player == null) {
         return true;
      } else if (EventItemUse().player.getMainHandStack().getItem() == Items.MACE) {
         return true;
      } else if (!fallCheck) {
         return true;
      } else if (Jp.isPlayerInCriticalState()) {
         return true;
      } else {
         boolean v1;
         boolean result;
         label45: {
            v1 = Jp.isPlayerInCriticalState();
            if (AttackAura.get().others.getValue("Smart crits")) {

               if (!EventItemUse().options.jumpKey.isPressed()) {
                  result = true;
                  break label45;
               }
            }

            result = false;
         }

         boolean v2 = result;
         if (!v2 && !v1 && !Jp.hasMovementRestrictions()) {
            result = false;
         } else {
            result = true;
            
         }

         boolean v3 = result;

         return v3;
      }
   }

   public static float randomFloat() {

      return randomFloat(0.0F, 1.0F);
   }

   public static boolean shouldAttack(LivingEntity livingTarget, boolean rayCast, boolean fallCheck, long cooldownMSOffset, float[] ranges) {

      int v7 = -1729099462;

      return shouldAttack(livingTarget, rayCast, true, fallCheck, cooldownMSOffset, ranges);
   }

   public static PlayerEntity getSelf() {
      int v0 = -64708019;
      return EventItemUse().player;
   }

   public static boolean randomBoolean() {
      boolean v4;
      if (secureRandom.nextInt(2) == 1) {
         v4 = true;
      } else {
         v4 = false;
      }

      return v4;
   }

   public static long getMsCooldown() {

      if (EventItemUse().player == null) {
         return 7105302587662469969L + -7105302587662469469L;
      } else {
         double v0 = EventItemUse().player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
         float v4 = 0.2F;
         long v2 = (long)(1.0 / v0 * 1000.0 * (double)(1.0F - Math.min(v4, 1.0F)));
         if (v0 == 4.0 || v0 == 4.4000000059604645 || v0 == 4.800000011920929) {
            v2 = -2910280081392297541L + 2910280081392297991L;
         }

         return Math.max(v2, -4208848888562543603L + 4208848888562544053L);
      }
   }

   public static float randomFloat(float min, float max) {
      int v2 = -171284986;

      return secureRandom.nextFloat(min, max);
   }

   @Generated
   private ColorPalette() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static boolean resetSprintTick(LivingEntity targetIn, float[] ranges) {

      if (targetIn != null && shouldAttack(targetIn, false, false, -452901171654610489L + 452901171654610439L, ranges) && !EventItemUse().player.isOnGround()) {

         if (!EventItemUse().player.isSubmergedIn(FluidTags.WATER) && EventItemUse().player.getVelocity().y <= 0.0030162615090425808) {
            return true;
         }
      }

      return false;
   }

   public static boolean msCooldownHasMs(long ms) {
      return cooldownTimer.finished((double)ms);
   }

   public static boolean shouldAttack(
      LivingEntity livingTarget, boolean rayCast, boolean distanceCheck, boolean fallCheck, long cooldownMSOffset, float[] ranges
   ) {
      if (distanceCheck && livingTarget != null && !Kp.validDistance(livingTarget, ranges[0], true)) {
         return false;
      } else if (!msCooldownReached(cooldownMSOffset)) {
         return false;
      } else {
         boolean v7 = isBestMomentToHit(fallCheck);
         if (v7 && rayCast) {

            if (!anyEntityOnRay(livingTarget, (double)ranges[0])) {
               v7 = false;
            }
         }

         return v7;
      }
   }

   public static int getAxeSlot() {
      if (EventItemUse().player == null) {
         return -1;
      } else {
         int v0 = 0;

         while (v0 < 9) {
            boolean v3 = EventItemUse().player.getInventory().getStack(v0).getItem() instanceof AxeItem;

            if (v3) {
               return v0;
            }

            v0++;
         }

         return -1;
      }
   }

   public static void hitCounterCPSBypassNext() {
      hitCounterCPSBypass++;
   }

   public static boolean resetSprintTickP(LivingEntity targetIn, float[] ranges) {
      if (targetIn != null && shouldAttack(targetIn, false, false, -5428621738054999292L + 5428621738054999272L, ranges)) {

         if (!EventItemUse().player.isOnGround()
            && !EventItemUse().player.isSubmergedIn(FluidTags.WATER)
            && EventItemUse().player.getVelocity().y <= 0.0030162615090425808) {
            return true;
         }
      }

      return false;
   }

   public static boolean anyEntityOnRay(LivingEntity livingIn, double range) {
      if (livingIn != null) {
         boolean result = Np.rayTraceEntity(
            MathHelper.wrapDegrees(EventItemUse().player.getYaw()), EventItemUse().player.getPitch(), (double)((float)range), livingIn
         );

         if (result) {
            return true;
         }
      }

      return false;
   }

   public static boolean msCooldownReached() {
      int v0 = 319992953;

      return msCooldownReached(0L);
   }

// TODO-MISSING: original helper m1552() (multi-hit count) had no declaration in src;
// restored as 3, mirroring Pp.m1537() used identically by Pp.antiMissesHittingUpdate.
   private static int m1552() {
      return 3;
   }

   public static void antiMissesHittingUpdate(LivingEntity targetIn, boolean cpsBypass, boolean rayCastCheck, boolean enabled) {
      if (targetIn == null || f1258 == 0 || !enabled || targetIn.hurtTime != 0) {
         antiMissesHittingReset();
      }

      if (enabled
         && targetIn != null
         && msCooldownHasMs(cpsBypassTrigger() ? 8757026572712521721L + -8757026572712521471L : 8719317313543917782L + -8719317313543917632L)
         && EventItemUse().player.handSwinging) {
         if (!f1257 && f1258 == 0 && targetIn.hurtTime == 0) {
            f1257 = true;
            f1258 = m1552();
         }

         if (f1257 && f1258 > 0 && targetIn != null) {
            if (rayCastCheck) {

               if (!anyEntityOnRay(targetIn, 6.0)) {
                  return;
               }
            }

            boolean v6 = useEntity(targetIn, () -> {
            }, () -> {
            }, Hand.MAIN_HAND, cpsBypass);

            if (v6) {
               f1258--;
            }
         }
      }
   }

   public static Runnable[] hitShieldBreakTaskForUse(LivingEntity livingIn, boolean enabled) {
      Runnable[] result = new Runnable[]{() -> {
      }, null};

      result[1] = () -> {
      };
      Runnable[] v2 = result;
      if (enabled && EventItemUse().player != null) {
         if (livingIn instanceof PlayerEntity v3) {
            if (!v3.isBlocking()) {
               return v2;
            }

            ItemStack v4 = v3.getMainHandStack();
            ItemStack v5 = v3.getOffHandStack();

            Item v6 = v4.isEmpty() ? null : v4.getItem();
            Item v7 = v5.isEmpty() ? null : v5.getItem();

            if (v6 == Items.SHIELD || v7 == Items.SHIELD) {
               int v8 = getAxeSlot();
               int v9 = EventItemUse().player.getInventory().getSelectedSlot();
               if (v8 != -1 && v8 != v9) {
                  v2[0] = () -> {
                     if (EventItemUse().getNetworkHandler() != null) {

                        ClientPlayNetworkHandler var10000x = EventItemUse().getNetworkHandler();
                        UpdateSelectedSlotC2SPacket v3x = new UpdateSelectedSlotC2SPacket(v8);
                        var10000x.sendPacket(v3x);
                     }
                  };
                  v2[1] = () -> {
                     if (EventItemUse().getNetworkHandler() != null) {

                        EventItemUse().getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(v9));
                     }
                  };
               }
            }
         }

         return v2;
      } else {
         return v2;
      }
   }

   public static Runnable[] resetShieldSilentTaskForUse(boolean enabled) {
      Runnable[] v1 = new Runnable[]{() -> {
      }, () -> {
      }};
      if (enabled && EventItemUse().player != null) {
         if (EventItemUse().player.isBlocking()) {
            Hand v2 = EventItemUse().player.getActiveHand();
            if (v2 == null) {
               return v1;
            }

            v1[0] = () -> {
               ClientPlayNetworkHandler result = EventItemUse().getNetworkHandler();
               PlayerActionC2SPacket temp1 = new PlayerActionC2SPacket(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, Direction.DOWN);

               result.sendPacket(temp1);
            };
            v1[1] = () -> {
               ClientPlayNetworkHandler result = EventItemUse().getNetworkHandler();
               PlayerInteractItemC2SPacket temp1 = new PlayerInteractItemC2SPacket(v2, 0, EventItemUse().player.getYaw(), EventItemUse().player.getPitch());
               result.sendPacket(temp1);
            };
         }

         return v1;
      } else {
         return v1;
      }
   }

   public static void hitCounterCPSBypassReset() {

      int v0 = -1631650347;

      hitCounterCPSBypass = 0L;
   }

   public static int randomInt1PosibleOrNot() {
      byte v1;
      if (randomBoolean()) {

         v1 = 1;
      } else {
         v1 = -1;
      }

      return v1;
   }

   public static World getWorld() {
      int v0 = -790222214;

      return EventItemUse().world;
   }

   public static float msCooldownReach() {
      long result = cooldownTimer.elapsedTime();
      int v0 = -1429105144;
      return (float)result;
   }

   @Generated
   public static Op getCooldownTimer() {
      return cooldownTimer;
   }

   public static float applyGaussianJitter(float rotation) {
      float v1 = 0.2F;

      double v5 = (double)rotation;
      double temp1 = secureRandom.nextGaussian() * 0.2F * 2.0;

      v5 += temp1 - 0.2F;

      return (float)v5;
   }

   public static void antiMissesHittingReset() {
      f1257 = false;
      f1258 = 0;
      int v0 = 646618303;
      int result = v0 * (v0 + 1);

      result %= 2;

      if (result != 0) {
         }
   }

   
}
