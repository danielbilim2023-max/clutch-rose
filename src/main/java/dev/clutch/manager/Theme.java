package dev.clutch.manager;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.theme.xo;
import dev.clutch.utils.animation.satoshi.Animation;
import dev.clutch.utils.animation.satoshi.ep;

@Environment(EnvType.CLIENT)
public enum Theme {
   AKAR(
      "Red",
      new Color(16747403).getRGB(),
      new Color(-1726280692, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(16747403).getRGB()
   ),
   Turquoise(
      "Turquoise",
      new Color(96, 255, 198).getRGB(),
      new Color(-1726797010, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(96, 255, 198).getRGB()
   ),
   Purple(
      "Purple",
      new Color(216, 68, 234).getRGB(),
      new Color(-1725690581, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(216, 68, 234).getRGB()
   ),
   VIOLKA(
      "Violet",
      new Color(10521599).getRGB(),
      new Color(-1726672860, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(10521599).getRGB()
   ),
   White(
      "White",
      new Color(14671839).getRGB(),
      new Color(-1728053248, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(14671839).getRGB()
   ),
   CUSTOM(
      "Custom",
      new Color(246, 124, 180).getRGB(),
      new Color(-1726410208, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(246, 124, 180).getRGB()
   ),
   TOXIS(
      "Toxis",
      new Color(9961355).getRGB(),
      new Color(-1726996979, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(12189579).getRGB()
   ),
   NIGHT(
      "Blue",
      new Color(9151231).getRGB(),
      new Color(-1726867157, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(9151231).getRGB()
   ),
   RAINBOW(
      "Rainbow",
      new Color(255, 80, 180).getRGB(),
      new Color(-1726867157, true).getRGB(),
      Up.getColor(240),
      Up.getColor(160),
      Up.getColor(24, 24, 27),
      new Color(255, 80, 180).getRGB()
   );

   private final String name;
   private final int rect_two;
   private final int client;
   private final int text_dark;
   private final int text;
   private final int rect;
   private final int text_client_c;
   public Animation animation = new ep(300, 1.0);

   public int getText_dark() {
      if (this == CUSTOM) {
         return xo.get().getActive().get(4);
      } else {

         return this.text_dark;
      }
   }

   public int getText_client_c() {
      if (this == CUSTOM) {
         return xo.get().getActive().get(5);
      } else if (this == RAINBOW) {
         return Up.rainbow(10, 0, 0.85F, 1.0F, 1.0F);
      } else {

         return this.text_client_c;
      }
   }

   public int getRect() {
      if (this == CUSTOM) {
         int result = xo.get().getActive().get(1);

         return result;
      } else {
         return this.rect;
      }
   }

   public int getRectTwo() {
      if (this == CUSTOM) {
         dev.clutch.theme.Theme result = xo.get().getActive();
         int temp1 = 7;
         return result.get(temp1);
      } else {
         return this.rect_two;
      }
   }

   public int getClient() {
      if (this == CUSTOM) {
         return xo.get().getActive().get(0);
      } else if (this == RAINBOW) {
         return Up.rainbow(10, 0, 0.85F, 1.0F, 1.0F);
      } else {
         return this.client;
      }
   }

   public String getName() {

      return this.name;
   }

   private Theme(String name, int client, int rect, int text, int text_dark, int rect_two, int text_client_c) {
      this.name = name;
      this.client = client;
      this.rect = rect;
      this.text = text;
      this.text_dark = text_dark;
      this.rect_two = rect_two;
      this.text_client_c = text_client_c;
   }

   public int getText() {
      return this == CUSTOM ? xo.get().getActive().get(3) : this.text;
   }
}
