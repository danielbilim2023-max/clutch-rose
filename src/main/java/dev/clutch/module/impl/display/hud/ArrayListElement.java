package dev.clutch.module.impl.display.hud;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import dev.clutch.Client;
import dev.clutch.module.Module;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.Setting;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;

/** Right-aligned "Modules" panel with a header, count and one row per enabled module. */
public class ArrayListElement extends PillElement {
   private static final float HEADER_H = 24.0F;
   private static final float ROW_H = 15.0F;
   private static final float BOTTOM_PAD = 7.0F;

   private final Map<Module, Row> rows = new LinkedHashMap<>();
   private final Map<Module, List<ModeSetting>> modes = new LinkedHashMap<>();
   private float panelHeight = HEADER_H + BOTTOM_PAD;
   private float panelWidth = 80.0F;
   private long lastFrame;

   public ArrayListElement(Vf drag) {
      super("ArrayList", drag);
   }

   @Override
   protected float rounding() {
      return 8.0F;
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && !this.rows.isEmpty();
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      InterFace interFace = InterFace.getInstance();
      long now = System.currentTimeMillis();
      float dt = this.lastFrame == 0L ? 16.0F : Math.min((float)(now - this.lastFrame), 100.0F);
      this.lastFrame = now;
      this.sync(interFace);

      int visibleCount = 0;
      float rowFont = interFace.arrayListFontSize.getValue();
      float widest = HudFonts.BOLD.getWidth("Modules", 7.5F) + 34.0F;
      for (Row row : this.rows.values()) {
         row.alpha = HudStyle.approach(row.alpha, row.enabled ? 1.0F : 0.0F,
            1.0F - (float)Math.exp(-dt / Math.max(40.0F, interFace.arrayListAnimation.getValue())));
         if (row.alpha <= 0.01F) {
            continue;
         }
         if (row.enabled) {
            visibleCount++;
         }
         widest = Math.max(widest, HudFonts.BOLD.getWidth(row.name, rowFont)
            + (row.mode.isEmpty() ? 0.0F : 4.0F + HudFonts.BOLD.getWidth(row.mode, 5.5F)));
      }

      float targetWidth = Math.max(96.0F, widest + 20.0F);
      float targetHeight = HEADER_H + Math.max(1, visibleCount) * ROW_H + BOTTOM_PAD;
      if (!this.rows.isEmpty()) {
         targetHeight = HEADER_H + visibleCount * ROW_H + BOTTOM_PAD;
      }
      float animation = 1.0F - (float)Math.exp(-dt / 90.0F);
      this.panelWidth += (targetWidth - this.panelWidth) * animation;
      this.panelHeight += (targetHeight - this.panelHeight) * animation;
      this.width = Math.max(1, (int)Math.ceil(this.panelWidth));
      this.height = Math.max(1, (int)Math.ceil(this.panelHeight));

      float viewportWidth = this.mc.getWindow().getScaledWidth();
      boolean alignRight = this.drag.position.x + this.width / 2.0F >= viewportWidth / 2.0F;
      this.x = alignRight
         ? viewportWidth - this.width - 8.0F
         : Math.max(8.0F, Math.min(this.drag.position.x, viewportWidth - this.width - 8.0F));
      this.drag.position.x = this.x;

      int background = dev.clutch.utils.misc.Up.getColor(10, 11, 16,
         Math.round(interFace.arrayListBackgroundAlpha.getValue() * alpha));
      vr.blur(this.x, this.y, this.width, this.height, 1.0F, 8.0F, background);
      vr.rect(this.x, this.y, this.width, this.height, background, 8.0F);
      vr.outline(this.x, this.y, this.width, this.height, 0.6F, HudStyle.outline(alpha), 8.0F);
      vr.rect(this.x + 6.0F, this.y + 0.8F, this.width - 12.0F, 0.8F,
         HudStyle.white(alpha * 0.10F), 0.4F);

      float headerCenter = this.y + HEADER_H / 2.0F;
      HudFonts.BOLD.draw("Modules", this.x + 10.0F,
         this.textY(7.5F, headerCenter), 7.5F, HudStyle.white(alpha));
      String count = Integer.toString(visibleCount);
      float countWidth = Math.max(14.0F, HudFonts.BOLD.getWidth(count, 5.5F) + 8.0F);
      vr.rect(this.x + this.width - 10.0F - countWidth, headerCenter - 5.5F,
         countWidth, 11.0F, HudStyle.badgeBackground(alpha), 3.5F);
      float countTextWidth = HudFonts.BOLD.getWidth(count, 5.5F);
      HudFonts.BOLD.draw(count, this.x + this.width - 10.0F - countWidth / 2.0F - countTextWidth / 2.0F,
         this.textY(5.5F, headerCenter), 5.5F, HudStyle.dimText(alpha));
      vr.rect(this.x + 8.0F, this.y + HEADER_H - 0.5F, this.width - 16.0F, 0.7F,
         HudStyle.white(alpha * 0.07F), 0.35F);

      if (interFace.arrayListSideBar.getValue()) {
         vr.rect(this.x + 3.0F, this.y + HEADER_H + 2.0F, 2.0F,
            this.height - HEADER_H - 8.0F, HudStyle.accent(alpha * 0.8F), 1.0F);
      }
      float rowY = this.y + HEADER_H;
      for (Row row : this.rows.values()) {
         if (row.alpha <= 0.01F) {
            continue;
         }
         float opacity = alpha * row.alpha;
         float rowCenter = rowY + ROW_H / 2.0F;
         float cursor = this.x + 10.0F;
         HudFonts.BOLD.draw(row.name, cursor, this.textY(rowFont, rowCenter), rowFont,
            this.nameColor(interFace, opacity));
         cursor += HudFonts.BOLD.getWidth(row.name, rowFont);
         if (!row.mode.isEmpty()) {
            HudFonts.BOLD.draw(row.mode, cursor + 4.0F, this.textY(5.5F, rowCenter), 5.5F,
               HudStyle.dimText(opacity));
         }
         vr.rect(this.x + 8.0F, rowY + ROW_H - 0.4F, this.width - 16.0F, 0.6F,
            HudStyle.white(opacity * 0.05F), 0.3F);
         rowY += ROW_H;
      }
   }

   private int nameColor(InterFace interFace, float alpha) {
      String mode = interFace.arrayListColorMode.getValue();
      if ("Accent".equalsIgnoreCase(mode)) return HudStyle.accent(alpha);
      if ("Gradient".equalsIgnoreCase(mode)) {
         return dev.clutch.utils.misc.Up.replAlpha(dev.clutch.utils.misc.Up.interpolateColor(
            dev.clutch.utils.misc.Up.getColor(235, 238, 245, 255),
            dev.clutch.utils.misc.Up.getColor(150, 180, 255, 255), 0.35F), alpha);
      }
      return HudStyle.text(alpha);
   }

   private void sync(InterFace interFace) {
      for (Row row : this.rows.values()) {
         row.enabled = false;
      }
      for (Module module : Client.get().moduleManager().values()) {
         if (!module.isEnabled() || module.isHidden() || module == interFace) {
            continue;
         }
         Row row = this.rows.get(module);
         if (row == null) {
            row = new Row(module);
            this.rows.put(module, row);
         }
         row.enabled = true;
         row.name = module.getName();
         row.mode = interFace.arrayListShowModes.getValue() ? this.selectedMode(module) : "";
      }
      Iterator<Map.Entry<Module, Row>> iterator = this.rows.entrySet().iterator();
      while (iterator.hasNext()) {
         Row row = iterator.next().getValue();
         if (!row.enabled && row.alpha <= 0.01F) {
            iterator.remove();
         }
      }
   }

   private String selectedMode(Module module) {
      for (ModeSetting setting : this.modes.computeIfAbsent(module, ignored -> {
         List<ModeSetting> result = new ArrayList<>();
         for (Setting<?> candidate : module.getSettings()) {
            if (candidate instanceof ModeSetting mode) {
               result.add(mode);
            }
         }
         return result;
      })) {
         if (setting.getVisible().get()) {
            String value = setting.getValue();
            if (value != null && !value.isBlank() && !"None".equalsIgnoreCase(value)) {
               return value;
            }
         }
      }
      return "";
   }

   private static final class Row {
      final Module module;
      String name;
      String mode = "";
      float alpha;
      boolean enabled;

      Row(Module module) {
         this.module = module;
         this.name = module.getName();
      }
   }
}
