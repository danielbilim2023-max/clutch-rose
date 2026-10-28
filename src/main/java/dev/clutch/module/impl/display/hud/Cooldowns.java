package dev.clutch.module.impl.display.hud;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import dev.clutch.mixin.ItemCooldownEntryAccessor;
import dev.clutch.mixin.ItemCooldownManagerAccessor;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/** Active vanilla item cooldowns panel. */
public class Cooldowns extends PillElement {
   private static final long ROW_ANIM_MS = 220L;

   private final Map<String, Row> rows = new LinkedHashMap<>();
   private final HashSet<String> live = new HashSet<>();
   private float panelP;
   private float smoothWidth = -1.0F;
   private long lastFrame = -1L;

   public Cooldowns(Vf drag) {
      super("Cooldowns", drag);
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && (this.hasCooldowns()
         || this.mc.currentScreen instanceof ChatScreen || !this.rows.isEmpty() || this.panelP > 0.02F);
   }

   private boolean hasCooldowns() {
      if (this.mc.player == null) {
         return false;
      }
      ItemCooldownManager manager = this.mc.player.getItemCooldownManager();
      return manager instanceof ItemCooldownManagerAccessor accessor
         && !accessor.clutch$entries().isEmpty();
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
            float targetWidth = HudFonts.iconWidth(HudFonts.COOLDOWN, HudFonts.HEADER_ICON) + this.dotBlockWidth() + HudFonts.BOLD.getWidth("Cooldowns", HudFonts.TEXT);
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
      this.drawHeader(context, HudFonts.COOLDOWN, "Cooldowns", a);

      float rowY = this.y + 9.0F + 11.0F + 6.0F * maxPresence;
      for (Row row : this.rows.values()) {
         float p = presence(row, now);
         if (p <= 0.01F) {
            continue;
         }
         float eased = HudStyle.easeOutCubic(p);
         float rowCenter = rowY + 13.0F * p / 2.0F;
         float rowCursor = this.x + 9.0F - (1.0F - eased) * 5.0F;
         if (row.stack != null && !row.stack.isEmpty()) {
            drawItem(context, row.stack, rowCursor, rowCenter - 4.0F, 8.0F);
         }
         rowCursor += 8.0F;
         rowCursor = this.drawDot(context, rowCursor, rowCenter, a * eased);
         HudFonts.BOLD.draw(row.name, rowCursor, this.textY(HudFonts.TEXT, rowCenter), HudFonts.TEXT, HudStyle.text(a * eased));
         this.drawBadge(context, row, rowCenter, a * eased);
         rowY += 13.0F * p;
      }
   }

   private void drawBadge(DrawContext context, Row row, float center, float alpha) {
      float textWidth = HudFonts.BOLD.getWidth(row.time, HudFonts.BADGE);
      float badgeWidth = textWidth + 6.0F;
      float badgeX = this.x + this.width - 9.0F - badgeWidth;
      vr.rect(badgeX, center - 4.25F, badgeWidth, 8.5F, HudStyle.badgeBackground(alpha), 2.5F);
      HudFonts.BOLD.draw(row.time, badgeX + 3.0F, this.textY(HudFonts.BADGE, center), HudFonts.BADGE, HudStyle.badgeText(alpha));
   }

   private void sync(long now) {
      this.live.clear();
      ItemCooldownManager manager = this.mc.player.getItemCooldownManager();
      if (!(manager instanceof ItemCooldownManagerAccessor accessor)) {
         return;
      }
      int tick = accessor.clutch$tick();
      for (Map.Entry<Identifier, Object> entry : accessor.clutch$entries().entrySet()) {
         if (!(entry.getValue() instanceof ItemCooldownEntryAccessor cooldown)) {
            continue;
         }
         int remaining = cooldown.clutch$endTick() - tick;
         if (remaining <= 0) {
            continue;
         }
         Identifier id = entry.getKey();
         Item item = Registries.ITEM.get(id);
         if (item == null || item == Items.AIR) {
            continue;
         }
         this.update(now, id.toString(), item.getDefaultStack(), item.getName().getString(), formatTicks(remaining));
      }
      if (this.live.isEmpty() && this.mc.currentScreen instanceof ChatScreen) {
         this.update(now, "demo_gapple", Items.GOLDEN_APPLE.getDefaultStack(), "Golden Apple", "1:23");
         this.update(now, "demo_pearl", Items.ENDER_PEARL.getDefaultStack(), "Ender Pearl", "0:56");
      }

      Iterator<Map.Entry<String, Row>> iterator = this.rows.entrySet().iterator();
      while (iterator.hasNext()) {
         Row row = iterator.next().getValue();
         if (!this.live.contains(row.key)) {
            if (row.disappearAt < 0L) {
               row.disappearAt = now - (long)((1.0F - presence(row, now)) * ROW_ANIM_MS);
            } else if (now - row.disappearAt > ROW_ANIM_MS) {
               iterator.remove();
            }
         }
      }
   }

   private void update(long now, String key, ItemStack stack, String name, String time) {
      this.live.add(key);
      Row row = this.rows.get(key);
      if (row == null) {
         row = new Row();
         row.key = key;
         row.appearAt = now;
         this.rows.put(key, row);
      } else if (row.disappearAt >= 0L) {
         row.appearAt = now - (long)(presence(row, now) * ROW_ANIM_MS);
         row.disappearAt = -1L;
      }
      row.stack = stack;
      row.name = name;
      row.time = time;
   }

   private static float presence(Row row, long now) {
      return row.disappearAt >= 0L
         ? 1.0F - Math.min(1.0F, (float)(now - row.disappearAt) / ROW_ANIM_MS)
         : Math.min(1.0F, (float)(now - row.appearAt) / ROW_ANIM_MS);
   }

   private static float rowWidth(Row row) {
      return 9.0F + 9.0F + HudFonts.BOLD.getWidth(row.name, HudFonts.TEXT) + 10.0F + HudFonts.BOLD.getWidth(row.time, HudFonts.BADGE) + 6.0F;
   }

   private static float dotWidth() {
      return 8.0F;
   }

   private static String formatTicks(int ticks) {
      int seconds = ticks / 20;
      return String.format(Locale.US, "%d:%02d", seconds / 60, seconds % 60);
   }

   private static final class Row {
      String key;
      String name;
      String time = "";
      ItemStack stack = ItemStack.EMPTY;
      long appearAt;
      long disappearAt = -1L;
   }
}
