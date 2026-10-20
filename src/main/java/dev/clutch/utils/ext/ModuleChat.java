package dev.clutch.utils.ext;

import dev.clutch.module.Module;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public final class ModuleChat {
   private static final String HEADER = "Krispy Client";
   private static final int DARK_GREY = 5592405;
   private static final int GREY = 11184810;
   private static final int WHITE = 16777215;
   private static final int DANGER = 16733525;
   private static final int GOOD = 5635925;
   private static final int WARN = 16755200;
   private static final int VALUE = 5636095;

   private ModuleChat() {
   }

   public static ModuleChat.Body body() {
      return new ModuleChat.Body();
   }

   public static void send(Module var0, Text var1, boolean notificationsOn) {
      onClientThread(() -> {
         if (notificationsOn) {
            addLine(var0, var1);
         }
      });
   }

   public static void send(Module var0, ModuleChat.Body var1, boolean notificationsOn) {
      send(var0, var1.build(), notificationsOn);
   }

   public static void send(Module var0, String var1, boolean notificationsOn) {
      send(var0, Text.literal(var1), notificationsOn);
   }

   public static void actionBar(Module var0, ModuleChat.Body var1, boolean notificationsOn) {
      Text var2 = var1.build();
      onClientThread(() -> {
         MinecraftClient var2x = MinecraftClient.getInstance();
         if (notificationsOn && var2x.inGameHud != null) {
            var2x.inGameHud.setOverlayMessage(line(var0, var2), false);
         }
      });
   }

   private static void addLine(Module var0, Text var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.inGameHud != null) {
         var2.inGameHud.getChatHud().addMessage(line(var0, var1));
      }
   }

   private static MutableText line(Module var0, Text var1) {
      return Text.empty()
         .append(Text.literal("[").withColor(DARK_GREY))
         .append(Text.literal(HEADER).withColor(5636095))
         .append(Text.literal("] ").withColor(DARK_GREY))
         .append(Text.literal(var0.getBigName() == null ? var0.getName() : var0.getBigName()).withColor(WHITE))
         .append(Text.literal(" : ").withColor(DARK_GREY))
         .append(Text.empty().withColor(GREY).append(var1));
   }

   private static void onClientThread(Runnable var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.isOnThread()) {
         var0.run();
      } else {
         var1.execute(var0);
      }
   }

   @Environment(EnvType.CLIENT)
   public static final class Body {
      private final MutableText root = Text.empty().withColor(GREY);

      private Body() {
      }

      public ModuleChat.Body text(String var1) {
         this.root.append(Text.literal(var1));
         return this;
      }

      public ModuleChat.Body name(String var1) {
         return this.part(var1, WHITE);
      }

      public ModuleChat.Body danger(String var1) {
         return this.part(var1, DANGER);
      }

      public ModuleChat.Body good(String var1) {
         return this.part(var1, GOOD);
      }

      public ModuleChat.Body warn(String var1) {
         return this.part(var1, WARN);
      }

      public ModuleChat.Body value(Object var1) {
         return this.part(String.valueOf(var1), VALUE);
      }

      public ModuleChat.Body coords(int var1, int var2, int var3) {
         return this.part(var1 + ", " + var2 + ", " + var3, VALUE);
      }

      public ModuleChat.Body append(Text var1) {
         this.root.append(var1);
         return this;
      }

      public Text build() {
         return this.root.copy();
      }

      private ModuleChat.Body part(String var1, int var2) {
         this.root.append(Text.literal(var1).withColor(var2));
         return this;
      }
   }
}
