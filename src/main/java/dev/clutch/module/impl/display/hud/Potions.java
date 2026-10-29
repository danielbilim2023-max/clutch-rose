package dev.clutch.module.impl.display.hud;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.util.Identifier;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/** Active status effects panel. */
public class Potions extends PillElement {
   private static final long ROW_ANIM_MS = 220L;

   private final Map<String, Row> rows = new LinkedHashMap<>();
   private final HashSet<String> live = new HashSet<>();
   private float panelP;
   private float smoothWidth = -1.0F;
   private long lastFrame = -1L;

   public Potions(Vf drag) {
      super("Potions", drag);
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && (!this.mc.player.getStatusEffects().isEmpty()
         || this.mc.currentScreen instanceof ChatScreen || !this.rows.isEmpty() || this.panelP > 0.02F);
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
            float headerWidth = HudFonts.iconWidth(HudFonts.EFFECTS, HudFonts.HEADER_ICON) + this.dotBlockWidth() + HudFonts.BOLD.getWidth("Potions", HudFonts.TEXT);
      float targetWidth = headerWidth;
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

      float viewportWidth = this.mc.getWindow().getScaledWidth();
      float viewportHeight = this.mc.getWindow().getScaledHeight();
      this.x = Math.max(8.0F, Math.min(this.drag.position.x, viewportWidth - this.width - 8.0F));
      this.y = viewportHeight - 40.0F - this.height;
      this.drag.position.x = this.x;
      this.drag.position.y = this.y;

      this.drawPill(context, a);
      this.drawHeader(context, HudFonts.EFFECTS, "Potions", a);

      float rowY = this.y + 9.0F + 11.0F + 6.0F * maxPresence;
      for (Row row : this.rows.values()) {
         float p = presence(row, now);
         if (p <= 0.01F) {
            continue;
         }
         float eased = HudStyle.easeOutCubic(p);
         float rowCenter = rowY + 13.0F * p / 2.0F;
         float rowCursor = this.x + 9.0F - (1.0F - eased) * 5.0F;
         if (row.texture != null) {
            vr.texture(row.texture, rowCursor, rowCenter - 4.0F, 8.0F, 8.0F, 1.0F, 0.0F, HudStyle.white(a * eased));
         }
         rowCursor += 8.0F;
         rowCursor = this.drawDot(context, rowCursor, rowCenter, a * eased);
         HudFonts.BOLD.draw(row.name, rowCursor, this.textY(HudFonts.TEXT, rowCenter), HudFonts.TEXT, HudStyle.text(a * eased));
         rowCursor += HudFonts.BOLD.getWidth(row.name, HudFonts.TEXT);
         if (row.level != null) {
            HudFonts.BOLD.draw(row.level, rowCursor + 2.5F, this.textY(HudFonts.TEXT, rowCenter), HudFonts.TEXT, HudStyle.dimText(a * eased));
         }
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
      for (StatusEffectInstance effect : this.mc.player.getStatusEffects()) {
         String key = effect.getEffectType().getKey()
            .map(reference -> reference.getValue().toString())
            .orElseGet(() -> effect.getEffectType().value().getName().getString());
         String name = effect.getEffectType().value().getName().getString();
         String level = effect.getAmplifier() > 0 ? Integer.toString(effect.getAmplifier() + 1) : null;
         Identifier sprite = InGameHud.getEffectTexture(effect.getEffectType());
         Identifier texture = Identifier.of(sprite.getNamespace(), "textures/" + sprite.getPath() + ".png");
         this.update(now, key + ":" + effect.getAmplifier(), texture, name, level, duration(effect));
      }
      if (this.live.isEmpty() && this.mc.currentScreen instanceof ChatScreen) {
         this.update(now, "demo_speed", null, "Speed", "2", "1:23");
         this.update(now, "demo_haste", null, "Haste", null, "0:56");
         this.update(now, "demo_invis", null, "Invisibility", null, "**:**");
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

   private void update(long now, String key, Identifier texture, String name, String level, String time) {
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
      row.texture = texture;
      row.name = name;
      row.level = level;
      row.time = time;
   }

   private static float presence(Row row, long now) {
      return row.disappearAt >= 0L
         ? 1.0F - Math.min(1.0F, (float)(now - row.disappearAt) / ROW_ANIM_MS)
         : Math.min(1.0F, (float)(now - row.appearAt) / ROW_ANIM_MS);
   }

   private static float rowWidth(Row row) {
      float width = 9.0F + 9.0F + HudFonts.BOLD.getWidth(row.name, HudFonts.TEXT);
      if (row.level != null) {
         width += 2.5F + HudFonts.BOLD.getWidth(row.level, HudFonts.TEXT);
      }
      return width + 10.0F + HudFonts.BOLD.getWidth(row.time, HudFonts.BADGE) + 6.0F;
   }

   private static String duration(StatusEffectInstance effect) {
      if (effect.isInfinite()) {
         return "**:**";
      }
      int seconds = effect.getDuration() / 20;
      return String.format("%d:%02d", seconds / 60, seconds % 60);
   }

   private static final class Row {
      String key;
      String name;
      String level;
      String time = "";
      Identifier texture;
      long appearAt;
      long disappearAt = -1L;
   }
}
