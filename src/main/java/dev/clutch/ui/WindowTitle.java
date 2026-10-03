package dev.clutch.ui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

@Environment(EnvType.CLIENT)
public final class WindowTitle {
   private static final String PREFIX = "Minecraft 1.21.11 | ";
   private static final String WORD = "Clutch Client";
   private static final long DELETE_MS = 260L;
   private static final long TYPE_MS = 150L;
   private static final long HOLD_FULL_MS = 1400L;
   private static final long HOLD_BLANK_MS = 800L;
   private static long lastMs;
   private static int shown = WORD.length();
   private static boolean deleting = true;
   private static long holdUntil;

   private WindowTitle() {
   }

   public static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         long now = System.currentTimeMillis();
         if (now < holdUntil) {
            return;
         }
         long step = deleting ? DELETE_MS : TYPE_MS;
         if (now - lastMs < step) {
            return;
         }
         lastMs = now;
         if (deleting) {
            shown--;
            if (shown <= 0) {
               shown = 0;
               deleting = false;
               holdUntil = now + HOLD_BLANK_MS;
            }
         } else {
            shown++;
            if (shown >= WORD.length()) {
               shown = WORD.length();
               deleting = true;
               holdUntil = now + HOLD_FULL_MS;
            }
         }
         try {
            if (client != null && client.getWindow() != null) {
               client.getWindow().setTitle(PREFIX + WORD.substring(0, shown));
            }
         } catch (Throwable ignored) {
         }
      });
   }
}
