package dev.clutch.schematic;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

/**
 * Go 3 terrain pathfinder: A* over block positions a vanilla player can stand in.
 *
 * <p><b>Nodes.</b> A node is the <em>feet</em> block of a two-block column. A node is
 * standable when:</p>
 * <ul>
 *   <li>both the feet block and the head block are passable (empty collision shape),</li>
 *   <li>neither block is in the hazard set (lava, fire, soul fire, cactus, magma, powder
 *       snow, campfire, soul campfire, wither rose, cobweb, sweet berry bush, portals),</li>
 *   <li>there is solid support below (collision shape reaching at least 0.9 of the block
 *       height, so full blocks, paths/farmland/soul sand and top slabs qualify while
 *       carpets and bottom slabs do not), <b>or</b> the column is climbable
 *       ({@link BlockTags#CLIMBABLE}, i.e. ladders/vines/scaffolding), <b>or</b> the feet
 *       block is water (swim column).</li>
 * </ul>
 *
 * <p><b>Neighbours</b> (conservative, no sprint-jumps, no parkour):</p>
 * <ul>
 *   <li>walk N/E/S/W - cost 1,</li>
 *   <li>step up one block - cost 1.5, requires headroom above the current column,</li>
 *   <li>fall 1..3 blocks - cost 1 + 0.3 per block fallen, only when the air column below
 *       is clear,</li>
 *   <li>jump a one-block gap - cost 2.5, only with clear air in the gap and a supported
 *       landing at the same Y,</li>
 *   <li>climb up/down a ladder or vine column - cost 1,</li>
 *   <li>move into/up water - cost 3.</li>
 * </ul>
 *
 * <p>Search is bounded by {@link #MAX_NODES} expansions and by a caller-supplied maximum
 * path length. Ties are broken by insertion order (the neighbour order is fixed), so the
 * same world always yields the same path. This class is stateless and safe to call from
 * the client thread only.</p>
 */
@Environment(EnvType.CLIENT)
public final class PathFinder {
   public static final int MAX_NODES = 20_000;
   /** Cost budget used when the caller does not care about the path length. */
   public static final int DEFAULT_MAX_LENGTH = 512;

   private static final double WALK_COST = 1.0;
   private static final double STEP_UP_COST = 1.5;
   private static final double FALL_COST = 1.0;
   private static final double FALL_PER_BLOCK = 0.3;
   private static final double GAP_JUMP_COST = 2.5;
   private static final double CLIMB_COST = 1.0;
   private static final double WATER_COST = 3.0;
   private static final int MAX_FALL = 3;

   /** Fixed neighbour order keeps the search deterministic. */
   private static final Direction[] DIRECTIONS = {
      Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST
   };

   /**
    * The hard no-go list. Blocks that kill, trap or teleport a walking player are never
    * treated as passable, so they can never appear on a path.
    */
   private static final Set<net.minecraft.block.Block> HAZARDS = Set.of(
      Blocks.LAVA,
      Blocks.FIRE,
      Blocks.SOUL_FIRE,
      Blocks.CACTUS,
      Blocks.MAGMA_BLOCK,
      Blocks.POWDER_SNOW,
      Blocks.CAMPFIRE,
      Blocks.SOUL_CAMPFIRE,
      Blocks.WITHER_ROSE,
      Blocks.COBWEB,
      Blocks.SWEET_BERRY_BUSH,
      Blocks.NETHER_PORTAL,
      Blocks.END_PORTAL,
      Blocks.END_GATEWAY
   );

   /**
    * Heuristic weight. 1.0 is the euclidean distance, which never overestimates the
    * conservative move costs above, so A* stays optimal.
    */
   private static final double HEURISTIC_WEIGHT = 1.0;

   public PathFinder() {
   }

   /** A successful search: the goal that was reached plus the node list (start excluded). */
   public record Path(BlockPos goal, List<BlockPos> nodes, int expanded) {
      public Path {
         nodes = List.copyOf(nodes);
      }

      public int length() {
         return this.nodes.size();
      }

      public BlockPos destination() {
         return this.nodes.isEmpty() ? this.goal : this.nodes.get(this.nodes.size() - 1);
      }
   }

   // ------------------------------------------------------------------ standability

   /** True when a vanilla player can stand with their feet inside {@code feet}. */
   public static boolean canStand(World world, BlockPos feet) {
      if (world == null || feet == null) return false;
      if (!world.isInBuildLimit(feet) || !world.isInBuildLimit(feet.up())) return false;
      if (!isChunkLoaded(world, feet)) return false;

      BlockState lower = world.getBlockState(feet);
      BlockState upper = world.getBlockState(feet.up());
      if (isHazard(lower) || isHazard(upper)) return false;
      if (!isPassable(world, feet, lower) || !isPassable(world, feet.up(), upper)) return false;

      // Ladders, vines and scaffolding: hold on without floor support.
      if (isClimbable(lower) || isClimbable(upper)) return true;
      // Water column: swim node, no floor needed.
      if (isWater(world, feet)) return true;
      return isSupport(world, feet.down());
   }

   /** True when the block is one of the hard hazards that must never be entered. */
   public static boolean isHazard(BlockState state) {
      if (state == null) return true;
      return HAZARDS.contains(state.getBlock());
   }

   /** Solid floor check: enough collision on the up-face to stand on. */
   public static boolean isSupport(World world, BlockPos below) {
      BlockState state = world.getBlockState(below);
      if (isHazard(state)) return false;
      FluidState fluid = state.getFluidState();
      if (!fluid.isEmpty() && !fluid.isOf(Fluids.WATER)) return false;
      VoxelShape shape = state.getCollisionShape(world, below);
      if (shape.isEmpty()) return false;
      return shape.getMax(Direction.Axis.Y) >= 0.9;
   }

   public static boolean isClimbable(BlockState state) {
      return state != null && state.isIn(BlockTags.CLIMBABLE);
   }

   public static boolean isWater(World world, BlockPos pos) {
      FluidState fluid = world.getFluidState(pos);
      return !fluid.isEmpty() && fluid.isOf(Fluids.WATER);
   }

   private static boolean isPassable(World world, BlockPos pos, BlockState state) {
      if (isHazard(state)) return false;
      return state.getCollisionShape(world, pos).isEmpty();
   }

   /**
    * Resolves the node the player is currently in, tolerating a one-block offset (standing
    * on a slab or having just stepped up). Returns {@code null} when nothing nearby is
    * standable, which makes travel fail instead of guessing.
    */
   public static BlockPos standNode(World world, BlockPos near) {
      if (world == null || near == null) return null;
      if (canStand(world, near)) return near.toImmutable();
      if (canStand(world, near.down())) return near.down().toImmutable();
      if (canStand(world, near.up())) return near.up().toImmutable();
      BlockPos north = near.north();
      if (canStand(world, north)) return north.toImmutable();
      BlockPos south = near.south();
      if (canStand(world, south)) return south.toImmutable();
      BlockPos west = near.west();
      if (canStand(world, west)) return west.toImmutable();
      BlockPos east = near.east();
      if (canStand(world, east)) return east.toImmutable();
      return null;
   }

   /**
    * Checks that the block can be seen from a candidate standing spot: the ray from the
    * candidate's eye to the target centre must not be stopped by an unrelated block. The
    * actual click face is still re-validated by the builder's placement planner; this is
    * only a cheap filter for candidate spots.
    */
   public static boolean hasLineOfSight(World world, BlockPos feet, BlockPos target) {
      if (world == null || feet == null || target == null) return false;
      Vec3d eye = new Vec3d(feet.getX() + 0.5, feet.getY() + 1.62, feet.getZ() + 0.5);
      Vec3d center = Vec3d.ofCenter(target);
      try {
         var hit = world.raycast(new net.minecraft.world.RaycastContext(
            eye, center,
            net.minecraft.world.RaycastContext.ShapeType.COLLIDER,
            net.minecraft.world.RaycastContext.FluidHandling.NONE,
            net.minecraft.block.ShapeContext.absent()));
         if (hit.getType() == net.minecraft.util.hit.HitResult.Type.MISS) return true;
         BlockPos hitPos = hit.getBlockPos();
         if (hitPos.equals(target)) return true;
         return hitPos.getManhattanDistance(target) <= 1;
      } catch (RuntimeException exception) {
         return false;
      }
   }

   // ------------------------------------------------------------------ search

   /** Shortest path to one goal, or {@code null} when unreachable within the limits. */
   public List<BlockPos> findPath(World world, BlockPos start, BlockPos goal,
                                  int maxNodes, int maxLength) {
      if (goal == null) return null;
      Path result = findPath(world, start, List.of(goal), maxNodes, maxLength);
      return result == null ? null : result.nodes();
   }

   /**
    * Shortest path to any of {@code goals}. The heuristic is the minimum distance to any
    * goal, so the first goal popped from the open set has the cheapest path.
    */
   public Path findPath(World world, BlockPos start, Collection<BlockPos> goals,
                        int maxNodes, int maxLength) {
      if (world == null || start == null || goals == null || goals.isEmpty()) return null;
      Set<BlockPos> targets = new HashSet<>();
      for (BlockPos goal : goals) {
         if (goal != null) targets.add(goal.toImmutable());
      }
      if (targets.isEmpty()) return null;
      if (!canStand(world, start)) {
         BlockPos resolved = standNode(world, start);
         if (resolved == null) return null;
         start = resolved;
      }
      if (targets.contains(start)) {
         return new Path(start, List.of(), 0);
      }

      int nodeLimit = maxNodes <= 0 ? MAX_NODES : Math.min(maxNodes, MAX_NODES);
      int lengthLimit = maxLength <= 0 ? DEFAULT_MAX_LENGTH : maxLength;

      Map<BlockPos, Double> best = new HashMap<>();
      Map<BlockPos, BlockPos> cameFrom = new HashMap<>();
      PriorityQueue<Step> open = new PriorityQueue<>();
      long sequence = 0L;
      BlockPos begin = start.toImmutable();
      best.put(begin, 0.0);
      open.add(new Step(begin, 0.0, heuristic(begin, targets), sequence++));

      int expanded = 0;
      while (!open.isEmpty()) {
         Step current = open.poll();
         Double known = best.get(current.pos);
         if (known == null || current.g > known + 1.0E-9) continue;
         if (expanded++ >= nodeLimit) return null;
         if (targets.contains(current.pos)) {
            List<BlockPos> nodes = reconstruct(cameFrom, begin, current.pos);
            if (nodes.size() > lengthLimit) return null;
            return new Path(current.pos, nodes, expanded);
         }

         for (Move move : neighbours(world, current.pos)) {
            double tentative = current.g + move.cost();
            Double previous = best.get(move.pos);
            if (previous != null && tentative >= previous - 1.0E-9) continue;
            best.put(move.pos, tentative);
            cameFrom.put(move.pos, current.pos);
            open.add(new Step(move.pos, tentative, tentative + heuristic(move.pos, targets), sequence++));
         }
      }
      return null;
   }

   private static List<BlockPos> reconstruct(Map<BlockPos, BlockPos> cameFrom, BlockPos start, BlockPos end) {
      List<BlockPos> reversed = new ArrayList<>();
      BlockPos cursor = end;
      int guard = 0;
      while (cursor != null && !cursor.equals(start) && guard++ <= MAX_NODES) {
         reversed.add(cursor);
         cursor = cameFrom.get(cursor);
      }
      Collections.reverse(reversed);
      return reversed;
   }

   private static double heuristic(BlockPos from, Set<BlockPos> targets) {
      double best = Double.MAX_VALUE;
      for (BlockPos target : targets) {
         double dx = target.getX() - from.getX();
         double dy = target.getY() - from.getY();
         double dz = target.getZ() - from.getZ();
         double distance = Math.sqrt(dx * dx + dy * dy + dz * dz) * HEURISTIC_WEIGHT;
         if (distance < best) best = distance;
      }
      return best == Double.MAX_VALUE ? 0.0 : best;
   }

   private static List<Move> neighbours(World world, BlockPos pos) {
      List<Move> moves = new ArrayList<>(16);
      boolean climbing = isClimbable(world.getBlockState(pos)) || isClimbable(world.getBlockState(pos.up()));
      boolean inWater = isWater(world, pos);

      for (Direction direction : DIRECTIONS) {
         BlockPos side = pos.offset(direction);

         // 1) walk straight ahead.
         if (canStand(world, side)) {
            moves.add(new Move(side, inWater || isWater(world, side) ? WATER_COST : WALK_COST));
         }

         // 2) step up one block (needs headroom over the current column).
         BlockPos up = side.up();
         if (isPassable(world, pos.up(2), world.getBlockState(pos.up(2))) && canStand(world, up)) {
            moves.add(new Move(up, inWater ? WATER_COST : STEP_UP_COST));
         }

         // 3) fall down 1..3 blocks.
         boolean clear = isPassable(world, side, world.getBlockState(side))
            && isPassable(world, side.up(), world.getBlockState(side.up()));
         for (int drop = 1; drop <= MAX_FALL && clear; drop++) {
            BlockPos landing = side.down(drop);
            if (canStand(world, landing)) {
               double cost = FALL_COST + FALL_PER_BLOCK * drop;
               moves.add(new Move(landing, isWater(world, landing) ? WATER_COST : cost));
            }
            // Opening the next block down must be possible for a deeper fall.
            clear = isPassable(world, landing, world.getBlockState(landing))
               && isPassable(world, landing.up(), world.getBlockState(landing.up()));
         }

         // 4) jump a one-block gap with a supported landing.
         BlockPos gap = side;
         BlockPos landing = side.offset(direction);
         if (canStand(world, landing)
            && isPassable(world, gap, world.getBlockState(gap))
            && isPassable(world, gap.up(), world.getBlockState(gap.up()))) {
            moves.add(new Move(landing, isWater(world, landing) ? WATER_COST : GAP_JUMP_COST));
         }
      }

      // 5) climb ladders/vines up and down the same column.
      if (climbing || inWater) {
         BlockPos up = pos.up();
         if (canStand(world, up)) {
            moves.add(new Move(up, inWater ? WATER_COST : CLIMB_COST));
         }
      }
      if (climbing) {
         BlockPos down = pos.down();
         if (canStand(world, down)) {
            moves.add(new Move(down, CLIMB_COST));
         }
      }

      return moves;
   }

   private static boolean isChunkLoaded(World world, BlockPos pos) {
      try {
         return world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4);
      } catch (RuntimeException exception) {
         return false;
      }
   }

   private record Move(BlockPos pos, double cost) {
   }

   private static final class Step implements Comparable<Step> {
      private final BlockPos pos;
      private final double g;
      private final double f;
      private final long order;

      private Step(BlockPos pos, double g, double f, long order) {
         this.pos = pos;
         this.g = g;
         this.f = f;
         this.order = order;
      }

      @Override
      public int compareTo(Step other) {
         int byScore = Double.compare(this.f, other.f);
         if (byScore != 0) return byScore;
         // Deterministic tie-break: lower absolute Y, then X, then Z, then insertion order.
         int byY = Integer.compare(this.pos.getY(), other.pos.getY());
         if (byY != 0) return byY;
         int byX = Integer.compare(this.pos.getX(), other.pos.getX());
         if (byX != 0) return byX;
         int byZ = Integer.compare(this.pos.getZ(), other.pos.getZ());
         if (byZ != 0) return byZ;
         return Long.compare(this.order, other.order);
      }
   }
}
