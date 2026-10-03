package dev.clutch.utils.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.render.ChinaHat;
import dev.clutch.utils.IMinecraft;

import dev.clutch.command.Command;
@Environment(EnvType.CLIENT)
public class sr extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
   private static RenderLayer chinaHatOutlineCache;
   public static RenderLayer CHINA_HAT_OUTLINE() {
      if (chinaHatOutlineCache == null) {
         chinaHatOutlineCache =  RenderLayer.of(
      "china_hat_outline",
      RenderSetup.builder(sr.CHINA_HAT_OUTLINE_PIPELINE()).translucent().expectedBufferSize(4096).build()
   );
      }
      return chinaHatOutlineCache;
   }
   private static final float PI2 = (float) (Math.PI * 2);
   private static RenderLayer chinaHatCache;
   public static RenderLayer CHINA_HAT() {
      if (chinaHatCache == null) {
         chinaHatCache =  RenderLayer.of(
      "china_hat", RenderSetup.builder(sr.CHINA_HAT_PIPELINE()).translucent().expectedBufferSize(8192).build()
   );
      }
      return chinaHatCache;
   }
   private static RenderPipeline chinaHatPipelineCache;
   public static RenderPipeline CHINA_HAT_PIPELINE() {
      if (chinaHatPipelineCache == null) {
         chinaHatPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/china_hat")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLE_FAN)
         .build()
   );
      }
      return chinaHatPipelineCache;
   }
   private static final int OUTLINE_SEGMENTS = 64;
   private static RenderPipeline chinaHatOutlinePipelineCache;
   public static RenderPipeline CHINA_HAT_OUTLINE_PIPELINE() {
      if (chinaHatOutlinePipelineCache == null) {
         chinaHatOutlinePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/china_hat_outline")
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINE_STRIP)
         .build()
   );
      }
      return chinaHatOutlinePipelineCache;
   }
   private static final int CIRCLE_SEGMENTS = 128;

   private boolean m1722(PlayerEntityRenderState state, MinecraftClient EventItemUse) {
      try {
         if (state.id == IMinecraft.EventItemUse.player.getId()) {
            return true;
         }
      } catch (Exception v8) {
      }

      try {
         if (state.playerName != null) {
            Text result = IMinecraft.EventItemUse.player.getName();

            if (result != null) {
               return state.playerName.getString().equals(IMinecraft.EventItemUse.player.getName().getString());
            }
         }
      } catch (Exception v7) {
      }

      return false;
   }

   private void m1724(MatrixStack stack, VertexConsumerProvider provider, ChinaHat chinaHat) {
      VertexConsumer v4 = provider.getBuffer(CHINA_HAT_OUTLINE());
      Matrix4f v5 = stack.peek().getPositionMatrix();
      float v6 = 0.55F;
      float v7 = 5.0F;
      int v8 = 255;

      for (int v9 = 0; v9 <= 64; v9++) {
         int v10 = this.m1725(v9 * 2, 128, chinaHat, v7);
         v10 = Up.replAlpha(v10, v8);
         float v11 = (float)v9 * (float) (Math.PI * 2) / 64.0F;

         float v12 = -MathHelper.sin((double)v11) * v6;
         float v13 = MathHelper.cos((double)v11) * v6;
         v4.vertex(v5, v12, 0.0F, v13).color(v10);
      }
   }

   private int m1725(int index, int size, ChinaHat chinaHat, float animSpeed) {
      long v5 = System.currentTimeMillis();
      float v7 = (float)v5 / (1000.0F / animSpeed) % (float)size;

      float result = (float)index;

      result *= 360.0F / (float)size;

      return Up.fade((int)(result + v7 * (360.0F / (float)size)));
   }

   private void m1723(MatrixStack stack, VertexConsumerProvider provider, ChinaHat chinaHat) {
      VertexConsumer v4 = provider.getBuffer(CHINA_HAT());
      Matrix4f v5 = stack.peek().getPositionMatrix();
      float v6 = 0.55F;
      float v7 = 0.31F;
      int v8 = 200;
      float v9 = 5.0F;
      int v10 = this.m1725(0, 128, chinaHat, v9);
      v10 = Up.replAlpha(v10, v8);
      v4.vertex(v5, 0.0F, v7, 0.0F).color(v10);

      for (int v11 = 0; v11 <= 128; v11++) {
         int v12 = this.m1725(v11, 128, chinaHat, v9);
         v12 = Up.replAlpha(v12, v8);
         float v13 = (float)v11 * (float) (Math.PI * 2) / 128.0F;
         float v14 = -MathHelper.sin((double)v13) * v6;
         float v15 = MathHelper.cos((double)v13) * v6;
         v4.vertex(v5, v14, 0.0F, v15).color(v12);
      }

      for (int v19 = 128; v19 >= 0; v19--) {
         int v21 = this.m1725(v19, 128, chinaHat, v9);
         v21 = Up.replAlpha(v21, v8);
         float v23 = (float)v19 * (float) (Math.PI * 2) / 128.0F;
         float v24 = -MathHelper.sin((double)v23) * v6;
         float v25 = MathHelper.cos((double)v23) * v6;
         v4.vertex(v5, v24, 0.0F, v25).color(v21);
         
      }

      v4.vertex(v5, 0.0F, v7, 0.0F).color(v10);
   }

   public void render(MatrixStack matrixStack, OrderedRenderCommandQueue queue, int light, PlayerEntityRenderState state, float limbAngle, float limbDistance) {
      MinecraftClient v7 = MinecraftClient.getInstance();
      ChinaHat v8 = ChinaHat.getInstance();
      if (v8 != null && v8.isEnabled()) {
         if (v7.player != null) {
            boolean v9 = this.m1722(state, v7);
            boolean v10 = this.m1721(state);
            if (v9 || v10) {
               if (v9) {
                  boolean result = v7.options.getPerspective().isFirstPerson();

                  if (result) {
                     return;
                  }
               }

               matrixStack.push();
               ((PlayerEntityModel)this.getContextModel()).head.applyTransform(matrixStack);
               Quaternionf v15 = RotationAxis.POSITIVE_Z.rotationDegrees(180.0F);

               matrixStack.multiply(v15);
               matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F));

               matrixStack.translate(0.0F, 0.5F, 0.0F);
               Immediate v11 = v7.getBufferBuilders().getEntityVertexConsumers();
               this.m1723(matrixStack, v11, v8);
               this.m1724(matrixStack, v11, v8);
               v11.draw();
               matrixStack.pop();
            }
         }
      }
   }

   private boolean m1721(PlayerEntityRenderState state) {
      try {
         MinecraftClient v2 = MinecraftClient.getInstance();
         if (v2.world == null) {
            return false;
         }

         Entity v3 = v2.world.getEntityById(state.id);

         if (v3 instanceof PlayerEntity v4) {
            return Client.get().friendManager().isFriend(v4.getName().getString());
         }
      } catch (Exception v6) {
      }

      return false;
   }

   public sr(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
      super(context);
   }

   
}
