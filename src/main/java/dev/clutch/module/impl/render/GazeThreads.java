package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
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
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.module.impl.combat.AntiBot;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.Hu;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Gaze Threads",
   desc = "Glowing threads from those watching you",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class GazeThreads extends Module {
   private float f663;
   public final BooleanSetting friends;
   public final SliderSetting range = new SliderSetting(this, "Range", 32.0F, 8.0F, 64.0F, 1.0F);
   public final BooleanSetting glow;
   private long f662;
   private final Map<UUID, GazeThreads.Lj> f660;
   private final BufferAllocator f661;
   private static RenderLayer ribbonLayerCache;
   private static RenderLayer RIBBON_LAYER() {
      if (ribbonLayerCache == null) {
         ribbonLayerCache =  RenderLayer.of(
      "gaze_threads_ribbon",
      RenderSetup.builder(GazeThreads.RIBBON_PIPELINE()).expectedBufferSize(16384).build()
   );
      }
      return ribbonLayerCache;
   }
   public final SliderSetting width;
   public final SliderSetting cone = new SliderSetting(this, "View cone", 25.0F, 10.0F, 60.0F, 1.0F);
   public final BooleanSetting warn;
   public final SliderSetting flowSpeed;
   private static final int MAX_THREADS = 8;
   public final BooleanSetting los;
   private static final int POINTS = 22;
   private static RenderPipeline ribbonPipelineCache;
   private static RenderPipeline RIBBON_PIPELINE() {
      if (ribbonPipelineCache == null) {
         ribbonPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "gaze_threads_ribbon"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
      }
      return ribbonPipelineCache;
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null && !this.f660.isEmpty()) {
         float v2 = e.getTickDelta();
         long v3 = System.currentTimeMillis();
         Vec3d v5 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         Vec3d v6 = EventItemUse.player.getLerpedPos(v2).add(0.0, (double)EventItemUse.player.getStandingEyeHeight(), 0.0);
         ArrayList<GazeThreads.Mj> v7 = new ArrayList<>();

         for (Entity v9 : EventItemUse.world.getEntities()) {
            if (v9 instanceof PlayerEntity) {
               PlayerEntity v10 = (PlayerEntity)v9;
               GazeThreads.Lj v11 = this.f660.get(v10.getUuid());
               if (v11 != null && !(v11.factor < 0.05F)) {
                  Vec3d v12 = v10.getLerpedPos(v2).add(0.0, (double)v10.getStandingEyeHeight(), 0.0);
                  v7.add(new GazeThreads.Mj(v12, v11.factor, v11.index));
                  if (v7.size() >= 8) {
                     break;
                  }
               }
            }
         }

         if (!v7.isEmpty()) {
            v7.sort((a, b) -> {

               return Float.compare(b.factor(), a.factor());
            });
            MatrixStack v36 = e.getMatrixStack();
            Matrix4f v37 = v36.peek().getPositionMatrix();
            Immediate v38 = VertexConsumerProvider.immediate(this.f661);
            double v39 = Math.tan(Math.toRadians((double)((Integer)EventItemUse.options.getFov().getValue()).floatValue()) / 2.0);
            double v13 = 2.0 * v39 / (double)Math.max(1, EventItemUse.getWindow().getFramebufferHeight());
            float v15 = this.width.getValue();
            VertexConsumer v16 = v38.getBuffer(RIBBON_LAYER());

            for (int v17 = 0; v17 < v7.size(); v17++) {
               GazeThreads.Mj v18 = (GazeThreads.Mj)v7.get(v17);
               List v19 = this.m735(v18.from(), v6, v17, v3);
               int v20 = v19.size();
               Vec3d[] v21 = new Vec3d[v20];
               Vec3d[] v22 = new Vec3d[v20];
               Vec3d v23 = new Vec3d(0.0, 1.0, 0.0);

               for (int v24 = 0; v24 < v20; v24++) {
                  v21[v24] = ((Vec3d)v19.get(v24)).subtract(v5);
                  Vec3d v25 = ((Vec3d)v19.get(Math.min(v24 + 1, v20 - 1))).subtract((Vec3d)v19.get(Math.max(v24 - 1, 0)));
                  Vec3d v26 = v25.crossProduct(v21[v24]);
                  v22[v24] = v23 = v26.lengthSquared() < 1.0E-8 ? v23 : v26.normalize();
               }

               int v49 = Up.fade(v17 * (53) + 10);
               int v51 = Up.getColor(255, 60, 60, 255);

               for (int v53 = 0; v53 < v20 - 1; v53++) {
                  float v27 = (float)v53 / (float)(v20 - 1);
                  float v28 = 0.7F
                     + 0.3F * (float)Math.sin((double)v27 * Math.PI * 6.0 - (double)v3 / 1000.0 * 4.0 * (double)this.flowSpeed.getValue().floatValue());
                  int v29 = m737(v49, v51, v18.factor(), v28);
                  double temp5 = (double)(v27 + 1.0F / (float)(v20 - 1)) * Math.PI;

                  int v30 = m737(
                     v49,
                     v51,
                     v18.factor(),
                     0.7F + 0.3F * (float)Math.sin(temp5 * 6.0 - (double)v3 / 1000.0 * 4.0 * (double)this.flowSpeed.getValue().floatValue())
                  );
                  float v31 = (float)(0.5 * (double)v15 * (0.4 + 0.6 * (double)v18.factor()) * v21[v53].length() * v13);
                  float v32 = (float)(0.5 * (double)v15 * (0.4 + 0.6 * (double)v18.factor()) * v21[v53 + 1].length() * v13);
                  Vec3d v33 = v22[v53].multiply((double)v31);
                  Vec3d v34 = v22[v53 + 1].multiply((double)v32);
                  m738(v16, v37, v21[v53].subtract(v33), v29);
                  m738(v16, v37, v21[v53 + 1].subtract(v34), v30);
                  m738(v16, v37, v21[v53 + 1].add(v34), v30);
                  m738(v16, v37, v21[v53].add(v33), v29);
               }
            }

            v38.draw(RIBBON_LAYER());
            if (this.glow.getValue()) {
               VertexConsumer v40 = v38.getBuffer(
                  Particles.ROMB_ESP.apply(Identifier.of("client", "textures/visuals/particles_2.png"))
               );
               Quaternionf v41 = EventItemUse.gameRenderer.getCamera().getRotation();

               for (int v42 = 0; v42 < v7.size(); v42++) {
                  GazeThreads.Mj v43 = (GazeThreads.Mj)v7.get(v42);
                  List v44 = this.m735(v43.from(), v6, v42, v3);

                  for (int v45 = 0; v45 < 2; v45++) {
                     float v47 = (float)(
                        ((double)v3 / 1000.0 * 0.35 * (double)this.flowSpeed.getValue().floatValue() + (double)v45 * 0.5 + (double)v42 * 0.13) % 1.0
                     );
                     Vec3d v50 = this.m736(v44, v47).subtract(v5);
                     int v52 = Up.fade(v42 * (53) + 10);
                     int v54 = Up.replAlpha(
                        Up.overCol(
                           v52, Up.getColor(255, 70, 70, 255), v43.factor()
                        ),
                        (int)(200.0F * v43.factor())
                     );
                     this.m739(v40, v36, v41, v50, 0.09F + 0.06F * v43.factor(), v54);
                  }

                  Vec3d v46 = v43.from().subtract(v5);
                  int v48 = Up.replAlpha(
                     Up.overCol(
                        Up.fade(v42 * (53) + 10),
                        Up.getColor(255, 70, 70, 255),
                        v43.factor()
                     ),
                     (int)(120.0F * v43.factor())
                  );
                  this.m739(v40, v36, v41, v46, 0.22F + 0.1F * v43.factor(), v48);
               }

               v38.draw(
                  Particles.ROMB_ESP.apply(Identifier.of("client", "textures/visuals/particles_2.png"))
               );
            }
         }
      }
   }

   private static int m737(int calm, int alarm, float factor, float flow) {
      int v4 = Up.overCol(calm, alarm, MathHelper.clamp(factor, 0.0F, 1.0F));
      int v5 = v4 >> 16 & 255;
      int result = v4 >> 8;

      int v6 = result & 255;
      int v7 = v4 & 255;
      float v12 = MathHelper.clamp(flow, 0.3F, 1.0F);
      float temp1 = 0.35F + 0.65F * factor;

      float v8 = v12 * temp1;
      return (int)(200.0F * v8) << 24 | v5 << 16 | v6 << 8 | v7;
   }

   private void m739(VertexConsumer buf, MatrixStack matrices, Quaternionf camRot, Vec3d rel, float size, int color) {
      if ((color >> 24 & 255) > 0) {
         matrices.push();
         matrices.translate(rel.x, rel.y, rel.z);
         matrices.multiply(camRot);
         Matrix4f v7 = matrices.peek().getPositionMatrix();
         buf.vertex(v7, -size, -size, 0.0F)
            .color(color)
            .texture(0.0F, 1.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
         VertexConsumer result = buf.vertex(v7, size, -size, 0.0F);

         result.color(color)
            .texture(1.0F, 1.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
         buf.vertex(v7, size, size, 0.0F)
            .color(color)
            .texture(1.0F, 0.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
         buf.vertex(v7, -size, size, 0.0F)
            .color(color)
            .texture(0.0F, 0.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
         matrices.pop();
      }
   }

   @Override
   protected void onDisable() {
      this.f660.clear();
      this.f663 = 0.0F;
      super.onDisable();
   }

   public GazeThreads() {
      this.width = new SliderSetting(this, "Thread thickness", 2.0F, 1.0F, 4.0F, 0.5F);
      this.flowSpeed = new SliderSetting(this, "Flow speed", 1.2F, 0.2F, 3.0F, 0.1F);
      this.glow = new BooleanSetting(this, "Glow", true);
      this.friends = new BooleanSetting(this, "Friend threads", false);
      this.los = new BooleanSetting(this, "Direct line of sight only", true);
      this.warn = new BooleanSetting(this, "Warning", true);
      this.f660 = new LinkedHashMap<>();
      this.f661 = new BufferAllocator(65536);
      this.f662 = 0L;
      this.f663 = 0.0F;
   }

   private Vec3d m736(List<Vec3d> pts, float t) {

      float v3 = MathHelper.clamp(t, 0.0F, 1.0F) * (float)(pts.size() - 1);
      int result = Math.min(pts.size() - 2, (int)v3);

      int v4 = result;

      return ((Vec3d)pts.get(v4)).lerp((Vec3d)pts.get(v4 + 1), (double)(v3 - (float)v4));
   }

   private List<Vec3d> m735(Vec3d from, Vec3d To, int index, long now) {
      Vec3d v6 = from.lerp(To, 0.5);
      double v7 = from.distanceTo(To);
      double v9 = v7 * 0.16;
      double v11 = Math.sin((double)now / 700.0 + (double)index * 1.7) * v7 * 0.06;
      Vec3d v13 = To.subtract(from).normalize();
      Vec3d v14 = v13.crossProduct(new Vec3d(0.0, 1.0, 0.0));
      if (v14.lengthSquared() < 1.0E-6) {
         Vec3d result = new Vec3d(1.0, 0.0, 0.0);
         v14 = result;
      }

      v14 = v14.normalize();
      Vec3d v15 = v6.add(0.0, v9, 0.0).add(v14.multiply(v11));
      ArrayList v16 = new ArrayList(23);

      for (int v17 = 0; v17 <= 22; v17++) {
         float v18 = (float)v17 / 22.0F;
         float v19 = 1.0F - v18;
         v16.add(
            new Vec3d(
               (double)(v19 * v19) * from.x + (double)(2.0F * v19 * v18) * v15.x + (double)(v18 * v18) * To.x,
               (double)(v19 * v19) * from.y + (double)(2.0F * v19 * v18) * v15.y + (double)(v18 * v18) * To.y,
               (double)(v19 * v19) * from.z + (double)(2.0F * v19 * v18) * v15.z + (double)(v18 * v18) * To.z
            )
         );
      }

      return v16;
   }

   private static void m738(VertexConsumer buf, Matrix4f m, Vec3d v, int color) {
      VertexConsumer result = buf.vertex(m, (float)v.x, (float)v.y, (float)v.z);

      result.color(color);

      
   }

   @EventTarget
   public void onDisplay(EventReceivePacket e) {
      if (this.warn.getValue() && EventItemUse.player != null && !this.f660.isEmpty()) {
         float v2 = 0.0F;
         int v3 = 0;

         for (GazeThreads.Lj v5 : this.f660.values()) {
            if (v5.factor > 0.25F) {
               v3++;
            }

            v2 = Math.max(v2, v5.factor);
         }

         if (!(v2 < 0.55F) && v3 != 0) {
            this.f663 = Math.min(1.0F, this.f663 + 0.08F);
            float v15 = 0.75F + 0.25F * (float)Math.sin((double)System.currentTimeMillis() / 180.0);
            String v16 = "SPOTTED: " + v3;
            float v6 = 9.0F;
            float v7 = Hu.sf_regular.getWidth(v16, v6) + 16.0F;
            float v8 = (float)EventItemUse.getWindow().getScaledWidth() / 2.0F;
            float v9 = (float)EventItemUse.getWindow().getScaledHeight() * 0.22F;
            int v10 = (int)(210.0F * this.f663 * v15);
            float result = v8 - v7 / 2.0F;

            vs.ys.rect(result, v9, v7, v6 + 8.0F, Up.getColor(20, 5, 5, (int)(150.0F * this.f663)), 4.0F);
            float temp2 = v8 - v7 / 2.0F + 8.0F;
            float temp3 = v9 + 4.0F;

            int temp5 = 255;

            Hu.sf_regular.draw(v16, temp2, temp3, v6, Up.getColor(temp5, 90, 90, v10));
         } else {
            this.f663 = Math.max(0.0F, this.f663 - 0.05F);
         }
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         long v2 = System.currentTimeMillis();
         float v4 = this.f662 == 0L ? 0.05F : Math.min(0.25F, (float)(v2 - this.f662) / 1000.0F);
         this.f662 = v2;
         Vec3d v5 = EventItemUse.player.getEyePos();

         float v6 = Math.min(1.0F, v4 * 6.0F);
         Iterator v7 = EventItemUse.world.getEntities().iterator();
         PlayerEntity v9 = null;

         while (true) {
            while (true) {
               if (!v7.hasNext()) {
                  v7 = this.f660.entrySet().iterator();

                  while (v7.hasNext()) {
                     Entry v24 = (Entry)v7.next();
                     GazeThreads.Lj v25 = (GazeThreads.Lj)v24.getValue();
                     if (v2 - v25.seen > -4340248757239283715L + 4340248757239284215L) {
                        v25.factor = v25.factor * Math.max(0.0F, 1.0F - v4 * 4.0F);
                        if (v25.factor < 0.02F && v2 - v25.seen > -8902226739528108434L + 8902226739528110434L) {
                           v7.remove();
                        }
                     }
                  }

                  return;
               }

               Entity v8 = (Entity)v7.next();
               if (v8 instanceof PlayerEntity v23
                  && v23 != EventItemUse.player
                  && !(v23.squaredDistanceTo(EventItemUse.player) > (double)(this.range.getValue() * this.range.getValue()))
                  && v23.isAlive()
                  && !v23.isSpectator()) {
                  try {
                     if (AntiBot.getInstance().isBot(v23)) {
                        continue;
                     }
                  } catch (Exception v22) {
                  }
                  v9 = v23;
                  break;
               }
            }

            if (v9 == null) {
               return;
            }

            if (this.friends.getValue() || !Client.get().friendManager().isFriend(v9.getName().getString())) {
               Vec3d v10 = v9.getEyePos();
               Vec3d v11 = v9.getRotationVec(1.0F).normalize();
               Vec3d v12 = v5.subtract(v10);
               double v13 = v12.length();
               if (!(v13 < 0.001)) {
                  v12 = v12.normalize();
                  double v15 = MathHelper.clamp(v11.dotProduct(v12), -1.0, 1.0);
                  float v17 = (float)Math.toDegrees(Math.acos(v15));
                  float v18 = v17 < this.cone.getValue() ? 1.0F - v17 / this.cone.getValue() : 0.0F;
                  if (v18 > 0.0F && this.los.getValue()) {

                     if (!v9.canSee(EventItemUse.player)) {
                        v18 = 0.0F;
                     }
                  }

                  GazeThreads.Lj v19 = this.f660.computeIfAbsent(v9.getUuid(), u -> {
                     GazeThreads.Lj var10000x = new GazeThreads.Lj();
                     return var10000x;
                  });
                  v19.factor = v19.factor + (v18 - v19.factor) * v6;
                  v19.seen = v2;
                  v19.index = v9.getId();
               }
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class Lj {
      float factor = 0.0F;
      long seen = 0L;
      int index = 0;

      
   }

   @Environment(EnvType.CLIENT)
   private static record Mj(Vec3d from, float factor, int index)  {

      public Vec3d from() {
         return this.from;
      }

      @Override
      public final String toString() {
         return "[" + "from=" + this.from + ", " + "factor=" + this.factor + ", " + "index=" + this.index + "]";
      }

      public float factor() {
         return this.factor;
      }

      @Override
      public final boolean equals(Object o) {

         return this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.from, ((GazeThreads.Mj)o).from) && java.util.Objects.equals(this.factor, ((GazeThreads.Mj)o).factor) && java.util.Objects.equals(this.index, ((GazeThreads.Mj)o).index));
      }

      
   }
}
