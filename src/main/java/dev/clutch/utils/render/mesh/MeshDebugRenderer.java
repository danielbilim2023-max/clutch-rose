package dev.clutch.utils.render.mesh;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4fStack;

/**
 * Debug draw for the ported mesh engine: bakes one SDF sphere with
 * {@link SdfMeshBaker} and draws it with {@link GpuQuadMesh} in world space, three
 * blocks in front of the camera. Off by default; toggle with {@code .meshdebug}.
 *
 * <p>This is the only caller of the port, and its purpose is to prove the chain end
 * to end (SDF shape -> bake -> quad buffer -> GPU pipeline -> screen).</p>
 */
@Environment(EnvType.CLIENT)
public final class MeshDebugRenderer {
   private static final int COLOR = 0xFF9BE7FF;
   private static final float RADIUS = 0.5F;
   private static final float STEP = 0.05F;
   private static final double DISTANCE = 3.0;

   private static boolean enabled;
   private static MeshData baked;
   private static GpuQuadMesh mesh;

   private MeshDebugRenderer() {
   }

   public static boolean isEnabled() {
      return enabled;
   }

   /** @return the new state. */
   public static boolean toggle() {
      enabled = !enabled;
      return enabled;
   }

   private static void ensureBaked() {
      if (mesh != null) {
         return;
      }
      float pad = RADIUS + STEP * 2.0F;
      MeshData data = SdfMeshBaker.mesh(
         SdfShapes.sphere(0.0F, 0.0F, 0.0F, RADIUS),
         -pad, -pad, -pad, pad, pad, pad, STEP);
      if (data == null || data.triCount <= 0) {
         return;
      }
      baked = data;
      mesh = new GpuQuadMesh("clutch_mesh_debug", GpuQuadMesh.GLOW, data.triCount);
   }

   /**
    * Called from the world overlay pass. The model-view transform is built here from
    * scratch (camera rotation + camera-relative translation) and the ambient
    * model-view stack is neutralised, so this does not depend on whatever state the
    * surrounding renderer happened to leave behind.
    */
   public static void render(Vec3d camera) {
      if (!enabled) {
         return;
      }
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player == null || client.world == null) {
         return;
      }
      ensureBaked();
      if (mesh == null || baked == null) {
         return;
      }

      // GpuQuadMesh draws QUADS with a sequential index buffer, so each triangle is
      // emitted as a quad whose fourth vertex repeats the third (a degenerate second
      // triangle). The sphere therefore keeps its exact baked geometry.
      BufferBuilder builder = mesh.begin();
      float[] pos = baked.pos;
      int[] tris = baked.tris;
      for (int i = 0; i < baked.triCount; i++) {
         int a = tris[i * 3] * 3;
         int b = tris[i * 3 + 1] * 3;
         int c = tris[i * 3 + 2] * 3;
         vertex(builder, pos, a);
         vertex(builder, pos, b);
         vertex(builder, pos, c);
         vertex(builder, pos, c);
      }
      mesh.upload(builder);

      Vec3d eye = client.player.getEyePos();
      Vec3d look = client.player.getRotationVec(1.0F);
      float x = (float) (eye.x + look.x * DISTANCE - camera.x);
      float y = (float) (eye.y + look.y * DISTANCE - camera.y);
      float z = (float) (eye.z + look.z * DISTANCE - camera.z);

      MatrixStack world = new MatrixStack();
      world.multiply(RotationAxis.POSITIVE_X.rotationDegrees(client.gameRenderer.getCamera().getPitch()));
      world.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(client.gameRenderer.getCamera().getYaw() + 180.0F));
      world.translate(x, y, z);

      Matrix4fStack modelView = RenderSystem.getModelViewStack();
      modelView.pushMatrix();
      modelView.identity();
      try {
         mesh.draw(world, 1.0F);
      } finally {
         modelView.popMatrix();
      }
   }

   private static void vertex(BufferBuilder builder, float[] pos, int at) {
      GpuQuadMesh.vertex(builder, pos[at], pos[at + 1], pos[at + 2], COLOR);
   }
}
