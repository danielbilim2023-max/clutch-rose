package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.utils.misc.Zq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.js;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.Hu;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Trajectories",
   desc = "Shows pearl, arrow and trident trajectory, icon and landing point",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Trajectories extends Module {
   private final Map<Integer, Trajectories.Kl> f826;
   private static RenderLayer ribbonLayerCache;
   private static RenderLayer RIBBON_LAYER() {
      if (ribbonLayerCache == null) {
         ribbonLayerCache =  RenderLayer.of(
      "trajectories_ribbon",
      RenderSetup.builder(Trajectories.RIBBON_PIPELINE()).expectedBufferSize(32768).build()
   );
      }
      return ribbonLayerCache;
   }
   private static RenderLayer lineLayerCache;
   private static RenderLayer LINE_LAYER() {
      if (lineLayerCache == null) {
         lineLayerCache =  RenderLayer.of(
      "trajectories_line",
      RenderSetup.builder(Trajectories.LINE_PIPELINE()).expectedBufferSize(16384).build()
   );
      }
      return lineLayerCache;
   }
   private static RenderPipeline linePipelineCache;
   private static RenderPipeline LINE_PIPELINE() {
      if (linePipelineCache == null) {
         linePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "trajectories_line"))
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
   private static final int MAX_STEPS = 200;
   public final BooleanSetting showLine;
   public final MultiSetting items = new MultiSetting(
      this, "Items", BooleanSetting.of("Ender pearl", true), BooleanSetting.of("Arrows", true), BooleanSetting.of("Trident", true)
   );
   public final SliderSetting indicatorSize;
   private static RenderLayer glowRibbonLayerCache;
   private static RenderLayer GLOW_RIBBON_LAYER() {
      if (glowRibbonLayerCache == null) {
         glowRibbonLayerCache =  RenderLayer.of(
      "trajectories_glow_ribbon",
      RenderSetup.builder(Trajectories.GLOW_RIBBON_PIPELINE()).expectedBufferSize(32768).build()
   );
      }
      return glowRibbonLayerCache;
   }
   private final List<Trajectories.Kl> f827;
   public final BooleanSetting glow;
   private static RenderPipeline fillPipelineCache;
   private static RenderPipeline FILL_PIPELINE() {
      if (fillPipelineCache == null) {
         fillPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "trajectories_fill"))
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
   public final SliderSetting lineWidth;
   private long f828;
   public final BooleanSetting showTime;
   public final BooleanSetting flying;
   private static final int HELD_KEY = 0;
   private final BufferAllocator f825;
   public final BooleanSetting showIcon;
   private static RenderPipeline glowRibbonPipelineCache;
   private static RenderPipeline GLOW_RIBBON_PIPELINE() {
      if (glowRibbonPipelineCache == null) {
         glowRibbonPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "trajectories_glow_ribbon"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .build()
   );
      }
      return glowRibbonPipelineCache;
   }
   private static RenderLayer fillLayerCache;
   private static RenderLayer FILL_LAYER() {
      if (fillLayerCache == null) {
         fillLayerCache =  RenderLayer.of(
      "trajectories_fill",
      RenderSetup.builder(FILL_PIPELINE()).expectedBufferSize(4096).build()
   );
      }
      return fillLayerCache;
   }
   public final BooleanSetting fromHand = new BooleanSetting(this, "From hands", true);
   private static RenderPipeline ribbonPipelineCache;
   private static RenderPipeline RIBBON_PIPELINE() {
      if (ribbonPipelineCache == null) {
         ribbonPipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "trajectories_ribbon"))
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

   private static void m975(VertexConsumer buffer, Matrix4f matrix, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int b, int a) {
      VertexConsumer result = buffer.vertex(matrix, x0, y0, z0);

      result.color(r, g, b, a);

      buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a);
   }

   private ItemStack m963(ItemStack crossbow) {
      ChargedProjectilesComponent v2 = (ChargedProjectilesComponent)crossbow.get(DataComponentTypes.CHARGED_PROJECTILES);
      return v2 != null && !v2.getProjectiles().isEmpty() ? (ItemStack)v2.getProjectiles().getFirst() : new ItemStack(Items.ARROW);
   }

   private void m960(float partial, float dt) {
      for (Trajectories.Kl v4 : this.f826.values()) {
         v4.active = false;
      }

      if (this.fromHand.getValue()) {
         this.m962(partial, dt);
      }

      if (this.flying.getValue()) {
         this.m964(partial, dt);
      }

      this.f826.entrySet().removeIf(entry -> {

         return !entry.getValue().active;
      });

      this.f827.clear();
      this.f827.addAll(this.f826.values());
   }

   private static int m976(int color, int shift) {
      return color >> shift & 255;
   }

// TODO-MISSING: original helper m971(int,float) had no declaration in src; scales a
// color channel by a 0..1 factor (used for trail gradients), consistent with m972 usage.
   private static int m971(int channel, float factor) {
      return MathHelper.clamp((int)((float)channel * factor), 0, 255);
   }

   private void m974(VertexConsumer lines, Matrix4f matrix, Vec3d cam, Trajectories.Kl state) {
      float v5 = this.indicatorSize.getValue();
      if (!(v5 <= 0.01F)) {
         Vec3d v6 = state.impact;
         boolean v7 = state.hitEntity instanceof LivingEntity;
         int v8 = v7
            ? Up.getColor(64, 255, 64, 160)
            : Up.multAlpha(Up.fade(1), 0.6F);
         int v21;
         if (v7) {
            v21 = 64;
            int temp1 = 255;
            int temp2 = 64;

            v21 = Up.getColor(v21, temp1, temp2, 200);
         } else {
            v21 = Up.multAlpha(v8, 1.0F);
         }

         int v9 = v21;
         float v10 = (float)(v6.x - cam.x);
         float v11 = (float)(v6.y - cam.y) + 0.02F;
         float v12 = (float)(v6.z - cam.z);
         int v13 = m976(v9, 16);
         int v14 = m976(v9, 8);
         int v15 = m976(v9, 0);
         int v16 = m977(v9);
         float v22 = v5 * 0.35F;

         float v17 = Math.max(0.15F, v22);
         float v24 = v10 - v17;
         float v25 = v10 + v17;

         m975(lines, matrix, v24, v11, v12, v25, v11, v12, v13, v14, v15, v16);
         m975(lines, matrix, v10, v11, v12 - v17, v10, v11, v12 + v17, v13, v14, v15, v16);
      }
   }

   private Trajectories.Jl m968(Trajectories.Kl state, Vec3d cam) {
      List v3 = state.points;
      int v4 = 0;

      while (v3.size() - v4 > 2 && ((Vec3d)v3.get(v4)).squaredDistanceTo(cam) < 0.16) {
         v4++;
      }

      int v5 = v3.size() - v4;
      if (v5 < 2) {
         return null;
      } else {
         boolean v6 = state.hitEntity instanceof LivingEntity;
         int v7 = v6 ? Up.getColor(64, 255, 64, 255) : Up.fade(1);
         Trajectories.Jl v8 = new Trajectories.Jl();
         v8.cr = m976(v7, 16);
         v8.StringSetting = m976(v7, 8);
         v8.cb = m976(v7, 0);
         v8.rel = new Vec3d[v5];
         v8.side = new Vec3d[v5];
         v8.alpha = new float[v5];

         v8.halfW = new float[v5];
         double v9 = Math.tan(Math.toRadians((double)((Integer)EventItemUse.options.getFov().getValue()).floatValue()) / 2.0);
         double v11 = 2.0 * v9 / (double)Math.max(1, EventItemUse.getWindow().getFramebufferHeight());
         float v13 = this.lineWidth.getValue();

         for (int v14 = 0; v14 < v5; v14++) {
            v8.rel[v14] = ((Vec3d)v3.get(v4 + v14)).subtract(cam);
         }

         double v23 = 0.0;
         Vec3d v16 = new Vec3d(0.0, 1.0, 0.0);

         for (int v17 = 0; v17 < v5; v17++) {

            Vec3d v18 = v8.rel[Math.min(v17 + 1, v5 - 1)].subtract(v8.rel[Math.max(v17 - 1, 0)]);
            Vec3d v19 = v18.crossProduct(v8.rel[v17]);
            if (v19.lengthSquared() < 1.0E-8) {
               v19 = v16;
            } else {
               v19 = v19.normalize();
            }

            v16 = v19;
            v8.side[v17] = v19;
            v8.halfW[v17] = (float)(0.5 * (double)v13 * v8.rel[v17].length() * v11);
            if (v17 > 0) {

               v23 += ((Vec3d)v3.get(v4 + v17)).distanceTo((Vec3d)v3.get(v4 + v17 - 1));
            }

            v8.alpha[v17] = (float)MathHelper.clamp((v23 - 0.1) / 0.55, 0.0, 1.0);
         }

         return v8;
      }
   }

   private static void m969(VertexConsumer buf, Matrix4f m, Trajectories.Jl d) {
      int v3 = d.rel.length;

      for (int v4 = 0; v4 < v3 - 1; v4++) {
         int v5 = (int)(d.alpha[v4] * 255.0F);
         int v6 = (int)(d.alpha[v4 + 1] * 255.0F);
         if (v5 > 0 || v6 > 0) {
            float v7 = (float)v4 / (float)(v3 - 1);
            float v8 = (float)(v4 + 1) / (float)(v3 - 1);
            int v9 = m971(d.cr, v7);
            int v10 = m971(d.StringSetting, v7);
            int v11 = m971(d.cb, v7);
            int v12 = m971(d.cr, v8);
            int v13 = m971(d.StringSetting, v8);
            int v14 = m971(d.cb, v8);
            Vec3d v15 = d.rel[v4];
            Vec3d v16 = d.rel[v4 + 1];
            Vec3d v17 = d.side[v4].multiply((double)d.halfW[v4]);
            Vec3d v18 = d.side[v4 + 1].multiply((double)d.halfW[v4 + 1]);
            Vec3d v19 = v17.multiply(0.7);
            Vec3d v20 = v18.multiply(0.7);
            m972(buf, m, v15.subtract(v19), v9, v10, v11, v5);
            m972(buf, m, v16.subtract(v20), v12, v13, v14, v6);
            m972(buf, m, v16.add(v20), v12, v13, v14, v6);
            m972(buf, m, v15.add(v19), v9, v10, v11, v5);
            m972(buf, m, v15.add(v19), v9, v10, v11, v5);
            m972(buf, m, v16.add(v20), v12, v13, v14, v6);
            m972(buf, m, v16.add(v18), v12, v13, v14, 0);
            m972(buf, m, v15.add(v17), v9, v10, v11, 0);
            m972(buf, m, v15.subtract(v19), v9, v10, v11, v5);
            m972(buf, m, v16.subtract(v20), v12, v13, v14, v6);
            m972(buf, m, v16.subtract(v18), v12, v13, v14, 0);
            m972(buf, m, v15.subtract(v17), v9, v10, v11, 0);
         }
      }
   }

   private Trajectories.Il m965(ItemStack icon, float partial, double speed, double gravity, boolean offHand) {
      float v8 = EventItemUse.player.getYaw(partial);
      float v9 = EventItemUse.player.getPitch(partial);
      double v10 = (double)(
         -MathHelper.sin((double)(v8 * (float) (Math.PI / 180.0))) * MathHelper.cos((double)(v9 * (float) (Math.PI / 180.0)))
      );
      double v12 = (double)(-MathHelper.sin((double)(v9 * (float) (Math.PI / 180.0))));
      float result = v8 * (float) (Math.PI / 180.0);

      double v14 = (double)(MathHelper.cos((double)result) * MathHelper.cos((double)(v9 * (float) (Math.PI / 180.0))));
      Vec3d v16 = new Vec3d(v10, v12, v14).normalize().multiply(speed);
      Vec3d v17 = EventItemUse.player.getVelocity();
      v16 = v16.add(v17.x, EventItemUse.player.isOnGround() ? 0.0 : v17.y, v17.z);
      Vec3d v18 = EventItemUse.player.getLerpedPos(partial);
      double v19 = v18.y + (double)EventItemUse.player.getStandingEyeHeight();
      Vec3d v21 = new Vec3d(v18.x, v19, v18.z).add(new Vec3d(v10, v12, v14).normalize().multiply(0.2));
      Trajectories.Il v22 = this.m966(v21, v16, gravity, EventItemUse.player, EventItemUse.player, icon);
      if (v22 == null) {
         return null;
      } else {
         Vec3d v23 = new Vec3d(v10, v12, v14).normalize();
         Vec3d v24 = Vec3d.fromPolar(0.0F, v8 + 90.0F);
         if (offHand) {

            v24 = v24.multiply(-1.0);
         }

         Vec3d v25 = v24.multiply(0.32).add(0.0, -0.18, 0.0).add(v23.multiply(0.25));
         List<Vec3d> v26 = v22.points;
         int v27 = Math.min(10, v26.size());

         for (int v28 = 0; v28 < v27; v28++) {
            float v29 = 1.0F - (float)v28 / (float)v27;
            v29 *= v29;
            Vec3d v35 = (Vec3d)v26.get(v28);

            v26.set(v28, v35.add(v25.multiply((double)v29)));
         }

         return v22;
      }
   }

   private static boolean m978(ItemStack stack) {

      ChargedProjectilesComponent v1 = (ChargedProjectilesComponent)stack.get(DataComponentTypes.CHARGED_PROJECTILES);
      return v1 != null && !v1.isEmpty();
   }

   private static int m757(int c, float t) {
      float v4 = (float)(255 - c) * 0.45F;

      return c + (int)(v4 * t);
   }

   @EventTarget
   public void onDisplay(EventReceivePacket e) {
      if (EventItemUse.player != null && !this.f827.isEmpty()) {
         if (this.showIcon.getValue() || this.showTime.getValue()) {
            for (Trajectories.Kl v3 : this.f827) {
               Vec3d v4 = Zq.worldSpaceToScreenSpace(v3.impact.add(0.0, 0.25, 0.0));
               if (!(v4.z <= 0.0) && !(v4.z >= 1.0)) {
                  float v5 = (float)v4.x;

                  float v6 = (float)v4.y;
                  float v7 = 10.0F;
                  float v8 = v7 + 4.0F;
                  if (this.showIcon.getValue() && !v3.icon.isEmpty()) {
                     vs.ys.rect(
                        v5 - v8 / 2.0F,
                        v6 - v8 / 2.0F,
                        v8,
                        v8,
                        Up.getColor(11, 11, 11, 140),
                        4.0F
                     );
                     js.drawItemWithContext(e.getDrawContext(), v3.icon, v5 - v7 / 2.0F, v6 - v7 / 2.0F, v7 / 16.0F, 1.0F);
                  }

                  boolean result = this.showTime.getValue();

                  if (result) {
                     String v9 = String.format(Locale.ROOT, "%.1fs", (float)v3.ticks / 20.0F);
                     float v10 = 6.0F;
                     float v11 = Hu.sf_regular.getWidth(v9, v10) + 6.0F;
                     float v12 = v5 - v11 / 2.0F;
                     float v13 = v6 + v8 / 2.0F + 2.0F;
                     vs.ys.rect(v12, v13, v11, v10 + 3.0F, Up.getColor(0, 0, 0, 128), 3.0F);
                     Hu.sf_regular.draw(v9, v12 + 3.0F, v13 + 1.5F, v10, Up.getColor(255));
                  }
               }
            }
         }
      }
   }

   @EventTarget
   public void onRender3D(EventTrace e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         float v2 = e.getTickDelta();
         long v3 = System.nanoTime();
         float v5 = this.f828 == 0L ? 0.05F : Math.min(0.1F, (float)(v3 - this.f828) / 1.0E9F);
         this.f828 = v3;
         this.m960(v2, v5);

         if (!this.f827.isEmpty()) {
            MatrixStack v6 = e.getMatrixStack();
            Vec3d v7 = EventItemUse.gameRenderer.getCamera().getCameraPos();
            Matrix4f v8 = v6.peek().getPositionMatrix();
            Immediate v9 = VertexConsumerProvider.immediate(this.f825);
            if (this.showLine.getValue()) {
               ArrayList<Trajectories.Jl> v10 = new ArrayList<>(this.f827.size());

               for (Trajectories.Kl v12 : this.f827) {
                  Trajectories.Jl v13 = this.m968(v12, v7);
                  if (v13 != null) {
                     v10.add(v13);
                  }
               }

               if (this.glow.getValue()) {
                  VertexConsumer v17 = v9.getBuffer(GLOW_RIBBON_LAYER());

                  for (Trajectories.Jl v25 : v10) {
                     m970(v17, v8, v25);
                  }
               }

               VertexConsumer v18 = v9.getBuffer(RIBBON_LAYER());

               for (Trajectories.Jl v26 : v10) {
                  m969(v18, v8, v26);
                  
               }
            }

            VertexConsumer v16 = v9.getBuffer(FILL_LAYER());

            for (Trajectories.Kl v23 : this.f827) {
               this.m973(v16, v8, v7, v23);
            }

            VertexConsumer v20 = v9.getBuffer(LINE_LAYER());

            for (Trajectories.Kl v27 : this.f827) {
               this.m974(v20, v8, v7, v27);
            }

            v9.draw();
         }
      }
   }

   public Trajectories() {
      this.flying = new BooleanSetting(this, "Flying projectiles", true);
      this.showLine = new BooleanSetting(this, "Trajectory line", true);
      this.glow = new BooleanSetting(this, "Line glow", false).setVisible(() -> {

         return this.showLine.getValue();
      });
      this.showIcon = new BooleanSetting(this, "Item icon", true);
      this.showTime = new BooleanSetting(this, "Time to fall", true);
      this.lineWidth = new SliderSetting(this, "Line thickness", 2.0F, 1.0F, 5.0F, 0.5F).setVisible(() -> {

         return this.showLine.getValue();
      });
      this.indicatorSize = new SliderSetting(this, "Mark size", 0.5F, 0.1F, 2.0F, 0.1F);
      this.f825 = new BufferAllocator(131072);
      this.f826 = new LinkedHashMap<>();
      this.f827 = new ArrayList<>();
      this.f828 = 0L;
   }

   private void m962(float partial, float dt) {
      ItemStack v3 = EventItemUse.player.getMainHandStack();
      ItemStack v4 = EventItemUse.player.getOffHandStack();

      if (this.items.getValue("Ender pearl")) {
         if (v3.isOf(Items.ENDER_PEARL)) {
            this.m961(0, this.m965(v3, partial, 1.5, 0.03, false), dt);
         } else if (v4.isOf(Items.ENDER_PEARL)) {
            this.m961(0, this.m965(v4, partial, 1.5, 0.03, true), dt);
         }
      }

      if (this.items.getValue("Arrows")) {
         if (EventItemUse.player.isUsingItem() && EventItemUse.player.getActiveItem().getItem() == Items.BOW) {
            float v11 = BowItem.getPullProgress(EventItemUse.player.getItemUseTime());
            if (v11 >= 0.1F) {
               boolean v13 = EventItemUse.player.getActiveHand() == Hand.OFF_HAND;
               ItemStack temp3 = new ItemStack(Items.ARROW);
               this.m961(0, this.m965(temp3, partial, (double)v11 * 3.0, 0.05, v13), dt);
            }
         } else {
            ItemStack v5 = null;

            boolean v6 = false;
            if (v3.isOf(Items.CROSSBOW)) {
               v5 = v3;
            } else if (v4.isOf(Items.CROSSBOW)) {
               v5 = v4;
               v6 = true;
            }

            if (v5 != null && m978(v5)) {
               this.m961(0, this.m965(this.m963(v5), partial, 3.15, 0.05, v6), dt);
            }
         }
      }

      if (this.items.getValue("Trident") && EventItemUse.player.isUsingItem() && EventItemUse.player.getActiveItem().getItem() == Items.TRIDENT) {
         int v12 = EventItemUse.player.getItemUseTime();
         if (v12 > 0) {
            float v14 = Math.min((float)v12 / 10.0F, 1.0F);
            if (v14 < 0.1F) {
               v14 = 0.1F;
            }

            boolean v7 = EventItemUse.player.getActiveHand() == Hand.OFF_HAND;
            this.m961(0, this.m965(new ItemStack(Items.TRIDENT), partial, 2.5 * (double)v14, 0.05, v7), dt);
         }
      }
   }

   private static void m972(VertexConsumer buf, Matrix4f m, Vec3d v, int r, int g, int b, int a) {
      VertexConsumer result = buf.vertex(m, (float)v.x, (float)v.y, (float)v.z);

      result.color(r, g, b, a);
   }

   private Trajectories.Il m966(Vec3d pos, Vec3d vel, double gravity, Entity ignore, Entity owner, ItemStack icon) {
      ArrayList v8 = new ArrayList(128);
      v8.add(pos);
      double v9 = 0.25;
      double v11 = Math.pow(0.99, v9);
      double v13 = gravity * v9;

      for (int v15 = 0; v15 < 200; v15++) {
         for (int v16 = 0; v16 < 4; v16++) {
            Vec3d v17 = pos.add(vel.multiply(v9));
            BlockHitResult v18 = EventItemUse.world.raycast(new RaycastContext(pos, v17, ShapeType.COLLIDER, FluidHandling.NONE, ignore));
            Vec3d v19 = v18.getType() == Type.BLOCK ? v18.getPos() : v17;
            Entity v20 = null;
            Vec3d v21 = null;
            double v22 = Double.MAX_VALUE;
            Box v24 = new Box(pos, v19).expand(0.25);

            for (Object result : EventItemUse.world.getOtherEntities(ignore, v24, other -> {
               if (other instanceof LivingEntity && other.isAlive() && other != owner) {
                  boolean var10000x = other.isSpectator();
                  if (!var10000x) {
                     return true;
                  }
               }

               return false;
            })) {

               Entity v26 = (Entity)result;
               Vec3d v27 = (Vec3d)v26.getBoundingBox().expand(0.25).raycast(pos, v19).orElse(null);
               if (v27 != null) {
                  double v28 = v27.squaredDistanceTo(pos);
                  if (v28 < v22) {
                     v22 = v28;
                     v20 = v26;
                     v21 = v27;
                  }
               }
            }

            if (v20 != null) {
               v8.add(v21);
               return new Trajectories.Il(m967(v8), v21, v15 + 1, v20, icon);
            }

            if (v18.getType() == Type.BLOCK) {
               v8.add(v19);
               return new Trajectories.Il(m967(v8), v19, v15 + 1, null, icon);
            }

            v8.add(v17);
            pos = v17;
            vel = vel.multiply(v11).subtract(0.0, v13, 0.0);
            if (v17.y < (double)(EventItemUse.world.getBottomY() - (16))) {
               return null;
            }
         }
      }

      return null;
   }

   private void m964(float partial, float dt) {
      for (Entity v4 : EventItemUse.world.getEntities()) {
         if (!(v4.getVelocity().lengthSquared() < 4.0E-4)) {
            double v5;
            ItemStack v7;
            if (v4 instanceof EnderPearlEntity) {
               if (!this.items.getValue("Ender pearl")) {
                  continue;
               }

               v5 = 0.03;
               v7 = new ItemStack(Items.ENDER_PEARL);
            } else if (v4 instanceof TridentEntity) {
               TridentEntity v8 = (TridentEntity)v4;
               if (!this.items.getValue("Trident") || v8.isOnGround() || v8.isNoClip()) {
                  continue;
               }

               v5 = 0.05;
               v7 = new ItemStack(Items.TRIDENT);
            } else {
               if (!(v4 instanceof ArrowEntity)) {

                  if (!(v4 instanceof PersistentProjectileEntity)) {
                     continue;
                  }
               }

               if (!this.items.getValue("Arrows")) {
                  continue;
               }

               boolean v17 = v4 instanceof ArrowEntity;

               if (v17) {
                  ArrowEntity v9 = (ArrowEntity)v4;
                  if (v9.isOnGround()) {
                     continue;
                  }
               }

               v5 = 0.05;
               v7 = new ItemStack(Items.ARROW);
            }

            Vec3d v15 = v4.getLerpedPos(partial);
            Vec3d v16 = v4.getVelocity();
            Entity v10 = v4 instanceof ProjectileEntity v11 ? v11.getOwner() : null;
            this.m961(v4.getId(), this.m966(v15, v16, v5, v4, v10, v7), dt);
         }
      }
   }

   private static int m977(int color) {
      int result = color >> 24;

      int v1 = result & 255;
      return v1 == 0 ? 255 : v1;
   }

   @Override
   protected void onDisable() {
      this.f826.clear();

      this.f827.clear();

      this.f828 = 0L;
   }

   private static void m970(VertexConsumer buf, Matrix4f m, Trajectories.Jl d) {
      int v3 = d.rel.length;

      for (int v4 = 0; v4 < v3 - 1; v4++) {
         int v5 = (int)(d.alpha[v4] * 0.3F * 255.0F);
         int v6 = (int)(d.alpha[v4 + 1] * 0.3F * 255.0F);
         if (v5 > 0 || v6 > 0) {
            Vec3d v7 = d.rel[v4];
            Vec3d v8 = d.rel[v4 + 1];
            Vec3d result = d.side[v4];
            double temp1 = (double)(d.halfW[v4] * 3.0F);

            Vec3d v9 = result.multiply(temp1);
            Vec3d v10 = d.side[v4 + 1].multiply((double)(d.halfW[v4 + 1] * 3.0F));
            m972(buf, m, v7, d.cr, d.StringSetting, d.cb, v5);
            m972(buf, m, v8, d.cr, d.StringSetting, d.cb, v6);
            m972(buf, m, v8.add(v10), d.cr, d.StringSetting, d.cb, 0);
            m972(buf, m, v7.add(v9), d.cr, d.StringSetting, d.cb, 0);
            m972(buf, m, v7, d.cr, d.StringSetting, d.cb, v5);
            m972(buf, m, v8, d.cr, d.StringSetting, d.cb, v6);
            m972(buf, m, v8.subtract(v10), d.cr, d.StringSetting, d.cb, 0);
            m972(buf, m, v7.subtract(v9), d.cr, d.StringSetting, d.cb, 0);
         }
      }
   }

   private void m961(int key, Trajectories.Il raw, float dt) {
      if (raw != null) {
         Trajectories.Kl v4 = this.f826.get(key);
         if (v4 == null) {
            v4 = Trajectories.Kl.from(raw);
            this.f826.put(key, v4);
         } else {
            v4.blendToward(raw, dt, 100.0F);
         }

         v4.active = true;
      }
   }

   private static List<Vec3d> m967(List<Vec3d> points) {
      if (points.size() < 2) {

         return points;
      } else {
         ArrayList v1 = new ArrayList(points.size() * 2);
         v1.add((Vec3d)points.getFirst());

         for (int v2 = 0; v2 + 1 < points.size(); v2++) {
            Vec3d v3 = (Vec3d)points.get(v2);
            Vec3d v4 = (Vec3d)points.get(v2 + 1);
            v1.add(v3.lerp(v4, 0.33));
            v1.add(v3.lerp(v4, 0.66));
            v1.add(v4);
         }

         return v1;
      }
   }

   private void m973(VertexConsumer fill, Matrix4f matrix, Vec3d cam, Trajectories.Kl state) {
      float v5 = this.indicatorSize.getValue();
      if (!(v5 <= 0.01F)) {
         Vec3d v6 = state.impact;
         boolean v7 = state.hitEntity instanceof LivingEntity;
         int v8 = v7
            ? Up.getColor(64, 255, 64, 160)
            : Up.multAlpha(Up.fade(1), 0.6F);
         int v33;
         if (v7) {
            v33 = 64;
            int temp1 = 255;

            v33 = Up.getColor(v33, temp1, 64, 40);
         } else {
            v33 = Up.multAlpha(Up.fade(1), 0.15F);
         }

         int v9 = v33;
         float v10 = (float)(v6.x - cam.x);
         float v11 = (float)(v6.y - cam.y) + 0.02F;
         float v12 = (float)(v6.z - cam.z);
         int v13 = m976(v8, 16);
         int v14 = m976(v8, 8);
         int v15 = m976(v8, 0);
         int v16 = m977(v8);
         int v17 = m976(v9, 16);
         int v18 = m976(v9, 8);
         int v19 = m976(v9, 0);
         int v20 = m977(v9);

         for (int v21 = 0; v21 < 24; v21++) {
            double v22 = (Math.PI * 2) * (double)v21 / 24.0;
            int v35 = v21 + 1;

            double v34 = (Math.PI * 2) * (double)v35 / 24.0;

            double v24 = v34;
            float v26 = v10 + (float)(Math.cos(v22) * (double)v5);
            float v27 = v12 + (float)(Math.sin(v22) * (double)v5);
            float v28 = v10 + (float)(Math.cos(v24) * (double)v5);
            float v29 = v12 + (float)(Math.sin(v24) * (double)v5);
            fill.vertex(matrix, v10, v11, v12).color(v13, v14, v15, v16);
            fill.vertex(matrix, v26, v11, v27).color(v17, v18, v19, v20);
            fill.vertex(matrix, v28, v11, v29).color(v17, v18, v19, v20);
            fill.vertex(matrix, v10, v11, v12).color(v13, v14, v15, v16);
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class Il {
      public Entity hitEntity() {

         return this.hitEntity;
      }

      final List<Vec3d> points;
      final Vec3d impact;
      final int ticks;
      final Entity hitEntity;
      final ItemStack icon;

      Il(List<Vec3d> points, Vec3d impact, int ticks, Entity hitEntity, ItemStack icon) {
         this.points = points;
         this.impact = impact;
         this.ticks = ticks;
         this.hitEntity = hitEntity;
         this.icon = icon;
      }

      public int ticks() {

         return this.ticks;
      }

      @Override
      public final boolean equals(Object o) {
         return this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.points, ((Trajectories.Il)o).points) && java.util.Objects.equals(this.impact, ((Trajectories.Il)o).impact) && java.util.Objects.equals(this.ticks, ((Trajectories.Il)o).ticks) && java.util.Objects.equals(this.hitEntity, ((Trajectories.Il)o).hitEntity) && java.util.Objects.equals(this.icon, ((Trajectories.Il)o).icon));
      }

      @Override
      public final int hashCode() {
         int result = java.util.Objects.hash(this.points, this.impact, this.ticks, this.hitEntity, this.icon);

         return result;
      }

      public ItemStack icon() {

         return this.icon;
      }

      public Vec3d impact() {

         return this.impact;
      }

      public List<Vec3d> points() {

         return this.points;
      }

      @Override
      public final String toString() {

         return "[" + "points=" + this.points + ", " + "impact=" + this.impact + ", " + "ticks=" + this.ticks + ", " + "hitEntity=" + this.hitEntity + ", " + "icon=" + this.icon + "]";
      }

      
   }

   @Environment(EnvType.CLIENT)
   private static final class Jl {
      Vec3d[] rel;
      int StringSetting;
      int cr;
      float[] halfW;
      float[] alpha;
      int cb;
      Vec3d[] side;

      
   }

   @Environment(EnvType.CLIENT)
   private static final class Kl {
      boolean active;
      Entity hitEntity;
      ItemStack icon;
      List<Vec3d> points = new ArrayList<>();
      int ticks;
      Vec3d impact = Vec3d.ZERO;

      static Trajectories.Kl from(Trajectories.Il raw) {
         Trajectories.Kl v1 = new Trajectories.Kl();
         v1.points = new ArrayList<>(raw.points());

         v1.impact = raw.impact();

         v1.ticks = raw.ticks();
         v1.hitEntity = raw.hitEntity();
         v1.icon = raw.icon().copy();
         return v1;
      }

      private Kl() {
         this.icon = ItemStack.EMPTY;
      }

      void blendToward(Trajectories.Il raw, float dt, float speed) {
         float v4 = 1.0F - (float)Math.exp((double)(-dt * speed));

         if (this.impact.squaredDistanceTo(raw.impact()) > 4096.0) {
            this.points = new ArrayList<>(raw.points());
            this.impact = raw.impact();
         } else {
            this.impact = this.impact.lerp(raw.impact(), (double)v4);
            this.m957(raw.points(), v4);
         }

         this.ticks = raw.ticks();
         this.hitEntity = raw.hitEntity();
         this.icon = raw.icon().copy();
      }

      private void m957(List<Vec3d> target, float k) {
         if (target.isEmpty()) {
            this.points.clear();
         } else {
            int v3 = Math.max(this.points.size(), target.size());
            if (v3 <= 1) {
               this.points = new ArrayList<>(target);
            } else {
               List v4 = m958(this.points, v3);
               List v5 = m958(target, v3);
               this.points = new ArrayList<>(v3);
               int v6 = 0;

               while (true) {

                  if (v6 >= v3) {
                     return;
                  }

                  float v7 = k * (0.15F + 0.85F * (float)v6 / (float)(v3 - 1));
                  this.points.add(((Vec3d)v4.get(v6)).lerp((Vec3d)v5.get(v6), (double)v7));
                  v6++;
               }
            }
         }
      }

      private static List<Vec3d> m958(List<Vec3d> src, int count) {
         if (src.isEmpty()) {
            return new ArrayList<>();
         } else if (src.size() != 1 && count > 1) {
            double v9 = 0.0;

            for (int v10 = 0; v10 + 1 < src.size(); v10++) {

               v9 += ((Vec3d)src.get(v10)).distanceTo((Vec3d)src.get(v10 + 1));
            }

            ArrayList v11 = new ArrayList(count);
            v11.add((Vec3d)src.getFirst());

            for (int v5 = 1; v5 < count - 1; v5++) {
               v11.add(m959(src, v9 * (double)v5 / (double)(count - 1)));
            }

            v11.add((Vec3d)src.getLast());
            return v11;
         } else {
            ArrayList v2 = new ArrayList(count);
            Vec3d v3 = (Vec3d)src.getFirst();

            for (int v4 = 0; v4 < count; v4++) {

               v2.add(v3);
            }

            return v2;
         }
      }

      private static Vec3d m959(List<Vec3d> src, double dist) {
         double v3 = 0.0;

         for (int v5 = 0; v5 + 1 < src.size(); v5++) {
            Vec3d v6 = (Vec3d)src.get(v5);
            Vec3d v7 = (Vec3d)src.get(v5 + 1);
            double v8 = v6.distanceTo(v7);
            if (v3 + v8 >= dist) {
               double v10 = v8 <= 1.0E-8 ? 0.0 : (dist - v3) / v8;
               return v6.lerp(v7, v10);
            }

            v3 += v8;
         }

         return (Vec3d)src.getLast();
      }

      
   }
}
