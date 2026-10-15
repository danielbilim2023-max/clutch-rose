package dev.clutch.module.impl.combat;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Auto Safe Anchor",
   desc = "Shields, charges, and detonates a newly placed respawn anchor",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public final class AutoSafeAnchor extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/AutoSafeAnchor");
   private static final int PLACEMENT_CONFIRM_TICKS = 40;
   private static final int REQUIRED_ANCHOR_CHARGES = 1;
   private static final int MAX_PENDING_PLACEMENTS = 8;
   private static final long ANCHOR_COOLDOWN_MS = 2500L;
   private static final long SEQUENCE_TIMEOUT_MS = 25000L;
   private static final long STEP_CONFIRM_MS = 6000L;
   private static final long ACTION_RETRY_MS = 500L;
   private static final int MAX_ACTION_ATTEMPTS = 2;

   private final ModeSetting aimMode = new ModeSetting(this, "Aim mode", "Silent", "Off");
   private final SliderSetting aimSpeed = new SliderSetting(this, "Aim speed (deg/tick)", 180.0F, 15.0F, 180.0F, 5.0F)
      .setVisible(() -> this.aimMode.is("Silent"));
   private final SliderSetting stepDelay = new SliderSetting(this, "Step delay (ticks)", 0.0F, 0.0F, 3.0F, 1.0F);

   private volatile Phase phase = Phase.IDLE;
   private final Set<BlockPos> ownedAnchors = new HashSet<>();
   private final Map<BlockPos, Long> anchorCooldowns = new HashMap<>();
   private final ArrayDeque<PendingPlacement> pendingPlacements = new ArrayDeque<>();
   private volatile BlockPos pendingAnchor;
   private int pendingAnchorSlot = -1;

   private volatile BlockPos anchorPos;
   private volatile BlockPos shieldPos;
   private BlockHitResult shieldHit;
   private BlockHitResult anchorHit;
   private int originalSlot = -1;
   private int expectedSlot = -1;
   private int phaseAttempts;
   private int chargeGlowstoneSlot = -1;
   private int chargeTotalGlowstoneBefore;
   private long retryAt;
   private long sequenceDeadline;
   private long phaseDeadline;
   private long nextActionAt;
   private long pauseStartedAt;

   private float silentYaw;
   private float silentPitch;
   private float aimYaw;
   private float aimPitch;
   private boolean silentRotationActive;

   @Override
   protected void onEnable() {
      this.clearSequence(false);
      this.clearDetectionState();
      LOGGER.info("Enabled; waiting for an uncharged respawn anchor placement");
      this.report("Place an uncharged anchor with 2 glowstone in your hotbar");
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      this.clearSequence(true);
      this.clearDetectionState();
      super.onDisable();
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (!event.isSend()) {
         return;
      }

      if (this.phase != Phase.IDLE && EventItemUse.currentScreen == null && this.aimMode.is("Silent")
         && event.getPacket() instanceof PlayerMoveC2SPacket movement) {
         ClientPlayerEntity player = EventItemUse.player;
         if (player == null) {
            return;
         }

         PlayerMoveC2SPacket replacement;
         if (movement.changesPosition()) {
            replacement = new PlayerMoveC2SPacket.Full(
               movement.getX(player.getX()), movement.getY(player.getY()), movement.getZ(player.getZ()),
               this.silentYaw, this.silentPitch, movement.isOnGround(), movement.horizontalCollision()
            );
         } else {
            replacement = new PlayerMoveC2SPacket.LookAndOnGround(
               this.silentYaw, this.silentPitch, movement.isOnGround(), movement.horizontalCollision()
            );
         }
         event.setPacket(replacement);
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      ClientPlayerEntity player = EventItemUse.player;
      if (player == null || EventItemUse.world == null || EventItemUse.interactionManager == null
         || !player.isAlive()) {
         if (this.phase != Phase.IDLE) {
            this.clearSequence(true);
         }
         this.clearDetectionState();
         return;
      }

      long now = System.currentTimeMillis();
      if (EventItemUse.currentScreen != null) {
         if (this.phase != Phase.IDLE) {
            if (this.pauseStartedAt == 0L) {
               this.pauseStartedAt = now;
            }
            return;
         }
         if (this.pendingAnchor == null) {
            if (!this.promoteConfirmedPlacement()) {
               this.promoteCrosshairAnchor(player, now);
            }
         }
         return;
      }

      if (this.pauseStartedAt != 0L) {
         long pausedFor = Math.max(0L, now - this.pauseStartedAt);
         this.sequenceDeadline += pausedFor;
         this.phaseDeadline += pausedFor;
         this.nextActionAt += pausedFor;
         this.pauseStartedAt = 0L;
      }

      if (this.phase == Phase.IDLE) {
         this.tryStartSequence(player, now);
         return;
      }

      BlockState activeAnchor = EventItemUse.world.getBlockState(this.anchorPos);
      if (now > this.sequenceDeadline
         || (this.phase != Phase.WAIT_EXPLOSION && !activeAnchor.isOf(Blocks.RESPAWN_ANCHOR))) {
         this.abort(now > this.sequenceDeadline ? "Sequence timed out"
            : "Anchor disappeared");
         return;
      }
      if ((this.phase == Phase.PLACE_SHIELD || this.phase == Phase.WAIT_SHIELD)
         && activeAnchor.get(RespawnAnchorBlock.CHARGES) != RespawnAnchorBlock.NO_CHARGES) {
         this.abort("Anchor was charged before the shield was placed");
         return;
      }
      if ((this.phase == Phase.DETONATE || this.phase == Phase.WAIT_EXPLOSION)
         && activeAnchor.isOf(Blocks.RESPAWN_ANCHOR)
         && activeAnchor.get(RespawnAnchorBlock.CHARGES) < REQUIRED_ANCHOR_CHARGES) {
         this.abort("Anchor charge was not confirmed before detonation");
         return;
      }

      this.advanceSilentAim(player);
      switch (this.phase) {
         case PLACE_SHIELD -> this.placeShield(player, now);
         case WAIT_SHIELD -> this.waitForShield(player, now);
         case CHARGE_ANCHOR -> this.chargeAnchor(player, now);
         case WAIT_CHARGE -> this.waitForCharge(player, now);
         case DETONATE -> this.detonate(player, now);
         case WAIT_EXPLOSION -> this.waitForExplosion(now);
         default -> this.clearSequence(true);
      }
   }

   public void onBlockInteraction(Hand hand, BlockHitResult hit) {
      ClientPlayerEntity player = EventItemUse.player;
      if (!this.isEnabled() || player == null || EventItemUse.world == null) {
         return;
      }

      BlockPos clicked = hit.getBlockPos().toImmutable();
      BlockState clickedState = EventItemUse.world.getBlockState(clicked);

      if (clickedState.isOf(Blocks.RESPAWN_ANCHOR)) {
         this.ownedAnchors.add(clicked);
         this.anchorCooldowns.remove(clicked);
         if (this.phase == Phase.IDLE && this.pendingAnchor == null) {
            this.confirmPlacement(clicked, new PendingPlacement(
               clicked, player.getInventory().getSelectedSlot()
            ));
            LOGGER.info("Existing anchor selected from interaction at {}", clicked);
         }
         return;
      }

      if (!player.getStackInHand(hand).isOf(Items.RESPAWN_ANCHOR)) {
         return;
      }

      BlockPos predicted = (clickedState.isReplaceable() ? clicked : clicked.offset(hit.getSide())).toImmutable();
      this.ownedAnchors.add(predicted);
      this.anchorCooldowns.remove(predicted);
      int slot = player.getInventory().getSelectedSlot();
      this.pendingPlacements.removeIf(pending -> pending.position().equals(predicted) && pending.slot() == slot);
      if (this.pendingPlacements.size() >= MAX_PENDING_PLACEMENTS) {
         this.pendingPlacements.removeFirst();
      }
      this.pendingPlacements.addLast(new PendingPlacement(predicted, slot));
      LOGGER.info("Placement interaction hand={} clicked={} side={} predicted={}", hand, clicked, hit.getSide(), predicted);
      this.report("Anchor placement detected; waiting for world confirmation");
   }

   private void tryStartSequence(ClientPlayerEntity player, long now) {
      if (this.pendingAnchor == null) {
         if (!this.promoteConfirmedPlacement() && !this.promoteCrosshairAnchor(player, now)) {
            return;
         }
      }
      if (this.pendingAnchor == null) {
         return;
      }
      if (!EventItemUse.world.getBlockState(this.pendingAnchor).isOf(Blocks.RESPAWN_ANCHOR)) {
         this.clearPendingTarget();
         return;
      }

      BlockState anchorState = EventItemUse.world.getBlockState(this.pendingAnchor);
      if (anchorState.get(RespawnAnchorBlock.CHARGES) != RespawnAnchorBlock.NO_CHARGES) {
         this.rejectPending("Anchor already has glowstone charge");
         return;
      }
      if (this.anchorWorksHere(this.pendingAnchor)) {
         this.rejectPending("Anchors are safe in this dimension");
         return;
      }
      if (this.countHotbarGlowstone() < REQUIRED_ANCHOR_CHARGES + 1) {
         this.rejectPending("Need 2 glowstone in your hotbar (1 shield and 1 charge)");
         return;
      }
      ShieldPlan plan = this.findShieldPlan(player, this.pendingAnchor);
      if (plan == null) {
         this.rejectPending("No safe, reachable shield position found");
         return;
      }
      BlockHitResult visibleAnchorHit = this.findAnchorHit(player, this.pendingAnchor);
      if (visibleAnchorHit == null) {
         this.rejectPending("Anchor is not directly reachable");
         return;
      }

      this.anchorPos = this.pendingAnchor.toImmutable();
      this.shieldPos = plan.position();
      this.shieldHit = plan.hit();
      this.anchorHit = visibleAnchorHit;
      this.originalSlot = player.getInventory().getSelectedSlot();
      this.expectedSlot = this.originalSlot;
      this.sequenceDeadline = now + SEQUENCE_TIMEOUT_MS;
      this.phaseDeadline = now + STEP_CONFIRM_MS;
      this.nextActionAt = now + this.stepDelay.getValue().longValue() * 50L;
      this.phaseAttempts = 0;
      this.retryAt = 0L;
      this.chargeTotalGlowstoneBefore = 0;
      this.pauseStartedAt = 0L;
      this.silentYaw = player.getYaw();
      this.silentPitch = player.getPitch();
      this.silentRotationActive = this.aimMode.is("Silent");
      this.phase = Phase.PLACE_SHIELD;
      LOGGER.info("Sequence started anchor={} shield={} aimMode={}", this.anchorPos, this.shieldPos, this.aimMode.getValue());
      this.report("Protecting anchor");
      this.clearPendingTarget();
   }

   private boolean promoteConfirmedPlacement() {
      boolean expired = false;
      Iterator<PendingPlacement> iterator = this.pendingPlacements.iterator();
      while (iterator.hasNext()) {
         PendingPlacement pending = iterator.next();
         if (EventItemUse.world.getBlockState(pending.position()).isOf(Blocks.RESPAWN_ANCHOR)) {
            iterator.remove();
            this.confirmPlacement(pending.position(), pending);
            return true;
         }

         if (++pending.ticks >= PLACEMENT_CONFIRM_TICKS) {
            LOGGER.warn("Placement not confirmed position={} state={} after {} ticks",
               pending.position(), this.blockId(pending.position()), pending.ticks);
            iterator.remove();
            expired = true;
         }
      }
      if (expired && this.pendingPlacements.isEmpty()) {
         this.report("Anchor did not appear at the predicted block; check placement validity or server protection");
      }
      return false;
   }

   private boolean promoteCrosshairAnchor(ClientPlayerEntity player, long now) {
      if (!(EventItemUse.crosshairTarget instanceof BlockHitResult hit)) {
         return false;
      }
      BlockPos pos = hit.getBlockPos().toImmutable();
      if (!ownedAnchors.contains(pos) || !EventItemUse.world.getBlockState(pos).isOf(Blocks.RESPAWN_ANCHOR)) {
         return false;
      }

      Long cooldownUntil = this.anchorCooldowns.get(pos);
      if (cooldownUntil != null) {
         if (now < cooldownUntil) {
            return false;
         }
         this.anchorCooldowns.remove(pos);
      }

      this.confirmPlacement(pos, new PendingPlacement(pos, player.getInventory().getSelectedSlot()));
      LOGGER.info("Owned anchor selected from crosshair at {}", pos);
      return true;
   }

   private void confirmPlacement(BlockPos pos, PendingPlacement pending) {
      this.pendingAnchor = pos.toImmutable();
      this.pendingAnchorSlot = pending.slot();
      LOGGER.info("Placement confirmed at {}", pos);
   }

   private String blockId(BlockPos pos) {
      return Registries.BLOCK.getId(EventItemUse.world.getBlockState(pos).getBlock()).toString();
   }

   private void rejectPending(String reason) {
      LOGGER.info("Sequence rejected reason={}", reason);
      this.report(reason);
      this.retireAnchor(this.pendingAnchor);
      this.clearPendingTarget();
   }

   private void placeShield(ClientPlayerEntity player, long now) {
      BlockPos support = this.shieldHit.getBlockPos();
      if (!EventItemUse.world.getBlockState(this.shieldPos).isReplaceable()
         || !EventItemUse.world.getBlockState(support).isSideSolidFullSquare(
            EventItemUse.world, support, this.shieldHit.getSide())) {
         ShieldPlan replacement = this.findShieldPlan(player, this.anchorPos);
         if (replacement == null) {
            this.abort("No reachable shield position remains");
            return;
         }
         this.shieldPos = replacement.position();
         this.shieldHit = replacement.hit();
      }
      if (now < this.nextActionAt || !this.aimReady()) {
         return;
      }

      int glowstoneSlot = this.findHotbarItem(Items.GLOWSTONE);
      if (glowstoneSlot == -1) {
         this.abort("Glowstone is no longer in your hotbar");
         return;
      }
      this.selectSlot(glowstoneSlot);
      this.sendSilentRotationNow(player);
      this.phase = Phase.WAIT_SHIELD;
      this.phaseAttempts = 1;
      this.retryAt = now + ACTION_RETRY_MS;
      this.phaseDeadline = now + STEP_CONFIRM_MS;
      EventItemUse.interactionManager.interactBlock(player, Hand.MAIN_HAND, this.shieldHit);
      player.swingHand(Hand.MAIN_HAND);
   }

   private void waitForShield(ClientPlayerEntity player, long now) {
      if (EventItemUse.world.getBlockState(this.shieldPos).isOf(Blocks.GLOWSTONE)) {
         this.phase = Phase.CHARGE_ANCHOR;
         this.phaseAttempts = 0;
         this.nextActionAt = now + this.stepDelay.getValue().longValue() * 50L;
         return;
      }
      if (now > this.phaseDeadline) {
         this.abort("Server did not confirm the shield block");
         return;
      }
      if (now >= this.retryAt && this.phaseAttempts < MAX_ACTION_ATTEMPTS) {
         if (!EventItemUse.world.getBlockState(this.shieldPos).isReplaceable()
            || !this.rayHitsFace(player.getEyePos(), this.shieldHit.getPos(),
               this.shieldHit.getBlockPos(), this.shieldHit.getSide())) {
            ShieldPlan replacement = this.findShieldPlan(player, this.anchorPos);
            if (replacement == null) {
               return;
            }
            this.shieldPos = replacement.position();
            this.shieldHit = replacement.hit();
         }
         int glowstoneSlot = this.findHotbarItem(Items.GLOWSTONE);
         if (glowstoneSlot == -1) {
            this.abort("Glowstone is no longer in your hotbar");
            return;
         }
         this.selectSlot(glowstoneSlot);
         this.sendSilentRotationNow(player);
         LOGGER.info("Retrying shield placement attempt={} position={}", this.phaseAttempts + 1, this.shieldPos);
         EventItemUse.interactionManager.interactBlock(player, Hand.MAIN_HAND, this.shieldHit);
         player.swingHand(Hand.MAIN_HAND);
         this.phaseAttempts++;
         this.retryAt = now + ACTION_RETRY_MS;
         this.phaseDeadline = now + STEP_CONFIRM_MS;
      }
   }

   private void chargeAnchor(ClientPlayerEntity player, long now) {
      if (now < this.nextActionAt || !this.aimReady()) {
         return;
      }

      int charges = EventItemUse.world.getBlockState(this.anchorPos).get(RespawnAnchorBlock.CHARGES);
      if (charges >= REQUIRED_ANCHOR_CHARGES) {
         int nonGlowstoneSlot = this.findDetonationSlot();
         if (nonGlowstoneSlot == -1) {
            this.abort("No non-glowstone hotbar slot for detonation");
            return;
         }
         this.selectSlot(nonGlowstoneSlot);
         this.phase = Phase.DETONATE;
         this.nextActionAt = now + this.stepDelay.getValue().longValue() * 50L;
         return;
      }

      int glowstoneSlot = this.findHotbarItem(Items.GLOWSTONE);
      if (glowstoneSlot == -1) {
         this.abort("Glowstone is no longer in your hotbar");
         return;
      }
      this.selectSlot(glowstoneSlot);
      BlockHitResult hit = this.findAnchorHit(player);
      if (hit == null) {
         this.abort("Anchor is no longer directly reachable");
         return;
      }
      this.anchorHit = hit;
      this.chargeGlowstoneSlot = glowstoneSlot;
      this.chargeTotalGlowstoneBefore = this.countInventoryGlowstone();
      this.sendSilentRotationNow(player);
      this.phase = Phase.WAIT_CHARGE;
      this.phaseAttempts = 1;
      this.retryAt = now + ACTION_RETRY_MS;
      this.phaseDeadline = now + STEP_CONFIRM_MS;
      EventItemUse.interactionManager.interactBlock(player, Hand.MAIN_HAND, this.anchorHit);
      player.swingHand(Hand.MAIN_HAND);
   }

   private void waitForCharge(ClientPlayerEntity player, long now) {
      BlockState state = EventItemUse.world.getBlockState(this.anchorPos);
      if (state.isOf(Blocks.RESPAWN_ANCHOR)
         && state.get(RespawnAnchorBlock.CHARGES) >= REQUIRED_ANCHOR_CHARGES) {
         int nonGlowstoneSlot = this.findDetonationSlot();
         if (nonGlowstoneSlot == -1) {
            this.abort("No non-glowstone hotbar slot for detonation");
            return;
         }
         this.selectSlot(nonGlowstoneSlot);
         this.phase = Phase.DETONATE;
         this.phaseAttempts = 0;
         this.nextActionAt = now + this.stepDelay.getValue().longValue() * 50L;
         return;
      }
      if (now > this.phaseDeadline) {
         this.abort("Server did not confirm the anchor charge");
         return;
      }
      if (now >= this.retryAt && this.phaseAttempts < MAX_ACTION_ATTEMPTS
         && !EventItemUse.player.getAbilities().creativeMode
         && this.chargeGlowstoneSlot >= 0) {
         ItemStack chargeStack = EventItemUse.player.getInventory().getStack(this.chargeGlowstoneSlot);
         if (chargeStack.isOf(Items.GLOWSTONE)
            && this.countInventoryGlowstone() >= this.chargeTotalGlowstoneBefore) {
            BlockHitResult hit = this.findAnchorHit(player);
            if (hit == null) {
               return;
            }
            int glowstoneSlot = this.findHotbarItem(Items.GLOWSTONE);
            if (glowstoneSlot == -1) {
               return;
            }
            this.anchorHit = hit;
            this.selectSlot(glowstoneSlot);
            this.chargeGlowstoneSlot = glowstoneSlot;
            this.sendSilentRotationNow(player);
            LOGGER.info("Retrying anchor charge attempt={} position={}", this.phaseAttempts + 1, this.anchorPos);
            EventItemUse.interactionManager.interactBlock(player, Hand.MAIN_HAND, this.anchorHit);
            player.swingHand(Hand.MAIN_HAND);
            this.phaseAttempts++;
            this.retryAt = now + ACTION_RETRY_MS;
            this.phaseDeadline = now + STEP_CONFIRM_MS;
         }
      }
   }

   private void detonate(ClientPlayerEntity player, long now) {
      if (now < this.nextActionAt || !this.aimReady()) {
         return;
      }
      int detonationSlot = this.findDetonationSlot();
      if (detonationSlot == -1) {
         this.abort("No safe hotbar slot for detonation");
         return;
      }
      this.selectSlot(detonationSlot);

      BlockHitResult hit = this.findAnchorHit(player);
      if (hit == null) {
         this.abort("Anchor is no longer directly reachable");
         return;
      }
      this.anchorHit = hit;
      this.sendSilentRotationNow(player);
      this.phase = Phase.WAIT_EXPLOSION;
      this.phaseAttempts = 1;
      this.retryAt = now + ACTION_RETRY_MS;
      this.phaseDeadline = now + STEP_CONFIRM_MS;
      EventItemUse.interactionManager.interactBlock(player, Hand.MAIN_HAND, this.anchorHit);
      player.swingHand(Hand.MAIN_HAND);
   }

   private void waitForExplosion(long now) {
      boolean anchorRemains = EventItemUse.world.getBlockState(this.anchorPos).isOf(Blocks.RESPAWN_ANCHOR);
      if (!anchorRemains) {
         LOGGER.info("Sequence completed anchor={}", this.anchorPos);
         int anchorSlot = this.findHotbarItem(Items.RESPAWN_ANCHOR);
         if (anchorSlot >= 0) {
            this.originalSlot = anchorSlot;
            this.selectSlot(anchorSlot);
            this.report("Anchor detonated; anchor selected");
         } else {
            this.report("Anchor detonated; no anchor remains in your hotbar");
         }
         this.clearSequence(true);
      } else if (now > this.phaseDeadline) {
         this.abort("Server did not confirm the anchor detonation");
      } else if (now >= this.retryAt && this.phaseAttempts < MAX_ACTION_ATTEMPTS && this.aimReady()) {
         int retrySlot = this.findDetonationSlot();
         if (retrySlot == -1) {
            return;
         }
         BlockHitResult hit = this.findAnchorHit(EventItemUse.player);
         if (hit == null) {
            return;
         }
         this.selectSlot(retrySlot);
         this.anchorHit = hit;
         this.sendSilentRotationNow(EventItemUse.player);
         LOGGER.info("Retrying anchor detonation attempt={} position={}", this.phaseAttempts + 1, this.anchorPos);
         EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, this.anchorHit);
         EventItemUse.player.swingHand(Hand.MAIN_HAND);
         this.phaseAttempts++;
         this.retryAt = now + ACTION_RETRY_MS;
         this.phaseDeadline = now + STEP_CONFIRM_MS;
      }
   }

   private void advanceSilentAim(ClientPlayerEntity player) {
      if (!this.silentRotationActive || !this.aimMode.is("Silent")) {
         return;
      }
      if (this.phase != Phase.PLACE_SHIELD && this.phase != Phase.WAIT_SHIELD) {
         BlockHitResult visibleHit = this.findAnchorHit(player);
         if (visibleHit != null) {
            this.anchorHit = visibleHit;
         }
      }
      Vec3d target = this.phase == Phase.PLACE_SHIELD || this.phase == Phase.WAIT_SHIELD
         ? this.shieldHit.getPos()
         : this.anchorHit == null ? this.anchorAimPoint() : this.anchorHit.getPos();
      Vec3d eye = player.getEyePos();
      double dx = target.x - eye.x;
      double dy = target.y - eye.y;
      double dz = target.z - eye.z;
      double horizontal = Math.sqrt(dx * dx + dz * dz);
      this.aimYaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
      this.aimPitch = (float)-Math.toDegrees(Math.atan2(dy, horizontal));

      float maxStep = this.aimSpeed.getValue();
      this.silentYaw += MathHelper.clamp(MathHelper.wrapDegrees(this.aimYaw - this.silentYaw), -maxStep, maxStep);
      this.silentPitch = MathHelper.clamp(
         this.silentPitch + MathHelper.clamp(this.aimPitch - this.silentPitch, -maxStep, maxStep), -90.0F, 90.0F
      );
   }

   private boolean aimReady() {
      if (!this.silentRotationActive || !this.aimMode.is("Silent")) {
         return true;
      }
      return Math.abs(MathHelper.wrapDegrees(this.aimYaw - this.silentYaw)) <= 2.5F
         && Math.abs(this.aimPitch - this.silentPitch) <= 2.5F;
   }

   private void sendSilentRotationNow(ClientPlayerEntity player) {
      if (this.silentRotationActive && this.aimMode.is("Silent") && player.networkHandler != null) {
         player.networkHandler.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(
            this.silentYaw, this.silentPitch, player.isOnGround(), player.horizontalCollision
         ));
      }
   }

   private Vec3d anchorAimPoint() {
      return new Vec3d(this.anchorPos.getX() + 0.5, this.anchorPos.getY() + 0.9, this.anchorPos.getZ() + 0.5);
   }

   private BlockHitResult findAnchorHit(ClientPlayerEntity player) {
      return this.findAnchorHit(player, this.anchorPos);
   }

   private BlockHitResult findAnchorHit(ClientPlayerEntity player, BlockPos target) {
      if (target == null || EventItemUse.world == null) {
         return null;
      }
      Vec3d eye = player.getEyePos();
      BlockHitResult best = null;
      double bestDistance = Double.MAX_VALUE;
      for (Direction side : Direction.values()) {
         Vec3d point = new Vec3d(
            target.getX() + 0.5 + side.getOffsetX() * 0.499,
            target.getY() + 0.5 + side.getOffsetY() * 0.499,
            target.getZ() + 0.5 + side.getOffsetZ() * 0.499
         );
         double distance = eye.squaredDistanceTo(point);
         if (distance > 20.25 || distance >= bestDistance || !this.rayHitsFace(eye, point, target, side)) {
            continue;
         }
         best = new BlockHitResult(point, side, target, false);
         bestDistance = distance;
      }
      return best;
   }

   private ShieldPlan findShieldPlan(ClientPlayerEntity player, BlockPos anchor) {
      Vec3d eye = player.getEyePos();
      double dx = anchor.getX() + 0.5 - player.getX();
      double dz = anchor.getZ() + 0.5 - player.getZ();
      double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
      if (horizontalDistance < 0.75 || horizontalDistance > 5.0) {
         return null;
      }

      double directionX = dx / horizontalDistance;
      double directionZ = dz / horizontalDistance;
      Set<BlockPos> checked = new HashSet<>();
      Box playerBox = player.getBoundingBox().expand(0.01);
      double farthest = Math.min(3.5, horizontalDistance - 0.55);
      for (double distance = 0.5; distance <= farthest; distance += 0.25) {
         for (int yOffset : new int[] {0, -1, 1}) {
            BlockPos candidate = BlockPos.ofFloored(
               player.getX() + directionX * distance,
               anchor.getY() + yOffset,
               player.getZ() + directionZ * distance
            );
            if (!checked.add(candidate) || candidate.equals(anchor)
               || !EventItemUse.world.getBlockState(candidate).isReplaceable()
               || playerBox.intersects(new Box(candidate))) {
               continue;
            }

            for (Direction face : Direction.values()) {
               BlockPos support = candidate.offset(face.getOpposite());
               if (support.equals(anchor)
                  || !EventItemUse.world.getBlockState(support).isSideSolidFullSquare(EventItemUse.world, support, face)) {
                  continue;
               }
               Vec3d hitPos = new Vec3d(
                  support.getX() + 0.5 + face.getOffsetX() * 0.5,
                  support.getY() + 0.5 + face.getOffsetY() * 0.5,
                  support.getZ() + 0.5 + face.getOffsetZ() * 0.5
               );
               if (eye.squaredDistanceTo(hitPos) <= 20.25 && this.rayHitsFace(eye, hitPos, support, face)) {
                  return new ShieldPlan(candidate.toImmutable(), new BlockHitResult(hitPos, face, support, false));
               }
            }
         }
      }
      return null;
   }

   private boolean rayHitsFace(Vec3d eye, Vec3d hitPos, BlockPos blockPos, Direction side) {
      Vec3d insideFace = hitPos.subtract(
         side.getOffsetX() * 0.002,
         side.getOffsetY() * 0.002,
         side.getOffsetZ() * 0.002
      );
      BlockHitResult trace = EventItemUse.world.raycast(new RaycastContext(
         eye, insideFace, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, EventItemUse.player
      ));
      return trace.getType() == HitResult.Type.BLOCK
         && trace.getBlockPos().equals(blockPos)
         && trace.getSide() == side;
   }

   private boolean anchorWorksHere(BlockPos pos) {
      Object value = EventItemUse.world.getEnvironmentAttributes().getAttributeValue(
         EnvironmentAttributes.RESPAWN_ANCHOR_WORKS_GAMEPLAY, pos
      );
      return !Boolean.FALSE.equals(value);
   }

   private int countHotbarGlowstone() {
      int count = 0;
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = EventItemUse.player.getInventory().getStack(slot);
         if (stack.isOf(Items.GLOWSTONE)) {
            count += stack.getCount();
         }
      }
      return count;
   }

   private int countInventoryGlowstone() {
      int count = 0;
      for (int slot = 0; slot < 36; slot++) {
         ItemStack stack = EventItemUse.player.getInventory().getStack(slot);
         if (stack.isOf(Items.GLOWSTONE)) {
            count += stack.getCount();
         }
      }
      return count;
   }

   private int findHotbarItem(net.minecraft.item.Item item) {
      for (int slot = 0; slot < 9; slot++) {
         if (EventItemUse.player.getInventory().getStack(slot).isOf(item)) {
            return slot;
         }
      }
      return -1;
   }

   private int findDetonationSlot() {
      for (int slot = 0; slot < 9; slot++) {
         if (EventItemUse.player.getInventory().getStack(slot).isEmpty()) {
            return slot;
         }
      }
      if (this.originalSlot >= 0
         && !EventItemUse.player.getInventory().getStack(this.originalSlot).isOf(Items.GLOWSTONE)) {
         return this.originalSlot;
      }
      for (int slot = 0; slot < 9; slot++) {
         if (!EventItemUse.player.getInventory().getStack(slot).isOf(Items.GLOWSTONE)) {
            return slot;
         }
      }
      return -1;
   }

   private void selectSlot(int slot) {
      if (EventItemUse.player.getInventory().getSelectedSlot() != slot) {
         EventItemUse.player.getInventory().setSelectedSlot(slot);
         EventItemUse.interactionManager.syncSelectedSlot();
      }
      this.expectedSlot = slot;
   }

   private void clearPendingPlacement() {
      this.pendingPlacements.clear();
      this.clearPendingTarget();
   }

   private void clearPendingTarget() {
      this.pendingAnchor = null;
      this.pendingAnchorSlot = -1;
   }

   private void clearDetectionState() {
      this.clearPendingPlacement();
      this.ownedAnchors.clear();
      this.anchorCooldowns.clear();
   }

   private void retireAnchor(BlockPos pos) {
      if (pos != null) {
         this.ownedAnchors.remove(pos);
         this.anchorCooldowns.put(pos, System.currentTimeMillis() + ANCHOR_COOLDOWN_MS);
      }
   }

   private void clearSequence(boolean restoreSlot) {
      BlockPos completedAnchor = this.anchorPos;
      boolean hadActiveSequence = this.phase != Phase.IDLE && completedAnchor != null;
      boolean restoreRotation = this.silentRotationActive;
      int slotToRestore = this.originalSlot;
      int expected = this.expectedSlot;
      this.phase = Phase.IDLE;
      this.anchorPos = null;
      this.shieldPos = null;
      this.shieldHit = null;
      this.anchorHit = null;
      this.originalSlot = -1;
      this.expectedSlot = -1;
      this.phaseAttempts = 0;
      this.chargeGlowstoneSlot = -1;
      this.chargeTotalGlowstoneBefore = 0;
      this.retryAt = 0L;
      this.sequenceDeadline = 0L;
      this.phaseDeadline = 0L;
      this.nextActionAt = 0L;
      this.pauseStartedAt = 0L;
      this.silentRotationActive = false;
      this.clearPendingTarget();
      if (hadActiveSequence) {
         this.retireAnchor(completedAnchor);
      }

      if (restoreSlot && slotToRestore >= 0 && EventItemUse.player != null
         && EventItemUse.player.getInventory().getSelectedSlot() == expected
         && EventItemUse.interactionManager != null) {
         EventItemUse.player.getInventory().setSelectedSlot(slotToRestore);
         EventItemUse.interactionManager.syncSelectedSlot();
      }

      if (restoreRotation && EventItemUse.player != null && EventItemUse.getNetworkHandler() != null) {
         EventItemUse.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(
            EventItemUse.player.getYaw(), EventItemUse.player.getPitch(), EventItemUse.player.isOnGround(),
            EventItemUse.player.horizontalCollision
         ));
      }
   }

   private void abort(String reason) {
      LOGGER.info("Sequence aborted phase={} reason={}", this.phase, reason);
      this.report(reason);
      this.clearSequence(true);
   }

   private void report(String message) {
      if (EventItemUse.player != null) {
         EventItemUse.player.sendMessage(Text.literal("[Auto Safe Anchor] " + message), true);
      }
   }

   private enum Phase {
      IDLE,
      PLACE_SHIELD,
      WAIT_SHIELD,
      CHARGE_ANCHOR,
      WAIT_CHARGE,
      DETONATE,
      WAIT_EXPLOSION
   }

   private static final class PendingPlacement {
      private final BlockPos position;
      private final int slot;
      private int ticks;

      private PendingPlacement(BlockPos position, int slot) {
         this.position = position;
         this.slot = slot;
      }

      private BlockPos position() {
         return this.position;
      }

      private int slot() {
         return this.slot;
      }
   }

   private record ShieldPlan(BlockPos position, BlockHitResult hit) {
   }
}
