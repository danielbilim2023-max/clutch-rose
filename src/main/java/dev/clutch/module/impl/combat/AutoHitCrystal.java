package dev.clutch.module.impl.combat;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Auto Hit Crystal",
   desc = "Automatically attacks end crystals you place",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public final class AutoHitCrystal extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/AutoHitCrystal");
   private static final int MAX_PENDING_PLACEMENTS = 8;
   private static final long PLACEMENT_TIMEOUT_MS = 8000L;
   private static final long ATTACK_RETRY_GUARD_MS = 600L;

   private final SliderSetting range = new SliderSetting(this, "Range", 4.0F, 2.0F, 6.0F, 0.25F);
   private final SliderSetting attackDelay = new SliderSetting(this, "Attack delay (ms)", 0.0F, 0.0F, 500.0F, 25.0F);
   private final BooleanSetting visibleOnly = new BooleanSetting(this, "Visible only", true);
   private final BooleanSetting placedOnly = new BooleanSetting(this, "Only crystals I place", true);

   private final ArrayDeque<PendingPlacement> pendingPlacements = new ArrayDeque<>();
   private final Map<UUID, Long> attackedCrystals = new HashMap<>();
   private long nextAttackAt;

   @Override
   protected void onEnable() {
      this.pendingPlacements.clear();
      this.attackedCrystals.clear();
      this.nextAttackAt = 0L;
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.pendingPlacements.clear();
      this.attackedCrystals.clear();
      this.nextAttackAt = 0L;
      super.onDisable();
   }

   public void onBlockInteraction(Hand hand, BlockHitResult hit) {
      ClientPlayerEntity player = EventItemUse.player;
      if (!this.isEnabled() || !this.placedOnly.getValue() || player == null || EventItemUse.world == null
         || EventItemUse.currentScreen != null || !player.getStackInHand(hand).isOf(Items.END_CRYSTAL)) {
         return;
      }

      BlockPos base = hit.getBlockPos().toImmutable();
      BlockState state = EventItemUse.world.getBlockState(base);
      if ((!state.isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.BEDROCK))
         || !EventItemUse.world.getBlockState(base.up()).isAir()
         || !EventItemUse.world.getBlockState(base.up(2)).isAir()) {
         return;
      }

      if (this.pendingPlacements.stream().anyMatch(pending -> pending.base().equals(base))) {
         return;
      }
      if (this.pendingPlacements.size() >= MAX_PENDING_PLACEMENTS) {
         this.pendingPlacements.removeFirst();
      }

      Set<UUID> existing = this.crystalsAt(base);
      this.pendingPlacements.addLast(new PendingPlacement(base, System.currentTimeMillis() + PLACEMENT_TIMEOUT_MS, existing));
      LOGGER.debug("Tracking crystal placement base={} preexisting={}", base, existing.size());
   }

   @EventTarget
   public void onTick(EventTick event) {
      ClientPlayerEntity player = EventItemUse.player;
      if (player == null || EventItemUse.world == null || EventItemUse.interactionManager == null || !player.isAlive()) {
         this.pendingPlacements.clear();
         this.attackedCrystals.clear();
         return;
      }

      long now = System.currentTimeMillis();
      this.attackedCrystals.entrySet().removeIf(entry -> entry.getValue() <= now);
      this.pendingPlacements.removeIf(pending -> pending.expiresAt() <= now
         || pending.attemptedCrystal() != null && now - pending.lastAttemptAt() >= ATTACK_RETRY_GUARD_MS
            && !this.hasCrystal(pending.attemptedCrystal()));
      if (EventItemUse.currentScreen != null || now < this.nextAttackAt) {
         return;
      }

      Target target = this.placedOnly.getValue()
         ? this.findPlacedCrystal(player)
         : this.findNearestCrystal(player);
      if (target == null) {
         return;
      }

      EndCrystalEntity crystal = target.crystal();
      EventItemUse.interactionManager.attackEntity(player, crystal);
      player.swingHand(Hand.MAIN_HAND);
      this.attackedCrystals.put(crystal.getUuid(), now + ATTACK_RETRY_GUARD_MS);
      this.nextAttackAt = now + Math.max(0L, this.attackDelay.getValue().longValue());
      if (target.placement() != null) {
         target.placement().markAttempt(crystal.getUuid(), now);
      }
      LOGGER.info("Attacked end crystal entity={} position={} placedOnly={}",
         crystal.getId(), crystal.getEntityPos(), this.placedOnly.getValue());
   }

   private Target findPlacedCrystal(ClientPlayerEntity player) {
      Target best = null;
      double bestDistance = Double.MAX_VALUE;
      for (PendingPlacement pending : this.pendingPlacements) {
         double x = pending.base().getX() + 0.5;
         double y = pending.base().getY() + 1.0;
         double z = pending.base().getZ() + 0.5;
         for (Entity entity : EventItemUse.world.getEntities()) {
            if (!(entity instanceof EndCrystalEntity crystal) || pending.preexisting().contains(crystal.getUuid())
               || !this.isAttackable(player, crystal)) {
               continue;
            }

            double dx = crystal.getX() - x;
            double dy = crystal.getY() - y;
            double dz = crystal.getZ() - z;
            double placementDistance = dx * dx + dy * dy + dz * dz;
            if (placementDistance <= 1.0 && placementDistance < bestDistance) {
               best = new Target(crystal, pending);
               bestDistance = placementDistance;
            }
         }
      }
      return best;
   }

   private Target findNearestCrystal(ClientPlayerEntity player) {
      EndCrystalEntity best = null;
      double bestDistance = Double.MAX_VALUE;
      for (Entity entity : EventItemUse.world.getEntities()) {
         if (!(entity instanceof EndCrystalEntity crystal) || !this.isAttackable(player, crystal)) {
            continue;
         }
         double distance = player.getEntityPos().squaredDistanceTo(crystal.getEntityPos());
         if (distance < bestDistance) {
            best = crystal;
            bestDistance = distance;
         }
      }
      return best == null ? null : new Target(best, null);
   }

   private boolean isAttackable(ClientPlayerEntity player, EndCrystalEntity crystal) {
      if (!crystal.isAlive() || this.attackedCrystals.containsKey(crystal.getUuid())) {
         return false;
      }
      double maxRange = this.range.getValue();
      if (player.getEntityPos().squaredDistanceTo(crystal.getEntityPos()) > maxRange * maxRange) {
         return false;
      }
      return !this.visibleOnly.getValue() || player.canSee(crystal);
   }

   private boolean hasCrystal(UUID uuid) {
      for (Entity entity : EventItemUse.world.getEntities()) {
         if (entity instanceof EndCrystalEntity && entity.getUuid().equals(uuid) && entity.isAlive()) {
            return true;
         }
      }
      return false;
   }

   private Set<UUID> crystalsAt(BlockPos base) {
      Box volume = new Box(
         base.getX(), base.getY() + 0.5, base.getZ(),
         base.getX() + 1.0, base.getY() + 3.0, base.getZ() + 1.0
      );
      Set<UUID> ids = new HashSet<>();
      for (Entity entity : EventItemUse.world.getEntities()) {
         if (entity instanceof EndCrystalEntity && entity.getBoundingBox().intersects(volume)) {
            ids.add(entity.getUuid());
         }
      }
      return Set.copyOf(ids);
   }

   private static final class PendingPlacement {
      private final BlockPos base;
      private final long expiresAt;
      private final Set<UUID> preexisting;
      private UUID attemptedCrystal;
      private long lastAttemptAt;

      private PendingPlacement(BlockPos base, long expiresAt, Set<UUID> preexisting) {
         this.base = base;
         this.expiresAt = expiresAt;
         this.preexisting = preexisting;
      }

      private BlockPos base() {
         return this.base;
      }

      private long expiresAt() {
         return this.expiresAt;
      }

      private Set<UUID> preexisting() {
         return this.preexisting;
      }

      private UUID attemptedCrystal() {
         return this.attemptedCrystal;
      }

      private long lastAttemptAt() {
         return this.lastAttemptAt;
      }

      private void markAttempt(UUID crystal, long time) {
         this.attemptedCrystal = crystal;
         this.lastAttemptAt = time;
      }
   }

   private record Target(EndCrystalEntity crystal, PendingPlacement placement) {
   }
}
