package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.Registries;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import net.minecraft.util.math.RotationAxis;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventKeyInput;
import dev.clutch.utils.misc.Tf;
import java.awt.Color;

@ModuleAnnotation(
   name = "Item Inspect",
   category = Category.RENDER,
   desc = "CSGO-style weapon inspect animation"
)
@Environment(EnvType.CLIENT)
public class ItemInspect extends Module {
   public final SliderSetting interval = new SliderSetting(this, "Interval", 10.0F, 3.0F, 30.0F, 1.0F);
   public final SliderSetting animSpeed = new SliderSetting(this, "Animation speed", 1.0F, 0.5F, 2.0F, 0.1F);
   public final BooleanSetting onlyWeapons = new BooleanSetting(this, "Only weapons", true);
   public final BooleanSetting inspectOnDraw = new BooleanSetting(this, "Inspect on draw", true);
   public final ModeSetting knifeModel = new ModeSetting(this, "Knife model", "Off", "Karambit", "Butterfly", "Delta Karambit");
   public final SliderSetting modelScale = new SliderSetting(this, "Model scale", 1.0F, 0.5F, 2.0F, 0.05F);
   public final SliderSetting modelRotX = new SliderSetting(this, "Model rot X", 0.0F, -180.0F, 180.0F, 1.0F);
   public final SliderSetting modelRotY = new SliderSetting(this, "Model rot Y", 0.0F, -180.0F, 180.0F, 1.0F);
   public final SliderSetting modelRotZ = new SliderSetting(this, "Model rot Z", 0.0F, -180.0F, 180.0F, 1.0F);
   public final SettingVisibility inspectKey = new SettingVisibility(this, "Inspect key", 82);
   public final BooleanSetting blueArm = new BooleanSetting(this, "Blue arm", false);
   public final BooleanSetting debug = new BooleanSetting(this, "Debug logs", true);
   public final BooleanSetting testFire = new BooleanSetting(this, "Test inspect", false);
   public final Tf armColor = new Tf(this, "Arm color", new Color(70, 150, 255).getRGB());

   private static ItemInspect instance;

   private final BufferAllocator meshAllocator = new BufferAllocator(65536);
   private static RenderLayer meshLayerCache;

   private static RenderLayer MESH_LAYER() {
      if (meshLayerCache == null) {
         RenderPipeline pipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "knife_mesh"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(true)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
         meshLayerCache = RenderLayer.of("knife_mesh", RenderSetup.builder(pipeline).expectedBufferSize(8192).build());
      }
      return meshLayerCache;
   }
   private long animStart = -1L;
   private long lastAuto = 0L;
   private long lastMeshLog = -2L;
   private static boolean hookSeen = false;
   private int lastSlot = -1;
   private static final long DURATION_MS = 1600L;
   private static final long DELTA_DURATION_MS = 3800L;

   private long durationMs() {
      try {
         if (this.knifeModel.is("Delta Karambit")) return DELTA_DURATION_MS;
      } catch (Exception ignored) {
      }
      return DURATION_MS;
   }

   private void drawDeltaKarambit(MatrixStack matrices, float t) {
      float s = this.modelScale.getValue();
      matrices.multiply(RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(this.modelRotX.getValue())));
      matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(this.modelRotY.getValue())));
      matrices.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.toRadians(this.modelRotZ.getValue())));
      matrices.scale(s, s, s);
      float arc = (float) Math.sin(t * Math.PI);
      matrices.translate(0.0F, arc * 0.10F, arc * -0.06F);
      try {
         int n = DeltaKarambitAnim.ROT.length;
         float f = t * (n - 1);
         int i0 = (int) Math.floor(f);
         int i1 = Math.min(n - 1, i0 + 1);
         float k = f - i0;
         float rx = DeltaKarambitAnim.ROT[i0][0] + (DeltaKarambitAnim.ROT[i1][0] - DeltaKarambitAnim.ROT[i0][0]) * k;
         float ry = DeltaKarambitAnim.ROT[i0][1] + (DeltaKarambitAnim.ROT[i1][1] - DeltaKarambitAnim.ROT[i0][1]) * k;
         float rz = DeltaKarambitAnim.ROT[i0][2] + (DeltaKarambitAnim.ROT[i1][2] - DeltaKarambitAnim.ROT[i0][2]) * k;
         float px = DeltaKarambitAnim.POS[i0][0] + (DeltaKarambitAnim.POS[i1][0] - DeltaKarambitAnim.POS[i0][0]) * k;
         float py = DeltaKarambitAnim.POS[i0][1] + (DeltaKarambitAnim.POS[i1][1] - DeltaKarambitAnim.POS[i0][1]) * k;
         float pz = DeltaKarambitAnim.POS[i0][2] + (DeltaKarambitAnim.POS[i1][2] - DeltaKarambitAnim.POS[i0][2]) * k;
         matrices.translate(px / 16.0F, py / 16.0F, pz / 16.0F);
         matrices.multiply(RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(rx)));
         matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(ry)));
         matrices.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.toRadians(rz)));
      } catch (Throwable ignored) {
         float smooth = t * t * (3.0F - 2.0F * t);
         matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(360.0F * smooth)));
      }
      this.emitTris(DeltaKarambitMesh.get(), matrices);
   }

   public ItemInspect() {
      super();
      instance = this;
   }

   public static ItemInspect get() {
      return instance;
   }

   public static boolean isBlade(ItemStack stack) {
      if (stack == null || stack.isEmpty()) return false;
      try {
         return Registries.ITEM.getId(stack.getItem()).getPath().endsWith("_sword");
      } catch (Exception e) {
         return false;
      }
   }

   public static boolean meshWanted(Hand hand, ItemStack item) {
      ItemInspect self = instance;
      if (self == null || !self.isEnabled()) return false;
      if (hand != Hand.MAIN_HAND || self.knifeModel.is("Off")) return false;
      return isBlade(item);
   }

   public static boolean meshWantedMode(ItemDisplayContext mode, ItemStack item) {
      ItemInspect self = instance;
      if (self == null || !self.isEnabled()) return false;
      if (mode != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND) return false;
      if (self.knifeModel.is("Off")) return false;
      return isBlade(item);
   }

   public void drawMesh(MatrixStack matrices) {
      float t = this.progress();
      if (t < 0.0F) return;
      if (this.animStart != this.lastMeshLog) {
         this.lastMeshLog = this.animStart;
         this.log("mesh draw start, model=" + this.knifeModel.getValue());
      }
      float s = this.modelScale.getValue();
      matrices.multiply(RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(this.modelRotX.getValue())));
      matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(this.modelRotY.getValue())));
      matrices.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.toRadians(this.modelRotZ.getValue())));
      matrices.scale(s, s, s);
      if (this.knifeModel.is("Butterfly")) {
         this.drawButterfly(matrices, t);
      } else if (this.knifeModel.is("Delta Karambit")) {
         this.drawDeltaKarambit(matrices, t);
      } else {
         float smooth = t * t * (3.0F - 2.0F * t);
         float arc = (float) Math.sin(t * Math.PI);
         matrices.translate(0.0F, arc * 0.22F, arc * -0.12F);
         matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(360.0F * smooth)));
         matrices.multiply(RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(30.0F * arc)));
         this.emitTris(KnifeMeshes.KARAMBIT, matrices);
      }
   }

   public void drawArmShell(MatrixStack matrices) {
      int c = this.armColor.getValue();
      int r = c >> 16 & 255, g = c >> 8 & 255, b = c & 255;
      Immediate immediate = VertexConsumerProvider.immediate(this.meshAllocator);
      VertexConsumer vc = immediate.getBuffer(MESH_LAYER());
      Matrix4f matrix = matrices.peek().getPositionMatrix();
      for (float[] tri : KnifeMeshes.ARM_SLEEVE) {
         vc.vertex(matrix, tri[0], tri[1], tri[2]).color(r, g, b, 110);
         vc.vertex(matrix, tri[3], tri[4], tri[5]).color(r, g, b, 110);
         vc.vertex(matrix, tri[6], tri[7], tri[8]).color(r, g, b, 110);
      }
      immediate.draw();
   }

   @EventTarget
   public void onInspectKey(EventKeyInput event) {
      if (EventItemUse.player == null) return;
      this.log("key event: key=" + event.getKey() + " action=" + event.getAction() + " bound=" + this.inspectKey.get());
      int code = this.inspectKey.get();
      if (code < 0 || event.getKey() != code || event.getAction() != 1) return;
      ItemStack held = EventItemUse.player.getMainHandStack();
      if (!this.wantsInspect(held) || EventItemUse.player.isUsingItem()) return;
      this.animStart = System.currentTimeMillis();
      this.lastAuto = System.currentTimeMillis();
      this.log("key-trigger: animation started");
      event.setCancelled(true);
   }

   private void emitTris(float[][] tris, MatrixStack matrices) {
      Immediate immediate = VertexConsumerProvider.immediate(this.meshAllocator);
      VertexConsumer vc = immediate.getBuffer(MESH_LAYER());
      Matrix4f matrix = matrices.peek().getPositionMatrix();
      for (float[] tri : tris) {
         int r = (int) tri[9], g = (int) tri[10], b = (int) tri[11];
         vc.vertex(matrix, tri[0], tri[1], tri[2]).color(r, g, b, 255);
         vc.vertex(matrix, tri[3], tri[4], tri[5]).color(r, g, b, 255);
         vc.vertex(matrix, tri[6], tri[7], tri[8]).color(r, g, b, 255);
      }
      immediate.draw();
   }

   private static float seg(float t, float a, float b) {
      float x = (t - a) / (b - a);
      if (x < 0.0F) x = 0.0F;
      if (x > 1.0F) x = 1.0F;
      return x * x * (3.0F - 2.0F * x);
   }

   private void drawButterfly(MatrixStack matrices, float t) {
      float arc = (float) Math.sin(t * Math.PI);
      matrices.translate(0.0F, arc * 0.16F, arc * -0.10F);
      float airT = seg(t, 0.60F, 0.90F);
      matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(360.0F * airT)));
      matrices.multiply(RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(18.0F * arc)));

      float open = seg(t, 0.12F, 0.30F);
      float altPhase = seg(t, 0.35F, 0.65F) * (1.0F - seg(t, 0.65F, 0.80F));
      float alt = (float) Math.sin(altPhase * Math.PI * 4.0F) * 38.0F * altPhase;
      float angA = -165.0F * open + alt;
      float angB = 165.0F * open - alt;

      this.emitTris(KnifeMeshes.BF_BLADE, matrices);

      matrices.push();
      matrices.translate(-0.045F, -0.01F, 0.0F);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.toRadians(angA)));
      this.emitTris(KnifeMeshes.BF_HANDLE_A, matrices);
      matrices.pop();

      matrices.push();
      matrices.translate(0.045F, -0.01F, 0.0F);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.toRadians(angB)));
      this.emitTris(KnifeMeshes.BF_HANDLE_B, matrices);
      float latch = 25.0F * (float) Math.sin(seg(t, 0.40F, 0.70F) * Math.PI * 6.0F);
      matrices.translate(0.0F, -0.55F, 0.0F);
      matrices.multiply(RotationAxis.POSITIVE_Z.rotation((float) Math.toRadians(latch)));
      this.emitTris(KnifeMeshes.BF_LATCH, matrices);
      matrices.pop();
   }

   public static boolean isWeapon(ItemStack stack) {
      if (stack == null || stack.isEmpty()) return false;
      Item item = stack.getItem();
      if (item instanceof AxeItem || item instanceof TridentItem || item instanceof MaceItem) return true;
      try {
         return Registries.ITEM.getId(item).getPath().endsWith("_sword");
      } catch (Exception e) {
         return false;
      }
   }

   private boolean wantsInspect(ItemStack stack) {
      if (stack == null || stack.isEmpty()) return false;
      return !this.onlyWeapons.getValue() || isWeapon(stack);
   }

   public static void logStatic(String msg) {
      try {
         ItemInspect self = instance;
         if (self != null) {
            self.log(msg);
            return;
         }
      } catch (Exception ignored) {
      }
      System.out.println("[ItemInspect] " + msg);
   }

   public void log(String msg) {
      try {
         if (this.debug.getValue()) {
            ChatUtil.addChatMessage("\u00a7d[Inspect] \u00a77" + msg);
         }
      } catch (Exception ignored) {
      }
      System.out.println("[ItemInspect] " + msg);
   }

   public void tick(PlayerEntity player) {
      if (player == null) return;
      long now = System.currentTimeMillis();
      if (this.testFire.getValue()) {
         try {
            this.testFire.set(false);
         } catch (Exception ignored) {
         }
         this.animStart = now;
         this.lastAuto = now;
         this.log("test-fire: animation started");
         return;
      }
      int slot = player.getInventory().getSelectedSlot();
      ItemStack held = player.getMainHandStack();
      if (this.inspectOnDraw.getValue() && slot != this.lastSlot) {
         this.lastSlot = slot;
         if (this.animStart < 0 && this.wantsInspect(held) && !player.isUsingItem()) {
            this.animStart = now;
            this.lastAuto = now;
            return;
         }
      }
      this.lastSlot = slot;
      if (this.animStart < 0 && now - this.lastAuto >= (long) (this.interval.getValue() * 1000.0F)) {
         if (this.wantsInspect(held) && !player.isUsingItem()) {
            this.animStart = now;
            this.lastAuto = now;
            this.log("auto-trigger: holding " + held.getItem().toString());
         } else {
            this.lastAuto = now - (long) (this.interval.getValue() * 1000.0F) + 2000L;
         }
      }
   }

   public float progress() {
      if (this.animStart < 0) return -1.0F;
      if (!hookSeen) {
         hookSeen = true;
         this.log("render hook alive (first frame)");
      }
      float t = (float) (System.currentTimeMillis() - this.animStart)
         / ((float) durationMs() / Math.max(0.1F, this.animSpeed.getValue()));
      if (t >= 1.0F) {
         this.animStart = -1L;
         this.log("animation finished");
         return -1.0F;
      }
      return t;
   }

   public static void apply(MatrixStack matrices, Hand hand, ItemStack item) {
      ItemInspect self = instance;
      if (self == null || !self.isEnabled()) return;
      if (hand != Hand.MAIN_HAND) return;
      if (EventItemUse.player == null || EventItemUse.player.isUsingItem()) return;
      float t = self.progress();
      if (t < 0.0F) return;
      if (!self.wantsInspect(item)) {
         return;
      }
      float smooth = t * t * (3.0F - 2.0F * t);
      float arc = (float) Math.sin(t * Math.PI);
      matrices.translate(0.0F, arc * 0.22F, arc * -0.12F);
      matrices.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.toRadians(360.0F * smooth)));
      matrices.multiply(RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(30.0F * arc)));
   }
}
