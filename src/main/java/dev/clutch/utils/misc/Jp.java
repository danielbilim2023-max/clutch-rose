package dev.clutch.utils.misc;

import java.util.function.Predicate;
import java.util.stream.Stream;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.ItemUtil;
import dev.clutch.utils.media.Lr;

@Environment(EnvType.CLIENT)
public final class Jp implements IMinecraft {
   private static int count = 0;

   public static boolean isBoxInBlock(Box box, Block block) {
      return isBox(box, pos -> {
         int v2 = 1767391747;
         return EventItemUse.world.getBlockState(pos).getBlock().equals(block);
      });
   }

   public static boolean hasPreMovementRestrictions(Lr simulatedPlayer) {
      if (!simulatedPlayer.hasStatusEffect(StatusEffects.BLINDNESS)
         && !simulatedPlayer.hasStatusEffect(StatusEffects.LEVITATION)
         && !isBoxInBlock(simulatedPlayer.boundingBox, Blocks.COBWEB)
         && !simulatedPlayer.isSubmergedInWater()) {

         if (!simulatedPlayer.isInLava()
            && !simulatedPlayer.isClimbing()
            && (canChangeIntoPose(EntityPose.STANDING) || !EventItemUse.player.isInSneakingPose())
            && !EventItemUse.player.getAbilities().flying) {
            return false;
         }
      }

      return true;
   }

   public static boolean isPlayerInCriticalState() {
      float v7;
      double result;
      label47: {
         result = EventItemUse.player.fallDistance;
         if (!ItemUtil.isCopyTime()) {
            boolean temp1 = ItemUtil.isFunTime();

            if (!temp1) {
               v7 = 0.0F;
               break label47;
            }
         }

         v7 = PacketUtil.random(0.01F, 0.08F);
      }

      boolean v5;
      label40: {
         if (result > (double)v7) {
            double v10;
            int v4 = (v10 = EventItemUse.player.fallDistance - 0.08) == 0.0 ? 0 : (v10 < 0.0 ? -1 : 1);

            if (v4 < 0 || !Lr.simulateLocalPlayer(1).onGround) {
               v5 = true;
               break label40;
            }
         }

         v5 = false;
      }

      boolean v0 = v5;
      if (!EventItemUse.player.isOnGround()) {

         if (v0) {
            return true;
         }
      }

      return false;
   }

   public static boolean canChangeIntoPose(EntityPose pose) {
      World result = EventItemUse.player.getEntityWorld();
      ClientPlayerEntity temp1 = EventItemUse.player;
      Box temp2 = EventItemUse.player.getDimensions(pose).getBoxAt(EventItemUse.player.getEntityPos());

      return result.isSpaceEmpty(temp1, temp2.contract(1.0E-7));
   }

   public static boolean isPlayerInBlock(Block block) {
      Box result = EventItemUse.player.getBoundingBox();

      return isBoxInBlock(result.expand(-0.001), block);
   }

   @Generated
   private Jp() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static boolean isPrePlayerInCriticalState(Lr simulatedPlayer) {
      float v9;
      int result = (v9 = simulatedPlayer.fallDistance - 0.0F) == 0.0F ? 0 : (v9 < 0.0F ? -1 : 1);
      boolean v5;

      label38: {
         label37: {
            if (result > 0) {
               if ((double)simulatedPlayer.fallDistance < 0.08) {
                  break label37;
               }

               if (!Lr.simulateLocalPlayer(2).onGround) {
                  
                  break label37;
               }
            }

            v5 = false;
            break label38;
         }

         v5 = true;
      }

      boolean v1 = v5;
      boolean v7;
      if (!simulatedPlayer.onGround && v1) {

         v7 = true;
      } else {
         v7 = false;
      }

      return v7;
   }

   public static void attackEntity(Entity entity) {

      int v1 = 635560114;
      int temp2 = v1 * (v1 + 1);

      EventItemUse.interactionManager.attackEntity(EventItemUse.player, entity);
      EventItemUse.player.swingHand(Hand.MAIN_HAND);
      count++;
   }

   public static boolean isBox(Box box, Predicate<BlockPos> pos) {
      Stream result = BlockPos.stream(box);

      return result.anyMatch(pos);
   }

   public static boolean hasMovementRestrictions() {
      if (!EventItemUse.player.hasStatusEffect(StatusEffects.BLINDNESS)
         && !EventItemUse.player.hasStatusEffect(StatusEffects.LEVITATION)
         && !isPlayerInBlock(Blocks.COBWEB)
         && !EventItemUse.player.isSubmergedInWater()
         && !EventItemUse.player.isInLava()
         && !EventItemUse.player.isClimbing()) {

         if ((canChangeIntoPose(EntityPose.STANDING) || !EventItemUse.player.isInSneakingPose()) && !EventItemUse.player.getAbilities().flying) {
            return false;
         }
      }

      return true;
   }

   
}
