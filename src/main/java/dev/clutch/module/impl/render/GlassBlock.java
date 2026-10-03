package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Collections;
import java.util.List;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.bs;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Glass Block",
   category = Category.RENDER,
   desc = "Makes the targeted block glassy"
)
@Environment(EnvType.CLIENT)
public class GlassBlock extends Module {
   private static GlassBlock instance;
   public SliderSetting blurRadius;
   public SliderSetting tintIntensity;
   private BlockPos f668;
   public SliderSetting edgeGlowIntensity;
   private Vec3d f669;
   public BooleanSetting shimmer;
   public BooleanSetting enableEdgeGlow;
   public BooleanSetting enableTint;
   private Vec3d f670;
   private final Animation f665;
   public BooleanSetting enableBlur = new BooleanSetting(this, "Blur", true);
   private final Animation f666;
   private static RenderLayer maskLayerCache;
   private static RenderLayer MASK_LAYER() {
      if (maskLayerCache == null) {
         maskLayerCache =  RenderLayer.of(
      "glass_block_mask",
      RenderSetup.builder(GlassBlock.MASK_PIPELINE()).expectedBufferSize(4096).build()
   );
      }
      return maskLayerCache;
   }
   private static RenderPipeline maskPipelineCache;
   private static RenderPipeline MASK_PIPELINE() {
      if (maskPipelineCache == null) {
         maskPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "glass_block_mask"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
      }
      return maskPipelineCache;
   }
   public SliderSetting blurIterations;
   public SliderSetting saturation;
   public SliderSetting shimmerWidth;
   public Tf tintColor;
   private List<Box> f671;
   public SliderSetting shimmerPeriod;
   private BlockPos f667;
   public SliderSetting moveSpeed;
   private final BufferAllocator f664;

   @Generated
   public Animation getMoveAnimation() {

      return this.f665;
   }

   @Generated
   public BufferAllocator getAllocator() {

      return this.f664;
   }

   public GlassBlock() {
      this.blurRadius = new SliderSetting(this, "Blur strength", 2.5F, 1.0F, 5.0F, 0.1F).setVisible(() -> {
         Boolean result = this.enableBlur.getValue();

         return result;
      });
      this.blurIterations = new SliderSetting(this, "Quality", 3.0F, 1.0F, 5.0F, 1.0F).setVisible(() -> {

         return this.enableBlur.getValue();
      });
      this.saturation = new SliderSetting(this, "Saturation", 0.0F, 0.0F, 2.0F, 0.1F).setVisible(() -> {

         return this.enableBlur.getValue();
      });
      this.enableTint = new BooleanSetting(this, "Tint", false);
      this.tintIntensity = new SliderSetting(this, "Tint strength", 0.2F, 0.0F, 0.5F, 0.01F).setVisible(() -> {
         boolean result = this.enableBlur.getValue();

         return result && this.enableTint.getValue();
      });
      this.tintColor = new Tf(this, "Tint color", -16711681)
         .setVisible(() -> this.enableTint.getValue());
      this.enableEdgeGlow = new BooleanSetting(this, "Edge Glow", true);
      this.edgeGlowIntensity = new SliderSetting(this, "Glow strength", 0.2F, 0.0F, 1.0F, 0.01F)
         .setVisible(() -> {
            Boolean result = this.enableEdgeGlow.getValue();

            return result;
         });
      this.shimmer = new BooleanSetting(this, "Shimmer", true).setVisible(() -> {

         return this.enableEdgeGlow.getValue();
      });
      this.shimmerWidth = new SliderSetting(this, "Shimmer Width", 0.04F, 0.01F, 0.15F, 0.01F).setVisible(() -> {
         if (this.enableEdgeGlow.getValue()) {

            if (this.shimmer.getValue()) {
               return true;
            }
         }

         return false;
      });
      this.shimmerPeriod = new SliderSetting(this, "Shimmer Period", 5.0F, 1.0F, 15.0F, 0.5F).setVisible(() -> {

         return this.enableEdgeGlow.getValue() && this.shimmer.getValue();
      });
      this.moveSpeed = new SliderSetting(this, "Movement speed", 0.18F, 0.05F, 0.6F, 0.01F);
      this.f664 = new BufferAllocator(16384);
      this.f665 = new Animation();
      this.f666 = new Animation();
      this.f669 = Vec3d.ZERO;
      this.f670 = Vec3d.ZERO;
      this.f671 = Collections.emptyList();
      instance = this;
   }

   @Generated
   public SliderSetting getShimmerPeriod() {
      return this.shimmerPeriod;
   }

   @Generated
   public Vec3d getFromOrigin() {
      return this.f669;
   }

   private void m742() {
      BlockPos v1 = this.m743();
      if (v1 != null) {
         BlockState v2 = EventItemUse.world.getBlockState(v1);
         VoxelShape v3 = v2.getOutlineShape(EventItemUse.world, v1);
         if (v3.isEmpty()) {

            v3 = v2.getCollisionShape(EventItemUse.world, v1);
         }

         List v4 = v3.isEmpty() ? Collections.singletonList(new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)) : v3.getBoundingBoxes();
         this.f671 = v4;
      }

      if (v1 == null) {
         this.f667 = null;
         this.f666.run(0.0, (double)this.moveSpeed.getValue().floatValue(), ap.QUAD_OUT, true);
      } else {
         if (!v1.equals(this.f667)) {
            this.f669 = this.f668 == null ? Vec3d.of(v1) : this.m744();
            this.f670 = Vec3d.of(v1);
            this.f667 = v1;
            this.f668 = v1;
            this.f665.set(0.0);
            this.f665.run(1.0, (double)this.moveSpeed.getValue().floatValue(), ap.QUAD_OUT);
         }

         this.f666.run(1.0, (double)(this.moveSpeed.getValue() * 0.75F), ap.QUAD_OUT, true);
      }
   }

   @Generated
   public SliderSetting getEdgeGlowIntensity() {

      return this.edgeGlowIntensity;
   }

   private Vec3d m744() {
      float v1 = this.f665.get();
      double temp2 = this.f669.x + (this.f670.x - this.f669.x) * (double)v1;
      double temp3 = this.f669.y + (this.f670.y - this.f669.y) * (double)v1;

      double v5 = (this.f670.z - this.f669.z) * (double)v1;

      Vec3d result = new Vec3d(temp2, temp3, this.f669.z + v5);
      return result;
   }

   private void m746() {
      bs v1 = bs.getInstance();
      v1.setBlurEnabled(this.enableBlur.getValue());
      v1.setBlurRadius(this.blurRadius.getValue());
      v1.setBlurIterations(this.blurIterations.getValue().intValue());
      v1.setSaturation(this.saturation.getValue());
      v1.setReflect(true);
      if (this.enableBlur.getValue() && this.enableTint.getValue()) {
         v1.setTintColor(this.tintColor.getValue());
         v1.setTintIntensity(this.tintIntensity.getValue());
      } else {
         v1.setTintColor(0);
         v1.setTintIntensity(0.0F);
      }

      v1.setOutlineEnabled(this.enableEdgeGlow.getValue());
      if (this.enableEdgeGlow.getValue()) {
         float v2 = this.edgeGlowIntensity.getValue() * 20.0F;
         v1.setOutlineGlowStrength(v2);
         int v3 = this.enableTint.getValue() ? this.tintColor.getValue() : -1;
         v1.setOutlineColor(v3);
         v1.setShimmerEnabled(this.shimmer.getValue());
         v1.setShimmerWidth(this.shimmerWidth.getValue());
         v1.setShimmerPeriodSec(this.shimmerPeriod.getValue());
      }
   }

   @Generated
   public SliderSetting getBlurRadius() {

      return this.blurRadius;
   }

   @Generated
   public Tf getTintColor() {
      return this.tintColor;
   }

   private static void m747(VertexConsumer buffer, Matrix4f matrix, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int color) {
      float v15 = (float)minX;
      float v16 = (float)maxX;
      float v17 = (float)minY;
      float v18 = (float)maxY;
      float v19 = (float)minZ;
      float v20 = (float)maxZ;
      buffer.vertex(matrix, v15, v17, v19).color(color);
      buffer.vertex(matrix, v16, v17, v19).color(color);
      buffer.vertex(matrix, v16, v17, v20).color(color);
      buffer.vertex(matrix, v15, v17, v20).color(color);

      buffer.vertex(matrix, v15, v18, v19).color(color);
      buffer.vertex(matrix, v15, v18, v20).color(color);
      buffer.vertex(matrix, v16, v18, v20).color(color);
      VertexConsumer result = buffer.vertex(matrix, v16, v18, v19);

      result.color(color);
      buffer.vertex(matrix, v15, v17, v20).color(color);
      buffer.vertex(matrix, v16, v17, v20).color(color);
      buffer.vertex(matrix, v16, v18, v20).color(color);

      buffer.vertex(matrix, v15, v18, v20).color(color);
      buffer.vertex(matrix, v16, v17, v19).color(color);
      buffer.vertex(matrix, v15, v17, v19).color(color);
      buffer.vertex(matrix, v15, v18, v19).color(color);
      buffer.vertex(matrix, v16, v18, v19).color(color);
      buffer.vertex(matrix, v15, v17, v19).color(color);
      buffer.vertex(matrix, v15, v17, v20).color(color);
      buffer.vertex(matrix, v15, v18, v20).color(color);
      buffer.vertex(matrix, v15, v18, v19).color(color);
      buffer.vertex(matrix, v16, v17, v20).color(color);
      buffer.vertex(matrix, v16, v17, v19).color(color);
      buffer.vertex(matrix, v16, v18, v19).color(color);
      buffer.vertex(matrix, v16, v18, v20).color(color);
   }

   @Generated
   public SliderSetting getShimmerWidth() {

      return this.shimmerWidth;
   }

   @Generated
   public SliderSetting getMoveSpeed() {

      return this.moveSpeed;
   }

   @Generated
   public Vec3d getToOrigin() {
      return this.f670;
   }

   @Generated
   public List<Box> getTargetBoxes() {

      return this.f671;
   }

   @Generated
   public BooleanSetting getEnableEdgeGlow() {

      return this.enableEdgeGlow;
   }

   @Generated
   public SliderSetting getSaturation() {

      return this.saturation;
   }

   @Generated
   public BooleanSetting getShimmer() {

      return this.shimmer;
   }

   @Generated
   public Animation getAlphaAnimation() {

      return this.f666;
   }

   private void m745(EventTrace event, Vec3d origin, float alpha) {
      Immediate v4 = VertexConsumerProvider.immediate(this.f664);
      VertexConsumer v5 = v4.getBuffer(MASK_LAYER());
      Matrix4f v6 = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d v7 = EventItemUse.gameRenderer.getCamera().getCameraPos();
      int v8 = (int)(255.0F * alpha) << 24 | 16777215;

      for (Box v10 : this.f671) {

         double v11 = origin.x + v10.minX - v7.x;
         double v13 = origin.y + v10.minY - v7.y;
         double v15 = origin.z + v10.minZ - v7.z;
         double v17 = origin.x + v10.maxX - v7.x;
         double v19 = origin.y + v10.maxY - v7.y;
         double v21 = origin.z + v10.maxZ - v7.z;
         m747(v5, v6, v11, v13, v15, v17, v19, v21, v8);
      }

      v4.draw();
   }

   @Generated
   public SliderSetting getBlurIterations() {
      return this.blurIterations;
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (this.isEnabled() && EventItemUse.world != null && EventItemUse.player != null) {
         this.m742();
         this.f665.update();
         this.f666.update();
         if (!(this.f666.get() <= 0.01F)) {

            if (!this.f671.isEmpty()) {
               bs v2 = bs.getInstance();
               this.m746();
               if (!v2.captureSceneBeforeBlock()) {
                  return;
               }

               this.m745(event, this.m744(), this.f666.get());
               v2.captureSceneAfterBlock();
               v2.renderGlassEffect();
               return;
            }
         }
      }
   }

   @Generated
   public BooleanSetting getEnableBlur() {
      return this.enableBlur;
   }

   public static GlassBlock getInstance() {
      return instance;
   }

   private BlockPos m743() {
      HitResult v1 = EventItemUse.crosshairTarget;
      if (v1 instanceof BlockHitResult v2 && v1.getType() == Type.BLOCK) {
         BlockPos v3 = v2.getBlockPos();
         if (EventItemUse.world != null) {

            if (!EventItemUse.world.getBlockState(v3).isAir()) {
               return v3;
            }
         }

         return null;
      }

      return null;
   }

   @Generated
   public BlockPos getLastTargetPos() {

      return this.f668;
   }

   @Generated
   public BooleanSetting getEnableTint() {

      return this.enableTint;
   }

   @Override
   protected void onDisable() {
      bs.getInstance().setEnabled(false);

      this.f667 = null;
      this.f668 = null;
      this.f671 = Collections.emptyList();
   }

   @Override
   protected void onEnable() {
      this.f667 = null;
      this.f668 = null;
      this.f669 = Vec3d.ZERO;
      this.f670 = Vec3d.ZERO;

      this.f665.set(1.0);
      this.f666.set(0.0);
      bs v1 = bs.getInstance();
      v1.invalidate();
      v1.setEnabled(true);
      this.m746();
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      if (this.isEnabled()) {
         this.f667 = null;
         this.f668 = null;
         this.f671 = Collections.emptyList();

         bs v2 = bs.getInstance();

         v2.invalidate();
         v2.setEnabled(true);
         this.m746();
      }
   }

   @Generated
   public SliderSetting getTintIntensity() {

      return this.tintIntensity;
   }

   @Generated
   public BlockPos getTargetPos() {
      return this.f667;
   }

   
}
