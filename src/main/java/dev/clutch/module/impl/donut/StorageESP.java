package dev.clutch.module.impl.player;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.utils.render.EspTracerRenderer;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;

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
   public final Tf chestColor = new Tf(this, "Chest", new Color(156, 91, 0).getRGB());
   public final Tf trappedColor = new Tf(this, "Trapped Chest", new Color(200, 91, 0).getRGB());
   public final Tf enderColor = new Tf(this, "Ender Chest", new Color(117, 0, 255).getRGB());
   public final Tf spawnerColor = new Tf(this, "Spawner", new Color(138, 126, 166).getRGB());
   public final Tf shulkerColor = new Tf(this, "Shulker", new Color(134, 0, 158).getRGB());
   public final Tf furnaceColor = new Tf(this, "Furnace", new Color(125, 125, 125).getRGB());
   public final Tf barrelColor = new Tf(this, "Barrel", new Color(255, 140, 140).getRGB());
   public final Tf enchantingColor = new Tf(this, "Enchanting", new Color(80, 80, 255).getRGB());
   public final Tf pistonColor = new Tf(this, "Piston", new Color(35, 226, 0).getRGB());
   public final Tf hopperColor = new Tf(this, "Hopper", new Color(110, 110, 110).getRGB());

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);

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

   public StorageESP() {
      super();
      INSTANCE = this;
   }

   public Color resolveColor(Block block, int alpha) {
      int rgb;
      if (block == Blocks.CHEST) {
         rgb = this.chestColor.getValue();
      } else if (block == Blocks.TRAPPED_CHEST) {
         rgb = this.trappedColor.getValue();
      } else if (block == Blocks.ENDER_CHEST) {
         rgb = this.enderColor.getValue();
      } else if (block == Blocks.SPAWNER) {
         rgb = this.spawnerColor.getValue();
      } else if (block == Blocks.FURNACE || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER) {
         rgb = this.furnaceColor.getValue();
      } else if (block == Blocks.BARREL) {
         rgb = this.barrelColor.getValue();
      } else if (block == Blocks.ENCHANTING_TABLE) {
         rgb = this.enchantingColor.getValue();
      } else if (block == Blocks.PISTON || block == Blocks.STICKY_PISTON || block == Blocks.MOVING_PISTON) {
         rgb = this.pistonColor.getValue();
      } else if (block == Blocks.HOPPER) {
         rgb = this.hopperColor.getValue();
      } else if (block instanceof ShulkerBoxBlock) {
         DyeColor dye = ((ShulkerBoxBlock) block).getColor();
         if (dye == null) {
            rgb = this.shulkerColor.getValue();
         } else {
            return new Color(dye.getEntityColor());
         }
      } else {
         return null;
      }
      return new Color(rgb >> 16 & 255, rgb >> 8 & 255, rgb & 255, alpha);
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (EventItemUse.gameRenderer == null || EventItemUse.gameRenderer.getCamera() == null) return;

      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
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

      // Single fill pass over the live world block entities.
      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      VertexConsumer boxConsumer = immediate.getBuffer(BOX_LAYER());
      for (int dx = -viewDist; dx <= viewDist; dx++) {
         for (int dz = -viewDist; dz <= viewDist; dz++) {
            WorldChunk chunk;
            try {
               chunk = EventItemUse.world.getChunk(playerChunk.x + dx, playerChunk.z + dz);
            } catch (Exception e) {
               continue;
            }
            if (chunk == null || chunk.isEmpty()) continue;
            for (BlockEntity be : chunk.getBlockEntities().values()) {
               BlockPos pos = be.getPos();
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
         }
      }
      immediate.draw();
   }

   @EventTarget
   public void onRenderTracers(EventReceivePacket event) {
      if (!this.tracers.getValue() || EventItemUse.world == null || EventItemUse.player == null) return;
      int alphaVal = Math.max(1, Math.min(255, Math.round(this.alpha.getValue())));
      ChunkPos playerChunk = EventItemUse.player.getChunkPos();
      int viewDist = Math.max(1, EventItemUse.options.getViewDistance().getValue());
      for (int dx = -viewDist; dx <= viewDist; dx++) {
         for (int dz = -viewDist; dz <= viewDist; dz++) {
            WorldChunk chunk;
            try {
               chunk = EventItemUse.world.getChunk(playerChunk.x + dx, playerChunk.z + dz);
            } catch (Exception e) {
               continue;
            }
            if (chunk == null || chunk.isEmpty()) continue;
            for (BlockEntity be : chunk.getBlockEntities().values()) {
               BlockPos pos = be.getPos();
               Color color = this.resolveColor(EventItemUse.world.getBlockState(pos).getBlock(), 255);
               if (color != null) {
                  EspTracerRenderer.draw(event.getDrawContext(),
                     new Vec3d(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D), color.getRGB(), color.getAlpha());
               }
            }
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
}
