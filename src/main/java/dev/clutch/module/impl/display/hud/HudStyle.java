package dev.clutch.module.impl.display.hud;

import dev.clutch.utils.misc.Up;
import dev.clutch.utils.system.Yt;

/** Shared palette, easing and text-metric helpers for the display elements. */
public final class HudStyle {
   private HudStyle() {
   }

   public static float easeOutCubic(float value) {
      float inverse = 1.0F - Math.max(0.0F, Math.min(1.0F, value));
      return 1.0F - inverse * inverse * inverse;
   }

   public static float easeOutBack(float value) {
      float t = Math.max(0.0F, Math.min(1.0F, value));
      float c1 = 1.3F;
      float c3 = c1 + 1.0F;
      float d = t - 1.0F;
      return 1.0F + c3 * d * d * d + c1 * d * d;
   }

   public static float approach(float current, float target, float amount) {
      return current + (target - current) * Math.max(0.0F, Math.min(1.0F, amount));
   }

   public static int accent(float alpha) {
      return Up.replAlpha(Up.client(), alpha);
   }

   public static int text(float alpha) {
      return Up.getColor(236, 238, 245, Math.round(255.0F * alpha));
   }

   public static int dimText(float alpha) {
      return Up.getColor(150, 152, 165, Math.round(255.0F * alpha));
   }

   public static int dot(float alpha) {
      return Up.getColor(255, 255, 255, Math.round(70.0F * alpha));
   }

   public static int outline(float alpha) {
      return Up.getColor(255, 255, 255, Math.round(20.0F * alpha));
   }

   public static int background(float alpha, int backgroundAlpha) {
      return Up.getColor(11, 12, 18, Math.round(backgroundAlpha * alpha));
   }

   public static int badgeBackground(float alpha) {
      return Up.getColor(255, 255, 255, Math.round(22.0F * alpha));
   }

   public static int badgeText(float alpha) {
      return Up.getColor(225, 227, 235, Math.round(255.0F * alpha));
   }

   public static int white(float alpha) {
      return Up.getColor(255, 255, 255, Math.round(255.0F * alpha));
   }

   public static float textY(Yt font, float size, float centerY) {
      return centerY - font.getHeight(size) * 0.5F + 0.7F;
   }

   public static float glyphY(Yt font, float size, float centerY) {
      return textY(font, size, centerY);
   }
}
