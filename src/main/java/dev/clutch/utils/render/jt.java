package dev.clutch.utils.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public class jt implements IMinecraft {
   public static final Function<Identifier, RenderLayer> BLOOM_LAYER = Util.memoize(texture -> {
      Builder result = RenderSetup.builder(jt.BLOOM_PIPELINE());

      result = result.texture("Sampler0", texture);

      RenderSetup v1 = result.translucent().expectedBufferSize(2048).build();
      return RenderLayer.of("spawn_bloom", v1);
   });
   private static RenderPipeline bloomPipelineCache;
   public static RenderPipeline BLOOM_PIPELINE() {
      if (bloomPipelineCache == null) {
         bloomPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/spawn_bloom_tex")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
      }
      return bloomPipelineCache;
   }
   private static final Identifier BLOOM_TEX = Identifier.of(
      "client", "textures/visuals/particles_3.png"
   );

   private static void m1902(
      Immediate immediate, MatrixStack stack, Vec3d renderPos, LivingEntity target, float ringWidth, float ringScale, float moving, float size, int color
   ) {
      VertexConsumer v9 = immediate.getBuffer(BLOOM_LAYER.apply(BLOOM_TEX));
      Quaternionf v10 = EventItemUse.gameRenderer.getCamera().getRotation();
      Vec3d v11 = EventItemUse.gameRenderer.getCamera().getCameraPos();
      float v12 = size / 2.0F;

      for (byte v13 = 0; v13 < 360; v13 += 20) {
         float v14 = (float)Math.toRadians((double)((float)v13 + moving * 0.3F));
         float v15 = (float)Math.sin((double)v14) * ringWidth * ringScale;
         float v16 = (float)Math.cos((double)v14) * ringWidth * ringScale;
         float v17 = 0.1F + target.getHeight() * Math.abs((float)Math.sin(Math.toRadians((double)v13)));
         stack.push();
         double v22 = renderPos.getX() + (double)v15;

         v22 -= v11.x;
         double v24 = renderPos.getY() + (double)v17 - v11.y;

         stack.translate(v22, v24, renderPos.getZ() + (double)v16 - v11.z);
         stack.multiply(v10);
         Matrix4f v18 = stack.peek().getPositionMatrix();
         v9.vertex(v18, -v12, -v12, 0.0F).texture(0.0F, 0.0F).color(color);
         v9.vertex(v18, -v12, v12, 0.0F).texture(0.0F, 1.0F).color(color);
         v9.vertex(v18, v12, v12, 0.0F).texture(1.0F, 1.0F).color(color);
         v9.vertex(v18, v12, -v12, 0.0F).texture(1.0F, 0.0F).color(color);
         stack.pop();
      }
   }

   public static void render(MatrixStack stack, Immediate immediate, LivingEntity target, float anim, int color, float tickDelta) {
      if (target != null && !(anim <= 0.001F)) {
         float v6 = (float)(System.currentTimeMillis() % (-7243550648850050124L + 7243550648850410124L)) / 2.5F;
         Vec3d v7 = target.getLerpedPos(tickDelta);
         float v8 = target.getWidth() * 1.5F;
         float v9 = 1.25F - 0.5F * anim;
         float v10 = anim * 0.22F * (2.0F - anim);
         int result = Up.replAlpha(color, (int)(v10 * 255.0F));

         int v11 = result;
         m1902(immediate, stack, v7, target, v8, v9 * 1.25F, v6, 1.4F * anim, Up.replAlpha(color, (int)(v10 * 0.45F * 255.0F)));
         m1902(immediate, stack, v7, target, v8, v9, v6, 0.55F * anim, v11);
      }
   }

   
}
