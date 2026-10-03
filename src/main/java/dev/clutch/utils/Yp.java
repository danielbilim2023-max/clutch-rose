package dev.clutch.utils;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jetbrains.annotations.NotNull;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class Yp {
   public static final Yp ZERO = new Yp(0.0F, 0.0F, 0.0F, 0.0F);
   public static Yp bottomRight(float radius) {
      Yp result = new Yp(0.0F, 0.0F, radius, 0.0F);
      return result;
   }

   public static Yp all(float radius) {
      return new Yp(radius, radius, radius, radius);
   }

   public static Yp bottomLeft(float radius) {
      return new Yp(0.0F, 0.0F, 0.0F, radius);
   }

   public final float topLeftRadius;
   public final float topRightRadius;
   public final float bottomRightRadius;
   public final float bottomLeftRadius;

   public Yp(float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius) {
      this.topLeftRadius = topLeftRadius;
      this.topRightRadius = topRightRadius;
      this.bottomRightRadius = bottomRightRadius;
      this.bottomLeftRadius = bottomLeftRadius;
   }

   public float bottomRightRadius() {
      int v1 = -1839048210;
      int temp1 = v1 * (v1 + 1);

      temp1 %= 2;

      if (temp1 != 0) {
         }

      return this.bottomRightRadius;
   }

   @NotNull
   @Override
   public String toString() {

      float v1 = this.bottomLeftRadius;
      float v2 = this.bottomRightRadius;
      float v3 = this.topRightRadius;
      float v4 = this.topLeftRadius;
      StringBuilder result = new StringBuilder()
         .append("BorderRadius{topLeftRadius=")
         .append(v4)
         .append(", topRightRadius=")
         .append(v3)
         .append(", bottomRightRadius=")
         .append(v2);

      return result.append(", bottomLeftRadius=").append(v1).append("}").toString();
   }

   public float bottomLeftRadius() {

      return this.bottomLeftRadius;
   }

   public static Yp topLeft(float radius) {
      return new Yp(radius, 0.0F, 0.0F, 0.0F);
   }

   public float topRightRadius() {
      return this.topRightRadius;
   }

   public float topLeftRadius() {
      int v1 = 1979079413;

      return this.topLeftRadius;
   }

   public static Yp right(float topRadius, float bottomRadius) {
      Yp result = new Yp(0.0F, topRadius, bottomRadius, 0.0F);

      return result;
   }

   public static Yp left(float topRadius, float bottomRadius) {
      Yp result = new Yp(topRadius, 0.0F, 0.0F, bottomRadius);
      int v2 = -1643606396;
      return result;
   }

   public static Yp bottom(float leftRadius, float rightRadius) {
      Yp result = new Yp(0.0F, 0.0F, rightRadius, leftRadius);
      return result;
   }

   @Override
   public final int hashCode() {
      return java.util.Objects.hash(this.topLeftRadius, this.topRightRadius, this.bottomRightRadius, this.bottomLeftRadius);
   }

   public static Yp top(float leftRadius, float rightRadius) {
      return new Yp(leftRadius, rightRadius, 0.0F, 0.0F);
   }

   public static Yp topRight(float radius) {
      Yp result = new Yp(0.0F, radius, 0.0F, 0.0F);
      return result;
   }

   
}
