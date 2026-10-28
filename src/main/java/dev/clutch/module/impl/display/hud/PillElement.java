package dev.clutch.module.impl.display.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.render.vr;

/** Pill-shaped glass panel with the icon/text separators used by the display pack. */
public abstract class PillElement extends HudElement {
   protected PillElement(String name, dev.clutch.utils.misc.Vf drag) {
      super(name, drag);
   }

   protected float rounding() {
      return 8.0F;
   }

   protected void drawPill(DrawContext context, float alpha) {
      float radius = this.rounding();
      int background = HudStyle.background(alpha, moduleBackgroundAlpha());
      vr.blur(this.x, this.y, this.width, this.height, 1.0F, radius, background);
      vr.rect(this.x, this.y, this.width, this.height, background, radius);
      vr.outline(this.x, this.y, this.width, this.height, 0.6F, HudStyle.outline(alpha), radius);
      vr.rect(this.x + radius * 0.8F, this.y + 0.8F, this.width - radius * 1.6F, 0.8F,
         HudStyle.white(alpha * 0.10F), 0.4F);
   }

   protected static int moduleBackgroundAlpha() {
      InterFace interFace = InterFace.getInstance();
      return interFace == null ? 190 : Math.round(interFace.backgroundAlpha.getValue());
   }

   protected float dotBlockWidth() {
      return 9.0F;
   }

   protected float drawDot(DrawContext context, float cursor, float centerY, float alpha) {
      vr.rect(cursor + 2.0F, centerY - 1.0F, 2.0F, 2.0F, HudStyle.dot(alpha), 1.0F);
      return cursor + this.dotBlockWidth();
   }

   protected float textY(float size, float centerY) {
      return HudStyle.textY(HudFonts.BOLD, size, centerY);
   }

   protected float segmentWidth(String icon, String value, String unit) {
      float width = HudFonts.iconWidth(icon, HudFonts.ICON) + 4.0F + HudFonts.BOLD.getWidth(value, HudFonts.TEXT);
      if (unit != null) {
         width += 1.5F + HudFonts.BOLD.getWidth(unit, HudFonts.UNIT);
      }
      return width;
   }

   protected float drawSegment(DrawContext context, float cursor, float centerY,
                               String icon, String value, String unit, float alpha) {
      float iconSize = HudFonts.ICON;
      cursor = HudFonts.drawIcon(context, icon, cursor, centerY, iconSize, HudStyle.accent(alpha)) + 4.0F;
      HudFonts.BOLD.draw(value, cursor, this.textY(HudFonts.TEXT, centerY), HudFonts.TEXT, HudStyle.text(alpha));
      cursor += HudFonts.BOLD.getWidth(value, HudFonts.TEXT);
      if (unit != null) {
         HudFonts.BOLD.draw(unit, cursor + 1.5F, this.textY(HudFonts.UNIT, centerY), HudFonts.UNIT, HudStyle.accent(alpha));
         cursor += 1.5F + HudFonts.BOLD.getWidth(unit, HudFonts.UNIT);
      }
      return cursor;
   }

   protected void drawHeader(DrawContext context, String icon, String title, float alpha) {
      float center = this.y + 14.0F;
      float cursor = this.x + 10.0F;
      cursor = HudFonts.drawIcon(context, icon, cursor, center, HudFonts.HEADER_ICON, HudStyle.text(alpha));
      cursor = this.drawDot(context, cursor, center, alpha);
      HudFonts.BOLD.draw(title, cursor, this.textY(HudFonts.TEXT, center), HudFonts.TEXT, HudStyle.text(alpha));
   }

   protected static void drawItem(DrawContext context, ItemStack stack, float x, float y, float size) {
      HudItemQueue.item(stack, x, y, size);
   }
}
