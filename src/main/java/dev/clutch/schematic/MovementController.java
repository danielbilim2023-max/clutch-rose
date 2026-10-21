package dev.clutch.schematic;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/**
 * Go 3 path executor.
 *
 * <p>Walks a {@link PathFinder} node list using <b>vanilla input only</b>: it presses the
 * real movement key bindings ({@code forwardKey}, {@code jumpKey}, and explicitly releases
 * back/left/right/sneak/sprint) and turns the player smoothly toward the next node. No
 * teleporting, no velocity writes, no packet spoofing, no speed or jump modifiers.</p>
 *
 * <p><b>Why key bindings and not {@code player.input}?</b> In 1.21.11 {@code Input} exposes
 * a public {@code playerInput} record, but {@code KeyboardInput.tick()} rebuilds that record
 * from the bindings at the start of every player tick and immediately overwrites anything a
 * mod wrote. Setting the bindings is therefore the only way the vanilla input path actually
 * sees the input, and it is exactly what the bundled {@code SpawnerProtect} module does.</p>
 *
 * <p><b>Stop conditions:</b> the final node is reached (feet block equals the node and the
 * player is within 0.35 of its centre), the tick limit expires, no horizontal progress for
 * 20 ticks twice (after one jump attempt), a screen is opened, or the caller calls
 * {@link #stop(MinecraftClient)}. Keys are released on every exit path, including the
 * paused (screen open) state.</p>
 */
@Environment(EnvType.CLIENT)
public final class MovementController {
   /** Result of one {@link #tick(MinecraftClient)} call. */
   public enum Result {
      /** Still walking (also returned while a screen is open; the controller stays parked). */
      RUNNING,
      /** Final node reached. Keys are already released. */
      REACHED,
      /** No progress after the jump attempt; the caller should re-path. */
      STUCK,
      /** Invalid state, timeout or missing player. Keys are already released. */
      FAILED
   }

   private static final double NODE_RADIUS = 0.35;
   private static final double NODE_RADIUS_SQ = NODE_RADIUS * NODE_RADIUS;
   private static final double ARRIVE_RADIUS_SQ = 0.6 * 0.6;
   private static final double PROGRESS_EPSILON = 0.02;
   private static final int NO_PROGRESS_TICKS = 20;
   private static final int STUCK_JUMP_TICKS = 10;
   private static final int JUMP_TICKS = 12;
   private static final int MIN_TICK_LIMIT = 200;
   private static final int TICKS_PER_NODE = 40;
   private static final float MAX_TURN_PER_TICK = 15.0F;
   private static final float FORWARD_ANGLE = 60.0F;
   private static final double LOOK_AHEAD_DISTANCE = 0.6;

   private List<BlockPos> path = List.of();
   private int index;
   private int ticks;
   private int tickLimit;
   private int noProgressTicks;
   private int jumpTicks;
   private boolean jumpAttempted;
   private boolean active;
   private Vec3d lastPos;
   private BlockPos destination;
   private String failure = "";

   public MovementController() {
   }

   /** Starts executing {@code path} (start node excluded). No-op for null/empty paths. */
   public void setPath(List<BlockPos> path) {
      this.releaseKeys();
      List<BlockPos> copy = new ArrayList<>();
      if (path != null) {
         for (BlockPos pos : path) {
            if (pos != null) copy.add(pos.toImmutable());
         }
      }
      this.path = List.copyOf(copy);
      this.index = 0;
      this.ticks = 0;
      this.noProgressTicks = 0;
      this.jumpTicks = 0;
      this.jumpAttempted = false;
      this.lastPos = null;
      this.failure = "";
      this.destination = this.path.isEmpty() ? null : this.path.get(this.path.size() - 1);
      this.tickLimit = Math.max(MIN_TICK_LIMIT, this.path.size() * TICKS_PER_NODE);
      this.active = !this.path.isEmpty();
   }

   public boolean isActive() {
      return this.active;
   }

   public int pathLength() {
      return this.path.size();
   }

   public int nodeIndex() {
      return this.index;
   }

   public BlockPos destination() {
      return this.destination;
   }

   public String failure() {
      return this.failure;
   }

   public int ticks() {
      return this.ticks;
   }

   /** Releases keys but keeps the remaining path so travel can resume after a screen closes. */
   public void pause(MinecraftClient client) {
      this.releaseKeys(client);
   }

   /** Stops and releases every key; the path is cleared. */
   public void stop(MinecraftClient client) {
      this.releaseKeys(client);
      this.active = false;
      this.path = List.of();
      this.index = 0;
      this.destination = null;
      this.lastPos = null;
      this.noProgressTicks = 0;
      this.jumpTicks = 0;
      this.jumpAttempted = false;
      this.jumpTicks = 0;
   }

   public Result tick(MinecraftClient client) {
      if (!this.active) return Result.FAILED;

      ClientPlayerEntity player = client == null ? null : client.player;
      if (player == null || client.world == null) {
         this.fail(client, "no player");
         return Result.FAILED;
      }
      if (player.isRemoved() || player.isDead()) {
         this.fail(client, "player unavailable");
         return Result.FAILED;
      }

      // Never move while a GUI is open. Keep the path and all progress.
      if (client.currentScreen != null) {
         this.releaseKeys(client);
         return Result.RUNNING;
      }

      if (this.ticks++ >= this.tickLimit) {
         this.fail(client, "timeout after " + this.tickLimit + " ticks");
         return Result.FAILED;
      }

      // Advance over nodes we already occupy.
      while (this.index < this.path.size() && this.arrived(player, this.path.get(this.index))) {
         this.index++;
         this.noProgressTicks = 0;
         this.jumpAttempted = false;
         this.lastPos = player.getEntityPos();
      }
      if (this.index >= this.path.size()) {
         this.stop(client);
         return Result.REACHED;
      }

      BlockPos node = this.path.get(this.index);
      Vec3d target = new Vec3d(node.getX() + 0.5, node.getY(), node.getZ() + 0.5);
      Vec3d eyes = player.getEntityPos();
      double dx = target.x - eyes.x;
      double dz = target.z - eyes.z;
      double horizontal = Math.sqrt(dx * dx + dz * dz);

      // Aim at the node, or at the next one when already close, to avoid stopping at corners.
      BlockPos aimNode = node;
      if (horizontal < LOOK_AHEAD_DISTANCE && this.index + 1 < this.path.size()) {
         aimNode = this.path.get(this.index + 1);
      }
      double aimX = aimNode.getX() + 0.5;
      double aimZ = aimNode.getZ() + 0.5;
      float desiredYaw = (float) Math.toDegrees(Math.atan2(-(aimX - eyes.x), aimZ - eyes.z));
      float yaw = player.getYaw();
      float delta = MathHelper.wrapDegrees(desiredYaw - yaw);
      float step = MathHelper.clamp(delta, -MAX_TURN_PER_TICK, MAX_TURN_PER_TICK);
      if (Math.abs(delta) > 0.01F) {
         player.setYaw(yaw + step);
      }

      BlockPos feet = player.getBlockPos();
      BlockState feetState = client.world.getBlockState(feet);
      BlockState headState = client.world.getBlockState(feet.up());
      boolean inWater = player.isTouchingWater();
      boolean climbing = PathFinder.isClimbable(feetState) || PathFinder.isClimbable(headState);
      boolean higher = node.getY() > eyes.y + 0.5;
      boolean lower = node.getY() < eyes.y - 0.5;
      boolean forward = Math.abs(delta) <= FORWARD_ANGLE;

      boolean jump = false;
      if (inWater) {
         // Hold jump to swim up, keep forward to move through the water.
         jump = true;
      } else if (climbing) {
         // Ladder/vine: forward + jump climbs the column.
         jump = higher || player.horizontalCollision;
      } else if (this.jumpTicks > 0) {
         this.jumpTicks--;
         jump = true;
      } else if (higher && (player.isOnGround() || player.horizontalCollision)) {
         this.jumpTicks = JUMP_TICKS;
         jump = true;
      } else if (!lower && player.horizontalCollision && player.isOnGround()) {
         // A lip or a full block the path dismissed as walkable: hop over it once.
         this.jumpTicks = JUMP_TICKS;
         jump = true;
      }

      this.applyInput(client, forward, jump);

      // Progress watchdog. Only counts while we are actually trying to move forward.
      Vec3d current = player.getEntityPos();
      if (forward) {
         if (this.lastPos == null) {
            this.lastPos = current;
            this.noProgressTicks = 0;
         } else if (current.squaredDistanceTo(this.lastPos) < PROGRESS_EPSILON * PROGRESS_EPSILON) {
            this.noProgressTicks++;
         } else {
            this.lastPos = current;
            this.noProgressTicks = 0;
         }
      } else {
         this.lastPos = current;
         this.noProgressTicks = 0;
      }

      if (this.noProgressTicks >= NO_PROGRESS_TICKS) {
         if (!this.jumpAttempted) {
            // First anti-stuck action: jump once and give it a full window.
            this.jumpAttempted = true;
            this.jumpTicks = STUCK_JUMP_TICKS;
            this.noProgressTicks = 0;
            this.lastPos = current;
         } else {
            this.fail(client, "no progress");
            return Result.STUCK;
         }
      }

      return Result.RUNNING;
   }

   private boolean arrived(ClientPlayerEntity player, BlockPos node) {
      if (node == null) return true;
      BlockPos feet = player.getBlockPos();
      if (feet.equals(node)) return true;
      double dx = player.getX() - (node.getX() + 0.5);
      double dz = player.getZ() - (node.getZ() + 0.5);
      double dy = player.getY() - node.getY();
      return dx * dx + dz * dz <= NODE_RADIUS_SQ && dy >= -0.35 && dy <= 1.0;
   }

   /** Applies vanilla key state; every key not explicitly wanted is released. */
   private void applyInput(MinecraftClient client, boolean forward, boolean jump) {
      if (client == null || client.options == null) return;
      client.options.forwardKey.setPressed(forward);
      client.options.jumpKey.setPressed(jump);
      client.options.backKey.setPressed(false);
      client.options.leftKey.setPressed(false);
      client.options.rightKey.setPressed(false);
      client.options.sneakKey.setPressed(false);
      client.options.sprintKey.setPressed(false);
   }

   private void fail(MinecraftClient client, String reason) {
      this.failure = reason == null ? "" : reason;
      this.stop(client);
   }

   private void releaseKeys() {
      this.releaseKeys(MinecraftClient.getInstance());
   }

   private void releaseKeys(MinecraftClient client) {
      if (client == null || client.options == null) return;
      client.options.forwardKey.setPressed(false);
      client.options.backKey.setPressed(false);
      client.options.leftKey.setPressed(false);
      client.options.rightKey.setPressed(false);
      client.options.jumpKey.setPressed(false);
      client.options.sneakKey.setPressed(false);
      client.options.sprintKey.setPressed(false);
   }
}
