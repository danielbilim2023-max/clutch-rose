package dev.clutch.utils.render.mesh;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/** Raw mesh payload: interleaved positions plus an index buffer. */
@Environment(EnvType.CLIENT)
public final class MeshData {
   public final float[] pos;
   public final int vertexCount;
   public final int[] tris;
   public final int triCount;

   public MeshData(float[] positions, int vertexCount, int[] triangles, int triangleCount) {
      this.pos = positions;
      this.vertexCount = vertexCount;
      this.tris = triangles;
      this.triCount = triangleCount;
   }
}