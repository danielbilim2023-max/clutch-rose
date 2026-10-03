package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.TimerUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Crystal Aura",
   desc = "Automatic crystal aura",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class CrystalAura extends Module {
   private final BooleanSetting f300;
   private int f306;
   private final SliderSetting f299;
   private final SliderSetting f298;
   private final TimerUtil f304;
   private final BooleanSetting f301;
   private final SliderSetting f297 = new SliderSetting(this, "Range", 5.0F, 1.0F, 10.0F, 0.5F);
   private final TimerUtil f305;
   private final BooleanSetting f303;
   private final SliderSetting f302;

   public CrystalAura() {
      this.f298 = new SliderSetting(this, "Place delay (ms)", 200.0F, 50.0F, 1000.0F, 50.0F);
      this.f299 = new SliderSetting(this, "Break delay (ms)", 100.0F, 50.0F, 1000.0F, 50.0F);
      this.f300 = new BooleanSetting(this, "Aim at block", true);
      this.f301 = new BooleanSetting(this, "Only near enemy", true);
      this.f302 = new SliderSetting(this, "Enemy range", 6.0F, 1.0F, 15.0F, 0.5F).setVisible(() -> {

         return this.f301.getValue();
      });
      this.f303 = new BooleanSetting(this, "Only obsidian", false);
      this.f304 = new TimerUtil();
      this.f305 = new TimerUtil();
      this.f306 = -1;
   }

   @Override
   protected void onDisable() {
      this.m374();
      this.f304.reset();
      this.f305.reset();
   }

   private void m373(int slot) {
      if (EventItemUse.player.getInventory().getSelectedSlot() != slot) {
         if (this.f306 == -1) {

            this.f306 = EventItemUse.player.getInventory().getSelectedSlot();
         }

         EventItemUse.player.getInventory().setSelectedSlot(slot);
         EventItemUse.interactionManager.syncSelectedSlot();
      }
   }

   private int m372() {
      for (int v1 = 0; v1 < 9; v1++) {
         ItemStack v2 = EventItemUse.player.getInventory().getStack(v1);
         if (v2.getItem() == Items.END_CRYSTAL) {
            return v1;
         }
      }

      return -1;
   }

   private boolean m371(BlockPos pos) {
      Vec3d v2 = Vec3d.ofCenter(pos);
      float v3 = this.f302.getValue();

      for (PlayerEntity v5 : EventItemUse.world.getPlayers()) {
         if (v5 != EventItemUse.player) {
            Vec3d result = v5.getEntityPos();

            if (result.distanceTo(v2) <= (double)v3) {
               return true;
            }
         }
      }

      return false;
   }

   private void m376(BlockPos pos) {
      Vec3d v2 = new Vec3d((double)pos.getX() + 0.5, (double)pos.getY() + 1.0, (double)pos.getZ() + 0.5);
      BlockHitResult v3 = new BlockHitResult(v2, Direction.UP, pos, false);

      EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, v3);
      EventItemUse.player.swingHand(Hand.MAIN_HAND);
   }

   private void m375(BlockPos pos) {
      double v2 = (double)pos.getX() + 0.5 - EventItemUse.player.getX();
      double v4 = (double)pos.getY() + 1.0 - (EventItemUse.player.getY() + (double)EventItemUse.player.getStandingEyeHeight());
      double v6 = (double)pos.getZ() + 0.5 - EventItemUse.player.getZ();
      double v8 = Math.sqrt(v2 * v2 + v6 * v6);
      float v10 = (float)(Math.toDegrees(Math.atan2(v6, v2)) - 90.0);
      float v11 = (float)(-Math.toDegrees(Math.atan2(v4, v8)));
      Rotation result = new Rotation(v10 + PacketUtil.random(-1.1248125F, 1.2148125F), v11 + PacketUtil.random(-1.1248125F, 1.2148125F));
      RotationMode.update(result, 140.0F, 140.0F, 1, 1);
   }

   private void m369() {
      if (this.f305.isReached(this.f299.getValue().longValue())) {
         EndCrystalEntity v1 = null;
         double v2 = Double.MAX_VALUE;

         for (Entity v5 : EventItemUse.world.getEntities()) {
            if (v5 instanceof EndCrystalEntity) {
               EndCrystalEntity v6 = (EndCrystalEntity)v5;
               double v7 = EventItemUse.player.getEntityPos().distanceTo(v6.getEntityPos());
               if (!(v7 > (double)this.f297.getValue().floatValue())) {

                  if (v7 < v2) {
                     v2 = v7;
                     v1 = v6;
                  }
               }
            }
         }

         if (v1 != null) {
            EventItemUse.interactionManager.attackEntity(EventItemUse.player, v1);
            EventItemUse.player.swingHand(Hand.MAIN_HAND);
            this.f305.reset();
         }
      }
   }

   @EventTarget
   public void update(EventTick event) {

      if (EventItemUse.player != null && EventItemUse.world != null) {
         this.m369();
         BlockPos v2 = this.m370();
         if (v2 == null) {
            this.m374();
         } else {
            int v3 = this.m372();
            if (v3 == -1) {
               this.m374();
            } else {
               if (this.f300.getValue()) {
                  this.m375(v2);
               }

               if (this.f304.isReached(this.f298.getValue().longValue())) {
                  this.m373(v3);
                  this.m376(v2);
                  this.f304.reset();
               }
            }
         }
      }
   }

   private BlockPos m370() {
      int v1 = this.f297.getValue().intValue();
      BlockPos v2 = EventItemUse.player.getBlockPos();
      int v3 = v2.getY();
      BlockPos v4 = null;
      double v5 = Double.MAX_VALUE;

      for (int v7 = -v1; v7 <= v1; v7++) {
         for (int v8 = -v1; v8 <= v1; v8++) {
            for (int v9 = -v1; v9 <= v1; v9++) {
               BlockPos v10 = v2.add(v7, v8, v9);

               Block v11 = EventItemUse.world.getBlockState(v10).getBlock();
               boolean v12 = v11 == Blocks.OBSIDIAN;
               boolean v13 = !this.f303.getValue() && v11 == Blocks.BEDROCK;
               if ((v12 || v13)
                  && EventItemUse.world.getBlockState(v10.up()).isAir()
                  && EventItemUse.world.getBlockState(v10.up(2)).isAir()
                  && (!this.f301.getValue() || this.m371(v10))) {
                  double v14 = EventItemUse.player.getEntityPos().distanceTo(Vec3d.ofCenter(v10));
                  if (v14 < v5) {
                     v5 = v14;
                     v4 = v10;
                  }
               }
            }
         }
      }

      return v4;
   }

   private void m374() {
      if (this.f306 != -1) {
         PlayerInventory result = EventItemUse.player.getInventory();

         result.setSelectedSlot(this.f306);
         EventItemUse.interactionManager.syncSelectedSlot();
         this.f306 = -1;
      }
   }

   
}
