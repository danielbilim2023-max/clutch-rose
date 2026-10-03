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
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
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
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Kill Effect",
   desc = "Soft beam on killed target",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class KillEffect extends Module implements Jf {
   private final BufferAllocator f704;
   public ModeSetting typeColor;
   private int f709;
   private final Lf f702;
   public SliderSetting duration;
   public SliderSetting beamWidth;
   private int f707;
   private final List<KillEffect.Bk> f703;
   public Tf tintColor;
   public SliderSetting beamHeight;
   private long f708;
   private static final long DUPLICATE_WINDOW_MS = 750L;
   private static RenderLayer beamLayerCache;
   private static RenderLayer BEAM_LAYER() {
      if (beamLayerCache == null) {
         beamLayerCache =  RenderLayer.of(
      "kill_effect_beam",
      RenderSetup.builder(KillEffect.BEAM_PIPELINE()).expectedBufferSize(32768).build()
   );
      }
      return beamLayerCache;
   }
   private static final byte DEATH_STATUS = 3;
   private long f710;
   private static final long KILL_WINDOW_MS = 6500L;
   public Sf previewButton = Lf.button(this);
   private static RenderPipeline beamPipelineCache;
   private static RenderPipeline BEAM_PIPELINE() {
      if (beamPipelineCache == null) {
         beamPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "kill_effect_beam"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return beamPipelineCache;
   }
   private KillEffect.Ck f706;
   private LivingEntity f705;

   @Override
   public Lf previewSettings() {
      return this.f702;
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {
      this.m784();
   }

   @Override
   public boolean previewNeedsDummy() {

      return true;
   }

   private static void m780(
      VertexConsumer buf, Matrix4f mat, float x, float y, float z, float h, float halfWidth, float spin, int r, int g, int b, int alpha, int petals
   ) {
      if (alpha > 0 && !(h <= 0.01F)) {
         for (int v13 = 0; v13 < petals; v13++) {
            float v14 = spin + (float)v13 / (float)petals * (float) (Math.PI * 2);
            float v15 = MathHelper.cos((double)v14) * halfWidth;
            float v16 = MathHelper.sin((double)v14) * halfWidth;

            int v17 = Math.max(0, alpha / 3);
            buf.vertex(mat, x - v15, y, z - v16).color(r, g, b, v17);
            buf.vertex(mat, x, y + h * 0.08F, z).color(r, g, b, alpha);

            buf.vertex(mat, x, y + h, z).color(r, g, b, 0);
            buf.vertex(mat, x + v15, y, z + v16).color(r, g, b, v17);
         }
      }
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (!this.f703.isEmpty() && EventItemUse.player != null && EventItemUse.world != null) {
         long v2 = System.currentTimeMillis();
         long v4 = (long)(this.duration.getValue() * 1000.0F);
         int v6 = this.getColor();
         int v7 = v6 >> 16 & 255;
         int v8 = v6 >> 8 & 255;
         int result = v6 & 255;

         int v9 = result;
         MatrixStack v10 = e.getMatrixStack();
         Matrix4f v11 = v10.peek().getPositionMatrix();
         Vec3d v12 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         Iterator v13 = this.f703.iterator();

         while (true) {
            boolean v26 = v13.hasNext();

            if (!v26) {
               if (this.f703.isEmpty()) {
                  return;
               }

               Immediate v22 = VertexConsumerProvider.immediate(this.f704);
               VertexConsumer v23 = v22.getBuffer(BEAM_LAYER());
               float v24 = 0.9F
                  + 0.1F * MathHelper.sin((double)((float)(v2 % (-8245972403823041910L + 8245972403823043510L)) / 1600.0F * (float) (Math.PI * 2)));

               for (KillEffect.Bk v18 : this.f703) {
                  this.m779(v23, v11, v12, v18, v7, v8, v9, v24);
               }

               v22.draw();
               return;
            }

            KillEffect.Bk v14 = (KillEffect.Bk)v13.next();
            float v15 = (float)(v2 - v14.start) / (float)v4;

            if (v15 >= 1.0F) {
               v13.remove();
            } else {
               float v16 = MathHelper.clamp(v15 * 5.5F, 0.0F, 1.0F);
               float v17 = v15 > 0.5F ? 1.0F - (v15 - 0.5F) / 0.5F : 1.0F;
               v14.alpha = m783(v16) * m783(v17);
               v14.progress = v15;
            }
         }
      }
   }

   @Override
   public void previewSpawn(Kf ctx) {
      OtherClientPlayerEntity v2 = ctx.dummy();
      KillEffect.Ck result;
      if (v2 != null) {

         result = this.point(v2);
      } else {
         result = new KillEffect.Ck(ctx.anchor(), 0.65F);
      }

      KillEffect.Ck v3 = result;
      List<KillEffect.Bk> v7 = this.f703;
      KillEffect.Bk temp1 = new KillEffect.Bk(v3);

      v7.add(temp1);
   }

   private static void m781(VertexConsumer buf, Matrix4f mat, float x, float y, float z, float radius, int r, int g, int b, int alpha) {
      if (alpha > 0 && !(radius <= 0.01F)) {
// NOTE: original ring-segment var v10 was undefined in src; 24 segments (cosmetic)

         for (int v11 = 0; v11 < 24; v11++) {
            float v12 = (float)v11 / 24.0F * (float) (Math.PI * 2);
            float v13 = (float)(v11 + 1) / 24.0F * (float) (Math.PI * 2);
            buf.vertex(mat, x, y, z).color(r, g, b, alpha);
            buf.vertex(mat, x + MathHelper.cos((double)v12) * radius, y, z + MathHelper.sin((double)v12) * radius)
               .color(r, g, b, 0);
            buf.vertex(mat, x + MathHelper.cos((double)v13) * radius, y, z + MathHelper.sin((double)v13) * radius)
               .color(r, g, b, 0);

            buf.vertex(mat, x, y, z).color(r, g, b, alpha);
         }
      }
   }

   @EventTarget
   public void onPacket(EventStep e) {
      if (e.getPacket() instanceof EntityStatusS2CPacket v2) {
         if (v2.getStatus() == 3) {

            if (EventItemUse.world != null) {
               if (v2.getEntity(EventItemUse.world) instanceof LivingEntity v4) {
                  this.m778(v4, false);
                  return;
               }

               return;
            }
         }
      }
   }

   private void m778(LivingEntity entity, boolean allowCachedPoint) {
      long v3 = System.currentTimeMillis();
      if (entity.getId() == this.f707 && v3 - this.f708 <= 7858280024565190591L + -7858280024565184091L) {
         if (this.f709 != entity.getId() || v3 - this.f710 >= -3053608419792454506L + 3053608419792455256L) {
            KillEffect.Ck v7;
            label24: {
               if (allowCachedPoint) {

                  if (this.f706 != null) {
                     v7 = this.f706;
                     break label24;
                  }
               }

               v7 = this.point(entity);
            }

            KillEffect.Ck v5 = v7;
            this.f703.add(new KillEffect.Bk(v5));
            this.f709 = entity.getId();
            this.f710 = v3;
            this.f705 = null;
            this.f706 = null;
         }
      }
   }

   @Override
   protected void onDisable() {

      this.m784();
   }

   public KillEffect() {
      this.typeColor = new ModeSetting(this, "Color mode", "Theme", "Custom");
      this.tintColor = new Tf(this, "Color", -16711681).setVisible(() -> {
         Boolean result = this.typeColor.is("Custom");

         return result;
      });
      this.duration = new SliderSetting(this, "Duration", 2.2F, 1.0F, 5.0F, 0.1F);
      this.beamHeight = new SliderSetting(this, "Beam height", 5.2F, 1.5F, 12.0F, 0.5F);
      this.beamWidth = new SliderSetting(this, "Beam width", 0.42F, 0.08F, 1.2F, 0.02F);
      this.f702 = Lf.of(this, 4.0F, 0.0F, 2.5F);
      this.f703 = new ArrayList<>();
      this.f704 = new BufferAllocator(32768);
      this.f707 = -1;
      this.f709 = -1;
   }

   private void m784() {

      this.f703.clear();
      this.f705 = null;
      this.f706 = null;
      this.f707 = -1;
      this.f709 = -1;
   }

   private static void m782(VertexConsumer buf, Matrix4f mat, float x, float y, float z, float radius, float width, int r, int g, int b, int alpha) {
      if (alpha > 0 && !(radius <= width)) {
// NOTE: original ring-segment var v11 was undefined in src; 24 segments (cosmetic)

         for (int v12 = 0; v12 < 24; v12++) {
            float v13 = (float)v12 / 24.0F * (float) (Math.PI * 2);
            float v14 = (float)(v12 + 1) / 24.0F * (float) (Math.PI * 2);
            float v15 = MathHelper.cos((double)v13);
            float v16 = MathHelper.sin((double)v13);
            float v17 = MathHelper.cos((double)v14);
            float v18 = MathHelper.sin((double)v14);
            VertexConsumer result = buf.vertex(mat, x + v15 * (radius - width), y, z + v16 * (radius - width));

            result.color(r, g, b, 0);

            buf.vertex(mat, x + v15 * radius, y, z + v16 * radius).color(r, g, b, alpha);
            buf.vertex(mat, x + v17 * radius, y, z + v18 * radius).color(r, g, b, alpha);

            buf.vertex(mat, x + v17 * (radius - width), y, z + v18 * (radius - width)).color(r, g, b, 0);
         }
      }
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (this.f705 != null) {
         long result = System.currentTimeMillis() - this.f708;

         long v6;
         int v5 = (v6 = result - (-1662688515931769441L + 1662688515931775941L)) == 0L ? 0 : (v6 < 0L ? -1 : 1);

         if (v5 > 0) {
            this.f705 = null;
            this.f706 = null;
         } else {
            if (!this.f705.isAlive() || this.f705.isRemoved() || this.f705.getHealth() <= 0.0F) {
               this.m778(this.f705, true);
            }
         }
      }
   }

   @Override
   public void previewStop() {
      this.m784();
   }

   @EventTarget
   public void onAttack(Event e) {
      Entity v3 = e.getTarget();
      if (v3 instanceof LivingEntity) {

         LivingEntity v2 = (LivingEntity)v3;
         if (v2 != EventItemUse.player) {
            this.f705 = v2;
            this.f707 = v2.getId();
            this.f708 = System.currentTimeMillis();

            this.f706 = this.point(v2);
            return;
         }
      }
   }

   private static float m783(float t) {
      t = MathHelper.clamp(t, 0.0F, 1.0F);
      float result = t * t;

      return result * (3.0F - 2.0F * t);
   }

   private KillEffect.Ck point(LivingEntity entity) {
      KillEffect.Ck result = new KillEffect.Ck(entity.getEntityPos(), Math.max(0.65F, entity.getWidth()));
      return result;
   }

   public int getColor() {
      if (this.typeColor.is("Theme")) {
         return Up.getClientColor1(1);
      } else {
         int result = this.tintColor.getValue();

         return result;
      }
   }

   private void m779(VertexConsumer buf, Matrix4f mat, Vec3d cam, KillEffect.Bk beam, int r, int g, int b, float pulse) {
      if (!(beam.alpha <= 0.01F)) {
         float v9 = m783(Math.min(beam.progress * 3.5F, 1.0F));
         float v10 = this.beamHeight.getValue() * v9;
         float v11 = this.beamWidth.getValue() * beam.radius;
         float v12 = (float)(beam.x - cam.x);
         float v13 = (float)(beam.y - cam.y + 0.035F);
         float v14 = (float)(beam.z - cam.z);
         float v15 = (float)(System.currentTimeMillis() - beam.start) / 1000.0F * 0.85F;
         float v16 = 150.0F * beam.alpha * pulse;
         float v17 = 54.0F * beam.alpha;
         float var10006 = v11 * 0.72F;

         m780(buf, mat, v12, v13, v14, v10, var10006, v15, r, g, b, (int)v16, 6);
         m780(buf, mat, v12, v13, v14, v10 * 0.82F, v11 * 1.28F, -v15 * 0.55F, r, g, b, (int)v17, 8);
         float v18 = 0.55F + 0.45F * v9;
         m781(buf, mat, v12, v13 + 0.01F, v14, v11 * 2.25F * v18, r, g, b, (int)(42.0F * beam.alpha));
         m781(buf, mat, v12, v13 + v10 * 0.98F, v14, v11 * 0.92F * beam.alpha, r, g, b, (int)(28.0F * beam.alpha));

         for (int v19 = 0; v19 < 3; v19++) {
            float v20 = (beam.progress + (float)v19 * 0.22F) % 1.0F;
            float v21 = v11 * (1.05F + v20 * 2.25F);
            int v22 = (int)(52.0F * beam.alpha * (1.0F - v20));
            m782(buf, mat, v12, v13 + (float)v19 * 0.025F, v14, v21, 0.035F + v20 * 0.045F, r, g, b, v22);
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static class Bk {
      final float radius;
      float progress;
      final double z;
      final long start;
      final double y;
      final double x;
      float alpha;

      Bk(KillEffect.Ck point) {
         this.x = point.pos().x;
         this.y = point.pos().y;
         this.z = point.pos().z;
         this.radius = point.radius();
         this.start = System.currentTimeMillis();
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static record Ck(Vec3d pos, float radius)  {
    }
}
