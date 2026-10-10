package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.util.DyeColor;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventBlockUpdate;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.registry.Registries;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.utils.render.EspTracerRenderer;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.impl.render.Optimization;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.Box;

@ModuleAnnotation(
   name = "StorageESP",
   category = Category.PLAYER,
   desc = "Renders storage blocks through walls"
)
@Environment(EnvType.CLIENT)
public class StorageESP extends Module {
   public static StorageESP INSTANCE;

   public final SliderSetting alpha = new SliderSetting(this, "Alpha", 125.0F, 1.0F, 255.0F, 1.0F);
   public final BooleanSetting tracers = new BooleanSetting(this, "Tracers", false);

   private static final Map<Block, Color> DEFAULT_COLORS = new HashMap<>();
   static {
      DEFAULT_COLORS.put(Blocks.CHEST, new Color(156, 91, 0));
      DEFAULT_COLORS.put(Blocks.TRAPPED_CHEST, new Color(200, 91, 0));
      DEFAULT_COLORS.put(Blocks.ENDER_CHEST, new Color(117, 0, 255));
      DEFAULT_COLORS.put(Blocks.SPAWNER, new Color(138, 126, 166));
      DEFAULT_COLORS.put(Blocks.SHULKER_BOX, new Color(134, 0, 158));
      DEFAULT_COLORS.put(Blocks.FURNACE, new Color(125, 125, 125));
      DEFAULT_COLORS.put(Blocks.BARREL, new Color(255, 140, 140));
      DEFAULT_COLORS.put(Blocks.WHITE_SHULKER_BOX, new Color(DyeColor.WHITE.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.ORANGE_SHULKER_BOX, new Color(DyeColor.ORANGE.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.MAGENTA_SHULKER_BOX, new Color(DyeColor.MAGENTA.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.LIGHT_BLUE_SHULKER_BOX, new Color(DyeColor.LIGHT_BLUE.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.YELLOW_SHULKER_BOX, new Color(DyeColor.YELLOW.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.LIME_SHULKER_BOX, new Color(DyeColor.LIME.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.PINK_SHULKER_BOX, new Color(DyeColor.PINK.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.GRAY_SHULKER_BOX, new Color(DyeColor.GRAY.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.LIGHT_GRAY_SHULKER_BOX, new Color(DyeColor.LIGHT_GRAY.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.CYAN_SHULKER_BOX, new Color(DyeColor.CYAN.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.PURPLE_SHULKER_BOX, new Color(DyeColor.PURPLE.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.BLUE_SHULKER_BOX, new Color(DyeColor.BLUE.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.BROWN_SHULKER_BOX, new Color(DyeColor.BROWN.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.GREEN_SHULKER_BOX, new Color(DyeColor.GREEN.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.RED_SHULKER_BOX, new Color(DyeColor.RED.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.BLACK_SHULKER_BOX, new Color(DyeColor.BLACK.getEntityColor()));
      DEFAULT_COLORS.put(Blocks.ENCHANTING_TABLE, new Color(80, 80, 255));
      DEFAULT_COLORS.put(Blocks.PISTON, new Color(35, 226, 0));
   }

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);
   private final Map<BlockPos, Boolean> tracked = new ConcurrentHashMap<>();
   private int pruneCooldown = 0;

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "storage_esp_box",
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
               .withLocation(Identifier.of("client", "storage_esp_box"))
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
            "storage_esp_line",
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
               .withLocation(Identifier.of("client", "storage_esp_line"))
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

   public StorageESP() {
      super();
      INSTANCE = this;
   }

   private static String beTypePath(BlockEntityType<?> type) {
      try {
         if (type == null) return "";
         net.minecraft.util.Identifier id = Registries.BLOCK_ENTITY_TYPE.getId(type);
         return id == null ? "" : id.getPath();
      } catch (Exception e) {
         return "";
      }
   }

   private static boolean isStorageType(String path) {
      // NOTE: sculk is NEVER tracked (permanent exclusion, no toggle).
      if (path == null || path.isEmpty() || path.contains("sculk")) return false;
      switch (path) {
         case "chest":
         case "trapped_chest":
         case "ender_chest":
         case "mob_spawner":
         case "shulker_box":
         case "furnace":
         case "blast_furnace":
         case "smoker":
         case "barrel":
         case "enchanting_table":
         case "hopper":
            return true;
         default:
            return false;
      }
   }

   public Color resolveColor(Block block, int alpha) {
      Color base = DEFAULT_COLORS.get(block);
      if (base == null) {
         if (block instanceof ShulkerBoxBlock) {
            base = DEFAULT_COLORS.get(Blocks.SHULKER_BOX);
         } else {
            return null;
         }
      }
      return new Color(base.getRed(), base.getGreen(), base.getBlue(), alpha);
   }

   private void trackType(BlockPos pos, BlockEntityType<?> type) {
      if (pos == null || type == null) return;
      String path = beTypePath(type);
      if (path.isEmpty() || path.contains("sculk")) return;
      if (!isStorageType(path)) return;
      try {
         this.tracked.put(pos.toImmutable(), Boolean.TRUE);
      } catch (Exception ignored) {
      }
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend()) return;
      Object packet = event.getPacket();
      if (packet instanceof BlockEntityUpdateS2CPacket be) {
         try {
            this.trackType(be.getPos(), be.getBlockEntityType());
         } catch (Exception ignored) {
         }
      } else if (packet instanceof ChunkDataS2CPacket chunk) {
         try {
            chunk.getChunkData().getBlockEntities(chunk.getChunkX(), chunk.getChunkZ()).accept(
               (pos, type, nbt) -> this.trackType(pos, type));
         } catch (Exception ignored) {
         }
      }
   }

   @EventTarget
   public void onBlockUpdate(EventBlockUpdate event) {
      if (event.getPos() == null || event.getNewState() == null) return;
      try {
         if (!event.getNewState().hasBlockEntity()) {
            this.tracked.remove(event.getPos());
         }
      } catch (Exception ignored) {
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         this.tracked.clear();
         return;
      }
      if (++this.pruneCooldown < 20) return;
      this.pruneCooldown = 0;
      try {
         this.tracked.keySet().removeIf(bp -> !EventItemUse.world.getChunkManager().isChunkLoaded(bp.getX() >> 4, bp.getZ() >> 4));
      } catch (Exception ignored) {
      }
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.tracked.clear();
   }

   @EventTarget
   public void onWorldSync(EventSync event) {
      this.tracked.clear();
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;
      if (this.tracked.isEmpty()) return;

      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      Frustum frustum = Optimization.optFrustum ? Optimization.buildFrustum() : null;
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = 8;
      try {
         viewDist = EventItemUse.options.getViewDistance().getValue();
      } catch (Exception ignored) {
      }

      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      double cx = cameraPos.x;
      double cy = cameraPos.y;
      double cz = cameraPos.z;

      // Pass 1: filled boxes.
      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      VertexConsumer boxConsumer = immediate.getBuffer(BOX_LAYER());
      for (BlockPos pos : this.tracked.keySet()) {
         if (Math.abs((pos.getX() >> 4) - playerChunk.x) > viewDist
            || Math.abs((pos.getZ() >> 4) - playerChunk.z) > viewDist) continue;
         if (frustum != null && !frustum.isVisible(new Box(pos))) continue;
         Block block;
         try {
            block = EventItemUse.world.getBlockState(pos).getBlock();
         } catch (Exception e) {
            continue;
         }
         Color col = this.resolveColor(block, alphaVal);
         if (col == null) continue;
         float x0 = (float) ((double) pos.getX() + 0.1D - cx);
         float y0 = (float) ((double) pos.getY() + 0.05D - cy);
         float z0 = (float) ((double) pos.getZ() + 0.1D - cz);
         float x1 = (float) ((double) pos.getX() + 0.9D - cx);
         float y1 = (float) ((double) pos.getY() + 0.85D - cy);
         float z1 = (float) ((double) pos.getZ() + 0.9D - cz);
         drawBoxFaces(boxConsumer, matrix, x0, y0, z0, x1, y1, z1,
            col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());
      }
      immediate.draw();

      // Pass 2: outlines + tracers.
      immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      VertexConsumer lineConsumer = immediate.getBuffer(LINE_LAYER());
      for (BlockPos pos : this.tracked.keySet()) {
         if (Math.abs((pos.getX() >> 4) - playerChunk.x) > viewDist
            || Math.abs((pos.getZ() >> 4) - playerChunk.z) > viewDist) continue;
         if (frustum != null && !frustum.isVisible(new Box(pos))) continue;
         Block block;
         try {
            block = EventItemUse.world.getBlockState(pos).getBlock();
         } catch (Exception e) {
            continue;
         }
         Color col = this.resolveColor(block, alphaVal);
         if (col == null) continue;
         float x0 = (float) ((double) pos.getX() + 0.1D - cx);
         float y0 = (float) ((double) pos.getY() + 0.05D - cy);
         float z0 = (float) ((double) pos.getZ() + 0.1D - cz);
         float x1 = (float) ((double) pos.getX() + 0.9D - cx);
         float y1 = (float) ((double) pos.getY() + 0.85D - cy);
         float z1 = (float) ((double) pos.getZ() + 0.9D - cz);
         drawBoxEdges(lineConsumer, matrix, x0, y0, z0, x1, y1, z1,
            col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());

      }
      immediate.draw();
   }

   @EventTarget
   public void onRenderTracers(EventReceivePacket event) {
      if (!this.tracers.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = Math.max(1, EventItemUse.options.getViewDistance().getValue());
      for (BlockPos pos : this.tracked.keySet()) {
         if (Math.abs((pos.getX() >> 4) - playerChunk.x) > viewDist
            || Math.abs((pos.getZ() >> 4) - playerChunk.z) > viewDist) continue;
         Color color = this.resolveColor(EventItemUse.world.getBlockState(pos).getBlock(), alphaVal);
         if (color != null) {
            EspTracerRenderer.draw(event.getDrawContext(),
               new Vec3d(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D), color.getRGB(), color.getAlpha());
         }
      }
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

   private static void drawBoxEdges(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      // Bottom edges
      edge(b, m, x0, y0, z0, x1, y0, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y0, z1, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x0, y0, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y0, z0, r, g, bCol, a);
      // Top edges
      edge(b, m, x0, y1, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y1, z0, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x1, y1, z1, x0, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y1, z1, x0, y1, z0, r, g, bCol, a);
      // Verticals
      edge(b, m, x0, y0, z0, x0, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z0, x1, y1, z0, r, g, bCol, a);
      edge(b, m, x1, y0, z1, x1, y1, z1, r, g, bCol, a);
      edge(b, m, x0, y0, z1, x0, y1, z1, r, g, bCol, a);
   }

   private static void edge(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
   }
}
