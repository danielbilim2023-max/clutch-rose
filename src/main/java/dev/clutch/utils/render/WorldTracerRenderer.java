package dev.clutch.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.clutch.Client;
import dev.clutch.module.impl.player.BlockEntityDebug;
import dev.clutch.module.impl.player.StorageESP;
import dev.clutch.module.impl.donut.AreaAnomalySignal;
import dev.clutch.module.impl.donut.HoleESP;
import dev.clutch.module.impl.donut.LightFinder;
import dev.clutch.module.impl.donut.NetheriteFinder;
import dev.clutch.module.impl.donut.SpawnerProtect;
import dev.clutch.module.impl.donut.SchematicBuilder;
import dev.clutch.utils.render.mesh.MeshDebugRenderer;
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
 *
 * <p>The Light Finder also draws at {@code END_MAIN}: the last hook inside
 * {@code WorldRenderer.render}, which runs after terrain, water/lava and entities,
 * so it is the topmost world layer. {@code GameRenderer.renderWorld} then calls
 * {@code renderHand} (bytecode offset 624, after the world render at 502), so the
 * first-person hand and held item are painted over it Ã¢â‚¬â€ top layer, except the
 * player.</p>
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
      LightFinder lightFinder = LightFinder.INSTANCE;
      if (MeshDebugRenderer.isEnabled()) {
         try {
            MeshDebugRenderer.render(camera);
         } catch (RuntimeException ignored) {
         }
      }
      if (lightFinder != null && lightFinder.isEnabled()) {
         try {
            lightFinder.render(matrices, camera);
         } catch (RuntimeException ignored) {
         }
      }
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
         SpawnerProtect spawnerProtect = SpawnerProtect.INSTANCE;
         if (spawnerProtect != null && spawnerProtect.isEnabled()) {
            try {
               spawnerProtect.render(matrices, camera);
            } catch (RuntimeException ignored) {
            }
         }
         NetheriteFinder netherite = NetheriteFinder.INSTANCE;
         if (netherite != null && netherite.isEnabled()) {
            try {
               netherite.render(matrices, camera);
            } catch (RuntimeException ignored) {
            }
         }
         HoleESP holeEsp = HoleESP.INSTANCE;
         if (holeEsp != null && holeEsp.isEnabled()) {
            try {
               holeEsp.render(matrices, camera);
            } catch (RuntimeException ignored) {
            }
         }
         AreaAnomalySignal areaAnomaly = AreaAnomalySignal.INSTANCE;
         if (areaAnomaly != null && areaAnomaly.isEnabled()) {
            try {
               areaAnomaly.render(matrices, camera);
            } catch (RuntimeException ignored) {
            }
         }
         SchematicBuilder schematicBuilder = SchematicBuilder.INSTANCE;
         if (schematicBuilder != null && schematicBuilder.isEnabled()) {
            try {
               schematicBuilder.render(matrices, camera);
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
