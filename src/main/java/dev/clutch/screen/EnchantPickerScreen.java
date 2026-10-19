package dev.clutch.screen;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import dev.clutch.Client;
import dev.clutch.module.setting.EnchantSelectionSetting;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.GuiFonts;
import dev.clutch.utils.system.Yt;

/**
 * Searchable enchantment picker with a per-enchantment level stepper.
 *
 * <p>Click a row to add or remove it; use {@code -}/{@code +} to set the minimum level the
 * auction item must have. Enchantments come from the world's dynamic registry, so this
 * needs to be opened in-game.</p>
 */
@Environment(EnvType.CLIENT)
public class EnchantPickerScreen extends Screen {
   private static final int ROW_H = 22;
   private static final int PANEL = 0x2AF2F4F8;
   private static final int BORDER = 0x66FFFFFF;
   private static final int LIST_BG = 0x1AFFFFFF;
   private static final int HOVER = 0x33FFFFFF;
   private static final int SELECTED = 0x33FFFFFF;
   private static final int TEXT = 0xFF161A21;
   private static final int DIM = 0xBB39414D;
   private static final int ACCENT = 0xFF7C6CF0;
   private static final float FONT = 7.0F;

   private final EnchantSelectionSetting setting;
   private final Screen parent;
   private final List<EnchantmentEntry> all = new ArrayList<>();
   private final List<EnchantmentEntry> shown = new ArrayList<>();
   private final Yt font = GuiFonts.regular();

   private TextFieldWidget search;
   private int panelX;
   private int panelY;
   private int panelW;
   private int panelH;
   private int listX;
   private int listY;
   private int listW;
   private int listH;
   private double scroll;
   private boolean available;

   public EnchantPickerScreen(EnchantSelectionSetting setting, Screen parent) {
      super(Text.literal("Select Enchantments"));
      this.setting = setting;
      this.parent = parent;
   }

   @Override
   protected void init() {
      this.panelW = Math.min(this.width - 40, 420);
      this.panelH = Math.min(this.height - 40, 340);
      this.panelX = (this.width - this.panelW) / 2;
      this.panelY = (this.height - this.panelH) / 2;
      this.listX = this.panelX + 8;
      this.listY = this.panelY + 50;
      this.listW = this.panelW - 22;
      this.listH = this.panelH - 50 - 18;

      this.loadEnchantments();

      this.search = new TextFieldWidget(this.textRenderer, this.panelX + 12, this.panelY + 28, this.panelW - 24, 16, Text.literal("Search"));
      this.search.setMaxLength(48);
      this.search.setDrawsBackground(false);
      this.search.setEditableColor(0x00000000);
      this.search.setUneditableColor(0x00000000);
      this.search.setChangedListener(ignored -> this.rebuild());
      this.addDrawableChild(this.search);
      this.setInitialFocus(this.search);
      this.rebuild();
   }

   private void loadEnchantments() {
      this.all.clear();
      this.available = false;
      ClientWorld world = this.client == null ? null : this.client.world;
      if (world == null) return;
      try {
         Registry<Enchantment> registry = world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
         for (Identifier id : registry.getIds()) {
            Enchantment enchantment = registry.get(id);
            if (enchantment == null) continue;
            this.all.add(new EnchantmentEntry(id.toString(), enchantment.description().getString(),
               Math.max(1, enchantment.getMaxLevel())));
         }
         this.all.sort(Comparator.comparing(entry -> entry.name, String.CASE_INSENSITIVE_ORDER));
         this.available = true;
      } catch (Throwable ignored) {
         this.available = false;
      }
   }

   private void rebuild() {
      String query = this.search == null ? "" : this.search.getText().trim().toLowerCase(Locale.ROOT);
      this.shown.clear();
      for (EnchantmentEntry entry : this.all) {
         if (query.isEmpty() || entry.name.toLowerCase(Locale.ROOT).contains(query) || entry.id.contains(query)) {
            this.shown.add(entry);
         }
      }
      this.scroll = 0.0;
   }

   private double maxScroll() {
      return Math.max(0.0, this.shown.size() * ROW_H - this.listH);
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float delta) {
      context.fill(0, 0, this.width, this.height, 0x55000000);

      context.createNewRootLayer();
      us.beginOverlay();
      try {
         context.getMatrices().pushMatrix();
         this.renderPanel(mouseX, mouseY, context);
         Client.get().render2D().flushAll();
         context.getMatrices().popMatrix();
      } finally {
         us.endOverlay();
      }

      super.render(context, mouseX, mouseY, delta);
   }

   private void renderPanel(int mouseX, int mouseY, DrawContext context) {
      vs.ws.blur(this.panelX, this.panelY, this.panelW, this.panelH, 1.0F, 8.0F, 0x40FFFFFF);
      vs.ys.rect(this.panelX, this.panelY, this.panelW, this.panelH, PANEL, 7.0F);
      vs.ys.outline(this.panelX, this.panelY, this.panelW, this.panelH, 0.6F, BORDER, 7.0F);
      vs.ys.rect(this.panelX + 1.0F, this.panelY + 1.0F, this.panelW - 2.0F, 2.0F, ACCENT, 1.0F);

      this.font.draw("Enchantments", this.panelX + 12.0F, this.panelY + 11.0F, FONT + 1.0F, TEXT);
      Map<String, Integer> entries = this.setting.entries();
      String count = entries.size() + " selected";
      this.font.draw(count, this.panelX + this.panelW - 12.0F - this.font.getWidth(count, FONT), this.panelY + 11.0F, FONT, DIM);

      vs.ys.rect(this.panelX + 10.0F, this.panelY + 26.0F, this.panelW - 20.0F, 18.0F, 0x33FFFFFF, 4.0F);
      vs.ys.outline(this.panelX + 10.0F, this.panelY + 26.0F, this.panelW - 20.0F, 18.0F, 0.5F, 0x55FFFFFF, 4.0F);
      String query = this.search.getText();
      this.font.draw(query.isEmpty() ? "Search enchantments..." : query, this.panelX + 15.0F, this.panelY + 31.0F,
         FONT - 0.5F, query.isEmpty() ? 0x8839414D : TEXT);

      vs.ys.rect(this.listX - 2.0F, this.listY - 2.0F, this.listW + 4.0F, this.listH + 4.0F, LIST_BG, 5.0F);

      if (!this.available) {
         this.font.draw("Join a world to load enchantments", this.listX + 8.0F, this.listY + 10.0F, FONT, DIM);
         this.renderFooter(entries);
         return;
      }

      context.enableScissor(this.listX, this.listY, this.listX + this.listW, this.listY + this.listH);
      dt.enable(this.listX, this.listY, this.listW, this.listH);
      for (int i = 0; i < this.shown.size(); i++) {
         EnchantmentEntry entry = this.shown.get(i);
         int rowY = this.listY + i * ROW_H - (int) this.scroll;
         if (rowY + ROW_H < this.listY || rowY > this.listY + this.listH) continue;

         int level = entries.getOrDefault(entry.id, 0);
         boolean selected = level > 0;
         boolean hovered = this.isInList(mouseX, mouseY) && this.indexAt(mouseY) == i;

         if (selected) {
            vs.ys.rect(this.listX, rowY, this.listW - 2.0F, ROW_H - 2.0F, SELECTED, 4.0F);
            vs.ys.rect(this.listX, rowY, 2.0F, ROW_H - 2.0F, ACCENT, 1.0F);
         } else if (hovered) {
            vs.ys.rect(this.listX, rowY, this.listW - 2.0F, ROW_H - 2.0F, HOVER, 4.0F);
         }

         this.font.drawFadingText(entry.name, this.listX + 9.0F, rowY + 7.0F,
            this.listW - 110.0F, selected ? 0xFF101318 : TEXT, FONT);

         if (selected) {
            float plusX = this.listX + this.listW - 20.0F;
            float minusX = plusX - 40.0F;
            boolean minusHover = this.hit(mouseX, mouseY, minusX, rowY + 4.0F, 14.0F, 14.0F);
            boolean plusHover = this.hit(mouseX, mouseY, plusX, rowY + 4.0F, 14.0F, 14.0F);
            vs.ys.rect(minusX, rowY + 4.0F, 14.0F, 14.0F, minusHover ? 0x55FFFFFF : 0x33FFFFFF, 3.0F);
            vs.ys.rect(plusX, rowY + 4.0F, 14.0F, 14.0F, plusHover ? 0x55FFFFFF : 0x33FFFFFF, 3.0F);
            this.font.drawCentered("-", minusX + 7.0F, rowY + 6.0F, FONT, TEXT);
            this.font.drawCentered("+", plusX + 7.0F, rowY + 6.0F, FONT, TEXT);
            String levelText = String.valueOf(level);
            this.font.drawCentered(levelText, plusX - 20.0F, rowY + 7.0F, FONT, 0xFF101318);
         }
      }
      dt.disable();
      context.disableScissor();

      this.renderScrollbar();
      this.renderFooter(entries);
   }

   private void renderFooter(Map<String, Integer> entries) {
      this.font.draw("Click to toggle  |  +/- level  |  Esc to close",
         this.panelX + 12.0F, this.panelY + this.panelH - 13.0F, FONT - 1.0F, DIM);
      String summary = this.summary(entries);
      if (!summary.isEmpty()) {
         this.font.draw(summary, this.panelX + this.panelW - 12.0F - this.font.getWidth(summary, FONT - 1.0F),
            this.panelY + this.panelH - 13.0F, FONT - 1.0F, DIM);
      }
   }

   private String summary(Map<String, Integer> entries) {
      if (entries.isEmpty()) return "";
      StringBuilder builder = new StringBuilder();
      int shownCount = 0;
      for (Map.Entry<String, Integer> entry : entries.entrySet()) {
         if (shownCount++ >= 3) {
            builder.append(", +").append(entries.size() - 3);
            break;
         }
         if (builder.length() > 0) builder.append(", ");
         builder.append(entry.getKey().replace("minecraft:", "")).append(' ').append(entry.getValue());
      }
      return builder.toString();
   }

   private void renderScrollbar() {
      double max = this.maxScroll();
      if (max <= 0.0) return;
      float trackX = this.listX + this.listW + 3.0F;
      vs.ys.rect(trackX, this.listY, 3.0F, this.listH, 0x33FFFFFF, 1.5F);
      int thumb = Math.max(16, (int) (this.listH * ((double) this.listH / (this.listH + max))));
      int top = this.listY + (int) ((this.listH - thumb) * (this.scroll / max));
      vs.ys.rect(trackX, top, 3.0F, thumb, ACCENT, 1.5F);
   }

   private boolean isInList(double mouseX, double mouseY) {
      return mouseX >= this.listX && mouseX < this.listX + this.listW
         && mouseY >= this.listY && mouseY < this.listY + this.listH;
   }

   private int indexAt(double mouseY) {
      int index = (int) ((mouseY - this.listY + this.scroll) / ROW_H);
      return index >= 0 && index < this.shown.size() ? index : -1;
   }

   private boolean hit(double mouseX, double mouseY, float x, float y, float w, float h) {
      return mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (super.mouseClicked(click, doubled)) return true;
      if (click.button() != 0 && click.button() != 1) return false;
      if (!this.available || !this.isInList(click.x(), click.y())) return false;

      int index = this.indexAt(click.y());
      if (index < 0) return false;
      EnchantmentEntry entry = this.shown.get(index);
      int rowY = this.listY + index * ROW_H - (int) this.scroll;
      int level = this.setting.levelOf(entry.id);

      if (level > 0) {
         float plusX = this.listX + this.listW - 20.0F;
         float minusX = plusX - 40.0F;
         if (this.hit(click.x(), click.y(), plusX, rowY + 4.0F, 14.0F, 14.0F)) {
            this.setting.setLevel(entry.id, Math.min(entry.maxLevel, level + 1));
            return true;
         }
         if (this.hit(click.x(), click.y(), minusX, rowY + 4.0F, 14.0F, 14.0F)) {
            this.setting.setLevel(entry.id, level - 1);
            return true;
         }
      }

      this.setting.toggle(entry.id);
      return true;
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      if (this.isInList(mouseX, mouseY)) {
         this.scroll = Math.max(0.0, Math.min(this.maxScroll(), this.scroll - vertical * ROW_H * 2.0));
         return true;
      }
      return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
   }

   @Override
   public void close() {
      this.client.setScreen(this.parent);
   }

   private static final class EnchantmentEntry {
      final String id;
      final String name;
      final int maxLevel;

      EnchantmentEntry(String id, String name, int maxLevel) {
         this.id = id;
         this.name = name;
         this.maxLevel = maxLevel;
      }
   }
}
