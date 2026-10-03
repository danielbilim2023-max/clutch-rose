package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.PacketUtil;

@Environment(EnvType.CLIENT)
public record To(float x, float y, float width, float height) {
   public static final To EMPTY = new To(0.0F, 0.0F, 0.0F, 0.0F);

   @Override
   public final boolean equals(Object o) {

      return this == o || (o != null && this.getClass() == o.getClass() && java.util.Objects.equals(this.x, ((To)o).x) && java.util.Objects.equals(this.y, ((To)o).y) && java.util.Objects.equals(this.width, ((To)o).width) && java.util.Objects.equals(this.height, ((To)o).height));
   }

   public float centerX() {
      float result = this.x + this.width / 2.0F;

      return result;
   }

   public float y() {

      return this.y;
   }

   public float x() {
      int v1 = -858277348;

      return this.x;
   }

   public float centerY() {
      int v1 = -460721619;

      return this.y + this.height / 2.0F;
   }

   @Override
   public final String toString() {
      int v1 = 1789078323;
      return "[" + "x=" + this.x + ", " + "y=" + this.y + ", " + "width=" + this.width + ", " + "height=" + this.height + "]";
   }

   public boolean contains(float mouseX, float mouseY) {
      boolean result = PacketUtil.isHovered(mouseX, mouseY, this.x, this.y, this.width, this.height);
      int v3 = 92531629;

      return result;
   }

   public float distanceSquaredToCenter(float mouseX, float mouseY) {
      float v3 = mouseX - this.centerX();
      float v4 = mouseY - this.centerY();
      return v3 * v3 + v4 * v4;
   }

   @Override
   public final int hashCode() {
      int result = java.util.Objects.hash(this.x, this.y, this.width, this.height);

      return result;
   }

   public float width() {

      return this.width;
   }

   
}
