package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.ls;
import dev.clutch.utils.render.gl.Jf;
import dev.clutch.utils.render.gl.Kf;
import dev.clutch.utils.render.gl.Lf;
import dev.clutch.event.impl.EventPreMotion;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Jump Circle",
   desc = "Circle under you when jumping",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class JumpCircle extends Module implements Jf {
   public Sf previewButton;
   private final ls f693;
   BufferAllocator allocator;
   public static final Function<Identifier, RenderLayer> ROMB_ESP = Util.memoize(
      texture -> {

         RenderSetup v1 = RenderSetup.builder(JumpCircle.TEXTURED_QUADS_PIPELINE())
            .texture("Sampler0", texture)
            .translucent()
            .expectedBufferSize(1536)
            .build();

         return RenderLayer.of("wtex", v1);
      }
   );
   public BooleanSetting waveEffect;
   private final List<JumpCircle.xj> f692;
   private final List<JumpCircle.wj> f691 = new ArrayList<>();
   public SliderSetting waveRadius;
   public SliderSetting waveStrength;
   private static final int QUAD_BUFFER_SIZE_BYTES = 1024;
   private static RenderPipeline texturedQuadsPipelineCache;
   private static RenderPipeline TEXTURED_QUADS_PIPELINE() {
      if (texturedQuadsPipelineCache == null) {
         texturedQuadsPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "pipeline/world/textured_quads"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return texturedQuadsPipelineCache;
   }
   public BooleanSetting glow;
   private final Lf f694;
   public SliderSetting waveTime;
   public SliderSetting size_c;

   @Override
   public void previewStop() {
      this.f691.clear();

      this.f692.clear();
   }

   public JumpCircle() {
      this.f692 = new ArrayList<>();
      this.f693 = new ls();
      this.previewButton = Lf.button(this);
      this.size_c = new SliderSetting(this, "Size", 1.0F, 0.2F, 3.0F, 0.1F);
      this.glow = new BooleanSetting(this, "Glow", true);
      this.waveEffect = new BooleanSetting(this, "Wave", true);
      this.waveStrength = new SliderSetting(this, "Wave Strength", 0.6F, 0.1F, 2.0F, 0.05F).setVisible(() -> this.waveEffect.getValue());
      this.waveRadius = new SliderSetting(this, "Wave Radius", 3.0F, 0.5F, 8.0F, 0.1F).setVisible(() -> {

         return this.waveEffect.getValue();
      });
      this.waveTime = new SliderSetting(this, "Wave Time", 600.0F, 150.0F, 2500.0F, 50.0F).setVisible(() -> {

         return this.waveEffect.getValue();
      });
      this.f694 = Lf.of(this, 3.5F, 0.0F, 2.0F);
      this.allocator = new BufferAllocator(262144);
   }

   @Override
   public void previewSpawn(Kf ctx) {
      Vec3d v2 = ctx.anchor();
      this.f691.add(new JumpCircle.wj(v2.add(0.0, 0.05, 0.0)));
      boolean result = this.waveEffect.getValue();

      if (result) {
         this.f692.add(new JumpCircle.xj(v2, System.currentTimeMillis(), this.waveTime.getValue(), this.waveStrength.getValue(), this.waveRadius.getValue()));
      }
   }

   @EventTarget
   public void onRender(EventTrace e) {
      long v2 = System.currentTimeMillis();
      this.f691.removeIf(c -> {
         long result = v2 - c.f684;

         return result > -3243504337679256979L + 3243504337679259479L;
      });
      this.f692.removeIf(w -> {

         return w.finished(v2);
      });
      if (this.f691.isEmpty()) {

         if (this.f692.isEmpty()) {
            return;
         }
      }

      MatrixStack v4 = e.getMatrixStack();
      int v5 = Up.fade(1);
      if (!this.f691.isEmpty()) {
         Immediate v6 = VertexConsumerProvider.immediate(this.allocator);

         for (JumpCircle.wj v9 : this.f691) {
            if (v2 - v9.f684 > 2627782519598974173L + -2627782519598973373L && !v9.f687) {
               v9.f685.run(0.0, 0.5, ap.SINE_OUT);
               v9.f686.run(2.0, 0.5, ap.SINE_OUT);
               v9.f687 = true;
            }

            v9.f685.update();
            v9.f686.update();
            float v10 = (float)v9.f686.getValue();
            double v11 = v9.f683.x - EventItemUse.gameRenderer.getCamera().getCameraPos().x;
            double v13 = v9.f683.y - EventItemUse.gameRenderer.getCamera().getCameraPos().y;
            double v15 = v9.f683.z - EventItemUse.gameRenderer.getCamera().getCameraPos().z;
            float v17 = this.size_c.getValue() * v10;
            v4.push();
            v4.translate(v11, v13, v15);
            v4.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
            Entry v18 = v4.peek();
            Matrix4f v19 = v18.getPositionMatrix();
            Matrix3f v20 = v18.getNormalMatrix();
            VertexConsumer v21 = v6.getBuffer(
               ROMB_ESP.apply(Identifier.of("client", "textures/visuals/jump_new.png"))
            );
            this.m763(
               v21,
               v19,
               v20,
               -v17 / 2.0F,
               -v17 / 2.0F,
               v17,
               v17,
               new int[]{Up.fade(0), Up.fade(90), Up.fade(180), Up.fade(360)},
               255
            );
            v4.pop();
            if (this.glow.getValue()) {
               v4.push();
               v4.translate(v11, v13, v15);
               this.m762(v6, v4, v17, v9.f685.get());
               v4.pop();
            }
         }

         v6.draw();
      }

      if (this.waveEffect.getValue() && !this.f692.isEmpty()) {
         this.f693.renderWaves(this.f692, v4, e.getProjectionMatrix(), v5);
      }
   }

   private void m763(VertexConsumer buffer, Matrix4f matrix, Matrix3f normalMatrix, float x, float y, float width, float height, int[] ints, int alpha) {
      Vector3f v10 = new Vector3f(0.0F, 0.0F, 1.0F);
      normalMatrix.transform(v10);
      v10.normalize();
      float v13 = x + width;
      float v14 = y + height;
      buffer.vertex(matrix, x, y, 0.0F)
         .color(Up.replAlpha(ints[0], alpha))
         .texture(0.0F, 1.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(v10.x, v10.y, v10.z);
      VertexConsumer result = buffer.vertex(matrix, v13, y, 0.0F)
         .color(Up.replAlpha(ints[1], alpha))
         .texture(1.0F, 1.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880);

      result.normal(v10.x, v10.y, v10.z);
      buffer.vertex(matrix, v13, v14, 0.0F)
         .color(Up.replAlpha(ints[2], alpha))
         .texture(1.0F, 0.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(v10.x, v10.y, v10.z);
      result = buffer.vertex(matrix, x, v14, 0.0F)
         .color(Up.replAlpha(ints[3], alpha))
         .texture(0.0F, 0.0F)
         .overlay(OverlayTexture.DEFAULT_UV);

      result.light(15728880).normal(v10.x, v10.y, v10.z);
   }

   @EventTarget
   public void onJump(EventPreMotion e) {
      Vec3d v2 = EventItemUse.player.getEntityPos();
      List<JumpCircle.wj> result = this.f691;
      JumpCircle.wj temp1 = new JumpCircle.wj(v2.add(0.0, 0.05, 0.0));
      result.add(temp1);
      if (this.waveEffect.getValue()) {

         this.f692.add(new JumpCircle.xj(v2, System.currentTimeMillis(), this.waveTime.getValue(), this.waveStrength.getValue(), this.waveRadius.getValue()));
      }
   }

   @Override
   public Lf previewSettings() {
      return this.f694;
   }

   private void m762(Immediate immediate, MatrixStack pose, float radius, float alpha) {
      VertexConsumer v5 = immediate.getBuffer(
         ROMB_ESP.apply(Identifier.of("client", "textures/visuals/jump_new.png"))
      );
      float v7 = radius * 0.15F;
      float v8 = radius * 0.25F;
      Vector3f v9 = new Vector3f(0.0F, 1.0F, 0.0F);
      pose.peek().getNormalMatrix().transform(v9);
      v9.normalize();
// NOTE: original fan-segment var v6 was undefined in src; 24 segments (cosmetic)

      for (int v10 = 0; v10 < 24; v10++) {
         float v11 = (float)v10 / 24.0F;
         float v12 = v7 * v11;
         float v13 = alpha * (1.0F - v11) * 0.15F;
         if (!(v13 <= 0.004F)) {
            float v14 = radius + v8 * v11;
            float v15 = v14 / 2.0F;
            int v16 = (int)(v13 * 255.0F);
            Matrix4f v17 = pose.peek().getPositionMatrix();
            int v18 = Up.fade(0);
            int v19 = Up.fade(90);
            int v20 = Up.fade(180);
            int v21 = Up.fade(270);
            v5.vertex(v17, -v15, v12, -v15)
               .color(
                  v18 >> 16 & 255,
                  v18 >> 8 & 255,
                  v18 & 255,
                  v16
               )
               .texture(0.0F, 0.0F)
               .overlay(OverlayTexture.DEFAULT_UV)
               .light(15728880)
               .normal(v9.x, v9.y, v9.z);
            v5.vertex(v17, -v15, v12, v15)
               .color(
                  v19 >> 16 & 255,
                  v19 >> 8 & 255,
                  v19 & 255,
                  v16
               )
               .texture(0.0F, 1.0F)
               .overlay(OverlayTexture.DEFAULT_UV)
               .light(15728880)
               .normal(v9.x, v9.y, v9.z);
            VertexConsumer result = v5.vertex(v17, v15, v12, v15);
            int temp1 = v20 >> 16;
            int temp2 = 255;

            result.color(temp1 & temp2, v20 >> 8 & 255, v20 & 255, v16)
               .texture(1.0F, 1.0F)
               .overlay(OverlayTexture.DEFAULT_UV)
               .light(15728880)
               .normal(v9.x, v9.y, v9.z);
            v5.vertex(v17, v15, v12, -v15)
               .color(
                  v21 >> 16 & 255,
                  v21 >> 8 & 255,
                  v21 & 255,
                  v16
               )
               .texture(1.0F, 0.0F)
               .overlay(OverlayTexture.DEFAULT_UV)
               .light(15728880)
               .normal(v9.x, v9.y, v9.z);
         }
      }
   }

   @Override
   protected void onDisable() {

      this.f691.clear();

      this.f692.clear();
      this.f693.close();
   }

   @Environment(EnvType.CLIENT)
   private class wj {
      private final Animation f686;
      private final long f684;
      private boolean f687;
      private final Animation f685 = new Animation();
      private final Vec3d f683;

      public wj(Vec3d vector3d) {
         this.f686 = new Animation();
         this.f683 = vector3d;
         this.f684 = System.currentTimeMillis();
         this.f685.run(1.0, 0.5, ap.SINE_OUT);
         this.f686.run(1.0, 0.5, ap.SINE_OUT);
      }

      
   }

   @Environment(EnvType.CLIENT)
   public static record xj(Vec3d position, long createdAt, float lifetimeMs, float strength, float maxRadius) {      

      public float maxRadius() {
         return this.maxRadius;
      }

      public Vec3d position() {

         return this.position;
      }

      

      @Override
      public final boolean equals(Object o) {

         return this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.position, ((JumpCircle.xj)o).position) && java.util.Objects.equals(this.createdAt, ((JumpCircle.xj)o).createdAt) && java.util.Objects.equals(this.lifetimeMs, ((JumpCircle.xj)o).lifetimeMs) && java.util.Objects.equals(this.strength, ((JumpCircle.xj)o).strength) && java.util.Objects.equals(this.maxRadius, ((JumpCircle.xj)o).maxRadius));
      }

      public boolean finished(long now) {
         boolean result;
         if ((float)(now - this.createdAt) >= this.lifetimeMs) {
            result = true;
         } else {
            result = false;
         }

         return result;
      }

      @Override
      public final String toString() {
         String result = "[" + "position=" + this.position + ", " + "createdAt=" + this.createdAt + ", " + "lifetimeMs=" + this.lifetimeMs + ", " + "strength=" + this.strength + ", " + "maxRadius=" + this.maxRadius + "]";

         return result;
      }

      public float lifetimeMs() {
         return this.lifetimeMs;
      }

      public float rawProgress(long now) {
         float result = Math.max(0.0F, Math.min((float)(now - this.createdAt) / this.lifetimeMs, 1.0F));

         return result;
      }

      public long createdAt() {

         return this.createdAt;
      }

      public float strength() {

         return this.strength;
      }

      
   }
}
