package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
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
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Trails",
   desc = "Nice player trail effect while moving",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Trails extends Module implements Jf {
   private double f810;
   public final BooleanSetting dashSegs;
   public final SliderSetting waveSpeed;
   public final SliderSetting spread;
   public final BooleanSetting dashDots;
   private static final int DASH_TEX_COUNT = 21;
   public final SliderSetting flowSpeed;
   private double f816;
   private static RenderPipeline trailLinePipelineCache;
   private static RenderPipeline TRAIL_LINE_PIPELINE() {
      if (trailLinePipelineCache == null) {
         trailLinePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "pipeline/trails/ribbon_line"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return trailLinePipelineCache;
   }
   private static final long DASH_FRAME_TIME_MS = 80L;
   public final ModeSetting ribbonColorMode;
   public final SliderSetting glow;
   private double f817;
   public final SliderSetting moveLerp;
   private static final int SUBDIVISIONS = 4;
   public final ModeSetting rotateMode;
   private static RenderLayer sparkLayerCache;
   private static RenderLayer SPARK_LAYER() {
      if (sparkLayerCache == null) {
         sparkLayerCache =  RenderLayer.of(
         "trails_spark", RenderSetup.builder(SPARK_PIPELINE()).expectedBufferSize(16384).build()
      );
      }
      return sparkLayerCache;
   }
   private static final int[] GROUP_SIZES = new int[]{
      11, 23, 32, 16, 32
   };
   private static RenderPipeline trailFillPipelineCache;
   private static RenderPipeline TRAIL_FILL_PIPELINE() {
      if (trailFillPipelineCache == null) {
         trailFillPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "pipeline/trails/ribbon_fill"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return trailFillPipelineCache;
   }
   public final SliderSetting wave;
   public final Tf ribbonColor;
   private static final double TWO_PI = Math.PI * 2;
   public final SliderSetting height;
   private final List<Vec3d> f799;
   private final Random f803;
   private static final Identifier BLOOM_TEX = Identifier.of("client", "textures/particles/glow.png");
   private final Vector3f f805;
   public final SliderSetting coreWidth;
   public final BooleanSetting lighting;
   private float f809;
   private final List<Trails.Dl> f801;
   public final BooleanSetting thirdPersonOnly;
   private static final List<List<Identifier>> DASH_ANIM_GROUPS = new ArrayList<>();
   private static final double MIN_STEP_SQR = 4.0E-4;
   private final List<Vec3d> f800;
   private static final Function<Identifier, RenderLayer> CUBIC_LAYER;
   private final Vector3f f806;
   private static RenderPipeline cubicPipelineCache;
   private static RenderPipeline CUBIC_PIPELINE() {
      if (cubicPipelineCache == null) {
         cubicPipelineCache = RenderPipelines.register(
         RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
            .withLocation(Identifier.of("client", "pipeline/trails/cubic"))
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withCull(false)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withBlend(BlendFunction.LIGHTNING)
            .build()
      );
      }
      return cubicPipelineCache;
   }
   private static final double TELEPORT_DISTANCE_SQR = 64.0;
   private static RenderLayer trailLineLayerCache;
   private static RenderLayer TRAIL_LINE_LAYER() {
      if (trailLineLayerCache == null) {
         trailLineLayerCache =  RenderLayer.of(
      "trails_ribbon_line",
      RenderSetup.builder(TRAIL_LINE_PIPELINE()).translucent().expectedBufferSize(32768).build()
   );
      }
      return trailLineLayerCache;
   }
   public final ModeSetting colorMode;
   private double f811;
   private final Lf f798;
   public final SliderSetting waveDensity;
   private static final int RIBBONS = 3;
   private static RenderLayer trailFillLayerCache;
   private static RenderLayer TRAIL_FILL_LAYER() {
      if (trailFillLayerCache == null) {
         trailFillLayerCache =  RenderLayer.of(
      "trails_ribbon_fill",
      RenderSetup.builder(TRAIL_FILL_PIPELINE()).translucent().expectedBufferSize(131072).build()
   );
      }
      return trailFillLayerCache;
   }
   public Sf previewButton = Lf.button(this);
   private static final List<Identifier> DASH_TEXTURES = new ArrayList<>();
   private boolean f818;
   private static RenderPipeline sparkPipelineCache;
   private static RenderPipeline SPARK_PIPELINE() {
      if (sparkPipelineCache == null) {
         sparkPipelineCache = RenderPipelines.register(
         RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
            .withLocation(Identifier.of("client", "pipeline/trails/spark"))
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withCull(false)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withBlend(BlendFunction.LIGHTNING)
            .build()
      );
      }
      return sparkPipelineCache;
   }
   public final BooleanSetting motionSmooth;
   public final ModeSetting mode = new ModeSetting(this, "Mode", "Ribbons", "Cubes");
   private static final float TAIL_WIDTH = 0.18F;
   private double f812;
   private float f808;
   private Vec3d f819;
   private final Quaternionf f807;
   private final List<Trails.Dl> f802;
   private final BufferAllocator f804;
   public final SliderSetting dashLength;
   public final SliderSetting ribbonWidth;
   private LivingEntity f814;
   public final SliderSetting length = new SliderSetting(this, "Length", 30.0F, 6.0F, 90.0F, 1.0F).setVisible(() -> {

      return this.mode.is("Ribbons");
   });
   private boolean f813;
   private double f815;

   private static List<Vec3d> m924(List<Vec3d> spine, int subdivisions) {
      int v2 = spine.size();
      if (v2 >= 2 && subdivisions >= 2) {
         ArrayList v3 = new ArrayList((v2 - 1) * subdivisions + 1);

         for (int v4 = 0; v4 < v2 - 1; v4++) {

            Vec3d v5 = (Vec3d)spine.get(Math.max(0, v4 - 1));
            Vec3d v6 = (Vec3d)spine.get(v4);
            Vec3d v7 = (Vec3d)spine.get(v4 + 1);
            Vec3d v8 = (Vec3d)spine.get(Math.min(v2 - 1, v4 + 2));

            for (int v9 = 0; v9 < subdivisions; v9++) {
               v3.add(m925(v5, v6, v7, v8, (double)v9 / (double)subdivisions));
            }
         }

         int temp2 = spine.size();

         v3.add((Vec3d)spine.get(temp2 - 1));
         return v3;
      } else {
         return spine;
      }
   }

   @Override
   protected void onEnable() {
      this.f799.clear();
      this.f800.clear();

      this.f801.clear();

      this.f802.clear();

      this.f808 = 1.0F;
      this.f813 = false;
      this.f818 = false;
      this.f819 = null;
   }

   @Override
   public Lf previewSettings() {
      return this.f798;
   }

   private int m926() {
      if (this.ribbonColorMode.is("Theme")) {
         return Up.client();
      } else {

         if (this.ribbonColorMode.is("Rainbow")) {
            float v1 = (float)((double)(System.currentTimeMillis() % (-1468770996271691125L + 1468770996271695125L)) / 4000.0);
            return Color.HSBtoRGB(v1, 0.85F, 1.0F) | -16777216;
         } else {
            int result = this.ribbonColor.getValue();

            return result;
         }
      }
   }

   private int m934() {
      if (this.colorMode.is("Random")) {
         float result = (float)Math.random();

         int v3 = Color.HSBtoRGB(result, 0.8F, 1.0F);

         return v3 | -16777216;
      } else {
         return Up.client();
      }
   }

   private void m931(MatrixStack matrix, float[] rot, float fCamYaw, float fCamPitch) {
      if (this.rotateMode.is("Camera")) {
         matrix.multiply(this.f807);
      } else {
         matrix.multiply(new Quaternionf().rotateY((float)Math.toRadians((double)rot[0])));

         matrix.multiply(new Quaternionf().rotateX((float)Math.toRadians((double)rot[1])));
      }
   }

   private void m916() {
      if (this.f814 != null && !this.f814.isRemoved()) {
         this.f800.clear();
         int v1 = Math.max(16, this.length.getValue().intValue());
         double result = this.height.getValue().doubleValue();

         double v2 = result;
         Vec3d v4 = new Vec3d(this.f814.getX(), this.f814.getY() + v2, this.f814.getZ());
         float v5 = (float)Math.toRadians((double)this.f814.getYaw());
         Vec3d v6 = new Vec3d((double)MathHelper.sin((double)v5), 0.0, (double)(-MathHelper.cos((double)v5)));
         Vec3d v7 = new Vec3d((double)MathHelper.cos((double)v5), 0.0, (double)MathHelper.sin((double)v5));
         float v8 = (float)((double)(System.currentTimeMillis() % (7494296136414605995L + -7494296136411005995L)) / 1000.0);
         double v9 = 2.8;

         for (int v11 = 0; v11 <= v1; v11++) {
            result = (double)v11;
            double v25 = (double)v1;

            double v12 = result / v25;
            double v14 = (1.0 - v12) * v9;
            double v16 = Math.sin(v12 * Math.PI * 2.5 - (double)v8 * 2.4) * 0.35;
            double v18 = Math.cos(v12 * Math.PI * 2.0 - (double)v8 * 2.0) * 0.18;
            Vec3d v20 = v4.add(v6.multiply(v14)).add(v7.multiply(v16)).add(0.0, v18, 0.0);

            this.f800.add(v20);
         }
      } else {
         this.f800.clear();
      }
   }

   @Override
   public void previewSpawn(Kf c) {

      this.f814 = c.dummy();
      this.m916();
   }

   @Override
   public void previewStop() {
      this.f814 = null;

      this.f800.clear();
   }

   private void m915(LivingEntity entity, List<Vec3d> hist, int maxLen, double hOffset) {
      if (entity == null) {
         hist.clear();
      } else {
         Vec3d v6 = new Vec3d(entity.getX(), entity.getY() + hOffset, entity.getZ());
         if (!hist.isEmpty()) {
            Vec3d v7 = (Vec3d)hist.get(hist.size() - 1);
            if (v7.squaredDistanceTo(v6) > 64.0) {
               hist.clear();
            }
         }

         boolean v12;
         if (entity == EventItemUse.player) {
            v12 = true;
         } else {
            v12 = false;
         }

         boolean v11 = v12;
         boolean v8;
         if (hist.isEmpty()) {
            v8 = v11 && this.f819 != null && this.f819.squaredDistanceTo(v6) > 4.0E-4;
         } else {
            v8 = ((Vec3d)hist.get(hist.size() - 1)).squaredDistanceTo(v6) > 4.0E-4;
         }

         if (v8) {
            if (hist.isEmpty() && v11 && this.f819 != null) {
               hist.add(this.f819);
            }

            hist.add(v6);
         } else if (!hist.isEmpty()) {
            hist.remove(0);
         }

         if (v11) {
            this.f819 = v6;
         }

         while (true) {
            int v12size = hist.size();

            if (v12size <= maxLen) {
               return;
            }

            hist.remove(0);
         }
      }
   }

   private static float m923(double progress) {

      float v2 = (float)MathHelper.clamp(progress * 1.6, 0.0, 1.0);
      double result = (1.0 - progress) * 12.0;

      float v3 = (float)MathHelper.clamp(result, 0.0, 1.0);
      return v2 * v3;
   }

   @EventTarget
   public void onTick(EventRenderModel event) {
      if (EventItemUse.player == null) {
         this.f799.clear();
         this.f800.clear();
         this.f801.clear();
         this.f819 = null;
      } else {
         this.f808 = this.f808 + (1.0F - this.f808) * 0.15F;
         this.f809 = this.f809 + (1.0F - this.f809) * 0.15F;

         if (this.mode.is("Ribbons")) {
            ClientPlayerEntity v5 = EventItemUse.player;
            List temp2 = this.f799;
            int temp3 = this.length.getValue().intValue();
            Float temp4 = this.height.getValue();
            this.m915(v5, temp2, temp3, temp4.doubleValue());
            if (this.f814 != null && !this.f814.isRemoved()) {
               this.m916();
            }
         } else {
            this.m927();
         }
      }
   }

   @Override
   public void previewTick(Kf c) {
      this.f814 = c.dummy();

      this.m916();
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      this.f799.clear();
      this.f800.clear();
      this.f801.clear();
      this.f802.clear();
      this.f804.clear();

      this.f813 = false;
      this.f818 = false;
      this.f819 = null;
   }

   private void m927() {
      if (!this.f813) {
         this.f810 = EventItemUse.player.getX();
         this.f811 = EventItemUse.player.getY();
         this.f812 = EventItemUse.player.getZ();
         this.f813 = true;
      } else {
         long v1 = System.currentTimeMillis();
         int v3 = this.f801.size();

         for (int v4 = 0; v4 < v3; v4++) {
            Trails.Dl v5 = this.f801.get(v4);
            v5.cachedTimePC = Math.min(1.0F, (float)(v1 - v5.startTime) / (float)v5.base.rMTime);
            if (v5.cachedTimePC >= 1.0F && v5.alphaTarget != 0.0F) {
               v5.alphaTarget = 0.0F;
            }

            v5.alphaAnim = v5.alphaAnim + (v5.alphaTarget - v5.alphaAnim) * 0.08F;
         }

         for (int v16 = this.f801.size() - 1; v16 >= 0; v16--) {
            Trails.Dl v19 = this.f801.get(v16);
            if (v19.cachedTimePC >= 1.0F && v19.alphaTarget == 0.0F && v19.alphaAnim < 0.02F) {
               this.f801.remove(v16);
            }
         }

         this.f802.clear();

         for (int v20 = this.f801.size(), v17 = 0; v17 < v20; v17++) {
            Trails.Dl v6 = this.f801.get(v17);
            if (v6.alphaAnim > 0.05F) {
               this.f802.add(v6);
            }
         }

         float v18 = EventItemUse.gameRenderer.getCamera().getPitch();
         boolean v21 = this.motionSmooth.getValue();
         int v22 = this.f802.size();

         for (int v7 = 0; v7 < v22; v7++) {
            Trails.Dl v8 = this.f802.get(v7);
            Trails.Dl v9 = v21 && v7 + 1 < v22 ? this.f802.get(v7 + 1) : null;
            if (v9 != null && v9.base.entityId != v8.base.entityId) {
               v9 = null;
            }

            v8.motionProcess(v9, v1, v18);
            
         }

         double v23 = this.f810;
         double v24 = this.f811;
         double v11 = this.f812;
         double v13 = this.moveLerp.getValue().doubleValue();
         this.f810 = MathHelper.lerp(v13, this.f810, EventItemUse.player.getX());
         this.f811 = MathHelper.lerp(v13, this.f811, EventItemUse.player.getY());
         this.f812 = MathHelper.lerp(v13, this.f812, EventItemUse.player.getZ());
         this.m929(EventItemUse.player, v23, v24, v11);
         this.m928(v13);
      }
   }

   @Override
   protected void onDisable() {
      this.f799.clear();
      this.f800.clear();
      this.f801.clear();
      this.f802.clear();

      this.f804.clear();
      this.f814 = null;
      this.f819 = null;
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.player != null && !(this.f808 < 0.04F)) {
         MatrixStack v2 = e.getMatrixStack();
         Vec3d v3 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         Immediate result = VertexConsumerProvider.immediate(this.f804);

         Immediate v4 = result;
         if (!this.mode.is("Ribbons")) {
            this.m930(e, v4, v3);
         } else {
            boolean v5 = EventItemUse.gameRenderer.getCamera().isThirdPerson();
            if (!this.thirdPersonOnly.getValue() || v5) {

               this.m917(v2, v3, v4, EventItemUse.player, this.f799, e.getTickDelta());
            }

            if (this.f814 != null && !this.f814.isRemoved()) {
               this.m917(v2, v3, v4, this.f814, this.f800, e.getTickDelta());
            }
         }
      }
   }

   private void m929(LivingEntity entity, double lx, double ly, double lz) {
      if (entity != null) {
         double v8 = entity.getX() - lx;
         double v10 = entity.getY() - ly;
         double v12 = entity.getZ() - lz;
         if (!(v8 * v8 + v12 * v12 < 0.0064)) {
            double v14 = Math.sqrt(v8 * v8 + v10 * v10 + v12 * v12);
            int v16 = (int)MathHelper.clamp((float)(v14 / 0.4F), 1.0F, 16.0F);

            for (int v17 = 0; v17 < v16; v17++) {
               float result = (float)(550 + this.f803.nextInt(300));

               int v18 = (int)(result * this.dashLength.getValue());
               this.f801.add(new Trails.Dl(new Trails.Cl(entity, 0.04F, (float)v17 / (float)v16, v18)));
            }
         }
      }
   }

   @Override
   public boolean previewNeedsDummy() {
      return true;
   }

   private static void m932(VertexConsumer buf, Matrix4f mat, float x1, float y1, float x2, float y2, int argb) {
      buf.vertex(mat, x1, y1, 0.0F).texture(0.0F, 0.0F).color(argb);
      buf.vertex(mat, x1, y2, 0.0F).texture(0.0F, 1.0F).color(argb);
      VertexConsumer result = buf.vertex(mat, x2, y2, 0.0F);

      result.texture(1.0F, 1.0F).color(argb);
      buf.vertex(mat, x2, y1, 0.0F).texture(1.0F, 0.0F).color(argb);
   }

   private static float m933(double mx, double mz) {
      double result = Math.atan2(mz, mx);

      return (float)Math.toDegrees(result) - 90.0F;
   }

   private void m928(double lr) {
      if (this.f814 == null || this.f814.isRemoved()) {
         this.f818 = false;
      } else if (!this.f818) {

         this.f815 = this.f814.getX();
         this.f816 = this.f814.getY();
         this.f817 = this.f814.getZ();
         this.f818 = true;
      } else {
         double v3 = this.f815;
         double v5 = this.f816;
         double v7 = this.f817;
         this.f815 = MathHelper.lerp(lr, this.f815, this.f814.getX());
         double temp1 = MathHelper.lerp(lr, this.f816, this.f814.getY());

         this.f816 = temp1;
         this.f817 = MathHelper.lerp(lr, this.f817, this.f814.getZ());
         this.m929(this.f814, v3, v5, v7);
      }
   }

   private void m919(Matrix4f matrix, Vec3d camPos, VertexConsumer lines, List<Vec3d> pts, float[] alphas, float[] flows) {
      int v7 = pts.size();
      if (v7 >= 2) {
         double v8 = camPos.x;
         double v10 = camPos.y;
         double v12 = camPos.z;

         for (int v14 = 0; v14 < v7 - 1; v14++) {
            float v15 = alphas[v14];
            float v16 = alphas[v14 + 1];
            if (!(v15 <= 0.003F) || !(v16 <= 0.003F)) {
               Vec3d v17 = (Vec3d)pts.get(v14);
               Vec3d v18 = (Vec3d)pts.get(v14 + 1);
               float v19 = (float)(v17.x - v8);
               float v20 = (float)(v17.y - v10);
               float v21 = (float)(v17.z - v12);
               float v22 = (float)(v18.x - v8);
               float result = (float)(v18.y - v10);

               float v23 = result;

               float v24 = (float)(v18.z - v12);
               int v25 = Up.replAlpha(-1, v15 * 0.88F * flows[v14]);

               int v26 = Up.replAlpha(-1, v16 * 0.88F * flows[v14 + 1]);
               lines.vertex(matrix, v19, v20, v21).color(v25);
               lines.vertex(matrix, v22, v23, v24).color(v26);
            }
         }
      }
   }

   private List<Vec3d> m920(LivingEntity entity, List<Vec3d> hist, float tickDelta, double hOffset) {
      ArrayList v6 = new ArrayList(hist.size() + 1);
      v6.addAll(hist);
      double v7 = MathHelper.lerp((double)tickDelta, entity.lastRenderX, entity.getX());
      double result = MathHelper.lerp((double)tickDelta, entity.lastRenderY, entity.getY()) + hOffset;

      double v9 = result;
      double v11 = MathHelper.lerp((double)tickDelta, entity.lastRenderZ, entity.getZ());
      Vec3d v13 = new Vec3d(v7, v9, v11);
      if (v6.isEmpty() || ((Vec3d)v6.get(v6.size() - 1)).squaredDistanceTo(v13) > 1.0E-6) {
         v6.add(v13);
      }

      return v6;
   }

   public Trails() {
      this.ribbonWidth = new SliderSetting(this, "Width", 0.12F, 0.02F, 0.6F, 0.01F).setVisible(() -> {
         Boolean result = this.mode.is("Ribbons");

         return result;
      });
      this.spread = new SliderSetting(this, "Spread", 0.25F, 0.0F, 1.5F, 0.05F).setVisible(() -> this.mode.is("Ribbons"));
      this.height = new SliderSetting(this, "Height", 1.0F, 0.0F, 2.5F, 0.05F).setVisible(() -> {
         boolean result = this.mode.is("Ribbons");

         return result;
      });
      this.thirdPersonOnly = new BooleanSetting(this, "Third person only", false)
         .setVisible(() -> this.mode.is("Ribbons"));
      this.ribbonColorMode = new ModeSetting(this, "Ribbon color", "Theme", "Custom", "Rainbow").setVisible(() -> {

         return this.mode.is("Ribbons");
      });
      this.ribbonColor = new Tf(this, "Ribbon color", -9707009).setVisible(() -> {
         if (this.mode.is("Ribbons")) {

            if (this.ribbonColorMode.is("Custom")) {
               return true;
            }
         }

         return false;
      });
      this.wave = new SliderSetting(this, "Wave", 0.18F, 0.0F, 1.0F, 0.01F).setVisible(() -> {

         return this.mode.is("Ribbons");
      });
      this.waveSpeed = new SliderSetting(this, "Wave speed", 1.5F, 0.0F, 6.0F, 0.1F).setVisible(() -> {

         return this.mode.is("Ribbons");
      });
      this.waveDensity = new SliderSetting(this, "Wave density", 0.35F, 0.05F, 1.5F, 0.05F)
         .setVisible(() -> {

            return this.mode.is("Ribbons");
         });
      this.glow = new SliderSetting(this, "Glow", 1.0F, 0.0F, 2.5F, 0.05F).setVisible(() -> {
         Boolean result = this.mode.is("Ribbons");

         return result;
      });
      this.coreWidth = new SliderSetting(this, "Core", 0.35F, 0.05F, 1.0F, 0.05F).setVisible(() -> {

         return this.mode.is("Ribbons");
      });
      this.flowSpeed = new SliderSetting(this, "Flow speed", 1.2F, 0.0F, 5.0F, 0.1F).setVisible(() -> {

         return this.mode.is("Ribbons");
      });
      this.colorMode = new ModeSetting(this, "Color", "Client", "Random").setVisible(() -> {

         return this.mode.is("Cubes");
      });
      this.rotateMode = new ModeSetting(this, "Rotation", "Movement", "Camera").setVisible(() -> {

         return this.mode.is("Cubes");
      });
      this.dashLength = new SliderSetting(this, "Trail length", 0.75F, 0.5F, 1.5F, 0.01F).setVisible(() -> {
         boolean result = this.mode.is("Cubes");

         return result;
      });
      this.moveLerp = new SliderSetting(this, "Move Lerp", 0.2F, 0.1F, 0.5F, 0.01F).setVisible(() -> {

         return this.mode.is("Cubes");
      });
      this.motionSmooth = new BooleanSetting(this, "Smoothing", false).setVisible(() -> {
         boolean result = this.mode.is("Cubes");

         return result;
      });
      this.dashSegs = new BooleanSetting(this, "Segments", false).setVisible(() -> {

         return this.mode.is("Cubes");
      });
      this.dashDots = new BooleanSetting(this, "Dots", true).setVisible(() -> {
         boolean result = this.mode.is("Cubes");
         return result;
      });
      this.lighting = new BooleanSetting(this, "Cube glow", true).setVisible(() -> {
         boolean result = this.mode.is("Cubes");

         return result;
      });
      this.f798 = Lf.withoutInterval(this, 4.0F, 0.0F);
      this.f799 = new ArrayList<>();
      this.f800 = new ArrayList<>();
      this.f801 = new ArrayList<>();
      this.f802 = new ArrayList<>();
      this.f803 = new Random(-2848779747230423941L + 2848779748464991832L);
      this.f804 = new BufferAllocator(262144);
      this.f805 = new Vector3f();
      this.f806 = new Vector3f();
      this.f807 = new Quaternionf();
      this.f808 = 0.0F;
      this.f809 = 0.0F;
      this.f813 = false;
      this.f818 = false;
      this.f819 = null;
   }

   private static float m922(double progress) {
      double result = 0.18F + 0.82F * progress;

      return (float)result;
   }

   private void m917(MatrixStack matrices, Vec3d camPos, Immediate immediate, LivingEntity entity, List<Vec3d> hist, float tickDelta) {
      if (entity != null) {
         if (hist.size() >= 2) {
            List v7 = this.m920(entity, hist, tickDelta, this.height.getValue().doubleValue());
            if (v7.size() < 2) {
               return;
            }

            List v8 = m924(v7, 4);
            if (v8.size() < 2) {
               return;
            }

            int v9 = this.m926();
            float v10 = (float)((double)(System.currentTimeMillis() % (2126788382714005799L + -2126788382710405799L)) / 1000.0);
            float v11 = this.ribbonWidth.getValue();
            double v12 = this.spread.getValue().doubleValue();
            double v14 = this.wave.getValue().doubleValue();
            double v16 = this.waveDensity.getValue().doubleValue();
            double v18 = (double)v10 * this.waveSpeed.getValue().doubleValue();
            float v20 = this.glow.getValue();
            float v21 = this.coreWidth.getValue();
            float v22 = this.flowSpeed.getValue();
            Matrix4f v23 = matrices.peek().getPositionMatrix();
            ArrayList<Trails.Gl> v24 = new ArrayList<>(3);

            for (int v25 = 0; v25 < 3; v25++) {
               double v26 = (double)(v25 - 1) * v12;
               double v28 = (double)v25 * (Math.PI * 2) / 3.0;
               ArrayList v30 = new ArrayList(v8.size());
               float[] v31 = new float[v8.size()];
               float[] v32 = new float[v8.size()];
               float[] v33 = new float[v8.size()];

               for (int v34 = 0; v34 < v8.size(); v34++) {
                  double v35 = (double)v34 / (double)(v8.size() - 1);
                  Vec3d v37 = m921(v8, v34);
                  Vec3d v38 = (Vec3d)v8.get(v34);
                  double v39 = (double)v34 * v16 + v18 + v28;
                  double v41 = v26 + Math.sin(v39) * v14;
                  double v43 = Math.cos(v39) * v14 * 0.6;
                  v30.add(v38.add(v37.multiply(v41)).add(0.0, v43, 0.0));
                  v31[v34] = v11 * m922(v35);
                  v32[v34] = m923(v35) * this.f808;

                  v33[v34] = 0.82F + 0.32F * (float)Math.sin((v35 * 5.0 - (double)(v10 * v22)) * (Math.PI * 2));
               }

               v24.add(new Trails.Gl(v30, v31, v32, v33));
            }

            VertexConsumer v48 = immediate.getBuffer(TRAIL_FILL_LAYER());

            for (Trails.Gl v27 : v24) {
               this.m918(v23, camPos, v48, v27.points, v27.widths, v27.alphas, v27.flows, v9, v20, v21);
            }

            immediate.draw(TRAIL_FILL_LAYER());
            VertexConsumer v50 = immediate.getBuffer(TRAIL_LINE_LAYER());

            for (Trails.Gl v52 : v24) {
               this.m919(v23, camPos, v50, v52.points, v52.alphas, v52.flows);
            }

            immediate.draw(TRAIL_LINE_LAYER());
            return;
         }

         
      }
   }

   private static Vec3d m921(List<Vec3d> path, int index) {
      Vec3d v2 = (Vec3d)path.get(Math.max(0, index - 1));
      Vec3d result = (Vec3d)path.get(Math.min(path.size() - 1, index + 1));

      Vec3d v3 = result;
      double v4 = v3.x - v2.x;
      double v6 = v3.z - v2.z;
      double v8 = Math.sqrt(v4 * v4 + v6 * v6);
      double v15;
      int v13 = (v15 = v8 - 1.0E-5) == 0.0 ? 0 : (v15 < 0.0 ? -1 : 1);

      return v13 < 0 ? new Vec3d(1.0, 0.0, 0.0) : new Vec3d(-v6 / v8, 0.0, v4 / v8);
   }

   private void m930(EventTrace e, Immediate immediate, Vec3d cam) {
      if (!this.f802.isEmpty()) {
         float v4 = e.getTickDelta();
         float v5 = this.f808;
         float v6 = this.f809;
         int v7 = this.f802.size();
         long v8 = System.currentTimeMillis();

         MatrixStack v10 = e.getMatrixStack();
         double v11 = cam.x;
         double v13 = cam.y;
         double v15 = cam.z;
         float v17 = EventItemUse.gameRenderer.getCamera().getYaw();
         float v18 = EventItemUse.gameRenderer.getCamera().getPitch();
         Quaternionf v19 = EventItemUse.gameRenderer.getCamera().getRotation();
         v19.transform(this.f805.set(1.0F, 0.0F, 0.0F));
         v19.transform(this.f806.set(0.0F, 1.0F, 0.0F));
         this.f807.identity().rotateY((float)Math.toRadians((double)(-v17))).rotateX((float)Math.toRadians((double)v18));

         for (int v20 = 0; v20 < v7; v20++) {
            Trails.Dl v21 = this.f802.get(v20);
            Identifier v22 = v21.dashTexture.getCurrent(v8);
            if (v22 != null) {
               float v23 = v21.alphaAnim * v5;
               float v24 = 4.224F * v23 * 0.3F;
               int v25 = v21.color;
               v10.push();
               v10.translate(v21.getRenderX(v4) - v11, v21.getRenderY(v4) - v13, v21.getRenderZ(v4) - v15);
               this.m931(v10, v21.rotate, v17, v18);
               v10.scale(-0.1F, -0.1F, 0.1F);
               m932(
                  immediate.getBuffer(CUBIC_LAYER.apply(v22)),
                  v10.peek().getPositionMatrix(),
                  -v24,
                  -v24,
                  v24,
                  v24,
                  Up.replAlpha(v25, v23)
               );
               v10.pop();
            }
         }

         if (this.lighting.getValue() && v6 > 0.01F) {
            VertexConsumer v29 = immediate.getBuffer(CUBIC_LAYER.apply(BLOOM_TEX));
            float v30 = 0.5F * v6;

            for (int v31 = 0; v31 < v7; v31++) {
               Trails.Dl v32 = this.f802.get(v31);
               float v33 = v32.alphaAnim * v5;
               int v34 = v32.color;
               int v26 = Up.overCol(v34, -1, 0.18F);
               v10.push();
               v10.translate(v32.getRenderX(v4) - v11, v32.getRenderY(v4) - v13, v32.getRenderZ(v4) - v15);
               v10.multiply(this.f807);
               v10.scale(-0.1F, -0.1F, 0.1F);
               Matrix4f v27 = v10.peek().getPositionMatrix();
               m932(v29, v27, -v30 * 6.0F, -v30 * 6.0F, v30 * 6.0F, v30 * 6.0F, Up.swapAlpha(v26, 15.0F * v33));
               m932(v29, v27, -v30 * 2.2F, -v30 * 2.2F, v30 * 2.2F, v30 * 2.2F, Up.swapAlpha(v26, 70.0F * v33));
               v10.pop();
            }
         }

         immediate.draw();
      }
   }

   static {
      for (int v0 = 1; v0 <= 21; v0++) {
         DASH_TEXTURES.add(Identifier.of("client", "textures/dash_cubes/dashcubic" + v0 + ".png"));
      }

      for (int v6 = 1; v6 <= GROUP_SIZES.length; v6++) {
         ArrayList v1 = new ArrayList();

         for (int v2 = 1; v2 <= GROUP_SIZES[v6 - 1]; v2++) {
            v1.add(
               Identifier.of(
                  "client", "textures/dash_cubes/group_dashs/group" + v6 + "/dashcubic" + v2 + ".png"
               )
            );
         }

         DASH_ANIM_GROUPS.add(v1);
      }




      CUBIC_LAYER = Util.memoize(tex -> {
         String result = "trails_cubic";
         Builder temp1 = RenderSetup.builder(CUBIC_PIPELINE()).texture("Sampler0", tex).translucent();
         int temp2 = 1536;

         return RenderLayer.of(result, temp1.expectedBufferSize(temp2).build());
      });
   }

   private static Vec3d m925(Vec3d p0, Vec3d p1, Vec3d p2, Vec3d p3, double t) {
      double v6 = t * t;
      double v8 = v6 * t;
      double v10 = -0.5 * v8 + v6 - 0.5 * t;
      double v12 = 1.5 * v8 - 2.5 * v6 + 1.0;

      double v14 = -1.5 * v8 + 2.0 * v6 + 0.5 * t;
      double result = 0.5 * v8 - 0.5 * v6;

      double v16 = result;
      Vec3d v21 = new Vec3d(0.0, 0.0, 0.0);
      double temp2 = p0.x * v10 + p1.x * v12 + p2.x * v14 + p3.x * v16;
      double temp3 = p0.y * v10 + p1.y * v12;

      v21 = new Vec3d(temp2,
         temp3 + p2.y * v14 + p3.y * v16,
         p0.z * v10 + p1.z * v12 + p2.z * v14 + p3.z * v16);
      return v21;
   }

   private void m918(
      Matrix4f matrix,
      Vec3d camPos,
      VertexConsumer fill,
      List<Vec3d> pts,
      float[] widths,
      float[] alphas,
      float[] flows,
      int baseColor,
      float glowVal,
      float coreWidthVal
   ) {
      int v11 = pts.size();
      if (v11 >= 2) {
         Vec3d[] v12 = new Vec3d[v11];

         for (int v13 = 0; v13 < v11; v13++) {
            Vec3d v14 = (Vec3d)pts.get(Math.max(0, v13 - 1));
            Vec3d v15 = (Vec3d)pts.get(Math.min(v11 - 1, v13 + 1));
            Vec3d v16 = v15.subtract(v14);
            Vec3d v17 = camPos.subtract((Vec3d)pts.get(v13));
            Vec3d v18 = v16.crossProduct(v17);
            double v19 = v18.length();
            if (v19 < 1.0E-6) {
               v12[v13] = new Vec3d(0.0, 1.0, 0.0);
            } else {
               v12[v13] = v18.multiply(1.0 / v19);
            }
         }

         double v67 = camPos.x;
         double v68 = camPos.y;
         double v69 = camPos.z;

         for (int v70 = 0; v70 < v11 - 1; v70++) {
            Vec3d v20 = (Vec3d)pts.get(v70);
            Vec3d v21 = (Vec3d)pts.get(v70 + 1);
            float v22 = alphas[v70];
            float v23 = alphas[v70 + 1];
            if (!(v22 <= 0.003F) || !(v23 <= 0.003F)) {
               float v24 = widths[v70];
               float v25 = widths[v70 + 1];
               float v26 = flows[v70];
               float v27 = flows[v70 + 1];
               Vec3d v28 = v12[v70];
               Vec3d v29 = v12[v70 + 1];
               float v30 = (float)(v20.x - v67);
               float v31 = (float)(v20.y - v68);
               float v32 = (float)(v20.z - v69);
               float v33 = (float)(v21.x - v67);
               float v34 = (float)(v21.y - v68);
               float v35 = (float)(v21.z - v69);
               float v36 = v24 * 3.0F * glowVal;
               float v37 = v25 * 3.0F * glowVal;
               float v38 = (float)(v28.x * (double)v36);
               float v39 = (float)(v28.y * (double)v36);
               float v40 = (float)(v28.z * (double)v36);
               float v41 = (float)(v29.x * (double)v37);
               float v42 = (float)(v29.y * (double)v37);
               float v43 = (float)(v29.z * (double)v37);
               int v44 = Up.replAlpha(baseColor, v22 * 0.35F * v26 * glowVal);
               int v45 = Up.replAlpha(baseColor, v23 * 0.35F * v27 * glowVal);
               int v46 = Up.replAlpha(baseColor, 0.0F);
               fill.vertex(matrix, v30 - v38, v31 - v39, v32 - v40).color(v46);
               fill.vertex(matrix, v30, v31, v32).color(v44);
               fill.vertex(matrix, v33, v34, v35).color(v45);
               fill.vertex(matrix, v33 - v41, v34 - v42, v35 - v43).color(v46);
               fill.vertex(matrix, v30, v31, v32).color(v44);
               fill.vertex(matrix, v30 + v38, v31 + v39, v32 + v40).color(v46);
               fill.vertex(matrix, v33 + v41, v34 + v42, v35 + v43).color(v46);
               fill.vertex(matrix, v33, v34, v35).color(v45);
               float v47 = (float)(v28.x * (double)v24);
               float v48 = (float)(v28.y * (double)v24);
               float v49 = (float)(v28.z * (double)v24);
               float v50 = (float)(v29.x * (double)v25);
               float v51 = (float)(v29.y * (double)v25);
               float v52 = (float)(v29.z * (double)v25);
               int v53 = Up.replAlpha(baseColor, v22 * 0.82F * v26);
               int v54 = Up.replAlpha(baseColor, v23 * 0.82F * v27);
               int v55 = Up.replAlpha(baseColor, 0.0F);
               float temp2 = v30 - v47;
               float temp3 = v31 - v48;

               fill.vertex(matrix, temp2, temp3, v32 - v49).color(v55);
               fill.vertex(matrix, v30, v31, v32).color(v53);
               fill.vertex(matrix, v33, v34, v35).color(v54);
               fill.vertex(matrix, v33 - v50, v34 - v51, v35 - v52).color(v55);
               fill.vertex(matrix, v30, v31, v32).color(v53);
               fill.vertex(matrix, v30 + v47, v31 + v48, v32 + v49).color(v55);
               fill.vertex(matrix, v33 + v50, v34 + v51, v35 + v52).color(v55);
               fill.vertex(matrix, v33, v34, v35).color(v54);
               float v56 = v24 * coreWidthVal;
               float v57 = v25 * coreWidthVal;
               float v58 = (float)(v28.x * (double)v56);
               float v59 = (float)(v28.y * (double)v56);
               float v60 = (float)(v28.z * (double)v56);
               float v61 = (float)(v29.x * (double)v57);
               float v62 = (float)(v29.y * (double)v57);
               float v63 = (float)(v29.z * (double)v57);
               int v64 = Up.replAlpha(-1, v22 * 0.95F * v26);
               int v65 = Up.replAlpha(-1, v23 * 0.95F * v27);
               fill.vertex(matrix, v30 - v58, v31 - v59, v32 - v60).color(v55);
               fill.vertex(matrix, v30, v31, v32).color(v64);
               fill.vertex(matrix, v33, v34, v35).color(v65);
               fill.vertex(matrix, v33 - v61, v34 - v62, v35 - v63).color(v55);
               fill.vertex(matrix, v30, v31, v32).color(v64);
               fill.vertex(matrix, v30 + v58, v31 + v59, v32 + v60).color(v55);
               fill.vertex(matrix, v33 + v61, v34 + v62, v35 + v63).color(v55);
               fill.vertex(matrix, v33, v34, v35).color(v65);
            }
         }
      }
   }

   @Override
   public void previewStart(Kf c) {

      this.f814 = c.dummy();
      this.m916();
   }

   @Environment(EnvType.CLIENT)
   private static class Cl {
      double motionY;
      double prevPosZ;
      double posY;
      final int entityId;
      double prevPosY;
      final float yaw;
      final int rMTime;
      double motionX;
      double motionZ;
      double posZ;
      double posX;
      final float prevYaw;
      double prevPosX;

      Cl(LivingEntity entity, float spd, float offsetPC, int rmTime) {
         this.entityId = entity.getId();
         this.rMTime = rmTime;
         this.yaw = entity.getYaw();
         this.prevYaw = entity.lastYaw;
         double v5 = -(entity.lastRenderX - entity.getX());
         double v7 = -(entity.lastRenderY - entity.getY());
         double v9 = -(entity.lastRenderZ - entity.getZ());
         this.motionX = v5;
         this.motionY = v7;
         this.motionZ = v9;
         float v11 = entity.getHeight();
         float v12 = entity.isSubmergedInWater() ? 2.4F : 1.0F;
         this.posX = entity.lastRenderX - v5 * (double)offsetPC + -0.0875 + 0.175 * Math.random();
         this.posY = entity.lastRenderY - v7 * (double)offsetPC + (double)(v11 / v12) / 3.0 + (double)(v11 / v12) / 4.0 * Math.random() * 2.7;
         this.posZ = entity.lastRenderZ - v9 * (double)offsetPC + -0.0875 + 0.175 * Math.random();
         this.prevPosX = this.posX;
         this.prevPosY = this.posY;
         this.prevPosZ = this.posZ;
         this.motionX *= (double)spd;
         this.motionY *= (double)spd;
         this.motionZ *= (double)spd;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private final class Dl {
      final float[] rotate = new float[2];
      float cachedTimePC;
      final Trails.Cl base;
      final Trails.fl dashTexture;
      float alphaTarget;
      float alphaAnim;
      final int color;
      final List<Trails.el> sparks = new ArrayList<>();
      final long startTime = System.currentTimeMillis();

      void motionProcess(Trails.Dl next, long nowMs, float cameraPitch) {
         this.base.prevPosX = this.base.posX;
         this.base.prevPosY = this.base.posY;
         this.base.prevPosZ = this.base.posZ;
         this.base.motionX = (next != null ? next.base.motionX : this.base.motionX) / 1.05;

         this.base.posX = this.base.posX + 5.0 * this.base.motionX;
         this.base.motionY = (next != null ? next.base.motionY : this.base.motionY) / 1.05;

         this.base.posY = this.base.posY + 5.0 * this.base.motionY / (this.base.motionY < 0.0 ? 1.0 : 3.5);
         this.base.motionZ = (next != null ? next.base.motionZ : this.base.motionZ) / 1.05;
         this.base.posZ = this.base.posZ + 5.0 * this.base.motionZ;
         this.recomputeRotate(cameraPitch);
         int v5 = this.sparks.size();

         for (int v6 = 0; v6 < v5; v6++) {
            this.sparks.get(v6).update(nowMs);
         }

         for (int v9 = this.sparks.size() - 1; v9 >= 0; v9--) {
            if (this.sparks.get(v9).dead) {
               this.sparks.remove(v9);
            }
         }
      }

      double getRenderX(float pt) {
         double result = this.base.prevPosX + (this.base.posX - this.base.prevPosX) * (double)pt;

         return result;
      }

      Dl(Trails.Cl base) {
         this.alphaAnim = 1.0F;
         this.alphaTarget = 1.0F;
         this.cachedTimePC = 0.0F;
         this.base = base;
         this.color = Trails.this.m934();
         this.dashTexture = Trails.this.new fl();
         this.recomputeRotate(EventItemUse.gameRenderer.getCamera().getPitch());
      }

      double getRenderY(float pt) {

         double temp1 = this.base.posY - this.base.prevPosY;

         temp1 *= (double)pt;

         return this.base.prevPosY + temp1;
      }

      void recomputeRotate(float cameraPitch) {

         double result = this.base.motionX * this.base.motionX;

         double v2 = Math.sqrt(result + this.base.motionZ * this.base.motionZ);
         if (v2 < 5.0E-4) {
            this.rotate[0] = (float)(360.0 * Math.random());
            this.rotate[1] = cameraPitch;
         } else {
            float v4 = Trails.m933(this.base.motionX, this.base.motionZ);
            this.rotate[0] = v4 - 60.0F - (this.base.prevYaw - this.base.yaw) * 3.0F;
            float v5 = Math.abs(v4 + 26.3F - this.base.yaw) % 360.0F;
            if (v5 > 180.0F) {
               v5 = 360.0F - v5;
            }

            this.rotate[1] = !(v5 < 10.0F) && !(v5 > 160.0F) ? cameraPitch : -90.0F;
         }
      }

      double getRenderZ(float pt) {

         return this.base.prevPosZ + (this.base.posZ - this.base.prevPosZ) * (double)pt;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static class el {
      final double cosYaw;
      final double spd;
      float cachedAlphaPC;
      final double cosPitchOffset;
      double prevY;
      double prevZ;
      boolean dead = false;
      final long startTime;
      final double sinYaw;
      double posX;
      double posY;
      double prevX;
      double posZ;

      double getRenderY(float pt) {
         return this.prevY + (this.posY - this.prevY) * (double)pt;
      }

      el() {
         this.cachedAlphaPC = 1.0F;
         this.spd = Math.random() / 50.0;
         this.startTime = System.currentTimeMillis();
         double v1 = Math.random() * Math.PI * 2.0;
         double v3 = Math.toRadians(-90.0 + Math.random() * 180.0 - 90.0);
         this.sinYaw = Math.sin(v1);
         this.cosYaw = Math.cos(v1);
         this.cosPitchOffset = Math.cos(v3);
      }

      void update(long nowMs) {
         float v3 = MathHelper.clamp((float)(nowMs - this.startTime) / 1000.0F, 0.0F, 1.0F);
         float v10;
         int temp1 = (v10 = v3 - 1.0F) == 0.0F ? 0 : (v10 < 0.0F ? -1 : 1);

         this.dead = temp1 >= 0;
         this.cachedAlphaPC = 1.0F - v3;
         this.prevX = this.posX;
         this.prevY = this.posY;
         this.prevZ = this.posZ;
         double v7 = this.posX + this.sinYaw * this.spd;

         this.posX = v7;
         this.posY = this.posY + this.cosPitchOffset * this.spd;

         this.posZ = this.posZ + this.cosYaw * this.spd;
      }

      double getRenderX(float pt) {

         return this.prevX + (this.posX - this.prevX) * (double)pt;
      }

      double getRenderZ(float pt) {

         return this.prevZ + (this.posZ - this.prevZ) * (double)pt;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private class fl {
      private final long f796 = System.currentTimeMillis();
      private final long f797;
      private final List<Identifier> f794;
      private final boolean f795;

      fl() {
         boolean v2 = Trails.this.f803.nextInt(100) > 40 && !Trails.DASH_ANIM_GROUPS.isEmpty();
         this.f795 = v2;
         if (v2) {
            this.f794 = Trails.DASH_ANIM_GROUPS.get(Trails.this.f803.nextInt(Trails.DASH_ANIM_GROUPS.size()));
            this.f797 = (long)((float)(550 + Trails.this.f803.nextInt(300)) * Trails.this.dashLength.getValue());
         } else {
            this.f794 = Trails.DASH_TEXTURES.isEmpty() ? List.of() : List.of(Trails.DASH_TEXTURES.get(Trails.this.f803.nextInt(Trails.DASH_TEXTURES.size())));
            this.f797 = 0L;
         }
      }

      Identifier getCurrent(long nowMs) {
         if (this.f794.isEmpty()) {
            return null;
         } else if (this.f795 && this.f794.size() > 1 && this.f797 > 0L) {

            int v3 = (int)((nowMs - this.f796) / (6319398126273176674L + -6319398126273176594L) % (long)this.f794.size());
            Object result = this.f794.get(v3);

            return (Identifier)result;
         } else {
            return this.f794.get(0);
         }
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static final class Gl {
      final float[] flows;
      final List<Vec3d> points;
      final float[] alphas;
      final float[] widths;

      Gl(List<Vec3d> points, float[] widths, float[] alphas, float[] flows) {
         this.points = points;
         this.widths = widths;
         this.alphas = alphas;
         this.flows = flows;
      }

      
   }
}
