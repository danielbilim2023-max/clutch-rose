package dev.clutch.utils.render;

import dev.clutch.Client;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import dev.clutch.module.impl.player.BlockEntityDebug;
import dev.clutch.module.impl.player.StorageESP;

@Environment(EnvType.CLIENT)
public final class WorldTracerRenderer {
   private static boolean registered;
   private static long lastStatusLog;
   private static long lastErrorLog;

   private WorldTracerRenderer() {
   }

   public static void register() {
      if (registered) return;
      registered = true;
      WorldRenderEvents.END_MAIN.register(WorldTracerRenderer::render);
      System.out.println("[ClutchWorldOverlay] registered stage=END_MAIN");
   }

   private static void render(WorldRenderContext context) {
      MinecraftClient client = MinecraftClient.getInstance();
      MatrixStack matrices = context.matrices();
      if (client.world == null || client.player == null || matrices == null) return;

      Vec3d camera = client.gameRenderer.getCamera().getCameraPos();
      var vertexTransform = Client.getWorldRenderClipTransform(
         RenderSystem.getModelViewMatrix(), matrices.peek().getPositionMatrix());
      Vec3d tracerOrigin = Client.getWorldRenderCrosshairOrigin(0.3F, vertexTransform);
      StorageESP storage = StorageESP.INSTANCE;
      BlockEntityDebug debug = BlockEntityDebug.INSTANCE;
      int storageTargets = 0;
      int debugTargets = 0;
      int lineSegments = 0;
      boolean flushSucceeded = false;
      Render3DUtils renderer = Render3DUtils.frameBegin(matrices);
      try {
         if (storage != null && storage.isEnabled()) {
            try {
               storage.render(matrices, null, camera, tracerOrigin);
               storageTargets = storage.getTargetSnapshot().size();
               if (storage.tracers.getValue() && storage.getFillAlpha() > 0) {
                  for (var pos : storage.getTargetSnapshot()) {
                     if (Math.abs(pos.getX() - camera.x) <= 300.0) lineSegments++;
                  }
               }
            } catch (RuntimeException exception) {
               logError("Storage ESP", exception);
            }
         }

         if (debug != null && debug.isEnabled()) {
            try {
               debug.render(matrices, camera, tracerOrigin);
               debugTargets = debug.getTargetSnapshot().size();
               if (debug.tracers.getValue()) lineSegments += debugTargets;
            } catch (RuntimeException exception) {
               logError("Block Entity Debug", exception);
            }
         }
      } finally {
         try {
            Render3DUtils.frameEnd();
            flushSucceeded = true;
         } catch (RuntimeException exception) {
            logError("world overlay buffer flush", exception);
         }
      }

      long now = System.currentTimeMillis();
      if ((storage != null && storage.isEnabled() || debug != null && debug.isEnabled())
         && now - lastStatusLog >= 10_000L) {
         lastStatusLog = now;
         System.out.println("[ClutchWorldOverlay] stage=END_MAIN storageEnabled=" + enabled(storage)
            + " rawBlockEntities=" + (storage == null ? 0 : storage.getLastScannedBlockEntities())
            + " selectedStorage=" + (storage == null ? 0 : storage.getLastMatchedTargets())
            + " emittedStorage=" + storageTargets
            + " storageTracers=" + (storage != null && storage.tracers.getValue())
            + " blockEntityDebugEnabled=" + enabled(debug) + " emittedDebug=" + debugTargets
            + " tracers=" + (debug != null && debug.tracers.getValue())
            + " lineSegments=" + lineSegments
            + " bufferFlush=" + (flushSucceeded ? "ok" : "failed"));
      }
   }

   private static String enabled(dev.clutch.module.Module module) {
      return Boolean.toString(module != null && module.isEnabled());
   }

   private static void logError(String feature, RuntimeException exception) {
      long now = System.currentTimeMillis();
      if (now - lastErrorLog < 5_000L) return;
      lastErrorLog = now;
      System.err.println("[ClutchWorldOverlay] draw failed for " + feature + ": " + exception);
      exception.printStackTrace();
   }
}
