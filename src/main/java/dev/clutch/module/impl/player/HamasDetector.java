package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.utils.render.ChunkFlagRenderer;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Sf;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ItemEntity;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.util.Identifier;
import dev.clutch.utils.light.ChunkLightCache;
import dev.clutch.utils.light.ChunkLightSnapshot;
import dev.clutch.utils.light.ChunkPacketIntake;
import dev.clutch.utils.light.LightSectionStatus;
import net.minecraft.registry.Registries;
import dev.clutch.module.impl.misc.ActivityInspector;
import org.joml.Matrix4f;
import dev.clutch.module.impl.render.Optimization;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ModuleAnnotation(
   name = "Hamas Detector",
   category = Category.PLAYER,
   desc = "Scores loaded chunks for multiple signs of player-built bases"
)
@Environment(EnvType.CLIENT)
public final class HamasDetector extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/HamasDetector");
   private static final int MAX_PENDING_SIGNALS = 4096;
   private static final int MAX_MARKERS = 128;
   private static final long HALF_LIFE_NANOS = 18_000_000_000L;
   private static final long EVIDENCE_WINDOW_NANOS = 12_000_000_000L;
   private static final long SIGNAL_COOLDOWN_NANOS = 450_000_000L;
   private static final long RETENTION_NANOS = 75_000_000_000L;

   private static RenderPipeline markerPipeline;
   private static RenderLayer markerLayer;
   private static RenderLayer markerUnderlayLayer;
   private static RenderPipeline pillarPipeline;
   private static RenderLayer pillarLayer;
   public final SliderSetting scanRadius = new SliderSetting(this, "Scan Radius", 14.0F, 4.0F, 48.0F, 1.0F);
   public final SliderSetting baseSensitivity = new SliderSetting(this, "Sensitivity", 25.0F, 1.0F, 30.0F, 1.0F);
   public final SliderSetting scanBudget = new SliderSetting(this, "Scan Budget", 8.0F, 1.0F, 64.0F, 1.0F);
   private final SliderSetting renderAlpha = new SliderSetting("Alpha", 190.0F, 1.0F, 255.0F, 1.0F);
   private final BooleanSetting strictMode = new BooleanSetting("Strict Mode", false);
   private final BooleanSetting amethystAlignment = new BooleanSetting("Amethyst Alignment", true);
   private final BooleanSetting mediaFinderAlignment = new BooleanSetting("Media Finder Alignment", false);
   private final BooleanSetting kelp = new BooleanSetting("Kelp", false);
   private final BooleanSetting caveVines = new BooleanSetting("Cave Vines", false);
   private final BooleanSetting vines = new BooleanSetting("Vines", false);
   private final BooleanSetting amethyst = new BooleanSetting("Amethyst", true);
   private final BooleanSetting bamboo = new BooleanSetting("Bamboo", false);
   private final BooleanSetting cocoa = new BooleanSetting("Cocoa", false);
   private final BooleanSetting beeNest = new BooleanSetting("Bee Nest", false);
   private final BooleanSetting rotatedDeepslate = new BooleanSetting("Rotated Deepslate", true);
   private final BooleanSetting torchLight = new BooleanSetting("Torch Light", true);
   private final BooleanSetting itemPiles = new BooleanSetting("Item Piles", true);
   private final BooleanSetting emptyAreas = new BooleanSetting("Empty Areas", true);
   private final BooleanSetting placedBlocks = new BooleanSetting("Placed Blocks", true);
   private final BooleanSetting oneByOneShafts = new BooleanSetting("1x1 Shafts", true);
   private final BooleanSetting threeByThreePockets = new BooleanSetting("3x3 Pockets", true);
   private final BooleanSetting oneByOneHoles = new BooleanSetting("1x1 Holes", true);
   private final BooleanSetting sealedBases = new BooleanSetting("Sealed Bases", true);
   private final SliderSetting maxHoles = new SliderSetting("Max Holes", 8.0F, 1.0F, 64.0F, 1.0F);
   private final SliderSetting chestThreshold = new SliderSetting("Chest Threshold", 5.0F, 1.0F, 100.0F, 1.0F);
   private final BooleanSetting oldChunks = new BooleanSetting("Old Chunks", true);
   private final BooleanSetting ignoreTrialChambers = new BooleanSetting("Ignore Trial Chambers", false);
   private final SliderSetting trialChamberThreshold = new SliderSetting("Trial Chamber Threshold", 50.0F, 1.0F, 500.0F, 1.0F);
   private final BooleanSetting bypass = new BooleanSetting("Bypass", true);
   private final BooleanSetting showLitOnly = new BooleanSetting("Media Chunk +", true);
   private final BooleanSetting activityHighlight = new BooleanSetting("Activity", true);
   private final SliderSetting activityRadius = new SliderSetting("Activity Radius", 64.0F, 16.0F, 256.0F, 1.0F);
   public final Tf activityColor = new Tf(this, "Activity Color", new Color(255, 40, 40, 255).getRGB());
   private final BooleanSetting frontPriority = new BooleanSetting("Front Priority", true);
   private final SliderSetting frontAngle = new SliderSetting("Front Angle", 120.0F, 10.0F, 180.0F, 1.0F);
   private final SliderSetting unloadRadius = new SliderSetting("Unload Radius", 400.0F, 64.0F, 1200.0F, 1.0F);
   private final BooleanSetting autoMarkRaided = new BooleanSetting("Auto Mark Raided", true);
   private final SliderSetting loadRadius = new SliderSetting("Load Radius", 16.0F, 4.0F, 48.0F, 1.0F);
   private final BooleanSetting forceLoad = new BooleanSetting("Force Load", true);
   public final Tf chunkColor = new Tf(this, "Chunk Color", new Color(255, 45, 95).getRGB());
   public final Sf testPillarButton = new Sf(this, "Test Pillar (60s)", this::startTestPillar);

   public final MultiSetting structures = new MultiSetting(this, "Structure Checks",
      this.oneByOneHoles, this.oneByOneShafts, this.threeByThreePockets, this.sealedBases,
      this.rotatedDeepslate, this.placedBlocks, this.emptyAreas, this.oldChunks);
   public final MultiSetting signals = new MultiSetting(this, "Evidence",
      this.kelp, this.caveVines, this.vines, this.amethyst, this.bamboo, this.cocoa,
      this.beeNest, this.torchLight, this.itemPiles, this.bypass);
   public final MultiSetting behavior = new MultiSetting(this, "Behavior",
      this.strictMode, this.ignoreTrialChambers, this.showLitOnly, this.activityHighlight,
      this.frontPriority, this.autoMarkRaided, this.forceLoad);
   public final MultiSetting alignment = new MultiSetting(this, "Alignment",
      this.amethystAlignment, this.mediaFinderAlignment);

   private final ConcurrentLinkedQueue<Signal> pendingSignals = new ConcurrentLinkedQueue<>();
   private final AtomicInteger pendingCount = new AtomicInteger();
   private final Map<BlockPos, ChunkActivity> activity = new HashMap<>();
   private final Set<Long> lightCandidateChunks = ConcurrentHashMap.newKeySet();
   private final ConcurrentLinkedQueue<Long> baseScanQueue = new ConcurrentLinkedQueue<>();
   private final Set<Long> queuedBaseScans = ConcurrentHashMap.newKeySet();
   private final Set<Long> scannedBaseChunks = ConcurrentHashMap.newKeySet();
   private final Map<Long, Integer> scanRetries = new HashMap<>();
   private final Map<Long, BaseCandidate> baseCandidates = new HashMap<>();
   private final Map<Long, BaseEvidence> baseEvidence = new HashMap<>();
   private final Map<Long, BaseCluster> clustersByLeader = new HashMap<>();
   private final Set<Long> activeClusters = ConcurrentHashMap.newKeySet();
   private final Set<Long> raidedChunks = new HashSet<>();
   private final Map<Long, Integer> clusterPeaks = new HashMap<>();
   private final Map<Long, List<Long>> previousClusterMembers = new HashMap<>();
   private final Map<Long, Integer> collapseTicks = new HashMap<>();
   private final BufferAllocator allocator = new BufferAllocator(131072);
   private final BufferAllocator underlayAllocator = new BufferAllocator(65536);
   private final BufferAllocator pillarAllocator = new BufferAllocator(65536);
   private long worldKey;
   private long lastRenderStatusLogMs;
   private long lastRenderErrorLogMs;
   private long testPillarExpiresAtMs;
   private double testPillarX;
   private double testPillarZ;
   private static volatile long lastSignalLogNanos;
   private static volatile boolean pipelineReadyLogged;
   private int baseScanTick;
   private int lastScanCenterX = Integer.MIN_VALUE;
   private int lastScanCenterZ = Integer.MIN_VALUE;
   private Integer savedRenderDistance;
   private Integer savedSimulationDistance;
   private ChunkPos lastPlayerChunk;

   @Override
   protected void onEnable() {
      clearState();
      this.worldKey = EventItemUse.world == null ? 0L : EventItemUse.world.getRegistryKey().getValue().hashCode();
      if (this.forceLoad.getValue() && EventItemUse.options != null) {
         this.savedRenderDistance = EventItemUse.options.getViewDistance().getValue();
         this.savedSimulationDistance = EventItemUse.options.getSimulationDistance().getValue();
         applyLoadBoost();
      }
      queueNearbyLoadedChunks();
      super.onEnable();
   }

   private void applyLoadBoost() {
      int radius = Math.round(this.loadRadius.getValue());
      if (EventItemUse.options == null) return;
      if (EventItemUse.options.getViewDistance().getValue() < radius) {
         EventItemUse.options.getViewDistance().setValue(radius);
      }
      if (EventItemUse.options.getSimulationDistance().getValue() < radius) {
         EventItemUse.options.getSimulationDistance().setValue(radius);
      }
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend() || EventItemUse.world == null || EventItemUse.player == null) return;

      Object packet = event.getPacket();
      if (this.bypass.getValue()) {
         if (packet instanceof ChunkDataS2CPacket chunk) {
            ChunkPacketIntake.offer(chunk.getChunkX(), chunk.getChunkZ(), chunk.getLightData());
         } else if (packet instanceof LightUpdateS2CPacket light) {
            ChunkPacketIntake.offer(light.getChunkX(), light.getChunkZ(), light.getData());
            queueBaseScan(light.getChunkX(), light.getChunkZ());
         }
      }
      if (packet instanceof ChunkDataS2CPacket chunkData) {
         queueBaseScan(chunkData.getChunkX(), chunkData.getChunkZ());
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (event.getChunk() != null) {
         long key = ChunkPos.toLong(event.getChunkX(), event.getChunkZ());
         this.scannedBaseChunks.remove(key);
         queueBaseScan(event.getChunkX(), event.getChunkZ());
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      BlockPos pos = event.getPos();
      if (pos != null) {
         int chunkX = pos.getX() >> 4;
         int chunkZ = pos.getZ() >> 4;
         this.scannedBaseChunks.remove(ChunkPos.toLong(chunkX, chunkZ));
         queueBaseScan(chunkX, chunkZ);
      }
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      ChunkPos pos = event.getPos();
      if (pos == null) return;
      long key = ChunkPos.toLong(pos.x, pos.z);
      this.baseCandidates.remove(key);
      this.baseEvidence.remove(key);
      this.queuedBaseScans.remove(key);
      this.scannedBaseChunks.remove(key);
      this.baseScanQueue.remove(key);
   }

   private void enqueueLocalizedUpdate(ChunkDeltaUpdateS2CPacket packet) {
      List<BlockPos> changed = new ArrayList<>();
      packet.visitUpdates((pos, state) -> {
         if (changed.size() < 128) changed.add(pos.toImmutable());
      });
      if (changed.size() < 4) return;

      int minX = Integer.MAX_VALUE;
      int minY = Integer.MAX_VALUE;
      int minZ = Integer.MAX_VALUE;
      int maxX = Integer.MIN_VALUE;
      int maxY = Integer.MIN_VALUE;
      int maxZ = Integer.MIN_VALUE;
      for (BlockPos pos : changed) {
         minX = Math.min(minX, pos.getX());
         minY = Math.min(minY, pos.getY());
         minZ = Math.min(minZ, pos.getZ());
         maxX = Math.max(maxX, pos.getX());
         maxY = Math.max(maxY, pos.getY());
         maxZ = Math.max(maxZ, pos.getZ());
      }
      if (maxX - minX > 8 || maxY - minY > 6 || maxZ - minZ > 8) return;
      for (BlockPos pos : changed) enqueue(pos, SignalType.MULTI_BLOCK);
   }

   private void enqueueBlockEvent(BlockEventS2CPacket packet) {
      String blockId = net.minecraft.registry.Registries.BLOCK.getId(packet.getBlock()).getPath();
      int type = packet.getType();
      if (blockId.equals("chest") || blockId.equals("trapped_chest") || blockId.equals("ender_chest")) {
         if (type == 1) enqueue(packet.getPos(), SignalType.CONTAINER);
      } else if (blockId.equals("piston") || blockId.equals("sticky_piston")) {
         enqueue(packet.getPos(), SignalType.MECHANISM);
      }
   }

   private void enqueue(BlockPos pos, SignalType type) {
      if (pos == null) return;
      BlockPos point = pos.toImmutable();
      int chunkX = point.getX() >> 4;
      int chunkZ = point.getZ() >> 4;
      int count = this.pendingCount.incrementAndGet();
      if (count > MAX_PENDING_SIGNALS) {
         this.pendingCount.decrementAndGet();
         LOGGER.warn("[HamasDetector] SIGNAL_DROPPED reason=queue_full type={} block={},{},{}",
            type, point.getX(), point.getY(), point.getZ());
         return;
      }
      this.pendingSignals.offer(new Signal(point, type));
      logSignal(type, point, count);
   }

   private static synchronized void logSignal(SignalType type, BlockPos pos, int queued) {
      long now = System.nanoTime();
      if (now - lastSignalLogNanos < 1_000_000_000L) return;
      lastSignalLogNanos = now;
      LOGGER.info("[HamasDetector] SIGNAL_RECEIVED type={} block={},{},{} queued={}", type,
         pos.getX(), pos.getY(), pos.getZ(), queued);
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         clearState();
         return;
      }

      long currentWorld = EventItemUse.world.getRegistryKey().getValue().hashCode();
      if (this.worldKey != currentWorld) {
         clearState();
         this.worldKey = currentWorld;
      }

      ChunkPos currentChunk = EventItemUse.player.getChunkPos();
      boolean jumped = this.lastPlayerChunk != null && chebyshev(currentChunk, this.lastPlayerChunk) > 32;
      if (jumped) {
         clearState();
         queueNearbyLoadedChunks();
      }
      this.lastPlayerChunk = currentChunk;
      int tick = ++this.baseScanTick;
      if (tick % 100 == 0) unloadFarChunks(currentChunk);
      if (tick % 200 == 0) {
         if (this.forceLoad.getValue() && this.savedRenderDistance != null) applyLoadBoost();
         queueNearbyLoadedChunks();
      }
      this.scanQueuedChunks(Math.round(this.scanBudget.getValue()));
      if (tick % 10 == 0) {
         recalcClusters();
         updateActivity();
         autoMarkRaided();
      }

   }

   private void removeWeakest() {
      Map.Entry<BlockPos, ChunkActivity> weakest = this.activity.entrySet().stream()
         .min(Comparator.comparingDouble(entry -> entry.getValue().evidence))
         .orElse(null);
      if (weakest != null) this.activity.remove(weakest.getKey());
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      clearState();
      this.worldKey = EventItemUse.world == null ? 0L : EventItemUse.world.getRegistryKey().getValue().hashCode();
   }

   private void clearState() {
      while (this.pendingSignals.poll() != null) this.pendingCount.decrementAndGet();
      this.activity.clear();
      this.lightCandidateChunks.clear();
      this.baseScanQueue.clear();
      this.queuedBaseScans.clear();
      this.scannedBaseChunks.clear();
      this.scanRetries.clear();
      this.baseCandidates.clear();
      this.baseEvidence.clear();
      this.clustersByLeader.clear();
      this.activeClusters.clear();
      this.raidedChunks.clear();
      this.clusterPeaks.clear();
      this.previousClusterMembers.clear();
      this.collapseTicks.clear();
      this.baseScanTick = 0;
      this.lastScanCenterX = Integer.MIN_VALUE;
      this.lastScanCenterZ = Integer.MIN_VALUE;
      this.lastPlayerChunk = null;
   }

   private void unloadFarChunks(ChunkPos center) {
      double maxDistance = this.unloadRadius.getValue() * this.unloadRadius.getValue();
      int centerX = center.x * 16 + 8;
      int centerZ = center.z * 16 + 8;
      Set<Long> tracked = new HashSet<>(this.baseCandidates.keySet());
      tracked.addAll(this.scannedBaseChunks);
      for (long key : tracked) {
         ChunkPos pos = new ChunkPos(key);
         double dx = pos.x * 16.0 + 8.0 - centerX;
         double dz = pos.z * 16.0 + 8.0 - centerZ;
         if (dx * dx + dz * dz > maxDistance) {
            this.baseCandidates.remove(key);
            this.baseEvidence.remove(key);
            this.scannedBaseChunks.remove(key);
            this.queuedBaseScans.remove(key);
            this.baseScanQueue.remove(key);
         }
      }
   }

   private static int chebyshev(ChunkPos a, ChunkPos b) {
      return Math.max(Math.abs(a.x - b.x), Math.abs(a.z - b.z));
   }

   private void recalcClusters() {
      this.clustersByLeader.clear();
      Set<Long> remaining = new HashSet<>(this.baseCandidates.keySet());
      while (!remaining.isEmpty()) {
         long seed = remaining.iterator().next();
         ArrayList<Long> members = new ArrayList<>();
         ArrayDeque<Long> queue = new ArrayDeque<>();
         queue.add(seed);
         remaining.remove(seed);
         int minX = Integer.MAX_VALUE;
         int maxX = Integer.MIN_VALUE;
         int minZ = Integer.MAX_VALUE;
         int maxZ = Integer.MIN_VALUE;
         long leader = seed;
         int leaderScore = Integer.MIN_VALUE;
         int totalScore = 0;
         int amethystScore = 0;
         boolean deepAmethyst = false;
         long weightSum = 0L;
         double weightedX = 0.0;
         double weightedZ = 0.0;

         while (!queue.isEmpty()) {
            long key = queue.removeFirst();
            members.add(key);
            ChunkPos pos = new ChunkPos(key);
            minX = Math.min(minX, pos.x);
            maxX = Math.max(maxX, pos.x);
            minZ = Math.min(minZ, pos.z);
            maxZ = Math.max(maxZ, pos.z);
            BaseCandidate candidate = this.baseCandidates.get(key);
            int score = candidate.score;
            totalScore += score;
            if (candidate.reason.equals("amethyst") || candidate.reason.equals("amethyst deep")) {
               amethystScore += score;
               if (candidate.reason.equals("amethyst deep")) deepAmethyst = true;
            }
            int weight = Math.max(1, score - Math.round(this.baseSensitivity.getValue()) + 1);
            weightSum += weight;
            weightedX += (double)weight * pos.x;
            weightedZ += (double)weight * pos.z;
            if (score > leaderScore) {
               leaderScore = score;
               leader = key;
            }
            for (int dx = -1; dx <= 1; dx++) {
               for (int dz = -1; dz <= 1; dz++) {
                  if (dx == 0 && dz == 0) continue;
                  long adjacent = ChunkPos.toLong(pos.x + dx, pos.z + dz);
                  if (remaining.remove(adjacent)) queue.addLast(adjacent);
               }
            }
         }

         int clusterScore = totalScore + Math.min(20, members.size() * 3);
         double centroidX = weightSum == 0L ? 0.0 : weightedX / weightSum;
         double centroidZ = weightSum == 0L ? 0.0 : weightedZ / weightSum;
         double centerX = centroidX * 16.0 + 8.5;
         double centerZ = centroidZ * 16.0 + 8.5;
         double radius = 0.0;
         for (long member : members) {
            ChunkPos pos = new ChunkPos(member);
            double dx = pos.x * 16.0 + 8.5 - centerX;
            double dz = pos.z * 16.0 + 8.5 - centerZ;
            radius = Math.max(radius, Math.sqrt(dx * dx + dz * dz));
         }
         this.clustersByLeader.put(leader, new BaseCluster(leader, minX, maxX, minZ, maxZ, clusterScore,
            centroidX, centroidZ, amethystScore, radius + 12.0, deepAmethyst, List.copyOf(members)));
      }
   }

   private double[] clusterCenter(BaseCluster cluster) {
      double boundsX = (cluster.minChunkX + cluster.maxChunkX + 1) * 8.0;
      double boundsZ = (cluster.minChunkZ + cluster.maxChunkZ + 1) * 8.0;
      double centerX = boundsX;
      double centerZ = boundsZ;
      if (this.amethystAlignment.getValue()) {
         centerX = cluster.centroidX * 16.0 + 8.5;
         centerZ = cluster.centroidZ * 16.0 + 8.5;
      } else if (this.mediaFinderAlignment.getValue()) {
         if (cluster.amethystScore > 0) {
            double scale = Math.min(1.0, cluster.amethystScore / 24.0);
            double shift = (2.0 + 2.0 * scale) * 16.0;
            double dx = cluster.centroidX * 16.0 + 8.0 - boundsX;
            double dz = cluster.centroidZ * 16.0 + 8.0 - boundsZ;
            double length = Math.sqrt(dx * dx + dz * dz);
            if (length < 0.5) {
               dx = 16.0;
               dz = 16.0;
               length = Math.sqrt(512.0);
            }
            centerX = boundsX + dx / length * shift;
            centerZ = boundsZ + dz / length * shift;
         } else {
            double scale = Math.min(1.0, cluster.score / 80.0);
            centerX = boundsX + (cluster.centroidX * 16.0 + 8.0 - boundsX) * 0.55 * scale;
            centerZ = boundsZ + (cluster.centroidZ * 16.0 + 8.0 - boundsZ) * 0.55 * scale;
         }
      }
      return new double[]{centerX, centerZ};
   }

   private double clusterHalfSize(BaseCluster cluster) {
      if (this.amethystAlignment.getValue()) return Math.min(96.0, cluster.radius);
      double scale = Math.min(1.0, cluster.score / 80.0);
      double sizeScale = this.mediaFinderAlignment.getValue() ? 1.0 + 0.28 * scale
         : 1.0 + 0.08 * ((Math.sin(System.currentTimeMillis() * 0.002) + 1.0) / 2.0);
      return Math.min(96.0, Math.max((cluster.maxChunkX - cluster.minChunkX + 1) * 8.0 * sizeScale,
         (cluster.maxChunkZ - cluster.minChunkZ + 1) * 8.0 * sizeScale));
   }

   private void updateActivity() {
      this.activeClusters.clear();
      if (!this.activityHighlight.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      double radius = this.activityRadius.getValue();
      double radiusSquared = radius * radius;
      for (BaseCluster cluster : this.clustersByLeader.values()) {
         double centerX = (cluster.minChunkX + cluster.maxChunkX + 1) * 8.0;
         double centerZ = (cluster.minChunkZ + cluster.maxChunkZ + 1) * 8.0;
         for (net.minecraft.entity.player.PlayerEntity other : EventItemUse.world.getPlayers()) {
            if (other == EventItemUse.player) continue;
            double dx = other.getX() - centerX;
            double dz = other.getZ() - centerZ;
            if (dx * dx + dz * dz <= radiusSquared) {
               this.activeClusters.add(cluster.leader);
               break;
            }
         }
      }
   }

   private void autoMarkRaided() {
      if (!this.autoMarkRaided.getValue()) {
         this.clusterPeaks.clear();
         this.previousClusterMembers.clear();
         this.collapseTicks.clear();
         return;
      }
      Map<Long, Integer> nextPeaks = new HashMap<>();
      Map<Long, List<Long>> nextMembers = new HashMap<>();
      for (BaseCluster cluster : this.clustersByLeader.values()) {
         long leader = cluster.leader;
         if (this.raidedChunks.contains(leader)) continue;
         int peak = Math.max(this.clusterPeaks.getOrDefault(leader, cluster.score), cluster.score);
         nextPeaks.put(leader, peak);
         nextMembers.put(leader, cluster.members);
         if (this.clusterPeaks.containsKey(leader) && peak >= 60 && cluster.score <= peak * 0.55) {
            int ticks = this.collapseTicks.getOrDefault(leader, 0) + 1;
            if (ticks >= 2) {
               this.collapseTicks.remove(leader);
               markClusterRaided(cluster);
            } else {
               this.collapseTicks.put(leader, ticks);
            }
         } else {
            this.collapseTicks.remove(leader);
         }
      }
      for (Map.Entry<Long, List<Long>> previous : this.previousClusterMembers.entrySet()) {
         long leader = previous.getKey();
         if (!this.raidedChunks.contains(leader) && !this.clustersByLeader.containsKey(leader)
            && this.clusterPeaks.getOrDefault(leader, 0) >= 60) {
            this.collapseTicks.remove(leader);
            this.raidedChunks.addAll(previous.getValue());
         }
      }
      this.clusterPeaks.clear();
      this.clusterPeaks.putAll(nextPeaks);
      this.previousClusterMembers.clear();
      this.previousClusterMembers.putAll(nextMembers);
   }

   private void markClusterRaided(BaseCluster cluster) {
      ArrayDeque<Long> queue = new ArrayDeque<>();
      Set<Long> members = new HashSet<>();
      queue.add(cluster.leader);
      members.add(cluster.leader);
      while (!queue.isEmpty()) {
         ChunkPos pos = new ChunkPos(queue.removeFirst());
         for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
               if (dx == 0 && dz == 0) continue;
               long adjacent = ChunkPos.toLong(pos.x + dx, pos.z + dz);
               if (this.baseCandidates.containsKey(adjacent) && members.add(adjacent)) queue.addLast(adjacent);
            }
         }
      }
      this.raidedChunks.addAll(members);
      for (long member : members) {
         this.baseCandidates.remove(member);
         this.baseEvidence.remove(member);
      }
   }

   private static boolean isActivityInspectorEnabled() {
      ActivityInspector inspector = ActivityInspector.getInstance();
      return inspector != null && inspector.isEnabled();
   }

   private void collectLightCandidates() {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      ActivityInspector inspector = ActivityInspector.getInstance();
      int minY = inspector == null ? -64 : inspector.getAlertMinY();
      int maxY = inspector == null ? 62 : inspector.getAlertMaxY();
      int minSections = inspector == null ? 1 : inspector.getMinSections();
      ChunkPos center = EventItemUse.player.getChunkPos();
      Set<Long> current = new HashSet<>();
      for (int cx = center.x - 16; cx <= center.x + 16; cx++) {
         for (int cz = center.z - 16; cz <= center.z + 16; cz++) {
            long key = ChunkPos.toLong(cx, cz);
            ChunkLightSnapshot snapshot = ChunkLightCache.SNAPSHOTS.get(key);
            if (snapshot == null || countBaseSignalSections(snapshot, minY, maxY) < minSections) continue;
            current.add(key);
            if (this.lightCandidateChunks.add(key)) {
               enqueue(new BlockPos((cx << 4) + 8, 64, (cz << 4) + 8), SignalType.BASE_LIGHT);
               LOGGER.info("[HamasDetector] BASE_LIGHT_CANDIDATE chunk={},{} anomalousSections={} confirmed={}",
                  cx, cz, countBaseSignalSections(snapshot, minY, maxY), ChunkLightCache.isActivityAlerted(key));
            }
         }
      }
      this.lightCandidateChunks.retainAll(current);
   }

   private static int countBaseSignalSections(ChunkLightSnapshot snapshot, int minY, int maxY) {
      int anomalous = 0;
      for (int i = 1; i <= snapshot.sectionCount; i++) {
         int sectionBottomY = (snapshot.bottomSectionY + i - 1) * 16;
         int sectionTopY = sectionBottomY + 15;
         if (sectionTopY < -64 || sectionBottomY > 184 || sectionTopY < minY || sectionTopY >= maxY) continue;
         if (snapshot.sky[i] == LightSectionStatus.ZEROED_PRESENT) anomalous++;
      }
      return anomalous;
   }

   private void queueBaseScan(int chunkX, int chunkZ) {
      if (EventItemUse.player == null) return;
      ChunkPos center = EventItemUse.player.getChunkPos();
      int radius = Math.max(4, Math.round(this.scanRadius.getValue()));
      if (Math.max(Math.abs(chunkX - center.x), Math.abs(chunkZ - center.z)) > radius) return;
      long key = ChunkPos.toLong(chunkX, chunkZ);
      if (this.queuedBaseScans.add(key)) this.baseScanQueue.offer(key);
   }

   private void queueNearbyLoadedChunks() {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      ChunkPos center = EventItemUse.player.getChunkPos();
      int radius = Math.max(4, Math.round(this.scanRadius.getValue()));
      this.baseCandidates.keySet().removeIf(key -> {
         ChunkPos pos = new ChunkPos(key);
         return Math.max(Math.abs(pos.x - center.x), Math.abs(pos.z - center.z)) > radius + 2;
      });
      this.baseEvidence.keySet().removeIf(key -> {
         ChunkPos pos = new ChunkPos(key);
         return Math.max(Math.abs(pos.x - center.x), Math.abs(pos.z - center.z)) > radius + 2;
      });
      this.scannedBaseChunks.removeIf(key -> {
         ChunkPos pos = new ChunkPos(key);
         return Math.max(Math.abs(pos.x - center.x), Math.abs(pos.z - center.z)) > radius + 2;
      });
      this.queuedBaseScans.removeIf(key -> {
         ChunkPos pos = new ChunkPos(key);
         return Math.max(Math.abs(pos.x - center.x), Math.abs(pos.z - center.z)) > radius;
      });
      this.baseScanQueue.removeIf(key -> {
         ChunkPos pos = new ChunkPos(key);
         return Math.max(Math.abs(pos.x - center.x), Math.abs(pos.z - center.z)) > radius;
      });
      List<ChunkPos> loaded = new ArrayList<>();
      for (int dx = -radius; dx <= radius; dx++) {
         for (int dz = -radius; dz <= radius; dz++) {
            int cx = center.x + dx;
            int cz = center.z + dz;
            if (EventItemUse.world.getChunkManager().isChunkLoaded(cx, cz)) loaded.add(new ChunkPos(cx, cz));
         }
      }
      if (this.frontPriority.getValue()) {
         Vec3d look = EventItemUse.player.getVelocity();
         double cosHalfAngle = Math.cos(Math.toRadians(this.frontAngle.getValue() / 2.0));
         loaded.sort((a, b) -> {
            int distance = Integer.compare(Math.max(Math.abs(a.x - center.x), Math.abs(a.z - center.z)),
               Math.max(Math.abs(b.x - center.x), Math.abs(b.z - center.z)));
            return distance != 0 ? distance : Double.compare(scanPriority(a, center, look.x, look.z, cosHalfAngle),
               scanPriority(b, center, look.x, look.z, cosHalfAngle));
         });
      } else {
         loaded.sort(Comparator.comparingInt(pos -> Math.max(Math.abs(pos.x - center.x), Math.abs(pos.z - center.z))));
      }
      for (ChunkPos pos : loaded) queueBaseScan(pos.x, pos.z);
   }

   private static double scanPriority(ChunkPos pos, ChunkPos center, double lookX, double lookZ, double cosHalfAngle) {
      int dx = pos.x - center.x;
      int dz = pos.z - center.z;
      double distance = Math.max(Math.abs(dx), Math.abs(dz));
      double length = Math.sqrt(dx * (double) dx + dz * (double) dz);
      boolean inFront = length == 0.0 || dx * lookX + dz * lookZ >= cosHalfAngle * length;
      return inFront ? distance : distance + 100000.0;
   }

   private void scanQueuedChunks(int budget) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      for (int scanned = 0; scanned < budget; scanned++) {
         Long key = this.baseScanQueue.poll();
         if (key == null) return;
         this.queuedBaseScans.remove(key);
         ChunkPos pos = new ChunkPos(key);
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.x, pos.z)) {
            retryScan(key, pos);
            continue;
         }
         WorldChunk chunk = EventItemUse.world.getChunk(pos.x, pos.z);
         if (chunk == null) {
            retryScan(key, pos);
            continue;
         }
         this.scanRetries.remove(key);
         if (!chunk.isEmpty()) this.scoreChunk(chunk);
         else this.baseCandidates.remove(key);
         this.scannedBaseChunks.add(key);
      }
   }

   private void retryScan(long key, ChunkPos pos) {
      int attempts = this.scanRetries.merge(key, 1, Integer::sum);
      if (attempts <= 20 && this.queuedBaseScans.add(key)) this.baseScanQueue.offer(key);
   }

   private void scoreChunk(WorldChunk chunk) {
      ChunkPos pos = chunk.getPos();
      ChunkSection[] sections = chunk.getSectionArray();
      int bottomSectionY = chunk.getBottomSectionCoord();
      int amethyst = 0;
      int budding = 0;
      int maxAmethystSection = 0;
      int geodeMaxY = Integer.MIN_VALUE;
      int amethystLightHits = 0;
      int deepSolid = 0;
      int bottomSolid = 0;
      int rotatedDeepslate = 0;
      int kelp = 0;
      int caveVines = 0;
      int vines = 0;
      int bamboo = 0;
      int cocoa = 0;
      int beeNests = 0;
      int fixtures = 0;
      int emptyDeepSamples = 0;
      int torches = 0;
      int chests = 0;
      int trialChamberBlocks = 0;
      int minY = Math.max(-58, EventItemUse.world.getBottomY());
      int maxY = Math.min(64, EventItemUse.world.getTopYInclusive());
      int scanHeight = Math.max(0, maxY - minY + 1);
      boolean doStructuralScan = this.oneByOneShafts.getValue() || this.threeByThreePockets.getValue() || this.oneByOneHoles.getValue();
      java.util.BitSet[] airColumns = doStructuralScan ? new java.util.BitSet[256] : null;
      long[][] dugMask = this.emptyAreas.getValue() ? new long[4][4] : null;
      if (airColumns != null) {
         for (int i = 0; i < airColumns.length; i++) airColumns[i] = new java.util.BitSet(scanHeight);
      }
      String strongestReason = "suspicious";

      for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
         ChunkSection section = sections[sectionIndex];
         int sectionY = (bottomSectionY + sectionIndex) << 4;
         if (section == null) continue;
         if (section.isEmpty()) {
            int firstY = Math.max(minY, sectionY);
            int lastY = Math.min(maxY, sectionY + 15);
            if (airColumns != null && firstY <= lastY) {
               int firstAir = firstY - minY;
               int lastAir = lastY - minY + 1;
               for (java.util.BitSet column : airColumns) column.set(firstAir, lastAir);
            }
            continue;
         }
         int minLocalY = Math.max(0, minY - sectionY);
         int maxLocalY = Math.min(15, maxY - sectionY);
         if (minLocalY > maxLocalY) continue;
         int sectionAmethyst = 0;
         for (int x = 0; x < 16; x++) {
            for (int y = minLocalY; y <= maxLocalY; y++) {
               int worldY = sectionY + y;
               for (int z = 0; z < 16; z++) {
                  BlockState state = section.getBlockState(x, y, z);
                  if (this.oldChunks.getValue() && !state.isAir()) {
                     if (worldY >= -64 && worldY <= -55) bottomSolid++;
                     else if (worldY >= -40 && worldY <= -2) deepSolid++;
                  }
                  if (state.isAir()) {
                     if (this.emptyAreas.getValue() && (pos.getStartX() + x & 3) == 0 && (worldY & 3) == 0
                        && (pos.getStartZ() + z & 3) == 0 && worldY >= -58 && worldY <= -20) {
                        emptyDeepSamples++;
                        dugMask[x >> 2][z >> 2] |= 1L << ((worldY + 56) / 4);
                     }
                     if (airColumns != null) airColumns[x * 16 + z].set(worldY - minY);
                     continue;
                  }
                  boolean amethystState = state.isOf(Blocks.AMETHYST_CLUSTER) || state.isOf(Blocks.SMALL_AMETHYST_BUD)
                     || state.isOf(Blocks.MEDIUM_AMETHYST_BUD) || state.isOf(Blocks.LARGE_AMETHYST_BUD);
                  if (this.amethyst.getValue() && worldY >= -58 && worldY <= 30 && amethystState) {
                     amethyst++;
                     sectionAmethyst++;
                     geodeMaxY = Math.max(geodeMaxY, worldY);
                  }
                  if (this.amethyst.getValue() && state.isOf(Blocks.BUDDING_AMETHYST)) budding++;
                  if (this.rotatedDeepslate.getValue() && worldY >= 0 && worldY <= 60 && state.isOf(Blocks.DEEPSLATE)
                     && state.contains(Properties.AXIS) && state.get(Properties.AXIS) != Axis.Y) rotatedDeepslate++;
                  if (this.kelp.getValue() && isKelp(state)) kelp++;
                  if (this.caveVines.getValue() && isCaveVine(state)) caveVines++;
                  if (this.vines.getValue() && isVine(state)) vines++;
                  if (this.bamboo.getValue() && isBamboo(state)) bamboo++;
                  if (this.cocoa.getValue() && state.isOf(Blocks.COCOA)) cocoa++;
                  if (this.beeNest.getValue() && (state.isOf(Blocks.BEE_NEST) || (state.isOf(Blocks.BEEHIVE)
                     && state.contains(Properties.HONEY_LEVEL) && state.get(Properties.HONEY_LEVEL) >= 4))) beeNests++;
                  if (this.torchLight.getValue() && (pos.getStartX() + x & 3) == 0 && (worldY & 3) == 0
                     && (pos.getStartZ() + z & 3) == 0 && isTorchLightSignal(pos.getStartX() + x, worldY, pos.getStartZ() + z)) torches++;
                  if (this.placedBlocks.getValue() && isBaseFixture(state)) fixtures++;
                  if (worldY < -1 && (state.isOf(Blocks.CHEST) || state.isOf(Blocks.TRAPPED_CHEST) || state.isOf(Blocks.BARREL)
                     || state.isOf(Blocks.SHULKER_BOX) || state.isOf(Blocks.ENDER_CHEST))) chests++;
                  if (this.ignoreTrialChambers.getValue()) {
                     String blockId = Registries.BLOCK.getId(state.getBlock()).getPath();
                     if (blockId.startsWith("waxed_") && blockId.contains("copper") || blockId.contains("tuff_brick")) trialChamberBlocks++;
                  }
                  if (this.amethyst.getValue() && amethystState && worldY >= -58 && worldY <= 50) {
                     amethystLightHits = countNearbyAmethystLight(pos.getStartX() + x, worldY, pos.getStartZ() + z, amethystLightHits);
                  }
               }
            }
         }
         maxAmethystSection = Math.max(maxAmethystSection, sectionAmethyst);
      }

      int items = this.itemPiles.getValue() ? countChunkItems(pos) : 0;
      fixtures = this.placedBlocks.getValue() ? countPlacedFixtures(chunk) : 0;
      int dugShapes = dugMask == null ? 0 : computeDugShape(dugMask);
      int holes = this.oneByOneHoles.getValue() && airColumns != null ? countSealedSingleAirCells(airColumns, minY, scanHeight) : 0;
      int shafts = this.oneByOneShafts.getValue() && airColumns != null ? countWalledAirShafts(airColumns, minY, scanHeight, pos) : 0;
      int pockets = this.threeByThreePockets.getValue() && airColumns != null ? countSealedAirPockets(airColumns, minY, scanHeight) : 0;
      int structuralTotal = holes + shafts + pockets;
      if (this.ignoreTrialChambers.getValue() && trialChamberBlocks >= Math.round(this.trialChamberThreshold.getValue())) {
         this.baseCandidates.remove(ChunkPos.toLong(pos.x, pos.z));
         return;
      }
      long key = ChunkPos.toLong(pos.x, pos.z);
      boolean suspiciousEvidence = (this.amethyst.getValue() && budding == 0 && amethyst >= 4)
         || this.kelp.getValue() && kelp >= 480 || this.caveVines.getValue() && caveVines >= 320
         || this.vines.getValue() && vines >= 480 || this.bamboo.getValue() && bamboo >= 480
         || this.cocoa.getValue() && cocoa >= 60 || this.beeNest.getValue() && beeNests >= 1
         || this.rotatedDeepslate.getValue() && rotatedDeepslate >= 15 || this.torchLight.getValue() && torches >= 24
         || this.itemPiles.getValue() && items >= 24 || this.emptyAreas.getValue() && (emptyDeepSamples >= 280 || dugShapes >= 6)
         || this.placedBlocks.getValue() && fixtures >= 8 || hasCombinedWork(fixtures, rotatedDeepslate, dugShapes, torches, items, emptyDeepSamples)
         || this.oneByOneHoles.getValue() && holes >= (this.strictMode.getValue() ? 3 : 2)
         || this.sealedBases.getValue() && structuralTotal == 0 && hasBaseWorkEvidence(rotatedDeepslate, fixtures, dugShapes, emptyDeepSamples, torches, items)
         || this.oldChunks.getValue() && deepSolid >= 4000 && bottomSolid >= 500 && fixtures == 0;
      this.baseEvidence.put(key, new BaseEvidence(amethyst, budding, amethystLightHits, suspiciousEvidence));
      int score = 0;
      boolean plausibleHoleCount = structuralTotal > 0 && structuralTotal <= Math.round(this.maxHoles.getValue());
      double strictScale = this.strictMode.getValue() ? 0.66 : 1.0;
      int value = 0;
      if (this.amethyst.getValue() && budding == 0 && amethyst >= 4 && hasAmethystNeighbour(pos)) {
         int depletedNeighbours = countDepletedAmethystNeighbours(pos);
         if (depletedNeighbours >= 1 && !hasBuddingAmethystNeighbour(pos)) {
            value = 18 + Math.min(45, (int) (amethyst * strictScale));
            if (maxAmethystSection * strictScale >= 140.0) value += 10;
            value += Math.min(45, (int) (depletedNeighbours * strictScale) * 10);
            if (geodeMaxY < 0) {
               if (geodeMaxY <= -20) value += 15;
               if (amethystLightHits == 0) value += 15;
               if (amethystLightHits == 0 && amethyst * strictScale >= 8.0) value += 10;
            }
            if (value > score) { score = value; strongestReason = geodeMaxY < 0 ? "amethyst deep" : "amethyst"; }
         }
      }
      value = maxReason(score, (int) (kelp * strictScale) / 48, "kelp");
      if (value > score) strongestReason = "kelp";
      score = value;
      value = maxReason(score, (int) (caveVines * strictScale) / 36, "cave vines");
      if (value > score) strongestReason = "cave vines";
      score = value;
      value = maxReason(score, (int) (vines * strictScale) / 48, "vines");
      if (value > score) strongestReason = "vines";
      score = value;
      value = maxReason(score, (int) (bamboo * strictScale) / 40, "bamboo");
      if (value > score) strongestReason = "bamboo";
      score = value;
      value = maxReason(score, (int) (cocoa * strictScale) / 20, "cocoa");
      if (value > score) strongestReason = "cocoa";
      score = value;
      value = maxReason(score, (int) (beeNests * strictScale) * 5, "bee nest");
      if (value > score) strongestReason = "bee nest";
      score = value;
      if (score > 0 && (strongestReason.equals("kelp") || strongestReason.equals("cave vines") || strongestReason.equals("vines")
         || strongestReason.equals("bamboo") || strongestReason.equals("cocoa") || strongestReason.equals("bee nest"))) {
         boolean supported = rotatedDeepslate >= 15 || fixtures >= 2 || dugShapes >= 1 || torches >= 3 || items >= 2;
         if (!supported && score > 40) score = 40;
      }
      value = maxReason(score, (int) (rotatedDeepslate * strictScale) / 12, "rotated deepslate");
      if (value > score) strongestReason = "rotated deepslate";
      score = value;
      value = maxReason(score, (int) (torches * strictScale) / 4, "torch light");
      if (value > score) strongestReason = "torch light";
      score = value;
      value = maxReason(score, (int) (items * strictScale) / 8, "items");
      if (value > score) strongestReason = "items";
      score = value;
      value = maxReason(score, (int) (emptyDeepSamples * strictScale) / 40, "large empty area");
      if (value > score) strongestReason = "large empty area";
      score = value;
      value = maxReason(score, (int) (dugShapes * strictScale) * 2, "dug structure");
      if (value > score) strongestReason = "dug structure";
      score = value;
      if (this.hasCombinedWork(fixtures, rotatedDeepslate, dugShapes, torches, items, emptyDeepSamples)) {
         value = combinedWorkScore(fixtures, rotatedDeepslate, dugShapes, torches, items, emptyDeepSamples, strictScale);
         if (value > score) { score = value; strongestReason = "base work"; }
      }
      value = maxReason(score, (int) (fixtures * strictScale) / 3, "fixtures");
      if (value > score) strongestReason = "fixtures";
      score = value;
      boolean allowedStructures = structuralTotal >= 1 && structuralTotal <= Math.round(this.maxHoles.getValue());
      if (this.oneByOneHoles.getValue() && allowedStructures && holes > 0) {
         value = Math.min(85, (int) (holes * strictScale) * 20);
         if (value > score) { score = value; strongestReason = "1x1x1 hole"; }
      }
      if (this.oneByOneShafts.getValue() && allowedStructures && shafts > 0) {
         value = Math.min(80, (int) (shafts * strictScale) * 40);
         if (value > score) { score = value; strongestReason = "1x1 shaft"; }
      }
      if (this.threeByThreePockets.getValue() && allowedStructures && pockets > 0) {
         value = Math.min(90, (int) (pockets * strictScale) * 45);
         if (value > score) { score = value; strongestReason = "3x3 pocket"; }
      }
      boolean structuralEnabled = this.oneByOneHoles.getValue() || this.oneByOneShafts.getValue() || this.threeByThreePockets.getValue();
      if (this.sealedBases.getValue() && structuralEnabled && structuralTotal == 0) {
         int work = (int) (rotatedDeepslate * strictScale) + (int) (fixtures * strictScale) * 6
            + (int) (dugShapes * strictScale) * 8 + (int) (emptyDeepSamples * strictScale) / 8
            + (torches > 0 ? (int) (strictScale * 10) : 0) + (items > 0 ? (int) (strictScale * 8) : 0);
         if (work >= 12) {
            value = Math.min(70, 25 + work / 2);
            if (value > score) { score = value; strongestReason = "sealed base (no holes)"; }
         }
      }
      int neighborEvidence = countNeighbourEvidence(pos);
      if (this.oldChunks.getValue() && neighborEvidence == 0 && deepSolid * strictScale >= 4000.0
         && bottomSolid * strictScale >= 500.0 && dugShapes <= 1 && fixtures == 0 && items <= 2
         && shafts == 0 && pockets == 0 && holes == 0) {
         value = Math.min(120, 30 + (int) (deepSolid * strictScale) / 90 + (int) (bottomSolid * strictScale) / 40);
         if (value > score) { score = value; strongestReason = "old chunk"; }
      }
      if (score > 0) {
         int neighbors = Math.max(0, neighborEvidence - (this.strictMode.getValue() ? 1 : 0));
         score += Math.min(5, neighbors) + (neighbors >= 3 ? 2 : 0);
      }
      ChunkLightSnapshot light = ChunkLightCache.SNAPSHOTS.get(ChunkPos.toLong(pos.x, pos.z));
      int bypassScore = this.bypass.getValue() ? scoreLight(light) : 0;
      if (bypassScore > score) { score = bypassScore; strongestReason = "light anomaly"; }
      int floor = this.strictMode.getValue() ? 70 : 50;
      int scoreThreshold = Math.max(this.strictMode.getValue() ? 150 : 90,
         Math.round(this.baseSensitivity.getValue()) * (this.strictMode.getValue() ? 9 : 6));
      int confidence = Math.min(100, Math.round(score * 100.0F / scoreThreshold));
      if (confidence >= floor && !this.raidedChunks.contains(key)) {
         this.baseCandidates.put(key, new BaseCandidate(score, confidence, strongestReason));
         LOGGER.info("[HamasDetector] CANDIDATE chunk={},{} confidence={}% reason={}", pos.x, pos.z, confidence, strongestReason);
      } else {
         this.baseCandidates.remove(key);
      }
   }

   private int scoreLight(ChunkLightSnapshot snapshot) {
      if (snapshot == null) return 0;
      int zeroedSky = 0;
      int uniformMaxSky = 0;
      int litBlock = 0;
      for (int i = 1; i <= snapshot.sectionCount; i++) {
         if (snapshot.sky[i] == LightSectionStatus.ZEROED_PRESENT) zeroedSky++;
         else if (snapshot.sky[i] == LightSectionStatus.UNIFORM_MAX) uniformMaxSky++;
         if (snapshot.block[i] == LightSectionStatus.NORMAL || snapshot.block[i] == LightSectionStatus.UNIFORM_MAX) litBlock++;
      }
      boolean enclosed = zeroedSky >= 2;
      boolean lit = litBlock >= 2;
      int score;
      if (enclosed && lit) score = zeroedSky * 6 + litBlock * 14;
      else if (enclosed) score = zeroedSky * 6;
      else if (litBlock >= 3) score = zeroedSky * 6 + litBlock * 10;
      else return 0;
      return Math.max(0, score - uniformMaxSky * 4);
   }

   private static boolean isBaseFixture(BlockState state) {
      return state.isOf(Blocks.CHEST) || state.isOf(Blocks.TRAPPED_CHEST) || state.isOf(Blocks.BARREL)
         || state.isOf(Blocks.SHULKER_BOX) || state.isOf(Blocks.FURNACE) || state.isOf(Blocks.BLAST_FURNACE)
         || state.isOf(Blocks.SMOKER) || state.isOf(Blocks.HOPPER) || state.isOf(Blocks.DISPENSER)
         || state.isOf(Blocks.DROPPER) || state.isOf(Blocks.BREWING_STAND) || state.isOf(Blocks.BEACON)
         || state.isOf(Blocks.ENCHANTING_TABLE) || state.isOf(Blocks.CRAFTER) || state.isOf(Blocks.JUKEBOX);
   }

   private static boolean isTorchSignal(BlockState state) {
      return state.isOf(Blocks.TORCH) || state.isOf(Blocks.WALL_TORCH)
         || state.isOf(Blocks.SOUL_TORCH) || state.isOf(Blocks.SOUL_WALL_TORCH)
         || state.isOf(Blocks.LANTERN) || state.isOf(Blocks.SOUL_LANTERN)
         || state.isOf(Blocks.REDSTONE_TORCH) || state.isOf(Blocks.REDSTONE_WALL_TORCH);
   }

   private static int maxReason(int current, int candidate, String reason) {
      return candidate > current ? candidate : current;
   }

   private static boolean isKelp(BlockState state) {
      return state.isOf(Blocks.KELP) || state.isOf(Blocks.KELP_PLANT);
   }

   private static boolean isCaveVine(BlockState state) {
      return state.isOf(Blocks.CAVE_VINES) || state.isOf(Blocks.CAVE_VINES_PLANT);
   }

   private static boolean isVine(BlockState state) {
      return state.isOf(Blocks.VINE) || state.isOf(Blocks.TWISTING_VINES)
         || state.isOf(Blocks.TWISTING_VINES_PLANT) || state.isOf(Blocks.WEEPING_VINES)
         || state.isOf(Blocks.WEEPING_VINES_PLANT);
   }

   private static boolean isBamboo(BlockState state) {
      return state.isOf(Blocks.BAMBOO) || state.isOf(Blocks.BAMBOO_SAPLING);
   }

   private boolean isTorchLightSignal(int x, int y, int z) {
      BlockPos.Mutable pos = new BlockPos.Mutable(x, y, z);
      if (EventItemUse.world.getLightLevel(LightType.BLOCK, pos) != 5) return false;
      int adjacent = 0;
      for (Direction direction : Direction.values()) {
         pos.set(x + direction.getOffsetX(), y + direction.getOffsetY(), z + direction.getOffsetZ());
         if (EventItemUse.world.getLightLevel(LightType.BLOCK, pos) == 5 && ++adjacent >= 2) return true;
      }
      return false;
   }

   private int countNearbyAmethystLight(int x, int y, int z, int current) {
      BlockPos.Mutable pos = new BlockPos.Mutable();
      for (int dy = -1; dy <= 1 && current < 5; dy++) {
         int scanY = y + dy;
         if (scanY < -58 || scanY > 50) continue;
         for (int dx = -3; dx <= 3 && current < 5; dx++) {
            for (int dz = -3; dz <= 3 && current < 5; dz++) {
               pos.set(x + dx, scanY, z + dz);
               if (EventItemUse.world.getLightLevel(LightType.BLOCK, pos) == 5) current++;
            }
         }
      }
      return current;
   }

   private static int computeDugShape(long[][] cells) {
      int score = 0;
      for (int y = 0; y < 10; y++) {
         for (int row = 0; row < 4; row++) {
            int run = 0;
            for (int col = 0; col < 4; col++) {
               run = (cells[col][row] & 1L << y) != 0 ? run + 1 : 0;
               if (run >= 3) { score++; break; }
            }
            run = 0;
            for (int col = 0; col < 4; col++) {
               run = (cells[row][col] & 1L << y) != 0 ? run + 1 : 0;
               if (run >= 3) { score++; break; }
            }
         }
      }
      for (int x = 0; x < 4; x++) for (int z = 0; z < 4; z++) {
         int floor = columnFloorBase(cells[x][z]);
         if (floor < 0) continue;
         if (x + 1 < 4 && floor == columnFloorBase(cells[x + 1][z])) score++;
         if (z + 1 < 4 && floor == columnFloorBase(cells[x][z + 1])) score++;
      }
      return score;
   }

   private static int columnFloorBase(long mask) {
      int bestStart = -1, bestLength = 0, start = -1, length = 0;
      for (int bit = 0; bit < 10; bit++) {
         if ((mask & 1L << bit) != 0) {
            if (start < 0) start = bit;
            if (++length > bestLength) { bestLength = length; bestStart = start; }
         } else { start = -1; length = 0; }
      }
      return bestStart;
   }

   private int countChunkItems(ChunkPos pos) {
      Box box = new Box(pos.getStartX(), EventItemUse.world.getBottomY(), pos.getStartZ(),
         pos.getStartX() + 16, EventItemUse.world.getTopYInclusive() + 1, pos.getStartZ() + 16);
      return EventItemUse.world.getEntitiesByClass(ItemEntity.class, box, item -> true).size();
   }

   private static int countPlacedFixtures(WorldChunk chunk) {
      int count = 0;
      for (var blockEntity : chunk.getBlockEntities().values()) {
         String path = Registries.BLOCK_ENTITY_TYPE.getId(blockEntity.getType()).getPath();
         if (Set.of("chest", "trapped_chest", "barrel", "shulker_box", "furnace", "blast_furnace", "smoker",
            "hopper", "dispenser", "dropper", "brewing_stand", "crafter", "ender_chest", "beacon",
            "enchanting_table", "bell", "jukebox").contains(path)) count++;
      }
      return count;
   }

   private boolean hasAmethystNeighbour(ChunkPos pos) {
      BaseEvidence self = this.baseEvidence.get(ChunkPos.toLong(pos.x, pos.z));
      if (self != null && self.amethyst >= 4) return true;
      for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
         if (dx == 0 && dz == 0) continue;
         BaseEvidence other = this.baseEvidence.get(ChunkPos.toLong(pos.x + dx, pos.z + dz));
         if (other != null && other.amethyst >= 4) return true;
      }
      return false;
   }

   private int countDepletedAmethystNeighbours(ChunkPos pos) {
      int count = 0;
      for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
         if (dx == 0 && dz == 0) continue;
         BaseEvidence other = this.baseEvidence.get(ChunkPos.toLong(pos.x + dx, pos.z + dz));
         if (other != null && other.budding == 0 && other.amethystLightHits <= 1) count++;
      }
      return count;
   }

   private boolean hasBuddingAmethystNeighbour(ChunkPos pos) {
      for (int dx = -2; dx <= 2; dx++) for (int dz = -2; dz <= 2; dz++) {
         if (dx == 0 && dz == 0) continue;
         BaseEvidence other = this.baseEvidence.get(ChunkPos.toLong(pos.x + dx, pos.z + dz));
         if (other != null && other.budding > 0) return true;
      }
      return false;
   }

   private int countNeighbourEvidence(ChunkPos pos) {
      int count = 0;
      for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
         if (dx == 0 && dz == 0) continue;
         BaseEvidence other = this.baseEvidence.get(ChunkPos.toLong(pos.x + dx, pos.z + dz));
         if (other != null && other.suspicious) count++;
      }
      return count;
   }

   private static boolean hasCombinedWork(int fixtures, int rotated, int dug, int torches, int items, int empty) {
      int signals = (fixtures >= 2 ? 1 : 0) + (rotated >= 15 ? 1 : 0) + (dug >= 1 ? 1 : 0)
         + (torches >= 3 ? 1 : 0) + (items >= 2 ? 1 : 0) + (empty >= 40 ? 1 : 0);
      return signals >= 2;
   }

   private static boolean hasBaseWorkEvidence(int rotated, int fixtures, int dug, int empty, int torches, int items) {
      return rotated >= 8 || fixtures >= 2 || dug >= 2 || empty >= 50 || torches >= 3 || items >= 3;
   }

   private static int combinedWorkScore(int fixtures, int rotated, int dug, int torches, int items, int empty, double scale) {
      return Math.min(90, (int) (fixtures * 3.5 * scale) + (int) (rotated * scale) + (int) (dug * 5 * scale)
         + (int) (torches * 2 * scale) + (int) (items * 6 * scale) + (int) (empty * 0.3 * scale));
   }

   private static int countSealedSingleAirCells(java.util.BitSet[] air, int minY, int height) {
      int count = 0;
      for (int x = 1; x < 15; x++) for (int z = 1; z < 15; z++) {
         java.util.BitSet column = air[x * 16 + z];
         for (int y = 1; y < height - 1; y++) {
            if (column.get(y) && !air[(x - 1) * 16 + z].get(y) && !air[(x + 1) * 16 + z].get(y)
               && !air[x * 16 + z - 1].get(y) && !air[x * 16 + z + 1].get(y)
               && !column.get(y - 1) && !column.get(y + 1) && ++count >= 6) return count;
         }
      }
      return count;
   }

   private int countWalledAirShafts(java.util.BitSet[] air, int minY, int height, ChunkPos chunkPos) {
      int count = 0;
      for (int x = 0; x < 16; x++) for (int z = 0; z < 16; z++) {
         int run = 0;
         for (int y = 0; y < height; y++) {
            if (air[x * 16 + z].get(y)) {
               run++;
               if (run == 4) {
                  int worldX = chunkPos.getStartX() + x;
                  int worldY = minY + y;
                  int worldZ = chunkPos.getStartZ() + z;
                  if (!EventItemUse.world.getBlockState(new BlockPos(worldX + 1, worldY, worldZ)).isAir()
                     && !EventItemUse.world.getBlockState(new BlockPos(worldX - 1, worldY, worldZ)).isAir()
                     && !EventItemUse.world.getBlockState(new BlockPos(worldX, worldY, worldZ + 1)).isAir()
                     && !EventItemUse.world.getBlockState(new BlockPos(worldX, worldY, worldZ - 1)).isAir()) count++;
               }
            } else {
               run = 0;
            }
         }
      }
      return count;
   }

   private static int countSealedAirPockets(java.util.BitSet[] air, int minY, int height) {
      int count = 0;
      for (int x = 2; x <= 12; x += 3) for (int z = 2; z <= 12; z += 3) {
         for (int y = 2; y <= height - 5; y += 3) {
            boolean empty = true;
            for (int dx = -1; dx <= 1 && empty; dx++) for (int dy = -1; dy <= 1 && empty; dy++)
               for (int dz = -1; dz <= 1; dz++) if (!air[(x + dx) * 16 + z + dz].get(y + dy)) { empty = false; break; }
            if (!empty) continue;
            boolean sealed = true;
            for (int d = -2; d <= 2 && sealed; d += 4) for (int a = -1; a <= 1 && sealed; a++) for (int b = -1; b <= 1; b++) {
               if (air[(x + d) * 16 + z + a].get(y + b) || air[(x + a) * 16 + z + d].get(y + b)
                  || air[(x + a) * 16 + z + b].get(y + d)) { sealed = false; break; }
            }
            if (sealed) count++;
         }
      }
      return count;
   }

   @Override
   protected void onDisable() {
      clearState();
      this.testPillarExpiresAtMs = 0L;
      if (EventItemUse.options != null) {
         if (this.savedRenderDistance != null) {
            EventItemUse.options.getViewDistance().setValue(this.savedRenderDistance);
            this.savedRenderDistance = null;
         }
         if (this.savedSimulationDistance != null) {
            EventItemUse.options.getSimulationDistance().setValue(this.savedSimulationDistance);
            this.savedSimulationDistance = null;
         }
      }
      super.onDisable();
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;

      long statusNow = System.currentTimeMillis();
      boolean logStatus = statusNow - this.lastRenderStatusLogMs >= 5_000L;
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      boolean testPillarActive = this.testPillarExpiresAtMs > statusNow;
      if (!testPillarActive && this.testPillarExpiresAtMs != 0L) {
         this.testPillarExpiresAtMs = 0L;
         LOGGER.info("[HamasDetector] TEST_PILLAR expired");
      }
      if (this.baseCandidates.isEmpty() && !testPillarActive) {
         if (logStatus) {
            this.lastRenderStatusLogMs = statusNow;
            LOGGER.info("[HamasDetector] RENDER status=no_activity pendingSignals={} worldReady=true playerReady=true",
               this.pendingCount.get());
         }
         return;
      }

      try {
         ensureMarkerLayer();
      } catch (RuntimeException error) {
         this.logRenderError("pipeline_init_failed", error);
         return;
      }
      MatrixStack matrices = event.getMatrixStack();
      Matrix4f matrix = matrices.peek().getPositionMatrix();
      Vec3d camera = EventItemUse.gameRenderer.getCamera().getCameraPos();
      Frustum frustum = null;
      try {
         if (Optimization.optFrustum) frustum = Optimization.buildFrustum();
      } catch (Exception ignored) {
      }

      double threshold = 0.6 + (100.0 - this.baseSensitivity.getValue() * (100.0F / 30.0F)) * 0.012;
      Immediate immediate = VertexConsumerProvider.immediate(this.allocator);
      Immediate underlayImmediate = VertexConsumerProvider.immediate(this.underlayAllocator);
      VertexConsumer consumer = immediate.getBuffer(markerLayer);
      VertexConsumer underlay = underlayImmediate.getBuffer(markerUnderlayLayer);
      float phase = (System.nanoTime() % 4_000_000_000L) / 4_000_000_000.0F;
      long now = System.nanoTime();
      List<Map.Entry<BlockPos, ChunkActivity>> candidates = new ArrayList<>(this.activity.entrySet());
      candidates.sort((a, b) -> Double.compare(b.getValue().effectiveEvidence(), a.getValue().effectiveEvidence()));
      int rendered = 0;
      int qualified = 0;
      int unloaded = 0;
      int frustumCulled = 0;

      for (Map.Entry<BlockPos, ChunkActivity> entry : candidates) {
         BlockPos pos = entry.getKey();
         ChunkActivity score = entry.getValue();
         double normalized = score.effectiveEvidence() / threshold;
         if (normalized < 1.0 || rendered >= MAX_MARKERS) continue;
         qualified++;
         if (!score.loggedMarker) {
            score.loggedMarker = true;
            LOGGER.info("[HamasDetector] MARKER_FOUND block={},{},{} score={} threshold={}",
               pos.getX(), pos.getY(), pos.getZ(),
               String.format(java.util.Locale.ROOT, "%.2f", score.effectiveEvidence()),
               String.format(java.util.Locale.ROOT, "%.2f", threshold));
         }
         int chunkX = pos.getX() >> 4;
         int chunkZ = pos.getZ() >> 4;
         if (Math.abs(chunkX - playerChunk.x) > 24 || Math.abs(chunkZ - playerChunk.z) > 24) continue;

         int x = pos.getX();
         int y = pos.getY();
         int z = pos.getZ();
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(chunkX, chunkZ)) {
            unloaded++;
            continue;
         }

         Box bounds = new Box(x, y, z, x + 1.0, y + 1.0, z + 1.0);
         if (frustum != null && !frustum.isVisible(bounds)) {
            frustumCulled++;
            continue;
         }

         float x0 = (float)(x - camera.x);
         float x1 = x0 + 1.0F;
         float y0 = (float)(y - camera.y);
         float y1 = y0 + 1.0F;
         float z0 = (float)(z - camera.z);
         float z1 = z0 + 1.0F;
         float confidence = (float)Math.max(0.0, Math.min(1.0, normalized - 1.0));
         float ageFade = (float)Math.max(0.25, Math.min(1.0, 1.0 - (now - score.lastSeen) / (double)RETENTION_NANOS));
         int alpha = Math.round((140.0F + confidence * 60.0F) * ageFade);
         int seed = (int)(mix64(pos.asLong()) & 255L);
         int red = Math.round(phase * 255.0F);

         emitAespirahBox(underlay, matrix, x0, y0, z0, x1, y1, z1, 180, 100, 255, alpha);
         emitAnimatedBox(consumer, matrix, x0, y0, z0, x1, y1, z1,
            red, Math.round(confidence * 255.0F), seed, alpha);
         rendered++;
      }

      recalcClusters();
      List<BaseCluster> rankedClusters = new ArrayList<>(this.clustersByLeader.values());
      rankedClusters.sort((a, b) -> Integer.compare(b.score, a.score));
      List<ChunkFlagRenderer.ChunkRect> topRects = new ArrayList<>();
      List<ChunkFlagRenderer.ChunkRect> otherRects = new ArrayList<>();
      List<ChunkFlagRenderer.ChunkRect> activeRects = new ArrayList<>();
      List<double[]> drawnBoxes = new ArrayList<>();
      for (BaseCluster cluster : rankedClusters) {
         if (cluster.members.stream().anyMatch(this.raidedChunks::contains)) continue;
         double[] center = clusterCenter(cluster);
         double halfSize = clusterHalfSize(cluster);
         double[] bounds = {center[0] - halfSize, center[1] - halfSize,
            center[0] + halfSize, center[1] + halfSize};
         ChunkFlagRenderer.ChunkRect rect = new ChunkFlagRenderer.ChunkRect(bounds[0], bounds[1], bounds[2], bounds[3]);
         if (cluster.leader == (rankedClusters.isEmpty() ? Long.MIN_VALUE : rankedClusters.get(0).leader)) {
            if (this.activeClusters.contains(cluster.leader)) activeRects.add(rect);
            else topRects.add(rect);
            drawnBoxes.add(bounds);
         } else if (!this.showLitOnly.getValue() && otherRects.size() < 19
            && drawnBoxes.stream().noneMatch(other -> overlaps(bounds, other))) {
            if (this.activeClusters.contains(cluster.leader)) activeRects.add(rect);
            else otherRects.add(rect);
            drawnBoxes.add(bounds);
         }
         if (this.showLitOnly.getValue() && (!topRects.isEmpty() || !activeRects.isEmpty())) break;
      }
      List<PillarMarker> pillars = new ArrayList<>(otherRects.size() + topRects.size() + activeRects.size());
      int regularColor = (this.chunkColor.getValue() & 0x00FFFFFF) | (Math.round(this.renderAlpha.getValue()) << 24);
      for (ChunkFlagRenderer.ChunkRect rect : otherRects) pillars.add(new PillarMarker(rect, regularColor));
      for (ChunkFlagRenderer.ChunkRect rect : topRects) pillars.add(new PillarMarker(rect, regularColor));
      for (ChunkFlagRenderer.ChunkRect rect : activeRects) pillars.add(new PillarMarker(rect, this.activityColor.getValue()));
      if (testPillarActive) {
         pillars.add(new PillarMarker(new ChunkFlagRenderer.ChunkRect(
            this.testPillarX - 3.0, this.testPillarZ - 3.0,
            this.testPillarX + 3.0, this.testPillarZ + 3.0), this.chunkColor.getValue()));
      }
      int renderedPillars = this.renderPillars(event, pillars, camera);

      try {
      underlayImmediate.draw(markerUnderlayLayer);
         immediate.draw(markerLayer);
      } catch (RuntimeException error) {
         this.logRenderError("draw_failed markers=" + rendered + " qualified=" + qualified, error);
         return;
      }
      if (logStatus) {
         this.lastRenderStatusLogMs = statusNow;
         double topScore = candidates.isEmpty() ? 0.0 : candidates.get(0).getValue().effectiveEvidence();
      LOGGER.info("[HamasDetector] RENDER status=ok trackedPoints={} baseCandidates={} clusters={} candidatePillars={} renderedPillars={} testPillar={} topScore={} threshold={} qualifiedPoints={} unloaded={} frustumCulled={} drawnActivityMarkers={}",
            this.activity.size(), this.baseCandidates.size(), this.clustersByLeader.size(),
            pillars.size(), renderedPillars, testPillarActive,
            String.format(java.util.Locale.ROOT, "%.2f", topScore),
            String.format(java.util.Locale.ROOT, "%.2f", threshold), qualified, unloaded, frustumCulled, rendered);
      }
   }

   private void startTestPillar() {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         LOGGER.warn("[HamasDetector] TEST_PILLAR ignored: enter a world first");
         return;
      }
      float yaw = (float) Math.toRadians(EventItemUse.player.getYaw());
      this.testPillarX = EventItemUse.player.getX() - Math.sin(yaw) * 8.0;
      this.testPillarZ = EventItemUse.player.getZ() + Math.cos(yaw) * 8.0;
      this.testPillarExpiresAtMs = System.currentTimeMillis() + 60_000L;
      LOGGER.info("[HamasDetector] TEST_PILLAR started x={} z={} durationSeconds=60",
         Math.floor(this.testPillarX), Math.floor(this.testPillarZ));
   }

   private int renderPillars(EventTrace event, List<PillarMarker> pillars, Vec3d camera) {
      if (pillars.isEmpty()) return 0;
      try {
         ensurePillarLayer();
         Immediate immediate = VertexConsumerProvider.immediate(this.pillarAllocator);
         VertexConsumer out = immediate.getBuffer(pillarLayer);
         Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
         double bottom = EventItemUse.world.getBottomY() - camera.y;
         double top = EventItemUse.world.getTopYInclusive() + 1.0 - camera.y;
         for (PillarMarker marker : pillars) {
            ChunkFlagRenderer.ChunkRect rect = marker.rect();
            double centerX = (rect.x0() + rect.x1()) * 0.5 - camera.x;
            double centerZ = (rect.z0() + rect.z1()) * 0.5 - camera.z;
            double halfWidth = 3.0;
            int packed = marker.color();
            int alpha = Math.min(90, Math.max(35, (packed >>> 24) * 70 / 255));
            int red = packed >>> 16 & 255;
            int green = packed >>> 8 & 255;
            int blue = packed & 255;
            emitPillarSides(out, matrix, (float) (centerX - halfWidth), (float) bottom,
               (float) (centerZ - halfWidth), (float) (centerX + halfWidth), (float) top,
               (float) (centerZ + halfWidth), red, green, blue, alpha);
            emitPillarOutline(out, matrix, (float) (centerX - halfWidth), (float) bottom,
               (float) (centerZ - halfWidth), (float) (centerX + halfWidth), (float) top,
               (float) (centerZ + halfWidth), red, green, blue);
         }
         immediate.draw(pillarLayer);
         return pillars.size();
      } catch (RuntimeException error) {
         this.logRenderError("pillar_draw_failed count=" + pillars.size(), error);
         return 0;
      }
   }

   private static void emitPillarSides(VertexConsumer out, Matrix4f matrix,
                                       float x0, float y0, float z0, float x1, float y1, float z1,
                                       int red, int green, int blue, int alpha) {
      vertex(out, matrix, x0, y0, z0, red, green, blue, alpha);
      vertex(out, matrix, x1, y0, z0, red, green, blue, alpha);
      vertex(out, matrix, x1, y1, z0, red, green, blue, alpha);
      vertex(out, matrix, x0, y1, z0, red, green, blue, alpha);

      vertex(out, matrix, x1, y0, z0, red, green, blue, alpha);
      vertex(out, matrix, x1, y0, z1, red, green, blue, alpha);
      vertex(out, matrix, x1, y1, z1, red, green, blue, alpha);
      vertex(out, matrix, x1, y1, z0, red, green, blue, alpha);

      vertex(out, matrix, x1, y0, z1, red, green, blue, alpha);
      vertex(out, matrix, x0, y0, z1, red, green, blue, alpha);
      vertex(out, matrix, x0, y1, z1, red, green, blue, alpha);
      vertex(out, matrix, x1, y1, z1, red, green, blue, alpha);

      vertex(out, matrix, x0, y0, z1, red, green, blue, alpha);
      vertex(out, matrix, x0, y0, z0, red, green, blue, alpha);
      vertex(out, matrix, x0, y1, z0, red, green, blue, alpha);
      vertex(out, matrix, x0, y1, z1, red, green, blue, alpha);
   }

   private static void emitPillarOutline(VertexConsumer out, Matrix4f matrix,
                                         float x0, float y0, float z0, float x1, float y1, float z1,
                                         int red, int green, int blue) {
      float thickness = 0.045F;
      int edgeRed = red + (255 - red) / 2;
      int edgeGreen = green + (255 - green) / 2;
      int edgeBlue = blue + (255 - blue) / 2;
      int alpha = 42;

      emitPillarSides(out, matrix, x0, y0, z0, x0 + thickness, y1, z0 + thickness,
         edgeRed, edgeGreen, edgeBlue, alpha);
      emitPillarSides(out, matrix, x1 - thickness, y0, z0, x1, y1, z0 + thickness,
         edgeRed, edgeGreen, edgeBlue, alpha);
      emitPillarSides(out, matrix, x0, y0, z1 - thickness, x0 + thickness, y1, z1,
         edgeRed, edgeGreen, edgeBlue, alpha);
      emitPillarSides(out, matrix, x1 - thickness, y0, z1 - thickness, x1, y1, z1,
         edgeRed, edgeGreen, edgeBlue, alpha);

      for (float edgeY : new float[]{y0, y1 - thickness}) {
         emitPillarSides(out, matrix, x0, edgeY, z0, x1, edgeY + thickness, z0 + thickness,
            edgeRed, edgeGreen, edgeBlue, alpha);
         emitPillarSides(out, matrix, x0, edgeY, z1 - thickness, x1, edgeY + thickness, z1,
            edgeRed, edgeGreen, edgeBlue, alpha);
         emitPillarSides(out, matrix, x0, edgeY, z0, x0 + thickness, edgeY + thickness, z1,
            edgeRed, edgeGreen, edgeBlue, alpha);
         emitPillarSides(out, matrix, x1 - thickness, edgeY, z0, x1, edgeY + thickness, z1,
            edgeRed, edgeGreen, edgeBlue, alpha);
      }
   }

   private static void vertex(VertexConsumer out, Matrix4f matrix, float x, float y, float z,
                              int red, int green, int blue, int alpha) {
      out.vertex(matrix, x, y, z).color(red, green, blue, alpha);
   }

   private static boolean overlaps(double[] a, double[] b) {
      return a[0] <= b[2] && a[2] >= b[0] && a[1] <= b[3] && a[3] >= b[1];
   }

   private void logRenderError(String status, RuntimeException error) {
      long now = System.currentTimeMillis();
      if (now - this.lastRenderErrorLogMs < 5_000L) return;
      this.lastRenderErrorLogMs = now;
      LOGGER.error("[HamasDetector] RENDER status={}", status, error);
   }

   private static void emitAespirahBox(VertexConsumer out, Matrix4f matrix,
                                       float x0, float y0, float z0, float x1, float y1, float z1,
                                       int red, int green, int blue, int alpha) {
      out.vertex(matrix, x0, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y0, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x0, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z0).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y1, z1).color(red, green, blue, alpha);
      out.vertex(matrix, x1, y0, z1).color(red, green, blue, alpha);
   }

   private static void emitAnimatedBox(VertexConsumer out, Matrix4f m,
                                       float x0, float y0, float z0, float x1, float y1, float z1,
                                       int phase, int confidence, int seed, int alpha) {
      emitAnimatedFace(out, m, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y1, z0, x0, y1, z1, x1, y1, z1, x1, y1, z0, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y0, z0, x0, y1, z0, x1, y1, z0, x1, y0, z0, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0, phase, confidence, seed, alpha);
      emitAnimatedFace(out, m, x1, y0, z0, x1, y1, z0, x1, y1, z1, x1, y0, z1, phase, confidence, seed, alpha);
   }

   private static void emitAnimatedFace(VertexConsumer out, Matrix4f m,
                                        float ax, float ay, float az, float bx, float by, float bz,
                                        float cx, float cy, float cz, float dx, float dy, float dz,
                                        int phase, int confidence, int seed, int alpha) {
      out.vertex(m, ax, ay, az).texture(0.0F, 0.0F).color(phase, confidence, seed, alpha);
      out.vertex(m, bx, by, bz).texture(1.0F, 0.0F).color(phase, confidence, seed, alpha);
      out.vertex(m, cx, cy, cz).texture(1.0F, 1.0F).color(phase, confidence, seed, alpha);
      out.vertex(m, dx, dy, dz).texture(0.0F, 1.0F).color(phase, confidence, seed, alpha);
   }

   private static synchronized void ensureMarkerLayer() {
      if (markerLayer != null) return;
      markerUnderlayLayer = RenderLayers.debugFilledBox();
      Identifier shader = Identifier.of("client", "core/movement_debug_v2");
      markerPipeline = RenderPipelines.register(
         RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
            .withLocation(Identifier.of("client", "pipeline/movement_debug_v2"))
            .withVertexShader(shader)
            .withFragmentShader(shader)
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build()
      );
      markerLayer = RenderLayer.of("movement_debug_v2", RenderSetup.builder(markerPipeline).expectedBufferSize(4096).build());
      if (!pipelineReadyLogged) {
         pipelineReadyLogged = true;
         LOGGER.info("[HamasDetector] RENDER pipeline_ready underlay=minecraft:debug_filled_box shader=client:core/movement_debug_v2");
      }
   }

   private static synchronized void ensurePillarLayer() {
      if (pillarLayer != null) return;
      pillarPipeline = RenderPipelines.register(
         RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
            .withLocation(Identifier.of("client", "pipeline/hamas_detector_pillar"))
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build()
      );
      pillarLayer = RenderLayer.of("hamas_detector_pillar",
         RenderSetup.builder(pillarPipeline).expectedBufferSize(65536).build());
      LOGGER.info("[HamasDetector] RENDER pillar_pipeline_ready depth=off width=6 height=dimension");
   }

   private static long mix64(long value) {
      value = (value ^ (value >>> 30)) * 0xbf58476d1ce4e5b9L;
      value = (value ^ (value >>> 27)) * 0x94d049bb133111ebL;
      return value ^ (value >>> 31);
   }

   private record Signal(BlockPos pos, SignalType type) { }
   private record PillarMarker(ChunkFlagRenderer.ChunkRect rect, int color) { }

   private record BaseCandidate(int score, int confidence, String reason) { }
   private record BaseEvidence(int amethyst, int budding, int amethystLightHits, boolean suspicious) { }
   private record BaseCluster(long leader, int minChunkX, int maxChunkX, int minChunkZ, int maxChunkZ,
                              int score, double centroidX, double centroidZ, int amethystScore,
                              double radius, boolean deepAmethyst, List<Long> members) { }

   private enum SignalType {
      MINING(1.25),
      CONTAINER(3.6),
      MECHANISM(1.8),
      MULTI_BLOCK(1.25),
      EXPLOSION(1.0),
      BASE_LIGHT(2.0);

      private final double weight;
      SignalType(double weight) { this.weight = weight; }
   }

   private static final class ChunkActivity {
      private double evidence;
      private long lastSeen;
      private long lastDecay;
      private int signalMask;
      private boolean loggedMarker;
      private final long[] lastSignal = new long[SignalType.values().length];

      private ChunkActivity(long now) {
         this.lastSeen = now;
         this.lastDecay = now;
      }

      private void add(SignalType type, long now) {
         this.decay(now);
         int index = type.ordinal();
         if (now - this.lastSignal[index] < SIGNAL_COOLDOWN_NANOS) return;
         this.lastSignal[index] = now;
         this.signalMask |= 1 << index;
         this.evidence += type.weight;
         this.lastSeen = now;
      }

      private void decay(long now) {
         long elapsed = now - this.lastDecay;
         if (elapsed > 0L) this.evidence *= Math.exp(-0.6931471805599453 * elapsed / HALF_LIFE_NANOS);
         this.lastDecay = now;
         this.signalMask = 0;
         for (int i = 0; i < this.lastSignal.length; i++) {
            if (this.lastSignal[i] > 0L && now - this.lastSignal[i] <= EVIDENCE_WINDOW_NANOS) {
               this.signalMask |= 1 << i;
            }
         }
      }

      private double effectiveEvidence() {
         int independentSignals = Integer.bitCount(this.signalMask);
         return this.evidence * (1.0 + Math.max(0, independentSignals - 1) * 0.22);
      }
   }
}
