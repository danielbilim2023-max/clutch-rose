package dev.clutch.utils.system;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;

import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public class Bu {
   private static boolean f1634 = false;
   private static boolean f1633 = false;
   private static final Logger LOGGER = LoggerFactory.getLogger("client/FontInitializer");

   public static void register() {
      if (!f1633) {

         f1633 = true;
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)client -> {
            if (!f1634 && client.getResourceManager() != null && client.getWindow() != null) {
               try {
                  Gu v1x = Client.get().render2D().getFontRenderer();
                  if (v1x != null && !v1x.isInitialized()) {
                     v1x.initialize();
                     f1634 = true;

                     LOGGER.info("Fonts initialized successfully");
                  }
               } catch (Exception v4) {
                  Logger result = LOGGER;
                  String var10001x = "Failed to initialize fonts";

                  result.error(var10001x, v4);
               }
            }
         });
      }
   }

   public static boolean isInitialized() {
      return f1634;
   }

   
}
