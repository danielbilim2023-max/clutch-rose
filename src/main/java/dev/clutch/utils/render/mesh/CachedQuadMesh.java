package dev.clutch.utils.render.mesh;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.clutch.mixin.RenderPipelinesAccessor;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

/**
 * A quad mesh that lives on the GPU and is re-drawn with a single pass each frame.
 *
 * <p>Same buffer/pass machinery as {@link GpuQuadMesh}, but the pipeline matches
 * {@code Render3DUtils}' storage overlay — {@code POSITION_COLOR} quads, no cull,
 * {@code NO_DEPTH_TEST}, no depth write, translucent blending — so boxes drawn through
 * it are identical to the immediate-mode storage boxes, at one draw call instead of a
 * per-frame rebuild.</p>
 */
@Environment(EnvType.CLIENT)
public final class CachedQuadMesh {
   private static final int VERTEX_SIZE = VertexFormats.POSITION_COLOR.getVertexSize();
   private static RenderPipeline filledPipeline;

   private final String label;
   private GpuQuadMesh mesh;
   private int capacity;

   public CachedQuadMesh(String label) {
      this.label = label;
   }

   private static RenderPipeline filledPipeline() {
      if (filledPipeline == null) {
         filledPipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelinesAccessor.clutch$getTransformsSnippet()})
               .withLocation(Identifier.of("clutch", "pipeline/cached_filled"))
               .withVertexShader("core/position_color")
               .withFragmentShader("core/position_color")
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .build());
      }
      return filledPipeline;
   }

   public BufferBuilder begin(int quads) {
      ensureCapacity(quads);
      return this.mesh.begin();
   }

   public void upload(BufferBuilder builder) {
      this.mesh.upload(builder);
   }

   public void draw(MatrixStack matrices, float alpha) {
      if (this.mesh != null) {
         this.mesh.draw(matrices, alpha);
      }
   }

   public void close() {
      if (this.mesh != null) {
         this.mesh.close();
         this.mesh = null;
      }
      this.capacity = 0;
   }

   private void ensureCapacity(int quads) {
      int needed = Math.max(256, quads);
      if (this.mesh != null && this.capacity >= needed) {
         return;
      }
      int next = Math.max(1024, Math.max(needed, this.capacity + (this.capacity >> 1)));
      if (this.mesh != null) {
         this.mesh.close();
      }
      this.capacity = next;
      this.mesh = new GpuQuadMesh(this.label, filledPipeline(), next);
   }
}
