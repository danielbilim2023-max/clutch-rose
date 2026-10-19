package dev.clutch.utils.render.mesh;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/** Immutable 3D vector used by the mesh/SDF engine (ported from the Krispy mesh core). */
@Environment(EnvType.CLIENT)
public record Vec3(float x, float y, float z) {
   public static final Vec3 ZERO = new Vec3(0.0F, 0.0F, 0.0F);
   public static final Vec3 UP = new Vec3(0.0F, 1.0F, 0.0F);
   public static final Vec3 FORWARD = new Vec3(0.0F, 0.0F, 1.0F);
   public static final Vec3 LEFT = new Vec3(1.0F, 0.0F, 0.0F);

   public static Vec3 of(float x, float y, float z) {
      return new Vec3(x, y, z);
   }

   public Vec3 add(Vec3 other) {
      return new Vec3(this.x + other.x, this.y + other.y, this.z + other.z);
   }

   public Vec3 add(float dx, float dy, float dz) {
      return new Vec3(this.x + dx, this.y + dy, this.z + dz);
   }

   public Vec3 sub(Vec3 other) {
      return new Vec3(this.x - other.x, this.y - other.y, this.z - other.z);
   }

   public Vec3 mul(float scale) {
      return new Vec3(this.x * scale, this.y * scale, this.z * scale);
   }

   public float dot(Vec3 other) {
      return this.x * other.x + this.y * other.y + this.z * other.z;
   }

   public Vec3 cross(Vec3 other) {
      return new Vec3(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z,
         this.x * other.y - this.y * other.x);
   }

   public float length() {
      return (float) Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public float distance(Vec3 other) {
      return this.sub(other).length();
   }

   public Vec3 normalize() {
      float length = this.length();
      return length < 1.0E-8F ? ZERO : this.mul(1.0F / length);
   }

   public Vec3 lerp(Vec3 other, float amount) {
      return new Vec3(this.x + (other.x - this.x) * amount, this.y + (other.y - this.y) * amount,
         this.z + (other.z - this.z) * amount);
   }

   public Vec3 mirrorX() {
      return new Vec3(-this.x, this.y, this.z);
   }

   public Vec3 rotate(float xDeg, float yDeg, float zDeg) {
      return RotationMatrix3.euler(xDeg, yDeg, zDeg).apply(this);
   }

   public Vec3 rotate(float xDeg, float yDeg, float zDeg, Vec3 pivot) {
      return RotationMatrix3.euler(xDeg, yDeg, zDeg).apply(this.sub(pivot)).add(pivot);
   }
}