package dev.clutch.screen;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import dev.clutch.Client;
import dev.clutch.module.impl.render.BlockESP;
import dev.clutch.module.setting.BlockSelectionSetting;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.GuiFonts;
import dev.clutch.utils.system.Yt;

/**
 * Themed multi-select block picker with a per-block colour editor.
 *
 * <p>Everything is drawn inside the client 2D overlay frame, so the ClickGUI font and the
 * interface glass are live rather than the vanilla equivalents.</p>
 */
@Environment(EnvType.CLIENT)
public class BlockPickerScreen extends Screen {
   private static final int CELL_W = 118;
   private static final int CELL_H = 24;
   private static final int ICON = 16;
   private static final int PANEL = 0x2AF2F4F8;
   private static final int BORDER = 0x66FFFFFF;
   private static final int GRID_BG = 0x1AFFFFFF;
   private static final int HOVER = 0x33FFFFFF;
   private static final int SELECTED = 0x33FFFFFF;
   private static final int TEXT = 0xFF161A21;
   private static final int DIM = 0xBB39414D;
   private static final int ACCENT = 0xFF7C6CF0;
   private static final float FONT = 7.0F;

   private static List<Block> allBlocks;

   private final BlockSelectionSetting setting;
   private final Screen parent;
   private final List<Block> shown = new ArrayList<>();
   private final Yt font = GuiFonts.regular();

   private TextFieldWidget search;
   private int panelX;
   private int panelY;
   private int panelW;
   private int panelH;
   private int gridX;
   private int gridY;
   private int gridW;
   private int gridH;
   private int editorY;
   private int sideW;
   private int sideX;
   private int alphaDrag = -1;
   private double scroll;
   private String editing;
   private int dragBar = -1;

   public BlockPickerScreen(BlockSelectionSetting setting, Screen parent) {
      super(Text.literal("Select Blocks"));
      this.setting = setting;
      this.parent = parent;
   }

   private static List<Block> allBlocks() {
      if (allBlocks == null) {
         List<Block> blocks = new ArrayList<>();
         for (Identifier id : Registries.BLOCK.getIds()) {
            Block block = Registries.BLOCK.getOptionalValue(id).orElse(null);
            if (block == null || block.asItem() == Items.AIR) continue;
            blocks.add(block);
         }
         blocks.sort(Comparator.comparing(block -> new ItemStack(block).getName().getString(), String.CASE_INSENSITIVE_ORDER));
         allBlocks = List.copyOf(blocks);
      }
      return allBlocks;
   }

   @Override
   protected void init() {
      this.panelW = Math.min(this.width - 40, 648);
      this.panelH = Math.min(this.height - 40, 360);
      this.panelX = (this.width - this.panelW) / 2;
      this.panelY = (this.height - this.panelH) / 2;
      this.gridX = this.panelX + 8;
      this.gridY = this.panelY + 50;
      this.sideW = this.panelW >= 560 ? 148 : 0;
      this.sideX = this.panelX + this.panelW - 8 - this.sideW;
      this.gridW = this.panelW - 22 - (this.sideW > 0 ? this.sideW + 8 : 0);
      this.editorY = this.panelY + this.panelH - 58;
      this.gridH = this.editorY - 10 - this.gridY;

      this.search = new TextFieldWidget(this.textRenderer, this.panelX + 12, this.panelY + 28, this.panelW - 24, 16, Text.literal("Search"));
      this.search.setMaxLength(64);
      this.search.setDrawsBackground(false);
      this.search.setEditableColor(0x00000000);
      this.search.setUneditableColor(0x00000000);
      this.search.setChangedListener(ignored -> this.rebuild());
      this.addDrawableChild(this.search);
      this.setInitialFocus(this.search);
      this.rebuild();
   }

   private void rebuild() {
      String query = this.search == null ? "" : this.search.getText().trim().toLowerCase(Locale.ROOT);
      this.shown.clear();
      for (Block block : allBlocks()) {
         if (query.isEmpty()) {
            this.shown.add(block);
            continue;
         }
         String name = new ItemStack(block).getName().getString().toLowerCase(Locale.ROOT);
         Identifier id = Registries.BLOCK.getId(block);
         if (name.contains(query) || (id != null && id.toString().contains(query))) {
            this.shown.add(block);
         }
      }
      this.scroll = 0.0;
   }

   private int columns() {
      return Math.max(1, this.gridW / CELL_W);
   }

   private int rowCount() {
      return (this.shown.size() + this.columns() - 1) / this.columns();
   }

   private double maxScroll() {
      return Math.max(0.0, this.rowCount() * CELL_H - this.gridH);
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

      this.font.draw("Select Blocks", this.panelX + 12.0F, this.panelY + 11.0F, FONT + 1.0F, TEXT);
      Map<String, Integer> entries = this.setting.entries();
      String count = entries.size() + " selected";
      this.font.draw(count, this.panelX + this.panelW - 12.0F - this.font.getWidth(count, FONT), this.panelY + 11.0F, FONT, DIM);

      vs.ys.rect(this.panelX + 10.0F, this.panelY + 26.0F, this.panelW - 20.0F, 18.0F, 0x33FFFFFF, 4.0F);
      vs.ys.outline(this.panelX + 10.0F, this.panelY + 26.0F, this.panelW - 20.0F, 18.0F, 0.5F, 0x55FFFFFF, 4.0F);
      String query = this.search.getText();
      this.font.draw(query.isEmpty() ? "Search blocks..." : query, this.panelX + 15.0F, this.panelY + 31.0F,
         FONT - 0.5F, query.isEmpty() ? 0x8839414D : TEXT);

      vs.ys.rect(this.gridX - 2.0F, this.gridY - 2.0F, this.gridW + 4.0F, this.gridH + 4.0F, GRID_BG, 5.0F);

      int columns = this.columns();
      context.enableScissor(this.gridX, this.gridY, this.gridX + this.gridW, this.gridY + this.gridH);
      dt.enable(this.gridX, this.gridY, this.gridW, this.gridH);
      for (int i = 0; i < this.shown.size(); i++) {
         Block block = this.shown.get(i);
         Identifier id = Registries.BLOCK.getId(block);
         String key = id == null ? "" : id.toString();
         Integer color = entries.get(key);
         boolean selected = color != null;
         boolean hovered = this.indexAt(mouseX, mouseY) == i;

         int cellX = this.gridX + (i % columns) * CELL_W;
         int cellY = this.gridY + (i / columns) * CELL_H - (int) this.scroll;
         if (cellY + CELL_H < this.gridY || cellY > this.gridY + this.gridH) continue;

         if (selected) {
            vs.ys.rect(cellX, cellY, CELL_W - 2.0F, CELL_H - 2.0F, SELECTED, 4.0F);
            vs.ys.rect(cellX, cellY, 2.0F, CELL_H - 2.0F, color, 1.0F);
         } else if (hovered) {
            vs.ys.rect(cellX, cellY, CELL_W - 2.0F, CELL_H - 2.0F, HOVER, 4.0F);
         }

         context.drawItem(new ItemStack(block), cellX + 3, cellY + 4);
         this.font.drawFadingText(new ItemStack(block).getName().getString(), cellX + ICON + 7.0F, cellY + 8.0F,
            CELL_W - ICON - 14.0F - (selected ? 14.0F : 0.0F), TEXT, FONT);
         if (selected) {
            vs.ys.rect(cellX + CELL_W - 14.0F, cellY + 8.0F, 8.0F, 8.0F, color, 2.0F);
         }
      }
      dt.disable();
      context.disableScissor();

      this.renderScrollbar();
      this.renderColorEditor(entries);
      this.renderBulkChips(mouseX, mouseY);
      this.font.draw("Click to toggle  |  click again to colour  |  Esc to close",
         this.panelX + 12.0F, this.panelY + this.panelH - 13.0F, FONT - 1.0F, DIM);
   }

   private float chipNoneX() {
      return this.panelX + this.panelW - 12.0F - 32.0F;
   }

   private float chipAllX() {
      return this.chipNoneX() - 6.0F - 32.0F;
   }

   private float chipY() {
      return this.panelY + this.panelH - 17.0F;
   }

   private void renderBulkChips(int mouseX, int mouseY) {
      this.chip(this.chipAllX(), "All", this.hoveredChip(mouseX, mouseY, this.chipAllX()));
      this.chip(this.chipNoneX(), "None", this.hoveredChip(mouseX, mouseY, this.chipNoneX()));
   }

   private void chip(float x, String label, boolean hovered) {
      float y = this.chipY();
      vs.ys.rect(x, y, 32.0F, 12.0F, hovered ? 0x44FFFFFF : 0x2AFFFFFF, 3.0F);
      vs.ys.outline(x, y, 32.0F, 12.0F, 0.5F, hovered ? 0xAAFFFFFF : 0x66FFFFFF, 3.0F);
      this.font.drawCentered(label, x + 16.0F, y + 2.5F, FONT - 1.0F, TEXT);
   }

   private boolean hoveredChip(double mouseX, double mouseY, float x) {
      return mouseX >= x && mouseX <= x + 32.0F && mouseY >= this.chipY() && mouseY <= this.chipY() + 12.0F;
   }

   private void renderScrollbar() {
      double max = this.maxScroll();
      if (max <= 0.0) return;
      float trackX = this.gridX + this.gridW + 3.0F;
      vs.ys.rect(trackX, this.gridY, 3.0F, this.gridH, 0x33FFFFFF, 1.5F);
      int thumb = Math.max(16, (int) (this.gridH * ((double) this.gridH / (this.gridH + max))));
      int top = this.gridY + (int) ((this.gridH - thumb) * (this.scroll / max));
      vs.ys.rect(trackX, top, 3.0F, thumb, ACCENT, 1.5F);
   }

   private void renderColorEditor(Map<String, Integer> entries) {
      if (this.editing == null || !entries.containsKey(this.editing)) {
         this.font.draw("Select a block, then click it again to edit its colour",
            this.panelX + 12.0F, this.editorY + 4.0F, FONT - 0.5F, DIM);
         return;
      }

      int rgb = entries.get(this.editing);
      float[] hsb = Color.RGBtoHSB((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF, null);
      float barX = this.panelX + 10.0F;
      float barW = this.panelW - 10.0F - 54.0F;

      this.font.drawFadingText(this.editing.replace("minecraft:", ""), barX, this.editorY - 3.0F, barW, DIM, FONT - 1.0F);
      vs.ys.rect(this.panelX + this.panelW - 44.0F, this.editorY - 3.0F, 34.0F, 36.0F, 0xFF000000 | rgb, 4.0F);

      int segments = 36;
      for (int bar = 0; bar < 3; bar++) {
         float barY = this.editorY + bar * 12.0F;
         for (int s = 0; s < segments; s++) {
            float t = s / (float) (segments - 1);
            int color = switch (bar) {
               case 0 -> 0xFF000000 | Color.HSBtoRGB(t, 1.0F, 1.0F);
               case 1 -> 0xFF000000 | Color.HSBtoRGB(hsb[0], t, hsb[2]);
               default -> 0xFF000000 | Color.HSBtoRGB(hsb[0], hsb[1], t);
            };
            vs.ys.rect(barX + barW * (s / (float) segments), barY, barW / segments + 0.5F, 8.0F, color, 0.0F);
         }
         float knobX = barX + barW * hsb[bar];
         vs.ys.rect(knobX - 1.0F, barY - 1.0F, 2.5F, 10.0F, 0xFFFFFFFF, 1.0F);
      }
   }

   private boolean inEditor(double mouseX, double mouseY) {
      return mouseY >= this.editorY && mouseY <= this.editorY + 36
         && mouseX >= this.panelX + 10 && mouseX <= this.panelX + this.panelW - 54;
   }

   private void applyBar(double mouseX) {
      if (this.editing == null || this.dragBar < 0) return;
      float barW = this.panelW - 10.0F - 54.0F;
      float t = (float) Math.max(0.0, Math.min(1.0, (mouseX - (this.panelX + 10.0F)) / barW));
      int rgb = this.setting.colorOf(this.editing);
      float[] hsb = Color.RGBtoHSB((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF, null);
      hsb[this.dragBar] = t;
      this.setting.setColor(this.editing, Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]) & 0xFFFFFF);
   }

   private final float[][] shapeRects = new float[3][4];
   private final float[] lineBar = new float[4];
   private final float[] sideBar = new float[4];

   private void renderSidePane() {
      BlockESP esp = BlockESP.getInstance();
      if (esp == null) return;
      float x = this.sideX;
      float y = this.gridY;
      vs.ys.rect(x - 2.0F, y - 2.0F, this.sideW + 4.0F, this.gridH + 4.0F, GRID_BG, 5.0F);
      this.font.draw("Render", x + 4.0F, y, FONT, DIM);

      String[] shapes = {"Lines", "Sides", "Both"};
      float cx = x + 2.0F;
      float chipY = y + 14.0F;
      for (int i = 0; i < shapes.length; i++) {
         float w = this.font.getWidth(shapes[i], FONT - 1.0F) + 12.0F;
         this.shapeRects[i][0] = cx;
         this.shapeRects[i][1] = chipY;
         this.shapeRects[i][2] = w;
         this.shapeRects[i][3] = 14.0F;
         boolean on = esp.shape.is(shapes[i]);
         vs.ys.rect(cx, chipY, w, 14.0F, on ? ACCENT : 0x33FFFFFF, 3.0F);
         this.font.drawCentered(shapes[i], cx + w / 2.0F, chipY + 3.0F, FONT - 1.0F, on ? 0xFFFFFFFF : TEXT);
         cx += w + 4.0F;
      }

      this.alphaBar("Line Alpha", x + 2.0F, y + 42.0F, esp.lineAlpha.getValue() / 255.0F, this.lineBar);
      this.alphaBar("Side Alpha", x + 2.0F, y + 68.0F, esp.sideAlpha.getValue() / 255.0F, this.sideBar);

      float toggleY = y + 94.0F;
      boolean on = esp.tracers.getValue();
      vs.ys.rect(x + 2.0F, toggleY, this.sideW - 8.0F, 16.0F, on ? ACCENT : 0x33FFFFFF, 3.0F);
      this.font.drawCentered("Tracers", x + 2.0F + (this.sideW - 8.0F) / 2.0F, toggleY + 4.0F, FONT - 1.0F,
         on ? 0xFFFFFFFF : TEXT);
      this.font.draw("Shape", x + 4.0F, y + 34.0F, FONT - 1.5F, DIM);
   }

   private void alphaBar(String label, float x, float y, float value, float[] out) {
      this.font.draw(label, x, y, FONT - 1.5F, DIM);
      float trackY = y + 11.0F;
      float width = this.sideW - 12.0F;
      out[0] = x;
      out[1] = trackY - 2.0F;
      out[2] = width;
      out[3] = 8.0F;
      vs.ys.rect(x, trackY, width, 4.0F, 0x33FFFFFF, 2.0F);
      vs.ys.rect(x, trackY, width * value, 4.0F, ACCENT, 2.0F);
      vs.ys.rect(x + width * value - 2.0F, trackY - 3.0F, 4.0F, 10.0F, 0xFFFFFFFF, 1.0F);
   }

   private float alphaValue(double mouseX, float[] bar) {
      return (float) Math.max(0.0, Math.min(1.0, (mouseX - bar[0]) / bar[2])) * 255.0F;
   }

   private boolean hit(double mouseX, double mouseY, float[] rect) {
      return mouseX >= rect[0] && mouseX <= rect[0] + rect[2] && mouseY >= rect[1] && mouseY <= rect[1] + rect[3];
   }
   private boolean isInGrid(double mouseX, double mouseY) {
      return mouseX >= this.gridX && mouseX < this.gridX + this.gridW
         && mouseY >= this.gridY && mouseY < this.gridY + this.gridH;
   }

   private void selectAllShown() {
      java.util.LinkedHashMap<String, Integer> map = this.setting.entries();
      for (Block block : this.shown) {
         Identifier id = Registries.BLOCK.getId(block);
         if (id != null) {
            map.putIfAbsent(id.toString(), BlockSelectionSetting.DEFAULT_COLOR);
         }
      }
      this.setting.setEntries(map);
   }

   private int indexAt(double mouseX, double mouseY) {
      if (!this.isInGrid(mouseX, mouseY)) return -1;
      int column = (int) ((mouseX - this.gridX) / CELL_W);
      int row = (int) ((mouseY - this.gridY + this.scroll) / CELL_H);
      if (column < 0 || column >= this.columns() || row < 0) return -1;
      int index = row * this.columns() + column;
      return index >= 0 && index < this.shown.size() ? index : -1;
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (super.mouseClicked(click, doubled)) return true;
      double mouseX = click.x();
      double mouseY = click.y();

      if (this.inEditor(mouseX, mouseY)) {
         this.dragBar = Math.max(0, Math.min(2, (int) ((mouseY - this.editorY) / 12.0)));
         this.applyBar(mouseX);
         return true;
      }

      if (this.sideW > 0) {
         BlockESP esp = BlockESP.getInstance();
         if (esp != null) {
            String[] shapes = {"Lines", "Sides", "Both"};
            for (int i = 0; i < 3; i++) {
               if (this.hit(mouseX, mouseY, this.shapeRects[i])) { esp.shape.set(shapes[i]); return true; }
            }
            if (this.hit(mouseX, mouseY, this.lineBar)) { esp.lineAlpha.set(this.alphaValue(mouseX, this.lineBar)); this.alphaDrag = 0; return true; }
            if (this.hit(mouseX, mouseY, this.sideBar)) { esp.sideAlpha.set(this.alphaValue(mouseX, this.sideBar)); this.alphaDrag = 1; return true; }
            if (mouseX >= this.sideX && mouseX <= this.sideX + this.sideW && mouseY >= this.gridY + 94.0 && mouseY <= this.gridY + 112.0) {
               esp.tracers.set(!esp.tracers.getValue());
               return true;
            }
         }
      }
      if (this.hoveredChip(mouseX, mouseY, this.chipAllX())) {
         this.selectAllShown();
         return true;
      }
      if (this.hoveredChip(mouseX, mouseY, this.chipNoneX())) {
         this.setting.setEntries(new java.util.LinkedHashMap<>());
         this.editing = null;
         return true;
      }

      int index = this.indexAt(mouseX, mouseY);
      if (index >= 0) {
         Block block = this.shown.get(index);
         Identifier id = Registries.BLOCK.getId(block);
         if (id == null) return true;
         String key = id.toString();
         boolean selected = this.setting.contains(key);
         if (!selected) {
            this.setting.toggle(key, BlockSelectionSetting.DEFAULT_COLOR);
            this.editing = key;
         } else if (key.equals(this.editing)) {
            this.setting.toggle(key, BlockSelectionSetting.DEFAULT_COLOR);
            this.editing = null;
         } else {
            this.editing = key;
         }
         return true;
      }
      return false;
   }

   @Override
   public boolean mouseDragged(Click click, double deltaX, double deltaY) {
      if (this.dragBar >= 0) {
         this.applyBar(click.x());
         return true;
      }
      if (this.alphaDrag >= 0) {
         BlockESP esp = BlockESP.getInstance();
         if (esp != null) {
            float[] bar = this.alphaDrag == 0 ? this.lineBar : this.sideBar;
            float value = this.alphaValue(click.x(), bar);
            if (this.alphaDrag == 0) esp.lineAlpha.set(value); else esp.sideAlpha.set(value);
         }
         return true;
      }
      return super.mouseDragged(click, deltaX, deltaY);
   }

   @Override
   public boolean mouseReleased(Click click) {
      this.dragBar = -1;
      this.alphaDrag = -1;
      return super.mouseReleased(click);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      if (this.isInGrid(mouseX, mouseY)) {
         this.scroll = Math.max(0.0, Math.min(this.maxScroll(), this.scroll - vertical * CELL_H * 2.0));
         return true;
      }
      return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
   }

   @Override
   public void close() {
      this.client.setScreen(this.parent);
   }
}
