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

/** Active keybinds panel. */
public class Hotkeys extends PillElement {
   private static final long ROW_ANIM_MS = 220L;

   private final Map<String, Row> rows = new LinkedHashMap<>();
   private final HashSet<String> live = new HashSet<>();
   private float panelP;
   private float smoothWidth = -1.0F;
   private long lastFrame = -1L;

   public Hotkeys(Vf drag) {
      super("Hotkeys", drag);
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && (this.hasBinds()
         || this.mc.currentScreen instanceof ChatScreen || !this.rows.isEmpty() || this.panelP > 0.02F);
   }

   private boolean hasBinds() {
      for (Module module : Client.get().moduleManager().values()) {
         if (module.isEnabled() && module.getKey() != -1 && module != dev.clutch.module.impl.render.InterFace.getInstance()) {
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
      float dt = this.lastFrame < 0L ? 16.0F : Math.min((float)(now - this.lastFrame), 100.0F);
      this.lastFrame = now;
      this.sync(now);
      boolean content = !this.rows.isEmpty();
      this.panelP += ((content ? 1.0F : 0.0F) - this.panelP) * (1.0F - (float)Math.exp(-dt / 55.0F));
      this.panelP = Math.max(0.0F, Math.min(1.0F, this.panelP));
      boolean editing = HudElement.editorMode;
      if (!content && this.panelP <= 0.02F && !editing) {
         return;
      }

      float a = editing ? alpha : alpha * HudStyle.easeOutCubic(this.panelP);
            float targetWidth = HudFonts.iconWidth(HudFonts.HOTKEY, HudFonts.HEADER_ICON) + this.dotBlockWidth() + HudFonts.BOLD.getWidth("Hotkeys", HudFonts.TEXT);
      float rowsHeight = 0.0F;
      float maxPresence = 0.0F;
      for (Row row : this.rows.values()) {
         float p = presence(row, now);
         rowsHeight += 13.0F * p;
         maxPresence = Math.max(maxPresence, p);
         targetWidth = Math.max(targetWidth, rowWidth(row));
      }
      targetWidth += 16.0F;
      if (this.smoothWidth < 0.0F) {
         this.smoothWidth = targetWidth;
      }
      this.smoothWidth += (targetWidth - this.smoothWidth) * (1.0F - (float)Math.exp(-dt / 70.0F));
      this.width = (int)Math.ceil(this.smoothWidth);
      this.height = (int)Math.ceil(29.0F + (rowsHeight > 0.1F ? 6.0F * maxPresence + rowsHeight : 0.0F));

      this.drawPill(context, a);
      this.drawHeader(context, HudFonts.HOTKEY, "Hotkeys", a);

      float rowY = this.y + 9.0F + 11.0F + 6.0F * maxPresence;
      for (Row row : this.rows.values()) {
         float p = presence(row, now);
         if (p <= 0.01F) {
            continue;
         }
         float eased = HudStyle.easeOutCubic(p);
         float rowCenter = rowY + 13.0F * p / 2.0F;
         float rowCursor = this.x + 9.0F - (1.0F - eased) * 5.0F;
         rowCursor = HudFonts.drawIcon(context, row.icon, rowCursor, rowCenter, 5.5F, HudStyle.text(a * eased));
         rowCursor = this.drawDot(context, rowCursor, rowCenter, a * eased);
         HudFonts.BOLD.draw(row.name, rowCursor, this.textY(HudFonts.TEXT, rowCenter), HudFonts.TEXT, HudStyle.text(a * eased));

         float badgeWidth = HudFonts.BOLD.getWidth(row.key, HudFonts.BADGE) + 6.0F;
         float badgeX = this.x + this.width - 9.0F - badgeWidth;
         vr.rect(badgeX, rowCenter - 4.25F, badgeWidth, 8.5F, HudStyle.badgeBackground(a * eased), 2.5F);
         HudFonts.BOLD.draw(row.key, badgeX + 3.0F, this.textY(HudFonts.BADGE, rowCenter), HudFonts.BADGE, HudStyle.badgeText(a * eased));
         rowY += 13.0F * p;
      }
   }

   private void sync(long now) {
      this.live.clear();
      for (Module module : Client.get().moduleManager().values()) {
         if (module.isEnabled() && module.getKey() != -1
            && module != dev.clutch.module.impl.render.InterFace.getInstance()) {
            this.update(now, module.getName(), formatKey(module.getKey()), HudFonts.categoryIcon(module.getCategory()));
         }
      }
      if (this.live.isEmpty() && this.mc.currentScreen instanceof ChatScreen) {
         this.update(now, "AttackAura", "X", HudFonts.CAT_COMBAT);
         this.update(now, "Speed", "B", HudFonts.CAT_MOVEMENT);
      }
      Iterator<Map.Entry<String, Row>> iterator = this.rows.entrySet().iterator();
      while (iterator.hasNext()) {
         Row row = iterator.next().getValue();
         if (!this.live.contains(row.name)) {
            if (row.disappearAt < 0L) {
               row.disappearAt = now - (long)((1.0F - presence(row, now)) * ROW_ANIM_MS);
            } else if (now - row.disappearAt > ROW_ANIM_MS) {
               iterator.remove();
            }
         }
      }
   }

   private void update(long now, String name, String key, String icon) {
      this.live.add(name);
      Row row = this.rows.get(name);
      if (row == null) {
         row = new Row();
         row.name = name;
         row.appearAt = now;
         this.rows.put(name, row);
      } else if (row.disappearAt >= 0L) {
         row.appearAt = now - (long)(presence(row, now) * ROW_ANIM_MS);
         row.disappearAt = -1L;
      }
      row.key = key;
      row.icon = icon;
   }

   private static float presence(Row row, long now) {
      return row.disappearAt >= 0L
         ? 1.0F - Math.min(1.0F, (float)(now - row.disappearAt) / ROW_ANIM_MS)
         : Math.min(1.0F, (float)(now - row.appearAt) / ROW_ANIM_MS);
   }

   private static float rowWidth(Row row) {
      return HudFonts.iconWidth(row.icon, 5.5F) + 9.0F
         + HudFonts.BOLD.getWidth(row.name, HudFonts.TEXT)
         + 10.0F + HudFonts.BOLD.getWidth(row.key, HudFonts.BADGE) + 6.0F;
   }

   private static String formatKey(int key) {
      try {
         return InputUtil.Type.KEYSYM.createFromCode(key).getLocalizedText().getString()
            .toUpperCase(Locale.US).replace("NUMPAD", "NUM").replace(" ", "");
      } catch (Exception exception) {
         return "?";
      }
   }

   private static final class Row {
      String name;
      String key = "";
      String icon = HudFonts.CAT_OTHER;
      long appearAt;
      long disappearAt = -1L;
   }
}
