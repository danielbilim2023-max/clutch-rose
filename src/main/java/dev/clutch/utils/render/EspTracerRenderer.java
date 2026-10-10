package dev.clutch.utils.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Zq;

@Environment(EnvType.CLIENT)
public final class EspTracerRenderer implements IMinecraft {
   private EspTracerRenderer() {
   }

   public static void draw(DrawContext context, Vec3d target, int color, int alpha) {
      Vec3d screen = Zq.worldSpaceToScreenSpace(target);
      if (screen.z <= 0.0D || screen.z >= 1.0D) {
         return;
      }

      double scale = EventItemUse.getWindow().getScaleFactor();
      float endX = (float)(screen.x / scale);
      float endY = EventItemUse.getWindow().getScaledHeight() - (float)(screen.y / scale);
      float startX = EventItemUse.getWindow().getScaledWidth() * 0.5F;
      float startY = EventItemUse.getWindow().getScaledHeight() * 0.72F;
      float dx = endX - startX;
      float dy = endY - startY;
      float length = (float)Math.sqrt(dx * dx + dy * dy);
      if (length < 2.0F) {
         return;
      }

      Matrix3x2fStack matrices = context.getMatrices();
      matrices.pushMatrix();
      matrices.translate(startX, startY);
      matrices.rotate((float)Math.atan2(dy, dx));
      context.fill(0, -1, Math.round(length), 1, Up.replAlpha(color, Math.max(145, alpha)));
      matrices.popMatrix();
   }
}
