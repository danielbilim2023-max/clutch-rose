package dev.clutch.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import net.minecraft.client.gl.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Exposes the private pipeline plumbing in {@link RenderPipelines} that the mesh
 * renderer needs: the shared transform/projection snippet, the outline snippet,
 * and the pipeline registration hook.
 *
 * <p>Ported from the Krispy mesh core, which shipped an identical accessor. Target
 * members verified against 1.21.11 Yarn (build.1): {@code TRANSFORMS_AND_PROJECTION_SNIPPET}
 * and {@code RENDERTYPE_OUTLINE_SNIPPET} are {@code private static final RenderPipeline.Snippet},
 * {@code register(RenderPipeline)} is {@code private static}.</p>
 */
@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor {
   @Invoker("register")
   static RenderPipeline clutch$register(RenderPipeline pipeline) {
      throw new AssertionError();
   }

   @Accessor("TRANSFORMS_AND_PROJECTION_SNIPPET")
   static Snippet clutch$getTransformsSnippet() {
      throw new AssertionError();
   }

   @Accessor("RENDERTYPE_OUTLINE_SNIPPET")
   static Snippet clutch$getOutlineSnippet() {
      throw new AssertionError();
   }
}
