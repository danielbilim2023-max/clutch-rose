package dev.clutch.module.impl.combat;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.passive.CodEntity;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.GlowSquidEntity;
import net.minecraft.entity.passive.PufferfishEntity;
import net.minecraft.entity.passive.SalmonEntity;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.passive.TropicalFishEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Tf;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.mt;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.misc.Jp;
import dev.clutch.utils.misc.Pp;
import dev.clutch.utils.misc.Kp;
import dev.clutch.utils.render.ColorPalette;
import dev.clutch.utils.render.gl.Jf;
import dev.clutch.utils.render.gl.Kf;
import dev.clutch.utils.render.gl.Lf;
import dev.clutch.utils.render.gl.Wg;
import dev.clutch.module.impl.misc.FakePlayer;
import dev.clutch.utils.ItemUtil;
import dev.clutch.utils.media.Kr;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventInteract;
import dev.clutch.event.impl.EventPlayerLook;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.impl.movement.Sprint;
import dev.clutch.module.impl.render.Particles;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Attack Aura",
   desc = "Automatically aims at and attacks targets",
   category = Category.COMBAT,
   key = 82
)
@Environment(EnvType.CLIENT)
public class AttackAura extends Module implements Jf {
   private long f260;
   public Vec3d targetPoint;
   private Matrix4f f268;
   private float f258;
   public SliderSetting imgSpeed;
   public SliderSetting conOrbit;
   public SliderSetting pulseCount;
   public Vec3d currentPoint;
   private double f264;
   public SliderSetting spiralPointSize;
   private float f257;
   public SliderSetting conPointSize;
   public BooleanSetting cubeColorOnHit;
   public SliderSetting bublikSpeed;
   public Sf previewButton = Lf.button(this);
   private final Lf f251 = Lf.of(this, 4.0F, 0.0F, 2.0F);
   public SliderSetting gyroSpeed;
   public SliderSetting lightningWidth;
   public ModeSetting typeTargetESP;
   private int count;
   private float f254;
   public static int stoptick = 0;
   public ModeSetting typeSnap;
   public SliderSetting funnelSpeed;
   private float f263;
   public SliderSetting ghostSpeed;
   public LivingEntity previewTarget;
   public StopWatch timeSped1;
   public boolean pitchFlickActive;
   private static RenderPipeline cubePipelineCache;
   private static RenderPipeline CUBE_PIPELINE() {
      if (cubePipelineCache == null) {
         cubePipelineCache = RenderPipelines.register(
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("client", "pipeline/aura_target_cube"))
         .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
      }
      return cubePipelineCache;
   }
   public static float lastPitch;
   public Tf lightningColor;
   public BooleanSetting cubeGlow;
   public SliderSetting sizeGlow;
   public SliderSetting spiralGlow;
   public ModeSetting typeSprint;
   public MultiSetting others;
   public MultiSetting noattackto;
   private static RenderLayer cubeLayerCache;
   private static RenderLayer CUBE_LAYER() {
      if (cubeLayerCache == null) {
         cubeLayerCache =  RenderLayer.of(
      "aura_target_cube",
      RenderSetup.builder(CUBE_PIPELINE()).translucent().expectedBufferSize(16384).build()
   );
      }
      return cubeLayerCache;
   }
   public BooleanSetting funnelReverse;
   public static float lastYaw;
   public SliderSetting conSpeed;
   private boolean f265;
   public SliderSetting gyroSize;
   public SliderSetting pulseSegs;
   public static long lastAttackTime = 0L;
   public StopWatch timeSped2;
   public SliderSetting funnelSize;
   public SliderSetting spiralPoints;
   private LivingEntity f261;
   public SliderSetting spiralHeight;
   private float f255;
   public SliderSetting attackRange = new SliderSetting(this, "Attack range", 3.0F, 2.5F, 3.0F, 0.1F);
   public SliderSetting spiralSpeed;
   public SliderSetting lightningBranches;
   private Vec3d f262;
   public SliderSetting cubeRotateSpeed;
   private final List<AttackAura.Gg> f266;
   public SliderSetting pulseSpeed;
   public SliderSetting spiralRadius;
   private float f256;
   public SliderSetting conStars;
   public SliderSetting cubeThickness;
   public float tick;
   public SliderSetting preRange = new SliderSetting(this, "Detection range", 1.0F, 0.0F, 3.0F, 0.1F);
   public ModeSetting typeImages;
   private int f252;
   public SliderSetting pulseRadius;
   private int f259;
   public SliderSetting spiralArms;
   public SliderSetting tespRingSpeed;
   public SliderSetting imgSize;
   public ModeSetting typeMove;
   public BooleanSetting conLines;
   public boolean justAttacked;
   public ModeSetting typeGhost;
   public static LivingEntity target = null;
   public SliderSetting funnelCoils;
   public SliderSetting conGlow;
   public SliderSetting mandalaSpeed;
   private final Random f267;
   public SliderSetting fov;
   public SliderSetting mandalaSize;
   public long attackFlickAt;
   public SliderSetting sizeGlowOFF;
   private int f253;
   public SliderSetting funnelGlow;
   public BooleanSetting gyroCore;
   public SliderSetting funnelPoints;
   public SliderSetting funnelPointSize;
   public BooleanSetting fovRender;
   public ModeSetting typeRotation;
   public long pitchFlickEndTime;
   public SliderSetting cubeSize;
   public SliderSetting mandalaHeight;
   public MultiSetting targets = new MultiSetting(
      this,
      "Targets",
      new BooleanSetting("Players", true),
      new BooleanSetting("Unarmored players", true),
      new BooleanSetting("Mobs", false),
      new BooleanSetting("Friends", false)
   );
   public SliderSetting bublikSize;
   public BooleanSetting mandalaBeams;

   @Override
   public void previewSpawn(Kf c) {
      if (c.dummy() != null) {
         c.dummy().hurtTime = 10;
         if (this.typeTargetESP.is("Lightning")) {
            Vec3d result = c.dummy().getEntityPos();
            double temp2 = (double)c.dummy().getHeight() * 0.5;

            Vec3d v2 = result.add(0.0, temp2, 0.0);
            mt.strikeAt(v2);

            
         }
      }
   }

   private void m277() {
      float v1 = this.f263;
      Vec3d v2 = this.f262;
      Quaternionf v3 = new Quaternionf().rotateY((float)Math.toRadians((double)this.f254)).rotateX((float)Math.toRadians((double)this.f255));
      double v4 = this.f264 + 0.05;

      for (float[] v9 : this.m268(v1)) {
         Vector3f v10 = v3.transform(new Vector3f(v9[0], v9[1], v9[2]));
         Vector3f v11 = v3.transform(new Vector3f(v9[3], v9[4], v9[5]));
         Vec3d v12 = v2.add((double)v10.x, (double)v10.y, (double)v10.z);
         Vec3d v13 = v2.add((double)v11.x, (double)v11.y, (double)v11.z);

         Vec3d v14 = v12.add(v13).multiply(0.5);
         Vector3f v15 = new Vector3f(
            (float)(v13.x - v14.x), (float)(v13.y - v14.y), (float)(v13.z - v14.z)
         );
         Vec3d v16 = v14.subtract(v2);
         if (v16.lengthSquared() < 1.0E-6) {
            v16 = new Vec3d(this.f267.nextDouble() - 0.5, 0.0, this.f267.nextDouble() - 0.5);
         }

         v16 = v16.normalize();
         double v17 = 0.12 + this.f267.nextDouble() * 0.14;
         Vec3d v19 = v16.multiply(v17)
            .add((this.f267.nextDouble() - 0.5) * 0.06, 0.08 + this.f267.nextDouble() * 0.16, (this.f267.nextDouble() - 0.5) * 0.06);
         Vector3f v20 = new Vector3f(this.f267.nextFloat() - 0.5F, this.f267.nextFloat() - 0.5F, this.f267.nextFloat() - 0.5F);
         if (v20.lengthSquared() < 1.0E-6F) {
            v20.set(0.0F, 1.0F, 0.0F);
         }

         v20.normalize();
         float v21 = 0.12F + this.f267.nextFloat() * 0.28F;
         int v22 = 50 + this.f267.nextInt(30);
         this.f266.add(new AttackAura.Gg(v14, v15, v19, v20, v21, v4, v22));
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (EventItemUse.player != null && EventItemUse.gameRenderer.getCamera() != null && EventItemUse.world != null) {
         lastPitch = EventItemUse.gameRenderer.getCamera().getPitch();
         lastYaw = EventItemUse.gameRenderer.getCamera().getYaw();
      }

      target = null;
      this.targetPoint = null;

      this.currentPoint = null;
      this.f252 = 0;
      this.pitchFlickActive = false;
      this.resetCubeState();
      mt.clear();
      Wg[] v1 = Wg.values();

      for (Wg v4 : v1) {
         v4.getRotation().reset();
      }
   }

   private void m275(
      VertexConsumer consumer,
      Vector3f start00,
      Vector3f start10,
      Vector3f start11,
      Vector3f start01,
      Vector3f end00,
      Vector3f end10,
      Vector3f end11,
      Vector3f end01,
      int color
   ) {
      this.m276(consumer, this.f268, start00, end00, end10, start10, color);

      this.m276(consumer, this.f268, start10, end10, end11, start11, color);
      this.m276(consumer, this.f268, start11, end11, end01, start01, color);
      this.m276(consumer, this.f268, start01, end01, end00, start00, color);
   }

   private int m278Color() {
      int v1 = Up.getClientColor1(1);
      if ((v1 >> 24 & 255) == 0) {
         v1 |= -16777216;
         
      }

      return v1;
   }

   private void m279(VertexConsumer consumer, float startX, float startY, float startZ, float endX, float endY, float endZ, float thickness, int color) {
      if ((color >> 24 & 255) > 0) {
         Vector3f v10 = new Vector3f(startX, startY, startZ);
         Vector3f v11 = new Vector3f(endX, endY, endZ);
         Vector3f v12 = new Vector3f(v11).sub(v10);
         if (!(v12.lengthSquared() < 1.0E-10F)) {
            v12.normalize();
            Vector3f result;
            if (Math.abs(v12.y) < 0.99F) {
               result = new Vector3f(0.0F, 1.0F, 0.0F);
            } else {
              result = new Vector3f(1.0F, 0.0F, 0.0F);
            }

            Vector3f v13 = result;
            Vector3f v14 = new Vector3f();
            v12.cross(v13, v14).normalize().mul(thickness);
            Vector3f v15 = new Vector3f();
            v12.cross(v14, v15).normalize().mul(thickness);
            Vector3f v16 = new Vector3f(v10).sub(v14).sub(v15);
            Vector3f v17 = new Vector3f(v10).add(v14).sub(v15);
            Vector3f v18 = new Vector3f(v10).add(v14).add(v15);
            Vector3f v19 = new Vector3f(v10).sub(v14).add(v15);
            Vector3f v20 = new Vector3f(v11).sub(v14).sub(v15);
            Vector3f v21 = new Vector3f(v11).add(v14).sub(v15);
            Vector3f v22 = new Vector3f(v11).add(v14).add(v15);
            Vector3f v23 = new Vector3f(v11).sub(v14).add(v15);
            this.m275(consumer, v16, v17, v18, v19, v20, v21, v22, v23, color);
         }
      }
   }

   public AttackAura() {
      String temp4 = "Aim type";
      String[] temp5 = new String[6];
      temp5[0] = "SpookyTime";
      temp5[1] = "Snap";
      temp5[2] = "HvH";
      temp5[3] = "DonutSMP";
      temp5[4] = "Neuro";
      temp5[5] = "SpookyDuel";
      this.typeRotation = new ModeSetting(this, temp4, temp5);
      this.typeSnap = new ModeSetting(this, "Snap mode", "360", "Fov").setVisible(() -> {
         boolean result = this.typeRotation.is("Snap");

         return result;
      });
      this.fov = new SliderSetting(this, "Fov", 50.0F, 25.0F, 90.0F, 1.0F).setVisible(() -> {
         boolean result = this.typeRotation.is("Snap");
         int v1x = 634296923;
         int temp1 = v1x * (v1x + 1);

         return result && this.typeSnap.is("Fov");
      });
      this.fovRender = new BooleanSetting(this, "Show Fov", false).setVisible(() -> {
         boolean result = this.typeRotation.is("Snap");

         if (result) {

            if (this.typeSnap.is("Fov")) {
               return true;
            }
         }

         return false;
      });
      this.typeSprint = new ModeSetting(this, "Sprint mode", "Legit", "Packet", "Silent");
      this.typeMove = new ModeSetting(
         this,
         "Movement correction",
         "Focused",
         "Free"
      );
      temp4 = "Target HUD";
      temp5 = new String[16];
      temp5[0] = "Image";
      temp5[1] = "Spirits";
      temp5[2] = "Ring";
      temp5[3] = "Cubes";
      temp5[4] = "Cube";
      temp5[5] = "Skush";
      temp5[6] = "Ghosts";
      temp5[7] = "Donut";
      temp5[8] = "Funnel";
      temp5[9] = "Spiral";
      temp5[10] = "Pulse";
      temp5[11] = "Constellation";
      temp5[12] = "Gyroscope";
      temp5[13] = "Mandala";
      temp5[14] = "Lightning";
      temp5[15] = "Do not display";
      this.typeTargetESP = new ModeSetting(this, temp4, temp5);
      this.typeGhost = new ModeSetting(this, "Ghost type", "1", "2", "3", "4")
         .setVisible(() -> this.typeTargetESP.is("Ghosts"));
      this.ghostSpeed = new SliderSetting(this, "Ghost speed", 900.0F, 400.0F, 1500.0F, 50.0F)
         .setVisible(() -> {
            int v1x = -573726146;
            int temp2 = v1x * (v1x + 1);

            return this.typeTargetESP.is("Ghosts");
         });
      this.sizeGlow = new SliderSetting(this, "Glow strength", 0.35F, 0.1F, 0.75F, 0.05F).setVisible(() -> {
         boolean result = this.typeTargetESP.is("Ghosts");

         Boolean v4 = result;
         int v1x = 1283096067;

         return v4;
      });
      this.sizeGlowOFF = new SliderSetting(this, "Glow size", 0.7F, 0.1F, 2.0F, 0.05F)
         .setVisible(() -> {
            boolean result = this.typeTargetESP.is("Ghosts");

            return result;
         });
      this.typeImages = new ModeSetting(this, "Image type", "1", "2", "3", "4").setVisible(() -> {
         boolean result = this.typeTargetESP.is("Image");

         return result;
      });
      this.imgSpeed = new SliderSetting(this, "Image speed", 1000.0F, 500.0F, 3000.0F, 100.0F)
         .setVisible(() -> {
            int v1x = -301862641;
            int v2x = 1333742381;
            int temp3 = v2x + 1;

            return this.typeTargetESP.is("Image");
         });
      this.imgSize = new SliderSetting(this, "Image size", 1.0F, 0.25F, 3.0F, 0.05F).setVisible(() -> {
         int v2x = 1434856412;

         return this.typeTargetESP.is("Image");
      });
      this.tespRingSpeed = new SliderSetting(this, "Ring speed", 1800.0F, 600.0F, 4000.0F, 100.0F)
         .setVisible(() -> {

            return this.typeTargetESP.is("Ring");
         });
      this.bublikSpeed = new SliderSetting(this, "Donut speed", 1400.0F, 600.0F, 4000.0F, 100.0F)
         .setVisible(() -> {

            return this.typeTargetESP.is("Donut");
         });
      this.bublikSize = new SliderSetting(this, "Donut size", 1.0F, 0.5F, 2.5F, 0.05F).setVisible(() -> {
         boolean result = this.typeTargetESP.is("Donut");

         return result;
      });
      this.cubeSize = new SliderSetting(this, "Cube size", 1.15F, 0.6F, 2.5F, 0.05F).setVisible(() -> {

         return this.typeTargetESP.is("Cube");
      });
      this.cubeRotateSpeed = new SliderSetting(this, "Cube rotation speed", 1.2F, 0.2F, 4.0F, 0.05F)
         .setVisible(() -> {
            Boolean result = this.typeTargetESP.is("Cube");

            return result;
         });
      this.cubeThickness = new SliderSetting(this, "Cube thickness", 2.2F, 0.6F, 5.0F, 0.1F)
         .setVisible(() -> this.typeTargetESP.is("Cube"));
      this.cubeColorOnHit = new BooleanSetting(this, "Cube color on hit", true)
         .setVisible(() -> this.typeTargetESP.is("Cube"));
      this.cubeGlow = new BooleanSetting(this, "Cube glow", true).setVisible(() -> {

         return this.typeTargetESP.is("Cube");
      });
      this.funnelCoils = new SliderSetting(this, "Funnel coils", 3.0F, 1.0F, 6.0F, 1.0F).setVisible(() -> {
         int v1x = -1281378661;

         return this.typeTargetESP.is("Funnel");
      });
      this.funnelPoints = new SliderSetting(this, "Dots per coil", 28.0F, 10.0F, 60.0F, 2.0F).setVisible(() -> {

         return this.typeTargetESP.is("Funnel");
      });
      this.funnelSpeed = new SliderSetting(this, "Funnel speed", 1400.0F, 400.0F, 4000.0F, 100.0F)
         .setVisible(() -> {
            int v1x = -357808834;

            return this.typeTargetESP.is("Funnel");
         });
      this.funnelSize = new SliderSetting(this, "Funnel width", 1.0F, 0.3F, 2.5F, 0.05F).setVisible(() -> {

         return this.typeTargetESP.is("Funnel");
      });
      this.funnelReverse = new BooleanSetting(this, "Reverse funnel", false).setVisible(() -> {

         return this.typeTargetESP.is("Funnel");
      });
      this.funnelPointSize = new SliderSetting(this, "Funnel dot size", 0.16F, 0.04F, 0.6F, 0.02F)
         .setVisible(() -> {

            return this.typeTargetESP.is("Funnel");
         });
      this.funnelGlow = new SliderSetting(this, "Funnel glow", 0.5F, 0.0F, 1.0F, 0.05F)
         .setVisible(() -> {

            return this.typeTargetESP.is("Funnel");
         });
      this.spiralArms = new SliderSetting(this, "Spiral arms", 3.0F, 1.0F, 5.0F, 1.0F).setVisible(() -> {
         int v1x = 56527261;

         return this.typeTargetESP.is("Spiral");
      });
      this.spiralPoints = new SliderSetting(this, "Dots per arm", 20.0F, 8.0F, 40.0F, 1.0F).setVisible(() -> {

         return this.typeTargetESP.is("Spiral");
      });
      this.spiralSpeed = new SliderSetting(this, "Spiral speed", 2000.0F, 500.0F, 5000.0F, 100.0F)
         .setVisible(() -> {
            Boolean result = this.typeTargetESP.is("Spiral");
            int v1x = -327024439;
            int temp1 = v1x * (v1x + 1) % 2;

            if (temp1 != 0) {
               }

            return result;
         });
      this.spiralRadius = new SliderSetting(this, "Spiral radius", 1.0F, 0.3F, 2.0F, 0.05F).setVisible(() -> {
         Boolean result = this.typeTargetESP.is("Spiral");

         return result;
      });
      this.spiralHeight = new SliderSetting(this, "Spiral height", 1.2F, 0.5F, 3.0F, 0.1F)
         .setVisible(() -> this.typeTargetESP.is("Spiral"));
      this.spiralPointSize = new SliderSetting(this, "Spiral dot size", 0.16F, 0.04F, 0.6F, 0.02F)
         .setVisible(() -> {
            Boolean result = this.typeTargetESP.is("Spiral");
            int v1x = 555511940;

            return result;
         });
      this.spiralGlow = new SliderSetting(this, "Spiral glow", 0.5F, 0.0F, 1.0F, 0.05F)
         .setVisible(() -> {

            return this.typeTargetESP.is("Spiral");
         });
      this.pulseCount = new SliderSetting(this, "Wave count", 3.0F, 1.0F, 6.0F, 1.0F).setVisible(() -> {

         return this.typeTargetESP.is("Pulse");
      });
      this.pulseSpeed = new SliderSetting(this, "Wave speed", 1200.0F, 400.0F, 3000.0F, 100.0F)
         .setVisible(() -> this.typeTargetESP.is("Pulse"));
      this.pulseRadius = new SliderSetting(this, "Max radius", 1.5F, 0.5F, 3.0F, 0.1F).setVisible(() -> {

         boolean result = this.typeTargetESP.is("Pulse");

         return result;
      });
      this.pulseSegs = new SliderSetting(this, "Ring segments", 40.0F, 16.0F, 80.0F, 4.0F)
         .setVisible(() -> this.typeTargetESP.is("Pulse"));
      this.conStars = new SliderSetting(this, "Stars", 8.0F, 3.0F, 16.0F, 1.0F).setVisible(() -> {

         boolean result = this.typeTargetESP.is("Constellation");

         return result;
      });
      this.conSpeed = new SliderSetting(this, "Constellation speed", 3000.0F, 800.0F, 7000.0F, 200.0F)
         .setVisible(() -> this.typeTargetESP.is("Constellation"));
      this.conOrbit = new SliderSetting(this, "Orbit", 1.0F, 0.4F, 2.5F, 0.05F).setVisible(() -> {

         return this.typeTargetESP.is("Constellation");
      });
      this.conLines = new BooleanSetting(this, "Lines between stars", true).setVisible(() -> {

         return this.typeTargetESP.is("Constellation");
      });
      this.conPointSize = new SliderSetting(this, "Star size", 0.16F, 0.04F, 0.6F, 0.02F).setVisible(() -> {

         return this.typeTargetESP.is("Constellation");
      });
      this.conGlow = new SliderSetting(this, "Star glow", 0.5F, 0.0F, 1.0F, 0.05F).setVisible(() -> {

         return this.typeTargetESP.is("Constellation");
      });
      this.gyroSpeed = new SliderSetting(this, "Gyroscope speed", 1800.0F, 600.0F, 4000.0F, 100.0F)
         .setVisible(() -> {
            int v1x = 1214196022;

            return this.typeTargetESP.is("Gyroscope");
         });
      this.gyroSize = new SliderSetting(this, "Gyroscope size", 1.0F, 0.4F, 2.0F, 0.05F)
         .setVisible(() -> {

            return this.typeTargetESP.is("Gyroscope");
         });
      this.gyroCore = new BooleanSetting(this, "Core", true).setVisible(() -> {
         Boolean result = this.typeTargetESP.is("Gyroscope");

         return result;
      });
      this.mandalaSpeed = new SliderSetting(this, "Mandala speed", 2200.0F, 600.0F, 5000.0F, 100.0F)
         .setVisible(() -> {
            boolean result = this.typeTargetESP.is("Mandala");
            int v1x = -242496212;

            Boolean v4 = result;

            return v4;
         });
      this.mandalaSize = new SliderSetting(this, "Mandala size", 1.1F, 0.5F, 2.2F, 0.05F).setVisible(() -> {
         Boolean result = this.typeTargetESP.is("Mandala");

         return result;
      });
      this.mandalaHeight = new SliderSetting(this, "Beam height", 1.0F, 0.2F, 2.0F, 0.1F).setVisible(() -> {
         boolean result = this.typeTargetESP.is("Mandala");
         int v1x = 1815858176;
         int temp1 = v1x * (v1x + 1) % 2;

         if (temp1 != 0) {
            }

         return result;
      });
      this.mandalaBeams = new BooleanSetting(this, "Laser beams", true).setVisible(() -> {
         boolean result = this.typeTargetESP.is("Mandala");

         return result;
      });
      this.lightningColor = new Tf(this, "Bolt color", -3416833).setVisible(() -> {

         return this.typeTargetESP.is("Lightning");
      });
      this.lightningWidth = new SliderSetting(this, "Bolt width", 1.6F, 0.5F, 5.0F, 0.1F).setVisible(() -> {

         return this.typeTargetESP.is("Lightning");
      });
      this.lightningBranches = new SliderSetting(this, "Bolt branches", 3.0F, 0.0F, 4.0F, 1.0F)
         .setVisible(() -> this.typeTargetESP.is("Lightning"));
      this.others = new MultiSetting(
         this,
         "Extra checks",
         new BooleanSetting("Smart crits", false),
         new BooleanSetting("Hit through blocks", false)
      );
      this.noattackto = new MultiSetting(
         this,
         "Do not hit if",
         new BooleanSetting("While eating", false),
         new BooleanSetting("Container is open", false)
      );
      this.tick = 0.0F;
      this.justAttacked = false;
      this.attackFlickAt = 0L;
      this.f252 = 0;
      this.f253 = ThreadLocalRandom.current().nextInt(14, 19);
      this.pitchFlickActive = false;
      this.pitchFlickEndTime = 0L;
      this.timeSped1 = new StopWatch();
      this.timeSped2 = new StopWatch();
      this.f260 = System.currentTimeMillis();
      this.f263 = 0.6F;
      this.f266 = new ArrayList<>();
      this.f267 = new Random();
   }

   @EventTarget
   private void onResetOnWorld(EventSync event) {
      if (EventItemUse.player != null && EventItemUse.gameRenderer.getCamera() != null && EventItemUse.world != null) {
         lastPitch = EventItemUse.gameRenderer.getCamera().getPitch();
         lastYaw = EventItemUse.gameRenderer.getCamera().getYaw();
      }

      target = null;
      this.targetPoint = null;
      this.currentPoint = null;
      this.f252 = 0;

      this.pitchFlickActive = false;
      this.resetCubeState();
      mt.clear();
      Wg[] v2 = Wg.values();
      int v3 = v2.length;
      int v4 = 0;

      while (v4 < v3) {
         Wg v5 = v2[v4];
         v5.getRotation().reset();
         v4++;
      }
   }

   public void renderTargetCubeFragments(EventTrace event, Immediate immediate) {
      if (!this.f266.isEmpty()) {
         Vec3d v3 = EventItemUse.gameRenderer.getCamera().getCameraPos();
         int v4 = this.m281();
         VertexConsumer v5 = immediate.getBuffer(CUBE_LAYER());
         this.f268 = event.getMatrixStack().peek().getPositionMatrix();
         float v6 = event.getTickDelta();

         for (AttackAura.Gg v8 : this.f266) {
            float v9 = 1.0F - (float)v8.f250 / (float)Math.max(1, v8.f249);
            float v10 = v9 > 0.3F ? 1.0F : Math.max(0.0F, v9 / 0.3F);
            if (!(v10 <= 0.0F)) {
               Vec3d v11 = new Vec3d(
                  MathHelper.lerp((double)v6, v8.f241.x, v8.f242.x),
                  MathHelper.lerp((double)v6, v8.f241.y, v8.f242.y),
                  MathHelper.lerp((double)v6, v8.f241.z, v8.f242.z)
               );
               Vector3f result = new Vector3f(v8.f243);
               Vector3f v12 = result.lerp(v8.f244, v6);
               double v13 = v11.x - v3.x;
               double v15 = v11.y - v3.y;
               double v17 = v11.z - v3.z;
               float v19 = this.m280(v3, v11.x, v11.y, v11.z) * this.cubeThickness.getValue() * 0.5F;
               int v20 = this.m282(this.m283(v4, 255), v10);
               this.m279(
                  v5,
                  (float)(v13 - (double)v12.x),
                  (float)(v15 - (double)v12.y),
                  (float)(v17 - (double)v12.z),
                  (float)(v13 + (double)v12.x),
                  (float)(v15 + (double)v12.y),
                  (float)(v17 + (double)v12.z),
                  v19,
                  v20
               );
            }
         }

         immediate.draw(CUBE_LAYER());
      }
   }

   @EventTarget
   public void onDisplay(EventInteract e) {
   }

   private void m269(
      EventTrace event,
      Quaternionf rotation,
      double relativeX,
      double relativeY,
      double relativeZ,
      float half,
      float coreHalf,
      int baseColor,
      float appear,
      Immediate immediate
   ) {
      RenderLayer v14 = Particles.ROMB_ESP
         .apply(Identifier.of("client", "textures/visuals/particles_2.png"));
      VertexConsumer v15 = immediate.getBuffer(v14);
      MatrixStack v16 = event.getMatrixStack();
      Quaternionf v17 = EventItemUse.gameRenderer.getCamera().getRotation();
      int v18 = this.m282(this.m283(baseColor, 55), 0.45F * appear);
      float v19 = coreHalf * 5.0F;

      for (float[] v23 : this.m268(half)) {
         for (int v24 = 0; v24 <= 2; v24++) {
            float v25 = (float)v24 * 0.5F;
            float v26 = v23[0] + (v23[3] - v23[0]) * v25;
            float v27 = v23[1] + (v23[4] - v23[1]) * v25;
            float result = v23[2];
            float temp1 = v23[5];
            float temp2 = v23[2];

            float v28 = result + (temp1 - temp2) * v25;
            Vector3f v29 = rotation.transform(new Vector3f(v26, v27, v28));
            this.m270(v15, v16, v17, relativeX + (double)v29.x, relativeY + (double)v29.y, relativeZ + (double)v29.z, v19, v18);
         }
      }

      for (byte v32 = -1; v32 <= 1; v32 += 2) {
         for (byte v33 = -1; v33 <= 1; v33 += 2) {
            for (byte v34 = -1; v34 <= 1; v34 += 2) {
               Vector3f v35 = rotation.transform(new Vector3f((float)v32 * half, (float)v33 * half, (float)v34 * half));
               this.m270(v15, v16, v17, relativeX + (double)v35.x, relativeY + (double)v35.y, relativeZ + (double)v35.z, v19 * 1.2F, v18);
            }
         }
      }

      immediate.draw(v14);
   }

   private int m284(int first, int second, float factor) {
      float v4 = MathHelper.clamp(factor, 0.0F, 1.0F);
      int v5 = first >> 16 & 255;

      int v6 = first >> 8 & 255;

      int v7 = first & 255;
      int v8 = first >> 24 & 255;
      int v9 = second >> 16 & 255;
      int v10 = second >> 8 & 255;
      int v11 = second & 255;
      int v12 = second >> 24 & 255;
      int v13 = (int)((float)v5 + (float)(v9 - v5) * v4);
      int v14 = (int)((float)v6 + (float)(v10 - v6) * v4);
      int result = (int)((float)v7 + (float)(v11 - v7) * v4);

      int v15 = result;
      int v16 = (int)((float)v8 + (float)(v12 - v8) * v4);
      return v16 << 24 | v13 << 16 | v14 << 8 | v15;
   }

   public void renderTargetCube(EventTrace event, LivingEntity renderTarget, float alphaProgress, Immediate immediate) {
      Vec3d v5 = EventItemUse.gameRenderer.getCamera().getCameraPos();
      Vec3d v6 = renderTarget.getLerpedPos(event.getTickDelta());
      float v7 = renderTarget.getHeight();
      float v8 = renderTarget.getWidth();

      if (renderTarget.isAlive()) {
         if (this.f261 != renderTarget) {
            this.f259 = renderTarget.hurtTime;
         }

         this.f261 = renderTarget;
         this.f265 = false;
      }

      float v9 = (float)ap.SINE_IN_OUT.ease((double)MathHelper.clamp(alphaProgress, 0.0F, 1.0F));
      if (!(v9 <= 0.001F)) {
         float v10 = (v8 * 0.5F + 0.08F) * this.cubeSize.getValue() * (0.55F + 0.45F * v9);
         Vec3d v11 = v6.add(0.0, (double)v7 * 0.5, 0.0);
         this.f262 = v11;
         this.f263 = v10;
         this.f264 = v6.y;
         long v12 = System.currentTimeMillis();
         float v14 = MathHelper.clamp((float)(v12 - this.f260) / 1000.0F, 0.0F, 0.1F);
         this.f260 = v12;
         float v15 = 1.0F - (float)Math.exp((double)(-(6.0F + this.cubeRotateSpeed.getValue() * 3.0F) * v14));
         this.f254 = this.f254 + (this.f256 - this.f254) * v15;
         this.f255 = this.f255 + (this.f257 - this.f255) * v15;
         if (Math.abs(this.f256 - this.f254) < 0.05F) {
            this.f254 = this.f256;
         }

         if (Math.abs(this.f257 - this.f255) < 0.05F) {
            this.f255 = this.f257;
         }

         this.f258 = Math.max(0.0F, this.f258 - v14 * 2.2F);
         int v16 = this.m281();
         int v17 = v16;

         if (this.cubeColorOnHit.getValue() && this.f258 > 0.0F) {
            v17 = this.m284(v16, Up.getColor(255, 25, 25, 255), this.f258);
         }

         int v39 = this.m282(this.m283(v17, 190), v9);

         v17 = v39;
         Quaternionf v18 = new Quaternionf().rotateY((float)Math.toRadians((double)this.f254)).rotateX((float)Math.toRadians((double)this.f255));
         float v19 = this.m280(v5, v11.x, v11.y, v11.z) * this.cubeThickness.getValue() * 0.5F;
         VertexConsumer v20 = immediate.getBuffer(CUBE_LAYER());
         double v21 = v11.x - v5.x;
         double v23 = v11.y - v5.y;
         double v25 = v11.z - v5.z;
         this.f268 = event.getMatrixStack().peek().getPositionMatrix();

         for (float[] v30 : this.m268(v10)) {
            this.m273(v20, v18, v21, v23, v25, v30, v19, v17);
         }

         for (byte v35 = -1; v35 <= 1; v35 += 2) {
            for (byte v36 = -1; v36 <= 1; v36 += 2) {
               for (byte v37 = -1; v37 <= 1; v37 += 2) {
                  this.m272(v20, v18, v21, v23, v25, (float)v35 * v10, (float)v36 * v10, (float)v37 * v10, v19, v17);
               }
            }
         }

         immediate.draw(CUBE_LAYER());
         if (this.cubeGlow.getValue()) {
            this.m269(event, v18, v21, v23, v25, v10, v19, v16, v9, immediate);
         }
      }
   }

   @EventTarget
   public void onDisplay(EventReceivePacket e) {
      if (EventItemUse.player != null && EventItemUse.world != null && target != null) {
         if (!this.typeRotation.is("Snap") || !this.typeSnap.is("Fov") || !this.fovRender.getValue() || EventItemUse.player == null || EventItemUse.world == null) {
            return;
         }

         float v2 = 2.0F;
         float v3 = (float)EventItemUse.getWindow().getScaleFactor();

         float v4 = v2 / v3;
         int v5 = (int)((float)EventItemUse.getWindow().getScaledWidth() / v4);
         int v6 = (int)((float)EventItemUse.getWindow().getScaledHeight() / v4);
         float v7 = (float)v5;
         float v8 = (float)v6;
         float v9 = v7 / 2.0F;
         float v10 = v8 / 2.0F;
         float v11 = vs.zs.lastProjMat.m00();
         int v12 = target.hurtTime;
         float v13 = (float)Math.sin((double)v12 * (Math.PI / 10));
         int v14 = Up.getColor(255, 100, 100, 255);
         float v15 = (float)(Math.tan(Math.toRadians((double)(this.fov.getValue() - 15.0F))) * (double)(v7 / 2.0F) * (double)v11);
         float v16 = v15 * 2.0F;
         float v17 = v9 - v15;

         float v18 = v10 - v15;
         boolean v19 = target != null;
         int v21 = Up.overCol(Up.multAlpha(Up.getColor(255), 255.0F), v14, v13);
         vs.ys.outline(v17, v18, v16, v16, 1.0F, Up.replAlpha(v21, 0.1F), v15);
      }
   }

   @Override
   public void previewStop() {

      this.previewTarget = null;
      mt.clear();
   }

   private void m270(VertexConsumer consumer, MatrixStack matrices, Quaternionf cameraRotation, double x, double y, double z, float size, int color) {
      if ((color >> 24 & 255) > 0) {
         matrices.push();
         matrices.translate(x, y, z);
         matrices.multiply(cameraRotation);
         Matrix4f v12 = matrices.peek().getPositionMatrix();
         this.m271(consumer, v12, -size, -size, 0.0F, 0.0F, 1.0F, color);
         float temp4 = -size;

         this.m271(consumer, v12, size, temp4, 0.0F, 1.0F, 1.0F, color);
         this.m271(consumer, v12, size, size, 0.0F, 1.0F, 0.0F, color);
         this.m271(consumer, v12, -size, size, 0.0F, 0.0F, 0.0F, color);
         matrices.pop();
      }
   }

   public double getTargetFov(LivingEntity entity) {
      Vec3d v2 = entity.getEntityPos().add(0.0, (double)entity.getHeight() * 0.5, 0.0);
      Vec3d v3 = v2.subtract(EventItemUse.player.getEyePos());
      float v4 = (float)Math.toDegrees(Math.atan2(-v3.x, v3.z));
      double result = -Math.toDegrees(Math.atan2(v3.y, Math.hypot(v3.x, v3.z)));

      float v5 = (float)MathHelper.clamp(result, -90.0, 90.0);
      float v6 = MathHelper.wrapDegrees(v4 - Rotation.cameraYaw());
      float v12 = Rotation.cameraPitch();

      float v7 = v5 - v12;

      return Math.hypot((double)v6, (double)v7);
   }

   @Override
   public void previewStart(Kf c) {
      this.previewTarget = c.dummy();
      if (this.typeTargetESP.is("Lightning") && this.previewTarget != null) {
         Vec3d result = this.previewTarget.getEntityPos();

         Vec3d v2 = result.add(0.0, (double)this.previewTarget.getHeight() * 0.5, 0.0);
         mt.strikeAt(v2);
      }
   }

   @EventTarget
   public void onEvent(EventTick e) {
      LivingEntity v2 = target;
      if (target == null || !this.m267(target)) {
         this.m265();
      }

      if (stoptick != 0) {
         stoptick--;
      }

      if (!this.m264() && target != null) {
         this.attackEntity();
      }
   }

   public void resetCubeState() {
      this.f254 = 0.0F;

      this.f255 = 0.0F;
      this.f256 = 0.0F;
      this.f257 = 0.0F;
      this.f258 = 0.0F;
      this.f259 = 0;
      this.f260 = System.currentTimeMillis();
      this.f261 = null;
      this.f262 = null;
      this.f263 = 0.6F;
      this.f264 = 0.0;
      this.f265 = false;

      this.f266.clear();
      this.f268 = null;
   }

   private void m273(
      VertexConsumer consumer, Quaternionf rotation, double relativeX, double relativeY, double relativeZ, float[] arm, float thickness, int color
   ) {
      if ((color >> 24 & 255) > 0) {
         Vector3f v12 = new Vector3f(arm[0], arm[1], arm[2]);
         Vector3f v13 = new Vector3f(arm[3], arm[4], arm[5]);
         Vector3f v14 = new Vector3f(v13).sub(v12);
         Vector3f v15;
         Vector3f v16;
         if (Math.abs(v14.x) > 1.0E-5F) {
            v15 = new Vector3f(0.0F, thickness, 0.0F);
            v16 = new Vector3f(0.0F, 0.0F, thickness);
         } else if (Math.abs(v14.y) > 1.0E-5F) {
            v15 = new Vector3f(thickness, 0.0F, 0.0F);
            v16 = new Vector3f(0.0F, 0.0F, thickness);
         } else {
            v15 = new Vector3f(thickness, 0.0F, 0.0F);
            v16 = new Vector3f(0.0F, thickness, 0.0F);
         }

         Vector3f v17 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v12).sub(v15).sub(v16));
         Vector3f v18 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v12).add(v15).sub(v16));
         Vector3f temp5 = new Vector3f(v12);
         Vector3f v19 = this.m274(rotation, relativeX, relativeY, relativeZ, temp5.add(v15).add(v16));
         Vector3f v20 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v12).sub(v15).add(v16));
         Vector3f v21 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v13).sub(v15).sub(v16));
         Vector3f v22 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v13).add(v15).sub(v16));
         Vector3f v23 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v13).add(v15).add(v16));
         Vector3f v24 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(v13).sub(v15).add(v16));
         this.m275(consumer, v17, v18, v19, v20, v21, v22, v23, v24, color);
      }
   }

   @Override
   public Lf previewSettings() {
      return this.f251;
   }

   private float[][] m268(float half) {
      float v2 = half * 0.46F;
      float v3 = half - v2;
      float[][] v4 = new float[24][];
      int v5 = 0;

      for (byte v6 = -1; v6 <= 1; v6 += 2) {
         for (byte v7 = -1; v7 <= 1; v7 += 2) {
            for (byte v8 = -1; v8 <= 1; v8 += 2) {
               float v9 = (float)v6 * half;
               float v10 = (float)v7 * half;
               float v11 = (float)v8 * half;
               int temp1 = v5++;
               float[] temp2 = new float[6];
               temp2[0] = v9;
               temp2[1] = v10;
               temp2[2] = v11;
               temp2[3] = (float)v6 * v3;
               temp2[4] = v10;
               temp2[5] = v11;
               v4[temp1] = temp2;
               temp1 = v5++;
               temp2 = new float[6];
               temp2[0] = v9;
               temp2[1] = v10;
               temp2[2] = v11;
               temp2[3] = v9;
               temp2[4] = (float)v7 * v3;
               temp2[5] = v11;
               v4[temp1] = temp2;
               temp1 = v5++;
               temp2 = new float[6];
               temp2[0] = v9;
               temp2[1] = v10;
               temp2[2] = v11;

               temp2[3] = v9;
               temp2[4] = v10;
               temp2[5] = (float)v8 * v3;
               v4[temp1] = temp2;
            }
         }
      }

      return v4;
   }

   private void m278() {
      Iterator v1 = this.f266.iterator();

      while (v1.hasNext()) {
         AttackAura.Gg v2 = (AttackAura.Gg)v1.next();
         v2.f241 = v2.f242;
         v2.f243 = new Vector3f(v2.f244);
         v2.f242 = v2.f242.add(v2.f245);
         v2.f245 = new Vec3d(v2.f245.x * 0.98, v2.f245.y - 0.028, v2.f245.z * 0.98);
         if (v2.f242.y <= v2.f248) {

            if (v2.f245.y < 0.0) {
               v2.f242 = new Vec3d(v2.f242.x, v2.f248, v2.f242.z);
               v2.f245 = new Vec3d(v2.f245.x * 0.55, -v2.f245.y * 0.38, v2.f245.z * 0.55);

               v2.f247 *= 0.6F;
            }
         }

         Quaternionf v3 = new Quaternionf().fromAxisAngleRad(v2.f246.x, v2.f246.y, v2.f246.z, v2.f247);
         v2.f244 = v3.transform(new Vector3f(v2.f244));
         v2.f250++;
         if (v2.f250 >= v2.f249) {
            v1.remove();
         }
      }
   }

   @Override
   public boolean previewNeedsDummy() {
      return true;
   }

   private float m266() {
      Float result = this.attackRange.getValue();

      return result + this.preRange.getValue();
   }

   private float m280(Vec3d cameraPos, double worldX, double worldY, double worldZ) {
      double v8 = worldX - cameraPos.x;
      double v10 = worldY - cameraPos.y;
      double v12 = worldZ - cameraPos.z;
      double v14 = Math.sqrt(v8 * v8 + v10 * v10 + v12 * v12);

      return (float)Math.max(0.1, v14 * 0.007);
   }

   private boolean m264() {
      boolean v5;
      label42: {
         if (EventItemUse.player.isUsingItem()) {
            MultiSetting result = this.noattackto;
            String temp1 = "While eating";
            if (result.getValue(temp1)) {
               v5 = true;
               break label42;
            }
         }

         v5 = false;
      }

      boolean v1 = v5;
      boolean v2 = this.noattackto.getValue("Container is open")
         && EventItemUse.currentScreen != null
         && !(EventItemUse.currentScreen instanceof ClickGuiScreen);
      return v1 || v2;
   }

   private void m272(
      VertexConsumer consumer,
      Quaternionf rotation,
      double relativeX,
      double relativeY,
      double relativeZ,
      float centerX,
      float centerY,
      float centerZ,
      float thickness,
      int color
   ) {
      if ((color >> 24 & 255) > 0) {

         Vector3f v14 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX - thickness, centerY - thickness, centerZ - thickness));
         Vector3f v15 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX + thickness, centerY - thickness, centerZ - thickness));
         Vector3f v16 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX + thickness, centerY + thickness, centerZ - thickness));
         Vector3f v17 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX - thickness, centerY + thickness, centerZ - thickness));
         Vector3f v18 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX - thickness, centerY - thickness, centerZ + thickness));
         Vector3f v19 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX + thickness, centerY - thickness, centerZ + thickness));
         Vector3f v20 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX + thickness, centerY + thickness, centerZ + thickness));
         Vector3f v21 = this.m274(rotation, relativeX, relativeY, relativeZ, new Vector3f(centerX - thickness, centerY + thickness, centerZ + thickness));
         this.m276(consumer, this.f268, v14, v15, v16, v17, color);
         this.m276(consumer, this.f268, v18, v21, v20, v19, color);
         this.m276(consumer, this.f268, v14, v18, v19, v15, color);
         this.m276(consumer, this.f268, v17, v16, v20, v21, color);
         this.m276(consumer, this.f268, v14, v17, v21, v18, color);

         this.m276(consumer, this.f268, v15, v19, v20, v16, color);
      }
   }

   private boolean m267(LivingEntity entity) {
      if (entity instanceof ClientPlayerEntity) {
         return false;
      } else if (EventItemUse.player.distanceTo(entity) > this.m266()) {
         return false;
      } else if (!this.others.getValue("Hit through blocks") && !EventItemUse.player.canSee(entity)) {
         return false;
      } else {
         if (entity instanceof PlayerEntity v2) {
            if (AntiBot.getInstance().isBot(v2)) {
               return false;
            }

            if (Client.get().friendManager().isFriend(v2.getName().getString())) {

               if (!this.targets.getValue("Friends")) {
                  return false;
               }
            }
         }

         if (entity instanceof PlayerEntity && !this.targets.getValue("Players")) {
            return false;
         } else if (entity instanceof PlayerEntity
            && entity.getArmorVisibility() <= 0.0F
            && !this.targets.getValue("Unarmored players")) {
            return false;
         } else if (entity instanceof PlayerEntity && ((PlayerEntity)entity).isCreative()) {
            return false;
         } else {
            return (
                     entity instanceof Monster
                        || entity instanceof SlimeEntity
                        || entity instanceof VillagerEntity
                        || entity instanceof AnimalEntity
                        || entity instanceof FishEntity
                        || entity instanceof SchoolingFishEntity
                        || entity instanceof CodEntity
                        || entity instanceof SalmonEntity
                        || entity instanceof TropicalFishEntity
                        || entity instanceof PufferfishEntity
                        || entity instanceof SquidEntity
                        || entity instanceof GlowSquidEntity
                        || entity instanceof DolphinEntity
                        || entity instanceof TurtleEntity
                        || entity instanceof AxolotlEntity
                  )
                  && !this.targets.getValue("Mobs")
               ? false
               : !entity.isInvulnerable() && entity.isAlive() && !(entity instanceof ArmorStandEntity);
         }
      }
   }

   private int m279(int alpha, int color) {

      int temp2 = 255;

      return MathHelper.clamp(alpha, 0, temp2) << 24 | color & 16777215;
   }

   @EventTarget
   public void onCubeTick(EventRenderModel event) {
      if (this.typeTargetESP.is("Cube")) {
         this.m278();
         LivingEntity v2 = this.f261;
         if (v2 != null) {
            boolean v3 = v2.isRemoved() || v2.getHealth() <= 0.0F || v2.isDead();
            if (v3) {
               if (!this.f265 && this.f262 != null) {
                  this.m277();
               }

               this.f265 = true;
               this.f261 = null;
               this.f259 = 0;
            } else {
               int v4 = v2.hurtTime;
               if (v4 > this.f259) {
                  int v5 = 1 + this.f267.nextInt(3);
                  int v6 = this.f267.nextInt(2);
                  float v7 = this.f267.nextBoolean() ? 1.0F : -1.0F;

                  float v8 = this.f267.nextBoolean() ? 1.0F : -1.0F;

                  this.f256 += v7 * 90.0F * (float)v5;
                  this.f257 += v8 * 90.0F * (float)v6;
                  this.f258 = 1.0F;
               }

               this.f259 = v4;
            }
         }
      }
   }

   @EventTarget
   public void onRotate(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (target == null) {
            if (this.typeRotation.is("DonutSMP") || this.typeRotation.is("SpookyDuel")) {
               for (Wg v14 : Wg.values()) {
                  if (this.typeRotation.is(v14.getName())) {
                     v14.getRotation().onRotation(this, null, null, false);
                     break;
                  }
               }
            }
         } else {
            float[] v2 = this.getRanges();
            v2 = new float[]{v2[0], v2[1], v2[0] + v2[1]};
            boolean v3 = Pp.shouldAttack(target, false, true, true, -945235212172201806L + 945235212172201456L, v2);
            Wg[] v4 = Wg.values();
            int v5 = v4.length;

            for (int v6 = 0; v6 < v5; v6++) {

               Wg v7 = v4[v6];
               if (this.typeRotation.is(v7.getName())) {
                  v7.getRotation().onRotation(this, target, v2, v3);
                  break;
               }
            }
         }
      }
   }

   private void m265() {
      if (FakePlayer.fakePlayer != null && FakePlayer.fakePlayer.isAlive() && EventItemUse.player.distanceTo(FakePlayer.fakePlayer) <= this.m266()) {
         target = FakePlayer.fakePlayer;
      } else {
         LivingEntity v1 = null;
         double v2 = Double.MAX_VALUE;
         Vec3d v4 = EventItemUse.player.getEyePos();
         Vec3d v5 = EventItemUse.player.getRotationVec(1.0F).normalize();

         for (Entity v7 : EventItemUse.world.getEntities()) {
            if (v7 instanceof LivingEntity) {
               LivingEntity v8 = (LivingEntity)v7;
               if (this.m267(v8)) {
                  Vec3d v9 = v8.getEntityPos().add(0.0, (double)v8.getHeight() * 0.5, 0.0);
                  Vec3d v10 = v9.subtract(v4).normalize();
                  double v11 = Math.acos(MathHelper.clamp(v5.dotProduct(v10), -1.0, 1.0));
                  if (v11 < v2) {
                     v2 = v11;
                     v1 = v8;
                  }
               }
            }
         }

         target = v1;
      }
   }

   private int m282(int color, float multiplier) {
      int v3 = MathHelper.clamp((int)((float)(color >> 24 & 255) * multiplier), 0, 255);

      return v3 << 24 | color & 16777215;
   }

// TODO-MISSING: original helpers m281/m283 had no declarations in src; restored as
// minimal color utils consistent with sibling m282/m284 (base cube color = client color).
   private int m281() {
      return Up.client();
   }

   private int m283(int color, int alpha) {
      return alpha << 24 | color & 16777215;
   }

   @EventTarget
   private void setCorrection(EventPlayerLook eventMoveInput) {
      if (target != null
         && EventItemUse.player != null
         && EventItemUse.world != null
         && Pp.resetSprintTick(target, this.getRanges())
         && target != null
         && !Jp.hasMovementRestrictions()
         && this.typeSprint.is("Legit")) {
         eventMoveInput.setForward(0.0F);
         eventMoveInput.setStrafe(0.0F);
      }

      if (target != null && EventItemUse.player != null && EventItemUse.world != null && this.typeMove.is("Free")) {
         Kr.fixMovement(eventMoveInput, EventItemUse.player.getYaw(), EventItemUse.gameRenderer.getCamera().getYaw());
      }

      if (target != null
         && EventItemUse.player != null
         && EventItemUse.world != null
         && this.typeMove.is("Focused")
         && ItemUtil.isFunTime()
         && !EventItemUse.player.isSubmergedInWater()) {
         if (ItemUtil.isCopyTime()) {
            Vec3d v2 = Kp.getVector2(target);
            float v3 = (float)Math.toDegrees(Math.atan2(-v2.x, v2.z));
            Kr.fixMovement(eventMoveInput, EventItemUse.player.getYaw(), v3);
         } else {
            Vec3d v7 = target.getEntityPos().subtract(EventItemUse.player.getEyePos()).normalize();
            float v10 = (float)Math.toDegrees(Math.atan2(-v7.x, v7.z));
            Kr.fixMovement(eventMoveInput, EventItemUse.player.getYaw(), v10);
         }
      }

      if (target != null && EventItemUse.player != null && EventItemUse.world != null) {

         if (this.typeMove.is("Focused") && !ItemUtil.isFunTime()) {
            if (ItemUtil.isCopyTime()) {
               Vec3d v8 = Kp.getVector2(target);
               float v11 = (float)Math.toDegrees(Math.atan2(-v8.x, v8.z));
               Kr.fixMovement(eventMoveInput, EventItemUse.player.getYaw(), v11);
            } else {
               Vec3d v9 = target.getEntityPos().subtract(EventItemUse.player.getEyePos()).normalize();

               float v12 = (float)Math.toDegrees(Math.atan2(-v9.x, v9.z));
               Kr.fixMovement(eventMoveInput, EventItemUse.player.getYaw(), v12);
               
            }
         }
      }
   }

   private Vector3f m274(Quaternionf rotation, double relativeX, double relativeY, double relativeZ, Vector3f local) {

      rotation.transform(local);
      local.add((float)relativeX, (float)relativeY, (float)relativeZ);
      return local;
   }

   public void attackEntity() {
      double result = Kp.getStrictDistance(target);

      if (!(result >= (double) Math.min(this.attackRange.getValue().floatValue(), 3.0F))) {
         float[] v1 = this.getRanges();
         v1 = new float[]{v1[0], v1[1], v1[0] + v1[1]};
         if (target != null) {
            Pp.antiMissesHittingUpdate(target, false, true, false);

            boolean v2 = Pp.shouldAttack(target, !this.typeRotation.is("HvH"), true, true, 0L, v1);
            if (v2) {
               Runnable[] v3 = Pp.hitShieldBreakTaskForUse(target, true);
               Runnable[] v4 = Pp.resetShieldSilentTaskForUse(true);
               Runnable[] v5 = Pp.skipSilentSprintingTaskForUse(this.typeSprint.is("Packet") || this.typeSprint.is("Silent"));
               Runnable v6 = () -> {

                  v5[0].run();
                  v4[0].run();
                  v3[0].run();
               };
               Runnable v7 = () -> {
                  v3[1].run();
                  v4[1].run();

                  v5[1].run();
               };
               Pp.useEntity(target, v6, v7, Hand.MAIN_HAND, false);
               if (mt.DEBUG) {
                  PrintStream v18 = System.out;
                  String v12 = this.typeTargetESP.getValue();
                  v18.println("[TargetLightning] hit, mode=" + v12);
               }

               if (this.typeTargetESP.is("Lightning") && target != null) {
                  try {
                     Vec3d v8 = target.getEntityPos().add(0.0, (double)target.getHeight() * 0.5, 0.0);
                     mt.strikeAt(v8);
                  } catch (Throwable v15) {
                  }
               }

               for (Wg v11 : Wg.values()) {
                  if (this.typeRotation.is(v11.getName())) {
                     v11.getRotation().onAttack();
                     break;
                  }
               }

               this.justAttacked = true;
               this.attackFlickAt = System.currentTimeMillis() + 5975466280302265377L + -5975466280302265127L;
               this.count = (this.count + 1) % 2;
               this.f252++;
               if (this.f252 >= this.f253) {
                  this.f252 = 0;
                  this.f253 = ThreadLocalRandom.current().nextInt(15, 19);
                  this.pitchFlickActive = true;
                  this.pitchFlickEndTime = System.currentTimeMillis()
                     + (long)ThreadLocalRandom.current().nextInt(50, 70);
               }
            }
         }
      }
   }

   private void m276(VertexConsumer consumer, Matrix4f matrix, Vector3f first, Vector3f second, Vector3f third, Vector3f fourth, int color) {
      consumer.vertex(matrix, first.x, first.y, first.z).color(color);

      consumer.vertex(matrix, second.x, second.y, second.z).color(color);
      consumer.vertex(matrix, third.x, third.y, third.z).color(color);

      consumer.vertex(matrix, fourth.x, fourth.y, fourth.z).color(color);
   }

   public static AttackAura get() {
      Module result = Uq.get(AttackAura.class);
      return (AttackAura)result;
   }

   @Override
   public void previewTick(Kf c) {
      this.previewTarget = c.dummy();
      if (this.typeTargetESP.is("Lightning") && this.previewTarget != null) {
         boolean result = mt.hasActive();

         if (!result) {
            Vec3d v5 = this.previewTarget.getEntityPos();
            double temp2 = (double)this.previewTarget.getHeight() * 0.5;

            Vec3d v2 = v5.add(0.0, temp2, 0.0);
            mt.strikeAt(v2);
         }
      }
   }

   private void m271(VertexConsumer consumer, Matrix4f matrix, float x, float y, float z, float u, float v, int color) {

      consumer.vertex(matrix, x, y, z)
         .color(color)
         .texture(u, v)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(0.0F, 0.0F, 1.0F);
   }

   public float[] getRanges() {
      float[] result = new float[]{this.attackRange.getValue(), 0.0F};

      result[1] = this.preRange.getValue();
      return result;
   }

   @Environment(EnvType.CLIENT)
   private static class Gg {
      private Vec3d f241;
      private Vector3f f243;
      private int f250;
      private Vec3d f242;
      private Vec3d f245;
      private float f247;
      private final Vector3f f246;
      private final double f248;
      private final int f249;
      private Vector3f f244;

      private Gg(Vec3d center, Vector3f offset, Vec3d velocity, Vector3f axis, float angularSpeed, double groundY, int maxAge) {
         this.f241 = center;
         this.f242 = center;
         this.f243 = new Vector3f(offset);
         this.f244 = offset;
         this.f245 = velocity;
         this.f246 = axis;
         this.f247 = angularSpeed;
         this.f248 = groundY;
         this.f249 = maxAge;
      }

      
   }
}
