package dev.clutch.utils.discord;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public interface Xm extends Library {
   Xm INSTANCE = create();

   void Discord_Register(String v1, String v2);

   void Discord_Initialize(String v1, Sm v2, boolean v3, String v4);

   void Discord_Respond(String v1, int v2);

   void Discord_UpdatePresence(An v1);

   void Discord_UpdateConnection();

   void Discord_Shutdown();

   void Discord_RunCallbacks();

   void Discord_ClearPresence();

   void Discord_UpdateHandlers(Sm v1);

   private static Xm create() {
      if (!Platform.isWindows()) {
         return null;
      } else {
         try {
            Library result = Native.load("discord-rpc", Xm.class);

            return (Xm)result;
         } catch (Throwable v19) {
            String[] v0 = new String[]{
               "src/client/resources/win32-x86-64/discord-rpc.dll",
               "win32-x86-64/discord-rpc.dll",
               "discord-rpc.dll",
               "build/resources/client/win32-x86-64/discord-rpc.dll"
            };

            for (String v4 : v0) {
               File v5 = new File(v4);
               if (v5.exists()) {
                  try {
                     return (Xm)Native.load(v5.getAbsolutePath(), Xm.class);
                  } catch (Throwable v18) {
                  }
               }
            }

            String[] v20 = new String[]{
               "/win32-x86-64/discord-rpc.dll",
               "/assets/win32-x86-64/discord-rpc.dll",
               "/discord-rpc.dll"
            };

            for (String v24 : v20) {
               try {
                  Xm v25;
                  try (InputStream v6 = Xm.class.getResourceAsStream(v24)) {

                     if (v6 == null) {
                        continue;
                     }

                     File v7 = new File(
                        System.getProperty("java.io.tmpdir"),
                        "discord-rpc-clutch.dll"
                     );

                     try (FileOutputStream v8 = new FileOutputStream(v7)) {
                        v6.transferTo(v8);
                     }

                     v7.deleteOnExit();
                     v25 = (Xm)Native.load(v7.getAbsolutePath(), Xm.class);
                  }

                  return v25;
               } catch (Throwable v17) {
               }
            }

            System.err
               .println(
                  "[Clutch] Failed to find or load discord-rpc.dll"
               );
            return null;
         }
      }
   }

   void Discord_RegisterSteamGame(String v1, String v2);

   @Environment(EnvType.CLIENT)
   public static enum ym {
      IGNORE(2),
      NO(0),
      YES(1);
      public final int reply;

      private ym(int reply) {
         this.reply = reply;
      }

      private static Xm.ym[] m1333() {
         Xm.ym[] result = new Xm.ym[3];
         int v0 = 2024065941;

         result[0] = NO;
         result[1] = YES;
         result[2] = IGNORE;
         return result;
      }
   }

   @Environment(EnvType.CLIENT)
   public static class zm {
      public static Xm getInstance() {
         int v1 = -778426857;

         return Xm.INSTANCE;
      }

      public static boolean isAvailable() {
         return Xm.INSTANCE != null;
      }

      
   }
}
