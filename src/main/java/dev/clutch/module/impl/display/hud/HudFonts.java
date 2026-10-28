package dev.clutch.module.impl.display.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import dev.clutch.module.Category;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Yt;

/** Exact glyphs and metrics from the display pack, ported without rescaling. */
public final class HudFonts {
   public static final Yt BOLD = Hu.phobia_bold;
   public static final Yt ICONS = Hu.phobia_icons;

   public static final String USER = "\ue012";
   public static final String FPS = "\ue003";
   public static final String PING = "3";
   public static final String TIME = "J";
   public static final String TPS = "n";
   public static final String INFO = "\ue00b";
   public static final String COORDS = "A";
   public static final String BPS = "E";
   public static final String EFFECTS = "\ue00e";
   public static final String COOLDOWN = "i";
   public static final String HOTKEY = "D";
   public static final String BELL = "M";
   public static final String CONFIG = "\ue00a";
   public static final String CAT_OTHER = "T";
   public static final String CAT_COMBAT = "\ue002";
   public static final String CAT_MOVEMENT = "C";
   public static final String CAT_PLAYER = "Y";
   public static final String CAT_RENDER = "a";

   public static final float TEXT = 7.5F;
   public static final float UNIT = 5.0F;
   public static final float BADGE = 5.0F;
   public static final float ICON = 6.5F;
   public static final float HEADER_ICON = 7.0F;

   private HudFonts() {
   }

   public static float iconWidth(String glyph, float targetWidth) {
      return ICONS.getWidth(glyph, iconSize(glyph, targetWidth));
   }

   public static Identifier texture(String glyph) {
      return iconTexture(glyph);
   }

   /** The icon glyphs are 0.875 em wide; scale so the visible icon is exactly the requested size. */
   public static float iconSize(String glyph, float targetWidth) {
      return targetWidth / 0.875F;
   }

   public static float iconY(float size, float centerY) {
      return centerY - ICONS.getHeight(size) * 0.5F + 0.7F;
   }

   public static float drawIcon(DrawContext context, String glyph, float x, float centerY, float targetWidth, int color) {
      float size = iconSize(glyph, targetWidth);
      Identifier texture = iconTexture(glyph);
      if (texture != null) {
         vr.texture(texture, x, centerY - size * 0.5F, size, size, color);
         return x + size;
      }
      ICONS.draw(glyph, x, iconY(size, centerY), size, color);
      return x + ICONS.getWidth(glyph, size);
   }

   private static Identifier iconTexture(String glyph) {
      if (USER.equals(glyph)) return Identifier.of("client", "icons/hud_user.png");
      if (FPS.equals(glyph)) return Identifier.of("client", "icons/hud_fps.png");
      if (PING.equals(glyph)) return Identifier.of("client", "icons/hud_ping.png");
      if (TIME.equals(glyph)) return Identifier.of("client", "icons/hud_time.png");
      if (TPS.equals(glyph)) return Identifier.of("client", "icons/hud_tps.png");
      if (INFO.equals(glyph)) return Identifier.of("client", "icons/hud_info.png");
      if (COORDS.equals(glyph)) return Identifier.of("client", "icons/hud_coords.png");
      if (BPS.equals(glyph)) return Identifier.of("client", "icons/hud_bps.png");
      return null;
   }

   public static String categoryIcon(Category category) {
      return switch (category) {
         case COMBAT -> CAT_COMBAT;
         case MOVEMENT -> CAT_MOVEMENT;
         case PLAYER -> CAT_PLAYER;
         case RENDER -> CAT_RENDER;
         default -> CAT_OTHER;
      };
   }
}
