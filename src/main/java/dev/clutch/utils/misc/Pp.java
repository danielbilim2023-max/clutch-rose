package dev.clutch.utils.misc;

import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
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
import dev.clutch.utils.misc.Uq;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.combat.TriggerBot;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.ItemUtil;

@Environment(EnvType.CLIENT)
public final class Pp implements IMinecraft {
   private static final Op cooldownTimer = new Op();
   private static MinecraftClient EventItemUse() {
      return MinecraftClient.getInstance();
   }
   public static long hitCounterCPSBypass;
   private static boolean f1255;
   private static int f1256;

   public static Runnable[] resetShieldSilentTaskForUse(boolean enabled) {
      Runnable[] result = new Runnable[]{() -> {
      }, () -> {
      }};

      Runnable[] v1 = result;
      if (enabled && EventItemUse().player != null) {
         if (EventItemUse().player.isBlocking()) {
            Hand v2 = EventItemUse().player.getActiveHand();
            if (v2 == null) {
               return v1;
            }

            v1[0] = () -> {
               ClientPlayNetworkHandler var10000x = EventItemUse().getNetworkHandler();
               PlayerActionC2SPacket var10001x = new PlayerActionC2SPacket(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, Direction.DOWN);
               var10000x.sendPacket(var10001x);
            };
            v1[1] = () -> {
               ClientPlayNetworkHandler var10000x = EventItemUse().getNetworkHandler();
               PlayerInteractItemC2SPacket var10001x = new PlayerInteractItemC2SPacket(v2, 0, EventItemUse().player.getYaw(), EventItemUse().player.getPitch());
               var10000x.sendPacket(var10001x);
            };
         }

         return v1;
      } else {
         return v1;
      }
   }

   public static boolean cpsBypassTrigger() {
      long result = hitCounterCPSBypass % (612251989219540967L + -612251989219540960L);

      return result == -8985709448960820054L + 8985709448960820057L;
   }

   public static float msCooldownReach() {
      float result = (float)cooldownTimer.elapsedTime();

      return result;
   }

   public static void hitCounterCPSBypassReset() {
      hitCounterCPSBypass = 0L;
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

         if (v7 && rayCast && !anyEntityOnRay(livingTarget, (double)ranges[0])) {
            v7 = false;
            
         }

         return v7;
      }
   }

   public static boolean resetSprintTick(LivingEntity targetIn, float[] ranges) {
      if (targetIn != null && shouldAttack(targetIn, false, false, 8210100324277098099L + -8210100324277098149L, ranges)) {

         if (!EventItemUse().player.isOnGround()
            && !EventItemUse().player.isSubmergedIn(FluidTags.WATER)
            && EventItemUse().player.getVelocity().y <= 0.0030162615090425808) {
            return true;
         }
      }

      return false;
   }

   @Generated
   public static Op getCooldownTimer() {
      return cooldownTimer;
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
         boolean v1 = Jp.isPlayerInCriticalState();

         boolean v2 = m1536().smartCrit.getValue() && !EventItemUse().options.jumpKey.isPressed();
         return v2 || v1 || Jp.hasMovementRestrictions();
      }
   }

   @Generated
   private Pp() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static boolean msCooldownReached(long msOffset) {
      Op result = cooldownTimer;
      long temp1 = getMsCooldown();

      return result.finished((double)(temp1 + msOffset));
   }

   public static Runnable[] hitShieldBreakTaskForUse(LivingEntity livingIn, boolean enabled) {
      Runnable[] v2 = new Runnable[]{() -> {
      }, () -> {
      }};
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
                        EventItemUse().getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(v8));
                        
                     }
                  };
                  v2[1] = () -> {
                     if (EventItemUse().getNetworkHandler() != null) {

                        ClientPlayNetworkHandler result = EventItemUse().getNetworkHandler();
                        UpdateSelectedSlotC2SPacket v3x = new UpdateSelectedSlotC2SPacket(v9);
                        result.sendPacket(v3x);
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

   public static void antiMissesHittingUpdate(LivingEntity targetIn, boolean cpsBypass, boolean rayCastCheck, boolean enabled) {
      label56: {
         if (targetIn != null && f1256 != 0) {

            if (enabled && targetIn.hurtTime == 0) {
               break label56;
            }
         }

         antiMissesHittingReset();
      }

      if (enabled
         && targetIn != null
         && msCooldownHasMs(cpsBypassTrigger() ? 7504621043885484701L + -7504621043885484451L : -6587251417925598794L + 6587251417925598944L)
         && EventItemUse().player.handSwinging) {
         if (!f1255 && f1256 == 0 && targetIn.hurtTime == 0) {
            f1255 = true;
            f1256 = m1537();
         }

         if (f1255 && f1256 > 0 && targetIn != null && (!rayCastCheck || anyEntityOnRay(targetIn, 6.0)) && useEntity(targetIn, () -> {
         }, () -> {
         }, Hand.MAIN_HAND, cpsBypass)) {
            f1256--;
         }
      }
   }

   public static void hitCounterCPSBypassNext() {

      hitCounterCPSBypass++;
   }

   public static boolean resetSprintTickP(LivingEntity targetIn, float[] ranges) {
      if (targetIn != null) {

         if (shouldAttack(targetIn, false, false, 3422436487219151845L + -3422436487219151865L, ranges)
            && !EventItemUse().player.isOnGround()
            && !EventItemUse().player.isSubmergedIn(FluidTags.WATER)) {
            double v4;
            int result = (v4 = EventItemUse().player.getVelocity().y - 0.0030162615090425808) == 0.0 ? 0 : (v4 < 0.0 ? -1 : 1);

            if (result <= 0) {
               return true;
            }
         }
      }

      return false;
   }

   private static int m1537() {
      return 3;
   }

   private static TriggerBot m1536() {
      return Uq.get(TriggerBot.class);
   }

   public static boolean shouldAttack(LivingEntity livingTarget, boolean rayCast, boolean fallCheck, long cooldownMSOffset, float[] ranges) {
      return shouldAttack(livingTarget, rayCast, true, fallCheck, cooldownMSOffset, ranges);
   }

   public static int getAxeSlot() {
      if (EventItemUse().player == null) {
         return -1;
      } else {
         for (int v0 = 0; v0 < 9; v0++) {
            PlayerInventory result = EventItemUse().player.getInventory();

            boolean v3 = result.getStack(v0).getItem() instanceof AxeItem;

            if (v3) {
               return v0;
            }
         }

         return -1;
      }
   }

   public static long getMsCooldown() {
      if (EventItemUse().player == null) {
         return 4014649248038640155L + -4014649248038639655L;
      } else {
         double v0 = EventItemUse().player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
         float v4 = 0.2F;
         long v2 = (long)(1.0 / v0 * 1000.0 * (double)(1.0F - Math.min(v4, 1.0F)));
         if (v0 == 4.0 || v0 == 4.4000000059604645 || v0 == 4.800000011920929) {
            v2 = -2194907616914654321L + 2194907616914654771L;
         }

         long result = Math.max(v2, -5470218727275742609L + 5470218727275743059L);
         v2 = result;
         if (ItemUtil.isCopyTime()) {
            if (ThreadLocalRandom.current().nextBoolean()) {
               result = -5769503084694979564L + 5769503084694980114L;
            } else {

               result = -2827645560250182069L + 2827645560250182569L;
            }

            v2 = result;
         }

         return v2;
      }
   }

   public static boolean anyEntityOnRay(LivingEntity livingIn, double range) {
      boolean result;
      if (livingIn != null
         && Np.rayTraceEntity(MathHelper.wrapDegrees(EventItemUse().player.getYaw()), EventItemUse().player.getPitch(), (double)((float)range), livingIn)) {
         result = true;
         
      } else {
         result = false;
      }

      return result;
   }

   public static boolean msCooldownReached() {
      boolean result = msCooldownReached(0L);

      return result;
   }

   public static Runnable[] skipSilentSprintingTaskForUse(boolean enabled) {
      Runnable[] v1 = new Runnable[]{() -> {
      }, () -> {
      }};
      if (enabled) {

         if (EventItemUse().player != null) {

            if (EventItemUse().player.isSprinting() && !EventItemUse().player.isOnGround() && !Jp.hasMovementRestrictions()) {
               v1[0] = () -> {
                  TriggerBot var10000x = m1536();

                  if (var10000x.typeSprint.is("Silent")) {
                     EventItemUse().options.sprintKey.setPressed(false);
                  } else {
                     EventItemUse().options.sprintKey.setPressed(false);
                     EventItemUse().player.setSprinting(false);
                  }
               };

               v1[1] = () -> {
                  EventItemUse().options.sprintKey.setPressed(true);
                  EventItemUse().player.setSprinting(true);
               };
            }

            return v1;
         }
      }

      return v1;
   }

   public static float msCooldownPC01() {
      long result = cooldownTimer.elapsedTime();

      return Math.min((float)result / (float)getMsCooldown(), 1.0F);
   }

   public static boolean msCooldownHasMs(long ms) {
      return cooldownTimer.finished((double)ms);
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

   public static void antiMissesHittingReset() {

      f1255 = false;
      f1256 = 0;
   }

   
}
