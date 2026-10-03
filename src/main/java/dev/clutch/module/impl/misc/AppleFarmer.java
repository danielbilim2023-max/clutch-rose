package dev.clutch.module.impl.misc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleHelper;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Apple Farmer",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AppleFarmer extends Module {
   private BlockPos f842;
   private final List<BlockPos> f840;
   private static final int PLANT_DISTANCE = 2;
   private static final int TREE_SCAN_HEIGHT = 8;
   private int f843;
   public final SliderSetting range = new SliderSetting(this, "Distance", 4.5F, 3.0F, 4.5F, 0.1F);
   private AppleFarmer.ol f838 = AppleFarmer.ol.FIND_SPOT;
   private static final int TREE_SCAN_RADIUS = 4;
   private BlockPos f839 = null;
   private int f844;
   private Direction f841;

   private int m1013(BlockPos pos, BlockState state) {
      if (this.m1009(state)) {
         return 3;
      } else {
         int v3 = this.m1014(pos);

         if (v3 > 0) {
            return 0;
         } else {
            return v3 == 0 ? 1 : 2;
         }
      }
   }

   private Vec3d m1003(BlockPos pos, Direction side) {
      double temp2 = (double)pos.getX() + 0.5 + (double)side.getOffsetX() * 0.5;
      Vec3d result = new Vec3d(temp2, (double)pos.getY() + 0.5 + (double)side.getOffsetY() * 0.5, (double)pos.getZ() + 0.5 + (double)side.getOffsetZ() * 0.5);
      return result;
   }

   private BlockPos m1015() {
      Iterator v1 = this.f840.iterator();

      while (v1.hasNext()) {
         BlockPos v2 = (BlockPos)v1.next();
         if (this.m1016(v2) != null) {
            return v2;
         }
      }

      return null;
   }

   private boolean m1007(BlockPos pos) {
      BlockState v2 = EventItemUse.world.getBlockState(pos);
      boolean result = v2.isAir();

      if (!result) {
         result = v2.isReplaceable();

         if (!result) {
            return false;
         }
      }

      return true;
   }

   private BlockHitResult m1016(BlockPos pos) {
      Vec3d v2 = EventItemUse.player.getEyePos();
      double[] v3 = new double[]{0.5, 0.2, 0.8};

      for (double v7 : v3) {
         for (double v12 : v3) {

            for (double v17 : v3) {
               Vec3d v24 = new Vec3d((double)pos.getX() + v7, (double)pos.getY() + v12, (double)pos.getZ() + v17);
               Vec3d v19 = v24;
               BlockHitResult v20 = EventItemUse.world
                  .raycast(new RaycastContext(v2, v19, ShapeType.OUTLINE, FluidHandling.NONE, EventItemUse.player));
               if (v20.getType() == Type.BLOCK && v20.getBlockPos().equals(pos)) {
                  return v20;
               }
            }
         }
      }

      return null;
   }

   private Rotation m1004(BlockPos pos) {
      Vec3d temp1 = new Vec3d(0.0, 0.0, 0.0);
      double temp3 = (double)pos.getX() + 0.5;

      double v5 = (double)pos.getY();

      v5 += 0.5;
      double v7 = (double)pos.getZ();

      temp1 = new Vec3d(temp3, v5, v7 + 0.5);
      return this.m1005(temp1);
   }

   private boolean m1011(BlockPos pos) {
      double result = (double)Math.min(this.range.getValue(), 4.5F);

      double v2 = result;
      return EventItemUse.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(pos)) <= v2 * v2;
   }

   private int m1014(BlockPos pos) {
      if (this.f839 == null) {
         return 0;
      } else {
         Direction v2 = this.f841.getOpposite();
         int result = pos.getX();

         int v3 = result - this.f839.getX();
         int v4 = pos.getZ() - this.f839.getZ();

         return v3 * v2.getOffsetX() + v4 * v2.getOffsetZ();
      }
   }

   private boolean m1006(BlockPos pos) {
      Block v2 = EventItemUse.world.getBlockState(pos).getBlock();
      if (v2 != Blocks.GRASS_BLOCK && v2 != Blocks.DIRT && v2 != Blocks.COARSE_DIRT) {
         if (v2 != Blocks.PODZOL) {
            return false;
         }

         
      }

      return true;
   }

   private void m997() {
      if (this.f839 == null) {
         this.f838 = AppleFarmer.ol.FIND_SPOT;
      } else {
         BlockState v1 = EventItemUse.world.getBlockState(this.f839);
         if (v1.getBlock() == Blocks.OAK_SAPLING) {
            this.f838 = AppleFarmer.ol.BONEMEAL;
            this.f843 = 0;
         } else if (!v1.isReplaceable()) {

            this.f838 = AppleFarmer.ol.FIND_SPOT;
            this.f843 = 0;
         } else {
            int v2 = this.m1017(Items.OAK_SAPLING);
            if (v2 == -1) {
               ChatUtil.addChatMessage("§c[AppleFarmer] §fNo saplings");
               this.toggle();
            } else if (this.m1002(this.f839.down())) {
               int v3 = EventItemUse.player.getInventory().getSelectedSlot();
               EventItemUse.player.getInventory().setSelectedSlot(v2);
               this.m1001(this.f839.down());
               EventItemUse.player.getInventory().setSelectedSlot(v3);
               this.f838 = AppleFarmer.ol.BONEMEAL;
               this.f843 = 0;
            }
         }
      }
   }

   public AppleFarmer() {
      this.f840 = new ArrayList<>();
      this.f841 = Direction.NORTH;
      this.f842 = null;
      this.f843 = 0;
      this.f844 = 0;
   }

   private boolean m1019() {

      for (int v1 = 9; v1 < 36; v1++) {
         ItemStack v2 = EventItemUse.player.getInventory().getStack(v1);
         if (v2.getItem() == Items.BONE_MEAL) {
            EventItemUse.interactionManager
               .clickSlot(EventItemUse.player.playerScreenHandler.syncId, v1, EventItemUse.player.getInventory().getSelectedSlot(), SlotActionType.SWAP, EventItemUse.player);
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      RotationMode.currentTask = RotationMode.td.IDLE;
      RotationMode.currentPriority = 0;

      RotationMode.targetRotation = null;
      AngleHelper.active = false;
      this.f842 = null;
      super.onDisable();
   }

   private int m1017(Item item) {
      for (int v2 = 0; v2 < 9; v2++) {
         PlayerInventory result = EventItemUse.player.getInventory();

         if (result.getStack(v2).getItem() == item) {
            return v2;
         }
      }

      return -1;
   }

   private void m999() {
      this.f840.clear();
      BlockPos v1 = this.f839;

      for (int v2 = -4; v2 <= 4; v2++) {
         int v3 = -4;

         while (true) {
            int temp1 = 8;

            if (v3 > temp1) {
               break;
            }

            for (int v4 = -4; v4 <= 4; v4++) {
               BlockPos v5 = v1.add(v2, v3, v4);
               BlockState v6 = EventItemUse.world.getBlockState(v5);
               if (this.m1008(v6) && this.m1011(v5)) {
                  this.f840.add(v5);
               }
            }

            v3++;
         }
      }

      boolean result = this.f840.isEmpty();

      if (result) {
         this.f838 = AppleFarmer.ol.PLACE;
      } else {
         this.f840.sort(this::m1012);
         this.f842 = null;

         this.f838 = AppleFarmer.ol.BREAKING;
      }
   }

   private boolean m1002(BlockPos pos) {
      Rotation v2 = this.m1005(this.m1003(pos, Direction.UP));
      RotationMode.update(v2, 65.0F, 65.0F, 65.0F, 65.0F, 2, 20, false);
      Rotation result = new Rotation(EventItemUse.player);

      float v5 = result.getDelta(v2);

      return v5 <= 6.0F;
   }

   private boolean m1008(BlockState state) {
      if (!this.m1009(state)) {

         if (!this.m1010(state)) {
            return false;
         }
      }

      return true;
   }

   private boolean m1009(BlockState state) {
      boolean v4;
      if (state.getBlock() == Blocks.OAK_LOG) {

         v4 = true;
         
      } else {
         v4 = false;
      }

      return v4;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.f838 = AppleFarmer.ol.FIND_SPOT;
      this.f839 = null;
      this.f840.clear();
      this.f842 = null;
      this.f844 = 0;

      if (EventItemUse.player != null) {
         this.f841 = EventItemUse.player.getHorizontalFacing();
      }

      this.f843 = 0;
   }

   private boolean m1010(BlockState state) {
      return state.getBlock() == Blocks.OAK_LEAVES;
   }

   private int m1012(BlockPos first, BlockPos second) {
      BlockState v3 = EventItemUse.world.getBlockState(first);
      BlockState v4 = EventItemUse.world.getBlockState(second);
      int v5 = this.m1013(first, v3);
      int v6 = this.m1013(second, v4);
      if (v5 != v6) {
         return Integer.compare(v5, v6);
      } else if (this.m1009(v3) && this.m1009(v4)) {
         return Integer.compare(first.getY(), second.getY());
      } else {
         int v7 = this.m1014(first);
         int v8 = this.m1014(second);
         if (v7 != v8) {
            return Integer.compare(v8, v7);
         } else {
            int v9 = Integer.compare(first.getY(), second.getY());
            if (v9 != 0) {
               return v9;
            } else {
               double v10 = first.getSquaredDistance(EventItemUse.player.getEntityPos());
               double v12 = second.getSquaredDistance(EventItemUse.player.getEntityPos());
               return Double.compare(v10, v12);
            }
         }
      }
   }

   private void m1001(BlockPos pos) {
      Vec3d v2 = this.m1003(pos, Direction.UP);
      BlockHitResult result = new BlockHitResult(v2, Direction.UP, pos, false);
      BlockHitResult v3 = result;
      EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, v3);

      EventItemUse.player.swingHand(Hand.MAIN_HAND);
   }

   private void m998() {

      if (this.f839 != null) {
         BlockState v1 = EventItemUse.world.getBlockState(this.f839);
         if (this.m1009(v1)) {
            this.f838 = AppleFarmer.ol.SCAN_TREE;
         } else if (v1.isReplaceable()) {
            this.f838 = AppleFarmer.ol.PLACE;
         } else if (v1.getBlock() != Blocks.OAK_SAPLING) {
            this.f838 = AppleFarmer.ol.FIND_SPOT;
         } else {
            int v2 = this.m1017(Items.BONE_MEAL);
            if (v2 == -1) {
               if (!this.m1019()) {
                  ChatUtil.addChatMessage("§c[AppleFarmer] §fNo bone meal");
                  this.toggle();
                  return;
               }

               v2 = EventItemUse.player.getInventory().getSelectedSlot();
            }

            if (this.m1002(this.f839)) {
               int v3 = EventItemUse.player.getInventory().getSelectedSlot();

               EventItemUse.player.getInventory().setSelectedSlot(v2);
               this.m1001(this.f839);
               EventItemUse.player.getInventory().setSelectedSlot(v3);
               this.f843 = 0;
            }
         }
      }
   }

   private void m1018(boolean isAxe) {
      ItemStack v3 = EventItemUse.player.getMainHandStack();
      if (!isAxe || !(v3.getItem() instanceof AxeItem)) {
         if (isAxe || !(v3.getItem() instanceof HoeItem)) {
            int v2 = -1;

            for (int v4 = 0; v4 < 9; v4++) {
               ItemStack v5 = EventItemUse.player.getInventory().getStack(v4);
               if (!v5.isEmpty()) {
                  if (isAxe && v5.getItem() instanceof AxeItem) {
                     v2 = v4;
                     break;
                  }

                  if (!isAxe && v5.getItem() instanceof HoeItem) {
                     v2 = v4;
                     break;
                  }
               }
            }

            if (v2 != -1) {
               PlayerInventory result = EventItemUse.player.getInventory();

               result.setSelectedSlot(v2);
            }
         }
      }
   }

   private void m1000() {
      this.f840.removeIf(pos -> {

         return !this.m1008(EventItemUse.world.getBlockState(pos)) || !this.m1011(pos);
      });
      if (this.f840.isEmpty()) {
         this.f838 = AppleFarmer.ol.PLACE;
         this.f842 = null;
      } else {
         BlockPos v1 = this.m1015();
         if (v1 == null) {
            this.f838 = AppleFarmer.ol.SCAN_TREE;
            this.f842 = null;
            this.f843 = 0;
         } else {
            BlockState v2 = EventItemUse.world.getBlockState(v1);
            BlockHitResult v3 = this.m1016(v1);
            if (v3 == null) {
               this.f842 = null;
            } else {
               boolean v4 = this.m1010(v2);
               boolean v5 = this.m1009(v2);
               if (v5) {
                  this.m1018(true);
               } else if (v4) {
                  this.m1018(false);
               }

               Rotation v6 = this.m1005(v3.getPos());
               RotationMode.update(v6, 65.0F, 65.0F, 65.0F, 65.0F, 2, 20, false);
               if (!(new Rotation(EventItemUse.player).getDelta(v6) > 6.0F)) {

                  if (!v1.equals(this.f842)) {
                     EventItemUse.interactionManager.attackBlock(v1, v3.getSide());
                     this.f842 = v1;
                  } else {
                     EventItemUse.interactionManager.updateBlockBreakingProgress(v1, v3.getSide());
                  }

                  EventItemUse.player.swingHand(Hand.MAIN_HAND);
               }
            }
         }
      }
   }

   private void m996() {
      this.f841 = EventItemUse.player.getHorizontalFacing();
      BlockPos v1 = EventItemUse.player.getBlockPos();
      BlockPos v2 = v1.offset(this.f841);
      BlockPos v3 = v1.offset(this.f841, 2);
      BlockState v4 = EventItemUse.world.getBlockState(v3);
      if (this.m1007(v2) && this.m1007(v2.up())) {
         if (v4.getBlock() == Blocks.OAK_SAPLING) {
            this.f839 = v3;

            this.f838 = AppleFarmer.ol.BONEMEAL;
            this.f843 = 0;
         } else if (this.m1009(v4)) {
            this.f839 = v3;
            this.f838 = AppleFarmer.ol.SCAN_TREE;
            this.f843 = 0;
         } else {
            BlockPos v5 = v3.down();
            if (this.m1006(v5) && v4.isReplaceable()) {
               this.f839 = v5.up();
               this.f838 = AppleFarmer.ol.PLACE;
            } else {
               ChatUtil.addChatMessage(
                  "§c[AppleFarmer] §fStand facing the planting spot: dirt must be one block ahead of you"
               );
               this.toggle();
            }

            this.f843 = 0;
         }
      } else {
         ChatUtil.addChatMessage(
            "§c[AppleFarmer] §fThere must be a free block between you and the planting spot"
         );
         this.toggle();
         this.f843 = 0;
      }
   }

   private void m1020() {
      for (int v1 = 0; v1 < 9; v1++) {
         ItemStack v2 = EventItemUse.player.getInventory().getStack(v1);
         boolean v3 = v2.getItem() == Items.BONE_MEAL || v2.getItem() == Items.OAK_SAPLING;
         if (v3 && v2.getCount() < 64) {
            int v5 = v2.getCount();
            int v6 = 0;
            int v4 = -1;

            while (v6 < 36) {
               ItemStack v7 = EventItemUse.player.getInventory().getStack(v6);
               if (v7.getItem() == v2.getItem() && v7.getCount() > v5) {
                  v4 = v6;
                  v5 = v7.getCount();
                  if (v5 == 64) {
                     break;
                  }
               }

               v6++;
               
            }

            if (v4 != -1) {

               EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, v4, v1, SlotActionType.SWAP, EventItemUse.player);
               this.f844 = 0;
               return;
            }
         }
      }
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         this.f844++;
         if (this.f844 > 4) {
            this.m1020();
            this.f844 = 0;
         }

         this.f843++;
         if (this.f838 == AppleFarmer.ol.BREAKING || this.f843 >= 2) {
            switch (this.f838) {
               case SCAN_TREE:
                  this.m996();
                  break;
               case BONEMEAL:
                  this.m997();
                  break;
               case PLACE:
                  this.m998();
                  break;
               case BREAKING:
                  this.m999();
                  break;
               case FIND_SPOT:
                  this.m1000();
            }
         }
      }
   }

   private Rotation m1005(Vec3d target) {
      if (EventItemUse.player == null) {
         Rotation v17 = new Rotation(0.0F, 0.0F);

         return v17;
      } else {
         Vec3d v2 = EventItemUse.player.getEyePos();
         double v3 = target.x - v2.x;

         double v5 = target.y - v2.y;
         double v7 = target.z - v2.z;
         double v16 = v3 * v3 + v7 * v7;

         double v9 = Math.sqrt(v16);
         float v11 = (float)Math.toDegrees(Math.atan2(-v3, v7));
         float v12 = (float)(-Math.toDegrees(Math.atan2(v5, v9)));
         return new Rotation(v11, v12);
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum ol {
      SCAN_TREE,
      BONEMEAL,
      PLACE,
      BREAKING,
      FIND_SPOT;
   }
}
