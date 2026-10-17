package dev.clutch.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.clutch.Client;
import dev.clutch.module.impl.player.BlockEntityDebug;
import dev.clutch.module.impl.player.StorageESP;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

/**
 * World-space overlay pass. Draws the Storage ESP and Block Entity Debug boxes
 * and tracers in a single batched frame at the end of the world render.
 */
@Environment(EnvType.CLIENT)
public final class WorldTracerRenderer {
   private static boolean registered;

   private WorldTracerRenderer() {
   }

   public static void register() {
      if (registered) return;
      registered = true;
      WorldRenderEvents.END_MAIN.register(WorldTracerRenderer::render);
   }

   private static void render(WorldRenderContext context) {
      MinecraftClient client = MinecraftClient.getInstance();
      MatrixStack matrices = context.matrices();
      if (client.world == null || client.player == null || matrices == null) return;
      Vec3d camera = client.gameRenderer.getCamera().getCameraPos();
      Matrix4f vertexTransform = Client.getWorldRenderClipTransform(
         RenderSystem.getModelViewMatrix(), matrices.peek().getPositionMatrix());
      Vec3d tracerOrigin = Client.getWorldRenderCrosshairOrigin(0.3F, vertexTransform);
      StorageESP storage = StorageESP.INSTANCE;
      BlockEntityDebug debug = BlockEntityDebug.INSTANCE;
      Render3DUtils.frameBegin(matrices);
      try {
         if (storage != null && storage.isEnabled()) {
            try {
               storage.render(matrices, null, camera, tracerOrigin);
            } catch (RuntimeException ignored) {
            }
         }
         if (debug != null && debug.isEnabled()) {
            try {
               debug.render(matrices, camera, tracerOrigin);
            } catch (RuntimeException ignored) {
            }
         }
      } finally {
         try {
            Render3DUtils.frameEnd();
         } catch (RuntimeException ignored) {
         }
      }
   }
}
