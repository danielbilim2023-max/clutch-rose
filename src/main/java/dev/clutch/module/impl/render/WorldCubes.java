package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.Camera;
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
import net.minecraft.util.Util;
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
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "World Cubes",
   desc = "Glowing world grid",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class WorldCubes extends Module {
   public SliderSetting range;
   private int f833;
   private int f834;
   private boolean f836;
   public SliderSetting lineAlphaS;
   public static final Function<Identifier, RenderLayer> ROMB_ESP = Util.memoize(
      texture -> {
         RenderSetup v1 = RenderSetup.builder(WorldCubes.ROMB_ESP_PIPELINE())
            .texture("Sampler0", texture)
            .translucent()
            .expectedBufferSize(1536)
            .build();
         RenderLayer result = RenderLayer.of("wtex", v1);

         return result;
      }
   );
   private int f830;
   public SliderSetting glowSize;
   private static RenderPipeline rombEspPipelineCache;
   public static RenderPipeline ROMB_ESP_PIPELINE() {
      if (rombEspPipelineCache == null) {
         rombEspPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation("pipeline/wtex")
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .build()
   );
      }
      return rombEspPipelineCache;
   }
   public Tf tintColor;
   public BooleanSetting showGlow;
   private final Animation f829;
   public SliderSetting vRange;
   private int f835;
   private static final int CELL = 12;
   private final BufferAllocator f837;
   public ModeSetting typeColor = new ModeSetting(this, "Color Mode", "Theme", "Custom");
   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache =  RenderLayer.of(
      "world_cubes_lines",
      RenderSetup.builder(WorldCubes.LINE_PIPELINE()).expectedBufferSize(16384).build()
   );
      }
      return lineLayerCache;
   }
   private int f831;
   private int f832;
   public SliderSetting glowBright;
   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "world_cubes_grid"))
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

   private void m983(VertexConsumer EventReceivePacket, Matrix4f mat, Vec3d cam, int ox, int oy, int oz, int cr, int StringSetting, int cb, int alpha, int rI, int vI) {
      if (alpha > 0) {
         int v13 = ox - rI * (12);
         int v14 = ox + rI * (12);
         int v15 = oz - rI * (12);
         int v16 = oz + rI * (12);
         int v17 = oy - (vI - 1) * (12);
         int v18 = oy + vI * (12);

         for (int v19 = v13; v19 <= v14; v19 += 12) {
            for (int v20 = v15; v20 <= v16; v20 += 12) {
               float v21 = (float)((double)v19 - cam.x);
               float v22 = (float)((double)v20 - cam.z);
               EventReceivePacket.vertex(mat, v21, (float)((double)v17 - cam.y), v22).color(cr, StringSetting, cb, alpha);
               EventReceivePacket.vertex(mat, v21, (float)((double)v18 - cam.y), v22).color(cr, StringSetting, cb, alpha);
            }
         }

         for (int v26 = v17; v26 <= v18; v26 += 12) {
            float v28 = (float)((double)v26 - cam.y);

            for (int v30 = v15; v30 <= v16; v30 += 12) {
               float v32 = (float)((double)v30 - cam.z);
               double temp2 = (double)v13;

               EventReceivePacket.vertex(mat, (float)(temp2 - cam.x), v28, v32).color(cr, StringSetting, cb, alpha);

               EventReceivePacket.vertex(mat, (float)((double)v14 - cam.x), v28, v32).color(cr, StringSetting, cb, alpha);
            }
         }

         int v27 = v17;

         while (true) {

            if (v27 > v18) {
               return;
            }

            float v29 = (float)((double)v27 - cam.y);

            for (int v31 = v13; v31 <= v14; v31 += 12) {
               float v33 = (float)((double)v31 - cam.x);
               EventReceivePacket.vertex(mat, v33, v29, (float)((double)v15 - cam.z)).color(cr, StringSetting, cb, alpha);
               EventReceivePacket.vertex(mat, v33, v29, (float)((double)v16 - cam.z)).color(cr, StringSetting, cb, alpha);
            }

            v27 += 12;
         }
      }
   }

   private static int m985(double v) {
      double result = v / 12.0;

      int v5 = (int)Math.floor(result) * (12);

      return v5;
   }

   private void m984(
      Immediate immediate, RenderLayer glowLayer, Matrix4f mat, Vec3d cam, int ox, int oy, int oz, int cr, int StringSetting, int cb, int alpha, float gs, int rI, int vI
   ) {
      if (alpha > 0) {
         int v15 = ox - rI * (12);
         int v16 = ox + rI * (12);
         int v17 = oz - rI * (12);
         int v18 = oz + rI * (12);
         int v19 = oy - (vI - 1) * (12);
         int v20 = oy + vI * (12);
         Camera v21 = EventItemUse.gameRenderer.getCamera();
         Quaternionf v22 = v21.getRotation();
         Vector3f v23 = new Vector3f(-gs, -gs, 0.0F).rotate(v22);
         Vector3f v24 = new Vector3f(gs, -gs, 0.0F).rotate(v22);
         Vector3f v25 = new Vector3f(gs, gs, 0.0F).rotate(v22);
         Vector3f v26 = new Vector3f(-gs, gs, 0.0F).rotate(v22);
         float v27 = (float)Math.toRadians((double)v21.getYaw());
         float v28 = (float)Math.toRadians((double)v21.getPitch());
         float v29 = (float)Math.cos((double)v28);
         double result = (double)v27;

         float v30 = (float)(-Math.sin(result) * (double)v29);
         float v31 = (float)(-Math.sin((double)v28));
         float v32 = (float)(Math.cos((double)v27) * (double)v29);
         VertexConsumer v33 = immediate.getBuffer(glowLayer);

         for (int v34 = v15; v34 <= v16; v34 += 12) {
            for (int v35 = v19; v35 <= v20; v35 += 12) {
               for (int v36 = v17; v36 <= v18; v36 += 12) {
                  float v37 = (float)((double)v34 - cam.x);
                  float v38 = (float)((double)v35 - cam.y);
                  float v39 = (float)((double)v36 - cam.z);
                  if (!(v37 * v30 + v38 * v31 + v39 * v32 < -gs * 2.0F)) {

                     v33.vertex(mat, v37 + v23.x, v38 + v23.y, v39 + v23.z)
                        .color(cr, StringSetting, cb, alpha)
                        .texture(0.0F, 1.0F)
                        .overlay(OverlayTexture.DEFAULT_UV)
                        .light(15728880)
                        .normal(0.0F, 0.0F, 1.0F);
                     v33.vertex(mat, v37 + v24.x, v38 + v24.y, v39 + v24.z)
                        .color(cr, StringSetting, cb, alpha)
                        .texture(1.0F, 1.0F)
                        .overlay(OverlayTexture.DEFAULT_UV)
                        .light(15728880)
                        .normal(0.0F, 0.0F, 1.0F);
                     v33.vertex(mat, v37 + v25.x, v38 + v25.y, v39 + v25.z)
                        .color(cr, StringSetting, cb, alpha)
                        .texture(1.0F, 0.0F)
                        .overlay(OverlayTexture.DEFAULT_UV)
                        .light(15728880)
                        .normal(0.0F, 0.0F, 1.0F);
                     v33.vertex(mat, v37 + v26.x, v38 + v26.y, v39 + v26.z)
                        .color(cr, StringSetting, cb, alpha)
                        .texture(0.0F, 0.0F)
                        .overlay(OverlayTexture.DEFAULT_UV)
                        .light(15728880)
                        .normal(0.0F, 0.0F, 1.0F);
                  }
               }
            }
         }
      }
   }

   public int getColor() {
      if (this.typeColor.is("Theme")) {
         return Up.getClientColor1(1);
      } else {
         int result = this.tintColor.getValue();

         return result;
      }
   }

   @Override
   protected void onEnable() {
      this.f836 = true;
   }

   public WorldCubes() {
      this.tintColor = new Tf(this, "Color", -16711681).setVisible(() -> {
         boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.range = new SliderSetting(this, "Radius (cells)", 4.0F, 1.0F, 30.0F, 1.0F);
      this.vRange = new SliderSetting(this, "Height (cells)", 2.0F, 1.0F, 20.0F, 1.0F);
      this.lineAlphaS = new SliderSetting(this, "Line opacity", 0.22F, 0.04F, 1.0F, 0.02F);
      this.showGlow = new BooleanSetting(this, "Corner glow", true);
      this.glowSize = new SliderSetting(this, "Glow size", 0.08F, 0.02F, 1.0F, 0.02F).setVisible(() -> {

         return this.showGlow.getValue();
      });
      this.glowBright = new SliderSetting(this, "Glow brightness", 1.8F, 0.5F, 4.0F, 0.1F)
         .setVisible(() -> {
            Boolean result = this.showGlow.getValue();

            return result;
         });
      this.f829 = new Animation();
      this.f836 = true;
      this.f837 = new BufferAllocator(262144);
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         int v2 = m985(EventItemUse.player.getX());
         int v3 = m985(EventItemUse.player.getY());
         int v4 = m985(EventItemUse.player.getZ());
         if (this.f836) {
            this.f830 = v2;
            this.f831 = v3;
            this.f832 = v4;
            this.f833 = v2;
            this.f834 = v3;
            this.f835 = v4;
            this.f829.set(1.0);
            this.f836 = false;
         } else if (v2 != this.f830 || v3 != this.f831 || v4 != this.f832) {
            this.f833 = this.f830;
            this.f834 = this.f831;
            this.f835 = this.f832;
            this.f830 = v2;
            this.f831 = v3;
            this.f832 = v4;
            this.f829.set(0.0);
            this.f829.run(1.0, 0.25, ap.QUAD_OUT);
         }

         this.f829.update();
         float v5 = this.f829.get();
         int v6 = this.getColor();
         int v7 = v6 >> 16 & 255;
         int result = v6 >> 8;

         int v8 = result & 255;
         int v9 = v6 & 255;
         float v10 = this.lineAlphaS.getValue() * 255.0F;
         int v11 = this.range.getValue().intValue();
         int v12 = this.vRange.getValue().intValue();
         Vec3d v13 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         MatrixStack v14 = e.getMatrixStack();
         Matrix4f v15 = v14.peek().getPositionMatrix();
         Immediate v16 = VertexConsumerProvider.immediate(this.f837);
         VertexConsumer v17 = v16.getBuffer(LINE_LAYER());
         if (v5 < 0.999F) {
            int v18 = (int)(v10 * (1.0F - v5));
            this.m983(v17, v15, v13, this.f833, this.f834, this.f835, v7, v8, v9, v18, v11, v12);
         }

         int v24 = (int)(v10 * v5);

         this.m983(v17, v15, v13, this.f830, this.f831, this.f832, v7, v8, v9, v24, v11, v12);
         if (this.showGlow.getValue()) {
            float v19 = this.glowSize.getValue();
            float v20 = this.glowBright.getValue();
            int v21 = Math.min(255, (int)(15.0F * v5 * v20));
            this.m984(
               v16,
               ROMB_ESP.apply(Particles.ParticleType.BLOOM.texture()),
               v15,
               v13,
               this.f830,
               this.f831,
               this.f832,
               v7,
               v8,
               v9,
               v21,
               v19 * 2.0F,
               v11,
               v12
            );
            v21 = Math.min(255, (int)(255.0F * v5 * v20));
            this.m984(
               v16,
               ROMB_ESP.apply(Particles.ParticleType.CIRCLE.texture()),
               v15,
               v13,
               this.f830,
               this.f831,
               this.f832,
               v7,
               v8,
               v9,
               v21,
               v19,
               v11,
               v12
            );
         }

         v16.draw();
      }
   }

   
}
