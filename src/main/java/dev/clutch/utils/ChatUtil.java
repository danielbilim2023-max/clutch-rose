package dev.clutch.utils;

import java.awt.Color;
import java.io.PrintStream;
import java.util.function.UnaryOperator;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public final class ChatUtil implements IMinecraft {
   public static Text solidText(String text, int color) {
      TextColor v2 = TextColor.fromRgb(color);
      MutableText result = Text.literal(text);
      UnaryOperator<Style> temp1 = style -> {
         Style var10000x = style.withColor(v2);

         return var10000x;
      };
      int v3 = 349504854;
      int v4 = 615081413;

      return result.styled(temp1);
   }

   public static Text gradientText(String text, Color start, Color end) {
      MutableText v3 = Text.empty();
      int v4 = text.length();

      for (int v5 = 0; v5 < v4; v5++) {
         float v6 = (float)v5 / (float)(v4 - 1);
         int v7 = (int)((float)start.getRed() * (1.0F - v6) + (float)end.getRed() * v6);
         int v8 = (int)((float)start.getGreen() * (1.0F - v6) + (float)end.getGreen() * v6);
         float result = (float)start.getBlue();

         int v15 = (int)(result * (1.0F - v6) + (float)end.getBlue() * v6);

         int v9 = v15;
         int v16 = v7 << 16;

         TextColor v10 = TextColor.fromRgb(v16 | v8 << 8 | v9);
         MutableText v11 = Text.literal(String.valueOf(text.charAt(v5))).copy().styled(style -> {

            Style var10000x = style.withColor(v10);

            return var10000x;
         });
         v3 = v3.copy().append(v11);
      }

      return v3;
   }

   @Generated
   private ChatUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void addChatMessageDev(String text) {
      if (true) return; // chat output disabled
      MinecraftClient v1 = MinecraftClient.getInstance();
      if (v1 == null) {
         System.out.println("[Clutch Logs] " + text);
         
      } else if (!v1.isOnThread()) {
         v1.execute(() -> {
            int v1x = 164353895;

            addChatMessageDev(text);
         });
      } else if (v1.inGameHud != null && v1.inGameHud.getChatHud() != null) {
         MutableText result = Text.literal("");
         Text temp1 = gradientText("Clutch [Dev]", new Color(Up.fade(90)), new Color(Up.fade(180)));

         MutableText v2 = result.append(temp1)
            .append(Text.literal(" » ").formatted(Formatting.GRAY))
            .append(Text.literal(text).formatted(Formatting.WHITE));
         v1.inGameHud.getChatHud().addMessage(v2);
      } else {
         System.out.println("[Clutch Logs] " + text);
      }
   }

   public static void addChatMessage(String text) {
      if (true) return; // chat output disabled
      MinecraftClient v1 = MinecraftClient.getInstance();
      if (v1 == null) {
         PrintStream result = System.out;
         StringBuilder temp1 = new StringBuilder();

         result.println(temp1.append("[Clutch Logs] ").append((Object)text).toString());
      } else if (!v1.isOnThread()) {

         v1.execute(() -> {
            addChatMessage(text);
            int v1x = -1221584556;

            
         });
      } else if (v1.inGameHud != null && v1.inGameHud.getChatHud() != null) {
         MutableText v2 = Text.literal("")
            .append(gradientText("Clutch", new Color(Up.fade(90)), new Color(Up.fade(180))))
            .append(Text.literal(" » ").formatted(Formatting.GRAY))
            .append(Text.literal(text).formatted(Formatting.WHITE));
         v1.inGameHud.getChatHud().addMessage(v2);
      } else {
         System.out.println("[Clutch Logs] " + text);
      }
   }

   
}
