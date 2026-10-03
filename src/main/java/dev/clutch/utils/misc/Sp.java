package dev.clutch.utils.misc;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class Sp {
   private static final HashMap<String, String> FORMATS = new HashMap<>();
   public static final Pattern PATTERN = Pattern.compile(
      "\\$\\{(rgba|rgb)\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})(?:,(\\d{1,3}))?\\)}|\\$\\{reset}", 2
   );

   public static String replaceColor(String text, int red, int green, int blue) {
      Matcher result = PATTERN.matcher(text);

      return result.replaceAll(Matcher.quoteReplacement(getColor(red, green, blue)));
   }

   public static String get(String input) {
      if (input != null) {
         boolean result = input.isEmpty();

         if (!result) {
            if (input.indexOf("${") < 0) {
               return input;
            }

            String v1 = input;

            for (Entry v3 : FORMATS.entrySet()) {
               v1 = v1.replace((CharSequence)v3.getKey(), (CharSequence)v3.getValue());
            }

            return v1;
         }
      }

      return input;
   }

   public static String getColor(int red, int green, int blue, int alpha) {
      StringBuilder result = new StringBuilder().append("${rgba(").append(red).append(",");

      result = result.append(green).append(",").append(blue);

      return result.append(",").append(alpha).append(")}").toString();
   }

   public static int overColor(int firstColor, int secondColor, float factorPercent) {

      int result = Up.overCol(firstColor, secondColor, factorPercent);

      return result;
   }

   static {
      FORMATS.put("${black}", Formatting.BLACK.toString());
      FORMATS.put("${dark_blue}", Formatting.DARK_BLUE.toString());
      FORMATS.put("${dark_green}", Formatting.DARK_GREEN.toString());
      FORMATS.put("${dark_aqua}", Formatting.DARK_AQUA.toString());
      FORMATS.put("${dark_red}", Formatting.DARK_RED.toString());
      FORMATS.put("${dark_purple}", Formatting.DARK_PURPLE.toString());
      FORMATS.put("${orange}", Formatting.GOLD.toString());
      FORMATS.put("${gray}", Formatting.GRAY.toString());
      FORMATS.put("${dark_gray}", Formatting.DARK_GRAY.toString());
      FORMATS.put("${blue}", Formatting.BLUE.toString());
      FORMATS.put("${green}", Formatting.GREEN.toString());
      FORMATS.put("${aqua}", Formatting.AQUA.toString());
      FORMATS.put("${red}", Formatting.RED.toString());
      FORMATS.put("${purple}", Formatting.LIGHT_PURPLE.toString());
      FORMATS.put("${yellow}", Formatting.YELLOW.toString());
      FORMATS.put("${white}", Formatting.WHITE.toString());
      FORMATS.put("${bold}", Formatting.BOLD.toString());
      FORMATS.put("${reset}", Formatting.RESET.toString());
   }

   public static String typeRGBA() {
      return "rgba";
   }

   public static String stripForWidth(String text) {
      if (text != null) {

         if (!text.isEmpty()) {
            return removeFormatting(get(text));
         }
      }

      return text;
   }

   public static String getColor(int color) {
      int result = Up.red(color);
      int temp1 = Up.green(color);
      int temp2 = Up.blue(color);

      return getColor(result, temp1, temp2, Up.alpha(color));
   }

   public static String reset() {

      return "${reset}";
   }

   public static String typeRGB() {

      return "rgb";
   }

   public static Text gradient(String message) {
      MutableText v1 = Text.empty();

      int v2 = 0;

      while (true) {
         int v6 = message.length();

         if (v2 >= v6) {
            return v1;
         }

         int v3 = Up.fade(v2);
         v1.append(Text.literal(String.valueOf(message.charAt(v2))).styled(style -> {

            return style.withColor(v3);
         }));
         v2++;
      }
   }

   public static String removeFormatting(String text) {
      if (text != null && !text.isEmpty()) {
         int result = text.indexOf("${");

         return result < 0 ? text : PATTERN.matcher(text).replaceAll("");
      } else {
         return text;
      }
   }

   private static int m1574(int value) {
      return Math.max(0, Math.min(255, value));
   }

   public static String replaceColor(String text, int red, int green, int blue, int alpha) {
      Matcher result = PATTERN.matcher(text);
      String temp1 = Matcher.quoteReplacement(getColor(red, green, blue, alpha));

      return result.replaceAll(temp1);
   }

   public static String getColor(int red, int green, int blue) {
      StringBuilder result = new StringBuilder().append("${rgb(").append(red).append(",");

      return result.append(green).append(",").append(blue).append(")}").toString();
   }

   @Generated
   private Sp() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static Sp.tp parseTag(String text, int index, int defaultColor) {
      if (text == null || index < 0 || index >= text.length() - 1) {
         return null;
      } else if (text.charAt(index) == 36 && text.charAt(index + 1) == 123) {
         Matcher v3 = PATTERN.matcher(text);
         if (v3.find(index) && v3.start() == index) {
            String result = v3.group();
            String temp1 = reset();

            if (result.equalsIgnoreCase(temp1)) {
               return new Sp.tp(defaultColor, v3.end() - index);
            } else {
               String v4 = v3.group(1).toLowerCase();
               int v5 = m1574(Integer.parseInt(v3.group(2)));
               int v6 = m1574(Integer.parseInt(v3.group(3)));

               int v7 = m1574(Integer.parseInt(v3.group(4)));
               int v8 = v4.equals(typeRGBA()) && v3.group(5) != null ? m1574(Integer.parseInt(v3.group(5))) : Up.alpha(defaultColor);
               return new Sp.tp(Up.getColor(v5, v6, v7, v8), v3.end() - index);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Environment(EnvType.CLIENT)
   public static record tp(int color, int length) {
   }
}
