package dev.clutch.screen;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import dev.clutch.Client;
import dev.clutch.module.setting.ItemSetting;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.GuiFonts;
import dev.clutch.utils.system.Yt;

/**
 * Searchable grid of every item and block, drawn in the interface's own glass and font.
 *
 * <p>Runs its content inside the client 2D overlay frame ({@code us.beginOverlay}) so the
 * ClickGUI font and glass renderer are live â€” that is why the same {@link Yt} text that
 * works in the ClickGUI also works here.</p>
 */
@Environment(EnvType.CLIENT)
public class ItemPickerScreen extends Screen {
   private static final int CELL_W = 112;
   private static final int CELL_H = 24;
   private static final int ICON = 16;
   private static final int PANEL = 0x2AF2F4F8;
   private static final int BORDER = 0x66FFFFFF;
   private static final int GRID_BG = 0x1AFFFFFF;
   private static final int HOVER = 0x33FFFFFF;
   private static final int SELECTED = 0x33FFFFFF;
   private static final int TEXT = 0xFF161A21;
   private static final int TEXT_DIM = 0xBB39414D;
   private static final int ACCENT = 0xFF7C6CF0;
   private static final float FONT = 7.0F;

   private static List<ItemStack> allItems;

   private final ItemSetting setting;
   private final Screen parent;
   private final List<ItemStack> shown = new ArrayList<>();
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
   private double scroll;

   public ItemPickerScreen(ItemSetting setting, Screen parent) {
      super(Text.literal("Select Item"));
      this.setting = setting;
      this.parent = parent;
   }

   private static List<ItemStack> allItems() {
      if (allItems == null) {
         List<ItemStack> items = new ArrayList<>();
         for (Identifier id : Registries.ITEM.getIds()) {
            Item item = Registries.ITEM.getOptionalValue(id).orElse(null);
            if (item == null || item == Items.AIR) continue;
            items.add(new ItemStack(item));
         }
         items.sort(Comparator.comparing(stack -> stack.getName().getString(), String.CASE_INSENSITIVE_ORDER));
         allItems = List.copyOf(items);
      }
      return allItems;
   }

   @Override
   protected void init() {
      this.panelW = Math.min(this.width - 40, 470);
      this.panelH = Math.min(this.height - 40, 340);
      this.panelX = (this.width - this.panelW) / 2;
      this.panelY = (this.height - this.panelH) / 2;
      this.gridX = this.panelX + 8;
      this.gridY = this.panelY + 50;
      this.gridW = this.panelW - 22;
      this.gridH = this.panelH - 50 - 16;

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
      for (ItemStack stack : allItems()) {
         if (query.isEmpty()) {
            this.shown.add(stack);
            continue;
         }
         String name = stack.getName().getString().toLowerCase(Locale.ROOT);
         Identifier id = Registries.ITEM.getId(stack.getItem());
         if (name.contains(query) || (id != null && id.toString().contains(query))) {
            this.shown.add(stack);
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

   private int selectedIndex() {
      Item selected = this.setting.getItem();
      for (int i = 0; i < this.shown.size(); i++) {
         if (this.shown.get(i).getItem() == selected) return i;
      }
      return -1;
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
      // Frosted glass: light tint, low opacity so the world reads through.
      vs.ws.blur(this.panelX, this.panelY, this.panelW, this.panelH, 1.0F, 8.0F, 0x40FFFFFF);
      vs.ys.rect(this.panelX, this.panelY, this.panelW, this.panelH, PANEL, 7.0F);
      vs.ys.outline(this.panelX, this.panelY, this.panelW, this.panelH, 0.6F, BORDER, 7.0F);
      vs.ys.rect(this.panelX + 1.0F, this.panelY + 1.0F, this.panelW - 2.0F, 2.0F, ACCENT, 1.0F);

      this.font.draw("Select Item", this.panelX + 12.0F, this.panelY + 11.0F, FONT + 1.0F, TEXT);
      String count = this.shown.size() + (this.shown.size() == 1 ? " result" : " results");
      this.font.draw(count, this.panelX + this.panelW - 12.0F - this.font.getWidth(count, FONT), this.panelY + 11.0F, FONT, TEXT_DIM);

      // Search box
      vs.ys.rect(this.panelX + 10.0F, this.panelY + 26.0F, this.panelW - 20.0F, 18.0F, 0x33FFFFFF, 4.0F);
      vs.ys.outline(this.panelX + 10.0F, this.panelY + 26.0F, this.panelW - 20.0F, 18.0F, 0.5F, 0x55FFFFFF, 4.0F);
      String query = this.search.getText();
      if (query.isEmpty()) {
         this.font.draw("Search items and blocks...", this.panelX + 15.0F, this.panelY + 31.0F, FONT - 0.5F, 0x88D2DAE6);
      } else {
         this.font.draw(query, this.panelX + 15.0F, this.panelY + 31.0F, FONT - 0.5F, TEXT);
      }

      vs.ys.rect(this.gridX - 2.0F, this.gridY - 2.0F, this.gridW + 4.0F, this.gridH + 4.0F, GRID_BG, 5.0F);

      int columns = this.columns();
      int selected = this.selectedIndex();
      context.enableScissor(this.gridX, this.gridY, this.gridX + this.gridW, this.gridY + this.gridH);
      dt.enable(this.gridX, this.gridY, this.gridW, this.gridH);
      for (int i = 0; i < this.shown.size(); i++) {
         int column = i % columns;
         int row = i / columns;
         int cellX = this.gridX + column * CELL_W;
         int cellY = this.gridY + row * CELL_H - (int) this.scroll;
         if (cellY + CELL_H < this.gridY || cellY > this.gridY + this.gridH) continue;

         boolean hovered = this.isInGrid(mouseX, mouseY) && this.indexAt(mouseX, mouseY) == i;
         if (i == selected) {
            vs.ys.rect(cellX, cellY, CELL_W - 2.0F, CELL_H - 2.0F, SELECTED, 4.0F);
            vs.ys.rect(cellX, cellY, 2.0F, CELL_H - 2.0F, ACCENT, 1.0F);
         } else if (hovered) {
            vs.ys.rect(cellX, cellY, CELL_W - 2.0F, CELL_H - 2.0F, HOVER, 4.0F);
         }

         ItemStack stack = this.shown.get(i);
         context.drawItem(stack, cellX + 3, cellY + 4);
         this.font.drawFadingText(stack.getName().getString(), cellX + ICON + 7.0F, cellY + 8.0F,
            CELL_W - ICON - 14.0F, TEXT, FONT);
      }
      dt.disable();
      context.disableScissor();

      this.renderScrollbar();

      this.font.draw("Left-click to select  |  scroll to browse  |  Esc to cancel",
         this.panelX + 12.0F, this.panelY + this.panelH - 13.0F, FONT - 1.0F, TEXT_DIM);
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

   private boolean isInGrid(double mouseX, double mouseY) {
      return mouseX >= this.gridX && mouseX < this.gridX + this.gridW
         && mouseY >= this.gridY && mouseY < this.gridY + this.gridH;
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
      if (click.button() == 0 || click.button() == 1) {
         int index = this.indexAt(click.x(), click.y());
         if (index >= 0) {
            this.setting.setItem(this.shown.get(index).getItem());
            this.close();
            return true;
         }
      }
      return false;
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
