package dev.clutch.module.impl.display.hud;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.DrawContext;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/** Centered glass toasts for module toggles, configs and manual notices. */
public class Notifications extends PillElement {
   private static final long LIFETIME_MS = 2500L;
   private static final long ANIM_MS = 200L;
   private static final int MAX_TOASTS = 6;
   private static final List<Toast> TOASTS = new CopyOnWriteArrayList<>();

   public static void info(String message) {
      push(new Toast(Type.INFO, List.of(new Part(message, false))));
   }

   public static void module(String moduleName, boolean enabled) {
      push(new Toast(enabled ? Type.TOGGLE_ON : Type.TOGGLE_OFF, List.of(
         new Part("Module ", false),
         new Part(moduleName, true),
         new Part(enabled ? " enabled" : " disabled", false)
      )));
   }

   public static void config(String configName) {
      push(new Toast(Type.CONFIG, List.of(
         new Part("Config ", false),
         new Part(configName, true),
         new Part(" loaded", false)
      )));
   }

   private static void push(Toast toast) {
      while (TOASTS.size() >= MAX_TOASTS) {
         TOASTS.remove(0);
      }
      TOASTS.add(toast);
   }

   public Notifications(Vf drag) {
      super("Notifications", drag);
   }

   @Override
   public boolean visible() {
      return !TOASTS.isEmpty();
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      if (TOASTS.isEmpty()) {
         this.width = 120;
         this.height = 23;
         return;
      }
      long now = System.currentTimeMillis();
            float screenWidth = this.mc.getWindow().getScaledWidth();
      float stackY = this.drag.position.y;
      float maxWidth = 0.0F;
      float startY = stackY;

      for (Toast toast : TOASTS) {
         if (toast.removeAt < 0L && now - toast.createdAt >= LIFETIME_MS) {
            toast.removeAt = now;
         }
         float presence = presence(toast, now);
         if (toast.removeAt >= 0L && presence <= 0.001F) {
            TOASTS.remove(toast);
            continue;
         }
         float eased = HudStyle.easeOutCubic(presence);
         float a = alpha * eased;
         float textWidth = 0.0F;
         for (Part part : toast.parts) {
            textWidth += HudFonts.BOLD.getWidth(part.text, HudFonts.TEXT);
         }
         float iconWidth = switch (toast.type) {
            case INFO -> HudFonts.iconWidth(HudFonts.BELL, 6.5F);
            case CONFIG -> HudFonts.iconWidth(HudFonts.CONFIG, 8.0F);
            default -> 11.0F;
         };
         float toastWidth = 10.0F + iconWidth + this.dotBlockWidth() + textWidth + 10.0F;
         maxWidth = Math.max(maxWidth, toastWidth);
         float toastX = screenWidth / 2.0F - toastWidth / 2.0F;
         float toastY = startY - (1.0F - eased) * 6.0F;
         if (Float.isNaN(toast.curY)) {
            toast.curY = startY;
         }
         toast.curY += (startY - toast.curY) * 0.25F;
         toastY = toast.curY - (1.0F - eased) * 6.0F;

         vr.blur(toastX, toastY, toastWidth, 23.0F, 1.0F, 11.5F, HudStyle.background(a, moduleBackgroundAlpha()));
         vr.rect(toastX, toastY, toastWidth, 23.0F, HudStyle.background(a, moduleBackgroundAlpha()), 11.5F);
         vr.outline(toastX, toastY, toastWidth, 23.0F, 0.6F, HudStyle.outline(a), 11.5F);
         float center = toastY + 11.5F;
         float cursor = toastX + 10.0F;
         switch (toast.type) {
            case INFO -> HudFonts.drawIcon(context, HudFonts.BELL, cursor, center, 6.5F, HudStyle.accent(a));
            case CONFIG -> HudFonts.drawIcon(context, HudFonts.CONFIG, cursor, center, 8.0F, HudStyle.accent(a));
            case TOGGLE_ON -> drawToggle(context, cursor, center, true, a);
            case TOGGLE_OFF -> drawToggle(context, cursor, center, false, a);
         }
         cursor += iconWidth;
         cursor = this.drawDot(context, cursor, center, a);
         for (Part part : toast.parts) {
            HudFonts.BOLD.draw(part.text, cursor, this.textY(HudFonts.TEXT, center), HudFonts.TEXT,
               part.accent ? HudStyle.accent(a) : HudStyle.text(a));
            cursor += HudFonts.BOLD.getWidth(part.text, HudFonts.TEXT);
         }
         startY += 28.0F * eased;
      }

      this.width = (int)Math.max(60.0F, maxWidth);
      this.height = (int)Math.max(23.0F, startY - stackY - 6.0F);
      this.x = (int)(screenWidth / 2.0F - this.width / 2.0F);
      this.drag.position.x = this.x;
      this.drag.position.y = stackY;
   }

   private static void drawToggle(DrawContext context, float x, float centerY, boolean on, float alpha) {
      float trackY = centerY - 3.25F;
      int trackColor = on ? HudStyle.accent(alpha) : HudStyle.badgeBackground(alpha);
      vr.rect(x, trackY, 11.0F, 6.5F, trackColor, 3.25F);
      float knobX = on ? x + 11.0F - 1.0F - 4.5F : x + 1.0F;
      vr.rect(knobX, trackY + 1.0F, 4.5F, 4.5F, HudStyle.white(alpha), 2.25F);
   }

   private static float presence(Toast toast, long now) {
      return toast.removeAt >= 0L
         ? 1.0F - Math.min(1.0F, (float)(now - toast.removeAt) / ANIM_MS)
         : Math.min(1.0F, (float)(now - toast.createdAt) / ANIM_MS);
   }

   private record Part(String text, boolean accent) {
   }

   private static final class Toast {
      final Type type;
      final List<Part> parts;
      long createdAt = System.currentTimeMillis();
      long removeAt = -1L;
      float curY = Float.NaN;

      Toast(Type type, List<Part> parts) {
         this.type = type;
         this.parts = parts;
      }
   }

   private enum Type {
      INFO, CONFIG, TOGGLE_ON, TOGGLE_OFF
   }
}
