package dev.clutch.module.impl.display.hud;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.InputUtil;
import dev.clutch.Client;
import dev.clutch.module.Module;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/** Chips that preview the keybinds currently being held. */
public class BindPreview extends PillElement {
   private static final float CHIP_H = 24.0F;
   private static final float CHIP_MIN_W = 50.0F;
   private static final float CHIP_GAP = 6.0F;
   private static final long ANIM_MS = 220L;

   private final Map<Integer, Chip> chips = new LinkedHashMap<>();
   private final HashSet<Integer> live = new HashSet<>();

   public BindPreview(Vf drag) {
      super("BindPreview", drag);
   }

   @Override
   protected float rounding() {
      return 9.0F;
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && (this.hasBinds() || !this.chips.isEmpty()
         || this.mc.currentScreen instanceof ChatScreen);
   }

   private boolean hasBinds() {
      for (Module module : Client.get().moduleManager().values()) {
         if (module.isEnabled() && module.getKey() != -1 && isDown(module.getKey())) {
            return true;
         }
      }
      return false;
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      if (this.mc.player == null) {
         return;
      }
      long now = System.currentTimeMillis();
      this.sync(now);
      if (this.chips.isEmpty()) {
         if (HudElement.editorMode) {
            this.width = 80;
            this.height = (int)CHIP_H;
            this.drawPill(context, alpha);
         } else {
            this.width = 1;
            this.height = 1;
         }
         return;
      }

      Yt font = HudFonts.BOLD;
      float cursor = this.x;
      float contentWidth = 0.0F;
      int visible = 0;
      for (Chip chip : this.chips.values()) {
         float presence = presence(chip, now);
         if (presence <= 0.01F) {
            continue;
         }
         float eased = HudStyle.easeOutCubic(presence);
         float chipWidth = chipWidth(font, chip.keyName);
         float animatedWidth = chipWidth * eased;
         float opacity = alpha * eased;
         vr.blur(cursor, this.y, animatedWidth, CHIP_H, 1.0F, 8.0F, HudStyle.background(opacity, moduleBackgroundAlpha()));
         vr.rect(cursor, this.y, animatedWidth, CHIP_H, HudStyle.background(opacity, moduleBackgroundAlpha()), 8.0F);
         vr.outline(cursor, this.y, animatedWidth, CHIP_H, 0.6F, HudStyle.outline(opacity), 8.0F);
         if (animatedWidth > 30.55F) {
            float keyWidth = font.getWidth(chip.keyName, 7.5F);
            float groupWidth = 9.0F + keyWidth;
            float itemX = cursor + (animatedWidth - groupWidth) / 2.0F;
            float centerY = this.y + CHIP_H / 2.0F;
            vr.rect(itemX, centerY - 1.0F, 2.0F, 2.0F, HudStyle.dot(opacity), 1.0F);
            font.draw(chip.keyName, itemX + 8.0F, HudStyle.textY(font, 7.5F, centerY), 7.5F, HudStyle.text(opacity));
         }
         cursor += animatedWidth + CHIP_GAP * eased;
         contentWidth += animatedWidth;
         if (visible++ > 0) {
            contentWidth += CHIP_GAP * eased;
         }
      }
      this.width = Math.max(1, (int)Math.ceil(contentWidth));
      this.height = (int)CHIP_H;
   }

   private void sync(long now) {
      this.live.clear();
      for (Module module : Client.get().moduleManager().values()) {
         if (module.isEnabled() && module.getKey() != -1 && isDown(module.getKey())) {
            this.live.add(module.getKey());
            this.updateChip(now, module.getKey(), formatKey(module.getKey()));
         }
      }
      if (this.live.isEmpty() && this.mc.currentScreen instanceof ChatScreen) {
         this.live.add(-1);
         this.updateChip(now, -1, "X");
      }
      Iterator<Map.Entry<Integer, Chip>> iterator = this.chips.entrySet().iterator();
      while (iterator.hasNext()) {
         Chip chip = iterator.next().getValue();
         if (!this.live.contains(chip.key)) {
            if (chip.disappearAt < 0L) {
               chip.disappearAt = now - (long)((1.0F - presence(chip, now)) * ANIM_MS);
            } else if (now - chip.disappearAt > ANIM_MS) {
               iterator.remove();
            }
         }
      }
   }

   private void updateChip(long now, int key, String keyName) {
      Chip chip = this.chips.get(key);
      if (chip == null) {
         chip = new Chip();
         chip.key = key;
         chip.appearAt = now;
         this.chips.put(key, chip);
      } else if (chip.disappearAt >= 0L) {
         chip.appearAt = now - (long)(presence(chip, now) * ANIM_MS);
         chip.disappearAt = -1L;
      }
      chip.keyName = keyName;
   }

   private static boolean isDown(int key) {
      if (key < 0) {
         return false;
      }
      return InputUtil.isKeyPressed(net.minecraft.client.MinecraftClient.getInstance().getWindow(), key);
   }

   private static float presence(Chip chip, long now) {
      return chip.disappearAt >= 0L
         ? 1.0F - Math.min(1.0F, (float)(now - chip.disappearAt) / ANIM_MS)
         : Math.min(1.0F, (float)(now - chip.appearAt) / ANIM_MS);
   }

   private static float chipWidth(Yt font, String key) {
      return Math.max(CHIP_MIN_W, 32.0F + font.getWidth(key, 7.5F) + 8.0F);
   }

   private static String formatKey(int key) {
      try {
         String formatted = InputUtil.Type.KEYSYM.createFromCode(key).getLocalizedText().getString()
            .toUpperCase(Locale.US).replace("NUMPAD", "NUM").replace(" ", "");
         return "`".equals(formatted) ? "GRAVE" : formatted;
      } catch (Exception exception) {
         return "?";
      }
   }

   private static final class Chip {
      int key;
      String keyName = "";
      long appearAt;
      long disappearAt = -1L;
   }
}
