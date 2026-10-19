package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventChunkData;
import dev.clutch.event.impl.EventChunkUnload;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.render.esp.ESPBlock;
import dev.clutch.module.impl.render.esp.ESPBlockData;
import dev.clutch.module.impl.render.esp.ESPChunk;
import dev.clutch.module.impl.render.esp.ESPGroup;
import dev.clutch.module.setting.BlockSelectionSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.render.EspTracerRenderer;

@ModuleAnnotation(
   name = "Block ESP",
   category = Category.RENDER,
   desc = "Finds selected blocks through walls"
)
@Environment(EnvType.CLIENT)
public class BlockESP extends Module {
   public final ModeSetting shape = new ModeSetting(this, "Shape", "Lines", "Sides", "Both");
   public final Tf sideColor = new Tf(this, "Default Color", 0x00FFC8);
   public final SliderSetting boxScale = new SliderSetting(this, "Box Scale", 0.8F, 0.05F, 1.0F, 0.05F);
   public final SliderSetting yMax = new SliderSetting(this, "Y Max", 15.0F, -64.0F, 319.0F, 1.0F);
   public final BooleanSetting overrideAlpha = new BooleanSetting(this, "Override Alpha", true);
   public final SliderSetting lineAlpha = new SliderSetting(this, "Line Alpha", 255.0F, 0.0F, 255.0F, 1.0F);
   public final SliderSetting sideAlpha = new SliderSetting(this, "Side Alpha", 255.0F, 0.0F, 255.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);
   public final BooleanSetting tracerPerBlock = new BooleanSetting(this, "Tracer Per Block", false);

   // Per-block selection and colour, edited in the themed block picker.
   public final BlockSelectionSetting blockIds = new BlockSelectionSetting(this, "Blocks",
      "minecraft:diamond_ore=00FFC8,minecraft:deepslate_diamond_ore=00FFC8,minecraft:ancient_debris=00FFC8,"
      + "minecraft:emerald_ore=00FFC8,minecraft:deepslate_emerald_ore=00FFC8,minecraft:gold_ore=00FFC8,"
      + "minecraft:deepslate_gold_ore=00FFC8,minecraft:lapis_ore=00FFC8,minecraft:deepslate_lapis_ore=00FFC8,"
      + "minecraft:redstone_ore=00FFC8,minecraft:deepslate_redstone_ore=00FFC8,minecraft:iron_ore=00FFC8,"
      + "minecraft:deepslate_iron_ore=00FFC8,minecraft:coal_ore=00FFC8,minecraft:deepslate_coal_ore=00FFC8");
   private static BlockESP instance;
   private final Map<Block, Integer> blockColors = new HashMap<>();

   private final Map<Long, ESPChunk> chunks = new HashMap<>();
   private final Set<ESPGroup> groups = new HashSet<>();
   private final ESPBlockData sharedData = new ESPBlockData("Lines", 0x00FFC8, 0x00FFC8, true, 0x00FFC8);
   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);
   private final ExecutorService worker = Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors() / 2), task -> {
      Thread thread = new Thread(task, "block-esp-search");
      thread.setDaemon(true);
      return thread;
   });
   private Object lastWorld;

   private static RenderLayer fillLayerCache;
   private static RenderLayer FILL_LAYER() {
      if (fillLayerCache == null) {
         fillLayerCache = RenderLayer.of(
            "block_esp_fill",
            RenderSetup.builder(FILL_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return fillLayerCache;
   }

   private static RenderPipeline fillPipelineCache;
   private static RenderPipeline FILL_PIPELINE() {
      if (fillPipelineCache == null) {
         fillPipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "block_esp_fill"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return fillPipelineCache;
   }

   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache = RenderLayer.of(
            "block_esp_line",
            RenderSetup.builder(LINE_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return lineLayerCache;
   }

   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "block_esp_line"))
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

   public BlockESP() {
      super();
      instance = this;
      this.blockIds.onAction(this::rescan);
      this.rebuildBlockColors();
      this.lineAlpha.setVisible(() -> this.overrideAlpha.getValue());
      this.sideAlpha.setVisible(() -> this.overrideAlpha.getValue());
      this.tracerPerBlock.setVisible(() -> this.tracers.getValue());
   }

   public static BlockESP getInstance() {
      return instance;
   }

   public double boxScale() {
      return this.boxScale.getValue();
   }

   public boolean overrideAlpha() {
      return this.overrideAlpha.getValue();
   }

   public int lineAlphaEff() {
      return this.overrideAlpha() ? Math.round(this.lineAlpha.getValue()) : 255;
   }

   public int sideAlphaEff() {
      return this.overrideAlpha() ? Math.round(this.sideAlpha.getValue()) : 25;
   }

   public int tracerAlphaEff() {
      return this.overrideAlpha() ? Math.round(this.lineAlpha.getValue()) : 125;
   }

   public boolean hiddenByY(int y) {
      return y > Math.round(this.yMax.getValue());
   }

   public boolean tracerBlockedByY(double y) {
      return y > (double) this.yMax.getValue();
   }

   public ESPBlockData getBlockData(Block block) {
      int color = this.blockColors.getOrDefault(block, this.sideColor.getValue());
      this.sharedData.shapeMode = this.shape.getValue();
      this.sharedData.lineRgb = color;
      this.sharedData.sideRgb = color;
      this.sharedData.tracer = true;
      this.sharedData.tracerRgb = color;
      return this.sharedData;
   }

   /** Resolves the setting's id=colour pairs into block instances. */
   private void rebuildBlockColors() {
      this.blockColors.clear();
      for (Map.Entry<String, Integer> entry : this.blockIds.entries().entrySet()) {
         String name = entry.getKey().trim().toLowerCase();
         if (name.isEmpty()) continue;
         Identifier id = Identifier.tryParse(name.contains(":") ? name : "minecraft:" + name);
         if (id == null) continue;
         Registries.BLOCK.getOptionalValue(id).ifPresent(block -> this.blockColors.put(block, entry.getValue()));
      }
   }

   public Set<Block> getTargetBlocks() {
      return new HashSet<>(this.blockColors.keySet());
   }

   public void rescan() {
      this.rebuildBlockColors();
      this.fullRescan();
   }

   private int viewDist() {
      try {
         return Math.max(1, EventItemUse.options.getViewDistance().getValue());
      } catch (Exception ignored) {
         return 8;
      }
   }

   public void fullRescan() {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      Set<Block> targets = this.getTargetBlocks();
      synchronized (this.chunks) {
         this.chunks.clear();
         this.groups.clear();
      }
      if (targets.isEmpty()) return;
      ChunkPos center = EventItemUse.player.getChunkPos();
      int vd = this.viewDist();
      for (int dx = -vd; dx <= vd; dx++) {
         for (int dz = -vd; dz <= vd; dz++) {
            if (!EventItemUse.world.getChunkManager().isChunkLoaded(center.x + dx, center.z + dz)) continue;
            WorldChunk chunk = EventItemUse.world.getChunk(center.x + dx, center.z + dz);
            if (chunk == null || chunk.isEmpty()) continue;
            this.searchChunk(chunk, targets);
         }
      }
   }

   private void searchChunk(WorldChunk chunk, Set<Block> targets) {
      this.worker.submit(() -> {
         try {
            if (!this.isEnabled() || EventItemUse.world == null) return;
            ESPChunk found = ESPChunk.searchChunk(chunk, targets, EventItemUse.world.getBottomY());
            if (found.size() > 0) {
               synchronized (this.chunks) {
                  ChunkPos pos = chunk.getPos();
                  this.chunks.put(ChunkPos.toLong(pos.x, pos.z), found);
                  found.update();
                  this.updateChunk(pos.x - 1, pos.z);
                  this.updateChunk(pos.x + 1, pos.z);
                  this.updateChunk(pos.x, pos.z - 1);
                  this.updateChunk(pos.x, pos.z + 1);
               }
            }
         } catch (Throwable ignored) {
         }
      });
   }

   private void updateChunk(int x, int z) {
      ESPChunk chunk = this.chunks.get(ChunkPos.toLong(x, z));
      if (chunk != null) {
         chunk.update();
      }
   }

   private void updateBlock(int x, int y, int z) {
      ESPChunk chunk = this.chunks.get(ChunkPos.toLong(x >> 4, z >> 4));
      if (chunk != null) {
         chunk.update(x, y, z);
      }
   }

   public ESPBlock getBlock(int x, int y, int z) {
      ESPChunk chunk = this.chunks.get(ChunkPos.toLong(x >> 4, z >> 4));
      return chunk == null ? null : chunk.get(x, y, z);
   }

   public ESPGroup newGroup(Block block) {
      synchronized (this.chunks) {
         ESPGroup group = new ESPGroup(this, block);
         this.groups.add(group);
         return group;
      }
   }

   public void removeGroup(ESPGroup group) {
      synchronized (this.chunks) {
         this.groups.remove(group);
      }
   }

   @Override
   protected void onEnable() {
      this.lastWorld = EventItemUse.world;
      this.fullRescan();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      synchronized (this.chunks) {
         this.chunks.clear();
         this.groups.clear();
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         synchronized (this.chunks) {
            this.chunks.clear();
            this.groups.clear();
         }
         this.lastWorld = null;
         return;
      }
      // Dimension switch / relog: rebuild everything.
      if (this.lastWorld != EventItemUse.world) {
         this.lastWorld = EventItemUse.world;
         this.fullRescan();
      }
   }

   @EventTarget
   public void onChunkData(EventChunkData event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (event.getChunk() == null) return;
      Set<Block> targets = this.getTargetBlocks();
      if (targets.isEmpty()) return;
      this.searchChunk(event.getChunk(), targets);
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      BlockPos bp = event.getPos();
      BlockState oldState = event.getOldState();
      BlockState newState = event.getNewState();
      if (bp == null || oldState == null || newState == null) return;
      Set<Block> targets = this.getTargetBlocks();
      if (targets.isEmpty()) return;
      Block oldBlock = oldState.getBlock();
      Block newBlock = newState.getBlock();
      boolean added = targets.contains(newBlock) && !targets.contains(oldBlock);
      boolean removed = !added && !targets.contains(newBlock) && targets.contains(oldBlock);
      if (!added && !removed) return;
      int bx = bp.getX();
      int by = bp.getY();
      int bz = bp.getZ();
      int chunkX = bx >> 4;
      int chunkZ = bz >> 4;
      long key = ChunkPos.toLong(chunkX, chunkZ);
      this.worker.submit(() -> {
         try {
            if (!this.isEnabled() || EventItemUse.world == null || EventItemUse.player == null) return;
            synchronized (this.chunks) {
               ESPChunk chunk = this.chunks.get(key);
               if (chunk == null) {
                  chunk = new ESPChunk(chunkX, chunkZ);
                  if (chunk.shouldBeDeleted(EventItemUse.player.getChunkPos(), this.viewDist() + 1)) return;
                  this.chunks.put(key, chunk);
               }
               Mutable cursor = new Mutable();
               cursor.set(bx, by, bz);
               if (added) {
                  chunk.add(cursor);
               } else {
                  chunk.remove(cursor);
               }
               for (int x = -1; x <= 1; x++) {
                  for (int z = -1; z <= 1; z++) {
                     for (int y = -1; y <= 1; y++) {
                        if (x == 0 && y == 0 && z == 0) continue;
                        this.updateBlock(bx + x, by + y, bz + z);
                     }
                  }
               }
            }
         } catch (Throwable ignored) {
         }
      });
   }

   @EventTarget
   public void onChunkUnload(EventChunkUnload event) {
      ChunkPos pos = event.getPos();
      if (pos == null) return;
      synchronized (this.chunks) {
         ESPChunk chunk = this.chunks.remove(ChunkPos.toLong(pos.x, pos.z));
         if (chunk != null && chunk.blocks != null) {
            for (ESPBlock block : new ArrayList<>(chunk.blocks.values())) {
               if (block.group != null) {
                  block.group.remove(block, false);
               }
               block.loaded = false;
            }
         }
      }
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
      Vec3d eye = EventItemUse.gameRenderer.getCamera().getCameraPos();
      ChunkPos center = EventItemUse.player.getChunkPos();
      int vd = this.viewDist() + 1;
      synchronized (this.chunks) {
         List<ESPChunk> painters = new ArrayList<>();
         var it = this.chunks.entrySet().iterator();
         while (it.hasNext()) {
            ESPChunk chunk = it.next().getValue();
            if (chunk.shouldBeDeleted(center, vd)) {
               if (chunk.blocks != null) {
                  for (ESPBlock block : new ArrayList<>(chunk.blocks.values())) {
                     if (block.group != null) {
                        block.group.remove(block, false);
                     }
                     block.loaded = false;
                  }
               }
               it.remove();
            } else {
               painters.add(chunk);
            }
         }
         painters.sort((a, b) -> Double.compare(b.distanceSq(eye), a.distanceSq(eye)));
         Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
         Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
         VertexConsumer fill = immediate.getBuffer(FILL_LAYER());
         VertexConsumer lines = immediate.getBuffer(LINE_LAYER());
         for (ESPChunk chunk : painters) {
            chunk.render(matrix, eye, fill, lines);
         }
         immediate.draw();
      }
   }

   @EventTarget
   public void onRenderTracers(EventReceivePacket event) {
      if (!this.tracers.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
      Vec3d eye = EventItemUse.gameRenderer.getCamera().getCameraPos();
      int tA = this.tracerAlphaEff();
      synchronized (this.chunks) {
         List<ESPGroup> ordered = new ArrayList<>(this.groups);
         ordered.sort((a, b) -> Double.compare(b.distanceSq(eye), a.distanceSq(eye)));
         for (ESPGroup group : ordered) {
            ESPBlockData data = this.getBlockData(group.getBlock());
            if (!data.tracer) continue;
            int[] c = ESPBlock.rgba(data.tracerRgb, tA);
            int packed = c[0] << 16 | c[1] << 8 | c[2];
            if (this.tracerPerBlock.getValue()) {
               for (ESPBlock b : new ArrayList<>(group.getBlocks())) {
                  if (this.tracerBlockedByY((double) b.y + 0.5D)) continue;
                  EspTracerRenderer.draw(event.getDrawContext(),
                     new Vec3d((double) b.x + 0.5D, (double) b.y + 0.5D, (double) b.z + 0.5D), packed, tA);
               }
            } else {
               if (group.getBlocks().isEmpty() || this.tracerBlockedByY(group.centroidY())) continue;
               EspTracerRenderer.draw(event.getDrawContext(),
                  new Vec3d(group.centroidX(), group.centroidY(), group.centroidZ()), packed, tA);
            }
         }
      }
   }
}
