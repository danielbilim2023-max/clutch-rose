package dev.clutch.module.impl.donut;

import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.render.ChunkFlagRenderer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.state.property.Properties;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.registry.Registries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ModuleAnnotation(
   name = "Area Anomaly Signal",
   category = Category.PLAYER,
   desc = "Marks chunks with likely player activity"
)
@Environment(EnvType.CLIENT)
public final class AreaAnomalySignal extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/AreaAnomalySignal");
   private static final int MAX_TRACKED_CHUNKS = 512;
   private static final int MAX_PENDING_PACKET_SIGNALS = 4096;
   private static final long CHUNK_BASELINE_MS = 900L;
   private static final long BLOCK_DEBOUNCE_MS = 900L;
   private static final long SCORE_HALF_LIFE_MS = 45_000L;
   private static final long EXAMPLE_DURATION_MS = 60_000L;
   private static final long EVIDENCE_WINDOW_MS = 15_000L;
   private static final long LOCAL_MINING_GRACE_MS = 5_000L;
   private static final long LOCAL_INTERACTION_GRACE_MS = 2_000L;
   private static final long LOCAL_DROP_GRACE_MS = 2_500L;
   private static final int MAX_PENDING_AMETHYST_SCANS = 2048;
   private static final int MAX_LOCAL_ACTION_POSITIONS = 2048;
   private static final int GREEN = 0x35F078;

   public final SliderSetting sensitivity = new SliderSetting(this, "Sensitivity", 6.0F, 1.0F, 10.0F, 1.0F);
   public final SliderSetting retentionSeconds = new SliderSetting(this, "Retention", 90.0F, 10.0F, 300.0F, 10.0F);
   public final SliderSetting plateOpacity = new SliderSetting(this, "Plate Opacity", 0.50F, 0.05F, 1.0F, 0.01F);
   private final BooleanSetting trackPlayers = new BooleanSetting("Players", true);
   private final BooleanSetting trackBlockChanges = new BooleanSetting("Block Changes", true);
   private final BooleanSetting trackBlockEntities = new BooleanSetting("Containers / Block Entities", true);
   private final BooleanSetting trackItemDrops = new BooleanSetting("Item Drops", true);
   private final BooleanSetting trackActionSounds = new BooleanSetting("Action Sounds", true);
   private final BooleanSetting trackAmethyst = new BooleanSetting("Amethyst Anomalies", true);
   public final MultiSetting sources = new MultiSetting(this, "Activity Sources",
      this.trackPlayers, this.trackBlockChanges, this.trackBlockEntities, this.trackItemDrops,
      this.trackActionSounds, this.trackAmethyst);
   public final Sf exampleButton = new Sf(this, "Example Plate (60s)", this::startExample);

   private final Map<Long, ActivityScore> activityByChunk = new HashMap<>();
   private final Map<Long, Long> chunkBaselineUntil = new HashMap<>();
   private final Map<Long, Long> lastBlockChange = new HashMap<>();
   private final Map<UUID, PlayerTrail> playerTrails = new HashMap<>();
   private final Map<Integer, Long> lastPlayerAction = new HashMap<>();
   private final Map<Integer, Long> seenItemEntities = new HashMap<>();
   private final Map<Long, Long> recentLocalActions = new ConcurrentHashMap<>();
   private final Map<Long, Long> recentLocalItemSources = new ConcurrentHashMap<>();
   private final ArrayDeque<Long> amethystScanQueue = new ArrayDeque<>();
   private final Set<Long> queuedAmethystScans = new HashSet<>();
   private final Map<Long, Long> chunkPacketsInFlight = new ConcurrentHashMap<>();
   private final ConcurrentLinkedQueue<PacketSignal> packetSignals = new ConcurrentLinkedQueue<>();
   private final AtomicInteger pendingPacketSignals = new AtomicInteger();
   private final ChunkFlagRenderer activityRenderer = new ChunkFlagRenderer();
   private final ChunkFlagRenderer exampleRenderer = new ChunkFlagRenderer();
   private int tickCounter;
   private long exampleChunk = Long.MIN_VALUE;
   private long exampleExpiresAt;
   private double exampleY;
   private boolean playerBaselineReady;
   private boolean itemBaselineReady;
   private boolean amethystScansInitialized;
   private boolean amethystSourceWasEnabled;

   public AreaAnomalySignal() {
      super();
   }

   @Override
   protected void onEnable() {
      clearState();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      clearState();
      super.onDisable();
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      clearState();
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend()) {
         this.rememberLocalActionPacket(event.getPacket(), MinecraftClient.getInstance());
         return;
      }
      Object packet = event.getPacket();
      MinecraftClient client = MinecraftClient.getInstance();
      if (packet instanceof GameJoinS2CPacket) {
         client.execute(() -> {
            if (this.isEnabled()) clearState();
         });
      } else if (packet instanceof ChunkDataS2CPacket chunk) {
         long key = ChunkPos.toLong(chunk.getChunkX(), chunk.getChunkZ());
         this.chunkPacketsInFlight.put(key, System.currentTimeMillis());
         client.execute(() -> {
            this.chunkPacketsInFlight.remove(key);
            if (this.isEnabled() && client.world != null) {
               this.chunkBaselineUntil.put(key, System.currentTimeMillis() + CHUNK_BASELINE_MS);
            }
         });
      } else if (packet instanceof BlockEntityUpdateS2CPacket update && this.trackBlockEntities.getValue()) {
         String type = Registries.BLOCK_ENTITY_TYPE.getId(update.getBlockEntityType()).getPath();
         ActivityKind kind = blockEntitySignal(type);
         if (kind != null) this.queuePacketSignal(update.getPos(), kind, type);
      } else if (packet instanceof BlockEventS2CPacket blockEvent && this.trackBlockEntities.getValue()) {
         String block = Registries.BLOCK.getId(blockEvent.getBlock()).getPath();
         ActivityKind kind = blockEventSignal(block, blockEvent.getType());
         if (kind != null) this.queuePacketSignal(blockEvent.getPos(), kind, block);
      } else if (packet instanceof BlockBreakingProgressS2CPacket breaking && this.trackBlockChanges.getValue()) {
         int progress = breaking.getProgress();
         if (progress >= 0 && progress <= 9) {
            this.queuePacketSignal(breaking.getPos(), ActivityKind.BLOCK_MINING,
               "progress=" + progress, breaking.getEntityId());
         }
      } else if (packet instanceof EntityAnimationS2CPacket animation && this.trackPlayers.getValue()) {
         if (animation.getAnimationId() != EntityAnimationS2CPacket.WAKE_UP) {
            this.queueEntitySignal(animation.getEntityId(), ActivityKind.PLAYER_ACTION,
               "animation=" + animation.getAnimationId());
         }
      } else if (packet instanceof PlaySoundS2CPacket sound && this.trackActionSounds.getValue()) {
         String soundId = Registries.SOUND_EVENT.getId(sound.getSound().value()).getPath();
         if (isActionSound(soundId)) {
            BlockPos pos = new BlockPos((int)Math.floor(sound.getX()), (int)Math.floor(sound.getY()),
               (int)Math.floor(sound.getZ()));
            this.queuePacketSignal(pos, ActivityKind.WORLD_SOUND, soundId);
         }
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      WorldChunk chunk = event.getChunk();
      if (chunk == null) return;
      long key = ChunkPos.toLong(event.getChunkX(), event.getChunkZ());
      this.chunkPacketsInFlight.remove(key);
      this.chunkBaselineUntil.put(key, System.currentTimeMillis() + CHUNK_BASELINE_MS);
      this.queueAmethystScan(key);
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      ChunkPos pos = event.getPos();
      if (pos == null) return;
      long key = pos.toLong();
      this.chunkBaselineUntil.remove(key);
      this.chunkPacketsInFlight.remove(key);
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      BlockPos pos = event.getPos();
      BlockState oldState = event.getOldState();
      BlockState newState = event.getNewState();
      if (pos == null || oldState == null || newState == null || oldState.equals(newState)) return;
      boolean amethystGrowth = isAmethystGrowth(newState);
      if (amethystGrowth ? !this.trackAmethyst.getValue() : !this.trackBlockChanges.getValue()) return;

      long now = System.currentTimeMillis();
      long chunkKey = ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4);
      if (this.isBaselining(chunkKey, now) || !this.isWithinTrackingRadius(chunkKey)
         || this.isRecentLocalAction(pos, now)) return;
      ActivityKind kind;
      if (amethystGrowth) {
         kind = Boolean.FALSE.equals(this.hasNaturalAmethystSupport(pos, newState))
            ? ActivityKind.AMETHYST_ANOMALY : null;
      } else {
         kind = classifyBlockChange(oldState, newState);
      }
      if (kind == null) return;
      Long previous = this.lastBlockChange.get(pos.asLong());
      if (previous != null && now - previous < BLOCK_DEBOUNCE_MS) return;
      this.lastBlockChange.put(pos.asLong(), now);
      this.recordActivity(chunkKey, pos, kind, now);
   }

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.world == null || client.player == null) {
         clearState();
         return;
      }

      long now = System.currentTimeMillis();
      boolean scanAmethyst = this.trackAmethyst.getValue();
      if (scanAmethyst && (!this.amethystScansInitialized || !this.amethystSourceWasEnabled)) {
         this.queueNearbyAmethystScans(client);
         this.amethystScansInitialized = true;
      }
      if (!scanAmethyst) {
         this.amethystScanQueue.clear();
         this.queuedAmethystScans.clear();
      } else {
         this.processAmethystScans(client, now, 4);
      }
      this.amethystSourceWasEnabled = scanAmethyst;
      this.processPacketSignals(now);
      if (this.trackPlayers.getValue()) this.samplePlayers(client, now);
      this.tickCounter++;
      if (this.trackItemDrops.getValue() && this.tickCounter % 10 == 0) this.sampleItemDrops(client, now);
      this.pruneState(now);
      if (this.exampleExpiresAt != 0L && now >= this.exampleExpiresAt) {
         this.exampleExpiresAt = 0L;
         this.exampleChunk = Long.MIN_VALUE;
         LOGGER.info("[AreaAnomalySignal] example plate expired");
      }
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.world == null || client.player == null || client.gameRenderer.getCamera() == null) return;

      long now = System.currentTimeMillis();
      double threshold = this.activityThreshold();
      List<ChunkFlagRenderer.ChunkRect> rects = new ArrayList<>();
      for (Map.Entry<Long, ActivityScore> entry : this.activityByChunk.entrySet()) {
         if (!entry.getValue().isActive(now, threshold)) continue;
         int cx = ChunkPos.getPackedX(entry.getKey());
         int cz = ChunkPos.getPackedZ(entry.getKey());
         rects.add(new ChunkFlagRenderer.ChunkRect(cx * 16.0, cz * 16.0, (cx + 1) * 16.0, (cz + 1) * 16.0));
      }
      this.activityRenderer.render(event, rects, GREEN, this.plateOpacity.getValue(), 63.0, 63.05);

      List<ChunkFlagRenderer.ChunkRect> exampleRects = new ArrayList<>(1);
      if (this.exampleExpiresAt > now && this.exampleChunk != Long.MIN_VALUE) {
         int cx = ChunkPos.getPackedX(this.exampleChunk);
         int cz = ChunkPos.getPackedZ(this.exampleChunk);
         exampleRects.add(new ChunkFlagRenderer.ChunkRect(cx * 16.0, cz * 16.0, (cx + 1) * 16.0, (cz + 1) * 16.0));
      }
      this.exampleRenderer.render(event, exampleRects, GREEN, this.plateOpacity.getValue(), this.exampleY, this.exampleY + 0.05);
   }

   @EventTarget
   public void onRenderHud(EventReceivePacket event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      int activeChunks = 0;
      int amethystAnomalies = 0;
      long now = System.currentTimeMillis();
      long retentionMs = Math.round(this.retentionSeconds.getValue()) * 1_000L;
      double threshold = this.activityThreshold();
      for (ActivityScore score : this.activityByChunk.values()) {
         if (score.isActive(now, threshold)) activeChunks++;
         amethystAnomalies += score.amethystAnomalyCount(now, retentionMs);
      }
      event.getDrawContext().drawTextWithShadow(EventItemUse.textRenderer,
         net.minecraft.text.Text.literal("AAS: " + activeChunks + " active / " + amethystAnomalies + " amethyst anomalies"),
         8, 20, 0xFFE9E9EE);
   }

   private void queueNearbyAmethystScans(MinecraftClient client) {
      ChunkPos center = client.player.getChunkPos();
      int radius = this.trackingRadiusChunks();
      for (int x = center.x - radius; x <= center.x + radius; x++) {
         for (int z = center.z - radius; z <= center.z + radius; z++) {
            if (!client.world.getChunkManager().isChunkLoaded(x, z)) continue;
            this.queueAmethystScan(ChunkPos.toLong(x, z));
         }
      }
   }

   private void queueAmethystScan(long chunkKey) {
      if (!this.isEnabled() || !this.trackAmethyst.getValue() || this.queuedAmethystScans.contains(chunkKey)
         || this.amethystScanQueue.size() >= MAX_PENDING_AMETHYST_SCANS) return;
      this.queuedAmethystScans.add(chunkKey);
      this.amethystScanQueue.offer(chunkKey);
   }

   private void processAmethystScans(MinecraftClient client, long now, int budget) {
      for (int scanned = 0; scanned < budget; scanned++) {
         Long chunkKey = this.amethystScanQueue.poll();
         if (chunkKey == null) return;
         this.queuedAmethystScans.remove(chunkKey);
         int chunkX = ChunkPos.getPackedX(chunkKey);
         int chunkZ = ChunkPos.getPackedZ(chunkKey);
         if (!client.world.getChunkManager().isChunkLoaded(chunkX, chunkZ)) continue;
         if (this.isBaselining(chunkKey, now)) {
            this.queueAmethystScan(chunkKey);
            return;
         }
         WorldChunk chunk = client.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
         if (chunk != null && this.isWithinTrackingRadius(chunkKey)) this.scanAmethystChunk(chunk, now);
      }
   }

   private void scanAmethystChunk(WorldChunk chunk, long now) {
      ChunkSection[] sections = chunk.getSectionArray();
      ChunkPos chunkPos = chunk.getPos();
      int bottomSectionY = chunk.getBottomSectionCoord();
      BlockPos.Mutable pos = new BlockPos.Mutable();
      int found = 0;
      for (int sectionIndex = 0; sectionIndex < sections.length && found < 64; sectionIndex++) {
         ChunkSection section = sections[sectionIndex];
         if (section == null || section.isEmpty() || !section.hasAny(AreaAnomalySignal::isAmethystGrowth)) continue;
         int baseY = (bottomSectionY + sectionIndex) << 4;
         for (int x = 0; x < 16 && found < 64; x++) {
            for (int y = 0; y < 16 && found < 64; y++) {
               for (int z = 0; z < 16 && found < 64; z++) {
                  BlockState state = section.getBlockState(x, y, z);
                  if (!isAmethystGrowth(state)) continue;
                  pos.set(chunkPos.getStartX() + x, baseY + y, chunkPos.getStartZ() + z);
                  if (this.isRecentLocalAction(pos, now)) continue;
                  if (this.hasNaturalAmethystSupport(pos, state) != Boolean.FALSE) continue;
                  this.recordActivity(chunkPos.toLong(), pos, ActivityKind.AMETHYST_SURVEY, now, "orphan_amethyst_cluster");
                  found++;
               }
            }
         }
      }
      if (found > 0) {
         LOGGER.info("[AreaAnomalySignal] AMETHYST survey chunk={},{} unsupportedGrowthBlocks={}",
            chunkPos.x, chunkPos.z, found);
      }
   }

   private Boolean hasNaturalAmethystSupport(BlockPos pos, BlockState clusterState) {
      if (EventItemUse.world == null || !clusterState.contains(Properties.FACING)) return null;
      Direction facing = clusterState.get(Properties.FACING);
      BlockPos support = pos.offset(facing.getOpposite());
      int supportChunkX = support.getX() >> 4;
      int supportChunkZ = support.getZ() >> 4;
      if (!EventItemUse.world.getChunkManager().isChunkLoaded(supportChunkX, supportChunkZ)) return null;
      return EventItemUse.world.getBlockState(support).isOf(Blocks.BUDDING_AMETHYST);
   }

   private static boolean isAmethystGrowth(BlockState state) {
      return state.isOf(Blocks.AMETHYST_CLUSTER) || state.isOf(Blocks.SMALL_AMETHYST_BUD)
         || state.isOf(Blocks.MEDIUM_AMETHYST_BUD) || state.isOf(Blocks.LARGE_AMETHYST_BUD);
   }

   private void queuePacketSignal(BlockPos pos, ActivityKind kind, String detail) {
      this.queuePacketSignal(pos, kind, detail, -1);
   }

   private void queuePacketSignal(BlockPos pos, ActivityKind kind, String detail, int entityId) {
      if (pos == null) return;
      int count = this.pendingPacketSignals.incrementAndGet();
      if (count > MAX_PENDING_PACKET_SIGNALS) {
         this.pendingPacketSignals.decrementAndGet();
         return;
      }
      this.packetSignals.offer(new PacketSignal(pos.toImmutable(), entityId, kind, detail));
   }

   private void queueEntitySignal(int entityId, ActivityKind kind, String detail) {
      int count = this.pendingPacketSignals.incrementAndGet();
      if (count > MAX_PENDING_PACKET_SIGNALS) {
         this.pendingPacketSignals.decrementAndGet();
         return;
      }
      this.packetSignals.offer(new PacketSignal(null, entityId, kind, detail));
   }

   private void processPacketSignals(long now) {
      for (int processed = 0; processed < 512; processed++) {
         PacketSignal signal = this.packetSignals.poll();
         if (signal == null) break;
         this.pendingPacketSignals.decrementAndGet();
         BlockPos pos = signal.pos();
         if (pos == null) {
            if (EventItemUse.world == null) continue;
            net.minecraft.entity.Entity entity = EventItemUse.world.getEntityById(signal.entityId());
            if (!(entity instanceof PlayerEntity) || entity == EventItemUse.player) continue;
            Long last = this.lastPlayerAction.get(signal.entityId());
            if (last != null && now - last < 900L) continue;
            this.lastPlayerAction.put(signal.entityId(), now);
            pos = entity.getBlockPos();
         } else if (signal.entityId() >= 0) {
            if (EventItemUse.world == null) continue;
            net.minecraft.entity.Entity entity = EventItemUse.world.getEntityById(signal.entityId());
            if (!(entity instanceof PlayerEntity) || entity == EventItemUse.player) continue;
         }
         long key = ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4);
         if (this.isRecentLocalAction(pos, now)) continue;
         if (this.isBaselining(key, now) || !this.isWithinTrackingRadius(key)) continue;
         if (EventItemUse.world == null || !EventItemUse.world.getChunkManager().isChunkLoaded(
            ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key))) continue;
         this.recordActivity(key, pos, signal.kind(), now, signal.detail());
      }
   }

   private void samplePlayers(MinecraftClient client, long now) {
      Set<UUID> present = new HashSet<>();
      for (PlayerEntity other : client.world.getPlayers()) {
         if (other == client.player) continue;
         ChunkPos chunk = other.getChunkPos();
         long key = ChunkPos.toLong(chunk.x, chunk.z);
         if (!this.isWithinTrackingRadius(key)) continue;
         UUID id = other.getUuid();
         present.add(id);
         PlayerTrail trail = this.playerTrails.get(id);
         if (trail == null) {
            this.playerTrails.put(id, new PlayerTrail(key, other.getX(), other.getY(), other.getZ(), now));
            if (this.playerBaselineReady) {
               this.recordActivity(key, other.getBlockPos(), ActivityKind.PLAYER_ENTER, now);
            }
            continue;
         }

         double dx = other.getX() - trail.x;
         double dy = other.getY() - trail.y;
         double dz = other.getZ() - trail.z;
         trail.distanceSinceSignal += Math.sqrt(dx * dx + dy * dy + dz * dz);
         boolean changedChunk = trail.chunkKey != key;
         if (changedChunk) {
            this.recordActivity(key, other.getBlockPos(), ActivityKind.PLAYER_ENTER, now);
            trail.lastSignalAt = now;
            trail.distanceSinceSignal = 0.0;
         } else if (trail.distanceSinceSignal >= 1.5 && now - trail.lastSignalAt >= 2_000L) {
            this.recordActivity(key, other.getBlockPos(), ActivityKind.PLAYER_MOVE, now);
            trail.lastSignalAt = now;
            trail.distanceSinceSignal = 0.0;
         } else if (now - trail.lastSignalAt >= 15_000L) {
            this.recordActivity(key, other.getBlockPos(), ActivityKind.PLAYER_PRESENCE, now);
            trail.lastSignalAt = now;
            trail.distanceSinceSignal = 0.0;
         }
         trail.chunkKey = key;
         trail.x = other.getX();
         trail.y = other.getY();
         trail.z = other.getZ();
      }
      this.playerTrails.keySet().retainAll(present);
      this.playerBaselineReady = true;
   }

   private void sampleItemDrops(MinecraftClient client, long now) {
      double range = Math.min(this.trackingRadiusChunks() * 16.0, 128.0);
      Box area = client.player.getBoundingBox().expand(range);
      List<ItemEntity> items = client.world.getEntitiesByClass(ItemEntity.class, area,
         item -> !item.isRemoved() && !item.getStack().isEmpty());
      if (!this.itemBaselineReady) {
         for (ItemEntity item : items) this.seenItemEntities.put(item.getId(), now);
         this.itemBaselineReady = true;
         return;
      }
      for (ItemEntity item : items) {
         long lastSeen = this.seenItemEntities.getOrDefault(item.getId(), Long.MIN_VALUE);
         this.seenItemEntities.put(item.getId(), now);
         if (lastSeen != Long.MIN_VALUE) continue;
         ChunkPos chunk = item.getChunkPos();
         long key = ChunkPos.toLong(chunk.x, chunk.z);
         if (!this.isBaselining(key, now) && !this.isNearRecentLocalItemSource(item.getBlockPos(), now)) {
            this.recordActivity(key, item.getBlockPos(), ActivityKind.ITEM_DROP, now);
         }
      }
   }

   private void recordActivity(long chunkKey, BlockPos pos, ActivityKind kind, long now) {
      this.recordActivity(chunkKey, pos, kind, now, kind.name());
   }

   private void recordActivity(long chunkKey, BlockPos pos, ActivityKind kind, long now, String detail) {
      if (this.isBaselining(chunkKey, now)) return;
      ActivityScore score = this.activityByChunk.get(chunkKey);
      if (score == null) {
         if (this.activityByChunk.size() >= MAX_TRACKED_CHUNKS) this.removeWeakestChunk(now);
         score = new ActivityScore(now);
         this.activityByChunk.put(chunkKey, score);
      }
      if (!score.add(kind, pos, chunkKey, now)) return;
      double after = score.scoreAt(now);
      double threshold = this.activityThreshold();
      if (score.isActive(now, threshold) && (score.lastLogAt == 0L || now - score.lastLogAt >= 15_000L)) {
         score.lastLogAt = now;
         LOGGER.info("[AreaAnomalySignal] ACTIVE chunk={},{} source={} detail={} score={} thresholdPct={} pos={}",
            ChunkPos.getPackedX(chunkKey), ChunkPos.getPackedZ(chunkKey), kind, detail,
            String.format(java.util.Locale.ROOT, "%.2f", after),
            Math.min(100, Math.round(after * 100.0 / threshold)),
            pos == null ? "none" : pos.getX() + "," + pos.getY() + "," + pos.getZ());
      }
   }

   private void removeWeakestChunk(long now) {
      Long weakestKey = null;
      double weakestScore = Double.MAX_VALUE;
      for (Map.Entry<Long, ActivityScore> entry : this.activityByChunk.entrySet()) {
         double value = entry.getValue().scoreAt(now);
         if (value >= weakestScore) continue;
         weakestScore = value;
         weakestKey = entry.getKey();
      }
      if (weakestKey != null) this.activityByChunk.remove(weakestKey);
   }

   private void pruneState(long now) {
      long retentionMs = Math.round(this.retentionSeconds.getValue()) * 1_000L;
      Iterator<Map.Entry<Long, ActivityScore>> activity = this.activityByChunk.entrySet().iterator();
      while (activity.hasNext()) {
         ActivityScore score = activity.next().getValue();
         score.amethystAnomalyCount(now, retentionMs);
         if (now - score.lastSignalAt > retentionMs || score.scoreAt(now) < 0.1) activity.remove();
      }
      this.chunkBaselineUntil.entrySet().removeIf(entry -> entry.getValue() <= now);
      if (this.tickCounter % 20 == 0) {
         this.lastBlockChange.entrySet().removeIf(entry -> now - entry.getValue() > 5_000L);
         this.seenItemEntities.entrySet().removeIf(entry -> now - entry.getValue() > 30_000L);
         this.chunkPacketsInFlight.entrySet().removeIf(entry -> now - entry.getValue() > 5_000L);
         this.lastPlayerAction.entrySet().removeIf(entry -> now - entry.getValue() > 10_000L);
         this.recentLocalActions.entrySet().removeIf(entry -> entry.getValue() <= now);
         this.recentLocalItemSources.entrySet().removeIf(entry -> entry.getValue() <= now);
      }
   }

   private void rememberLocalActionPacket(Object packet, MinecraftClient client) {
      long now = System.currentTimeMillis();
      if (packet instanceof PlayerActionC2SPacket action) {
         PlayerActionC2SPacket.Action type = action.getAction();
         if (type == PlayerActionC2SPacket.Action.START_DESTROY_BLOCK
            || type == PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK) {
            BlockPos pos = action.getPos();
            this.rememberPosition(this.recentLocalActions, pos, now + LOCAL_MINING_GRACE_MS);
            this.rememberPosition(this.recentLocalItemSources, pos, now + LOCAL_MINING_GRACE_MS);
         } else if ((type == PlayerActionC2SPacket.Action.DROP_ITEM
            || type == PlayerActionC2SPacket.Action.DROP_ALL_ITEMS) && client.player != null) {
            BlockPos playerPos = client.player.getBlockPos();
            this.rememberPosition(this.recentLocalActions, playerPos, now + LOCAL_DROP_GRACE_MS);
            this.rememberPosition(this.recentLocalItemSources, playerPos, now + LOCAL_DROP_GRACE_MS);
         }
      } else if (packet instanceof PlayerInteractBlockC2SPacket interaction) {
         var hit = interaction.getBlockHitResult();
         BlockPos target = hit.getBlockPos();
         long expiresAt = now + LOCAL_INTERACTION_GRACE_MS;
         this.rememberPosition(this.recentLocalActions, target, expiresAt);
         this.rememberPosition(this.recentLocalActions, target.offset(hit.getSide()), expiresAt);
      }
   }

   private void rememberPosition(Map<Long, Long> positions, BlockPos pos, long expiresAt) {
      if (pos == null) return;
      if (positions.size() >= MAX_LOCAL_ACTION_POSITIONS && !positions.containsKey(pos.asLong())) {
         long now = System.currentTimeMillis();
         positions.entrySet().removeIf(entry -> entry.getValue() <= now);
         if (positions.size() >= MAX_LOCAL_ACTION_POSITIONS) return;
      }
      positions.merge(pos.asLong(), expiresAt, Math::max);
   }

   private boolean isRecentLocalAction(BlockPos pos, long now) {
      return this.isRecentPosition(this.recentLocalActions, pos, now);
   }

   private boolean isRecentPosition(Map<Long, Long> positions, BlockPos pos, long now) {
      if (pos == null) return false;
      Long expiresAt = positions.get(pos.asLong());
      if (expiresAt == null) return false;
      if (expiresAt > now) return true;
      positions.remove(pos.asLong(), expiresAt);
      return false;
   }

   private boolean isNearRecentLocalItemSource(BlockPos pos, long now) {
      for (int dx = -1; dx <= 1; dx++) {
         for (int dy = -1; dy <= 1; dy++) {
            for (int dz = -1; dz <= 1; dz++) {
               BlockPos source = pos.add(dx, dy, dz);
               if (this.isRecentPosition(this.recentLocalItemSources, source, now)) return true;
            }
         }
      }
      return false;
   }

   private boolean isBaselining(long chunkKey, long now) {
      if (this.chunkPacketsInFlight.containsKey(chunkKey)) return true;
      Long until = this.chunkBaselineUntil.get(chunkKey);
      if (until == null) return false;
      if (until > now) return true;
      this.chunkBaselineUntil.remove(chunkKey);
      return false;
   }

   private boolean isWithinTrackingRadius(long chunkKey) {
      if (EventItemUse.player == null) return false;
      ChunkPos center = EventItemUse.player.getChunkPos();
      int radius = this.trackingRadiusChunks();
      return Math.max(Math.abs(ChunkPos.getPackedX(chunkKey) - center.x),
         Math.abs(ChunkPos.getPackedZ(chunkKey) - center.z)) <= radius;
   }

   private int trackingRadiusChunks() {
      return EventItemUse.options == null ? 16 : Math.max(8, EventItemUse.options.getClampedViewDistance() + 2);
   }

   private double activityThreshold() {
      return Math.max(1.0, 7.0 - this.sensitivity.getValue() * 0.55);
   }

   private static ActivityKind classifyBlockChange(BlockState oldState, BlockState newState) {
      String oldPath = Registries.BLOCK.getId(oldState.getBlock()).getPath();
      String newPath = Registries.BLOCK.getId(newState.getBlock()).getPath();
      if (oldPath.equals(newPath)) {
         if (isInteractivePath(newPath)) return ActivityKind.BLOCK_INTERACTION;
         return null;
      }
      if (isNaturalNoise(oldState) || isNaturalNoise(newState)) return null;
      if (oldState.isAir() && !newState.isAir()) return ActivityKind.BLOCK_PLACE;
      if (!oldState.isAir() && newState.isAir()) return ActivityKind.BLOCK_BREAK;
      return ActivityKind.BLOCK_REPLACE;
   }

   private static boolean isNaturalNoise(BlockState state) {
      String path = Registries.BLOCK.getId(state.getBlock()).getPath();
      if (!state.getFluidState().isEmpty()
         && (path.equals("water") || path.equals("lava") || path.equals("bubble_column"))) return true;
      return path.equals("fire") || path.equals("soul_fire") || path.equals("short_grass")
         || path.equals("tall_grass") || path.equals("fern") || path.equals("large_fern")
         || path.endsWith("_leaves") || path.endsWith("_sapling") || path.endsWith("_crop")
         || path.equals("wheat") || path.equals("carrots") || path.equals("potatoes")
         || path.equals("beetroots") || path.equals("nether_wart") || path.equals("sugar_cane")
         || path.equals("bamboo") || path.equals("kelp") || path.equals("kelp_plant")
         || path.equals("cave_vines") || path.equals("cave_vines_plant")
         || path.equals("sweet_berry_bush") || path.equals("snow") || path.equals("ice");
   }

   private static boolean isInteractivePath(String path) {
      return path.equals("chest") || path.equals("trapped_chest") || path.equals("ender_chest")
         || path.equals("barrel") || path.contains("shulker_box") || path.contains("furnace")
         || path.equals("hopper") || path.equals("dispenser") || path.equals("dropper")
         || path.endsWith("_door") || path.endsWith("_trapdoor") || path.endsWith("_fence_gate")
         || path.endsWith("_pressure_plate") || path.equals("tripwire_hook")
         || path.equals("lever") || path.endsWith("_button") || path.equals("lectern")
         || path.equals("crafting_table") || path.equals("brewing_stand") || path.equals("beacon")
         || path.equals("anvil") || path.equals("chipped_anvil") || path.equals("damaged_anvil")
         || path.equals("loom") || path.equals("cartography_table") || path.equals("stonecutter");
   }

   private static boolean isContainerPath(String path) {
      return path.equals("chest") || path.equals("trapped_chest") || path.equals("ender_chest")
         || path.equals("barrel") || path.contains("shulker_box") || path.contains("furnace")
         || path.equals("hopper") || path.equals("dispenser") || path.equals("dropper");
   }

   private static ActivityKind blockEntitySignal(String path) {
      if (path.contains("chest") || path.contains("barrel") || path.contains("shulker")
         || path.contains("furnace") || path.contains("hopper") || path.contains("dispenser")
         || path.contains("dropper")) return ActivityKind.CONTAINER_UPDATE;
      if (path.contains("sign") || path.contains("lectern") || path.contains("campfire")) {
         return path.contains("sign") ? ActivityKind.SIGN_UPDATE : ActivityKind.BLOCK_ENTITY_UPDATE;
      }
      return null;
   }

   private static ActivityKind blockEventSignal(String path, int action) {
      if (isContainerPath(path) && action == 1) return ActivityKind.CONTAINER_ACTION;
      if (isInteractivePath(path)) return ActivityKind.BLOCK_ACTION;
      return null;
   }

   private static boolean isActionSound(String path) {
      return path.startsWith("block.") && (path.contains(".break") || path.contains(".place")
         || path.contains(".open") || path.contains(".close") || path.contains(".activate")
         || path.contains(".deactivate") || path.contains(".click"));
   }

   private void startExample() {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.world == null || client.player == null) {
         LOGGER.warn("[AreaAnomalySignal] example ignored: enter a world first");
         return;
      }
      if (!this.isEnabled()) this.setEnabled(true, false);
      float yaw = (float)Math.toRadians(client.player.getYaw());
      double exampleX = client.player.getX() - Math.sin(yaw) * 8.0;
      double exampleZ = client.player.getZ() + Math.cos(yaw) * 8.0;
      this.exampleY = client.player.getY() - 0.05;
      this.exampleChunk = ChunkPos.toLong(((int)Math.floor(exampleX)) >> 4,
         ((int)Math.floor(exampleZ)) >> 4);
      this.exampleExpiresAt = System.currentTimeMillis() + EXAMPLE_DURATION_MS;
      LOGGER.info("[AreaAnomalySignal] example plate started chunk={},{} durationSeconds=60",
         ChunkPos.getPackedX(this.exampleChunk), ChunkPos.getPackedZ(this.exampleChunk));
   }

   private void clearState() {
      this.activityByChunk.clear();
      this.chunkBaselineUntil.clear();
      this.lastBlockChange.clear();
      this.amethystScanQueue.clear();
      this.queuedAmethystScans.clear();
      this.playerTrails.clear();
      this.lastPlayerAction.clear();
      this.seenItemEntities.clear();
      this.recentLocalActions.clear();
      this.recentLocalItemSources.clear();
      this.chunkPacketsInFlight.clear();
      while (this.packetSignals.poll() != null) this.pendingPacketSignals.decrementAndGet();
      this.tickCounter = 0;
      this.playerBaselineReady = false;
      this.itemBaselineReady = false;
      this.amethystScansInitialized = false;
      this.amethystSourceWasEnabled = false;
      this.exampleChunk = Long.MIN_VALUE;
      this.exampleExpiresAt = 0L;
      this.activityRenderer.clear();
      this.exampleRenderer.clear();
   }

   private record PacketSignal(BlockPos pos, int entityId, ActivityKind kind, String detail) {
   }

   private enum EvidenceFamily { PLAYER, BLOCK, INTERACTION, ITEM, SOUND, AMETHYST, AMETHYST_SURVEY }

   private enum ActivityKind {
      PLAYER_ENTER(5.5, EvidenceFamily.PLAYER, true, false, 750L),
      PLAYER_ACTION(3.8, EvidenceFamily.PLAYER, true, false, 900L),
      PLAYER_MOVE(3.8, EvidenceFamily.PLAYER, true, false, 1_500L),
      PLAYER_PRESENCE(1.1, EvidenceFamily.PLAYER, false, false, 10_000L),
      BLOCK_PLACE(4.0, EvidenceFamily.BLOCK, false, true, 900L),
      BLOCK_BREAK(3.8, EvidenceFamily.BLOCK, false, true, 900L),
      BLOCK_REPLACE(4.2, EvidenceFamily.BLOCK, false, true, 900L),
      BLOCK_MINING(4.5, EvidenceFamily.PLAYER, true, false, 900L),
      BLOCK_INTERACTION(3.8, EvidenceFamily.INTERACTION, false, false, 1_200L),
      CONTAINER_ACTION(4.0, EvidenceFamily.INTERACTION, true, false, 1_500L),
      CONTAINER_UPDATE(2.4, EvidenceFamily.INTERACTION, false, false, 1_500L),
      BLOCK_ENTITY_UPDATE(1.4, EvidenceFamily.INTERACTION, false, false, 1_500L),
      SIGN_UPDATE(3.8, EvidenceFamily.INTERACTION, true, false, 1_500L),
      BLOCK_ACTION(3.8, EvidenceFamily.INTERACTION, false, false, 1_200L),
      WORLD_SOUND(0.75, EvidenceFamily.SOUND, false, false, 2_000L),
      ITEM_DROP(1.2, EvidenceFamily.ITEM, false, false, 2_000L),
      AMETHYST_ANOMALY(4.8, EvidenceFamily.AMETHYST, true, false, 1_000L),
      AMETHYST_SURVEY(2.0, EvidenceFamily.AMETHYST_SURVEY, false, false, 0L);

      private final double weight;
      private final EvidenceFamily family;
      private final boolean direct;
      private final boolean blockEdit;
      private final long cooldownMs;

      ActivityKind(double weight, EvidenceFamily family, boolean direct, boolean blockEdit, long cooldownMs) {
         this.weight = weight;
         this.family = family;
         this.direct = direct;
         this.blockEdit = blockEdit;
         this.cooldownMs = cooldownMs;
      }
   }

   private static final class ActivityScore {
      double score;
      long lastSignalAt;
      long lastDecayAt;
      long lastLogAt;
      long lastDirectSignalAt;
      final Map<SignalKey, Long> signalCooldowns = new HashMap<>();
      final EnumMap<EvidenceFamily, Long> familyEvidenceAt = new EnumMap<>(EvidenceFamily.class);
      final Map<Long, Long> recentBlockEdits = new HashMap<>();
      final Map<Long, Long> recentAmethystTransitions = new HashMap<>();
      final Map<Long, Long> amethystFindings = new HashMap<>();

      ActivityScore(long now) {
         this.lastSignalAt = now;
         this.lastDecayAt = now;
      }

      double scoreAt(long now) {
         long elapsed = Math.max(0L, now - this.lastDecayAt);
         if (elapsed > 0L) {
            this.score *= Math.pow(0.5, elapsed / (double)SCORE_HALF_LIFE_MS);
            this.lastDecayAt = now;
         }
         return this.score;
      }

      boolean add(ActivityKind kind, BlockPos pos, long chunkKey, long now) {
         this.scoreAt(now);
         long positionKey = pos == null ? chunkKey : pos.asLong();
         long subjectKey = kind.family == EvidenceFamily.SOUND || kind.family == EvidenceFamily.ITEM
            ? chunkKey : positionKey;
         SignalKey signalKey = new SignalKey(subjectKey, kind);
         Long previousSignal = this.signalCooldowns.get(signalKey);
         if (previousSignal != null && now - previousSignal < kind.cooldownMs) return false;
         this.signalCooldowns.put(signalKey, now);
         if (kind == ActivityKind.AMETHYST_SURVEY) {
            if (pos == null || this.amethystFindings.putIfAbsent(positionKey, now) != null) return false;
         } else if (kind == ActivityKind.AMETHYST_ANOMALY) {
            this.amethystFindings.put(positionKey, now);
            this.recentAmethystTransitions.put(positionKey, now);
         }
         if (kind.blockEdit && pos != null) this.recentBlockEdits.put(positionKey, now);
         this.familyEvidenceAt.put(kind.family, now);
         if (kind.direct) this.lastDirectSignalAt = now;
         this.score = Math.min(40.0, this.score + kind.weight);
         this.lastSignalAt = now;
         this.pruneEvidence(now);
         return true;
      }

      boolean isActive(long now, double threshold) {
         if (this.scoreAt(now) < threshold) return false;
         if (this.lastDirectSignalAt > 0L && now - this.lastDirectSignalAt <= EVIDENCE_WINDOW_MS) return true;
         int independentFamilies = 0;
         for (Map.Entry<EvidenceFamily, Long> entry : this.familyEvidenceAt.entrySet()) {
            if (entry.getKey() == EvidenceFamily.AMETHYST_SURVEY) continue;
            if (now - entry.getValue() <= EVIDENCE_WINDOW_MS) independentFamilies++;
         }
         if (independentFamilies >= 2) return true;
         if (this.countRecent(this.recentBlockEdits, now) >= 3) return true;
         if (this.countRecent(this.recentAmethystTransitions, now) >= 2) return true;
         return this.amethystFindings.size() >= 2;
      }

      int amethystAnomalyCount(long now, long retentionMs) {
         this.amethystFindings.entrySet().removeIf(entry -> now - entry.getValue() > retentionMs);
         return this.amethystFindings.size();
      }

      private int countRecent(Map<Long, Long> positions, long now) {
         positions.entrySet().removeIf(entry -> now - entry.getValue() > EVIDENCE_WINDOW_MS);
         return positions.size();
      }

      private void pruneEvidence(long now) {
         this.signalCooldowns.entrySet().removeIf(entry -> now - entry.getValue() > 30_000L);
         this.recentBlockEdits.entrySet().removeIf(entry -> now - entry.getValue() > EVIDENCE_WINDOW_MS);
         this.recentAmethystTransitions.entrySet().removeIf(entry -> now - entry.getValue() > EVIDENCE_WINDOW_MS);
      }
   }

   private record SignalKey(long subject, ActivityKind kind) { }

   private static final class PlayerTrail {
      long chunkKey;
      double x;
      double y;
      double z;
      long lastSignalAt;
      double distanceSinceSignal;

      PlayerTrail(long chunkKey, double x, double y, double z, long now) {
         this.chunkKey = chunkKey;
         this.x = x;
         this.y = y;
         this.z = z;
         this.lastSignalAt = now;
      }
   }
}
