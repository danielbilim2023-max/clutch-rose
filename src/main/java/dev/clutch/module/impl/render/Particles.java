package dev.clutch.module.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap.Type;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import dev.clutch.utils.helper.Wu;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.gl.Jf;
import dev.clutch.utils.render.gl.Kf;
import dev.clutch.utils.render.gl.Lf;
import dev.clutch.utils.PacketUtil;
import dev.clutch.event.impl.EventMove;
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Particles",
   desc = "Custom particles around the player",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class Particles extends Module implements Jf {
   private final BufferAllocator boxAllocator;
   public Sf previewButton = Lf.button(this);
   private Entity totemTargetEntity;
   public static final Function<Identifier, RenderLayer> ROMB_ESP = Util.memoize(texture -> {
      Builder result = RenderSetup.builder(Particles.TEXTURED_QUADS_PIPELINE());

      result = result.texture("Sampler0", texture).translucent();

// NOTE: original size var v6 was undefined in src; 16384 mirrors sibling pipelines
      return RenderLayer.of("wtex", result.expectedBufferSize(16384).build());
   });
   private int totemParticlesLeftToSpawn;
   private static final Vector3f REUSABLE_NORMAL = new Vector3f(0.0F, 0.0F, 1.0F);
   private final SliderSetting size;
   public SliderSetting onworldsSizs;
   private long lastUpdateTime;
   public BooleanSetting rotations;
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
   public BooleanSetting glows;
   public final List<Particles.Particle> totemParticles;
   public final List<Particles.Particle> targetParticles;
   private int totalTotemParticlesToSpawn;
   private final ModeSetting particleMode;
   public SliderSetting onTtSizs;
   private final Lf previewSettings;
   public SliderSetting onPerkSizs;
   public BooleanSetting perka;
   public BooleanSetting move;
   private final SliderSetting glowsiz;
   private long totemSpawnStartTime;
   public BooleanSetting onAttack = new BooleanSetting(this, "On attack", true);
   public BooleanSetting totem;
   public final List<Particles.Particle> worldParticles;
   public SliderSetting onAtSizs = new SliderSetting(this, "Amount on attack", 20.0F, 5.0F, 50.0F, 1.0F).setVisible(() -> {

      return this.onAttack.getValue();
   });
   private static final Map<Particles.ParticleType, RenderLayer> RENDER_LAYER_CACHE = new ConcurrentHashMap<>();
   public final List<Particles.Particle> frameParticles;
   public BooleanSetting worlds;

   private void renderParticlesGlow(
      MatrixStack matrix, Immediate immediate, List<Particles.Particle> particles, long fadeInTime, long fadeOutTime, double deltaTime
   ) {
      if (!particles.isEmpty()) {
         matrix.push();

         for (Particles.Particle v11 : particles) {
            float v12 = v11.animation.get();
            int v13 = (int)(v12 * 255.0F * this.glowsiz.getValue());
            if (v13 > 0) {
               int v14 = Up.replAlpha(v11.color(), v13);
               Vec3d v15 = v11.position();
               this.renderParticle2(
                  matrix, immediate, v11, (float)v15.x, (float)v15.y, (float)v15.z, v11.size * v12, v14, v13
               );
            }
         }

         matrix.pop();
         
      }
   }

   @EventTarget
   public void onEvent(EventSync event) {
      this.clear();
   }

   public static void setupOrientationMatrix(MatrixStack matrix, float x, float y, float z) {
      setupOrientationMatrix(matrix, (double)x, (double)y, (double)z);
   }

   private void renderParticle(MatrixStack matrix, Immediate immediate, Particles.Particle particle, float x, float y, float z, float pos, int color, int alpha) {
      matrix.push();
      setupOrientationMatrix(matrix, x, y, z);
      matrix.multiply(EventItemUse.gameRenderer.getCamera().getRotation());
      Boolean result = this.rotations.getValue();

      if (result) {
         matrix.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(particle.rotate()));
      }

      Entry v10 = matrix.peek();
      Matrix4f v11 = v10.getPositionMatrix();
      Matrix3f v12 = v10.getNormalMatrix();
      VertexConsumer v13 = immediate.getBuffer(ROMB_ESP.apply(particle.type().texture()));

      this.drawTexturedQuad(v13, v11, v12, -pos, -pos, pos * 2.0F, pos * 2.0F, color, alpha);
      if (particle.type == Particles.ParticleType.BLOOM && this.glows.getValue()) {
         this.drawTexturedQuad(v13, v11, v12, -pos / 2.0F, -pos / 2.0F, pos, pos, color, alpha);
      }

      matrix.pop();
   }

   private void drawTexturedQuad(
      VertexConsumer buffer, Matrix4f matrix, Matrix3f normalMatrix, float x, float y, float width, float height, int color, int alpha
   ) {
      int v10 = color >> 16 & 255;
      int v11 = color >> 8 & 255;
      int v12 = color & 255;
      REUSABLE_NORMAL.set(0.0F, 0.0F, 1.0F);
      normalMatrix.transform(REUSABLE_NORMAL);
      REUSABLE_NORMAL.normalize();
      float v15 = x + width;
      float v16 = y + height;
      buffer.vertex(matrix, x, y, 0.0F)
         .color(v10, v11, v12, alpha)
         .texture(0.0F, 1.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(REUSABLE_NORMAL.x, REUSABLE_NORMAL.y, REUSABLE_NORMAL.z);
      buffer.vertex(matrix, v15, y, 0.0F)
         .color(v10, v11, v12, alpha)
         .texture(1.0F, 1.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(REUSABLE_NORMAL.x, REUSABLE_NORMAL.y, REUSABLE_NORMAL.z);
      VertexConsumer result = buffer.vertex(matrix, v15, v16, 0.0F);

      result.color(v10, v11, v12, alpha)
         .texture(1.0F, 0.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(REUSABLE_NORMAL.x, REUSABLE_NORMAL.y, REUSABLE_NORMAL.z);
      buffer.vertex(matrix, x, v16, 0.0F)
         .color(v10, v11, v12, alpha)
         .texture(0.0F, 0.0F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(REUSABLE_NORMAL.x, REUSABLE_NORMAL.y, REUSABLE_NORMAL.z);
   }

   public Particles() {
      this.totem = new BooleanSetting(this, "On totem", true);
      this.onTtSizs = new SliderSetting(this, "Amount on totem", 75.0F, 20.0F, 150.0F, 1.0F)
         .setVisible(() -> this.totem.getValue());
      this.perka = new BooleanSetting(this, "On throw", true);
      this.onPerkSizs = new SliderSetting(this, "Amount on throw", 3.0F, 1.0F, 8.0F, 1.0F).setVisible(() -> {

         return this.perka.getValue();
      });
      this.worlds = new BooleanSetting(this, "In world", true);
      this.onworldsSizs = new SliderSetting(this, "Amount in world", 10.0F, 2.0F, 60.0F, 1.0F).setVisible(() -> {

         return this.worlds.getValue();
      });
      this.move = new BooleanSetting(this, "On movement", true);
      String[] temp5 = new String[8];
      temp5[0] = "Client";
      temp5[1] = "Circle";
      temp5[2] = "Bloom";
      temp5[3] = "Star";
      temp5[4] = "Heart";
      temp5[5] = "Snow";
      temp5[6] = "Dollar";
      temp5[7] = "Pumpkin";
      this.particleMode = new ModeSetting(this, "Particle type", temp5);
      this.size = new SliderSetting(this, "Size", 0.5F, 0.0F, 1.0F, 0.1F);
      this.glows = new BooleanSetting(this, "Glow", true);
      this.glowsiz = new SliderSetting(this, "Glow strength", 0.5F, 0.0F, 1.0F, 0.1F).setVisible(() -> {

         return this.glows.getValue();
      });
      this.rotations = new BooleanSetting(this, "Rotation", true);
      this.previewSettings = Lf.of(this, 4.0F, 0.0F, 2.0F);
      this.targetParticles = new ArrayList<>();
      this.totemParticles = new ArrayList<>();
      this.frameParticles = new ArrayList<>();
      this.worldParticles = new ArrayList<>();
      this.totemSpawnStartTime = 0L;
      this.totemTargetEntity = null;
      this.totemParticlesLeftToSpawn = 0;
      this.totalTotemParticlesToSpawn = 0;
      this.lastUpdateTime = System.nanoTime();
      this.boxAllocator = new BufferAllocator(4096);
   }

   public void spawnParticleTotem(List<Particles.Particle> particles, Vec3d position, Vec3d velocity) {
      float v4 = 0.05F + this.size.getValue() * 0.2F;
      String v6 = this.particleMode.getValue();
      int v7 = 4;
      switch (v6.hashCode()) {
         case 2581923:
            if (v6.equals("Snow")) {
               v7 = 2;
            }
            break;
         case 2587250:
            if (v6.equals("Star")) {
               v7 = 1;
            }
            break;
         case 64280035:
            if (v6.equals("Bloom")) {
               v7 = 4;
            }
            break;
         case 69599270:
            if (v6.equals("Heart")) {
               v7 = 0;
            }
            break;
         case 1439567688:
            if (v6.equals("Pumpkin")) {
               v7 = 7;
            }
            break;
         case 2018617584:
            if (v6.equals("Circle")) {
               v7 = 3;
            }
            break;
         case 2021122027:
            if (v6.equals("Client")) {
               v7 = 5;
            }
            break;
         case 2052617436:
            if (v6.equals("Dollar")) {
               v7 = 6;
            }
      }
      Particles.ParticleType v5 = switch (v7) {
         case 0 -> Particles.ParticleType.HEART;
         case 1 -> Particles.ParticleType.STAR;
         case 2 -> Particles.ParticleType.SNOOW;
         case 3 -> Particles.ParticleType.CIRCLE;
         case 4 -> Particles.ParticleType.BLOOM;
         case 5 -> Particles.ParticleType.STAR_NEW;
         case 6 -> Particles.ParticleType.DOLLAR;
         case 7 -> Particles.ParticleType.PUMPKIN;
         default -> Particles.ParticleType.BLOOM;
      };
      int[] v9 = new int[]{
         Up.getColor(221, 218, 127),
         Up.getColor(127, 221, 144),
         Up.getColor(255, 215, 0),
         Up.getColor(50, 205, 50)
      };
      v7 = v9[PacketUtil.randomInt(0, v9.length - 1)];

      particles.add(
         new Particles.Particle(
            v5,
            position.add(0.0, (double)v4, 0.0),
            velocity,
            particles.size(),
            (int)PacketUtil.step(PacketUtil.randomValue(0.0F, 360.0F), 15.0F),
            v7,
            v4,
            1.1F,
            false,
            true
         )
      );
   }

   @EventTarget
   public void onEvent(EventMove e) {
      if (this.move.getValue() && this.hasPlayerMoved()) {
         this.spawnParticle(
            this.frameParticles,
            new Vec3d(
               EventItemUse.player.getX() + PacketUtil.randomValue(-0.1, 0.1),
               EventItemUse.player.getY() + (double)PacketUtil.randomValue(0.0F, EventItemUse.player.getHeight()),
               EventItemUse.player.getZ() + PacketUtil.randomValue(-0.1, 0.1)
            ),
            new Vec3d(PacketUtil.randomValue(-0.3, 0.3), PacketUtil.randomValue(-0.03, 0.3), PacketUtil.randomValue(-0.3, 0.3)),
            true
         );
      }

      if (this.worlds.getValue()) {
         if (EventItemUse.world == null || EventItemUse.player == null) {
            return;
         }

         for (int v3 = 0; (float)v3 < this.onworldsSizs.getValue(); v3++) {
// NOTE: original world-particle radius var v2 was undefined in src; 8 blocks
            Vec3d v4 = EventItemUse.player
               .getEntityPos()
               .add((double)PacketUtil.randomValue(-8.0F, 8.0F), 0.0, (double)PacketUtil.randomValue(-8.0F, 8.0F));
            BlockPos v5 = EventItemUse.world.getTopPosition(Type.MOTION_BLOCKING, BlockPos.ofFloored(v4));
            float result = (float)v5.getX();

            double v6 = (double)(result + PacketUtil.randomValue(-3.0F, 3.0F));
            double v8 = (double)((float)v5.getZ() + PacketUtil.randomValue(-3.0F, 3.0F));
            double v31 = EventItemUse.player.getY();
            float temp1 = PacketUtil.randomValue(EventItemUse.player.getHeight(), 8.0F);

            double v10 = v31 + (double)temp1;
            Vec3d v12 = new Vec3d(v6, v10, v8);

            while (!EventItemUse.world.isAir(BlockPos.ofFloored(v12)) && v12.y < (double)EventItemUse.world.getTopYInclusive()) {
               v12 = v12.add(0.0, 1.0, 0.0);
            }

            this.spawnParticle(
               this.worldParticles,
               v12,
               new Vec3d(
                  EventItemUse.player.getVelocity().x + (double)PacketUtil.randomValue(-0.6F, 0.6F),
                  PacketUtil.randomValue(-0.01, 0.44),
                  EventItemUse.player.getVelocity().z + (double)PacketUtil.randomValue(-0.6F, 0.6F)
               ),
               true
            );
         }
      }

      if (this.totemParticlesLeftToSpawn > 0 && this.totemTargetEntity != null) {
         if (!this.totemTargetEntity.isAlive() && EventItemUse.world.getEntityById(this.totemTargetEntity.getId()) == null) {
            this.totemParticlesLeftToSpawn = 0;
            this.totemTargetEntity = null;
         } else {
            long v22 = System.currentTimeMillis() - this.totemSpawnStartTime;
            long v23 = -7746690735011317420L + 7746690735011318920L;
            if (v22 < v23) {
               int v24 = (int)((double)v22 / (double)v23 * (double)this.totalTotemParticlesToSpawn);
               int v7 = this.totalTotemParticlesToSpawn - this.totemParticlesLeftToSpawn;
               int v27 = v24 - v7;
               if (v27 > this.totemParticlesLeftToSpawn) {
                  v27 = this.totemParticlesLeftToSpawn;
               }

               for (int v9 = 0; v9 < v27; v9++) {
                  double v29 = PacketUtil.randomValue(0.0, Math.PI * 2);
                  double v30 = PacketUtil.randomValue(2.5, 4.0) * 0.1F;
                  double v14 = Math.cos(v29) * v30;
                  double v16 = Math.sin(v29) * v30;
                  double v18 = PacketUtil.randomValue(0.0, (double)(this.totemTargetEntity.getHeight() / 4.0F));
                  this.spawnParticleTotem(
                     this.totemParticles,
                     new Vec3d(
                        this.totemTargetEntity.getX() + PacketUtil.randomValue(-0.2, 0.2),
                        this.totemTargetEntity.getY() + (double)PacketUtil.randomValue(0.1F, this.totemTargetEntity.getHeight()),
                        this.totemTargetEntity.getZ() + PacketUtil.randomValue(-0.2, 0.2)
                     ),
                     new Vec3d(v14, v18, v16)
                  );
                  this.totemParticlesLeftToSpawn--;
               }
            } else {
               for (int v25 = 0; v25 < this.totemParticlesLeftToSpawn; v25++) {
                  double v26 = PacketUtil.randomValue(0.0, Math.PI * 2);
                  double v28 = PacketUtil.randomValue(2.5, 4.0) * 0.1F;
                  double v11 = Math.cos(v26) * v28;
                  double v13 = Math.sin(v26) * v28;
                  double v15 = PacketUtil.randomValue(0.0, (double)(this.totemTargetEntity.getHeight() / 4.0F));
                  this.spawnParticleTotem(
                     this.totemParticles,
                     new Vec3d(
                        this.totemTargetEntity.getX() + PacketUtil.randomValue(-0.2, 0.2),
                        this.totemTargetEntity.getY() + (double)PacketUtil.randomValue(0.1F, this.totemTargetEntity.getHeight()),
                        this.totemTargetEntity.getZ() + PacketUtil.randomValue(-0.2, 0.2)
                     ),
                     new Vec3d(v11, v15, v13)
                  );
               }

               this.totemParticlesLeftToSpawn = 0;
               this.totemTargetEntity = null;
            }
         }
      }

      this.removeExpiredParticles(this.frameParticles, 8339353708731585613L + -8339353708731582613L);
      this.removeExpiredParticles(this.totemParticles, -690382322057695812L + 690382322057699312L);
      this.removeExpiredParticles(this.worldParticles, 3153467299106287991L + -3153467299106284491L);
      this.removeExpiredParticles(this.targetParticles, -794759085597573622L + 794759085597579622L);
   }

   @Override
   public void previewSpawn(Kf ctx) {
      OtherClientPlayerEntity v2 = ctx.dummy();
      if (v2 != null) {
         ArrayList<Runnable> result = new ArrayList<>(3);
         ArrayList<Runnable> v3 = result;
         if (this.onAttack.getValue()) {
            v3.add(() -> this.spawnAttackBurst(v2));
         }

         if (this.totem.getValue()) {
            v3.add(() -> {

               this.spawnTotemBurst(v2, this.onTtSizs.getValue().intValue());

               
            });
         }

         if (this.perka.getValue()) {
            v3.add(() -> this.spawnThrowBurst(v2));
         }

         if (v3.isEmpty()) {

            v3.add(() -> {

               this.spawnAttackBurst(v2);
            });
         }

         ((Runnable)v3.get(Math.floorMod(ctx.phase(), v3.size()))).run();
      }
   }

   public static boolean isBlockSolid(double x, double y, double z) {
      if (EventItemUse.world == null) {
         return false;
      } else {
         BlockPos v6 = BlockPos.ofFloored(x, y, z);
         BlockState result = EventItemUse.world.getBlockState(v6);

         return result.isFullCube(EventItemUse.world, v6);
      }
   }

   private void renderParticle2(
      MatrixStack matrix, Immediate immediate, Particles.Particle particle, float x, float y, float z, float pos, int color, int alpha
   ) {
      matrix.push();

      setupOrientationMatrix(matrix, x, y, z);
      matrix.multiply(EventItemUse.gameRenderer.getCamera().getRotation());
      if (this.rotations.getValue()) {
         matrix.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(particle.rotate()));
      }

      Entry v10 = matrix.peek();

      Matrix4f v11 = v10.getPositionMatrix();
      Matrix3f v12 = v10.getNormalMatrix();
      VertexConsumer v13 = immediate.getBuffer(ROMB_ESP.apply(Particles.ParticleType.BLOOM.texture));
      this.drawTexturedQuad(v13, v11, v12, -pos * 3.0F, -pos * 3.0F, pos * 6.0F, pos * 6.0F, color, alpha);
      matrix.pop();
   }

   private void clear() {
      this.targetParticles.clear();
      this.frameParticles.clear();
      this.totemParticles.clear();
      this.worldParticles.clear();
      this.totemParticlesLeftToSpawn = 0;
      this.totalTotemParticlesToSpawn = 0;
      this.totemTargetEntity = null;
      this.totemSpawnStartTime = 0L;
   }

   public static void setupOrientationMatrix(MatrixStack matrix, double x, double y, double z) {
      Vec3d v7 = EventItemUse.getEntityRenderDispatcher().camera.getCameraPos();
      double temp1 = x - v7.x;
      double temp2 = y - v7.y;

      double temp3 = z - v7.z;

      matrix.translate(temp1, temp2, temp3);
   }

   @EventTarget
   public void onWorldLoad(EventSync e) {

      this.boxAllocator.clear();
   }

   public void spawnTotemBurst(Entity target, int count) {
      if (target != null) {
         for (int v3 = 0; v3 < count; v3++) {

            double v4 = PacketUtil.randomValue(0.0, Math.PI * 2);
            double v6 = PacketUtil.randomValue(2.5, 4.0) * 0.1F;
            this.spawnParticleTotem(
               this.totemParticles,
               new Vec3d(
                  target.getX() + PacketUtil.randomValue(-0.2, 0.2),
                  target.getY() + (double)PacketUtil.randomValue(0.1F, target.getHeight()),
                  target.getZ() + PacketUtil.randomValue(-0.2, 0.2)
               ),
               new Vec3d(Math.cos(v4) * v6, PacketUtil.randomValue(0.0, (double)(target.getHeight() / 4.0F)), Math.sin(v4) * v6)
            );
         }
      }
   }

   @EventTarget
   public void onEvent(EventTrace event) {
      MatrixStack v2 = event.getMatrixStack();
      long v3 = System.nanoTime();
      double result = (double)(v3 - this.lastUpdateTime);

      double v5 = result / 1.0E9;
      this.lastUpdateTime = v3;

      v2.push();
      Immediate v7 = VertexConsumerProvider.immediate(this.boxAllocator);
      if (this.glows.getValue()) {
         this.renderParticlesGlow(
            v2, v7, this.targetParticles, -7561420143820851783L + 7561420143820853783L, -1697711855297805906L + 1697711855297808406L, v5
         );
         this.renderParticlesGlow(
            v2, v7, this.totemParticles, 2984438075229362258L + -2984438075229361258L, -7498731686811872485L + 7498731686811873985L, v5
         );
         this.renderParticlesGlow(
            v2, v7, this.worldParticles, 265955241885740374L + -265955241885739374L, 3310120808847455418L + -3310120808847453918L, v5
         );
         this.renderParticlesGlow(
            v2, v7, this.frameParticles, -4514331332644694591L + 4514331332644695341L, 7540545312579850528L + -7540545312579849528L, v5
         );
      }

      long temp4 = -5359704752629621553L + 5359704752629623553L;

      this.renderParticles(v2, v7, this.targetParticles, temp4, -2489227708059088254L + 2489227708059090754L, v5);
      this.renderParticles(v2, v7, this.totemParticles, 184895524636268169L + -184895524636267169L, 6514330379374120296L + -6514330379374118796L, v5);
      this.renderParticles(v2, v7, this.worldParticles, -4376704119438322781L + 4376704119438323781L, 8874907013063514784L + -8874907013063513284L, v5);
      this.renderParticles(v2, v7, this.frameParticles, 4885785626691452549L + -4885785626691451799L, 1827517562348403829L + -1827517562348402829L, v5);
      v7.draw();
      v2.pop();
   }

   public void spawnThrowBurst(Entity target) {
      if (target != null) {
         Vec3d v2 = target.getEntityPos().add(0.0, (double)(target.getHeight() * 0.6F), 0.0);

         for (int v3 = 0; (float)v3 < this.onPerkSizs.getValue() * 8.0F; v3++) {

            this.spawnParticle(
               this.frameParticles,
               v2.add(PacketUtil.randomValue(-0.1, 0.1), PacketUtil.randomValue(-0.1, 0.1), PacketUtil.randomValue(-0.1, 0.1)),
               new Vec3d(PacketUtil.randomValue(-0.15, 0.15), PacketUtil.randomValue(-0.15, 0.15), PacketUtil.randomValue(-0.15, 0.15)),
               true
            );
            
         }
      }
   }

   @Override
   public void toggle() {
      super.toggle();
      this.clear();
   }

   private void spawnParticle(List<Particles.Particle> particles, Vec3d position, Vec3d velocity, boolean isWorld) {
      float v5 = 0.05F + this.size.getValue() * 0.2F;
      int v6 = Up.fade(particles.size() * (100));
      String v8 = this.particleMode.getValue();
      int v9 = 3;

      switch (v8.hashCode()) {
         case 2581923:
            if (v8.equals("Snow")) {
               v9 = 2;
            }
            break;
         case 2587250:
            if (v8.equals("Star")) {
               v9 = 1;
            }
            break;
         case 64280035:
            if (v8.equals("Bloom")) {
               v9 = 3;
            }
            break;
         case 69599270:
            if (v8.equals("Heart")) {
               v9 = 0;
            }
            break;
         case 1439567688:
            if (v8.equals("Pumpkin")) {
               v9 = 7;
            }
            break;
         case 2018617584:
            if (v8.equals("Circle")) {
               v9 = 4;
            }
            break;
         case 2021122027:
            if (v8.equals("Client")) {
               v9 = 5;
            }
            break;
         case 2052617436:
            if (v8.equals("Dollar")) {
               v9 = 6;
            }
      }
      Particles.ParticleType v7 = switch (v9) {
         case 0 -> Particles.ParticleType.HEART;
         case 1 -> Particles.ParticleType.STAR;
         case 2 -> Particles.ParticleType.SNOOW;
         case 3 -> Particles.ParticleType.BLOOM;
         case 4 -> Particles.ParticleType.CIRCLE;
         case 5 -> Particles.ParticleType.STAR_NEW;
         case 6 -> Particles.ParticleType.DOLLAR;
         case 7 -> Particles.ParticleType.PUMPKIN;
         default -> Particles.ParticleType.BLOOM;
      };
      Particles.Particle v13 = new Particles.Particle(v7,
         position.add(0.0, (double)v5, 0.0),
         velocity,
         particles.size(),
         (int)PacketUtil.step(PacketUtil.randomValue(0.0F, 360.0F), 15.0F),
         v6,
         v5,
         1.1F,
         isWorld,
         false);
      particles.add(v13);
   }

   @EventTarget
   public void onPacket(EventStep e) {
      if (e.getPacket() instanceof EntityStatusS2CPacket v2) {
         if (v2.getStatus() == 35) {

            Entity v5 = v2.getEntity(EventItemUse.world);
            if (v5 == null) {
               return;
            }

            if (this.totem.getValue()) {
               this.totemTargetEntity = v5;
               this.totalTotemParticlesToSpawn = this.onTtSizs.getValue().intValue();
               this.totemParticlesLeftToSpawn = this.totalTotemParticlesToSpawn;
               this.totemSpawnStartTime = System.currentTimeMillis();
            }
         }
      }
   }

   private void removeExpiredParticles(List<Particles.Particle> particles, long lifespan) {
      particles.removeIf(particle -> {
         Wu result = particle.time();

         return result.finished((double)lifespan);
      });
   }

   public void spawnAttackBurst(Entity target) {
      if (target != null) {
         float v2 = 1.1F;

         for (int v3 = 0; (float)v3 < this.onAtSizs.getValue(); v3++) {
            List temp1 = this.targetParticles;
            Vec3d temp2 = new Vec3d(
               target.getX() + (double)PacketUtil.randomValue(-0.035F, 0.035F),
               target.getY() + (double)PacketUtil.randomValue(0.1F, target.getHeight()),
               target.getZ() + (double)PacketUtil.randomValue(-0.035F, 0.035F)
            );
            Vec3d temp3 = new Vec3d(
               (double)PacketUtil.randomValue(-v2 + 0.2F, v2 - 0.2F), (double)PacketUtil.randomValue(-v2, v2 / 2.0F), (double)PacketUtil.randomValue(-v2 + 0.2F, v2 - 0.2F)
            );

            this.spawnParticle(temp1, temp2, temp3, false);
         }
      }
   }

   private boolean hasPlayerMoved() {
      if (EventItemUse.player.lastRenderX == EventItemUse.player.getX() && EventItemUse.player.lastRenderY == EventItemUse.player.getY()) {
         double result = EventItemUse.player.lastRenderZ;
         double temp1 = EventItemUse.player.getZ();

         if (result == temp1) {
            return false;
         }
      }

      return true;
   }

   @EventTarget
   public void onEvent(EventRenderModel e) {
      ClientPlayerEntity v2 = EventItemUse.player;
      if (v2 != null && EventItemUse.world != null) {
         if (this.perka.getValue()) {
            for (Entity v4 : EventItemUse.world.getEntities()) {
               if ((v4 instanceof EnderPearlEntity || v4 instanceof ArrowEntity || v4 instanceof TridentEntity)
                  && (!(v4 instanceof TridentEntity v5) || !v5.isOnGround())) {
                  boolean v13;
                  label61: {
                     if (v4.lastRenderX == v4.getX()) {

                        if (v4.lastRenderY == v4.getY()) {

                           if (v4.lastRenderZ == v4.getZ()) {
                              v13 = false;
                              break label61;
                           }
                        }
                     }

                     v13 = true;
                  }

                  boolean v11 = v13;
                  if (v11) {
                     Vec3d v6 = v4.getEntityPos();

                     for (int v7 = 0; (float)v7 < this.onPerkSizs.getValue(); v7++) {
                        List<Particles.Particle> temp1 = this.frameParticles;
                        Vec3d temp2 = new Vec3d(0.0, 0.0, 0.0);
                        double temp4 = v6.x + MathHelper.nextDouble(Random.create(), -0.1, 0.1);
                        double temp5 = v6.y + MathHelper.nextDouble(Random.create(), -0.1, 0.1);
                        double var10006 = v6.z;
                        double var10007 = MathHelper.nextDouble(Random.create(), -0.1, 0.1);

                        temp2 = new Vec3d(temp4, temp5, var10006 + var10007);
                        this.spawnParticle(
                           temp1,
                           temp2,
                           new Vec3d(
                              MathHelper.nextDouble(Random.create(), -0.15, 0.15),
                              MathHelper.nextDouble(Random.create(), -0.15, 0.15),
                              MathHelper.nextDouble(Random.create(), -0.15, 0.15)
                           ),
                           true
                        );
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean previewNeedsDummy() {

      return true;
   }

   @Override
   public void previewStop() {
      this.clear();
      
   }

   private void renderParticles(
      MatrixStack matrix, Immediate immediate, List<Particles.Particle> particles, long fadeInTime, long fadeOutTime, double deltaTime
   ) {
      if (!particles.isEmpty()) {
         matrix.push();

         for (Particles.Particle v11 : particles) {
            v11.update(deltaTime);
            boolean v12 = !v11.time().finished((double)fadeInTime);
            boolean v13 = v11.time().finished((double)fadeOutTime);
            if (v12) {
               v11.animation().run(1.0, 0.5, ap.LINEAR, true);
            } else if (v13) {
               v11.animation().run(0.0, 2.0, ap.LINEAR, true);
            }

            if (v11.animation.isAlive()) {
               v11.animation.update();
            }
            float v14 = v11.animation.get();
            int v15 = (int)(v14 * 255.0F);
            if (v15 > 0) {
               int v16 = Up.replAlpha(v11.color(), v15);
               Vec3d v17 = v11.position();

               this.renderParticle(
                  matrix, immediate, v11, (float)v17.x, (float)v17.y, (float)v17.z, v11.size * v14, v16, v15
               );
            }
         }

         matrix.pop();
      }
   }

   @Override
   public Lf previewSettings() {
      return this.previewSettings;
   }

   @EventTarget
   public void onEvent(Event event) {
      if (this.onAttack.getValue()) {
         this.spawnAttackBurst(event.getTarget());
      }
   }

   @Environment(EnvType.CLIENT)
   public static class Particle {
      private Vec3d position;
      private final Wu time = new Wu();
      private final double speedMultiplier;
      private final int color;
      private final boolean isWorldParticle;
      private final Animation animation = new Animation();
      private static final double BASE_VELOCITY = 0.05;
      private final int index;
      private Vec3d velocity;
      private final Particles.ParticleType type;
      private final boolean isTotem;
      private final float size;
      private float rotate = 0.0F;

      @Generated
      public int color() {

         return this.color;
      }

      @Generated
      public int index() {

         return this.index;
      }

      @Generated
      public boolean isWorldParticle() {
         return this.isWorldParticle;
      }

      @Generated
      public double speedMultiplier() {

         return this.speedMultiplier;
      }

      @Generated
      public Wu time() {
         return this.time;
      }

      public void update(double deltaTime) {
         double v3 = deltaTime * 120.0;

         if (!(v3 <= 0.0)) {
            double v5 = 0.85;
            double v7 = this.isWorldParticle ? 1.0E-4 : 5.0E-4;
            double v9 = this.position.x + this.velocity.x * v3;
            double v11 = this.position.y + this.velocity.y * v3;
            double v13 = this.position.z + this.velocity.z * v3;
            if (Particles.isBlockSolid(v9, this.position.y, this.position.z)) {
               this.velocity = new Vec3d(-this.velocity.x * v5, this.velocity.y, this.velocity.z);
            } else {
               this.position = new Vec3d(v9, this.position.y, this.position.z);
            }

            if (Particles.isBlockSolid(this.position.x, v11, this.position.z)) {
               this.velocity = new Vec3d(this.velocity.x, -this.velocity.y * v5, this.velocity.z);
            } else {
               this.position = new Vec3d(this.position.x, v11, this.position.z);
            }

            if (Particles.isBlockSolid(this.position.x, this.position.y, v13)) {
               this.velocity = new Vec3d(this.velocity.x, this.velocity.y, -this.velocity.z * v5);
            } else {
               this.position = new Vec3d(this.position.x, this.position.y, v13);
            }

            this.velocity = this.velocity.subtract(0.0, v7 * v3, 0.0);
            this.rotate = (float)((double)this.rotate + 2.0 * v3);
         }
      }

      @Generated
      public float size() {

         return this.size;
      }

      @Generated
      public Vec3d velocity() {
         return this.velocity;
      }

      public Particle(
         Particles.ParticleType type,
         Vec3d position,
         Vec3d velocity,
         int index,
         int rotate,
         int color,
         float size,
         double speedMultiplier,
         boolean isWorldParticle,
         boolean isTotem
      ) {
         this.type = type;
         this.position = position;
         this.velocity = isTotem ? velocity.multiply(0.08) : velocity.multiply(0.05);
         this.index = index;
         this.color = color;
         this.rotate = (float)rotate;
         this.size = size;
         this.speedMultiplier = speedMultiplier;
         this.isWorldParticle = isWorldParticle;
         this.isTotem = isTotem;
         this.time.reset();
      }

      @Generated
      public float rotate() {

         return this.rotate;
      }

      @Generated
      public Animation animation() {

         return this.animation;
      }

      @Generated
      public boolean isTotem() {
         return this.isTotem;
      }

      @Generated
      public Vec3d position() {

         return this.position;
      }

      @Generated
      public Particles.ParticleType type() {

         return this.type;
      }

      
   }

   @Environment(EnvType.CLIENT)
   public static enum ParticleType {
      DOLLAR("dollar", true),
      SNOOW("snowflake", true),
      CIRCLE("circle", true),
      STAR_NEW("client", true),
      BLOOM("glow", true),
      STAR("star", true),
      HEART("heart", true),
      PUMPKIN("pumpkin", true);

// $VF: synthetic field
      private final boolean rotatable;
      private final Identifier texture;

      private ParticleType(String name, boolean rotatable) {
         this.texture = Identifier.of("client", "textures/particles/" + name + ".png");
         this.rotatable = rotatable;
      }

      @Generated
      public boolean rotatable() {

         return this.rotatable;
      }

      @Generated
      public Identifier texture() {
         return this.texture;
      }
   }
}
