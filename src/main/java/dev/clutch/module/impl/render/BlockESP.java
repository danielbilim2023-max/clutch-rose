package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.Box;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Block ESP",
   category = Category.RENDER,
   desc = "Highlights blocks within the selected radius"
)
@Environment(EnvType.CLIENT)
public class BlockESP extends Module {
   public SliderSetting radius = new SliderSetting(this, "Radius", 30.0F, 5.0F, 60.0F, 5.0F);
   private final BufferAllocator f642;
   private final List<String> f640 = new CopyOnWriteArrayList<>();
   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache =  RenderLayer.of(
      "block_esp", RenderSetup.builder(BlockESP.BOX_PIPELINE()).expectedBufferSize(4096).build()
   );
      }
      return boxLayerCache;
   }
   private final List<BlockPos> f641 = new CopyOnWriteArrayList<>();
   private static RenderPipeline boxPipelineCache;
   private static RenderPipeline BOX_PIPELINE() {
      if (boxPipelineCache == null) {
         boxPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "block_esp"))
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
   private int f643;
   private static BlockESP instance;

   private static void m675(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int cB, int cT) {
      b.vertex(m, x0, y0, z0).color(cB);
      b.vertex(m, x1, y0, z0).color(cB);
      b.vertex(m, x1, y0, z1).color(cB);

      b.vertex(m, x0, y0, z1).color(cB);
      b.vertex(m, x0, y1, z0).color(cT);
      b.vertex(m, x0, y1, z1).color(cT);
      b.vertex(m, x1, y1, z1).color(cT);
      b.vertex(m, x1, y1, z0).color(cT);
      b.vertex(m, x0, y0, z1).color(cB);
      b.vertex(m, x1, y0, z1).color(cB);
      b.vertex(m, x1, y1, z1).color(cT);
      b.vertex(m, x0, y1, z1).color(cT);
      b.vertex(m, x1, y0, z0).color(cB);
      b.vertex(m, x0, y0, z0).color(cB);
      b.vertex(m, x0, y1, z0).color(cT);
      b.vertex(m, x1, y1, z0).color(cT);
      b.vertex(m, x0, y0, z0).color(cB);
      b.vertex(m, x0, y0, z1).color(cB);
      b.vertex(m, x0, y1, z1).color(cT);
      b.vertex(m, x0, y1, z0).color(cT);
      b.vertex(m, x1, y0, z1).color(cB);
      b.vertex(m, x1, y0, z0).color(cB);
      b.vertex(m, x1, y1, z0).color(cT);
      b.vertex(m, x1, y1, z1).color(cT);
   }

   public Set<Block> getTargetBlocks() {
      HashSet v1 = new HashSet();

      for (String v3 : this.f640) {
         Identifier v4 = Identifier.tryParse(v3);

         if (v4 != null) {
            Registries.BLOCK.getOptionalValue(v4).ifPresent(v1::add);
         }
      }

      return v1;
   }

   public int clearBlocks() {
      int v1 = this.f640.size();
      this.f640.clear();

      this.rescan();
      return v1;
   }

   public void rescan() {
      this.f643 = 5;

      
   }

   @Override
   protected void onDisable() {

      this.f641.clear();
      this.f643 = 0;
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.world != null && EventItemUse.player != null) {

         if (!this.f641.isEmpty()) {
            Immediate v2 = VertexConsumerProvider.immediate(this.f642);
            Matrix4f v3 = e.getMatrixStack().peek().getPositionMatrix();
            Vec3d v4 = EventItemUse.gameRenderer.getCamera().getCameraPos();
            int v5 = Up.fade(1);
            int v6 = Up.replAlpha(v5, 0.7F);
            int v7 = Up.replAlpha(v5, 0.0F);
            VertexConsumer v8 = v2.getBuffer(BOX_LAYER());
            Frustum frustum = Optimization.optFrustum ? Optimization.buildFrustum() : null;

            for (BlockPos v10 : this.f641) {
               if (frustum != null && !frustum.isVisible(new Box(v10))) continue;
               float v11 = (float)((double)v10.getX() - v4.x);
               float v12 = (float)((double)v10.getY() - v4.y);
               float v13 = (float)((double)v10.getZ() - v4.z);

               float v17 = v11 + 1.0F;
               float var10006 = v12 + 1.0F;
               float var10007 = v13 + 1.0F;

               m675(v8, v3, v11, v12, v13, v17, var10006, var10007, v6, v7);
            }

            v2.draw();
            return;
         }
      }
   }

   public boolean addBlock(Block block) {

      String v2 = Registries.BLOCK.getId(block).toString();
      if (this.f640.contains(v2)) {
         return false;
      } else {
         this.f640.add(v2);
         this.rescan();

         return true;
      }
   }

   public BlockESP() {
      this.f642 = new BufferAllocator(262144);
      this.f643 = 0;
      instance = this;
   }

   public static BlockESP getInstance() {

      return instance;
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.world != null && EventItemUse.player != null) {
         Set v2 = this.getTargetBlocks();
         if (v2.isEmpty()) {
            this.f641.clear();
         } else {

            if (++this.f643 >= 5) {
               this.f643 = 0;
               ArrayList v3 = new ArrayList();
               int v4 = this.radius.getValue().intValue();
               int v5 = EventItemUse.player.getBlockX();
               int v6 = EventItemUse.player.getBlockY();
               int v7 = EventItemUse.player.getBlockZ();
               int v8 = EventItemUse.world.getBottomY();

               int v9 = EventItemUse.world.getTopYInclusive();
               Mutable v10 = new Mutable();

               label60:
               for (int v11 = v5 - v4; v11 <= v5 + v4; v11++) {
                  for (int v12 = v7 - v4; v12 <= v7 + v4; v12++) {
                     if (EventItemUse.world.isChunkLoaded(v11 >> 4, v12 >> 4)) {
                        for (int v13 = Math.max(v8, v6 - v4); v13 <= Math.min(v9, v6 + v4); v13++) {
                           v10.set(v11, v13, v12);
                           Block v14 = EventItemUse.world.getBlockState(v10).getBlock();
                           if (v2.contains(v14)) {
                              v3.add(v10.toImmutable());
                              if (v3.size() >= 2000) {
                                 break label60;
                              }
                           }
                        }
                     }
                  }
               }

               this.f641.clear();
               this.f641.addAll(v3);
            }
         }
      } else {
         this.f641.clear();
      }
   }

   public boolean removeBlock(Block block) {
      List result = this.f640;

      Identifier temp1 = Registries.BLOCK.getId(block);

      boolean v2 = result.remove(temp1.toString());
      if (v2) {
         this.rescan();
      }

      return v2;
   }

   
}
