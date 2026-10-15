package dev.clutch.module.impl.misc;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Placement Optimizer",
   desc = "Centers block and crystal placement clicks on valid target faces",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public final class PlacementOptimizer extends Module {
   private final BooleanSetting optimizeBlocks = new BooleanSetting(this, "Block placements", true);
   private final BooleanSetting optimizeCrystals = new BooleanSetting(this, "Crystal placements", true);
   private final SliderSetting centerPull = new SliderSetting(this, "Center pull (%)", 100.0F, 0.0F, 100.0F, 5.0F);

   public BlockHitResult optimizeHit(Hand hand, BlockHitResult original) {
      if (!this.isEnabled() || EventItemUse.player == null || EventItemUse.world == null
         || EventItemUse.currentScreen != null || original.getType() != HitResult.Type.BLOCK) {
         return original;
      }

      ItemStack stack = EventItemUse.player.getStackInHand(hand);
      BlockPos pos = original.getBlockPos();
      BlockState state = EventItemUse.world.getBlockState(pos);
      Vec3d target;
      if (stack.isOf(Items.END_CRYSTAL)) {
         if (!this.optimizeCrystals.getValue() || original.getSide() != Direction.UP
            || (!state.isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.BEDROCK))
            || !EventItemUse.world.getBlockState(pos.up()).isAir()
            || !EventItemUse.world.getBlockState(pos.up(2)).isAir()) {
            return original;
         }
         Box crystalVolume = new Box(pos.getX(), pos.getY() + 1.0, pos.getZ(),
            pos.getX() + 1.0, pos.getY() + 3.0, pos.getZ() + 1.0);
         if (!EventItemUse.world.getOtherEntities(EventItemUse.player, crystalVolume).isEmpty()) {
            return original;
         }
         target = new Vec3d(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5);
      } else if (stack.getItem() instanceof BlockItem) {
         if (!this.optimizeBlocks.getValue()) {
            return original;
         }
         target = this.getFaceCenter(state.getOutlineShape(EventItemUse.world, pos), pos,
            original.getSide(), original.getPos());
         if (target == null) {
            return original;
         }
      } else {
         return original;
      }

      float pull = this.centerPull.getValue() / 100.0F;
      if (pull <= 0.0F) {
         return original;
      }

      Vec3d eye = EventItemUse.player.getEyePos();
      Vec3d optimized = this.findValidPoint(original, target, eye, pull, pos);
      if (optimized == null) {
         return original;
      }

      return new BlockHitResult(optimized, original.getSide(), pos, original.isInsideBlock());
   }

   private Vec3d getFaceCenter(VoxelShape shape, BlockPos pos, Direction side, Vec3d original) {
      if (shape.isEmpty()) {
         return null;
      }

      Box bounds = shape.getBoundingBox();
      Vec3d best = null;
      double bestDistance = Double.MAX_VALUE;
      for (Box part : shape.getBoundingBoxes()) {
         if (!this.isOuterFace(part, bounds, side)) {
            continue;
         }
         Vec3d center = this.pointOnFace(part, pos, side, 0.5, 0.5);
         double distance = center.squaredDistanceTo(original);
         if (distance < bestDistance) {
            best = center;
            bestDistance = distance;
         }
      }
      return best;
   }

   private boolean isOuterFace(Box part, Box bounds, Direction side) {
      double epsilon = 1.0E-6;
      return switch (side) {
         case DOWN -> Math.abs(part.minY - bounds.minY) < epsilon;
         case UP -> Math.abs(part.maxY - bounds.maxY) < epsilon;
         case NORTH -> Math.abs(part.minZ - bounds.minZ) < epsilon;
         case SOUTH -> Math.abs(part.maxZ - bounds.maxZ) < epsilon;
         case WEST -> Math.abs(part.minX - bounds.minX) < epsilon;
         case EAST -> Math.abs(part.maxX - bounds.maxX) < epsilon;
      };
   }

   private Vec3d pointOnFace(Box part, BlockPos pos, Direction side, double u, double v) {
      double x = pos.getX();
      double y = pos.getY();
      double z = pos.getZ();
      return switch (side) {
         case DOWN -> new Vec3d(x + part.minX + (part.maxX - part.minX) * u, y + part.minY,
            z + part.minZ + (part.maxZ - part.minZ) * v);
         case UP -> new Vec3d(x + part.minX + (part.maxX - part.minX) * u, y + part.maxY,
            z + part.minZ + (part.maxZ - part.minZ) * v);
         case NORTH -> new Vec3d(x + part.minX + (part.maxX - part.minX) * u,
            y + part.minY + (part.maxY - part.minY) * v, z + part.minZ);
         case SOUTH -> new Vec3d(x + part.minX + (part.maxX - part.minX) * u,
            y + part.minY + (part.maxY - part.minY) * v, z + part.maxZ);
         case WEST -> new Vec3d(x + part.minX,
            y + part.minY + (part.maxY - part.minY) * v, z + part.minZ + (part.maxZ - part.minZ) * u);
         case EAST -> new Vec3d(x + part.maxX,
            y + part.minY + (part.maxY - part.minY) * v, z + part.minZ + (part.maxZ - part.minZ) * u);
      };
   }

   private Vec3d findValidPoint(BlockHitResult original, Vec3d target, Vec3d eye,
      double maxPull, BlockPos pos) {
      for (int step = 16; step >= 1; step--) {
         Vec3d candidate = this.pullWithinReach(
            original.getPos(), target, eye, maxPull * step / 16.0
         );
         if (candidate.squaredDistanceTo(original.getPos()) >= 1.0E-8
            && this.rayHitsSameFace(eye, candidate, pos, original.getSide())) {
            return candidate;
         }
      }
      return null;
   }

   private Vec3d pullWithinReach(Vec3d from, Vec3d to, Vec3d eye, double maxPull) {
      double maxDistance = EventItemUse.player.getBlockInteractionRange() - 0.01;
      Vec3d fullPull = this.lerp(from, to, maxPull);
      if (eye.distanceTo(fullPull) <= maxDistance) {
         return fullPull;
      }

      double low = 0.0;
      double high = maxPull;
      for (int i = 0; i < 12; i++) {
         double middle = (low + high) * 0.5;
         Vec3d candidate = this.lerp(from, to, middle);
         if (eye.distanceTo(candidate) <= maxDistance) {
            low = middle;
         } else {
            high = middle;
         }
      }
      return this.lerp(from, to, low);
   }

   private Vec3d lerp(Vec3d from, Vec3d to, double amount) {
      return new Vec3d(
         from.x + (to.x - from.x) * amount,
         from.y + (to.y - from.y) * amount,
         from.z + (to.z - from.z) * amount
      );
   }

   private boolean rayHitsSameFace(Vec3d eye, Vec3d point, BlockPos pos, Direction side) {
      Vec3d inset = point.subtract(
         side.getOffsetX() * 0.001,
         side.getOffsetY() * 0.001,
         side.getOffsetZ() * 0.001
      );
      BlockHitResult trace = EventItemUse.world.raycast(new RaycastContext(
         eye, inset, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, EventItemUse.player
      ));
      return trace.getType() == HitResult.Type.BLOCK
         && trace.getBlockPos().equals(pos)
         && trace.getSide() == side;
   }
}
