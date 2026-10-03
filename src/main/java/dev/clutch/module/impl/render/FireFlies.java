package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Fire Flies",
   desc = "Fireflies around the player",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class FireFlies extends Module {
   public ModeSetting colorMode = new ModeSetting(this, "Color", "Europe", "Custom", "Theme");
   private static RenderPipeline flyPipelineCache;
   private static RenderPipeline FLY_PIPELINE() {
      if (flyPipelineCache == null) {
         flyPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(Identifier.of("mytheria", "pipeline/fireflies"))
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
      }
      return flyPipelineCache;
   }
   private static final long MAX_PART_ALIVE_TIME = 5500L;
   private static RenderPipeline sparkPipelineCache;
   private static RenderPipeline SPARK_PIPELINE() {
      if (sparkPipelineCache == null) {
         sparkPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(Identifier.of("mytheria", "pipeline/fireflies_spark"))
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .build()
   );
      }
      return sparkPipelineCache;
   }
   private static final Identifier FIRE_PART_TEX = Identifier.of(
      "client", "textures/particles/circle.png"
   );
   private static RenderLayer flyLayerCache;
   private static RenderLayer FLY_LAYER() {
      if (flyLayerCache == null) {
         flyLayerCache =  RenderLayer.of(
      "mytheria_fireflies",
      RenderSetup.builder(FLY_PIPELINE()).texture("Sampler0", FIRE_PART_TEX).translucent().expectedBufferSize(8192).build()
   );
      }
      return flyLayerCache;
   }
   private static RenderLayer sparkLayerCache;
   private static RenderLayer SPARK_LAYER() {
      if (sparkLayerCache == null) {
         sparkLayerCache =  RenderLayer.of(
      "mytheria_fireflies_spark",
      RenderSetup.builder(SPARK_PIPELINE()).translucent().expectedBufferSize(16384).build()
   );
      }
      return sparkLayerCache;
   }
   private static final Identifier BLOOM_TEX = Identifier.of("client", "textures/particles/glow.png");
   private static final Identifier SPARK_GLOW_TEX = Identifier.of(
      "client", "textures/particles/glow.png"
   );
   private static RenderLayer bloomLayerCache;
   private static RenderLayer BLOOM_LAYER() {
      if (bloomLayerCache == null) {
         bloomLayerCache =  RenderLayer.of(
      "mytheria_fireflies_bloom",
      RenderSetup.builder(FLY_PIPELINE()).texture("Sampler0", BLOOM_TEX).translucent().expectedBufferSize(8192).build()
   );
      }
      return bloomLayerCache;
   }
   private static RenderPipeline trailPipelineCache;
   private static RenderPipeline TRAIL_PIPELINE() {
      if (trailPipelineCache == null) {
         trailPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(Identifier.of("mytheria", "pipeline/fireflies_trail"))
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .build()
   );
      }
      return trailPipelineCache;
   }
   private static RenderLayer sparkGlowLayerCache;
   private static RenderLayer SPARK_GLOW_LAYER() {
      if (sparkGlowLayerCache == null) {
         sparkGlowLayerCache =  RenderLayer.of(
      "mytheria_fireflies_spark_glow",
      RenderSetup.builder(FLY_PIPELINE()).texture("Sampler0", SPARK_GLOW_TEX).translucent().expectedBufferSize(8192).build()
   );
      }
      return sparkGlowLayerCache;
   }
   public BooleanSetting darkImprint;
   private static RenderLayer trailLayerCache;
   private static RenderLayer TRAIL_LAYER() {
      if (trailLayerCache == null) {
         trailLayerCache =  RenderLayer.of(
      "mytheria_fireflies_trail",
      RenderSetup.builder(TRAIL_PIPELINE()).translucent().expectedBufferSize(16384).build()
   );
      }
      return trailLayerCache;
   }
   private final List<Fj> f653;
   public Tf pickColor = new Tf(this, "Custom color", Up.getColor(255, 70, 0, 255))
      .setVisible(() -> {
         Boolean result = this.colorMode.is("Custom");

         return result;
      });
   public BooleanSetting lighting;
   public SliderSetting spawnDelay;

   private void m720(VertexConsumer consumer, Matrix4f matrix, Fj part, Vec3d cameraPos) {
      if (part.trailParts.size() >= 2) {
         int v5 = m728(part.color, m727(part.color) * part.getAlphaPC());
         if (this.darkImprint.getValue()) {
            v5 = m730(v5, 0.3F);
         }

         double v6 = EventItemUse.player.squaredDistanceTo(part.pos.x, part.pos.y + 1.6, part.pos.z);
         float v8 = MathHelper.clamp(1.0F - ((float)Math.sqrt(v6) - 3.0F) / 20.0F, 0.0F, 1.0F);
         float v9 = 0.012F * v8 + 1.0E-4F;
         int v10 = part.trailParts.size();
         int v11 = 0;

         while (true) {
            int temp1 = v10 - 1;

            if (v11 >= temp1) {
               return;
            }

            Hj v12 = part.trailParts.get(v11);
            Hj v13 = part.trailParts.get(v11 + 1);
            float v14 = (float)v11 / (float)v10;
            float v15 = (float)(v11 + 1) / (float)v10;

            int v16 = this.m721(v5, part.getAlphaPC(), v14);
            int v17 = this.m721(v5, part.getAlphaPC(), v15);

            this.m722(consumer, matrix, v12, v13, cameraPos, v9, v16, v17);
            v11++;
         }
      }
   }

   private void m724(VertexConsumer consumer, Matrix4f matrix, Vec3d pos, Vec3d cameraPos, Vector3f right, Vector3f up, float half, int color) {
      float v9 = (float)(pos.x - cameraPos.x);
      float v10 = (float)(pos.y - cameraPos.y);
      float v11 = (float)(pos.z - cameraPos.z);
      float v12 = right.x * half;
      float v13 = right.y * half;
      float v14 = right.z * half;
      float v15 = up.x * half;
      float v16 = up.y * half;
      float v17 = up.z * half;
      this.m726(consumer, matrix, v9 - v12 - v15, v10 - v13 - v16, v11 - v14 - v17, color);

      this.m726(consumer, matrix, v9 - v12 + v15, v10 - v13 + v16, v11 - v14 + v17, color);
      this.m726(consumer, matrix, v9 + v12 + v15, v10 + v13 + v16, v11 + v14 + v17, color);
      float temp3 = v9 + v12;

      this.m726(consumer, matrix, temp3 - v15, v10 + v13 - v16, v11 + v14 - v17, color);
   }

   private static float m733(float t) {
      float result = 2.0F * t;

      float v1 = result - 1.0F;
      return 1.0F - v1 * v1;
   }

   private int m719() {

      if (this.colorMode.is("Europe")) {
         return Color.getHSBColor((float)Math.random(), 1.0F, 1.0F).getRGB();
      } else if (this.colorMode.is("Theme")) {
         return Up.client();
      } else {
         int result = this.pickColor.getValue();

         return result;
      }
   }

   private void m723(VertexConsumer consumer, Matrix4f matrix, Fj part, Vec3d cameraPos, Vector3f right, Vector3f up, float pTicks) {
      if (part.sparkParts.size() >= 2) {

         double v8 = EventItemUse.player.squaredDistanceTo(part.pos.x, part.pos.y + 1.6, part.pos.z);

         float v10 = 0.25F + 5.0F * MathHelper.clamp(1.0F - ((float)Math.sqrt(v8) - 3.0F) / 10.0F, 0.0F, 1.0F);
         float v11 = v10 * 0.0012F;
         float v12 = part.getAlphaPC();

         for (Gj v14 : part.sparkParts) {
            float v15 = (float)v14.timePC();
            int v16 = m731(-1, part.color, v15);
            v16 = m728(v16, m727(part.color) * v12 * (1.0F - v15 * v15 * v15));
            Vec3d v17 = new Vec3d(v14.getRenderPosX(pTicks), v14.getRenderPosY(pTicks), v14.getRenderPosZ(pTicks));
            this.m724(consumer, matrix, v17, cameraPos, right, up, v11, v16);
         }
      }
   }

   private boolean m716(double x, double y, double z) {
      ClientWorld result = EventItemUse.world;

      BlockPos temp1 = BlockPos.ofFloored(x, y, z);

      BlockState v7 = result.getBlockState(temp1);
      if (!v7.isAir()) {

         if (v7.getFluidState().isEmpty() && !v7.isReplaceable()) {
            return true;
         }
      }

      return false;
   }

   private static float m729(int color) {
      int result = color >> 16;
      int temp1 = 255;

      result &= temp1;
      temp1 = color >> 8 & 255;
      int v6 = color & 255;

      float[] v1 = Color.RGBtoHSB(result, temp1, v6, null);
      return v1[2];
   }

   private void m722(VertexConsumer consumer, Matrix4f matrix, Hj a, Hj b, Vec3d cameraPos, float halfWidth, int c1, int c2) {
      float v9 = (float)(a.x - cameraPos.x);
      float v10 = (float)(a.y - cameraPos.y);
      float result = (float)(a.z - cameraPos.z);

      float v11 = result;
      float v12 = (float)(b.x - cameraPos.x);
      float v13 = (float)(b.y - cameraPos.y);
      float v14 = (float)(b.z - cameraPos.z);
      float v15 = v12 - v9;
      float v16 = v13 - v10;
      float v17 = v14 - v11;
      float v18 = v10 * v17 - v11 * v16;
      float v19 = v11 * v15 - v9 * v17;
      float v20 = v9 * v16 - v10 * v15;
      float v21 = (float)Math.sqrt((double)(v18 * v18 + v19 * v19 + v20 * v20));
      if (!(v21 < 1.0E-6F)) {
         v18 = v18 / v21 * halfWidth;
         v19 = v19 / v21 * halfWidth;
         v20 = v20 / v21 * halfWidth;
         this.m726(consumer, matrix, v9 - v18, v10 - v19, v11 - v20, c1);
         this.m726(consumer, matrix, v9 + v18, v10 + v19, v11 + v20, c1);
         this.m726(consumer, matrix, v12 + v18, v13 + v19, v14 + v20, c2);
         this.m726(consumer, matrix, v12 - v18, v13 - v19, v14 - v20, c2);
      }
   }

   private static float m727(int color) {

      return (float)(color >>> 24 & 255);
   }

   private void m725(VertexConsumer consumer, Matrix4f matrix, Vec3d pos, Vec3d cameraPos, Vector3f right, Vector3f up, float half, int color) {
      float v9 = (float)(pos.x - cameraPos.x);
      float v10 = (float)(pos.y - cameraPos.y);
      float v11 = (float)(pos.z - cameraPos.z);
      float v12 = right.x * half;
      float v13 = right.y * half;
      float v14 = right.z * half;
      float v15 = up.x * half;
      float v16 = up.y * half;
      float v17 = up.z * half;
      float v18 = (float)(color >> 16 & 255) / 255.0F;
      float v19 = (float)(color >> 8 & 255) / 255.0F;
      float v20 = (float)(color & 255) / 255.0F;
      float v21 = (float)(color >>> 24 & 255) / 255.0F;
      float temp2 = v9 - v12;

      consumer.vertex(matrix, temp2 - v15, v10 - v13 - v16, v11 - v14 - v17)
         .texture(0.0F, 0.0F)
         .color(v18, v19, v20, v21);
      consumer.vertex(matrix, v9 - v12 + v15, v10 - v13 + v16, v11 - v14 + v17)
         .texture(0.0F, 1.0F)
         .color(v18, v19, v20, v21);
      consumer.vertex(matrix, v9 + v12 + v15, v10 + v13 + v16, v11 + v14 + v17)
         .texture(1.0F, 1.0F)
         .color(v18, v19, v20, v21);
      consumer.vertex(matrix, v9 + v12 - v15, v10 + v13 - v16, v11 + v14 - v17)
         .texture(1.0F, 0.0F)
         .color(v18, v19, v20, v21);
   }

   private void m719(VertexConsumer consumer, Matrix4f matrix, Fj part, Vec3d cameraPos, Vector3f right, Vector3f up, float pTicks, boolean bloomPass) {
      float v9 = part.getAlphaPC();
      float v21;
      int result = (v21 = v9 - 0.004F) == 0.0F ? 0 : (v21 < 0.0F ? -1 : 1);

      if (result > 0) {
         int v10 = m728(part.color, m727(part.color) * v9);
         float v11 = m729(v10);
         float v19 = m727(v10) / 255.0F;

         int v12 = m732(v10, v19 * v11 * 0.3F);
         Vec3d v13 = part.getRenderPosVec(pTicks);
         float v14 = 0.04F * v9;
         if (bloomPass) {
            v12 = m728(v12, m727(v12) * 0.3F);
            float v18 = v14 * 5.0F;

            v14 = v18;
         }

         this.m725(consumer, matrix, v13, cameraPos, right, up, v14, v12);
      }
   }

   private Vec3d m715(double rangeXZ, double rangeY) {
      Vec3d result = EventItemUse.player.getEntityPos();
      double temp1 = (double)m713(-rangeXZ, rangeXZ);
      double temp2 = -rangeY;

      return result.add(temp1, (double)m713(temp2 / 3.0, rangeY), (double)m713(-rangeXZ, rangeXZ));
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (EventItemUse.player.age == 1) {
            this.f653.forEach(Fj::setToRemove);
         }

         this.f653.forEach(Fj::updatePart);
         this.f653.removeIf(Fj::isToRemove);
         int result = EventItemUse.player.age;
         Float v5 = this.spawnDelay.getValue();

         if (result % (v5.intValue() + 1) == 0) {
// NOTE: original called missing this.m712(); m719 is the spawn-color picker (same signature/role)
            this.f653.add(new Fj(this.m714(10.0, 4.0), 5500.0F, this.m719()));
            this.f653.add(new Fj(this.m714(6.0, 5.0), 5500.0F, this.m719()));
         }
      }
   }

   private boolean m717(Fj part, Vec3d cameraPos, Vector3f forward) {
      float v4 = (float)(part.pos.x - cameraPos.x);
      float v5 = (float)(part.pos.y - cameraPos.y);
      float v6 = (float)(part.pos.z - cameraPos.z);
      float result = v4 * forward.x;

      return result + v5 * forward.y + v6 * forward.z < -2.0F;
   }

   private static int m728(int color, float alpha) {
      int result = Math.round(alpha);
      int temp2 = 255;

      int v2 = MathHelper.clamp(result, 0, temp2);
      return color & 16777215 | v2 << 24;
   }

   public FireFlies() {
      this.darkImprint = new BooleanSetting(this, "Dark trail", false);
      this.lighting = new BooleanSetting(this, "Glow", false);
      this.spawnDelay = new SliderSetting(this, "Spawn delay", 3.0F, 1.0F, 10.0F, 1.0F);
      this.f653 = new ArrayList<>();
   }

   private static int m731(int from, int To, float t) {
      t = MathHelper.clamp(t, 0.0F, 1.0F);
      int v3 = MathHelper.lerp(t, from >> 16 & 255, To >> 16 & 255);
      int temp1 = from >> 8 & 255;

      int v4 = MathHelper.lerp(t, temp1, To >> 8 & 255);
      int v5 = MathHelper.lerp(t, from & 255, To & 255);
      int v6 = MathHelper.lerp(
         t, from >>> 24 & 255, To >>> 24 & 255
      );
      return v6 << 24 | v3 << 16 | v4 << 8 | v5;
   }

   private void m718(VertexConsumer consumer, Matrix4f matrix, Fj part, Vec3d cameraPos, Vector3f right, Vector3f up, float pTicks) {
      if (!part.sparkParts.isEmpty()) {
         double v8 = EventItemUse.player.squaredDistanceTo(part.pos.x, part.pos.y + 1.6, part.pos.z);
         float v10 = 0.035F + 0.02F * MathHelper.clamp(1.0F - ((float)Math.sqrt(v8) - 3.0F) / 10.0F, 0.0F, 1.0F);

         for (Gj v12 : part.sparkParts) {
            float v13 = (float)v12.timePC();
            int result = part.color;
            float temp1 = m727(part.color);

            int v14 = m728(result, temp1 * (1.0F - v13) * 0.3F);
            Vec3d v18 = new Vec3d(v12.getRenderPosX(pTicks), v12.getRenderPosY(pTicks), v12.getRenderPosZ(pTicks));
            Vec3d v15 = v18;
            this.m725(consumer, matrix, v15, cameraPos, right, up, v10 * (1.4F - v13), v14);
         }
      }
   }

   private static int m732(int color, float t) {
      int v2 = color >>> 24 & 255;

      float temp2 = MathHelper.clamp(t, 0.0F, 1.0F);

      int v3 = m731(color, -1, temp2);
      return v3 & 16777215 | v2 << 24;
   }

   @Override
   protected void onDisable() {
      super.onDisable();

      this.f653.clear();
   }

   private static int m730(int color, float factor) {
      int v2 = (int)((float)(color >> 16 & 255) * factor);
      int result = color >> 8;

      int v3 = (int)((float)(result & 255) * factor);
      int v4 = (int)((float)(color & 255) * factor);

      result = color & -16777216;

      return result | v2 << 16 | v3 << 8 | v4;
   }

   @EventTarget
   public void onRender(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null && !this.f653.isEmpty()) {
         float v2 = e.getTickDelta();
         Vec3d v3 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         Quaternionf v4 = EventItemUse.gameRenderer.getCamera().getRotation();
         Vector3f v5 = v4.transform(new Vector3f(1.0F, 0.0F, 0.0F));

         Vector3f v6 = v4.transform(new Vector3f(0.0F, 1.0F, 0.0F));
         Vector3f v7 = v4.transform(new Vector3f(0.0F, 0.0F, -1.0F));
         MatrixStack v8 = e.getMatrixStack();
         Matrix4f v9 = v8.peek().getPositionMatrix();
         Immediate v10 = EventItemUse.getBufferBuilders().getEntityVertexConsumers();
         VertexConsumer v11 = v10.getBuffer(TRAIL_LAYER());

         for (Fj v13 : this.f653) {
            if (!this.m717(v13, v3, v7)) {
               this.m720(v11, v9, v13, v3);
            }
         }

         v10.draw(TRAIL_LAYER());
         if (this.lighting.getValue()) {
            VertexConsumer v19 = v10.getBuffer(SPARK_GLOW_LAYER());

            for (Fj v14 : this.f653) {

               if (!this.m717(v14, v3, v7)) {
                  this.m718(v19, v9, v14, v3, v5, v6, v2);
               }
            }

            v10.draw(SPARK_GLOW_LAYER());
         }

         VertexConsumer v20 = v10.getBuffer(SPARK_LAYER());

         for (Fj v24 : this.f653) {
            if (!this.m717(v24, v3, v7)) {
               this.m723(v20, v9, v24, v3, v5, v6, v2);
            }
         }

         v10.draw(SPARK_LAYER());
         VertexConsumer v23 = v10.getBuffer(FLY_LAYER());

         for (Fj v15 : this.f653) {
            if (!this.m717(v15, v3, v7)) {
               this.m719(v23, v9, v15, v3, v5, v6, v2, false);
            }
         }

         v10.draw(FLY_LAYER());
         if (this.lighting.getValue()) {
            VertexConsumer v26 = v10.getBuffer(BLOOM_LAYER());

            for (Fj v16 : this.f653) {
               if (!this.m717(v16, v3, v7)) {
                  this.m719(v26, v9, v16, v3, v5, v6, v2, true);
               }
            }

            v10.draw(BLOOM_LAYER());
         }
      }
   }

   private Vec3d m714(double rangeXZ, double rangeY) {
      Vec3d v5 = this.m715(rangeXZ, rangeY);

      for (int v6 = 0; v6 < 30; v6++) {
         double v7 = v5.x - EventItemUse.player.getX();
         double v9 = v5.z - EventItemUse.player.getZ();

         if (!this.m716(v5.x, v5.y, v5.z)) {
            if (!(Math.sqrt(v7 * v7 + v9 * v9) < rangeXZ / 3.0)) {
               continue;
            }

            
         }

         v5 = this.m715(rangeXZ, rangeY);
      }

      return v5;
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {
      this.f653.clear();
      
   }

   private static float m713(double min, double max) {
      ThreadLocalRandom result = ThreadLocalRandom.current();
      double temp2 = Math.max(max, min + 1.0E-6);

      return (float)result.nextDouble(min, temp2);
   }

   private int m721(int baseColor, float alphaPC, float sizePC) {
      float v4 = m733(sizePC);

      float temp1 = m727(baseColor);

      int v5 = m728(baseColor, temp1 * alphaPC * v4);
      return m732(v5, m727(v5) / 255.0F * m729(v5) * 0.25F * sizePC);
   }

   private void m726(VertexConsumer consumer, Matrix4f matrix, float x, float y, float z, int color) {
      VertexConsumer result = consumer.vertex(matrix, x, y, z);
      float temp1 = (float)(color >> 16 & 255) / 255.0F;
      float temp2 = (float)(color >> 8 & 255) / 255.0F;

      float temp3 = (float)(color & 255) / 255.0F;

      float v11 = (float)(color >>> 24 & 255);

      result.color(temp1, temp2, temp3, v11 / 255.0F);
   }

   @Environment(EnvType.CLIENT)
   private class Fj {
      final List<Hj> trailParts = new ArrayList<>();
      float moveYaw;
      final int color;
      Vec3d pos;
      float alphaAnim;
      float yMotion;
      float alphaTarget;
      int msChangeSideRate;
      boolean toRemove;
      final List<Gj> sparkParts = new ArrayList<>();
      final long startTime;
      final float maxAlive;
      Vec3d prevPos;
      long rateTimer;
      float moveYawSet;
      float speed;

      float getTimePC() {
         return MathHelper.clamp((float)(System.currentTimeMillis() - this.startTime) / this.maxAlive, 0.0F, 1.0F);
      }

      void updatePart() {
         this.alphaAnim = this.alphaAnim + MathHelper.clamp(this.alphaTarget - this.alphaAnim, -0.02F, 0.02F) * 2.0F;
         this.alphaAnim = MathHelper.clamp(this.alphaAnim, 0.0F, 1.0F);
         if (System.currentTimeMillis() - this.rateTimer >= (long)this.msChangeSideRate) {
            this.msChangeSideRate = this.getMsChangeSideRate();
            this.rateTimer = System.currentTimeMillis();
            this.moveYawSet = m713(0.0, 360.0);
         }

         this.moveYaw = MathHelper.lerp(0.065F, this.moveYaw, this.moveYawSet);
         this.speed /= 1.005F;
         float result = -MathHelper.sin((double)((float)Math.toRadians((double)this.moveYaw))) * this.speed;

         float v1 = result;

         float v2 = MathHelper.cos((double)((float)Math.toRadians((double)this.moveYaw))) * this.speed;
         this.prevPos = this.pos;
         float v3 = 0.1F;
         boolean v4 = !EventItemUse
            .world
            .isSpaceEmpty(
               new Box(
                  this.pos.x - (double)(v3 / 2.0F),
                  this.pos.y,
                  this.pos.z - (double)(v3 / 2.0F),
                  this.pos.x + (double)(v3 / 2.0F),
                  this.pos.y + (double)v3,
                  this.pos.z + (double)(v3 / 2.0F)
               )
            );
         float v5 = v4 ? 0.3F : 1.0F;
         this.yMotion /= 1.02F;
         this.pos = this.pos.add((double)(v1 / v5), (double)(this.yMotion / v5), (double)(v2 / v5));
         if (this.getTimePC() >= 1.0F) {
            this.alphaTarget = 0.0F;
            if (this.getAlphaPC() < 0.004F) {
               this.setToRemove();
            }
         }

         this.trailParts.add(new Hj(this, 500));
         this.trailParts.removeIf(Hj::toRemove);

         for (int v6 = 0; v6 < 2; v6++) {
            this.sparkParts.add(new Gj(this, 600));
         }

         this.sparkParts.forEach(Gj::motionSparkProcess);
         this.sparkParts.removeIf(Gj::toRemove);
      }

      boolean isToRemove() {

         return this.toRemove;
      }

      float getAlphaPC() {

         return this.alphaAnim;
      }

      void setToRemove() {
         this.toRemove = true;
      }

      Vec3d getRenderPosVec(float pTicks) {
         double temp1 = -(this.prevPos.x - this.pos.x) * (double)pTicks;

         return this.pos
            .add(
               temp1, -(this.prevPos.y - this.pos.y) * (double)pTicks, -(this.prevPos.z - this.pos.z) * (double)pTicks
            );
      }

      int getMsChangeSideRate() {
         float result = m713(300.5, 900.5);

         return (int)result;
      }

      Fj(Vec3d pos, float maxAlive, int color) {
         this.alphaAnim = 0.0F;
         this.alphaTarget = 1.0F;
         this.msChangeSideRate = this.getMsChangeSideRate();
         this.moveYawSet = m713(0.0, 360.0);
         this.speed = m713(0.08, 0.175);
         this.yMotion = m713(-0.075, 0.1);
         this.moveYaw = this.moveYawSet;
         this.startTime = System.currentTimeMillis();
         this.rateTimer = this.startTime;
         this.color = color;
         this.pos = pos;
         this.prevPos = pos;
         this.maxAlive = maxAlive;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static class Gj {
      double posZ;
      double speed = Math.random() / 50.0;
      double posX;
      final float radianPitch;
      final float radianYaw = (float)Math.random() * 360.0F;
      double prevPosZ;
      final int maxTime;
      double prevPosX;
      final long startTime;
      double posY;
      double prevPosY;

      void motionSparkProcess() {
         float v1 = (float)Math.toRadians((double)this.radianYaw);
         this.prevPosX = this.posX;
         this.prevPosY = this.posY;
         this.prevPosZ = this.posZ;
         this.posX = this.posX + (double)MathHelper.sin((double)v1) * this.speed;
         double temp1 = this.posY;
         float temp2 = (float)Math.toRadians((double)(this.radianPitch - 90.0F));

         this.posY = temp1 + (double)MathHelper.cos((double)temp2) * this.speed;

         this.posZ = this.posZ + (double)MathHelper.cos((double)v1) * this.speed;
         this.speed /= 1.2;
      }

      double getRenderPosZ(float pTicks) {
         double temp1 = this.posZ - this.prevPosZ;
         double temp2 = (double)pTicks;

         return this.prevPosZ + temp1 * temp2;
      }

      Gj(Fj part, int maxTime) {
         this.radianPitch = -45.0F + (float)Math.random() * 90.0F;
         this.startTime = System.currentTimeMillis();
         this.maxTime = maxTime;
         this.posX = part.pos.x;
         this.posY = part.pos.y;
         this.posZ = part.pos.z;
         this.prevPosX = this.posX;
         this.prevPosY = this.posY;
         this.prevPosZ = this.posZ;
      }

      double getRenderPosY(float pTicks) {

         return this.prevPosY + (this.posY - this.prevPosY) * (double)pTicks;
      }

      double getRenderPosX(float pTicks) {

         double v5 = this.posX - this.prevPosX;

         return this.prevPosX + v5 * (double)pTicks;
      }

      boolean toRemove() {
         double result = this.timePC();

         return result >= 1.0;
      }

      double timePC() {
         double result = (double)MathHelper.clamp((float)(System.currentTimeMillis() - this.startTime) / (float)this.maxTime, 0.0F, 1.0F);

         return result;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static class Hj {
      final double x;
      final long startTime = System.currentTimeMillis();
      final double y;
      final double z;
      final int maxTime;

      Hj(Fj part, int maxTime) {
         this.maxTime = maxTime;
         this.x = part.pos.x;
         this.y = part.pos.y;
         this.z = part.pos.z;
      }

      boolean toRemove() {
         long v3;
         int result = (v3 = System.currentTimeMillis() - this.startTime - (long)this.maxTime) == 0L ? 0 : (v3 < 0L ? -1 : 1);
         return result >= 0;
      }

      
   }
}
