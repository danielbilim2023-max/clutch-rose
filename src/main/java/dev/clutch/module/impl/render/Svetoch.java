package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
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
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap.Type;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Tf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.PacketUtil;
import dev.clutch.event.impl.EventMove;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Svetoch",
   desc = "Flying glowing cubes with physics",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Svetoch extends Module {
   private static final Identifier GLOW_TEXTURE_BIG = Identifier.of(
      "client", "textures/particles/glow.png"
   );
   private static final double CULL_DIST_SQ = 9216.0;
   private static final int[][] EDGES;
   private long f785;
   private static final int[][] FACES;
   public Tf tintColor;
   private static RenderLayer fillLayerCache;
   private static RenderLayer FILL_LAYER() {
      if (fillLayerCache == null) {
         fillLayerCache =  RenderLayer.of(
      "svetoch_fill", RenderSetup.builder(Svetoch.FILL_PIPELINE()).expectedBufferSize(8192).build()
   );
      }
      return fillLayerCache;
   }
   private static final long LIFETIME = 1500L;
   private static RenderLayer glowLayerSmallCache;
   private static RenderLayer GLOW_LAYER_SMALL() {
      if (glowLayerSmallCache == null) {
         glowLayerSmallCache =  RenderLayer.of(
      "svetoch_glow_small",
      RenderSetup.builder(Svetoch.GLOW_PIPELINE())
         .texture("Sampler0", Svetoch.GLOW_TEXTURE_SMALL)
         .translucent()
         .expectedBufferSize(4096)
         .build()
   );
      }
      return glowLayerSmallCache;
   }
   private static RenderPipeline glowPipelineCache;
   private static RenderPipeline GLOW_PIPELINE() {
      if (glowPipelineCache == null) {
         glowPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "svetoch_glow"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return glowPipelineCache;
   }
   public SliderSetting cubeSize;
   public ModeSetting typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
   private final BufferAllocator f784;
   public SliderSetting count;
   private static final float[][] CORNERS;
   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache =  RenderLayer.of(
      "svetoch_lines", RenderSetup.builder(Svetoch.LINE_PIPELINE()).expectedBufferSize(8192).build()
   );
      }
      return lineLayerCache;
   }
   private static final Identifier GLOW_TEXTURE_SMALL = Identifier.of(
      "client", "textures/visuals/particles_2.png"
   );
   private static RenderPipeline fillPipelineCache;
   private static RenderPipeline FILL_PIPELINE() {
      if (fillPipelineCache == null) {
         fillPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "svetoch_fill"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return fillPipelineCache;
   }
   private final List<Svetoch.Wk> f783;
   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "svetoch_lines"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return linePipelineCache;
   }
   private static RenderLayer glowLayerBigCache;
   private static RenderLayer GLOW_LAYER_BIG() {
      if (glowLayerBigCache == null) {
         glowLayerBigCache =  RenderLayer.of(
      "svetoch_glow_big",
      RenderSetup.builder(GLOW_PIPELINE()).texture("Sampler0", GLOW_TEXTURE_BIG).translucent().expectedBufferSize(4096).build()
   );
      }
      return glowLayerBigCache;
   }
   private final List<Svetoch.Wk> f782;

   static {
      float[][] result = new float[8][];
      result[0] = new float[]{-1.0F, -1.0F, -1.0F};
      result[1] = new float[]{1.0F, -1.0F, -1.0F};
      result[2] = new float[]{1.0F, -1.0F, 1.0F};
      result[3] = new float[]{-1.0F, -1.0F, 1.0F};
      result[4] = new float[]{-1.0F, 1.0F, -1.0F};
      result[5] = new float[]{1.0F, 1.0F, -1.0F};
      result[6] = new float[]{1.0F, 1.0F, 1.0F};
      result[7] = new float[]{-1.0F, 1.0F, 1.0F};
      CORNERS = result;
      int[][] v0 = new int[6][];
      v0[0] = new int[]{0, 1, 2, 3};
      v0[1] = new int[]{4, 5, 6, 7};
      v0[2] = new int[]{0, 1, 5, 4};
      v0[3] = new int[]{2, 3, 7, 6};
      v0[4] = new int[]{1, 2, 6, 5};
      v0[5] = new int[]{3, 0, 4, 7};
      FACES = v0;
      int[][] v1 = new int[12][];
      v1[0] = new int[]{0, 1};
      v1[1] = new int[]{1, 2};
      v1[2] = new int[]{2, 3};
      v1[3] = new int[]{3, 0};
      v1[4] = new int[]{4, 5};
      v1[5] = new int[]{5, 6};
      v1[6] = new int[]{6, 7};
      v1[7] = new int[]{7, 4};
      v1[8] = new int[]{0, 4};
      v1[9] = new int[]{1, 5};
      v1[10] = new int[]{2, 6};
      v1[11] = new int[]{3, 7};
      EDGES = v1;
   }

   @Override
   public void toggle() {
      super.toggle();
      this.f782.clear();
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {

      this.f782.clear();
   }

   private static void m873(VertexConsumer buf, Matrix4f m, int r, int g, int b, int alpha, float s) {
      if (alpha > 0) {
         VertexConsumer result = buf.vertex(m, -s, -s, 0.0F).color(r, g, b, alpha).texture(0.0F, 1.0F);

         result.overlay(OverlayTexture.DEFAULT_UV).light(15728880).normal(0.0F, 0.0F, 1.0F);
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
         buf.vertex(m, -s, s, 0.0F)
            .color(r, g, b, alpha)
            .texture(0.0F, 0.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
      }
   }

   public Svetoch() {
      this.tintColor = new Tf(this, "Color", -16711681).setVisible(() -> {
         return this.typeColor.is("Custom");
      });
      this.count = new SliderSetting(this, "Cube count", 100.0F, 50.0F, 300.0F, 1.0F);
      this.cubeSize = new SliderSetting(this, "Cube size", 0.26F, 0.1F, 0.6F, 0.02F);
      this.f782 = new ArrayList<>();
      this.f783 = new ArrayList<>();
      this.f784 = new BufferAllocator(65536);
      this.f785 = System.nanoTime();
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (!this.f782.isEmpty() && EventItemUse.player != null && EventItemUse.world != null) {
         long v2 = System.currentTimeMillis();
         long v4 = System.nanoTime();
         float v6 = (float)Math.min((double)(v4 - this.f785) / 1.0E9, 0.1) * 60.0F;
         this.f785 = v4;
         MatrixStack v7 = e.getMatrixStack();
         Vec3d v8 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         Matrix4f v9 = v7.peek().getPositionMatrix();
         Quaternionf v10 = EventItemUse.gameRenderer.getCamera().getRotation();
         float v11 = (float)(v2 % (-4552063569335143669L + 4552063569335152669L)) / 9000.0F * 360.0F;
         float v12 = (float)Math.toRadians((double)(v11 * 0.5F));
         int v13 = this.getColor();
         int v14 = v13 >> 16 & 255;
         int v15 = v13 >> 8 & 255;
         int v16 = v13 & 255;
         float v17 = this.cubeSize.getValue();
         Immediate v18 = VertexConsumerProvider.immediate(this.f784);
         this.f783.clear();
         Iterator v19 = this.f782.iterator();

         while (v19.hasNext()) {
            Svetoch.Wk v20 = (Svetoch.Wk)v19.next();
            v20.update(v2, v6);
            if (v20.shouldRemove()) {
               v19.remove();
            } else if (!(v20.alphaValue <= 0.01F)) {
               double v21 = v20.x - v8.x;
               double v23 = v20.y - v8.y;
               double v25 = v20.z - v8.z;
               if (!(v21 * v21 + v23 * v23 + v25 * v25 > 9216.0)) {
                  v20.cubeMatrix
                     .set(v9)
                     .translate((float)v21, (float)v23, (float)v25)
                     .rotateY((float)Math.toRadians((double)(v11 + v20.phase)))
                     .rotateX(v12);
                  v20.glowMatrix.set(v9).translate((float)v21, (float)v23, (float)v25).rotate(v10);
                  this.f783.add(v20);
               }
            }
         }

         if (!this.f783.isEmpty()) {
            VertexConsumer v36 = v18.getBuffer(FILL_LAYER());

            for (Svetoch.Wk v22 : this.f783) {
               int v44 = (int)(v22.alphaValue * 0.2F * 255.0F);
               if (v44 > 0) {
                  for (int[] v27 : FACES) {
                     for (int v31 : v27) {
                        float[] v32 = CORNERS[v31];
                        v36.vertex(v22.cubeMatrix, v32[0] * v17, v32[1] * v17, v32[2] * v17).color(v14, v15, v16, v44);
                     }
                  }
               }
            }

            v36 = v18.getBuffer(LINE_LAYER());

            for (Svetoch.Wk v42 : this.f783) {
               int v45 = (int)(v42.alphaValue * 255.0F);
               if (v45 > 0) {
                  for (int[] v50 : EDGES) {
                     float[] v51 = CORNERS[v50[0]];
                     float[] v52 = CORNERS[v50[1]];
                     float temp2 = v51[0] * v17;
                     float temp3 = v51[1];

                     temp3 *= v17;
                     float temp4 = v51[2] * v17;

                     v36.vertex(v42.cubeMatrix, temp2, temp3, temp4).color(v14, v15, v16, v45);
                     v36.vertex(v42.cubeMatrix, v52[0] * v17, v52[1] * v17, v52[2] * v17).color(v14, v15, v16, v45);
                  }
               }
            }

            v36 = v18.getBuffer(GLOW_LAYER_BIG());
            Iterator v41 = this.f783.iterator();

            while (v41.hasNext()) {

               Svetoch.Wk v43 = (Svetoch.Wk)v41.next();
               m873(v36, v43.glowMatrix, v14, v15, v16, (int)(80.0F * v43.alphaValue), v17 * 6.0F);
            }

            v18.draw();
         }
      }
   }

   @EventTarget
   public void onUpdate(EventMove e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         int v2 = this.count.getValue().intValue();

         for (int v4 = 0; v4 < 3 && this.f782.size() < v2; v4++) {
// NOTE: original world-particle radius var v3 was undefined in src; 8 blocks (mirrors Particles)
            Vec3d v5 = EventItemUse.player
               .getEntityPos()
               .add((double)PacketUtil.randomValue(-8.0F, 8.0F), 0.0, (double)PacketUtil.randomValue(-8.0F, 8.0F));
            BlockPos v6 = EventItemUse.world.getTopPosition(Type.MOTION_BLOCKING, BlockPos.ofFloored(v5));
            double v7 = (double)((float)v6.getX() + PacketUtil.randomValue(-3.0F, 3.0F));
            double v9 = (double)((float)v6.getZ() + PacketUtil.randomValue(-3.0F, 3.0F));
            double v11 = EventItemUse.player.getY() + (double)PacketUtil.randomValue(EventItemUse.player.getHeight(), 8.0F);
            Vec3d v13 = new Vec3d(v7, v11, v9);

            while (true) {
               if (!EventItemUse.world.isAir(BlockPos.ofFloored(v13))) {
                  double v18;
                  int result = (v18 = v13.y - (double)EventItemUse.world.getTopYInclusive()) == 0.0 ? 0 : (v18 < 0.0 ? -1 : 1);

                  if (result < 0) {
                     v13 = v13.add(0.0, 1.0, 0.0);
                     continue;
                  }
               }

               double temp2 = EventItemUse.player.getVelocity().x;
               double temp3 = (double)PacketUtil.randomValue(-0.6F, 0.6F);
               Vec3d v17 = new Vec3d(temp2 + temp3, PacketUtil.randomValue(-0.01, 0.44), EventItemUse.player.getVelocity().z + (double)PacketUtil.randomValue(-0.6F, 0.6F));
               Vec3d v14 = v17;
               this.f782.add(new Svetoch.Wk(v13, v14));
               break;
            }
         }
      }
   }

   public int getColor() {
      if (this.typeColor.is("Theme")) {
         return Up.getClientColor1(1);
      } else {
         Integer result = this.tintColor.getValue();

         return result;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class Wk {
      double z;
      final Matrix4f glowMatrix;
      double mX;
      double mY;
      final long start;
      float alphaValue;
      private static final double GRAVITY = 1.0E-4;
      double x;
      double mZ;
      private static final double BASE_VELOCITY = 0.05;
      double y;
      final Matrix4f cubeMatrix;
      final float phase;
      final Animation alpha = new Animation();
      private static final double BOUNCINESS = 0.85;
      boolean fadingOut;

      private static boolean m872(double px, double py, double pz) {
         BlockPos v6 = BlockPos.ofFloored(px, py, pz);
         BlockState result = EventItemUse.world.getBlockState(v6);

         return result.isFullCube(EventItemUse.world, v6);
      }

      void update(long now, float ticks) {
         double v4 = this.x + this.mX * (double)ticks;
         double v6 = this.y + this.mY * (double)ticks;
         double v8 = this.z + this.mZ * (double)ticks;
         if (Math.floor(v4) == Math.floor(this.x) && Math.floor(v6) == Math.floor(this.y) && Math.floor(v8) == Math.floor(this.z)) {
            if (m872(v4, v6, v8)) {
               this.mX = -this.mX * 0.85;
               this.mY = -this.mY * 0.85;
               this.mZ = -this.mZ * 0.85;
            } else {
               this.x = v4;
               this.y = v6;

               this.z = v8;
            }
         } else {
            if (m872(v4, this.y, this.z)) {
               this.mX = -this.mX * 0.85;
            } else {
               this.x = v4;
            }

            if (m872(this.x, v6, this.z)) {
               this.mY = -this.mY * 0.85;
            } else {
               this.y = v6;
            }

            if (m872(this.x, this.y, v8)) {
               this.mZ = -this.mZ * 0.85;
            } else {
               this.z = v8;
            }
         }

         this.mY -= 1.0E-4 * (double)ticks;
         if (!this.fadingOut && now - this.start > -1677651759182795432L + 1677651759182796932L) {
            this.fadingOut = true;
            this.alpha.run(0.0, 2.0, ap.LINEAR, true);
         }

         this.alpha.update();
         this.alphaValue = this.alpha.get();
      }

      Wk(Vec3d pos, Vec3d velocity) {
         this.cubeMatrix = new Matrix4f();
         this.glowMatrix = new Matrix4f();
         this.start = System.currentTimeMillis();
         this.phase = (float)(Math.random() * 100.0);
         this.x = pos.x;
         this.y = pos.y;
         this.z = pos.z;
         this.mX = velocity.x * 0.05;
         this.mY = velocity.y * 0.05;
         this.mZ = velocity.z * 0.05;
         this.alpha.set(0.0);
         this.alpha.run(1.0, 0.5, ap.LINEAR, true);
      }

      boolean shouldRemove() {

         return this.fadingOut && this.alphaValue <= 0.01F;
      }

      
   }
}
