package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.utils.MathUtil;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Auto Clan Upgrade",
   desc = "Automatically upgrades the clan using torches",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AutoClanUpgrade extends Module {
   private final StopWatch f919 = new StopWatch();
   private boolean f920 = false;

   @EventTarget
   public void onUpdate(EventTick event) {
      int v2 = MathUtil.getItemInHotBar(Items.TORCH);
      if (EventItemUse.world.getRegistryKey().getValue().getPath().equals("lobby")) {
         if (EventItemUse.player.age % (200) == 0) {
            ChatUtil.addChatMessage("TP to RTP");
         }
      } else if (v2 == -1) {
         if (EventItemUse.player.age % (200) == 0) {
            ChatUtil.addChatMessage("Need a torch in hotbar");
         }
      } else {
         BlockPos v3 = EventItemUse.player.getBlockPos().down();
         BlockPos v4 = v3.up();
         if (EventItemUse.world.getBlockState(v3).isSolidBlock(EventItemUse.world, v3)) {
            if (EventItemUse.player.age % 1 == 0) {
               float v5 = 25.0F;
               float v6 = 87.5F;
               RotationMode.update(new Rotation(v5, v6), 255.0F, 255.0F, 0, 100);
            }

            byte v8 = 5;
            if (this.f919.hasReached((double)v8)) {
               this.f919.reset();
               if (EventItemUse.world.getBlockState(v4).isAir()) {

                  EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, new BlockHitResult(v3.toCenterPos(), Direction.UP, v3, false));
               }

               if (EventItemUse.world.getBlockState(v4).getBlock() == Blocks.TORCH) {
                  EventItemUse.interactionManager.attackBlock(v4, Direction.WEST);
                  EventItemUse.player.swingHand(Hand.MAIN_HAND);
               }
            }
         }
      }
   }

   
}
