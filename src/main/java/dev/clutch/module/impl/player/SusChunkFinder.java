package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventWorldChange;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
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

import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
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
   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 80.0F, 10.0F, 255.0F, 1.0F);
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
   public final Set<BlockPos> suspiciousDeepslateBlocks = ConcurrentHashMap.newKeySet();
   public final ConcurrentHashMap<ChunkPos, Set<BlockPos>> chunkDeepslateMap = new ConcurrentHashMap<>();
   public final ConcurrentHashMap<ChunkPos, Integer> chunkGrowthCounts = new ConcurrentHashMap<>();
   public final ConcurrentHashMap<ChunkPos, Boolean> chunkHasFullyGrown = new ConcurrentHashMap<>();
   private ExecutorService executor;

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "sus_chunk_quads",
            RenderSetup.builder(BOX_PIPELINE()).expectedBufferSize(16384).build()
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

   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache = RenderLayer.of(
            "sus_chunk_lines",
            RenderSetup.builder(LINE_PIPELINE()).expectedBufferSize(16384).build()
         );
      }
      return lineLayerCache;
   }

   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "sus_chunk_lines"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return linePipelineCache;
   }

   public static class ScanResult {
      public final int growthCount;
      public final boolean hasGrown;
      public final Set<BlockPos> deepslatePositions;

      public ScanResult(int growthCount, boolean hasGrown, Set<BlockPos> deepslatePositions) {
         this.growthCount = growthCount;
         this.hasGrown = hasGrown;
         this.deepslatePositions = deepslatePositions;
      }
   }

   public SusChunkFinder() {
      super();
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
      this.loadedChunkPositions.clear();
      this.suspiciousDeepslateBlocks.clear();
      this.chunkDeepslateMap.clear();
      this.chunkGrowthCounts.clear();
      this.chunkHasFullyGrown.clear();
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
            if (EventItemUse.world.getChunkManager().isChunkLoaded(cx, cz)) {
               WorldChunk chunk = EventItemUse.world.getChunk(cx, cz);
               if (chunk != null) {
                  this.processChunkAsync(chunk);
               }
            }
         }
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (event.getChunk() != null) {
         this.processChunkAsync(event.getChunk());
      }
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      ChunkPos pos = event.getPos();
      if (pos != null) {
         this.loadedChunkPositions.remove(pos);
         Set<BlockPos> removedDeepslate = this.chunkDeepslateMap.remove(pos);
         if (removedDeepslate != null && !removedDeepslate.isEmpty()) {
            this.suspiciousDeepslateBlocks.removeAll(removedDeepslate);
         }
      }
   }

   @EventTarget
   public void onWorldChange(EventWorldChange event) {
      this.clearData();
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      this.clearData();
   }

   public void processChunkAsync(WorldChunk chunk) {
      if (this.executor != null && !this.executor.isShutdown() && chunk != null) {
         this.executor.submit(() -> this.analyzeChunk(chunk));
      }
   }

   public void analyzeChunk(WorldChunk chunk) {
      if (!this.isEnabled() || EventItemUse.world == null) return;
      ChunkPos chunkPos = chunk.getPos();
      this.loadedChunkPositions.add(chunkPos);
      this.updateChunkData(chunkPos, chunk);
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
      this.chunkHasFullyGrown.put(chunkPos, result.hasGrown);

      if (result.hasGrown) {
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
                     int blockX = startX + x;
                     int blockY = sectionMinY + y;
                     int blockZ = startZ + z;

                     if (this.kelp.getValue() && state.isOf(Blocks.KELP) && state.contains(Properties.AGE_25)) {
                        int age = state.get(Properties.AGE_25);
                        BlockPos above = new BlockPos(blockX, blockY + 1, blockZ);
                        boolean waterAbove = EventItemUse.world != null && EventItemUse.world.getBlockState(above).isOf(Blocks.WATER);
                        if (age != 25 && waterAbove) {
                           kelpGrown++;
                        } else {
                           kelpNotGrown++;
                        }
                     }

                     if (this.caveVines.getValue() && state.isOf(Blocks.CAVE_VINES) && state.contains(Properties.AGE_25)) {
                        int age = state.get(Properties.AGE_25);
                        BlockPos below = new BlockPos(blockX, blockY - 1, blockZ);
                        boolean airBelow = EventItemUse.world != null && EventItemUse.world.getBlockState(below).isAir();
                        if (age != 25 && airBelow) {
                           caveVinesGrown++;
                        } else {
                           caveVinesNotGrown++;
                        }
                     }

                     if (this.vines.getValue() && state.isOf(Blocks.VINE)) {
                        BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                        BlockState stateBelow = EventItemUse.world != null ? EventItemUse.world.getBlockState(pos.down()) : Blocks.AIR.getDefaultState();
                        if (!stateBelow.isOf(Blocks.VINE)) {
                           if (!stateBelow.isAir()) {
                              vinesNotGrown++;
                           } else if (state.get(Properties.NORTH) || state.get(Properties.EAST) || state.get(Properties.SOUTH) || state.get(Properties.WEST)) {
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
                           if (EventItemUse.world != null && EventItemUse.world.getBlockState(parentPos).isOf(Blocks.BUDDING_AMETHYST)) {
                              amethystGrown++;
                           } else {
                              amethystNotGrown++;
                           }
                        }
                     }

                     if (this.bamboo.getValue() && state.isOf(Blocks.BAMBOO) && state.contains(Properties.STAGE)) {
                        BlockPos above = new BlockPos(blockX, blockY + 1, blockZ);
                        BlockState stateAbove = EventItemUse.world != null ? EventItemUse.world.getBlockState(above) : Blocks.AIR.getDefaultState();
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

                        if (EventItemUse.world != null) {
                           for (Direction dir : Direction.values()) {
                              if (EventItemUse.world.getBlockState(pos.offset(dir)).isAir()) {
                                 fullySurrounded = false;
                                 break;
                              }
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

      boolean hasGrown = totalGrown > 0;
      return new ScanResult(totalNotGrown, hasGrown, deepslatePosSet);
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;

      int alphaVal = Math.round(this.alpha.getValue());
      int minSensitivity = Math.round(this.sensitivity.getValue());

      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();

      VertexConsumer quadConsumer = immediate.getBuffer(BOX_LAYER());
      VertexConsumer lineConsumer = immediate.getBuffer(LINE_LAYER());

      if (!this.chunkHeatmap.isEmpty()) {
         for (Entry<ChunkPos, Integer> entry : this.chunkHeatmap.entrySet()) {
            ChunkPos pos = entry.getKey();
            int count = entry.getValue();

            if (count >= minSensitivity && !this.isChunkTracked(pos) && EventItemUse.world.getChunkManager().isChunkLoaded(pos.x, pos.z)) {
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
                  float x0 = (float) ((double) pos.getStartX() - cameraPos.x);
                  float z0 = (float) ((double) pos.getStartZ() - cameraPos.z);
                  float x1 = x0 + 16.0F;
                  float z1 = z0 + 16.0F;
                  float y0 = (float) (63.0 - cameraPos.y);
                  float y1 = (float) (63.1 - cameraPos.y);

                  int fillAlpha = Math.max(15, alphaVal / 3);
                  drawBoxFaces(quadConsumer, matrix, x0, y0, z0, x1, y1, z1, 255, 0, 0, fillAlpha);
                  drawBoxOutline(lineConsumer, matrix, x0, y0, z0, x1, y1, z1, 255, 0, 0, alphaVal);
               }
            }
         }
      }

      if (!this.suspiciousDeepslateBlocks.isEmpty()) {
         this.suspiciousDeepslateBlocks.removeIf(this::isChunkNotLoaded);

         for (BlockPos pos : this.suspiciousDeepslateBlocks) {
            float x0 = (float) ((double) pos.getX() - cameraPos.x);
            float y0 = (float) ((double) pos.getY() - cameraPos.y);
            float z0 = (float) ((double) pos.getZ() - cameraPos.z);
            float x1 = x0 + 1.0F;
            float y1 = y0 + 1.0F;
            float z1 = z0 + 1.0F;

            int fillAlpha = Math.max(15, alphaVal / 4);
            drawBoxFaces(quadConsumer, matrix, x0, y0, z0, x1, y1, z1, 0, 255, 255, fillAlpha);
            drawBoxOutline(lineConsumer, matrix, x0, y0, z0, x1, y1, z1, 0, 255, 255, alphaVal);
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

   private static void drawBoxOutline(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      // Bottom 4 edges
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);

      // Top 4 edges
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      // 4 vertical edges
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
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
