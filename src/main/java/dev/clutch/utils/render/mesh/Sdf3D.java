/**
 * Ported verbatim from the Krispy mesh core (krispy.feature.Sdf3D).
 * Maths, constants and field layout are unchanged. Only the package changed, the
 * unused krispy import stubs were dropped, and this header was added.
 * Local/field names are the decompiler's synthetic ones.
 */
package dev.clutch.utils.render.mesh;

import java.util.function.UnaryOperator;
import dev.clutch.utils.render.mesh.SdfShapes.MirroredSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.RotatedSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.RoughenedSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.ExpandedSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.ScaledSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.ShellSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.TranslatedSdf3D;
import dev.clutch.utils.render.mesh.SdfShapes.TwistedSdf3D;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public abstract class Sdf3D {
   static final float FAR = 100000.0F;
   float minX = -100000.0F;
   float minY = -100000.0F;
   float minZ = -100000.0F;
   float maxX = 100000.0F;
   float maxY = 100000.0F;
   float maxZ = 100000.0F;
   SurfacePaint paint;

   protected Sdf3D() {
   }

   public abstract float distance(float var1, float var2, float var3);

   float distance(float var1, float var2, float var3, float var4) {
      return this.distance(var1, var2, var3);
   }

   float shade(float var1, float var2, float var3, SurfaceMaterialSample var4) {
      float var5 = this.distance(var1, var2, var3);
      SurfacePaint.DEFAULT.apply(var1, var2, var3, var4);
      return var5;
   }

   public final float sample(float var1, float var2, float var3, SurfaceMaterialSample var4) {
      if (this.paint != null) {
         float var5 = this.distance(var1, var2, var3);
         this.paint.apply(var1, var2, var3, var4);
         return var5;
      } else {
         return this.shade(var1, var2, var3, var4);
      }
   }

   protected final void bounds(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.minX = Math.min(var1, var4);
      this.minY = Math.min(var2, var5);
      this.minZ = Math.min(var3, var6);
      this.maxX = Math.max(var1, var4);
      this.maxY = Math.max(var2, var5);
      this.maxZ = Math.max(var3, var6);
   }

   final void boundsOf(Sdf3D var1, float var2) {
      if (!var1.bounded()) {
         this.minX = this.minY = this.minZ = -100000.0F;
         this.maxX = this.maxY = this.maxZ = 100000.0F;
      } else {
         this.bounds(var1.minX - var2, var1.minY - var2, var1.minZ - var2, var1.maxX + var2, var1.maxY + var2, var1.maxZ + var2);
      }
   }

   public final boolean bounded() {
      return ((this.maxX - this.minX < 100000.0F
            && this.maxY - this.minY < 100000.0F
            && this.maxZ - this.minZ < 100000.0F));
   }

   public final float minX() {
      return this.minX;
   }

   public final float minY() {
      return this.minY;
   }

   public final float minZ() {
      return this.minZ;
   }

   public final float maxX() {
      return this.maxX;
   }

   public final float maxY() {
      return this.maxY;
   }

   public final float maxZ() {
      return this.maxZ;
   }

   Sdf3D prune(float var1, float var2, float var3, float var4, float var5, float var6) {
      return this;
   }

   Sdf3D map(UnaryOperator<Sdf3D> var1) {
      return var1.apply(this);
   }

   final Sdf3D inherit(Sdf3D var1) {
      if (var1.paint != null && this.paint == null) {
         this.paint = var1.paint;
      }

      return this;
   }

   final float boxGap(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = Math.max(0.0F, Math.max(this.minX - var4, var1 - this.maxX));
      float var8 = Math.max(0.0F, Math.max(this.minY - var5, var2 - this.maxY));
      float var9 = Math.max(0.0F, Math.max(this.minZ - var6, var3 - this.maxZ));
      return (float)Math.sqrt((double)(var7 * var7 + var8 * var8 + var9 * var9));
   }

   final float boundDistance(float var1, float var2, float var3) {
      float var4 = var1 < this.minX ? this.minX - var1 : (var1 > this.maxX ? var1 - this.maxX : 0.0F);
      float var5 = var2 < this.minY ? this.minY - var2 : (var2 > this.maxY ? var2 - this.maxY : 0.0F);
      float var6 = var3 < this.minZ ? this.minZ - var3 : (var3 > this.maxZ ? var3 - this.maxZ : 0.0F);
      return (float)Math.sqrt((double)(var4 * var4 + var5 * var5 + var6 * var6));
   }

   public Sdf3D color(int var1) {
      this.paint = SurfacePaint.of(var1);
      return this;
   }

   public Sdf3D paint(SurfacePaint var1) {
      this.paint = var1;
      return this;
   }

   public Sdf3D move(float var1, float var2, float var3) {
      return new TranslatedSdf3D(this, var1, var2, var3);
   }

   public Sdf3D rotate(float var1, float var2, float var3) {
      return this.rotate(
         var1,
         var2,
         var3,
         0.0F,
         0.0F,
         0.0F
      );
   }

   public Sdf3D rotate(float var1, float var2, float var3, float var4, float var5, float var6) {
      return new RotatedSdf3D(this, RotationMatrix3.euler(var1, var2, var3), var4, var5, var6);
   }

   public Sdf3D rotateAxis(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      return new RotatedSdf3D(this, RotationMatrix3.about(var1, var2, var3, var4), var5, var6, var7);
   }

   public Sdf3D scale(float var1) {
      return this.scale(
         var1, 0.0F, 0.0F, 0.0F
      );
   }

   public Sdf3D scale(float var1, float var2, float var3, float var4) {
      return new ScaledSdf3D(this, var1, var2, var3, var4);
   }

   public Sdf3D mirrorX() {
      return new MirroredSdf3D(this, true);
   }

   public Sdf3D mirrored() {
      return new MirroredSdf3D(this, false);
   }

   public Sdf3D inflate(float var1) {
      return new ExpandedSdf3D(this, var1);
   }

   public Sdf3D shell(float var1) {
      return new ShellSdf3D(this, var1);
   }

   public Sdf3D roughen(float var1, float var2) {
      return new RoughenedSdf3D(this, var1, var2);
   }

   public Sdf3D twist(float var1, float var2, float var3) {
      return new TwistedSdf3D(this, var1, var2, var3);
   }

   public Sdf3D union(Sdf3D... var1) {
      return SdfShapes.union(this.prepend(var1));
   }

   public Sdf3D blend(float var1, Sdf3D... var2) {
      return SdfShapes.blend(var1, this.prepend(var2));
   }

   public Sdf3D subtract(Sdf3D var1) {
      return SdfShapes.subtract(this, var1);
   }

   public Sdf3D subtract(float var1, Sdf3D var2) {
      return SdfShapes.subtract(var1, this, var2);
   }

   public Sdf3D intersect(Sdf3D var1) {
      return SdfShapes.intersect(this, var1);
   }

   public Sdf3D intersect(float var1, Sdf3D var2) {
      return SdfShapes.intersect(var1, this, var2);
   }

   private Sdf3D[] prepend(Sdf3D[] var1) {
      Sdf3D[] var2 = new Sdf3D[var1.length + (1)];
      var2[0] = this;
      System.arraycopy(var1, 0, var2, 1, var1.length);
      return var2;
   }
}
