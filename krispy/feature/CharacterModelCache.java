package krispy.feature;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory;
import krispy.utils.BytecodeException;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Environment(EnvType.CLIENT)
public final class CharacterModelCache {
   private static final Logger LOGGER = LoggerFactory.getLogger(
      "Krispy"
   );
   private static final int KEEP = 4;
   private static final ForkJoinPool POOL = new ForkJoinPool(
      Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() - (2))), var0 -> {
         ForkJoinWorkerThread var1 = ForkJoinPool.defaultForkJoinWorkerThreadFactory.newThread(var0);
         var1.setName("Krispy Character Builder " + var1.getPoolIndex());
         var1.setDaemon(true);
         var1.setPriority(4);
         return var1;
      }, null, false
   );
   private static final Map<String, CacheEntry> ENTRIES = new LinkedHashMap<>(
      8, 0.75F, true
   );
   private static boolean listening;
   private static CacheEntry shown;

   private CharacterModelCache() {
   }

   static void listen() {
      listening = true;
   }

   public static void onResourceReload() {
      if (listening) {
         releaseTextures();
      }
   }

   static void prepare(CharacterDefinition var0, CharacterDetailLevel var1) {
      String var2 = var0.id() + "/" + var1.name();
      if (!ENTRIES.containsKey(var2)) {
         CacheEntry var3 = new CacheEntry(var0, var1);
         ENTRIES.put(var2, var3);
         trim();
         CompletableFuture.runAsync(() -> build(var3), POOL);
      }
   }

   static WornCharacterModel ready(CharacterDefinition var0, CharacterDetailLevel var1) {
      String var2 = var0.id() + "/" + var1.name();
      CacheEntry var3 = ENTRIES.get(var2);
      if (var3 == null) {
         CacheEntry var5 = new CacheEntry(var0, var1);
         ENTRIES.put(var2, var5);
         trim();
         CompletableFuture.runAsync(() -> build(var5), POOL);
         return previous();
      } else if (var3.worn != null) {
         shown = var3;
         return var3.worn;
      } else {
         BakedCharacterData var4 = var3.model;
         if (var3.failed) {
            return null;
         } else if (var4 == null) {
            return previous();
         } else {
            MinecraftClient.getInstance()
               .getTextureManager()
               .registerTexture(var3.texture, new CharacterAtlasTexture(var3.texture.toString(), var4.atlasWidth, var4.atlasHeight, var4.atlasMips));
            var3.worn = new WornCharacterModel(var4, var3.texture);
            shown = var3;
            return var3.worn;
         }
      }
   }

   private static WornCharacterModel previous() {
      CacheEntry var0 = shown;
      return var0 != null && ENTRIES.containsValue(var0) ? var0.worn : null;
   }

   private static void build(CacheEntry var0) {
      try {
         BakedCharacterData var1 = CharacterMeshBaker.build(var0.design, var0.detail);
         Logger var3 = LOGGER;
         String var4 = "[Krispy] 3D Character '{}' ({}) built: {} triangles in {} ms";
         Object[] var5 = new Object[4];
         var5[0] = var0.design.name();
         var5[1] = var0.detail.label;
         var5[2] = var1.triangles();
         var5[3] = var1.buildMillis;
         var3.info(var4, var5);
         var0.model = var1;
      } catch (Throwable var2) {
         var0.failed = true;
         Logger var10000 = LOGGER;
         String var10001 = "[Krispy] 3D Character '{}' ({}) failed to build";
         Object[] var10002 = new Object[3];
         var10002[0] = var0.design.name();
         var10002[1] = var0.detail.label;
         var10002[2] = var2;
         var10000.error(var10001, var10002);
         Character3dModule.failed(var0.design, var2);
      }
   }

   private static void trim() {
      Iterator var0 = ENTRIES.values().iterator();

      while (ENTRIES.size() > (4) && var0.hasNext()) {
         CacheEntry var1 = (CacheEntry)var0.next();
         release(var1);
         var0.remove();
      }
   }

   static void releaseTextures() {
      for (CacheEntry var1 : ENTRIES.values()) {
         release(var1);
      }
   }

   static void clear() {
      releaseTextures();
      ENTRIES.clear();
      shown = null;
   }

   private static void release(CacheEntry var0) {
      if (var0.worn != null) {
         var0.worn = null;
         MinecraftClient.getInstance().getTextureManager().destroyTexture(var0.texture);
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class CacheEntry {
      final CharacterDefinition design;
      final CharacterDetailLevel detail;
      final Identifier texture;
      volatile BakedCharacterData model;
      volatile boolean failed;
      WornCharacterModel worn;

      CacheEntry(CharacterDefinition var1, CharacterDetailLevel var2) {
         this.design = var1;
         this.detail = var2;
         this.texture = Identifier.of(
            "krispy", "character/" + var1.id() + "_" + var2.name().toLowerCase(Locale.ROOT)
         );
      }
   }
}
