package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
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
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Blade Storm",
   desc = "Blade trail storm with lunges on hit",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class BladeStorm extends Module {
   public final SliderSetting blades = new SliderSetting(this, "Blades", 5.0F, 3.0F, 7.0F, 1.0F);
   private long f637;
   private static RenderPipeline bladePipelineCache;
   private static RenderPipeline BLADE_PIPELINE() {
      if (bladePipelineCache == null) {
         bladePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "blade_storm"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
      }
      return bladePipelineCache;
   }
   private double f636;
   public final BooleanSetting trails;
   public final SliderSetting orbitSpeed;
   private final List<BladeStorm.Si> list;
   private static final int TRAIL = 14;
   public final SliderSetting bladeLen;
   private static RenderLayer bladeLayerCache;
   private static RenderLayer BLADE_LAYER() {
      if (bladeLayerCache == null) {
         bladeLayerCache =  RenderLayer.of(
      "blade_storm", RenderSetup.builder(BLADE_PIPELINE()).expectedBufferSize(16384).build()
   );
      }
      return bladeLayerCache;
   }
   private static final long RETURN_MS = 380L;
   public final BooleanSetting glow;
   public final SliderSetting orbitRadius = new SliderSetting(this, "Orbit radius", 1.5F, 0.8F, 2.4F, 0.1F);
   private static final int SEG = 6;
   private final BufferAllocator f639;
   private static final long LUNGE_MS = 150L;
   private int f638;

   private void m672(VertexConsumer buf, Matrix4f m, Vec3d cam, BladeStorm.Ti pose, float len, float baseW, int color) {
      if ((color >> 24 & 255) > 0) {
         Vec3d v8 = Vec3d.fromPolar(EventItemUse.gameRenderer.getCamera().getPitch(), EventItemUse.gameRenderer.getCamera().getYaw());
         Vec3d v9 = pose.dir.crossProduct(v8);
         if (v9.lengthSquared() < 1.0E-6) {
            v9 = new Vec3d(0.0, 1.0, 0.0).crossProduct(pose.dir);
         }

         v9 = v9.normalize();
         Vec3d v10 = null;

         float v11 = 0.0F;

         for (int v12 = 0; v12 <= 6; v12++) {
            float v13 = (float)v12 / 6.0F;
            Vec3d v14 = pose.hilt().add(pose.dir.multiply((double)(len * v13))).subtract(cam);
            float v15 = baseW * (1.0F - v13 * 0.92F);
            if (v10 != null) {
               Vec3d v16 = v9.multiply((double)v11);
               Vec3d v17 = v9.multiply((double)v15);
               float temp2 = (float)(v10.x - v16.x);

               buf.vertex(m, temp2, (float)(v10.y - v16.y), (float)(v10.z - v16.z)).color(color);

               buf.vertex(
                     m,
                     (float)(v14.x - v17.x),
                     (float)(v14.y - v17.y),
                     (float)(v14.z - v17.z)
                  )
                  .color(color);
               buf.vertex(
                     m,
                     (float)(v14.x + v17.x),
                     (float)(v14.y + v17.y),
                     (float)(v14.z + v17.z)
                  )
                  .color(color);
               buf.vertex(
                     m,
                     (float)(v10.x + v16.x),
                     (float)(v10.y + v16.y),
                     (float)(v10.z + v16.z)
                  )
                  .color(color);
            }

            v10 = v14;
            v11 = v15;
         }
      }
   }

   private Vec3d m669(BladeStorm.Si b, Vec3d center) {
      double v3 = this.f636 + b.phase;
      double v5 = (double)this.orbitRadius.getValue().floatValue();
      long v7 = System.currentTimeMillis();
      double v9 = Math.sin((double)v7 / 480.0 + b.phase * 3.0) * 0.22;
      double v11 = Math.sin(b.phase * 2.0) * 0.32;
      double temp2 = center.x + Math.cos(v3) * v5;
      double temp3 = center.y + 0.35 + v9 + v11;
      double v16 = center.z;
      double temp5 = Math.sin(v3);

      Vec3d result = new Vec3d(temp2, temp3, v16 + temp5 * v5);
      return result;
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         long v2 = System.currentTimeMillis();
         float v4 = this.f637 == 0L ? 0.05F : Math.min(0.1F, (float)(v2 - this.f637) / 1000.0F);
         this.f637 = v2;

         this.f636 = this.f636 + (double)(this.orbitSpeed.getValue() * v4);
         this.m668();
         Vec3d v5 = this.m667();

         for (BladeStorm.Si v7 : this.list) {
            v7.flash = Math.max(0.0F, v7.flash - v4 * 2.6F);
            if (v7.state == 1) {
               if (v2 - v7.t0 >= 2182203413986592989L + -2182203413986592839L) {
                  v7.state = 2;
                  v7.t0 = v2;
                  v7.from = v7.lock;
               }
            } else if (v7.state == 2) {
               long v14;
               int result = (v14 = v2 - v7.t0 - (-7955490372770553414L + 7955490372770553794L)) == 0L ? 0 : (v14 < 0L ? -1 : 1);

               if (result >= 0) {
                  v7.state = 0;
               }
            }

            if (v7.lock != null && v7.lock.squaredDistanceTo(v5) > 3600.0) {
               v7.state = 0;
            }

            Deque v11 = v7.trail;
            BladeStorm.Ti v13 = this.m671(v7, v5, v2);

            v11.addLast(v13.hilt());

            while (v7.trail.size() > 14) {
               v7.trail.pollFirst();
            }
         }
      }
   }

   public BladeStorm() {
      this.orbitSpeed = new SliderSetting(this, "Orbit speed", 2.2F, 0.5F, 5.0F, 0.1F);
      this.bladeLen = new SliderSetting(this, "Blade length", 1.1F, 0.5F, 1.6F, 0.1F);
      this.trails = new BooleanSetting(this, "Trails", true);
      this.glow = new BooleanSetting(this, "Glow", true);
      this.list = new ArrayList<>();
      this.f636 = 0.0;
      this.f637 = 0L;
      this.f638 = 0;
      this.f639 = new BufferAllocator(65536);
   }

   @EventTarget
   public void onAttack(Event e) {
      if (EventItemUse.player != null && EventItemUse.world != null && e.getTarget() != null) {
         this.m668();

         for (int v2 = 0; v2 < this.list.size(); v2++) {
            this.f638 = (this.f638 + 1) % this.list.size();
            BladeStorm.Si v3 = this.list.get(this.f638);
            if (v3.state == 0) {
               Entity v4 = e.getTarget();
               Vec3d temp1 = new Vec3d(v4.getX(), v4.getY() + (double)v4.getHeight() * 0.55, v4.getZ());
               v3.lock = temp1;
               v3.from = this.m669(v3, this.m667());
               v3.t0 = System.currentTimeMillis();
               v3.state = 1;
               v3.flash = 1.0F;
               break;
            }
         }
      }
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null && !this.list.isEmpty()) {
         long v2 = System.currentTimeMillis();
         Vec3d v4 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         Vec3d v5 = EventItemUse.player.getLerpedPos(e.getTickDelta()).add(0.0, 1.1, 0.0);
         MatrixStack v6 = e.getMatrixStack();
         Matrix4f v7 = v6.peek().getPositionMatrix();
         Immediate v8 = VertexConsumerProvider.immediate(this.f639);
         if (this.trails.getValue()) {
            VertexConsumer v9 = v8.getBuffer(BLADE_LAYER());

            for (int v10 = 0; v10 < this.list.size(); v10++) {
               BladeStorm.Si v11 = this.list.get(v10);
               if (v11.trail.size() >= 3) {
                  int v12 = Up.fade(v10 * (61) + 20);
                  this.m673(v9, v7, v4, v11, v12);
               }
            }

            v8.draw(BLADE_LAYER());
         }

         float[] v22 = new float[]{0.115F, 0.07F, 0.028F};
         int[] v23 = new int[]{70, 175, 225};

         for (int v24 = 0; v24 < 3; v24++) {
            VertexConsumer v26 = v8.getBuffer(BLADE_LAYER());

            for (int v13 = 0; v13 < this.list.size(); v13++) {
               BladeStorm.Si v14 = this.list.get(v13);
               BladeStorm.Ti v15 = this.m671(v14, v5, v2);
               float v16 = v14.state == 1 ? 1.35F : 1.0F;
               int v17 = Up.fade(v13 * (61) + 20);
               int v18;
               if (v24 == 2) {
                  v18 = Up.replAlpha(
                     Up.getColor(255, 255, 255, 255), v23[v24]
                  );
               } else {
                  v18 = Up.replAlpha(v17, v23[v24]);
                  if (v14.flash > 0.0F) {
                     v18 = Up.overCol(
                        v18,
                        Up.getColor(255, 255, 255, 255),
                        v14.flash * 0.65F
                     );
                  }
               }

               this.m672(v26, v7, v4, v15, this.bladeLen.getValue() * v16, v22[v24] * (1.0F + v14.flash * 0.5F), v18);
            }

            v8.draw(BLADE_LAYER());
         }

         if (this.glow.getValue()) {
            VertexConsumer v25 = v8.getBuffer(
               Particles.ROMB_ESP.apply(Identifier.of("client", "textures/visuals/particles_2.png"))
            );
            Quaternionf v27 = EventItemUse.gameRenderer.getCamera().getRotation();

            for (int v28 = 0; v28 < this.list.size(); v28++) {
               BladeStorm.Si v29 = this.list.get(v28);
               BladeStorm.Ti result = this.m671(v29, v5, v2);

               BladeStorm.Ti v30 = result;
               int v31 = Up.fade(v28 * (61) + 20);

               Vec3d v32 = v30.hilt()
                  .add(v30.dir.multiply((double)(this.bladeLen.getValue() * (v29.state == 1 ? 1.35F : 1.0F))))
                  .subtract(v4);
               this.m674(v25, v6, v27, v32, 0.17F + 0.3F * v29.flash, Up.replAlpha(v31, 190));
               this.m674(
                  v25,
                  v6,
                  v27,
                  v30.hilt().subtract(v4),
                  0.11F,
                  Up.replAlpha(
                     Up.getColor(255, 255, 255, 255), 150
                  )
               );
               if (v29.state == 1 && v29.lock != null) {
                  float v33 = MathHelper.clamp((float)(v2 - v29.t0) / 150.0F, 0.0F, 1.0F);
                  float v19 = (float)Math.sin((double)v33 * Math.PI);
                  this.m674(
                     v25,
                     v6,
                     v27,
                     v29.lock.subtract(v4),
                     0.15F + 0.55F * v19,
                     Up.replAlpha(
                        Up.getColor(255, 255, 255, 255), (int)(230.0F * v19)
                     )
                  );
               }
            }

            v8.draw(
               Particles.ROMB_ESP.apply(Identifier.of("client", "textures/visuals/particles_2.png"))
            );
         }
      }
   }

   private void m668() {
      int v1 = this.blades.getValue().intValue();

      while (this.list.size() < v1) {
         List result = this.list;
         BladeStorm.Si temp1 = null;
         double temp3 = (double)this.list.size();
         double temp4 = (Math.PI * 2) / (double)Math.max(1, v1);

         temp1 = new BladeStorm.Si(temp3 * temp4);
         result.add(temp1);
      }

      while (this.list.size() > v1) {
         this.list.remove(this.list.size() - 1);
      }

      for (int v2 = 0; v2 < this.list.size(); v2++) {
         BladeStorm.Si v5 = this.list.get(v2);
         double v6 = (double)v2 * ((Math.PI * 2) / (double)Math.max(1, v1));

         v5.phase = v6;
      }
   }

   private Vec3d m667() {
      Vec3d result = EventItemUse.player.getEntityPos().add(0.0, 1.1, 0.0);

      return result;
   }

   private void m674(VertexConsumer buf, MatrixStack matrices, Quaternionf camRot, Vec3d rel, float size, int color) {
      if ((color >> 24 & 255) > 0) {
         matrices.push();
         matrices.translate(rel.x, rel.y, rel.z);
         matrices.multiply(camRot);
         Matrix4f v7 = matrices.peek().getPositionMatrix();
         VertexConsumer result = buf.vertex(v7, -size, -size, 0.0F)
            .color(color)
            .texture(0.0F, 1.0F)
            .overlay(OverlayTexture.DEFAULT_UV);
         int temp1 = 15728880;

         result.light(temp1).normal(0.0F, 0.0F, 1.0F);
         float temp3 = -size;

         buf.vertex(v7, size, temp3, 0.0F)
            .color(color)
            .texture(1.0F, 1.0F)
            .overlay(OverlayTexture.DEFAULT_UV)
            .light(15728880)
            .normal(0.0F, 0.0F, 1.0F);
         result = buf.vertex(v7, size, size, 0.0F).color(color);

         result.texture(1.0F, 0.0F).overlay(OverlayTexture.DEFAULT_UV).light(15728880).normal(0.0F, 0.0F, 1.0F);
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
      this.list.clear();

      this.f636 = 0.0;
      super.onDisable();
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {
      this.list.clear();
   }

   private BladeStorm.Ti m671(BladeStorm.Si b, Vec3d center, long now) {
      if (b.state == 0) {
         return new BladeStorm.Ti(this.m669(b, center), this.m670(b));
      } else if (b.state == 1) {
         float v12 = MathHelper.clamp((float)(now - b.t0) / 150.0F, 0.0F, 1.0F);
         Vec3d v13 = b.from.lerp(b.lock, (double)(v12 * v12));

         Vec3d v14 = b.lock.subtract(b.from);
         if (v14.lengthSquared() < 1.0E-6) {
            v14 = this.m670(b);
         }

         return new BladeStorm.Ti(v13, v14.normalize());
      } else {
         float v5 = MathHelper.clamp((float)(now - b.t0) / 380.0F, 0.0F, 1.0F);
         float v6 = 1.0F - (1.0F - v5) * (1.0F - v5);
         Vec3d v7 = this.m669(b, center);
         Vec3d v8 = b.from.lerp(v7, (double)v6);
         Vec3d v9 = v7.subtract(b.from);
         if (v9.lengthSquared() < 1.0E-6) {
            v9 = this.m670(b);
         }

         BladeStorm.Ti result = new BladeStorm.Ti(v8, v9.normalize());

         return result;
      }
   }

   private void m673(VertexConsumer buf, Matrix4f m, Vec3d cam, BladeStorm.Si b, int calm) {
      Vec3d[] v6 = b.trail.toArray(new Vec3d[0]);
      int v7 = v6.length;
      Vec3d[] v8 = new Vec3d[v7];
      Vec3d[] v9 = new Vec3d[v7];
      Vec3d v10 = new Vec3d(0.0, 1.0, 0.0);

      for (int v11 = 0; v11 < v7; v11++) {
         v8[v11] = v6[v11].subtract(cam);
      }

      for (int v19 = 0; v19 < v7; v19++) {
         Vec3d v12 = v8[Math.min(v19 + 1, v7 - 1)].subtract(v8[Math.max(v19 - 1, 0)]);
         Vec3d v13 = v12.crossProduct(v8[v19]);
         v9[v19] = v10 = v13.lengthSquared() < 1.0E-8 ? v10 : v13.normalize();
      }

      for (int v20 = 0; v20 < v7 - 1; v20++) {
         float v21 = (float)v20 / (float)(v7 - 1);
         float v22 = (float)(v20 + 1) / (float)(v7 - 1);
         int v14 = Up.replAlpha(calm, (int)(95.0F * v21 * v21));
         int v15 = Up.replAlpha(calm, (int)(95.0F * v22 * v22));
         Vec3d v16 = v9[v20].multiply(0.012 + 0.05 * (double)v21);
         Vec3d v17 = v9[v20 + 1].multiply(0.012 + 0.05 * (double)v22);

         buf.vertex(
               m,
               (float)(v8[v20].x - v16.x),
               (float)(v8[v20].y - v16.y),
               (float)(v8[v20].z - v16.z)
            )
            .color(v14);
         buf.vertex(
               m,
               (float)(v8[v20 + 1].x - v17.x),
               (float)(v8[v20 + 1].y - v17.y),
               (float)(v8[v20 + 1].z - v17.z)
            )
            .color(v15);
         buf.vertex(
               m,
               (float)(v8[v20 + 1].x + v17.x),
               (float)(v8[v20 + 1].y + v17.y),
               (float)(v8[v20 + 1].z + v17.z)
            )
            .color(v15);
         buf.vertex(
               m,
               (float)(v8[v20].x + v16.x),
               (float)(v8[v20].y + v16.y),
               (float)(v8[v20].z + v16.z)
            )
            .color(v14);
      }
   }

   private Vec3d m670(BladeStorm.Si b) {
      double v2 = this.f636 + b.phase;
      Vec3d result = new Vec3d(-Math.sin(v2), 0.1, Math.cos(v2));
      return result.normalize();
   }

   @Environment(EnvType.CLIENT)
   private static final class Si {
      float flash;
      Vec3d lock;
      final Deque<Vec3d> trail;
      int state = 0;
      double phase;
      Vec3d from;
      long t0 = 0L;

      Si(double phase) {
         this.flash = 0.0F;
         this.from = Vec3d.ZERO;
         this.lock = Vec3d.ZERO;
         this.trail = new ArrayDeque<>();
         this.phase = phase;
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static record Ti(Vec3d hilt, Vec3d dir) {

      public Vec3d dir() {

         return this.dir;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.hilt, this.dir);
      }

      public Vec3d hilt() {
         return this.hilt;
      }

      @Override
      public final boolean equals(Object o) {

         return this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.hilt, ((BladeStorm.Ti)o).hilt) && java.util.Objects.equals(this.dir, ((BladeStorm.Ti)o).dir));
      }

      @Override
      public final String toString() {
         String result = "[" + "hilt=" + this.hilt + ", " + "dir=" + this.dir + "]";

         return result;
      }

      
   }
}
