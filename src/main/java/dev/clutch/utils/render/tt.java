package dev.clutch.utils.render;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public class tt {
   private final String url;
   private volatile boolean f1616;
   private volatile boolean loading = false;
   private final Identifier id;
   private int height;
   private volatile boolean f1617;
   private static final Map<String, tt> CACHE = new ConcurrentHashMap<>();
   private int width;

   public boolean isFailed() {
      return this.f1617;
   }

   public static tt get(String url) {
      Object result = CACHE.computeIfAbsent(url, tt::new);

      return (tt)result;
   }

   public boolean isLoaded() {
      return this.f1616;
   }

   public static Identifier getIdentifier(String url) {

      tt v1 = get(url);
      v1.loadAsync();
      return v1.isLoaded() ? v1.id : null;
   }

   public void loadAsync() {
      if (!this.f1616 && !this.loading && !this.f1617) {
         this.loading = true;
         Runnable temp2 = () -> {
            try {
               System.out.println("[Clutch Avatar] Downloading " + this.url);
               if (m1940(this.url)) {
                  URL v1x = URI.create(this.url).toURL();
                  HttpURLConnection v2x = (HttpURLConnection)v1x.openConnection();
                  v2x.setConnectTimeout(5000);
                  v2x.setReadTimeout(8000);
                  v2x.setRequestProperty("User-Agent", "WhiteClient/1.0");
                  v2x.setRequestProperty("Accept", "image/png,image/jpeg,image/*;q=0.8");

                  try {
                     int status = v2x.getResponseCode();
                     String contentType = v2x.getContentType();
                     System.out.println("[Clutch Avatar] HTTP " + status + " (" + contentType + ") for " + this.url);
                     if (status < 200 || status >= 300) {
                        this.f1617 = true;
                        return;
                     }
                     InputStream v3x = v2x.getInputStream();

                     label189: {
                        try {
                           BufferedImage v4x = ImageIO.read(v3x);
                           if (v4x != null) {
                              int v5 = v4x.getWidth();
                              int v6 = v4x.getHeight();
                              int[] v7 = v4x.getRGB(0, 0, v5, v6, null, 0, v5);
                              MinecraftClient.getInstance().execute(() -> {

                                 this.m1939(v5, v6, v7);
                              });
                              System.out.println("[Clutch Avatar] Decoded " + v5 + "x" + v6 + " for " + this.url);
                              break label189;
                           }

                           System.err.println("[Clutch Avatar] Image decoder returned null for " + this.url);
                           this.f1617 = true;
                        } catch (Throwable v22) {
                           if (v3x != null) {
                              try {
                                 v3x.close();
                              } catch (Throwable v21) {
                                 v22.addSuppressed(v21);
                              }
                           }

                           throw v22;
                        }

                        if (v3x != null) {
                           v3x.close();
                        }

                        return;
                     }

                     if (v3x != null) {
                        v3x.close();
                     }

                     return;
                  } finally {
                     v2x.disconnect();
                  }
               }

               this.f1617 = true;
            } catch (Exception v24) {
               this.f1617 = true;
               System.err.println("[Clutch Avatar] Failed to load " + this.url + ": " + v24);
               return;
            } finally {
               this.loading = false;
            }
         };

         // Run the download task itself. The previous code started an empty
         // Thread and therefore never executed the Runnable above.
         Thread v1 = new Thread(temp2, "url-image-loader");
         v1.setDaemon(true);
         v1.start();
      }
   }

   public int getWidth() {
      return this.width;
   }

   public static void clearCache() {

      Collection<tt> result = CACHE.values();

      result.forEach(tt::destroy);
      CACHE.clear();
   }

   public int getHeight() {
      return this.height;
   }

   private tt(String url) {
      this.f1616 = false;
      this.f1617 = false;
      this.width = 0;
      this.height = 0;
      this.url = url;
      String v2 = Integer.toHexString(url.hashCode());
      this.id = Identifier.of("clutch", "url_images/" + v2);
   }

   public void destroy() {
      MinecraftClient.getInstance().execute(() -> {
         MinecraftClient result = MinecraftClient.getInstance();

         result.getTextureManager().destroyTexture(this.id);
      });

      this.f1616 = false;
      this.f1617 = false;
   }

   public Identifier getId() {
      this.loadAsync();
      return this.f1616 ? this.id : null;
   }

   private void m1939(int uploadWidth, int uploadHeight, int[] pixels) {
      if (!this.f1616) {
         NativeImage result = new NativeImage(Format.RGBA, uploadWidth, uploadHeight, false);

         NativeImage v4 = result;

         for (int v5 = 0; v5 < uploadHeight; v5++) {
            for (int v6 = 0; v6 < uploadWidth; v6++) {
               v4.setColorArgb(v6, v5, pixels[v5 * uploadWidth + v6]);
            }
         }

         NativeImageBackedTexture v9 = new NativeImageBackedTexture(() -> this.id.toString(), v4);
         v9.upload();
         MinecraftClient.getInstance().getTextureManager().registerTexture(this.id, v9);
         this.width = uploadWidth;
         this.height = uploadHeight;

         this.f1616 = true;
         this.f1617 = false;
         System.out.println("[Clutch Avatar] Registered texture " + this.id + " (" + uploadWidth + "x" + uploadHeight + ")");
      }
   }

   private static boolean m1940(String url) {
      String v1 = url.toLowerCase(Locale.ROOT);
      int v2 = v1.indexOf(63);
      if (v2 >= 0) {
         v1 = v1.substring(0, v2);
      }

      boolean result;
      if (!v1.endsWith(".png") && !v1.endsWith(".jpg") && !v1.endsWith(".jpeg")) {
         result = false;
      } else {
         result = true;
         
      }

      return result;
   }

   
}
