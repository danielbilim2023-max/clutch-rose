package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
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
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.gl.Jf;
import dev.clutch.utils.render.gl.Kf;
import dev.clutch.utils.render.gl.Lf;
import dev.clutch.utils.IMinecraft;
import dev.clutch.event.impl.EventPreMotion;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Jump Cube",
   desc = "Cubes around the player that jump and spin",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class JumpCube extends Module implements Jf {
   public Tf tintColor;
   private static final double MAX_OWNER_DIST = 6.0;
   private static final double SPAWN_MIN_DST = 0.6;
   private static RenderLayer glowLayerSmallCache;
   private static RenderLayer GLOW_LAYER_SMALL() {
      if (glowLayerSmallCache == null) {
         glowLayerSmallCache =  RenderLayer.of(
      "jump_cube_glow_small",
      RenderSetup.builder(JumpCube.GLOW_PIPELINE()).texture("Sampler0", JumpCube.GLOW_TEX_SMALL).translucent().expectedBufferSize(4096).build()
   );
      }
      return glowLayerSmallCache;
   }
   public SliderSetting count;
   private static final Identifier GLOW_TEX_BIG = Identifier.of(
      "client", "textures/visuals/particles_1.png"
   );
   private static RenderPipeline fillPipelineCache;
   private static RenderPipeline FILL_PIPELINE() {
      if (fillPipelineCache == null) {
         fillPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "jump_cube_fill"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return fillPipelineCache;
   }
   private final Lf f695;
   private static final double SPAWN_MAX_DST = 2.6;
   private static final long LIFETIME_MS = 2000L;
   private static RenderLayer glowLayerBigCache;
   private static RenderLayer GLOW_LAYER_BIG() {
      if (glowLayerBigCache == null) {
         glowLayerBigCache =  RenderLayer.of(
      "jump_cube_glow_big",
      RenderSetup.builder(JumpCube.GLOW_PIPELINE()).texture("Sampler0", GLOW_TEX_BIG).translucent().expectedBufferSize(4096).build()
   );
      }
      return glowLayerBigCache;
   }
   private static final int[] JUMP_YAWS = new int[]{0, 90, 180, 270};
   private static final long RANGE_FADE_MS = 400L;
   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache =  RenderLayer.of(
      "jump_cube_lines",
      RenderSetup.builder(JumpCube.LINE_PIPELINE()).expectedBufferSize(4096).build()
   );
      }
      return lineLayerCache;
   }
   public Sf previewButton = Lf.button(this);
   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "jump_cube_lines"))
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
   private static final int RES_PX = 16;
   public ModeSetting typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
   private final Random f696;
   private final BufferAllocator f699;
   private static RenderLayer fillLayerCache;
   private static RenderLayer FILL_LAYER() {
      if (fillLayerCache == null) {
         fillLayerCache =  RenderLayer.of(
      "jump_cube_fill", RenderSetup.builder(FILL_PIPELINE()).expectedBufferSize(8192).build()
   );
      }
      return fillLayerCache;
   }
   private static RenderPipeline glowPipelineCache;
   private static RenderPipeline GLOW_PIPELINE() {
      if (glowPipelineCache == null) {
         glowPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "jump_cube_glow"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return glowPipelineCache;
   }
   private final List<JumpCube.zj> f697;
   public SliderSetting size;
   private static final Identifier GLOW_TEX_SMALL = Identifier.of(
      "client", "textures/visuals/particles_2.png"
   );
   private final List<JumpCube.zj> f698;

   @Override
   public void previewTick(Kf ctx) {
      for (JumpCube.zj v3 : this.f697) {
         v3.tryStartJump();
         
      }
   }

   private boolean m771(BlockPos pos) {
      if (EventItemUse.world == null) {
         return false;
      } else if (!EventItemUse.world.isAir(pos)) {
         return false;
      } else {
         return EventItemUse.world.isAir(pos.down()) ? false : EventItemUse.world.getOtherEntities(null, new Box(pos)).isEmpty();
      }
   }

   @EventTarget
   public void onRender(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null && !this.f697.isEmpty()) {
         float v2 = e.getTickDelta();
         Vec3d v3 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         MatrixStack v4 = e.getMatrixStack();
         float v5 = this.size.getValue();
         int v6 = this.typeColor.is("Theme") ? Up.getClientColor1(1) : this.tintColor.getValue();
         int v7 = v6 >> 16 & 255;
         int v8 = v6 >> 8 & 255;
         int v9 = v6 & 255;
         this.f698.clear();

         for (JumpCube.zj v11 : this.f697) {
            if (!v11.isDead()) {
               float v12 = v11.getAlpha();
               if (!(v12 < 0.01F)) {
                  double v13 = v11.spawnPos.x - v3.x;
                  double v15 = v11.spawnPos.y + v11.getJumpYOffset(v2) - v3.y;
                  double v17 = v11.spawnPos.z - v3.z;
                  v4.push();
                  v4.translate(v13, v15, v17);
                  if (v11.jumpTicksMax > 0) {
                     float v19 = MathHelper.lerp(v2, (float)v11.prevJumpTicks, (float)v11.jumpTicks);
                     float v20 = 1.0F - v19 / (float)v11.jumpTicksMax;
                     v4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)v11.jumpYaw));
                     v4.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F * v20));
                  }

                  v4.scale(v12, v12, v12);
                  v11.cubeMatrix.set(v4.peek().getPositionMatrix());
                  v4.pop();
                  v4.push();
                  v4.translate(v13, v15, v17);
                  v4.multiply(EventItemUse.gameRenderer.getCamera().getRotation());
                  v4.scale(v12, v12, v12);
                  v11.glowMatrix.set(v4.peek().getPositionMatrix());
                  v4.pop();
                  v11.cachedAlpha = v12;
                  this.f698.add(v11);
               }
            }
         }

         if (!this.f698.isEmpty()) {
            Immediate v22 = VertexConsumerProvider.immediate(this.f699);
            VertexConsumer v23 = v22.getBuffer(FILL_LAYER());

            for (JumpCube.zj v31 : this.f698) {
               int v14 = (int)(v31.cachedAlpha * 0.2F * 255.0F);
               if (v14 > 0) {

                  m773(v23, v31.cubeMatrix, v5, v7, v8, v9, v14);
               }
            }

            v23 = v22.getBuffer(LINE_LAYER());

            for (JumpCube.zj v32 : this.f698) {
               int v35 = (int)(v32.cachedAlpha * 255.0F);
               if (v35 > 0) {
                  m774(v23, v32.cubeMatrix, v5, v7, v8, v9, v35);
               }
            }

            v23 = v22.getBuffer(GLOW_LAYER_BIG());

            for (JumpCube.zj v33 : this.f698) {
               m776(v23, v33.glowMatrix, v7, v8, v9, (int)(35.0F * v33.cachedAlpha), v5 * 5.5F);
            }

            v23 = v22.getBuffer(GLOW_LAYER_SMALL());

            for (JumpCube.zj v34 : this.f698) {
               m776(v23, v34.glowMatrix, v7, v8, v9, (int)(40.0F * v34.cachedAlpha), v5 * 1.8F);
            }

            v22.draw();
         }
      }
   }

   private static void m773(VertexConsumer b, Matrix4f m, float s, int r, int g, int Trails, int a) {
      float v7 = s / 2.0F;
      b.vertex(m, -v7, -v7, -v7).color(r, g, Trails, a);
      b.vertex(m, v7, -v7, -v7).color(r, g, Trails, a);
      b.vertex(m, v7, -v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, -v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, v7, -v7).color(r, g, Trails, a);
      b.vertex(m, v7, v7, -v7).color(r, g, Trails, a);
      b.vertex(m, v7, v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, -v7, -v7).color(r, g, Trails, a);
      VertexConsumer result = b.vertex(m, v7, -v7, -v7);

      result.color(r, g, Trails, a);
      b.vertex(m, v7, v7, -v7).color(r, g, Trails, a);
      b.vertex(m, -v7, v7, -v7).color(r, g, Trails, a);
      result = b.vertex(m, -v7, -v7, v7);

      result.color(r, g, Trails, a);
      b.vertex(m, v7, -v7, v7).color(r, g, Trails, a);
      b.vertex(m, v7, v7, v7).color(r, g, Trails, a);

      b.vertex(m, -v7, v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, -v7, -v7).color(r, g, Trails, a);
      b.vertex(m, -v7, -v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, v7, v7).color(r, g, Trails, a);
      b.vertex(m, -v7, v7, -v7).color(r, g, Trails, a);
      b.vertex(m, v7, -v7, -v7).color(r, g, Trails, a);
      b.vertex(m, v7, -v7, v7).color(r, g, Trails, a);
      b.vertex(m, v7, v7, v7).color(r, g, Trails, a);
      b.vertex(m, v7, v7, -v7).color(r, g, Trails, a);
   }

   @EventTarget
   public void onJump(EventPreMotion e) {
      for (JumpCube.zj v3 : this.f697) {
         v3.tryStartJump();
      }
   }

   @Override
   protected void onDisable() {
      this.f697.clear();

      
   }

   private static void m776(VertexConsumer buf, Matrix4f m, int r, int g, int b, int alpha, float s) {
      if (alpha > 0) {
         buf.vertex(m, -s, -s, 0.0F)
            .color(r, g, b, alpha)
            .texture(0.0F, 1.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);

         buf.vertex(m, s, -s, 0.0F)
            .color(r, g, b, alpha)
            .texture(1.0F, 1.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);

         buf.vertex(m, s, s, 0.0F)
            .color(r, g, b, alpha)
            .texture(1.0F, 0.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
         VertexConsumer v10 = buf.vertex(m, -s, s, 0.0F);

         v10.color(r, g, b, alpha)
            .texture(0.0F, 0.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
      }
   }

   private Vec3d m772(BlockPos pos, Vec3d playerPos) {
      double v3 = 0.0625;
      double v5 = v3 / 2.0;

      for (int v7 = 64; v7 > 0; v7--) {
                  double temp2 = (double)pos.getX();
         Vec3d result = new Vec3d(temp2 + this.f696.nextDouble(), (double)pos.getY() + this.f696.nextDouble(), (double)pos.getZ() + this.f696.nextDouble());
         Vec3d v8 = result;
         double v9 = v8.distanceTo(playerPos);
         if (v9 >= 0.6 && v9 <= 2.6) {
            double v11 = Math.floor(v8.x * 16.0) / 16.0 + v5;
            double v13 = Math.floor(v8.y) + v5 - v3;
            double v15 = Math.floor(v8.z * 16.0) / 16.0 + v5;
            return new Vec3d(v11, v13, v15);
         }
      }

      return null;
   }

   @Override
   public Lf previewSettings() {
      return this.f695;
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         Vec3d v2 = EventItemUse.player.getEntityPos();
         List v3 = this.m770(v2, 0.6, 2.6, 3);
         int v4 = this.count.getValue().intValue();

         for (int v5 = 0; v5 < v4; v5++) {

            if (v3.isEmpty()) {
               break;
            }

            int v6 = this.f696.nextInt(v3.size());
            Vec3d v7 = this.m772((BlockPos)v3.get(v6), v2);
            if (v7 != null) {
               List v11 = this.f697;

               JumpCube.zj v12 = new JumpCube.zj(v7);
               v11.add(v12);
            }
         }

         this.f697.forEach(JumpCube.zj::updateLogic);
         this.f697.removeIf(JumpCube.zj::isDead);
      }
   }

   public JumpCube() {
      this.tintColor = new Tf(this, "Color", -16711681).setVisible(() -> {
         Boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.count = new SliderSetting(this, "Cubes", 3.0F, 1.0F, 10.0F, 1.0F);
      this.size = new SliderSetting(this, "Size", 0.18F, 0.05F, 0.4F, 0.01F);
      this.f695 = Lf.none(this);
      this.f696 = new Random();
      this.f697 = new ArrayList<>();
      this.f698 = new ArrayList<>();
      this.f699 = new BufferAllocator(65536);
   }

   @Override
   public void previewStop() {

      this.f697.clear();

      
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {

      this.f697.clear();
   }

   private List<BlockPos> m770(Vec3d center, double minDst, double maxDst, int offsetDown) {
      ArrayList result = new ArrayList();
      ArrayList v7 = result;
      if (EventItemUse.world == null) {
         return v7;
      } else {
         double v8 = center.x;

         double v10 = center.y + 1.0;
         double v12 = center.z;
         double v14 = v8 - maxDst;

         while (true) {
            double v25 = v8 + maxDst;

            if (!(v14 < v25)) {
               return v7;
            }

            for (double v16 = v12 - maxDst; v16 < v12 + maxDst; v16++) {
               for (double v18 = v10 - (double)offsetDown; v18 < v10; v18++) {
                  BlockPos v20 = BlockPos.ofFloored(v14, v18, v16);
                  if (this.m771(v20) && !v7.contains(v20)) {
                     v7.add(v20);
                  }
               }
            }

            v14++;
         }
      }
   }

   private static void m774(VertexConsumer b, Matrix4f m, float s, int r, int g, int Trails, int a) {
      float v7 = s / 2.0F;
      m775(b, m, -v7, -v7, -v7, v7, -v7, -v7, r, g, Trails, a);
      m775(b, m, v7, -v7, -v7, v7, -v7, v7, r, g, Trails, a);
      m775(b, m, v7, -v7, v7, -v7, -v7, v7, r, g, Trails, a);
      m775(b, m, -v7, -v7, v7, -v7, -v7, -v7, r, g, Trails, a);
      m775(b, m, -v7, v7, -v7, v7, v7, -v7, r, g, Trails, a);
      m775(b, m, v7, v7, -v7, v7, v7, v7, r, g, Trails, a);
      m775(b, m, v7, v7, v7, -v7, v7, v7, r, g, Trails, a);
      m775(b, m, -v7, v7, v7, -v7, v7, -v7, r, g, Trails, a);
      m775(b, m, -v7, -v7, -v7, -v7, v7, -v7, r, g, Trails, a);
      m775(b, m, v7, -v7, -v7, v7, v7, -v7, r, g, Trails, a);
      m775(b, m, v7, -v7, v7, v7, v7, v7, r, g, Trails, a);
      float temp2 = -v7;
      float temp3 = -v7;
      float temp5 = -v7;

      m775(b, m, temp2, temp3, v7, temp5, v7, v7, r, g, Trails, a);
   }

   @Override
   public void previewSpawn(Kf ctx) {
   }

   private static void m775(VertexConsumer b, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, int r, int g, int Trails, int a) {

            b.vertex(m, x1, y1, z1).color(r, g, Trails, a);

      b.vertex(m, x2, y2, z2).color(r, g, Trails, a);
   }

   @Environment(EnvType.CLIENT)
   private class zj {
      long outOfRangeStart;
      int jumpTicksMax;
      double jumpHeight;
      float cachedAlpha;
      final Vec3d spawnPos;
      int jumpTicks;
      int prevJumpTicks;
      boolean outOfRange;
      final Matrix4f cubeMatrix;
      final Matrix4f glowMatrix;
      int jumpYaw;
      final long spawnTime = System.currentTimeMillis();

      float getTimePc() {
         long result = System.currentTimeMillis();

         return MathHelper.clamp((float)(result - this.spawnTime) / 2000.0F, 0.0F, 1.0F);
      }

      zj(Vec3d spawnPos) {
         this.jumpTicks = 0;
         this.prevJumpTicks = 0;
         this.jumpTicksMax = 0;
         this.jumpYaw = 0;
         this.jumpHeight = 0.0;
         this.outOfRange = false;
         this.outOfRangeStart = 0L;
         this.cubeMatrix = new Matrix4f();
         this.glowMatrix = new Matrix4f();
         this.spawnPos = spawnPos;
      }

      void tryStartJump() {
         if (this.jumpTicks <= 0) {
            this.jumpTicksMax = this.jumpTicks = (int)(14.0F * (0.5F + 0.5F * JumpCube.this.f696.nextFloat()));
            this.jumpHeight = (double)(2 + JumpCube.this.f696.nextInt(11)) / 16.0;

            this.jumpYaw = JumpCube.JUMP_YAWS[JumpCube.this.f696.nextInt(JumpCube.JUMP_YAWS.length)];
         }
      }

      float getAlpha() {
         float v1 = this.getTimePc();
         float result;
         if (v1 < 0.1F) {
            result = v1 / 0.1F;
         } else if (v1 > 0.8F) {

            result = 1.0F - (v1 - 0.8F) / 0.2F;
         } else {
            result = 1.0F;
         }

         float v2 = result;
         return MathHelper.clamp(v2, 0.0F, 1.0F) * this.getRangeFade();
      }

      void updateLogic() {
         this.prevJumpTicks = this.jumpTicks;
         if (this.jumpTicks > 0) {
            this.jumpTicks--;
         }

         if (EventItemUse.player != null) {
            Vec3d result = EventItemUse.player.getEntityPos();

            if (result.distanceTo(this.spawnPos) > 6.0 && !this.outOfRange) {
               this.outOfRange = true;
               this.outOfRangeStart = System.currentTimeMillis();
            }
         }
      }

      boolean isDead() {
         if (!(this.getTimePc() >= 1.0F)) {

            if (!this.outOfRange || !(this.getRangeFade() <= 0.01F)) {
               return false;
            }
         }

         return true;
      }

      float getRangeFade() {
         if (!this.outOfRange) {
            return 1.0F;
         } else {
            float result = MathHelper.clamp(1.0F - (float)(System.currentTimeMillis() - this.outOfRangeStart) / 400.0F, 0.0F, 1.0F);

            return result;
         }
      }

      double getJumpYOffset(float pt) {
         if (this.jumpTicksMax <= 0) {
            return 0.0;
         } else {

            float v2 = MathHelper.lerp(pt, (float)this.prevJumpTicks, (float)this.jumpTicks) / (float)this.jumpTicksMax;
            if (v2 > 0.5F) {

               v2 = 1.0F - v2;
            }

            return (double)v2 * 2.0 * this.jumpHeight;
         }
      }

      
   }
}
