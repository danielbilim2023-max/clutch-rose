package dev.clutch.manager;

import com.sun.jna.Platform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.IMinecraft;

import dev.clutch.utils.discord.An;
import dev.clutch.utils.discord.Mn;
import dev.clutch.utils.discord.Sm;
import dev.clutch.utils.discord.Xm;
@Environment(EnvType.CLIENT)
public class DiscordManager implements IMinecraft {
   private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger("Clutch/DiscordAvatar");
   private static final int MAX_AVATAR_BYTES = 4 * 1024 * 1024;
   private static final int MAX_AVATAR_DIMENSION = 2048;
   private static final ThreadPoolExecutor AVATAR_LOADER = new ThreadPoolExecutor(
      1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), task -> {
         Thread thread = new Thread(task, "Clutch-Discord-Avatar");
         thread.setDaemon(true);
         return thread;
      }, new ThreadPoolExecutor.AbortPolicy());
   private volatile Identifier f1003;
   private long startTimestamp;
   private boolean f1002;
   private DiscordManager.vm f999;
   private volatile DiscordManager.wm info;
   private boolean f1001 = false;
   private Sm f1000;
   private volatile boolean avatarLoading;
   private volatile long avatarRetryAfter;
   private volatile long avatarGeneration;
   private volatile String avatarRequestedUrl;
   private volatile boolean avatarStopped;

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
      ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
         synchronized (this) {
            this.avatarStopped = true;
            this.avatarGeneration++;
            this.avatarLoading = false;
            Identifier old = this.f1003;
            this.f1003 = null;
            if (old != null) client.getTextureManager().destroyTexture(old);
         }
      });
   }

   @Generated
   public synchronized void setInfo(DiscordManager.wm info) {
      DiscordManager.wm previous = this.info;
      this.info = info;
      boolean identityChanged = previous == null ? info != null : info == null
         || !java.util.Objects.equals(previous.userId(), info.userId())
         || !java.util.Objects.equals(previous.avatarUrl(), info.avatarUrl());
      if (identityChanged) {
         this.avatarGeneration++;
         this.avatarRequestedUrl = null;
         this.avatarLoading = false;
         this.avatarRetryAfter = 0L;
         Identifier old = this.f1003;
         this.f1003 = null;
         if (old != null) MinecraftClient.getInstance().execute(() -> {
            if (MinecraftClient.getInstance().getTextureManager() != null) {
               MinecraftClient.getInstance().getTextureManager().destroyTexture(old);
            }
         });
      }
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
      DiscordManager.wm expected = this.info;
      if (this.avatarStopped || expected == null || expected.avatarUrl() == null || expected.avatarUrl().isBlank()
         || this.f1003 != null || this.avatarLoading || System.currentTimeMillis() < this.avatarRetryAfter) return;
      String url = expected.avatarUrl();
      long generation = this.avatarGeneration;
      synchronized (this) {
         if (!this.isAvatarCurrent(expected, url, generation) || this.f1003 != null || this.avatarLoading
            || System.currentTimeMillis() < this.avatarRetryAfter) return;
         this.avatarLoading = true;
         this.avatarRequestedUrl = url;
      }
      LOGGER.info("Loading Discord profile image");
      try {
         AVATAR_LOADER.execute(() -> this.decodeAvatar(expected, url, generation));
      } catch (java.util.concurrent.RejectedExecutionException overloaded) {
         this.avatarLoading = false;
         this.avatarRetryAfter = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(5);
      }
   }

   private void decodeAvatar(DiscordManager.wm expected, String url, long generation) {
      try {
         BufferedImage decoded = downloadAvatar(url);
         int width = decoded.getWidth();
         int height = decoded.getHeight();
         int[] pixels = decoded.getRGB(0, 0, width, height, null, 0, width);
         MinecraftClient.getInstance().execute(() -> this.registerAvatar(expected, url, generation, width, height, pixels));
      } catch (Exception exception) {
         synchronized (this) {
            if (this.isAvatarCurrent(expected, url, generation)) {
               this.avatarLoading = false;
               this.avatarRetryAfter = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(30);
               LOGGER.warn("Discord profile image request failed; retrying after 30 seconds: {}", exception.toString());
            }
         }
      }
   }

   private static BufferedImage downloadAvatar(String url) throws IOException {
      URI uri;
      try {
         uri = URI.create(url);
      } catch (IllegalArgumentException invalidUrl) {
         throw new IOException("Invalid image URL", invalidUrl);
      }
      if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null
         || (uri.getPort() != -1 && uri.getPort() != 443) || uri.getUserInfo() != null
         || !(uri.getHost().equalsIgnoreCase("cdn.discordapp.com") || uri.getHost().equalsIgnoreCase("media.discordapp.net"))) {
         throw new IOException("Avatar URL is not an HTTPS Discord CDN URL");
      }
      HttpURLConnection connection = (HttpURLConnection)uri.toURL().openConnection();
      connection.setConnectTimeout(5000);
      connection.setReadTimeout(8000);
      connection.setInstanceFollowRedirects(false);
      connection.setRequestProperty("Accept", "image/png,image/jpeg,image/webp");
      connection.setRequestProperty("User-Agent", "ClutchClient/1.0");
      try {
         int status = connection.getResponseCode();
         if (status < 200 || status >= 300) throw new IOException("Avatar server returned HTTP " + status);
         int contentLength = connection.getContentLength();
         if (contentLength > MAX_AVATAR_BYTES) throw new IOException("Avatar image exceeds size limit");
         ByteArrayOutputStream bytes = new ByteArrayOutputStream(Math.max(1024, Math.min(MAX_AVATAR_BYTES, contentLength)));
         try (InputStream input = connection.getInputStream()) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = input.read(buffer)) != -1) {
               if (bytes.size() + count > MAX_AVATAR_BYTES) throw new IOException("Avatar image exceeds size limit");
               bytes.write(buffer, 0, count);
            }
         }
         try (ImageInputStream input = ImageIO.createImageInputStream(new java.io.ByteArrayInputStream(bytes.toByteArray()))) {
            if (input == null) throw new IOException("Invalid avatar image stream");
            java.util.Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) throw new IOException("Unsupported avatar image format");
            ImageReader reader = readers.next();
            try {
               reader.setInput(input, true, true);
               int width = reader.getWidth(0);
               int height = reader.getHeight(0);
               if (width < 1 || height < 1 || width > MAX_AVATAR_DIMENSION || height > MAX_AVATAR_DIMENSION) {
                  throw new IOException("Invalid or oversized avatar image");
               }
               BufferedImage image = reader.read(0);
               if (image == null) throw new IOException("Avatar decoder returned no image");
               return image;
            } finally {
               reader.dispose();
            }
         }
      } finally {
         connection.disconnect();
      }
   }

   private void registerAvatar(DiscordManager.wm expected, String url, long generation,
                               int width, int height, int[] pixels) {
      if (!this.isAvatarCurrent(expected, url, generation)
         || !java.util.Objects.equals(url, this.avatarRequestedUrl)) return;
      NativeImage image = null;
      NativeImageBackedTexture texture = null;
      try {
         image = new NativeImage(width, height, false);
         for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) image.setColorArgb(x, y, pixels[y * width + x]);
         }
         synchronized (this) {
            if (!this.isAvatarCurrent(expected, url, generation)
               || !java.util.Objects.equals(url, this.avatarRequestedUrl)) {
               image.close();
               return;
            }
            texture = new NativeImageBackedTexture(() -> "Clutch Discord profile image", image);
            Identifier id = Identifier.of("client", "discord/avatar_" + generation);
            texture.upload();
            texture.setImage(null);
            MinecraftClient.getInstance().getTextureManager().registerTexture(id, texture);
            this.f1003 = id;
            this.avatarLoading = false;
            this.avatarRetryAfter = 0L;
            LOGGER.info("Discord profile image ready ({}x{})", width, height);
         }
      } catch (RuntimeException error) {
         if (texture != null) texture.close(); else if (image != null) image.close();
         synchronized (this) {
            if (this.isAvatarCurrent(expected, url, generation)) {
               this.avatarLoading = false;
               this.avatarRetryAfter = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(30);
               LOGGER.warn("Could not upload Discord profile image; retrying after 30 seconds", error);
            }
         }
      }
   }

   private boolean isAvatarCurrent(DiscordManager.wm expected, String url, long generation) {
      DiscordManager.wm current = this.info;
      return !this.avatarStopped && generation == this.avatarGeneration && expected != null && current != null
         && java.util.Objects.equals(expected.userId(), current.userId())
         && java.util.Objects.equals(url, current.avatarUrl());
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
