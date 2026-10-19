package dev.clutch.module.impl.donut;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
import net.minecraft.world.chunk.light.LightStorage;
import dev.clutch.mixin.ChunkLightProviderAccessor;
import dev.clutch.mixin.ChunkToNibbleArrayMapAccessor;
import dev.clutch.mixin.LightStorageAccessor;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.render.mesh.CachedQuadMesh;

/**
 * Renders every block-light section straight out of the lighting engine's storage.
 *
 * <p>Walks the block-light {@code Long2ObjectOpenHashMap<ChunkNibbleArray>} (reached
 * through the three light-storage accessors) and, for every block with a non-zero
 * light level and world Y &lt; 0, draws a filled box tinted by brightness, in the same
 * storage overlay layer as Clutch's other world boxes.</p>
 *
 * <p><b>Performance.</b> The geometry only changes when chunks load or light updates,
 * so it is not rebuilt per frame. A throttled rescan packs the visible boxes, and the
 * resulting quads are baked once into a persistent GPU buffer
 * ({@link CachedQuadMesh}) that is re-drawn with a single pass. Per-frame cost is one
 * draw call; the light engine is walked at most a few times a second instead of every
 * frame. The faces, vertex order, colours, blend, cull and depth state are the storage
 * overlay's, so the result looks the same as the immediate-mode pass.</p>
 *
 * <p>Only blocks with world Y &lt; 0 are drawn, matching the source module.</p>
 */
@ModuleAnnotation(name = "Light Finder", category = Category.PLAYER, desc = "Renders all light sections for base finding")
@Environment(EnvType.CLIENT)
public class LightFinder extends Module {
   private static final float ALPHA = 0.3F;
   private static final float BLUE = 0.2F;
   /** Full rescan cadence; also covers in-section light changes that don't alter the section count. */
   private static final long REFRESH_MS = 1500L;
   /** Floor between rebuilds so fast chunk streaming can't rebuild every frame. */
   private static final long MIN_INTERVAL_MS = 250L;

   public static LightFinder INSTANCE;

   private final CachedQuadMesh mesh = new CachedQuadMesh("clutch_light_finder");
   /** Packed boxes: x, y, z, argb per entry. */
   private int[] boxes = new int[0];
   private int boxCount;
   private double originX;
   private double originY;
   private double originZ;
   private boolean built;
   private int lastSections = -1;
   private long lastBuild;

   public LightFinder() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onDisable() {
      this.mesh.close();
      this.built = false;
      this.lastSections = -1;
      this.boxCount = 0;
   }

   public void render(MatrixStack matrices, Vec3d camera) {
      if (EventItemUse.world == null || EventItemUse.player == null) {
         return;
      }

      try {
         Long2ObjectOpenHashMap<ChunkNibbleArray> arrays = this.blockLightArrays();
         if (arrays == null) {
            return;
         }

         long now = System.currentTimeMillis();
         int sections = arrays.size();
         boolean stale = !this.built || sections != this.lastSections || now - this.lastBuild >= REFRESH_MS;
         if (stale && now - this.lastBuild >= MIN_INTERVAL_MS) {
            // Advance the clock before rebuilding: if a rebuild ever throws, it must not
            // retry on every frame, which would turn a one-off failure into stutter.
            this.lastBuild = now;
            this.rebuild(arrays, camera);
            this.built = true;
            this.lastSections = sections;
         }

         if (this.boxCount > 0) {
            this.drawMesh(matrices, camera);
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   private Long2ObjectOpenHashMap<ChunkNibbleArray> blockLightArrays() {
      LightStorage<?> storage = ((ChunkLightProviderAccessor)
         EventItemUse.world.getLightingProvider().get(LightType.BLOCK)).clutch$lightStorage();
      ChunkToNibbleArrayMap<?> sectionMap = ((LightStorageAccessor) storage).clutch$storage();
      return ((ChunkToNibbleArrayMapAccessor) sectionMap).clutch$arrays();
   }

   /** Rescans the light storage and bakes the box geometry into the GPU buffer. */
   private void rebuild(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays, Vec3d camera) {
      int[] out = this.boxes;
      int n = 0;

      ObjectIterator<Entry<ChunkNibbleArray>> iterator = arrays.long2ObjectEntrySet().iterator();
      while (iterator.hasNext()) {
         Entry<ChunkNibbleArray> entry = iterator.next();
         ChunkNibbleArray array = entry.getValue();
         if (array == null || array.isArrayUninitialized()) {
            continue;
         }

         ChunkSectionPos sectionPos = ChunkSectionPos.from(entry.getLongKey());
         int minY = sectionPos.getMinY();
         // Every block in this section has world Y >= minY, so nothing can pass the y < 0 filter.
         if (minY >= 0) {
            continue;
         }
         int minX = sectionPos.getMinX();
         int minZ = sectionPos.getMinZ();
         // worldY = minY + y < 0  =>  y < -minY.
         int yMax = Math.min(16, -minY);

         for (int x = 0; x < 16; x++) {
            for (int y = 0; y < yMax; y++) {
               int worldY = minY + y;
               for (int z = 0; z < 16; z++) {
                  int lightLevel = array.get(x, y, z);
                  if (lightLevel == 0) {
                     continue;
                  }
                  if ((n + 1) * 4 > out.length) {
                     out = Arrays.copyOf(out, Math.max(64, out.length * 2));
                  }
                  int at = n * 4;
                  out[at] = minX + x;
                  out[at + 1] = worldY;
                  out[at + 2] = minZ + z;
                  out[at + 3] = argb(lightLevel / 15.0F);
                  n++;
               }
            }
         }
      }

      this.boxes = out;
      this.boxCount = n;
      this.originX = camera.x;
      this.originY = camera.y;
      this.originZ = camera.z;
      if (n == 0) {
         return;
      }

      // Vertices are baked relative to the build-time camera so the floats stay small;
      // the per-frame model matrix re-applies the camera offset.
      BufferBuilder builder = this.mesh.begin(n * 6);
      float ox = (float) this.originX;
      float oy = (float) this.originY;
      float oz = (float) this.originZ;
      for (int i = 0; i < n; i++) {
         int at = i * 4;
         float x1 = out[at] - ox;
         float y1 = out[at + 1] - oy;
         float z1 = out[at + 2] - oz;
         emitBox(builder, x1, y1, z1, x1 + 1.0F, y1 + 1.0F, z1 + 1.0F, out[at + 3]);
      }
      this.mesh.upload(builder);
   }

   /**
    * The camera view lives on {@code RenderSystem.getModelViewStack()} at this hook
    * (clip = projection x modelView x model), so it must be left alone; the vertex
    * stage supplies the model transform, which only re-applies the camera offset the
    * bake removed.
    */
   private void drawMesh(MatrixStack matrices, Vec3d camera) {
      matrices.push();
      matrices.translate(this.originX - camera.x, this.originY - camera.y, this.originZ - camera.z);
      try {
         this.mesh.draw(matrices, 1.0F);
      } finally {
         matrices.pop();
      }
   }

   /**
    * Filled box, six faces in the same order and winding as
    * {@code Render3DUtils.renderFilledBox(skipFaces = 0)}.
    */
   private static void emitBox(BufferBuilder b, float x1, float y1, float z1,
                               float x2, float y2, float z2, int argb) {
      // down
      b.vertex(x1, y1, z1).color(argb);
      b.vertex(x2, y1, z1).color(argb);
      b.vertex(x2, y1, z2).color(argb);
      b.vertex(x1, y1, z2).color(argb);
      // up
      b.vertex(x1, y2, z1).color(argb);
      b.vertex(x1, y2, z2).color(argb);
      b.vertex(x2, y2, z2).color(argb);
      b.vertex(x2, y2, z1).color(argb);
      // north
      b.vertex(x1, y1, z1).color(argb);
      b.vertex(x1, y2, z1).color(argb);
      b.vertex(x2, y2, z1).color(argb);
      b.vertex(x2, y1, z1).color(argb);
      // south
      b.vertex(x2, y1, z2).color(argb);
      b.vertex(x2, y2, z2).color(argb);
      b.vertex(x1, y2, z2).color(argb);
      b.vertex(x1, y1, z2).color(argb);
      // west
      b.vertex(x1, y1, z2).color(argb);
      b.vertex(x1, y2, z2).color(argb);
      b.vertex(x1, y2, z1).color(argb);
      b.vertex(x1, y1, z1).color(argb);
      // east
      b.vertex(x2, y1, z1).color(argb);
      b.vertex(x2, y2, z1).color(argb);
      b.vertex(x2, y2, z2).color(argb);
      b.vertex(x2, y1, z2).color(argb);
   }

   /** Mirrors the source {@code ColorValue(brightness, brightness, 0.2F, 0.3F)}. */
   private static int argb(float brightness) {
      int r = (int) (brightness * 255.0F) & 0xFF;
      int b = (int) (BLUE * 255.0F) & 0xFF;
      int a = (int) (ALPHA * 255.0F) & 0xFF;
      return (a << 24) | (r << 16) | (r << 8) | b;
   }
}
