package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import net.minecraft.world.chunk.light.LightStorage;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.mixin.ChunkLightProviderAccessor;
import dev.clutch.mixin.ChunkToNibbleArrayMapAccessor;
import dev.clutch.mixin.LightStorageAccessor;
import dev.clutch.utils.render.ChunkFlagRenderer;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.StickyChunkSelector;
import dev.clutch.utils.misc.Uq;
import dev.clutch.utils.misc.Sf;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ModuleAnnotation(
   name = "Sus Chunk Finder V2",
   category = Category.PLAYER,
   desc = "Scans every chunk around you and flags the single most suspicious geode region"
)
@Environment(EnvType.CLIENT)
public class AespirahFinder extends Module {
   private static final Logger LOGGER = LoggerFactory.getLogger("client/SusChunkFinderV2");
   private static final int MIN_Y = -64;
   private static final int MAX_Y = 64;
   private static final int MAX_RENDER_BOXES_PER_CHUNK = 400;
   private static final int CONFIRM_NEEDED = 2;
   private static final int[][] NEIGHBORS = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

   public final SliderSetting threshold = new SliderSetting(this, "Sensitivity", 32.0F, 6.0F, 100.0F, 1.0F);
   public final SliderSetting susDistance = new SliderSetting(this, "Simulation Distance", 4.0F, 2.0F, 16.0F, 1.0F);
   public final SliderSetting susOpacity = new SliderSetting(this, "Sus Opacity", 0.5F, 0.0F, 1.0F, 0.05F);
   public final BooleanSetting renderClusters = new BooleanSetting(this, "Render Clusters", true);
   public final Tf susColor = new Tf(this, "Sus Color", new Color(255, 30, 30).getRGB());
   public final Tf clusterColor = new Tf(this, "Cluster Color", new Color(180, 100, 255).getRGB());
   public final Sf examplePlateButton = new Sf(this, "Example Plate (60s)", this::startExamplePlate);
   public final BooleanSetting bypassObfuscation = new BooleanSetting(this, "Bypass Obfuscation", true);
   public final BooleanSetting packetScan = new BooleanSetting(this, "Packet Scan", true);

   public final Set<Long> queuedChunks = ConcurrentHashMap.newKeySet();
   public final Set<ChunkPos> notifiedChunks = ConcurrentHashMap.newKeySet();
   public final Set<ChunkPos> markedChunks = ConcurrentHashMap.newKeySet();
   public final Set<ChunkPos> ungrownChunks = ConcurrentHashMap.newKeySet();
   public final Set<ChunkPos> confirmedGrownChunks = ConcurrentHashMap.newKeySet();
   public final Map<ChunkPos, Integer> geodeChunkHits = new ConcurrentHashMap<>();
   public final Map<ChunkPos, Integer> visibleBuddingHits = new ConcurrentHashMap<>();
   public final Map<ChunkPos, Set<BlockPos>> foundPositions = new ConcurrentHashMap<>();
   public final Map<ChunkPos, Integer> confirmStreak = new ConcurrentHashMap<>();
   public final ExecutorService scanExecutor = Executors.newSingleThreadExecutor(r -> {
      Thread thread = new Thread(r, "Aespirah-HorizonScanner");
      thread.setDaemon(true);
      thread.setPriority(1);
      return thread;
   });
   public final LinkedBlockingQueue<long[]> scanQueue = new LinkedBlockingQueue<>();
   public final AtomicBoolean scannerRunning = new AtomicBoolean(false);

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);
   private int tickCounter;
   private final ChunkFlagRenderer examplePlateRenderer = new ChunkFlagRenderer();
   private long examplePlateExpiresAtMs;
   private double examplePlateX;
   private double examplePlateZ;
   private double examplePlateY;
   private List<SusRegion> cachedRegions = List.of();
   private long lastRegionComputeMs;
   private final StickyChunkSelector regionPicker = new StickyChunkSelector();
   private volatile SusRegion selectedRegion;

   /** A different region must be 30% stronger before the single flag moves. */
   private static final double REGION_STABILITY_MARGIN = 1.3;

   public AespirahFinder() {
      super();
   }

   private static RenderLayer plateLayerCache;

   private static RenderLayer PLATE_LAYER() {
      if (plateLayerCache == null) {
         plateLayerCache = RenderLayer.of(
            "aespirah_sus_plate",
            RenderSetup.builder(PLATE_PIPELINE()).expectedBufferSize(4096).build()
         );
      }
      return plateLayerCache;
   }

   private static RenderPipeline platePipelineCache;

   private static RenderPipeline PLATE_PIPELINE() {
      if (platePipelineCache == null) {
         platePipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "aespirah_sus_plate"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build()
         );
      }
      return platePipelineCache;
   }

   public int getEffectiveScanRadius() {
      if (EventItemUse.options != null) {
         try {
            return Math.max(2, Math.min(32, EventItemUse.options.getViewDistance().getValue()));
         } catch (Throwable ignored) {
         }
      }
      return 16;
   }

   public int getEffectiveSusRadius() {
      return Math.round(this.susDistance.getValue());
   }

   @Override
   protected void onEnable() {
      this.scanQueue.clear();
      this.queuedChunks.clear();
      this.foundPositions.clear();
      this.geodeChunkHits.clear();
      this.visibleBuddingHits.clear();
      this.markedChunks.clear();
      this.ungrownChunks.clear();
      this.notifiedChunks.clear();
      this.confirmStreak.clear();
      this.examplePlateExpiresAtMs = 0L;
      this.regionPicker.reset();
      this.selectedRegion = null;
      this.examplePlateRenderer.clear();
      this.tickCounter = 0;
      this.enqueueFullScan();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.examplePlateExpiresAtMs = 0L;
      this.regionPicker.reset();
      this.selectedRegion = null;
      this.examplePlateRenderer.clear();
      this.scanQueue.clear();
      this.queuedChunks.clear();
      this.foundPositions.clear();
      this.geodeChunkHits.clear();
      this.visibleBuddingHits.clear();
      this.markedChunks.clear();
      this.ungrownChunks.clear();
      this.confirmedGrownChunks.clear();
      this.notifiedChunks.clear();
      this.confirmStreak.clear();
   }

   @EventTarget
   public void onPacketReceive(EventStep event) {
      if (event.isSend() || EventItemUse.world == null || EventItemUse.player == null) return;
      Packet<?> packet = event.getPacket();

      if (packet instanceof ChunkDataS2CPacket chunkPacket) {
         this.enqueueChunk(chunkPacket.getChunkX(), chunkPacket.getChunkZ());
         if (this.bypassObfuscation.getValue() && this.packetScan.getValue()) {
            this.scanChunkPacket(chunkPacket);
         }
      } else if (packet instanceof LightUpdateS2CPacket lightPacket) {
         this.enqueueChunk(lightPacket.getChunkX(), lightPacket.getChunkZ());
      } else if (packet instanceof BlockUpdateS2CPacket bUpdate) {
         BlockPos pos = bUpdate.getPos();
         BlockState state = bUpdate.getState();
         if (this.isAmethystRelated(state)) {
            this.handleBlockStateChange(pos, state);
         }
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket delta) {
         delta.visitUpdates((pos, state) -> {
            if (this.isAmethystRelated(state)) {
               this.handleBlockStateChange(pos, state);
            }
         });
      }
   }

   private boolean isAmethystRelated(BlockState state) {
      if (state == null) return false;
      return state.isAir()
         || state.isOf(Blocks.AMETHYST_CLUSTER)
         || state.isOf(Blocks.SMALL_AMETHYST_BUD)
         || state.isOf(Blocks.MEDIUM_AMETHYST_BUD)
         || state.isOf(Blocks.LARGE_AMETHYST_BUD)
         || state.isOf(Blocks.BUDDING_AMETHYST)
         || state.isOf(Blocks.CALCITE)
         || state.isOf(Blocks.SMOOTH_BASALT);
   }

   private void handleBlockStateChange(BlockPos pos, BlockState state) {
      ChunkPos cp = new ChunkPos(pos.getX() >> 4, pos.getZ() >> 4);
      if (state.isAir()) {
         if (this.confirmedGrownChunks.remove(cp)) {
            this.geodeChunkHits.remove(cp);
            this.foundPositions.remove(cp);
            this.confirmStreak.remove(cp);
         }
      }
      this.enqueueChunk(cp.x, cp.z);
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      this.enqueueChunk(event.getChunkX(), event.getChunkZ());
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      BlockPos pos = event.getPos();
      if (pos == null) return;
      BlockState neu = event.getNewState();
      if (neu != null && neu.isAir()) {
         // Mined-out amethyst invalidates a confirmed flag immediately.
         BlockState old = event.getOldState();
         if (old != null && (old.isOf(Blocks.AMETHYST_CLUSTER) || old.isOf(Blocks.SMALL_AMETHYST_BUD)
            || old.isOf(Blocks.MEDIUM_AMETHYST_BUD) || old.isOf(Blocks.LARGE_AMETHYST_BUD)
            || old.isOf(Blocks.BUDDING_AMETHYST))) {
            ChunkPos cp = new ChunkPos(pos.getX() >> 4, pos.getZ() >> 4);
            if (this.confirmedGrownChunks.remove(cp)) {
               this.geodeChunkHits.remove(cp);
               this.foundPositions.remove(cp);
               this.confirmStreak.remove(cp);
            }
         }
      }
      this.enqueueChunk(pos.getX() >> 4, pos.getZ() >> 4);
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      ++this.tickCounter;
      if (this.tickCounter % 10 == 0) {
         this.pruneFarClusters();
         int n = this.getEffectiveScanRadius();
         ChunkPos playerPos = EventItemUse.player.getChunkPos();
         for (int i = -n; i <= n; ++i) {
            for (int j = -n; j <= n; ++j) {
               this.enqueueChunk(playerPos.x + i, playerPos.z + j);
            }
         }
      }
      this.drainScanQueue();
   }

   private void pruneFarClusters() {
      if (EventItemUse.player == null) return;
      int n = this.getEffectiveScanRadius() + 6;
      ChunkPos playerPos = EventItemUse.player.getChunkPos();
      Set<ChunkPos> all = new HashSet<>();
      all.addAll(this.markedChunks);
      all.addAll(this.ungrownChunks);
      all.addAll(this.confirmedGrownChunks);
      all.addAll(this.foundPositions.keySet());
      all.addAll(this.geodeChunkHits.keySet());
      all.addAll(this.visibleBuddingHits.keySet());
      all.addAll(this.confirmStreak.keySet());
      for (ChunkPos pos : all) {
         int dx = Math.abs(pos.x - playerPos.x);
         int dz = Math.abs(pos.z - playerPos.z);
         if (Math.max(dx, dz) <= n) continue;
         this.unloadChunk(pos);
      }
   }

   public void unloadChunk(ChunkPos pos) {
      this.foundPositions.remove(pos);
      this.geodeChunkHits.remove(pos);
      this.visibleBuddingHits.remove(pos);
      this.markedChunks.remove(pos);
      this.ungrownChunks.remove(pos);
      this.confirmedGrownChunks.remove(pos);
      this.notifiedChunks.remove(pos);
      this.confirmStreak.remove(pos);
      this.queuedChunks.remove(encodeChunk(pos.x, pos.z));
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;

      long now = System.currentTimeMillis();
      // Region clustering is expensive (graph search, per-frame allocations).
      // Recompute a few times per second instead of once per rendered frame.
      if (now - this.lastRegionComputeMs >= 150L) {
         this.lastRegionComputeMs = now;
         this.cachedRegions = this.calculateSusRegions();
         this.updateSelectedRegion();
      }

      SusRegion target = this.selectedRegion;
      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();

      // One static plate: no morphing, no sliding, exactly the selected region.
      if (target != null) {
         int packed = this.susColor.getValue();
         int alpha = Math.round(this.susOpacity.getValue() * 255.0F);
         float x0 = (float) (target.minBlockX() - cameraPos.x);
         float z0 = (float) (target.minBlockZ() - cameraPos.z);
         float x1 = (float) (target.maxBlockX() - cameraPos.x);
         float z1 = (float) (target.maxBlockZ() - cameraPos.z);
         float y0 = (float) (63.0 - cameraPos.y);
         float y1 = y0 + 0.05F;
         VertexConsumer plate = immediate.getBuffer(PLATE_LAYER());
         drawBoxFaces(plate, matrix, x0, y0, z0, x1, y1, z1,
            packed >> 16 & 255, packed >> 8 & 255, packed & 255, alpha);
      }

      if (this.examplePlateExpiresAtMs != 0L && now >= this.examplePlateExpiresAtMs) {
         this.examplePlateExpiresAtMs = 0L;
         LOGGER.info("[SusChunkFinderV2] EXAMPLE_PLATE expired");
      }
      List<ChunkFlagRenderer.ChunkRect> exampleRects = new ArrayList<>(1);
      if (this.examplePlateExpiresAtMs > now) {
         exampleRects.add(new ChunkFlagRenderer.ChunkRect(
            this.examplePlateX - 8.0, this.examplePlateZ - 8.0,
            this.examplePlateX + 8.0, this.examplePlateZ + 8.0));
      }
      this.examplePlateRenderer.render(event, exampleRects, this.susColor.getValue(),
         this.susOpacity.getValue(), this.examplePlateY, this.examplePlateY + 0.05);

      VertexConsumer consumer = immediate.getBuffer(RenderLayers.debugFilledBox());

      // Cluster boxes are limited to the flagged region so the screen stays readable.
      if (target != null && !this.foundPositions.isEmpty() && this.renderClusters.getValue()) {
         int thresh = Math.max(6, Math.round(this.threshold.getValue()));
         for (Map.Entry<ChunkPos, Set<BlockPos>> entry : this.foundPositions.entrySet()) {
            ChunkPos pos = entry.getKey();
            if (pos.x < target.minChunkX || pos.x > target.maxChunkX
               || pos.z < target.minChunkZ || pos.z > target.maxChunkZ) continue;
            int hits = this.geodeChunkHits.getOrDefault(pos, 0);
            Set<BlockPos> set = entry.getValue();
            if ((!this.markedChunks.contains(pos) && hits < thresh) || set == null || set.isEmpty()) continue;
            int count = 0;
            int clusterPacked = this.clusterColor.getValue();
            int[] clusterRGB = new int[]{clusterPacked >> 16 & 255, clusterPacked >> 8 & 255, clusterPacked & 255};
            for (BlockPos bpos : set) {
               if (count++ >= MAX_RENDER_BOXES_PER_CHUNK) break;
               drawBoxFaces(consumer, matrix,
                  (float) (bpos.getX() - cameraPos.x), (float) (bpos.getY() - cameraPos.y), (float) (bpos.getZ() - cameraPos.z),
                  (float) (bpos.getX() + 1 - cameraPos.x), (float) (bpos.getY() + 1 - cameraPos.y), (float) (bpos.getZ() + 1 - cameraPos.z),
                  clusterRGB[0], clusterRGB[1], clusterRGB[2], 140);
            }
         }
      }

      immediate.draw();
   }

   /**
    * Keeps one region flagged. Regions are recomputed a few times per second, so the selector is
    * keyed by the region's min chunk; the same region keeps winning across recomputes, and a
    * different one has to be {@code REGION_STABILITY_MARGIN} stronger to take over.
    */
   private void updateSelectedRegion() {
      Map<Long, Double> scores = new HashMap<>();
      Map<Long, SusRegion> byKey = new HashMap<>();
      for (SusRegion region : this.cachedRegions) {
         long key = ChunkPos.toLong(region.minChunkX, region.minChunkZ);
         scores.put(key, (double) region.score);
         byKey.put(key, region);
      }

      Long best = this.regionPicker.select(
         scores, 0.0, 1.0, REGION_STABILITY_MARGIN, 0.0, Comparator.comparingLong(Long::longValue)
      );
      this.selectedRegion = best == null ? null : byKey.get(best);
   }

   private void startExamplePlate() {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         LOGGER.warn("[SusChunkFinderV2] EXAMPLE_PLATE ignored: enter a world first");
         return;
      }
      if (!this.isEnabled()) this.setEnabled(true, false);
      float yaw = (float) Math.toRadians(EventItemUse.player.getYaw());
      this.examplePlateX = EventItemUse.player.getX() - Math.sin(yaw) * 8.0;
      this.examplePlateZ = EventItemUse.player.getZ() + Math.cos(yaw) * 8.0;
      this.examplePlateY = EventItemUse.player.getY() - 0.05;
      this.examplePlateExpiresAtMs = System.currentTimeMillis() + 60_000L;
      LOGGER.info("[SusChunkFinderV2] EXAMPLE_PLATE started x={} y={} z={} durationSeconds=60",
         Math.floor(this.examplePlateX), Math.floor(this.examplePlateY), Math.floor(this.examplePlateZ));
   }

   public List<SusRegion> calculateSusRegions() {
      if (this.geodeChunkHits.isEmpty() && this.ungrownChunks.isEmpty() && this.confirmedGrownChunks.isEmpty()) {
         return Collections.emptyList();
      }
      int susRad = this.getEffectiveSusRadius();
      int sensitivity = Math.round(this.threshold.getValue());
      Set<ChunkPos> allGeodeChunks = new HashSet<>(this.geodeChunkHits.keySet());
      allGeodeChunks.addAll(this.ungrownChunks);
      allGeodeChunks.addAll(this.confirmedGrownChunks);
      List<ChunkPos> chunkList = new ArrayList<>(allGeodeChunks);
      List<GeodeStructure> structures = new ArrayList<>();
      Set<ChunkPos> visited = new HashSet<>();
      for (ChunkPos root : chunkList) {
         if (visited.contains(root)) continue;
         List<ChunkPos> cluster = new ArrayList<>();
         ArrayDeque<ChunkPos> queue = new ArrayDeque<>();
         queue.add(root);
         visited.add(root);
         int minCx = root.x;
         int maxCx = root.x;
         int minCz = root.z;
         int maxCz = root.z;
         int totalHits = 0;
         int maxHits = 0;
         int totalBudding = 0;
         while (!queue.isEmpty()) {
            ChunkPos cur = queue.poll();
            cluster.add(cur);
            int n = this.geodeChunkHits.getOrDefault(cur, 0);
            int b = this.visibleBuddingHits.getOrDefault(cur, 0);
            totalHits += n;
            maxHits = Math.max(maxHits, n);
            totalBudding += b;
            minCx = Math.min(minCx, cur.x);
            maxCx = Math.max(maxCx, cur.x);
            minCz = Math.min(minCz, cur.z);
            maxCz = Math.max(maxCz, cur.z);
            for (ChunkPos other : chunkList) {
               if (visited.contains(other) || Math.abs(cur.x - other.x) > 1 || Math.abs(cur.z - other.z) > 1
                  || Math.max(maxCx, other.x) - Math.min(minCx, other.x) > 1
                  || Math.max(maxCz, other.z) - Math.min(minCz, other.z) > 1) continue;
               visited.add(other);
               queue.add(other);
            }
         }
         boolean isGrown = maxHits >= sensitivity || totalHits >= sensitivity;
         for (ChunkPos c : cluster) {
            if (!this.confirmedGrownChunks.contains(c)) continue;
            isGrown = true;
            break;
         }
         structures.add(new GeodeStructure(minCx, maxCx, minCz, maxCz, cluster, totalHits, maxHits, totalBudding, isGrown));
      }

      List<GeodeStructure> grownList = new ArrayList<>();
      List<GeodeStructure> ungrownList = new ArrayList<>();
      Set<ChunkPos> grownPos = new HashSet<>();
      Set<ChunkPos> ungrownPos = new HashSet<>();
      for (GeodeStructure g : structures) {
         if (g.isGrown) {
            grownList.add(g);
            grownPos.addAll(g.chunks);
            this.confirmedGrownChunks.addAll(g.chunks);
            continue;
         }
         ungrownList.add(g);
         ungrownPos.addAll(g.chunks);
      }
      this.markedChunks.clear();
      this.markedChunks.addAll(grownPos);
      this.ungrownChunks.clear();
      this.ungrownChunks.addAll(ungrownPos);

      int grownCount = grownList.size();
      if (grownCount == 0) {
         return Collections.emptyList();
      }

      List<int[]> candidateBoxes = new ArrayList<>();
      List<Integer> geodeCounts = new ArrayList<>();
      List<Integer> candidateScores = new ArrayList<>();
      if (grownCount == 1) {
         GeodeStructure g = grownList.get(0);
         candidateBoxes.add(new int[]{g.centerCx - susRad, g.centerCz - susRad, g.centerCx + susRad, g.centerCz + susRad});
         geodeCounts.add(1);
         candidateScores.add(g.totalHits + g.totalVisibleBudding);
      } else {
         boolean[][] adj = new boolean[grownCount][grownCount];
         for (int i = 0; i < grownCount; ++i) {
            for (int j = i + 1; j < grownCount; ++j) {
               GeodeStructure g1 = grownList.get(i);
               GeodeStructure g2 = grownList.get(j);
               int dx = Math.abs(g1.centerCx - g2.centerCx);
               int dz = Math.abs(g1.centerCz - g2.centerCz);
               if (dx > 2 * susRad || dz > 2 * susRad) continue;
               adj[i][j] = true;
               adj[j][i] = true;
            }
         }
         List<Set<Integer>> cliques = new ArrayList<>();
         Set<Integer> allIdx = new HashSet<>();
         for (int i = 0; i < grownCount; ++i) allIdx.add(i);
         bronKerbosch(new HashSet<>(), allIdx, new HashSet<>(), adj, cliques);
         Set<Integer> handled = new HashSet<>();
         for (Set<Integer> set : cliques) {
            if (set.size() <= 1) continue;
            int minX = Integer.MIN_VALUE;
            int maxX = Integer.MAX_VALUE;
            int minZ = Integer.MIN_VALUE;
            int maxZ = Integer.MAX_VALUE;
            for (int idx : set) {
               GeodeStructure g = grownList.get(idx);
               minX = Math.max(minX, g.centerCx - susRad);
               maxX = Math.min(maxX, g.centerCx + susRad);
               minZ = Math.max(minZ, g.centerCz - susRad);
               maxZ = Math.min(maxZ, g.centerCz + susRad);
            }
            if (minX > maxX || minZ > maxZ) continue;
            candidateBoxes.add(new int[]{minX, minZ, maxX, maxZ});
            geodeCounts.add(set.size());
            int score = 0;
            for (int idx : set) {
               GeodeStructure member = grownList.get(idx);
               score += member.totalHits + member.totalVisibleBudding;
            }
            candidateScores.add(score);
            handled.addAll(set);
         }
         for (int i = 0; i < grownCount; ++i) {
            if (handled.contains(i)) continue;
            GeodeStructure g = grownList.get(i);
            candidateBoxes.add(new int[]{g.centerCx - susRad, g.centerCz - susRad, g.centerCx + susRad, g.centerCz + susRad});
            geodeCounts.add(1);
            candidateScores.add(g.totalHits + g.totalVisibleBudding);
         }
      }

      List<SusRegion> regions = new ArrayList<>();
      Set<String> regionKeys = new HashSet<>();
      for (int i = 0; i < candidateBoxes.size(); ++i) {
         int[] box = candidateBoxes.get(i);
         int minX = box[0];
         int minZ = box[1];
         int maxX = box[2];
         int maxZ = box[3];
         int count = geodeCounts.get(i);
         int score = candidateScores.get(i);
         int width = maxX - minX + 1;
         int height = maxZ - minZ + 1;
         if (width <= 0 || height <= 0) continue;
         List<GeodeStructure> overlappingUngrown = new ArrayList<>();
         for (GeodeStructure ug : ungrownList) {
            int ugMinX = ug.centerCx - susRad;
            int ugMaxX = ug.centerCx + susRad;
            int ugMinZ = ug.centerCz - susRad;
            int ugMaxZ = ug.centerCz + susRad;
            if (ugMinX > maxX || ugMaxX < minX || ugMinZ > maxZ || ugMaxZ < minZ) continue;
            overlappingUngrown.add(ug);
         }
         if (overlappingUngrown.isEmpty()) {
            String key = minX + ":" + minZ + ":" + maxX + ":" + maxZ;
            if (!regionKeys.add(key)) continue;
            regions.add(new SusRegion(minX, minZ, maxX, maxZ, count, susRad, score));
            continue;
         }
         boolean[][] grid = new boolean[width][height];
         int validCount = 0;
         for (int gx = 0; gx < width; ++gx) {
            int worldCx = minX + gx;
            for (int gz = 0; gz < height; ++gz) {
               int worldCz = minZ + gz;
               boolean excluded = false;
               for (GeodeStructure ug : overlappingUngrown) {
                  if (worldCx < ug.centerCx - susRad || worldCx > ug.centerCx + susRad
                     || worldCz < ug.centerCz - susRad || worldCz > ug.centerCz + susRad) continue;
                  excluded = true;
                  break;
               }
               grid[gx][gz] = !excluded;
               if (!excluded) ++validCount;
            }
         }
         if (validCount == 0) {
            String key = minX + ":" + minZ + ":" + maxX + ":" + maxZ;
            if (!regionKeys.add(key)) continue;
            regions.add(new SusRegion(minX, minZ, maxX, maxZ, count, susRad, score));
            continue;
         }
         for (int gz = 0; gz < height; ++gz) {
            for (int gx = 0; gx < width; ++gx) {
               if (!grid[gx][gz]) continue;
               int rectW = 0;
               while (gx + rectW < width && grid[gx + rectW][gz]) ++rectW;
               int rectH = 1;
               while (gz + rectH < height) {
                  boolean rowOk = true;
                  for (int k = 0; k < rectW; ++k) {
                     if (grid[gx + k][gz + rectH]) continue;
                     rowOk = false;
                     break;
                  }
                  if (!rowOk) break;
                  ++rectH;
               }
               for (int dy = 0; dy < rectH; ++dy) {
                  for (int dx = 0; dx < rectW; ++dx) {
                     grid[gx + dx][gz + dy] = false;
                  }
               }
               int rMinX = minX + gx;
               int rMinZ = minZ + gz;
               int rMaxX = minX + gx + rectW - 1;
               int rMaxZ = minZ + gz + rectH - 1;
               String key = rMinX + ":" + rMinZ + ":" + rMaxX + ":" + rMaxZ;
               if (!regionKeys.add(key)) continue;
               regions.add(new SusRegion(rMinX, rMinZ, rMaxX, rMaxZ, count, susRad, score));
            }
         }
      }
      return regions;
   }

   private static void bronKerbosch(Set<Integer> r, Set<Integer> p, Set<Integer> x, boolean[][] adj, List<Set<Integer>> cliques) {
      if (p.isEmpty() && x.isEmpty()) {
         if (!r.isEmpty()) cliques.add(new HashSet<>(r));
         return;
      }
      List<Integer> pList = new ArrayList<>(p);
      for (int v : pList) {
         Set<Integer> newR = new HashSet<>(r);
         newR.add(v);
         Set<Integer> newP = new HashSet<>();
         for (int u : p) {
            if (adj[v][u]) newP.add(u);
         }
         Set<Integer> newX = new HashSet<>();
         for (int u : x) {
            if (adj[v][u]) newX.add(u);
         }
         bronKerbosch(newR, newP, newX, adj, cliques);
         p.remove(v);
         x.add(v);
      }
   }

   public void enqueueChunk(int cx, int cz) {
      long key = encodeChunk(cx, cz);
      if (this.queuedChunks.add(key)) {
         this.scanQueue.offer(new long[]{cx, cz});
      }
   }

   public void drainScanQueue() {
      if (this.scannerRunning.get() || this.scanQueue.isEmpty()) return;
      if (!this.scannerRunning.compareAndSet(false, true)) return;
      this.scanExecutor.submit(() -> {
         try {
            World w = EventItemUse.world;
            if (w == null) return;
            long[] pair;
            while ((pair = this.scanQueue.poll()) != null && this.isEnabled()) {
               if (EventItemUse.world == null) break;
               int cx = (int) pair[0];
               int cz = (int) pair[1];
               this.queuedChunks.remove(encodeChunk(cx, cz));
               if (!EventItemUse.world.getChunkManager().isChunkLoaded(cx, cz)) continue;
               WorldChunk chunk = EventItemUse.world.getChunk(cx, cz);
               if (chunk == null || chunk.isEmpty()) continue;
               this.scanChunk(EventItemUse.world, chunk);
            }
         } catch (Exception e) {
            e.printStackTrace();
         } finally {
            this.scannerRunning.set(false);
         }
      });
   }

   private void enqueueFullScan() {
      if (this.scannerRunning.get() || !this.scanQueue.isEmpty()) return;
      if (!this.scannerRunning.compareAndSet(false, true)) return;
      this.scanExecutor.submit(() -> {
         try {
            if (EventItemUse.player == null || EventItemUse.world == null) return;
            ChunkPos playerPos = EventItemUse.player.getChunkPos();
            int r = this.getEffectiveScanRadius();
            for (int dx = -r; dx <= r; ++dx) {
               for (int dz = -r; dz <= r; ++dz) {
                  this.enqueueChunk(playerPos.x + dx, playerPos.z + dz);
               }
            }
         } finally {
            this.scannerRunning.set(false);
         }
      });
   }

   private void scanChunk(World world, WorldChunk chunk) {
      if (chunk == null) return;
      ChunkPos pos = chunk.getPos();
      if (this.confirmedGrownChunks.contains(pos)) return;
      // Fast path: budding amethyst only generates inside geodes, so grown
      // buds on budding rock confirm the chunk immediately.
      if (this.scanBuddingFast(world, chunk)) return;
      Long2ObjectOpenHashMap<ChunkNibbleArray> lightArrays = this.blockLightArrays();
      BlockPos center = this.findGeodeCenter(world, chunk);
      if (center != null) {
         this.scanChunkStandardWithCenter(world, chunk, center, lightArrays);
         if (!this.confirmedGrownChunks.contains(pos)) {
            this.scanChunkLightOnly(world, chunk, lightArrays);
         }
      } else {
         this.scanChunkLightOnly(world, chunk, lightArrays);
      }
   }

   private boolean bumpStreak(ChunkPos pos) {
      int s = this.confirmStreak.merge(pos, 1, Integer::sum);
      if (s >= CONFIRM_NEEDED) {
         this.confirmStreak.remove(pos);
         return true;
      }
      return false;
   }

   private boolean hasNeighbourSupport(ChunkPos pos, int own, int reqHits) {
      int total = own;
      for (int dx = -1; dx <= 1; dx++) {
         for (int dz = -1; dz <= 1; dz++) {
            if (dx == 0 && dz == 0) continue;
            Integer h = this.geodeChunkHits.get(new ChunkPos(pos.x + dx, pos.z + dz));
            if (h != null) {
               total += h;
               if (total >= reqHits) return true;
            }
         }
      }
      return total >= reqHits || this.hasHamasSupport(pos);
   }

   private boolean hasHamasSupport(ChunkPos pos) {
      try {
         HamasDetector hamas = Uq.get(HamasDetector.class);
         if (hamas == null || !hamas.isEnabled()) return false;
         for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
               if (hamas.hasBaseCandidate(pos.x + dx, pos.z + dz)) return true;
            }
         }
      } catch (Throwable ignored) {
      }
      return false;
   }

   private int countShellBlocks(World world, int cx, int cy, int cz, int range) {
      int r = Math.max(2, Math.min(9, range));
      BlockPos.Mutable m = new BlockPos.Mutable();
      int n = 0;
      for (int y = cy - r; y <= cy + r; ++y) {
         for (int x = cx - r; x <= cx + r; ++x) {
            for (int z = cz - r; z <= cz + r; ++z) {
               m.set(x, y, z);
               BlockState s = world.getBlockState(m);
               if (s.isOf(Blocks.CALCITE) || s.isOf(Blocks.AMETHYST_BLOCK)
                  || s.isOf(Blocks.BUDDING_AMETHYST) || s.isOf(Blocks.SMOOTH_BASALT)) {
                  if (++n >= 8) return n;
               }
            }
         }
      }
      return n;
   }

   private boolean scanBuddingFast(World world, WorldChunk chunk) {
      ChunkPos pos = chunk.getPos();
      ChunkSection[] sections = chunk.getSectionArray();
      boolean anyBudding = false;
      for (ChunkSection section : sections) {
         if (section == null || section.isEmpty()) continue;
         if (section.hasAny(state -> state.isOf(Blocks.BUDDING_AMETHYST))) {
            anyBudding = true;
            break;
         }
      }
      if (!anyBudding) return false;
      Set<BlockPos> grownBuds = new HashSet<>();
      int buddingCount = 0;
      int bottomY = chunk.getBottomSectionCoord();
      BlockPos.Mutable m = new BlockPos.Mutable();
      BlockPos.Mutable n = new BlockPos.Mutable();
      for (int i = 0; i < sections.length && grownBuds.size() < 256; ++i) {
         ChunkSection section = sections[i];
         if (section == null || section.isEmpty()) continue;
         if (!section.hasAny(state -> state.isOf(Blocks.BUDDING_AMETHYST))) continue;
         int baseY = (bottomY + i) << 4;
         for (int x = 0; x < 16 && grownBuds.size() < 256; ++x) {
            for (int y = 0; y < 16 && grownBuds.size() < 256; ++y) {
               for (int z = 0; z < 16 && grownBuds.size() < 256; ++z) {
                  if (!section.getBlockState(x, y, z).isOf(Blocks.BUDDING_AMETHYST)) continue;
                  ++buddingCount;
                  m.set(pos.getStartX() + x, baseY + y, pos.getStartZ() + z);
                  for (int[] off : NEIGHBORS) {
                     n.set(m.getX() + off[0], m.getY() + off[1], m.getZ() + off[2]);
                     BlockState ns = world.getBlockState(n);
                     if (ns.isOf(Blocks.SMALL_AMETHYST_BUD) || ns.isOf(Blocks.MEDIUM_AMETHYST_BUD)
                        || ns.isOf(Blocks.LARGE_AMETHYST_BUD) || ns.isOf(Blocks.AMETHYST_CLUSTER)) {
                        grownBuds.add(n.toImmutable());
                     }
                  }
               }
            }
         }
      }
      if (grownBuds.isEmpty()) {
         // Real geode rock, but nothing grown yet: suspect, never confirmed.
         if (!this.confirmedGrownChunks.contains(pos)) {
            this.geodeChunkHits.put(pos, 0);
            this.visibleBuddingHits.put(pos, Math.max(1, buddingCount));
            this.ungrownChunks.add(pos);
            this.foundPositions.remove(pos);
            this.notifiedChunks.add(pos);
         }
         return true;
      }
      int reqHits = Math.max(6, Math.round(this.threshold.getValue()));
      this.geodeChunkHits.put(pos, Math.max(reqHits, grownBuds.size()));
      this.visibleBuddingHits.put(pos, buddingCount);
      this.foundPositions.put(pos, grownBuds);
      this.confirmStreak.remove(pos);
      this.confirmedGrownChunks.add(pos);
      this.ungrownChunks.remove(pos);
      this.notifiedChunks.add(pos);
      return true;
   }

   private void scanChunkPacket(ChunkDataS2CPacket packet) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      ChunkPos chunkPos = new ChunkPos(packet.getChunkX(), packet.getChunkZ());
      BlockPos.Mutable mutablePos = new BlockPos.Mutable();
      Set<BlockPos> found = new HashSet<>();
      ChunkPos cp = chunkPos;
      for (int x = 0; x < 16; x++) {
         for (int y = MIN_Y; y <= MAX_Y; y++) {
            for (int z = 0; z < 16; z++) {
               mutablePos.set(chunkPos.getStartX() + x, y, chunkPos.getStartZ() + z);
               BlockState state = EventItemUse.world.getBlockState(mutablePos);
               if (this.isAmethystRelated(state)) {
                  found.add(mutablePos.toImmutable());
               }
            }
         }
      }
      if (!found.isEmpty()) {
         this.geodeChunkHits.put(cp, Math.max(this.geodeChunkHits.getOrDefault(cp, 0), found.size()));
         this.foundPositions.computeIfAbsent(cp, k -> new HashSet<>()).addAll(found);
         this.notifiedChunks.add(cp);
      }
      // Light-level detection: flag chunks below Y0 with unnaturally low light
      // (geodes hide under deepslate obfuscation, but light levels stay accurate)
      for (int x = 0; x < 16; x++) {
         for (int z = 0; z < 16; z++) {
            for (int y = MIN_Y; y <= Math.min(0, MAX_Y); y++) {
               mutablePos.set(chunkPos.getStartX() + x, y, chunkPos.getStartZ() + z);
               int light = EventItemUse.world.getLightLevel(LightType.BLOCK, mutablePos);
               if (light < 4 && !EventItemUse.world.getBlockState(mutablePos).isAir()) {
                  this.geodeChunkHits.put(cp, this.geodeChunkHits.getOrDefault(cp, 0) + 1);
                  this.notifiedChunks.add(cp);
                  break;
               }
            }
         }
      }
   }

   private Long2ObjectOpenHashMap<ChunkNibbleArray> blockLightArrays() {
      try {
         if (EventItemUse.world == null || EventItemUse.world.getLightingProvider() == null) return null;
         var provider = EventItemUse.world.getLightingProvider().get(LightType.BLOCK);
         if (provider instanceof ChunkLightProviderAccessor accessor) {
            LightStorage<?> storage = accessor.clutch$lightStorage();
            if (storage instanceof LightStorageAccessor lsAccessor) {
               ChunkToNibbleArrayMap<?> sectionMap = lsAccessor.clutch$storage();
               if (sectionMap instanceof ChunkToNibbleArrayMapAccessor mapAccessor) {
                  return mapAccessor.clutch$arrays();
               }
            }
         }
      } catch (Throwable ignored) {
      }
      return null;
   }

   private int blockLight(BlockPos pos) {
      return this.blockLight(this.blockLightArrays(), pos);
   }

   private int blockLight(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays, BlockPos pos) {
      if (arrays != null) {
         try {
            int sectionX = pos.getX() >> 4;
            int sectionY = pos.getY() >> 4;
            int sectionZ = pos.getZ() >> 4;
            long sectionKey = ChunkSectionPos.asLong(sectionX, sectionY, sectionZ);
            ChunkNibbleArray array = arrays.get(sectionKey);
            if (array != null && !array.isArrayUninitialized()) {
               return array.get(pos.getX() & 15, pos.getY() & 15, pos.getZ() & 15);
            }
         } catch (Throwable ignored) {
            // Fastutil maps are not thread-safe: the light engine can resize this map while the
            // scan worker reads it. Fall back to the world query below instead of crashing.
         }
      }
      try {
         return EventItemUse.world.getLightLevel(LightType.BLOCK, pos);
      } catch (Throwable ignored) {
         return 0;
      }
   }

   private void scanChunkStandardWithCenter(World world, WorldChunk chunk, BlockPos center, Long2ObjectOpenHashMap<ChunkNibbleArray> lightArrays) {
      ChunkPos pos = chunk.getPos();
      Set<BlockPos> clusterPositions = new HashSet<>();
      Set<BlockPos> buddingPositions = new HashSet<>();
      BlockPos.Mutable mutablePos = new BlockPos.Mutable();
      BlockPos.Mutable neighborPos = new BlockPos.Mutable();
      int startX = pos.getStartX();
      int startZ = pos.getStartZ();
      int minX = Math.max(startX - 2, center.getX() - 8);
      int maxX = Math.min(startX + 17, center.getX() + 8);
      int minY = Math.max(MIN_Y, center.getY() - 8);
      int maxY = Math.min(MAX_Y, center.getY() + 8);
      int minZ = Math.max(startZ - 2, center.getZ() - 8);
      int maxZ = Math.min(startZ + 17, center.getZ() + 8);
      for (int y = minY; y <= maxY; ++y) {
         for (int x = minX; x <= maxX; ++x) {
            for (int z = minZ; z <= maxZ; ++z) {
               mutablePos.set(x, y, z);
               BlockState state = world.getBlockState(mutablePos);
               if (state.isOf(Blocks.SMOOTH_BASALT)) {
                  boolean exposed = false;
                  for (int[] nbr : NEIGHBORS) {
                     neighborPos.set(x + nbr[0], y + nbr[1], z + nbr[2]);
                     BlockState nState = world.getBlockState(neighborPos);
                     boolean passable = nState.isAir() || nState.isOf(Blocks.WATER) || nState.isOf(Blocks.LAVA)
                        || !nState.getFluidState().isEmpty();
                     if (!passable || nState.isOf(Blocks.BUDDING_AMETHYST)) continue;
                     exposed = true;
                     break;
                  }
                  if (!exposed) continue;
                  buddingPositions.add(mutablePos.toImmutable());
                  continue;
               }
               if (state.isOf(Blocks.AMETHYST_CLUSTER)) {
                  clusterPositions.add(mutablePos.toImmutable());
                  continue;
               }
               if (clusterPositions.size() >= 9000) continue;
               boolean isFluidOrAir = state.isAir() || state.isOf(Blocks.WATER) || state.isOf(Blocks.LAVA);
               if (!isFluidOrAir) {
                  z = this.walkForward(world, lightArrays, x, y, z);
                  continue;
               }
               int light = this.blockLight(lightArrays, mutablePos);
               if (light == 4) {
                  z = this.walkForward(world, lightArrays, x, y, z);
                  continue;
               }
               int maxNbrLight = 0;
               boolean foundLightNeighbor = false;
               for (int[] nbr : NEIGHBORS) {
                  neighborPos.set(x + nbr[0], y + nbr[1], z + nbr[2]);
                  int nLight = this.blockLight(lightArrays, neighborPos);
                  if (nLight > maxNbrLight) maxNbrLight = nLight;
                  BlockState nState = world.getBlockState(neighborPos);
                  if (nLight != 4 || (!nState.isAir() && !nState.isOf(Blocks.AMETHYST_CLUSTER))) continue;
                  foundLightNeighbor = true;
               }
               if (maxNbrLight == 4 && foundLightNeighbor) {
                  clusterPositions.add(mutablePos.toImmutable());
               }
               if (maxNbrLight >= 4) {
                  z = this.walkForward(world, lightArrays, x, y, z);
               }
            }
         }
      }

      int reqHits = Math.max(6, Math.round(this.threshold.getValue()));
      List<BlockPos> list = new ArrayList<>(clusterPositions);
      List<Set<BlockPos>> connectedClusters = new ArrayList<>();
      int bestSmallSize = 0;
      boolean[] visited = new boolean[list.size()];
      for (int i = 0; i < list.size(); ++i) {
         if (visited[i]) continue;
         Set<BlockPos> cluster = new HashSet<>();
         ArrayDeque<Integer> queue = new ArrayDeque<>();
         queue.add(i);
         visited[i] = true;
         while (!queue.isEmpty()) {
            int n = queue.poll();
            BlockPos curPos = list.get(n);
            cluster.add(curPos);
            for (int j = 0; j < list.size(); ++j) {
               if (visited[j] || squaredDist(curPos, list.get(j)) > 36.0) continue;
               visited[j] = true;
               queue.add(j);
            }
         }
         if (cluster.size() < reqHits) {
            bestSmallSize = Math.max(bestSmallSize, cluster.size());
            continue;
         }
         connectedClusters.add(cluster);
      }

      Set<BlockPos> largestCluster = null;
      int maxClusterSize = 0;
      for (Set<BlockPos> set : connectedClusters) {
         if (set.size() <= maxClusterSize) continue;
         maxClusterSize = set.size();
         largestCluster = set;
      }

      if (largestCluster != null && maxClusterSize >= reqHits) {
         this.geodeChunkHits.put(pos, maxClusterSize);
         this.visibleBuddingHits.put(pos, buddingPositions.size());
         this.foundPositions.put(pos, largestCluster);
         // Structural gate: real geodes carry a calcite/amethyst shell around
         // the cluster mass, and the hit must repeat before it confirms.
         boolean shelled = this.countShellBlocks(world, center.getX(), center.getY(), center.getZ(), 8) >= 6;
         if (shelled && this.bumpStreak(pos)) {
            this.confirmedGrownChunks.add(pos);
            this.ungrownChunks.remove(pos);
            this.notifiedChunks.add(pos);
         } else if (!this.confirmedGrownChunks.contains(pos)) {
            if (!shelled) this.confirmStreak.remove(pos);
            this.ungrownChunks.add(pos);
            this.notifiedChunks.add(pos);
         }
      } else if (!this.confirmedGrownChunks.contains(pos)) {
         // Border-straddler rescue (additive only): a geode split across
         // chunk borders leaves weak mass everywhere. Pool with neighbours,
         // or accept HamasDetector corroboration, before giving up.
         if (bestSmallSize * 5 >= reqHits * 2 && this.hasNeighbourSupport(pos, bestSmallSize, reqHits)) {
            this.geodeChunkHits.put(pos, bestSmallSize);
            this.visibleBuddingHits.put(pos, buddingPositions.size());
            boolean shelled = this.countShellBlocks(world, center.getX(), center.getY(), center.getZ(), 8) >= 6;
            if (shelled && this.bumpStreak(pos)) {
               this.confirmedGrownChunks.add(pos);
               this.ungrownChunks.remove(pos);
               this.notifiedChunks.add(pos);
            } else {
               if (!shelled) this.confirmStreak.remove(pos);
               this.ungrownChunks.add(pos);
               this.notifiedChunks.add(pos);
            }
         } else {
            this.confirmStreak.remove(pos);
            this.geodeChunkHits.put(pos, 0);
            this.visibleBuddingHits.put(pos, Math.max(1, buddingPositions.size()));
            this.ungrownChunks.add(pos);
            this.foundPositions.remove(pos);
            this.notifiedChunks.add(pos);
         }
      }
   }

   private void scanChunkLightOnly(World world, WorldChunk chunk, Long2ObjectOpenHashMap<ChunkNibbleArray> lightArrays) {
      if (chunk == null) return;
      ChunkPos pos = chunk.getPos();
      int startX = pos.getStartX();
      int startZ = pos.getStartZ();
      BlockPos.Mutable mutablePos = new BlockPos.Mutable();
      BlockPos.Mutable neighborPos = new BlockPos.Mutable();
      List<BlockPos> candidatePositions = new ArrayList<>();
      Set<Long> brightRegions = new HashSet<>();
      for (int y = MIN_Y; y <= MAX_Y; ++y) {
         for (int dx = 0; dx < 16; ++dx) {
            int x = startX + dx;
            for (int dz = 0; dz < 16; ++dz) {
               int z = startZ + dz;
               mutablePos.set(x, y, z);
               BlockState state = world.getBlockState(mutablePos);
               if (state.isOf(Blocks.TORCH) || state.isOf(Blocks.SOUL_TORCH)) {
                  this.unloadChunk(pos);
                  return;
               }
               int light = this.blockLight(lightArrays, mutablePos);
               if (light >= 6) {
                  brightRegions.add(encodeChunk(x >> 3, z >> 3));
                  continue;
               }
               if (light < 3 || light > 5) continue;
               boolean torchNearby = false;
               for (int[] nbr : NEIGHBORS) {
                  neighborPos.set(x + nbr[0], y + nbr[1], z + nbr[2]);
                  BlockState nState = world.getBlockState(neighborPos);
                  if (!nState.isOf(Blocks.TORCH) && !nState.isOf(Blocks.SOUL_TORCH)) continue;
                  torchNearby = true;
                  break;
               }
               if (torchNearby) {
                  this.unloadChunk(pos);
                  return;
               }
               boolean isPeak = true;
               for (int[] nbr : NEIGHBORS) {
                  neighborPos.set(x + nbr[0], y + nbr[1], z + nbr[2]);
                  int nLight = this.blockLight(lightArrays, neighborPos);
                  if (nLight >= 6) {
                     brightRegions.add(encodeChunk(x >> 3, z >> 3));
                     isPeak = false;
                     break;
                  }
                  if (nLight <= light) continue;
                  isPeak = false;
                  break;
               }
               if (!isPeak) continue;
               candidatePositions.add(new BlockPos(x, y, z));
            }
         }
      }

      List<BlockPos> filtered = new ArrayList<>();
      for (BlockPos bpos : candidatePositions) {
         long key = encodeChunk(bpos.getX() >> 3, bpos.getZ() >> 3);
         if (brightRegions.contains(key)) continue;
         filtered.add(bpos);
      }

      int reqHits = Math.max(6, Math.round(this.threshold.getValue()));
      if (filtered.size() < reqHits) {
         if (!this.confirmedGrownChunks.contains(pos) && !this.ungrownChunks.contains(pos)) {
            this.unloadChunk(pos);
         }
         return;
      }

      List<List<BlockPos>> clusters = new ArrayList<>();
      boolean[] visited = new boolean[filtered.size()];
      for (int i = 0; i < filtered.size(); ++i) {
         if (visited[i]) continue;
         List<BlockPos> cluster = new ArrayList<>();
         ArrayDeque<Integer> queue = new ArrayDeque<>();
         queue.add(i);
         visited[i] = true;
         while (!queue.isEmpty()) {
            int n = queue.poll();
            BlockPos cur = filtered.get(n);
            cluster.add(cur);
            for (int j = 0; j < filtered.size(); ++j) {
               if (visited[j] || squaredDist(cur, filtered.get(j)) > 121.0) continue;
               visited[j] = true;
               queue.add(j);
            }
         }
         if (cluster.size() < reqHits) continue;
         clusters.add(cluster);
      }

      int bestHits = 0;
      double bestCX = 0.0, bestCY = 0.0, bestCZ = 0.0, bestR = 0.0;
      Set<BlockPos> bestCluster = new HashSet<>();
      for (List<BlockPos> list : clusters) {
         int n = list.size();
         if (n < reqHits) continue;
         double sumX = 0.0, sumY = 0.0, sumZ = 0.0;
         for (BlockPos p : list) {
            sumX += p.getX();
            sumY += p.getY();
            sumZ += p.getZ();
         }
         double meanX = sumX / n;
         double meanY = sumY / n;
         double meanZ = sumZ / n;
         double[][] mat = new double[4][4];
         double[] vec = new double[4];
         for (BlockPos p : list) {
            double dx = p.getX() - meanX;
            double dy = p.getY() - meanY;
            double dz = p.getZ() - meanZ;
            double rSq = dx * dx + dy * dy + dz * dz;
            double[] row = new double[]{dx, dy, dz, 1.0};
            for (int r = 0; r < 4; ++r) {
               for (int c = 0; c < 4; ++c) {
                  mat[r][c] += row[r] * row[c];
               }
               vec[r] += row[r] * rSq;
            }
         }
         double[] sol = solve4x4(mat, vec);
         if (sol == null) continue;
         double u = sol[0] / 2.0, v = sol[1] / 2.0, w = sol[2] / 2.0;
         double radSq = sol[3] + u * u + v * v + w * w;
         if (radSq <= 0.0) continue;
         double radius = Math.sqrt(radSq);
         double cX = meanX + u;
         double cY = meanY + v;
         double cZ = meanZ + w;
         if (radius < 3.0 || radius > 7.0) continue;
         double devSum = 0.0;
         double dirX = 0.0, dirY = 0.0, dirZ = 0.0;
         Set<Integer> octants = new HashSet<>();
         int bMinX = Integer.MAX_VALUE, bMaxX = Integer.MIN_VALUE;
         int bMinY = Integer.MAX_VALUE, bMaxY = Integer.MIN_VALUE;
         int bMinZ = Integer.MAX_VALUE, bMaxZ = Integer.MIN_VALUE;
         for (BlockPos p : list) {
            double dx = p.getX() - cX;
            double dy = p.getY() - cY;
            double dz = p.getZ() - cZ;
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (dist < 1.0E-4) dist = 1.0;
            devSum += Math.abs(dist - radius);
            dirX += dx / dist;
            dirY += dy / dist;
            dirZ += dz / dist;
            int oct = (dx >= 0.0 ? 1 : 0) | (dy >= 0.0 ? 1 : 0) << 1 | (dz >= 0.0 ? 1 : 0) << 2;
            octants.add(oct);
            bMinX = Math.min(bMinX, p.getX());
            bMaxX = Math.max(bMaxX, p.getX());
            bMinY = Math.min(bMinY, p.getY());
            bMaxY = Math.max(bMaxY, p.getY());
            bMinZ = Math.min(bMinZ, p.getZ());
            bMaxZ = Math.max(bMaxZ, p.getZ());
         }
         double meanDev = devSum / n;
         double normDir = Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ) / n;
         if (meanDev > 1.35 || octants.size() < 3 || normDir > 0.72) continue;
         mutablePos.set((int) Math.round(cX), (int) Math.round(cY), (int) Math.round(cZ));
         if (this.blockLight(mutablePos) > 3) continue;
         int spanX = bMaxX - bMinX + 1;
         int spanY = bMaxY - bMinY + 1;
         int spanZ = bMaxZ - bMinZ + 1;
         if ((spanX < 3 && spanZ < 3) || spanX + spanZ < 6 || spanY < 2 || n <= bestHits) continue;
         bestHits = n;
         bestCX = cX;
         bestCY = cY;
         bestCZ = cZ;
         bestR = radius;
         bestCluster = new HashSet<>(list);
      }

      if (bestHits >= reqHits) {
         // Same structural gate as the standard path: the fitted sphere must
         // sit inside real geode shell, and the hit must repeat to confirm.
         int shellNeed = (int) Math.ceil(bestR) + 3;
         boolean shelled = this.countShellBlocks(world,
            (int) Math.round(bestCX), (int) Math.round(bestCY), (int) Math.round(bestCZ), shellNeed) >= 4;
         this.geodeChunkHits.put(pos, bestHits);
         this.visibleBuddingHits.put(pos, 0);
         this.foundPositions.put(pos, bestCluster);
         if (shelled && this.bumpStreak(pos)) {
            this.confirmedGrownChunks.add(pos);
            this.ungrownChunks.remove(pos);
            this.notifiedChunks.add(pos);
         } else if (!this.confirmedGrownChunks.contains(pos)) {
            if (!shelled) this.confirmStreak.remove(pos);
            this.ungrownChunks.add(pos);
            this.notifiedChunks.add(pos);
         }
      } else if (!this.confirmedGrownChunks.contains(pos) && !this.ungrownChunks.contains(pos)) {
         this.unloadChunk(pos);
      }
   }

   private static double[] solve4x4(double[][] a, double[] b) {
      int n = 4;
      double[][] aug = new double[4][5];
      for (int i = 0; i < 4; ++i) {
         System.arraycopy(a[i], 0, aug[i], 0, 4);
         aug[i][4] = b[i];
      }
      for (int i = 0; i < n; ++i) {
         int maxRow = i;
         for (int k = i + 1; k < n; ++k) {
            if (Math.abs(aug[k][i]) > Math.abs(aug[maxRow][i])) maxRow = k;
         }
         double[] temp = aug[i];
         aug[i] = aug[maxRow];
         aug[maxRow] = temp;
         if (Math.abs(aug[i][i]) < 1.0E-9) return null;
         for (int k = i + 1; k < n; ++k) {
            double factor = aug[k][i] / aug[i][i];
            for (int j = i; j <= n; ++j) {
               aug[k][j] -= factor * aug[i][j];
            }
         }
      }
      double[] x = new double[n];
      for (int i = n - 1; i >= 0; --i) {
         double sum = 0.0;
         for (int j = i + 1; j < n; ++j) {
            sum += aug[i][j] * x[j];
         }
         x[i] = (aug[i][n] - sum) / aug[i][i];
      }
      return x;
   }

   private static double squaredDist(BlockPos a, BlockPos b) {
      double dx = a.getX() - b.getX();
      double dy = a.getY() - b.getY();
      double dz = a.getZ() - b.getZ();
      return dx * dx + dy * dy + dz * dz;
   }

   private int walkForward(World world, Long2ObjectOpenHashMap<ChunkNibbleArray> lightArrays, int x, int y, int z) {
      BlockPos.Mutable m = new BlockPos.Mutable();
      int nextZ = z + 1;
      while (true) {
         m.set(x, y, nextZ);
         BlockState s = world.getBlockState(m);
         if (!s.isAir() && !s.isOf(Blocks.AMETHYST_CLUSTER)) {
            return nextZ;
         }
         if (this.blockLight(lightArrays, m) != 4) {
            return nextZ - 1;
         }
         ++nextZ;
      }
   }

   private BlockPos findGeodeCenter(World world, WorldChunk chunk) {
      ChunkPos pos = chunk.getPos();
      int startX = pos.getStartX();
      int startZ = pos.getStartZ();
      BlockPos.Mutable m = new BlockPos.Mutable();
      int sumX = 0, sumY = 0, sumZ = 0, count = 0;
      for (int y = MIN_Y; y <= MAX_Y; ++y) {
         for (int x = startX; x < startX + 16; ++x) {
            for (int z = startZ; z < startZ + 16; ++z) {
               m.set(x, y, z);
               BlockState s = world.getBlockState(m);
               if (!s.isOf(Blocks.SMOOTH_BASALT) && !s.isOf(Blocks.BUDDING_AMETHYST)
                  && !s.isOf(Blocks.AMETHYST_BLOCK) && !s.isOf(Blocks.CALCITE)) continue;
               sumX += x;
               sumY += y;
               sumZ += z;
               ++count;
            }
         }
      }
      if (count < 5) return null;
      return new BlockPos(sumX / count, sumY / count, sumZ / count);
   }

   private static long encodeChunk(int cx, int cz) {
      return (long) cx << 32 | (long) cz & 0xFFFFFFFFL;
   }

   private static void drawBoxFaces(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
   }

   public static class SusRegion {
      public final int minChunkX, minChunkZ, maxChunkX, maxChunkZ;
      public final int geodeCount;
      public final int radiusUsed;
      /** Evidence strength: total amethyst hits + visible budding blocks behind this region. */
      public final int score;

      public SusRegion(int minChunkX, int minChunkZ, int maxChunkX, int maxChunkZ, int geodeCount, int radiusUsed, int score) {
         this.minChunkX = minChunkX;
         this.minChunkZ = minChunkZ;
         this.maxChunkX = maxChunkX;
         this.maxChunkZ = maxChunkZ;
         this.geodeCount = geodeCount;
         this.radiusUsed = radiusUsed;
         this.score = score;
      }

      public double minBlockX() {
         return this.minChunkX * 16.0;
      }

      public double maxBlockX() {
         return (this.maxChunkX + 1) * 16.0;
      }

      public double minBlockZ() {
         return this.minChunkZ * 16.0;
      }

      public double maxBlockZ() {
         return (this.maxChunkZ + 1) * 16.0;
      }
   }

   private static class GeodeStructure {
      final int minCx, maxCx, minCz, maxCz;
      final int centerCx, centerCz;
      final List<ChunkPos> chunks;
      final int totalHits, maxHits, totalVisibleBudding;
      final boolean isGrown;

      GeodeStructure(int minCx, int maxCx, int minCz, int maxCz, List<ChunkPos> chunks,
            int totalHits, int maxHits, int totalVisibleBudding, boolean isGrown) {
         this.minCx = minCx;
         this.maxCx = maxCx;
         this.minCz = minCz;
         this.maxCz = maxCz;
         this.centerCx = (int) Math.round((minCx + maxCx) / 2.0);
         this.centerCz = (int) Math.round((minCz + maxCz) / 2.0);
         this.chunks = chunks;
         this.totalHits = totalHits;
         this.maxHits = maxHits;
         this.totalVisibleBudding = totalVisibleBudding;
         this.isGrown = isGrown;
      }
   }
}
