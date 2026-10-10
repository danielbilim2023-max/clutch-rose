package dev.clutch.manager;

import com.sun.jna.Platform;
import java.io.IOException;
import java.io.PrintStream;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import dev.clutch.utils.misc.Rq;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.IMinecraft;

import dev.clutch.utils.discord.An;
import dev.clutch.utils.discord.Mn;
import dev.clutch.utils.discord.Sm;
import dev.clutch.utils.discord.Xm;
@Environment(EnvType.CLIENT)
public class DiscordManager implements IMinecraft {
   private volatile Identifier f1003;
   private long startTimestamp;
   private boolean f1002;
   private DiscordManager.vm f999;
   private volatile DiscordManager.wm info;
   private boolean f1001 = false;
   private Sm f1000;

   @Generated
   public void setHandlers(Sm handlers) {

      this.f1000 = handlers;
   }

   @Generated
   public long getStartTimestamp() {

      return this.startTimestamp;
   }

   public DiscordManager() {
      this.f1002 = false;
      this.info = new DiscordManager.wm("Unknown", "", "");
      this.startTimestamp = 0L;
   }

   @Generated
   public void setInfo(DiscordManager.wm info) {

      this.info = info;
      
   }

   @Generated
   public void setInitialized(boolean initialized) {

      this.f1002 = initialized;
   }

   @Generated
   public boolean isInitialized() {
      return this.f1002;
   }

   @Generated
   public boolean isRunning() {

      return this.f1001;
   }

   public void load() throws IOException {
      if (this.f1003 == null && this.info != null && this.info.avatarUrl() != null) {
         String result = this.info.avatarUrl();

         if (!result.isEmpty()) {
            System.out.println("[Clutch Discord] Loading avatar URL: " + result);
            NativeImageBackedTexture v1 = Rq.getHeadFromURL(result);
            if (v1 != null) {

               this.f1003 = Rq.registerDynamicTexture("avatar-", v1);
               System.out.println("[Clutch Discord] Avatar texture registered: " + this.f1003);
            } else {
               System.err.println("[Clutch Discord] Avatar image decoded as null");
            }
         }
      }
   }

   @Generated
   public void setDiscordDaemonThread(DiscordManager.vm discordDaemonThread) {

      this.f999 = discordDaemonThread;
   }

   @Generated
   public void setStartTimestamp(long startTimestamp) {
      this.startTimestamp = startTimestamp;
   }

   public void stopRPC() {
      if (!this.f1002) {
         System.out.println("[Clutch Discord] Discord RPC was not initialized");
      } else {
         this.f1001 = false;
         this.f1002 = false;
         this.startTimestamp = 0L;
         if (this.f999 != null && this.f999.isAlive()) {
            this.f999.interrupt();
         }

         if (Xm.INSTANCE != null) {
            try {
               Xm.INSTANCE.Discord_ClearPresence();
               Xm.INSTANCE.Discord_Shutdown();
            } catch (Exception v5) {
               PrintStream result = System.err;
               String v2 = v5.getMessage();
               StringBuilder temp1 = new StringBuilder();
               int temp3 = 1660827261;

               result.println(
                  temp1.append(StrDec.d("hWTMqw5jaiSHv9aw5TRkp5QzXzwnp+tJmlhdNmWioQPmJivgffoEdeZkqvtnECsP15qClE8PCtHaMAZEPQ==", temp3))
                     .append((Object)v2)
                     .toString()
               );
               
            }
         }

         System.out.println("[Clutch Discord] Discord RPC stopped");
      }
   }

   @Generated
   public DiscordManager.vm getDiscordDaemonThread() {

      return this.f999;
   }

   @Generated
   public Identifier getAvatarId() {
      return this.f1003;
   }

   public void updatePresence() {
      if (this.f1002 && Xm.INSTANCE != null) {
         String v1 = "Player";
         MinecraftClient v2 = MinecraftClient.getInstance();
         if (v2 != null && v2.getSession() != null) {
            v1 = v2.getSession().getUsername();
         }

         An.bn result = new An.bn().setStartTimestamp(this.startTimestamp);
         String temp1;
         if (Client.build != null) {
            temp1 = Client.build;
            
         } else {
            temp1 = "1.21.11";
         }

         String v4 = temp1;

         An v3 = result.setDetails("Clutch client Build " + v4 + " Solution")
            .setLargeImage("clutch_logo", "Thanks for playing!")
            .setState("User: " + v1)
            .setButtons(
               Mn.create("Telegram", "https://t.me/ClutchClients"),
               Mn.create("Discord", "https://discord.gg/papijunior")
            )
            .build();
         Xm.INSTANCE.Discord_UpdatePresence(v3);
      }
   }

   @Generated
   public void setRunning(boolean running) {
      this.f1001 = running;
   }

   @Generated
   public DiscordManager.wm getInfo() {

      return this.info;
   }

   @Generated
   public void setAvatarId(Identifier avatarId) {

      this.f1003 = avatarId;
      
   }

   public void init() {

      if (this.f1002) {
         System.out.println("[Clutch Discord] Discord RPC already initialized");
      } else if (Xm.INSTANCE == null) {
         if (Platform.isWindows()) {
            System.err
               .println(
                  "[Clutch Discord] Discord RPC library unavailable (INSTANCE == null)"
               );
         } else {
            PrintStream v4 = System.out;
            String v1 = System.getProperty("os.name");
            v4.println(
               "[Clutch Discord] Discord RPC is not supported on this OS ("
                  + v1
                  + ")"
            );
         }
      } else {
         if (this.startTimestamp == 0L) {
            this.startTimestamp = System.currentTimeMillis() / (8688024653587873391L + -8688024653587872391L);
         }

         this.f1000 = new Sm.tm()
            .ready(
               user -> {
                  PrintStream var10000x = System.out;

                  String v2x = user.userId;
                  String v3x = user.discriminator;
                  String v4x = user.username;
                  String var10001x = "[Clutch Discord] Ready callback! User: "
                     + v4x
                     + "#"
                     + v3x
                     + " (ID: "
                     + v2x
                     + ")";

                  var10000x.println(var10001x);
                  String v5x = user.avatar;
                  String v6 = user.userId;
                  System.out.println("[Clutch Discord] Avatar hash: " + (v5x == null || v5x.isBlank() ? "<default>" : v5x));
                  String v7x;
                  if (v5x == null || v5x.isBlank()) {
                     int v8x = 0;
                     try {
                        v8x = Math.floorMod(Integer.parseInt(v3x), 5);
                     } catch (NumberFormatException ignored) {
                     }
                     v7x = "https://cdn.discordapp.com/embed/avatars/" + v8x + ".png";
                  } else {
                     v7x = "https://cdn.discordapp.com/avatars/" + v6 + "/" + v5x + ".png";
                  }
                  System.out.println("[Clutch Discord] Resolved avatar URL: " + v7x);
                  this.setInfo(
                     new DiscordManager.wm(
                        user.username,
                        v7x,
                        user.userId
                     )
                  );
                  this.updatePresence();
               }
            )
            .errored((code, msg) -> {
               PrintStream var10000x = System.err;
               StringBuilder var10001x = new StringBuilder().append("[Clutch Discord] Error: ");

               var10000x.println(var10001x.append(code).append(" - ").append((Object)msg).toString());
            })
            .disconnected(
               (code, msg) -> {
                  PrintStream var10000x = System.out;
                  StringBuilder var10001x = new StringBuilder();

                  var10000x.println(
                     var10001x.append("[Clutch Discord] Disconnected: ")
                        .append(code)
                        .append(" - ")
                        .append((Object)msg)
                        .toString()
                  );
               }
            )
            .build();
         Xm result = Xm.INSTANCE;
         String v5 = "1503855259590594570";

         result.Discord_Initialize(v5, this.f1000, true, "");
         this.f1001 = true;
         this.f1002 = true;
         this.updatePresence();
         this.f999 = new DiscordManager.vm();
         this.f999.start();
         System.out
            .println(
               "[Clutch Discord] Discord RPC initialized and started"
            );
      }
   }

   @Generated
   public Sm getHandlers() {

      return this.f1000;
   }

   @Environment(EnvType.CLIENT)
   private class vm extends Thread {
      @Override
      public void run() {
         this.setName("Clutch-Discord-RPC");

         try {
            for (; DiscordManager.this.f1001 && !this.isInterrupted(); Thread.sleep(8364340476614295571L + -8364340476614293571L)) {
               if (Xm.INSTANCE != null) {

                  Xm.INSTANCE.Discord_RunCallbacks();

                  DiscordManager.this.updatePresence();
               }

               try {
                  DiscordManager.this.load();
               } catch (Exception v5) {
                  System.err.println("[Clutch Discord] Avatar load failed: " + v5);
               }
            }
         } catch (InterruptedException v6) {
            System.out.println("[Clutch Discord] RPC thread interrupted");
         } catch (Exception v7) {
            PrintStream result = System.err;
            String v2 = v7.getMessage();
            result.println("[Clutch Discord] RPC thread error: " + v2);
            DiscordManager.this.stopRPC();
         }

         System.out.println("[Clutch Discord] RPC thread finished");
      }

      
   }

   
   @Environment(EnvType.CLIENT)
   public static record wm(String userName, String avatarUrl, String userId) {
      public wm(String userName, String avatarUrl, String userId) {
         this.userName = userName;
         this.avatarUrl = avatarUrl;
         this.userId = userId;
      }

      @Override
      public final boolean equals(Object o) {
         if (this == o) return true;
         if (!(o instanceof wm other)) return false;
         return java.util.Objects.equals(this.userName, other.userName)
             && java.util.Objects.equals(this.avatarUrl, other.avatarUrl)
             && java.util.Objects.equals(this.userId, other.userId);
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.userName, this.avatarUrl, this.userId);
      }

      @Override
      public final String toString() {
         return "wm[userName=" + this.userName + ", avatarUrl=" + this.avatarUrl + ", userId=" + this.userId + "]";
      }
   }
}
