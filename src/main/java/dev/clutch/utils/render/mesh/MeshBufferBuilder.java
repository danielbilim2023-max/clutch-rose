package dev.clutch.utils.render.mesh;

import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Growable mesh builder (ported from the Krispy mesh core). Collects vertices
 * with position/normal/UV/colour plus optional per-vertex glow and flat-shade
 * weights, then hands back a compact immutable buffer.
 *
 * <p>Vertices are added through {@link MeshArrays}, quads through
 * {@link MeshArrays#quad}, and {@link MeshArrays#build()} returns {@code null}
 * when nothing was emitted so callers can skip empty draws.</p>
 */
@Environment(EnvType.CLIENT)
public final class MeshBufferBuilder {
   public final float[] pos;
   public final float[] nrm;
   public final float[] uv;
   public final int[] color;
   public final byte[] glow;
   public final float[] flat;
   public final int[] quads;
   public final int triangles;
   /** Reserved for skinning: per-vertex bone weight/blend. */
   public float[] weight;
   public float[] joint;

   MeshBufferBuilder(float[] pos, float[] nrm, float[] uv, int[] color, byte[] glow, float[] flat,
                     int[] quads, int triangles) {
      this.pos = pos;
      this.nrm = nrm;
      this.uv = uv;
      this.color = color;
      this.glow = glow;
      this.flat = flat;
      this.quads = quads;
      this.triangles = triangles;
   }

   public int vertexCount() {
      return this.pos.length / 3;
   }

   public int quadCount() {
      return this.quads.length / 4;
   }

   public boolean glows() {
      return this.glow != null;
   }

   public boolean flatLit() {
      return this.flat != null;
   }

   /** Backing store for {@link MeshBufferBuilder}; grows geometrically. */
   @Environment(EnvType.CLIENT)
   public static final class MeshArrays {
      float[] pos = new float[768];
      float[] nrm = new float[768];
      float[] uv = new float[512];
      int[] color = new int[256];
      byte[] glow = new byte[256];
      float[] flat = new float[256];
      boolean anyGlow;
      boolean anyFlat;
      int verts;
      int[] quads = new int[1024];
      int quadCount;
      int triangles;

      public int vertex(float px, float py, float pz, float nx, float ny, float nz,
                        float u, float v, int argb, boolean glowVertex) {
         return this.vertex(px, py, pz, nx, ny, nz, u, v, argb, glowVertex, 0.0F);
      }

      public int vertex(float px, float py, float pz, float nx, float ny, float nz,
                        float u, float v, int argb, boolean glowVertex, float flatWeight) {
         if (this.verts == this.color.length) {
            int grown = this.verts * 2;
            this.pos = Arrays.copyOf(this.pos, grown * 3);
            this.nrm = Arrays.copyOf(this.nrm, grown * 3);
            this.uv = Arrays.copyOf(this.uv, grown * 2);
            this.color = Arrays.copyOf(this.color, grown);
            this.glow = Arrays.copyOf(this.glow, grown);
            this.flat = Arrays.copyOf(this.flat, grown);
         }

         int index = this.verts;
         this.verts++;
         this.pos[index * 3] = px;
         this.pos[index * 3 + 1] = py;
         this.pos[index * 3 + 2] = pz;
         this.nrm[index * 3] = nx;
         this.nrm[index * 3 + 1] = ny;
         this.nrm[index * 3 + 2] = nz;
         this.uv[index * 2] = u;
         this.uv[index * 2 + 1] = v;
         this.color[index] = argb;
         this.glow[index] = (byte) (glowVertex ? 1 : 0);
         this.flat[index] = flatWeight;
         this.anyGlow |= glowVertex;
         this.anyFlat |= flatWeight > 0.0F;
         return index;
      }

      public void quad(int a, int b, int c, int d, int triangleCount) {
         if (this.quadCount * 4 + 4 > this.quads.length) {
            this.quads = Arrays.copyOf(this.quads, this.quads.length * 2);
         }

         this.quads[this.quadCount * 4] = a;
         this.quads[this.quadCount * 4 + 1] = b;
         this.quads[this.quadCount * 4 + 2] = c;
         this.quads[this.quadCount * 4 + 3] = d;
         this.quadCount++;
         this.triangles += triangleCount;
      }

      public MeshBufferBuilder build() {
         if (this.verts == 0 || this.quadCount == 0) return null;
         return new MeshBufferBuilder(
            Arrays.copyOf(this.pos, this.verts * 3),
            Arrays.copyOf(this.nrm, this.verts * 3),
            Arrays.copyOf(this.uv, this.verts * 2),
            Arrays.copyOf(this.color, this.verts),
            this.anyGlow ? Arrays.copyOf(this.glow, this.verts) : null,
            this.anyFlat ? Arrays.copyOf(this.flat, this.verts) : null,
            Arrays.copyOf(this.quads, this.quadCount * 4),
            this.triangles
         );
      }
   }
}
