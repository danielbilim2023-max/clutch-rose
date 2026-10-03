package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.LanternBlock;
import net.minecraft.block.LightningRodBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.event.impl.EventMove;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Spider",
   desc = "Lets you climb walls",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class Spider extends Module {
   private final StopWatch f564;
   public ModeSetting modeSpider = new ModeSetting(this, "Mode", "Matrix");
   StopWatch placeTimer;

   private int m524() {
      if (EventItemUse.player == null) {
         return -1;
      } else {
         for (int v1 = 0; v1 < 9; v1++) {
            ItemStack result = EventItemUse.player.getInventory().getStack(v1);

            ItemStack v2 = result;
            if (v2.getItem() == Items.COPPER_TRAPDOOR) {
               return v1;
            }
         }

         return -1;
      }
   }

   public Spider() {
      this.f564 = new StopWatch();
      this.placeTimer = new StopWatch();
   }

   public boolean hozColl() {

      return EventItemUse.player.horizontalCollision;
   }

   @EventTarget
   public void onMotion(EventMove e) {
      Direction v2 = EventItemUse.player.getHorizontalFacing();
      BlockPos v3 = BlockPos.ofFloored(EventItemUse.player.getEntityPos()).offset(v2);
      BlockState v4 = EventItemUse.world.getBlockState(v3);
      Block v5 = v4.getBlock();
      BlockPos v6 = BlockPos.ofFloored(EventItemUse.player.getEntityPos());
      BlockState v7 = EventItemUse.world.getBlockState(v6);
      Block v8 = v7.getBlock();
      boolean v9 = v5 instanceof TrapdoorBlock
         && Boolean.TRUE.equals(v4.get(Properties.OPEN))
         && v4.contains(Properties.HORIZONTAL_FACING);

      boolean v10 = v8 instanceof TrapdoorBlock
         && Boolean.TRUE.equals(v7.get(Properties.OPEN))
         && v7.contains(Properties.HORIZONTAL_FACING);
      if (!(v5 instanceof FenceBlock)
         && !v4.isIn(BlockTags.WALLS)
         && !(v5 instanceof FenceGateBlock)
         && !(v5 instanceof LanternBlock)
         && !(v5 instanceof LightningRodBlock)
         && !v9) {
         boolean v29 = false;
      } else {
         boolean result = true;
      }

      if (!(v8 instanceof FenceBlock)
         && !v7.isIn(BlockTags.WALLS)
         && !(v8 instanceof FenceGateBlock)
         && !(v8 instanceof LanternBlock)
         && !(v8 instanceof LightningRodBlock)
         && !v10) {
         boolean v31 = false;
      } else {
         boolean v30 = true;
      }

      if (this.modeSpider.is("Matrix") && this.f564.finished(-6523568980702405310L + 6523568980702405380L) && this.hozColl()) {
         e.ground(true);
         EventItemUse.player.setOnGround(true);
         EventItemUse.player.jump();
         EventItemUse.player.fallDistance = 0.0;
         this.f564.reset();
      }

      if (this.modeSpider.is("FT - 2 2") && this.hozColl() && !EventItemUse.player.isOnGround()) {
         RotationMode.update(new Rotation(EventItemUse.gameRenderer.getCamera().getYaw(), 60.0F), 255.0F, 255.0F, 0, 50);
         BlockHitResult v13 = (BlockHitResult)EventItemUse.crosshairTarget;
         BlockPos v14 = v13.getBlockPos();
         BlockState v15 = EventItemUse.world.getBlockState(v14);
         boolean v16 = v13.getSide() == Direction.UP;
         boolean v17 = !v15.isReplaceable();
         boolean v18 = EventItemUse.world.getBlockState(v14.up()).isReplaceable();
         if (this.placeTimer.hasTimeElapsed(5592188222528674924L + -5592188222528674854L)) {
            EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, v13);
            EventItemUse.player.swingHand(Hand.MAIN_HAND);
            this.placeTimer.reset();
            if (this.f564.finished(7254162280771864177L + -7254162280771864087L)) {
               e.ground(true);
               EventItemUse.player.setOnGround(true);
               EventItemUse.player.jump();
               EventItemUse.player.fallDistance = 0.0;
               this.f564.reset();
            }
         }
      }

      if (this.modeSpider.is("FT - 2") && this.hozColl() && !EventItemUse.player.isOnGround()) {
         int v23 = this.m524();
         if (v23 != -1) {
            BlockHitResult v24 = (BlockHitResult)EventItemUse.crosshairTarget;
            BlockPos v25 = v24.getBlockPos();
            BlockState v26 = EventItemUse.world.getBlockState(v25);
            boolean v27 = v24.getSide() == Direction.UP;
            boolean v28 = !v26.isReplaceable();
            ClientWorld v32 = EventItemUse.world;
            BlockPos v33 = v25.up();

            boolean v19 = v32.getBlockState(v33).isReplaceable();
            if (this.placeTimer.hasTimeElapsed(-5036317657998067416L + 5036317657998067536L)) {
               int v20 = EventItemUse.player.getInventory().getSelectedSlot();
               EventItemUse.player.getInventory().setSelectedSlot(v23);
               EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, v24);
               EventItemUse.player.swingHand(Hand.MAIN_HAND);
               EventItemUse.player.getInventory().setSelectedSlot(v20);
               this.placeTimer.reset();
            }

            if (this.f564.finished(5921802332514237332L + -5921802332514237182L)) {
               e.ground(true);
               EventItemUse.player.setOnGround(true);
               EventItemUse.player.jump();
               EventItemUse.player.fallDistance = 0.0;
               this.f564.reset();
            }
         }
      }
   }

   
}
