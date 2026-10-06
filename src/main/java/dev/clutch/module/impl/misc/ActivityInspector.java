package dev.clutch.module.impl.misc;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;
import dev.clutch.event.impl.EventTrace;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.light.ChunkLightCache;
import dev.clutch.utils.light.ChunkLightSnapshot;
import dev.clutch.utils.light.ChunkPacketIntake;
import dev.clutch.utils.light.LightSectionStatus;
import java.util.ArrayList;
import java.util.List;

@ModuleAnnotation(
   name = "Activity Inspector",
   category = Category.OTHER,
   desc = "Base detection via light data with RTP loop"
)
@Environment(EnvType.CLIENT)
public class ActivityInspector extends Module {
   public final SliderSetting opacity = new SliderSetting(this, "Opacity", 140.0F, 10.0F, 255.0F, 1.0F);
   public final BooleanSetting alertToast = new BooleanSetting(this, "Toast On Spotted", true);
   public final BooleanSetting chatOnSpotted = new BooleanSetting(this, "Chat On Spotted", true);
   public final BooleanSetting showCoordinates = new BooleanSetting(this, "Show Coordinates", true);
   public final BooleanSetting rtpEast = new BooleanSetting(this, "RTP East", false);
   public final BooleanSetting rtpWest = new BooleanSetting(this, "RTP West", false);
   public final BooleanSetting rtpEuWest = new BooleanSetting(this, "RTP EU West", false);
   public final BooleanSetting rtpEuCentral = new BooleanSetting(this, "RTP EU Central", false);
   public final BooleanSetting rtpAsia = new BooleanSetting(this, "RTP Asia", false);
   public final BooleanSetting rtpOceania = new BooleanSetting(this, "RTP Oceania", false);
   public final SliderSetting rtpDelay = new SliderSetting(this, "RTP Delay", 40.0F, 0.0F, 200.0F, 1.0F);
   public final BooleanSetting startRtp = new BooleanSetting(this, "Start RTP", false);
   public final BooleanSetting stopRtp = new BooleanSetting(this, "Stop RTP", false);
   public final BooleanSetting crownAccount = new BooleanSetting(this, "Enable Crown", false);
   public final StringSetting crownUsername = new StringSetting(this, "Crown Username", "");
   public final BooleanSetting crownChatFeedback = new BooleanSetting(this, "Crown Chat Feedback", true);
   public final SliderSetting rtpAfterTpaTimeout = new SliderSetting(this, "TPA Timeout Seconds", 20.0F, 0.0F, 120.0F, 1.0F);
   public final SliderSetting confirmations = new SliderSetting(this, "Confirmations", 2.0F, 1.0F, 5.0F, 1.0F);
   public final SliderSetting minSections = new SliderSetting(this, "Min Sections", 1.0F, 1.0F, 8.0F, 1.0F);
   public final SliderSetting alertMinY = new SliderSetting(this, "Alert Min Y", -64.0F, -64.0F, 62.0F, 1.0F);
   public final SliderSetting alertMaxY = new SliderSetting(this, "Alert Max Y", 62.0F, -63.0F, 320.0F, 1.0F);
   public final BooleanSetting torchConfirm = new BooleanSetting(this, "Torch Confirm", false);
   public final BooleanSetting growthConfirm = new BooleanSetting(this, "Growth Confirm", false);

   private static ActivityInspector instance;

   private boolean isRtpRunning = false;
   private int rtpTimer = 0;
   private int rtpIndex = 0;
   private CrownState crownState = CrownState.IDLE;
   private int crownWaitTicks = 0;
   private int crownCountdownTicks = 0;

   private final BufferAllocator bufferAllocator = new BufferAllocator(262144);

   private static RenderLayer boxLayerCache;
   private static RenderLayer BOX_LAYER() {
      if (boxLayerCache == null) {
         boxLayerCache = RenderLayer.of(
            "activity_inspector",
            RenderSetup.builder(BOX_PIPELINE()).expectedBufferSize(131072).build()
         );
      }
      return boxLayerCache;
   }

   private static RenderPipeline boxPipelineCache;
   private static RenderPipeline BOX_PIPELINE() {
      if (boxPipelineCache == null) {
         boxPipelineCache = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
               .withLocation(Identifier.of("client", "activity_inspector"))
               .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .build()
         );
      }
      return boxPipelineCache;
   }

   public ActivityInspector() {
      super();
      instance = this;
   }

   public static ActivityInspector getInstance() {
      return instance;
   }

   @Override
   protected void onEnable() {
      this.isRtpRunning = false;
      this.rtpTimer = 0;
      this.rtpIndex = 0;
      this.resetCrownState();
      ChunkLightCache.resetBaseline();
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.isRtpRunning = false;
      this.resetCrownState();
   }

   public int getConfirmations() {
      return Math.max(1, Math.round(this.confirmations.getValue()));
   }

   public int getMinSections() {
      return Math.max(1, Math.round(this.minSections.getValue()));
   }

   public int getAlertMinY() {
      return Math.round(this.alertMinY.getValue());
   }

   public int getAlertMaxY() {
      return Math.round(this.alertMaxY.getValue());
   }

   public boolean isTorchConfirm() {
      return this.torchConfirm.getValue();
   }

   public boolean isGrowthConfirm() {
      return this.growthConfirm.getValue();
   }

   public boolean isGrowthConfirmed(int cx, int cz) {
      try {
         dev.clutch.module.impl.player.SusChunkFinder sus = dev.clutch.module.impl.player.SusChunkFinder.getInstance();
         if (sus == null || !sus.isEnabled()) return true;
         return sus.isFlagged(cx, cz);
      } catch (Throwable ignored) {
         return true;
      }
   }

   private void resetCrownState() {
      this.crownState = CrownState.IDLE;
      this.crownWaitTicks = 0;
      this.crownCountdownTicks = 0;
   }

   private void info(String msg) {
      if (EventItemUse.player != null) {
         EventItemUse.player.sendMessage(Text.literal(msg), false);
      }
   }

   private void toast(String title, String body) {
      try {
         SystemToast.show(EventItemUse.getToastManager(), SystemToast.Type.NARRATOR_TOGGLE, Text.literal(title), Text.literal(body));
      } catch (Throwable ignored) {
      }
   }

   public void startRtp() {
      this.isRtpRunning = true;
      this.rtpTimer = 0;
      this.rtpIndex = 0;
      this.resetCrownState();
      this.info("(Activity Inspector) Starting RTP...");
      if (this.getActiveRtpCommands().isEmpty()) {
         this.info("(Activity Inspector) Warning: No RTP regions are enabled in Activity Inspector settings!");
      }
   }

   public void stopRtp() {
      this.isRtpRunning = false;
      this.rtpTimer = 0;
      this.rtpIndex = 0;
      this.resetCrownState();
      this.info("(Activity Inspector) Stopped RTP.");
   }

   private List<String> getActiveRtpCommands() {
      List<String> cmds = new ArrayList<>();
      if (this.rtpEast.getValue()) cmds.add("rtp east");
      if (this.rtpWest.getValue()) cmds.add("rtp west");
      if (this.rtpEuWest.getValue()) cmds.add("rtp eu west");
      if (this.rtpEuCentral.getValue()) cmds.add("rtp eu central");
      if (this.rtpAsia.getValue()) cmds.add("rtp asia");
      if (this.rtpOceania.getValue()) cmds.add("rtp oceania");
      return cmds;
   }

   private void sendChatCommand(String cmd) {
      try {
         String c = cmd.startsWith("/") ? cmd.substring(1) : cmd;
         EventItemUse.player.networkHandler.sendChatCommand(c);
      } catch (Throwable ignored) {
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null) return;

      if (this.startRtp.getValue()) {
         this.startRtp.set(false);
         this.startRtp();
      }
      if (this.stopRtp.getValue()) {
         this.stopRtp.set(false);
         this.stopRtp();
      }

      if (this.crownAccount.getValue()) {
         if (this.crownState == CrownState.WAITING_CONFIRMATION) {
            if (this.crownWaitTicks > 0) --this.crownWaitTicks;
            if (this.crownWaitTicks <= 0) {
               String user = this.crownUsername.getValue().trim();
               if (user.isEmpty()) {
                  if (this.crownChatFeedback.getValue()) {
                     this.info("(Activity Inspector) [Crown] Crown username is empty. Aborting /tpahere.");
                  }
                  this.crownState = CrownState.IDLE;
               } else {
                  if (this.crownChatFeedback.getValue()) {
                     this.info("(Activity Inspector) [Crown] 1s wait complete. Dispatching /tpahere " + user + "...");
                  }
                  this.sendChatCommand("tpahere " + user);
                  this.startCountdown();
               }
            }
            ChunkLightCache.tick(EventItemUse.world);
            return;
         }
         if (this.crownState == CrownState.COUNTDOWN) {
            if (this.crownCountdownTicks > 0) {
               --this.crownCountdownTicks;
               if (this.crownCountdownTicks == 0) {
                  int timeout = Math.round(this.rtpAfterTpaTimeout.getValue());
                  this.crownState = CrownState.IDLE;
                  if (timeout > 0) {
                     if (this.crownChatFeedback.getValue()) {
                        this.info("(Activity Inspector) [Crown] Countdown finished! Repeating RTP cycle...");
                     }
                     this.isRtpRunning = true;
                     this.rtpTimer = 0;
                     this.rtpIndex = 0;
                  } else if (this.crownChatFeedback.getValue()) {
                     this.info("(Activity Inspector) [Crown] Holding position at base indefinitely.");
                  }
               }
            }
            ChunkLightCache.tick(EventItemUse.world);
            return;
         }
         this.crownState = CrownState.IDLE;
         this.crownWaitTicks = 0;
         this.crownCountdownTicks = 0;
      }

      if (this.isRtpRunning) {
         List<String> cmds = this.getActiveRtpCommands();
         if (!cmds.isEmpty()) {
            if (this.rtpTimer <= 0) {
               if (this.rtpIndex >= cmds.size()) this.rtpIndex = 0;
               this.sendChatCommand(cmds.get(this.rtpIndex));
               this.rtpIndex = (this.rtpIndex + 1) % cmds.size();
               this.rtpTimer = Math.max(0, Math.round(this.rtpDelay.getValue()));
            } else {
               --this.rtpTimer;
            }
         }
      }

      ChunkLightCache.tick(EventItemUse.world);
      ChunkLightCache.pruneConfirmations(
         (int) Math.floor(EventItemUse.player.getX()) >> 4,
         (int) Math.floor(EventItemUse.player.getZ()) >> 4, 24);
   }

   private void startCountdown() {
      int seconds = Math.round(this.rtpAfterTpaTimeout.getValue());
      if (this.crownChatFeedback.getValue()) {
         if (seconds > 0) {
            this.info("(Activity Inspector) [Crown] /tpahere sent! Repeating RTP in " + seconds + "s...");
         } else {
            this.info("(Activity Inspector) [Crown] /tpahere sent! Holding position indefinitely (timeout is 0).");
         }
      }
      this.crownState = CrownState.COUNTDOWN;
      this.crownCountdownTicks = seconds * 20;
   }

   public void onChunkSpotted(int cx, int cz, int sections) {
      int centerX = (cx << 4) + 8;
      int centerZ = (cz << 4) + 8;
      if (this.chatOnSpotted.getValue()) {
         if (this.showCoordinates.getValue()) {
            this.info("(Activity Inspector) Base detected: " + centerX + ", " + centerZ + " (" + sections + " sections)");
         } else {
            this.info("(Activity Inspector) Base detected");
         }
      }
      if (this.alertToast.getValue()) {
         this.toast("Activity Inspector: base detected", centerX + ", " + centerZ);
      }
      boolean wasRtp = this.isRtpRunning;
      this.isRtpRunning = false;
      this.rtpTimer = 0;
      if (this.crownAccount.getValue()) {
         if (this.crownState != CrownState.IDLE) return;
         String user = this.crownUsername.getValue().trim();
         if (user.isEmpty()) {
            if (this.crownChatFeedback.getValue()) {
               this.info("(Activity Inspector) [Crown] Base detected, RTP stopped. Crown Username is empty!");
            }
            return;
         }
         if (wasRtp && this.crownChatFeedback.getValue()) {
            this.info("(Activity Inspector) [Crown] Base detected! Stopped RTP immediately.");
         }
         if (this.crownChatFeedback.getValue()) {
            this.info("(Activity Inspector) [Crown] Waiting 1.0s to confirm chunk and settle position before /tpahere...");
         }
         this.crownState = CrownState.WAITING_CONFIRMATION;
         this.crownWaitTicks = 20;
      } else if (wasRtp) {
         this.info("(Activity Inspector) Base detected! Disconnecting and pausing RTP.");
         try {
            EventItemUse.execute(() -> {
               try {
                  if (EventItemUse.getNetworkHandler() != null) {
                     EventItemUse.getNetworkHandler().getConnection().disconnect(
                        Text.literal(String.format("Activity Inspector: Base detected at %d, %d", centerX, centerZ)));
                  }
               } catch (Throwable ignored) {
               }
            });
         } catch (Throwable ignored) {
         }
      }
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (event.isSend() || EventItemUse.world == null) return;
      Packet<?> packet = event.getPacket();
      try {
         if (packet instanceof ChunkDataS2CPacket chunk) {
            ChunkPacketIntake.offer(chunk.getChunkX(), chunk.getChunkZ(), chunk.getLightData());
         } else if (packet instanceof LightUpdateS2CPacket light) {
            ChunkPacketIntake.offer(light.getChunkX(), light.getChunkZ(), light.getData());
         }
      } catch (Throwable ignored) {
      }
   }

   @EventTarget
   public void onRender3D(EventTrace event) {
      if (EventItemUse.world == null || EventItemUse.player == null) return;
      if (ChunkLightCache.SNAPSHOTS.isEmpty()) return;

      int playerCx = (int) Math.floor(EventItemUse.player.getX()) >> 4;
      int playerCz = (int) Math.floor(EventItemUse.player.getZ()) >> 4;
      int alphaVal = Math.max(20, Math.min(255, Math.round(this.opacity.getValue())));
      int fillAlpha = Math.max(8, Math.min(255, Math.round(this.opacity.getValue()) / 3));

      Immediate immediate = VertexConsumerProvider.immediate(this.bufferAllocator);
      Matrix4f matrix = event.getMatrixStack().peek().getPositionMatrix();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      VertexConsumer consumer = immediate.getBuffer(BOX_LAYER());

      for (int cx = playerCx - 16; cx <= playerCx + 16; ++cx) {
         for (int cz = playerCz - 16; cz <= playerCz + 16; ++cz) {
            long key = ChunkPos.toLong(cx, cz);
            ChunkLightSnapshot snap = ChunkLightCache.SNAPSHOTS.get(key);
            if (snap == null) continue;
            boolean confirmed = ChunkLightCache.isActivityAlerted(key);
            if (!confirmed && !hasBaseSignal(snap, this.getAlertMinY(), this.getAlertMaxY())) continue;
            float x0 = (float) ((cx << 4) - cameraPos.x);
            float z0 = (float) ((cz << 4) - cameraPos.z);
            int useAlpha = confirmed ? fillAlpha : Math.max(4, fillAlpha / 4);
            drawBoxFaces(consumer, matrix, x0, (float) (64.0 - cameraPos.y), z0,
               x0 + 16.0F, (float) (65.0 - cameraPos.y), z0 + 16.0F, 255, 40, 40, useAlpha);
         }
      }

      immediate.draw(BOX_LAYER());
   }

   private static boolean hasBaseSignal(ChunkLightSnapshot snap, int minY, int maxY) {
      int last = snap.sectionCount + 1;
      for (int i = 1; i < last; ++i) {
         int sectionTopY = (snap.bottomSectionY + i - 1) * 16 + 15;
         if (sectionTopY < minY || sectionTopY >= maxY || snap.sky[i] != LightSectionStatus.ZEROED_PRESENT) continue;
         return true;
      }
      return false;
   }

   private static void drawBoxFaces(VertexConsumer b, Matrix4f m, float x0, float y0, float z0, float x1, float y1, float z1, int r, int g, int bCol, int a) {
      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);

      b.vertex(m, x0, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x0, y0, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x0, y1, z0).color(r, g, bCol, a);

      b.vertex(m, x1, y0, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z0).color(r, g, bCol, a);
      b.vertex(m, x1, y1, z1).color(r, g, bCol, a);
      b.vertex(m, x1, y0, z1).color(r, g, bCol, a);
   }

   private enum CrownState {
      IDLE,
      WAITING_CONFIRMATION,
      COUNTDOWN
   }
}
