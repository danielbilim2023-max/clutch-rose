package dev.clutch.module.impl.donut;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import dev.clutch.utils.ext.PlayerWatchHud;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/**
 * HUD element for Anti Vanish. The original Krispy overlay rendered through its own
 * {@code MinecraftUiRenderer}; this port keeps the same layout constants and colours
 * but draws through Clutch's existing 2D pipeline ({@link vr} / {@link Yt}) in the
 * {@code EventReceivePacket} pass.
 */
@Environment(EnvType.CLIENT)
public final class AntiVanishHudOverlay {
   private static final int WARN = -22016;
   private static float shown;
   private static long last;

   private AntiVanishHudOverlay() {
   }

   public static void render(DrawContext var0) {
      try {
         PlayerWatchHud.render(var0);
         drawVanish(var0);
      } catch (Throwable var2) {
         System.err.println("Clutch: HUD element failed: " + var2);
      }
   }

   private static void drawVanish(DrawContext var0) {
      List<AntiVanish.VanishHudEntry> var1 = AntiVanish.hudEntries();
      long var2 = System.nanoTime();
      float var4 = last == 0L ? 0.016F : Math.min(0.1F, (float)(var2 - last) / 1.0E9F);
      last = var2;
      shown = shown + ((var1.isEmpty() ? 0.0F : 1.0F) - shown) * (1.0F - (float)Math.exp((double)(-10.0F * var4)));
      if (!(shown < 0.01F) && !var1.isEmpty()) {
         MinecraftClient var5 = MinecraftClient.getInstance();
         Window var6 = var5.getWindow();
         float var7 = (float)var6.getScaleFactor();
         float var8 = Math.max(0.6F, (float)var6.getFramebufferHeight() / 1080.0F) / var7;

         Yt var9 = Hu.sf_medium;
         float var10 = 13.0F * var8;
         float var11 = 11.0F * var8;
         float var12 = 12.0F * var8;
         float var13 = 24.0F * var8;
         float var14 = 0.0F;
         float var15 = 0.0F;

         for (AntiVanish.VanishHudEntry var17 : var1) {
            var14 = Math.max(var14, var9.getWidth(AntiVanish.hudTag(var17), var11));
            var15 = Math.max(var15, var9.getWidth(AntiVanish.hudValue(var17), var10));
         }

         float var28 = var12 * 2.0F + var14 + 10.0F * var8 + var15;
         float var29 = var13 * (float)var1.size() + 8.0F * var8;
         float var18 = 12.0F * var8 - (1.0F - shown) * 14.0F * var8;
         float var19 = (float)var6.getFramebufferHeight() * 0.3F / var7;

         int shadow = Up.getColor(0, 0, 0, (int)(89.0F * shown));
         int glass = Up.replAlpha(Up.background(), (int)(199.0F * shown));
         int outline = Up.getColor(255, 255, 255, (int)(23.0F * shown));
         int accent = Up.replAlpha(Up.client(), (int)(242.0F * shown));

         vr.glow(var18, var19, var28, var29, shadow, 12.0F * var8, 16.0F * var8, 0.5F);
         vr.blur(var18, var19, var28, var29, shown, 12.0F * var8, glass);
         vr.outline(var18, var19, var28, var29, Math.max(1.0F, var8 * 0.9F), outline, 12.0F * var8);
         vr.rect(var18 + 4.0F * var8, var19 + var29 * 0.25F, 3.0F * var8, var29 * 0.5F, accent, 1.5F * var8);

         for (int var20 = 0; var20 < var1.size(); var20++) {
            AntiVanish.VanishHudEntry var21 = var1.get(var20);
            String var22 = AntiVanish.hudTag(var21);
            boolean var23 = "ALERT".equals(var22) || "VANISH".equals(var22);
            float var24 = var19 + 4.0F * var8 + (float)var20 * var13;
            int tagColor = var23 ? Up.replAlpha(WARN, (int)(255.0F * shown)) : Up.getColor(255, 255, 255, (int)(140.0F * shown));
            var9.draw(var22, var18 + var12, var24 + (var13 - var11) / 2.0F, var11, tagColor);
            var9.draw(
               AntiVanish.hudValue(var21),
               var18 + var12 + var14 + 10.0F * var8,
               var24 + (var13 - var10) / 2.0F - var8,
               var10,
               Up.getColor(255, 255, 255, (int)(242.0F * shown))
            );
         }
      }
   }
}
