package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.DiscordManager;

import dev.clutch.notification.Notification;
@ModuleAnnotation(
   name = "DiscordRPC",
   desc = "Shows status in Discord RPC",
   category = Category.RENDER,
   autoEnabled = true
)
@Environment(EnvType.CLIENT)
public class DiscordRPC extends Module {
   private static DiscordRPC instance;
   private static MinecraftClient EventItemUse() {
      return MinecraftClient.getInstance();
   }

   public static DiscordRPC getInstance() {

      return instance;
   }

   @Override
   public void setEnabled(boolean enabled, boolean notification) {
      super.setEnabled(enabled, notification);
      DiscordManager v3 = Client.get() != null ? Client.get().getDiscordManager() : null;
      if (v3 != null) {
         if (enabled) {
            v3.init();
            if (EventItemUse().inGameHud != null && EventItemUse().player != null && notification) {

               if (v3.isInitialized()) {
                  EventItemUse().inGameHud
                     .getChatHud()
                     .addMessage(
                        Text.literal("Discord RPC » Enabled")
                           .formatted(Formatting.GREEN)
                     );
               } else {
                  ChatHud v6 = EventItemUse().inGameHud.getChatHud();
                  String temp1 = "Discord RPC » Library load error";

                  v6.addMessage(Text.literal(temp1).formatted(Formatting.RED));
               }
            }
         } else {
            v3.stopRPC();
            if (EventItemUse().inGameHud != null && EventItemUse().player != null && notification) {
               EventItemUse().inGameHud
                  .getChatHud()
                  .addMessage(
                     Text.literal("Discord RPC » Disabled").formatted(Formatting.RED)
                  );
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      DiscordManager v1 = Client.get() != null ? Client.get().getDiscordManager() : null;
      if (v1 != null) {
         v1.stopRPC();
         
      }
   }

   public DiscordRPC() {
      instance = this;
   }

   @Override
   protected void onEnable() {
      Client result = Client.get();

      DiscordManager v1 = result != null ? Client.get().getDiscordManager() : null;
      if (v1 != null) {
         v1.init();
         
      }
   }

   
}
