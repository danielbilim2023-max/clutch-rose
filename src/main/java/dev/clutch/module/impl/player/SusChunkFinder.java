package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;
import java.awt.Color;
import dev.clutch.module.impl.render.Optimization;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.Box;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@ModuleAnnotation(
   name = "Sus Chunk Finder",
   category = Category.PLAYER,
   desc = "Finds probable base locations using plant/amethyst growth and rotated deepslate"
)
@Environment(EnvType.CLIENT)
public class SusChunkFinder extends Module {

   public final SliderSetting simulationDistance = new SliderSetting(this, "Simulation Distance", 4.0F, 2.0F, 16.0F, 1.0F);
   public final SliderSetting sensitivity = new SliderSetting(this, "Sensitivity", 3.0F, 1.0F, 20.0F, 1.0F);
   public final SliderSetting reverifyInterval = new SliderSetting(this, "Reverify Interval", 30.0F, 0.0F, 300.0F, 5.0F);
   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 80.0F, 10.0F, 255.0F, 1.0F);
   public final SliderSetting renderY = new SliderSetting(this, "Render Y", 63.0F, -64.0F, 320.0F, 1.0F);
   public final BooleanSetting strictFilter = new BooleanSetting(this, "Strict Filter", true);
   public final Tf chunkColor = new Tf(this, "Chunk Color", new Color(255, 0, 0).getRGB());

   public final BooleanSetting kelp = new BooleanSetting(this, "Kelp", true);
   public final BooleanSetting caveVines = new BooleanSetting(this, "Cave Vines", true);
   public final BooleanSetting vines = new BooleanSetting(this, "Vines", true);
   public final BooleanSetting amethyst = new BooleanSetting(this, "Amethyst", true);
   public final BooleanSetting bamboo = new BooleanSetting(this, "Bamboo", true);
   public final BooleanSetting beeNest = new BooleanSetting(this, "Bee Nest", true);
   public final BooleanSetting rotatedDeepslate = new BooleanSetting(this, "Rotated Deepslate", true);

   public final ConcurrentHashMap<ChunkPos, Integer> chunkHeatmap = new ConcurrentHashMap<>();
   public final ConcurrentHashMap<ChunkPos, Integer> trackedChunks = new ConcurrentHashMap<>();
   public final Set<ChunkPos> loadedChunkPositions = ConcurrentHashMap.newKeySet();
   public final Set<ChunkPos> scannedChunkPositions = ConcurrentHashMap.newKeySet();
   public final Set<BlockPos> suspiciousDeepslateBlocks = ConcurrentHashMap.newKeySet();
   public final ConcurrentHashMap<ChunkPos, Set<BlockPos>> chunkDeepslateMap = new ConcurrentHashMap<>();
   public final ConcurrentHashMap<ChunkPos, Integer> chunkGrowthCounts = new ConcurrentHashMap<>();
   public final ConcurrentHashMap<ChunkPos, Boolean> chunkHasFullyGrown = new ConcurrentHashMap<>();

   private ExecutorService executor;
   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);
   private int tickCounter = 0;
   private long lastSweepMs = 0L;
   private final ConcurrentHashMap<ChunkPos, Long> lastVerified = new ConcurrentHashMap<>();
   private static SusChunkFinder instance;
   private final List<ChunkPos> flaggedChunks = new CopyOnWriteArrayList<>();

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "sus_chunk_quads",
            RenderSetup.builder(BOX_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return boxLayerCache;
   }

   private static RenderPipeline boxPipelineCache;
   private static RenderPipeline BOX_PIPELINE() {
      if (boxPipelineCache == null) {
         boxPipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "sus_chunk_quads"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return boxPipelineCache;
   }

   public static class ScanResult {
      public final int growthCount;
      public final boolean hasNaturalGrowing;
      public final Set<BlockPos> deepslatePositions;

      public ScanResult(int growthCount, boolean hasNaturalGrowing, Set<BlockPos> deepslatePositions) {
         this.growthCount = growthCount;
         this.hasNaturalGrowing = hasNaturalGrowing;
         this.deepslatePositions = deepslatePositions;
      }
   }

   public SusChunkFinder() {
      super();
      instance = this;
   }

   public static SusChunkFinder getInstance() {
      return instance;
   }

   public boolean isFlagged(int cx, int cz) {
      int heat = this.chunkHeatmap.getOrDefault(new ChunkPos(cx, cz), 0);
      return heat >= Math.round(this.sensitivity.getValue());
   }

   @Override
   protected void onEnable() {
      this.executor = Executors.newSingleThreadExecutor();
      this.clearData();
      this.scanLoadedChunks();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      if (this.executor != null && !this.executor.isShutdown()) {
         this.executor.shutdownNow();
      }
      this.clearData();
   }

   private void clearData() {
      this.chunkHeatmap.clear();
      this.trackedChunks.clear();
      this.flaggedChunks.clear();
      this.loadedChunkPositions.clear();
      this.scannedChunkPositions.clear();
      this.suspiciousDeepslateBlocks.clear();
      this.chunkDeepslateMap.clear();
      this.chunkGrowthCounts.clear();
      this.chunkHasFullyGrown.clear();
      this.lastVerified.clear();
      this.lastSweepMs = 0L;
   }

   public void scanLoadedChunks() {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      ChunkPos playerPos = EventItemUse.player.getChunkPos();
      int viewDist = EventItemUse.options.getViewDistance().getValue();
      int simDist = Math.round(this.simulationDistance.getValue());
      int radius = Math.max(viewDist, simDist) + 2;

      for (int dx = -radius; dx <= radius; dx++) {
         for (int dz = -radius; dz <= radius; dz++) {
            int cx = playerPos.x + dx;
            int cz = playerPos.z + dz;
            ChunkPos pos = new ChunkPos(cx, cz);
            if (this.scannedChunkPositions.contains(pos)) continue;

            if (EventItemUse.world.getChunkManager().isChunkLoaded(cx, cz)) {
               WorldChunk chunk = EventItemUse.world.getChunk(cx, cz);
               if (chunk != null && !chunk.isEmpty()) {
                  this.scannedChunkPositions.add(pos);
                  this.processChunkAsync(chunk);
               }
            }
         }
      }
   }

   public void reverifySweep() {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      ChunkPos playerPos = EventItemUse.player.getChunkPos();
      int viewDist = EventItemUse.options.getViewDistance().getValue();
      int simDist = Math.round(this.simulationDistance.getValue());
      int radius = Math.max(viewDist, simDist) + 2;

      List<ChunkPos> candidates = new ArrayList<>();
      for (ChunkPos pos : this.scannedChunkPositions) {
         if (Math.max(Math.abs(pos.x - playerPos.x), Math.abs(pos.z - playerPos.z)) > radius) continue;
         if (!EventItemUse.world.getChunkManager().isChunkLoaded(pos.x, pos.z)) continue;
         candidates.add(pos);
      }
      candidates.sort((a, b) -> Long.compare(
         this.lastVerified.getOrDefault(a, 0L),
         this.lastVerified.getOrDefault(b, 0L)));
      int budget = Math.min(16, candidates.size());
      for (int i = 0; i < budget; i++) {
         ChunkPos pos = candidates.get(i);
         WorldChunk chunk = EventItemUse.world.getChunk(pos.x, pos.z);
         if (chunk != null && !chunk.isEmpty()) {
            this.processChunkAsync(chunk);
         }
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null) return;
      if (++this.tickCounter % 10 == 0) {
         this.scanLoadedChunks();
         this.refreshFlagged();
         int intervalSec = Math.round(this.reverifyInterval.getValue());
         if (intervalSec > 0) {
            long now = System.currentTimeMillis();
            if (now - this.lastSweepMs >= (long) intervalSec * 1000L) {
               this.lastSweepMs = now;
               this.reverifySweep();
            }
         }
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (event.getChunk() != null && !event.getChunk().isEmpty()) {
         this.scannedChunkPositions.add(new ChunkPos(event.getChunkX(), event.getChunkZ()));
         this.processChunkAsync(event.getChunk());
      }
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      ChunkPos pos = event.getPos();
      if (pos != null) {
         this.scannedChunkPositions.remove(pos);
         this.loadedChunkPositions.remove(pos);
         this.lastVerified.remove(pos);
         this.flaggedChunks.remove(pos);
         int simDist = Math.round(this.simulationDistance.getValue());
         int previousGrowth = this.chunkGrowthCounts.getOrDefault(pos, 0);
         boolean previousGrown = Boolean.TRUE.equals(this.chunkHasFullyGrown.get(pos));
         this.chunkGrowthCounts.remove(pos);
         this.chunkHasFullyGrown.remove(pos);
         if (previousGrowth > 0) {
            for (int dx = -simDist; dx <= simDist; dx++) {
               for (int dz = -simDist; dz <= simDist; dz++) {
                  ChunkPos neighbor = new ChunkPos(pos.x + dx, pos.z + dz);
                  this.chunkHeatmap.compute(neighbor, (key, val) -> decrementValue(previousGrowth, key, val));
               }
            }
         }
         if (previousGrown) {
            for (int dx = -simDist; dx <= simDist; dx++) {
               for (int dz = -simDist; dz <= simDist; dz++) {
                  this.removeTrackedChunk(new ChunkPos(pos.x + dx, pos.z + dz));
               }
            }
         }
         Set<BlockPos> removedDeepslate = this.chunkDeepslateMap.remove(pos);
         if (removedDeepslate != null && !removedDeepslate.isEmpty()) {
            this.suspiciousDeepslateBlocks.removeAll(removedDeepslate);
         }
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (EventItemUse.world == null || event.getPos() == null) return;
      if (!isTrackedState(event.getOldState()) && !isTrackedState(event.getNewState())) return;
      BlockPos pos = event.getPos();
      int cx = pos.getX() >> 4;
      int cz = pos.getZ() >> 4;
      if (!EventItemUse.world.getChunkManager().isChunkLoaded(cx, cz)) return;
      WorldChunk chunk = EventItemUse.world.getChunk(cx, cz);
      if (chunk != null && !chunk.isEmpty()) {
         this.scannedChunkPositions.add(chunk.getPos());
         this.processChunkAsync(chunk);
      }
   }

   public static boolean isTrackedState(BlockState state) {
      if (state == null || state.isAir()) return false;
      if (state.isOf(Blocks.KELP) || state.isOf(Blocks.CAVE_VINES) || state.isOf(Blocks.VINE)) return true;
      if (state.isOf(Blocks.AMETHYST_CLUSTER) || state.isOf(Blocks.SMALL_AMETHYST_BUD)
         || state.isOf(Blocks.MEDIUM_AMETHYST_BUD) || state.isOf(Blocks.LARGE_AMETHYST_BUD)) return true;
      if (state.isOf(Blocks.BAMBOO) || state.isOf(Blocks.BEE_NEST)) return true;
      if (state.isOf(Blocks.DEEPSLATE)) return true;
      return false;
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      this.clearData();
   }

   public void processChunkAsync(WorldChunk chunk) {
      if (this.executor != null && !this.executor.isShutdown() && chunk != null && !chunk.isEmpty()) {
         this.executor.submit(() -> this.analyzeChunk(chunk));
      }
   }

   public void analyzeChunk(WorldChunk chunk) {
      if (!this.isEnabled() || EventItemUse.world == null || chunk.isEmpty()) return;
      ChunkPos chunkPos = chunk.getPos();
      this.loadedChunkPositions.add(chunkPos);
      this.updateChunkData(chunkPos, chunk);
      this.lastVerified.put(chunkPos, System.currentTimeMillis());
   }

   public void updateChunkData(ChunkPos chunkPos, WorldChunk chunk) {
      int simDist = Math.round(this.simulationDistance.getValue());
      int previousGrowth = this.chunkGrowthCounts.getOrDefault(chunkPos, 0);
      boolean previousFullyGrown = Boolean.TRUE.equals(this.chunkHasFullyGrown.get(chunkPos));
      Set<BlockPos> previousDeepslate = this.chunkDeepslateMap.remove(chunkPos);

      if (previousGrowth > 0) {
         for (int dx = -simDist; dx <= simDist; dx++) {
            for (int dz = -simDist; dz <= simDist; dz++) {
               ChunkPos neighbor = new ChunkPos(chunkPos.x + dx, chunkPos.z + dz);
               this.chunkHeatmap.compute(neighbor, (key, val) -> decrementValue(previousGrowth, key, val));
            }
         }
      }

      if (previousFullyGrown) {
         for (int dx = -simDist; dx <= simDist; dx++) {
            for (int dz = -simDist; dz <= simDist; dz++) {
               this.removeTrackedChunk(new ChunkPos(chunkPos.x + dx, chunkPos.z + dz));
            }
         }
      }

      if (previousDeepslate != null && !previousDeepslate.isEmpty()) {
         this.suspiciousDeepslateBlocks.removeAll(previousDeepslate);
      }

      ScanResult result = this.scanChunkBlocks(chunkPos, chunk);
      this.chunkGrowthCounts.put(chunkPos, result.growthCount);
      this.chunkHasFullyGrown.put(chunkPos, result.hasNaturalGrowing);

      if (result.hasNaturalGrowing) {
         for (int dx = -simDist; dx <= simDist; dx++) {
            for (int dz = -simDist; dz <= simDist; dz++) {
               this.addTrackedChunk(new ChunkPos(chunkPos.x + dx, chunkPos.z + dz));
            }
         }
      }

      if (result.growthCount > 0) {
         for (int dx = -simDist; dx <= simDist; dx++) {
            for (int dz = -simDist; dz <= simDist; dz++) {
               ChunkPos neighbor = new ChunkPos(chunkPos.x + dx, chunkPos.z + dz);
               this.chunkHeatmap.merge(neighbor, result.growthCount, Integer::sum);
            }
         }
      }

      if (!result.deepslatePositions.isEmpty()) {
         this.chunkDeepslateMap.put(chunkPos, result.deepslatePositions);
         this.suspiciousDeepslateBlocks.addAll(result.deepslatePositions);
      }
   }

   // Snapshot rebuilt on the client thread so render never observes the scanner's
   // intermediate remove-then-re-add state (that was causing the flicker).
   public void refreshFlagged() {
      var world = EventItemUse.world;
      if (world == null) {
         this.flaggedChunks.clear();
         return;
      }
      int minSensitivity = Math.round(this.sensitivity.getValue());
      List<ChunkPos> out = new ArrayList<>();
      for (Entry<ChunkPos, Integer> entry : this.chunkHeatmap.entrySet()) {
         ChunkPos pos = entry.getKey();
         int count = entry.getValue();

         if (count >= minSensitivity && !this.isChunkTracked(pos) && world.getChunkManager().isChunkLoaded(pos.x, pos.z)) {
            int neighborCount = 0;

            for (int dx = -1; dx <= 1; dx++) {
               for (int dz = -1; dz <= 1; dz++) {
                  if (dx != 0 || dz != 0) {
                     if (this.loadedChunkPositions.contains(new ChunkPos(pos.x + dx, pos.z + dz))) {
                        neighborCount++;
                     }
                  }
               }
            }

            if (neighborCount >= 3) {
               out.add(pos);
            }
         }
      }
      this.flaggedChunks.clear();
      this.flaggedChunks.addAll(out);
   }

   public void addTrackedChunk(ChunkPos pos) {
      this.trackedChunks.merge(pos, 1, Integer::sum);
   }

   public void removeTrackedChunk(ChunkPos pos) {
      this.trackedChunks.compute(pos, (k, v) -> decrementTracked(k, v));
   }

   public boolean isChunkTracked(ChunkPos pos) {
      return this.trackedChunks.containsKey(pos);
   }

   public ScanResult scanChunkBlocks(ChunkPos chunkPos, WorldChunk chunk) {
      ClientWorld world = EventItemUse.world;
      if (world == null) return new ScanResult(0, false, ConcurrentHashMap.newKeySet());
      ChunkSection[] sections = chunk.getSectionArray();
      int bottomY = chunk.getBottomSectionCoord();
      int startX = chunkPos.getStartX();
      int startZ = chunkPos.getStartZ();

      int kelpGrown = 0, kelpNotGrown = 0;
      int caveVinesGrown = 0, caveVinesNotGrown = 0;
      int vinesGrown = 0, vinesNotGrown = 0;
      int amethystGrown = 0, amethystNotGrown = 0;
      int bambooGrown = 0, bambooNotGrown = 0;
      int beeNestGrown = 0, beeNestNotGrown = 0;

      boolean checkDonutFolia = this.amethyst.getValue() && this.isDonutFolia();
      boolean foundBuds = false;
      boolean foundClusters = false;
      KeySetView<BlockPos, Boolean> deepslatePosSet = ConcurrentHashMap.newKeySet();

      for (int secIndex = 0; secIndex < sections.length; secIndex++) {
         ChunkSection section = sections[secIndex];
         if (section != null && !section.isEmpty()) {
            int sectionMinY = (bottomY + secIndex) << 4;

            if (checkDonutFolia) {
               if (!foundBuds && section.hasAny(SusChunkFinder::isAmethystBud)) {
                  foundBuds = true;
               }
               if (!foundClusters && section.hasAny(SusChunkFinder::isAmethystCluster)) {
                  foundClusters = true;
               }
            }

            for (int x = 0; x < 16; x++) {
               for (int y = 0; y < 16; y++) {
                  for (int z = 0; z < 16; z++) {
                     BlockState state = section.getBlockState(x, y, z);
                     if (state.isAir()) continue;

                     int blockX = startX + x;
                     int blockY = sectionMinY + y;
                     int blockZ = startZ + z;

                     if (this.kelp.getValue() && state.isOf(Blocks.KELP) && state.contains(Properties.AGE_25)) {
                        int age = state.get(Properties.AGE_25);
                        BlockPos above = new BlockPos(blockX, blockY + 1, blockZ);
                        boolean waterAbove = world.getBlockState(above).isOf(Blocks.WATER);
                        if (age != 25 && waterAbove) {
                           kelpGrown++;
                        } else {
                           kelpNotGrown++;
                        }
                     }

                     if (this.caveVines.getValue() && state.isOf(Blocks.CAVE_VINES) && state.contains(Properties.AGE_25)) {
                        int age = state.get(Properties.AGE_25);
                        BlockPos below = new BlockPos(blockX, blockY - 1, blockZ);
                        boolean airBelow = world.getBlockState(below).isAir();
                        if (age != 25 && airBelow) {
                           caveVinesGrown++;
                        } else {
                           caveVinesNotGrown++;
                        }
                     }

                     if (this.vines.getValue() && state.isOf(Blocks.VINE)) {
                        BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                        BlockState stateBelow = world.getBlockState(pos.down());
                        if (!stateBelow.isOf(Blocks.VINE)) {
                           if (!stateBelow.isAir()) {
                              vinesNotGrown++;
                           } else if (state.contains(Properties.NORTH) && state.contains(Properties.EAST) && state.contains(Properties.SOUTH) && state.contains(Properties.WEST) && (state.get(Properties.NORTH) || state.get(Properties.EAST) || state.get(Properties.SOUTH) || state.get(Properties.WEST))) {
                              vinesGrown++;
                           } else {
                              vinesNotGrown++;
                           }
                        }
                     }

                     if (this.amethyst.getValue() && !checkDonutFolia) {
                        if (state.isOf(Blocks.AMETHYST_CLUSTER)) {
                           amethystNotGrown++;
                        } else if ((state.isOf(Blocks.SMALL_AMETHYST_BUD) || state.isOf(Blocks.MEDIUM_AMETHYST_BUD) || state.isOf(Blocks.LARGE_AMETHYST_BUD))
                           && state.contains(Properties.FACING)) {
                           Direction facing = state.get(Properties.FACING);
                           BlockPos parentPos = (new BlockPos(blockX, blockY, blockZ)).offset(facing.getOpposite());
                           if (world.getBlockState(parentPos).isOf(Blocks.BUDDING_AMETHYST)) {
                              amethystGrown++;
                           } else {
                              amethystNotGrown++;
                           }
                        }
                     }

                     if (this.bamboo.getValue() && state.isOf(Blocks.BAMBOO) && state.contains(Properties.STAGE)) {
                        BlockPos above = new BlockPos(blockX, blockY + 1, blockZ);
                        BlockState stateAbove = world.getBlockState(above);
                        if (!stateAbove.isOf(Blocks.BAMBOO)) {
                           if (state.get(Properties.STAGE) == 1) {
                              bambooNotGrown++;
                           } else if (stateAbove.isAir()) {
                              bambooGrown++;
                           }
                        }
                     }

                     if (this.beeNest.getValue() && state.isOf(Blocks.BEE_NEST) && state.contains(Properties.HONEY_LEVEL)) {
                        if (state.get(Properties.HONEY_LEVEL) == 5) {
                           beeNestNotGrown++;
                        } else {
                           beeNestGrown++;
                        }
                     }

                     if (this.rotatedDeepslate.getValue()
                        && state.isOf(Blocks.DEEPSLATE)
                        && state.contains(Properties.AXIS)
                        && state.get(Properties.AXIS) != Axis.Y
                        && blockY >= 0
                        && blockY <= 60) {

                        BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                        boolean fullySurrounded = true;

                        for (Direction dir : Direction.values()) {
                           if (world.getBlockState(pos.offset(dir)).isAir()) {
                              fullySurrounded = false;
                              break;
                           }
                        }

                        if (fullySurrounded) {
                           deepslatePosSet.add(pos);
                        }
                     }
                  }
               }
            }
         }
      }

      if (checkDonutFolia) {
         if (foundBuds) {
            amethystGrown++;
         } else if (foundClusters) {
            amethystNotGrown++;
         }
      }

      int totalGrown = (this.kelp.getValue() ? kelpGrown : 0)
         + (this.caveVines.getValue() ? caveVinesGrown : 0)
         + (this.vines.getValue() ? vinesGrown : 0)
         + (this.amethyst.getValue() ? amethystGrown : 0)
         + (this.bamboo.getValue() ? bambooGrown : 0)
         + (this.beeNest.getValue() ? beeNestGrown : 0);

      int totalNotGrown = (this.kelp.getValue() ? kelpNotGrown : 0)
         + (this.caveVines.getValue() ? caveVinesNotGrown : 0)
         + (this.vines.getValue() ? vinesNotGrown : 0)
         + (this.amethyst.getValue() ? amethystNotGrown : 0)
         + (this.bamboo.getValue() ? bambooNotGrown : 0)
         + (this.beeNest.getValue() ? beeNestNotGrown : 0);

      // growthCount feeds the heatmap (mature/suspicious blocks); hasNaturalGrowing marks
      // chunks that are still actively growing so they stay excluded from flagging.
      boolean hasGrown = totalGrown > 0;
      return new ScanResult(totalNotGrown, hasGrown, deepslatePosSet);
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (this.flaggedChunks.isEmpty() && this.suspiciousDeepslateBlocks.isEmpty()) return;

      int alphaVal = Math.round(this.alpha.getValue());

      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();

      float ry = (float) (this.renderY.getValue() - cameraPos.y);
      float baseY = ry;
      float topYBase = ry + 0.15F;
      float ryWorld = this.renderY.getValue();
      Frustum frustum = Optimization.optFrustum ? Optimization.buildFrustum() : null;

      // One filled shape per sus chunk, no outline.
      VertexConsumer quadConsumer = immediate.getBuffer(BOX_LAYER());
      int packed = this.chunkColor.getValue();
      int cr = packed >> 16 & 255;
      int cg = packed >> 8 & 255;
      int cb = packed & 255;

      for (ChunkPos pos : this.flaggedChunks) {
         if (frustum != null && !frustum.isVisible(new Box(pos.getStartX(), ryWorld, pos.getStartZ(), pos.getStartX() + 16, ryWorld + 0.15D, pos.getStartZ() + 16))) continue;
         float x0 = (float) ((double) pos.getStartX() - cameraPos.x);
         float z0 = (float) ((double) pos.getStartZ() - cameraPos.z);
         float x1 = x0 + 16.0F;
         float z1 = z0 + 16.0F;
         drawBoxFaces(quadConsumer, matrix, x0, baseY, z0, x1, topYBase, z1, cr, cg, cb, alphaVal);
      }

      if (!this.suspiciousDeepslateBlocks.isEmpty()) {
         this.suspiciousDeepslateBlocks.removeIf(this::isChunkNotLoaded);
         for (BlockPos pos : this.suspiciousDeepslateBlocks) {
            if (frustum != null && !frustum.isVisible(new Box(pos))) continue;
            float x0 = (float) ((double) pos.getX() - cameraPos.x);
            float y0 = (float) ((double) pos.getY() - cameraPos.y);
            float z0 = (float) ((double) pos.getZ() - cameraPos.z);
            drawBoxFaces(quadConsumer, matrix, x0, y0, z0, x0 + 1.0F, y0 + 1.0F, z0 + 1.0F, cr, cg, cb, alphaVal);
         }
      }

      immediate.draw();
   }

   private static void drawBoxFaces(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      // Bottom
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);

      // Top
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);

      // North
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);

      // South
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);

      // West
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      // East
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
   }


   public boolean isDonutFolia() {
      if (EventItemUse.getNetworkHandler() != null) {
         String brand = EventItemUse.getNetworkHandler().getBrand();
         if (brand != null && brand.toLowerCase().contains("donut")) return true;
      }
      if (EventItemUse.getCurrentServerEntry() != null) {
         String address = EventItemUse.getCurrentServerEntry().address;
         if (address != null && address.toLowerCase().contains("donut")) return true;
      }
      return false;
   }

   public boolean isChunkNotLoaded(BlockPos pos) {
      if (EventItemUse.world == null) return true;
      return !EventItemUse.world.getChunkManager().isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4);
   }

   public static boolean isAmethystCluster(BlockState state) {
      return state.getBlock() == Blocks.AMETHYST_CLUSTER;
   }

   public static boolean isAmethystBud(BlockState state) {
      return state.getBlock() == Blocks.SMALL_AMETHYST_BUD || state.getBlock() == Blocks.MEDIUM_AMETHYST_BUD || state.getBlock() == Blocks.LARGE_AMETHYST_BUD;
   }

   public static Integer decrementTracked(ChunkPos key, Integer value) {
      if (value == null) return null;
      int newVal = value - 1;
      return newVal <= 0 ? null : newVal;
   }

   public static Integer decrementValue(int amount, ChunkPos key, Integer value) {
      int newVal = (value == null ? 0 : value) - amount;
      return newVal <= 0 ? null : newVal;
   }
}
