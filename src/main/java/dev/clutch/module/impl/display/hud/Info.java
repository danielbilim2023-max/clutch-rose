package dev.clutch.module.impl.display.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;

/** Bottom-left coordinate keycaps with a speed readout. */
public class Info extends PillElement {
   private final String[] coords = {"0", "0", "0"};
   private int lastX = Integer.MIN_VALUE;
   private int lastY = Integer.MIN_VALUE;
   private int lastZ = Integer.MIN_VALUE;

   public Info(Vf drag) {
      super("Info", drag);
   }

   @Override
   protected float rounding() {
      return 8.0F;
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      this.updateCoords();
      InterFace interFace = InterFace.getInstance();
      boolean showBps = interFace == null || interFace.showBps.getValue();

      float width = 20.0F + this.axisWidth(0) + 7.0F + this.axisWidth(1) + 7.0F + this.axisWidth(2);
      if (showBps) {
         width += 9.0F + 8.0F + 4.0F
            + HudFonts.BOLD.getWidth(String.format("%.2f", this.bps()), 7.5F)
            + 2.5F + HudFonts.BOLD.getWidth("BPS", 5.0F);
      }
      this.width = (int)Math.ceil(width);
      this.height = 24;

      float viewportWidth = this.mc.getWindow().getScaledWidth();
      float viewportHeight = this.mc.getWindow().getScaledHeight();
      this.x = Math.max(8.0F, Math.min(this.drag.position.x, viewportWidth - this.width - 8.0F));
      this.y = viewportHeight - this.height - 8.0F;
      this.drag.position.x = this.x;
      this.drag.position.y = this.y;

      this.drawPill(context, alpha);
      float center = this.y + 12.0F;
      float cursor = this.x + 10.0F;
      for (int i = 0; i < 3; i++) {
         cursor = this.drawAxis(context, cursor, center, i, alpha);
         if (i < 2) {
            cursor += 7.0F;
         }
      }

      if (showBps) {
         cursor += 9.0F;
         Identifier texture = HudFonts.texture(HudFonts.BPS);
         if (texture != null) {
            vr.texture(texture, cursor, center - 4.0F, 8.0F, 8.0F, HudStyle.text(alpha));
            cursor += 12.0F;
         }
         String speed = String.format("%.2f", this.bps());
         HudFonts.BOLD.draw(speed, cursor, this.textY(7.5F, center), 7.5F, HudStyle.white(alpha));
         cursor += HudFonts.BOLD.getWidth(speed, 7.5F) + 2.5F;
         HudFonts.BOLD.draw("BPS", cursor, this.textY(5.0F, center), 5.0F, HudStyle.dimText(alpha));
      }
   }

   private float drawAxis(DrawContext context, float cursor, float center, int index, float alpha) {
      vr.rect(cursor, center - 6.5F, 13.0F, 13.0F, HudStyle.white(alpha * 0.07F), 3.5F);
      vr.outline(cursor, center - 6.5F, 13.0F, 13.0F, 0.5F, HudStyle.outline(alpha), 3.5F);
      String axis = switch (index) {
         case 0 -> "X";
         case 1 -> "Y";
         default -> "Z";
      };
      int color = this.axisColor(index, alpha);
      float axisWidth = HudFonts.BOLD.getWidth(axis, 6.0F);
      HudFonts.BOLD.draw(axis, cursor + 6.5F - axisWidth / 2.0F,
         this.textY(6.0F, center), 6.0F, color);
      cursor += 17.0F;
      HudFonts.BOLD.draw(this.coords[index], cursor, this.textY(7.5F, center), 7.5F, HudStyle.white(alpha));
      cursor += HudFonts.BOLD.getWidth(this.coords[index], 7.5F);
      return cursor;
   }

   private float axisWidth(int index) {
      String axis = switch (index) {
         case 0 -> "X";
         case 1 -> "Y";
         default -> "Z";
      };
      return 17.0F + HudFonts.BOLD.getWidth(this.coords[index], 7.5F);
   }

   private int axisColor(int index, float alpha) {
      return switch (index) {
         case 0 -> dev.clutch.utils.misc.Up.getColor(255, 100, 108, Math.round(255.0F * alpha));
         case 1 -> dev.clutch.utils.misc.Up.getColor(102, 232, 136, Math.round(255.0F * alpha));
         default -> dev.clutch.utils.misc.Up.getColor(108, 156, 255, Math.round(255.0F * alpha));
      };
   }

   private void updateCoords() {
      if (this.mc.player == null) {
         this.coords[0] = this.coords[1] = this.coords[2] = "0";
         return;
      }
      BlockPos pos = this.mc.player.getBlockPos();
      if (pos.getX() != this.lastX) {
         this.lastX = pos.getX();
         this.coords[0] = Integer.toString(this.lastX);
      }
      if (pos.getY() != this.lastY) {
         this.lastY = pos.getY();
         this.coords[1] = Integer.toString(this.lastY);
      }
      if (pos.getZ() != this.lastZ) {
         this.lastZ = pos.getZ();
         this.coords[2] = Integer.toString(this.lastZ);
      }
   }

   private double bps() {
      if (this.mc.player == null) {
         return 0.0;
      }
      double dx = this.mc.player.getX() - this.mc.player.lastX;
      double dz = this.mc.player.getZ() - this.mc.player.lastZ;
      return Math.sqrt(dx * dx + dz * dz) * 20.0;
   }
}
