package dev.clutch.utils.misc;

import com.google.common.collect.Maps;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.IMinecraft;

import dev.clutch.module.impl.player.AutoLeave;
@Environment(EnvType.CLIENT)
public final class Rq implements IMinecraft {
   private static final Map<String, Integer> dynamicIdCounters = Maps.newHashMap();

   public static Identifier registerDynamicTexture(String prefix, NativeImageBackedTexture texture) {
      Integer v2 = dynamicIdCounters.get(prefix);
      if (v2 == null) {
         v2 = 1;
      } else {
         v2 = v2 + 1;
      }

      dynamicIdCounters.put(prefix, v2);
      Locale result = Locale.ROOT;
      String temp1 = "dynamic/%s_%d";
      Object[] temp2 = new Object[2];

      temp2[0] = prefix;
      int v5 = -1005099462;

      temp2[1] = v2;
      Identifier v3 = Identifier.ofVanilla(String.format(result, temp1, temp2));
      EventItemUse.getTextureManager().registerTexture(v3, texture);
      return v3;
   }

   public static void registerTexture(Identifier i, byte[] content) {
      try {
         ByteBuffer v2 = BufferUtils.createByteBuffer(content.length).put(content);
         v2.flip();
         NativeImageBackedTexture result = new NativeImageBackedTexture(() -> i.toString(), NativeImage.read(v2));
         NativeImageBackedTexture v3 = result;
         EventItemUse.execute(() -> {
            TextureManager var10000x = EventItemUse.getTextureManager();

            var10000x.registerTexture(i, v3);
            
         });
      } catch (Exception v6) {
      }
   }

   public static void setWindowIcon(InputStream img16x16, InputStream img32x32) {
      try {
         MemoryStack v2 = MemoryStack.stackPush();

         try {
            Buffer v3 = GLFWImage.malloc(2, v2);
            List v4 = List.of(img16x16, img32x32);
            ArrayList<ByteBuffer> v5 = new ArrayList<>();

            for (int v6 = 0; v6 < v4.size(); v6++) {
               Object result = v4.get(v6);

               NativeImage v7 = NativeImage.read((InputStream)result);
               ByteBuffer v8 = MemoryUtil.memAlloc(v7.getWidth() * v7.getHeight() * 4);
               v8.asIntBuffer().put(v7.copyPixelsAbgr());
               v3.position(v6);
               v3.width(v7.getWidth());
               int v14 = v7.getHeight();

               v3.height(v14);
               v3.pixels(v8);
               v5.add(v8);
            }

            if (GLFW.glfwGetPlatform() != 393219) {
               GLFW.glfwSetWindowIcon(MinecraftClient.getInstance().getWindow().getHandle(), v3);
            }

            v5.forEach(MemoryUtil::memFree);
         } catch (Throwable v12) {
            if (v2 != null) {
               try {
                  v2.close();
               } catch (Throwable v11) {
                  v12.addSuppressed(v11);
               }
            }

            throw v12;
         }

         if (v2 != null) {
            v2.close();
         }
      } catch (Exception v13) {
      }
   }

   @Generated
   private Rq() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void registerBufferedImageTexture(Identifier i, BufferedImage AutoLeave) {
      try {
         ByteArrayOutputStream v2 = new ByteArrayOutputStream();
         ImageIO.write(AutoLeave, "png", v2);
         byte[] v3 = v2.toByteArray();
         int v4 = -1066611882;

         registerTexture(i, v3);
      } catch (Exception v7) {
      }
   }

   public static NativeImage parseHead(NativeImage image) {
      if (image == null) {
         return null;
      } else {
         int v1 = 22;
         int v2 = 22;
         int v3 = image.getWidth();
         int v4 = image.getHeight();

         for (int v5 = image.getHeight(); v1 < v3 || v2 < v5; v2 *= 2) {
            v1 *= 2;
         }

         NativeImage v9 = new NativeImage(v1, v2, true);

         for (int v6 = 0; v6 < v3; v6++) {
            for (int v7 = 0; v7 < v4; v7++) {

               v9.setColorArgb(v6, v7, image.getColorArgb(v6, v7));
            }
         }

         image.close();
         return v9;
      }
   }

   public static NativeImageBackedTexture getHeadFromURL(String url) throws IOException {
      if (url != null && !url.isEmpty()) {
         NativeImage img = parseHead(NativeImage.read(new URL(url).openStream()));
         return new NativeImageBackedTexture(() -> "avatar", img);
      } else {
         return null;
      }
   }

   
}
