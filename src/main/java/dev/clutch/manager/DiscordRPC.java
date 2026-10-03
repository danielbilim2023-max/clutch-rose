package dev.clutch.manager;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.IMinecraft;

import dev.clutch.utils.discord.An;
@Environment(EnvType.CLIENT)
public class DiscordRPC implements IMinecraft {
   public static boolean started;
   public static An presence = new An();

   public void stopRpc() {
      if (Client.get() != null && Client.get().getDiscordManager() != null) {
         Client result = Client.get();

         result.getDiscordManager().stopRPC();
      }

      started = false;
   }

   public void startRpc() {
      if (Client.get() != null && Client.get().getDiscordManager() != null) {
         Client.get().getDiscordManager().init();
      } else {
         new DiscordManager().init();
      }

      started = true;

      
   }

   
}
