package dev.clutch.screen;

import dev.clutch.Client;
import dev.clutch.module.impl.donut.SchematicBuilder;
import dev.clutch.schematic.AuctionPriceIndex;
import dev.clutch.schematic.Schematic;
import dev.clutch.schematic.SchematicLoader;
import dev.clutch.utils.render.dt;
import dev.clutch.utils.render.us;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.GuiFonts;
import dev.clutch.utils.system.Yt;
import java.awt.Color;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/**
 * Go 4 control panel for {@link SchematicBuilder}: schematic files, live progress/cost/travel
 * statistics, a cached 2D layer viewer, and a sortable material shopping list.
 *
 * <p>Drawn entirely in the client 2D overlay frame (same glass, font and 7 px type scale as
 * {@code BlockPickerScreen} / {@code ItemPickerScreen}). All actions call the builder's existing
 * methods; this class owns presentation only. Large collections (the per-layer block table and
 * the material rows) are cached and rebuilt only when the schematic, placed count or price cache
 * changes, so a frame never scans a million blocks.</p>
 */
@Environment(EnvType.CLIENT)
public class SchematicBuilderScreen extends Screen {
   private static final int PANEL = 0x2AF2F4F8;
   private static final int BORDER = 0x66FFFFFF;
   private static final int CARD = 0x14FFFFFF;
   private static final int INNER = 0x12FFFFFF;
   private static final int HOVER = 0x33FFFFFF;
   private static final int SELECTED = 0x33FFFFFF;
   private static final int TEXT = 0xFF161A21;
   private static final int DIM = 0xBB39414D;
   private static final int FAINT = 0x8839414D;
   private static final int ACCENT = 0xFF7C6CF0;
   private static final int GOOD = 0xFF2E7D46;
   private static final int BAD = 0xFFB23A48;
   private static final float FONT = 7.0F;
   private static final float SMALL = 6.0F;
   private static final float TINY = 5.5F;
   private static final int ROW_H = 16;
   private static final int MAX_CELLS = 64;
   private static final long TABLE_REFRESH_MS = 500L;
   private static final int BUTTON_H = 20;
   private static final int BUTTON_GAP = 4;

   private final SchematicBuilder builder;
   private final Screen parent;
   private final Yt font = GuiFonts.regular();
   private final List<FileEntry> files = new ArrayList<>();
   private final List<Button> buttons = new ArrayList<>();
   private final List<MaterialRow> materials = new ArrayList<>();

   private int panelX;
   private int panelY;
   private int panelW;
   private int panelH;
   private int contentY;
   private int contentH;
   private int leftX;
   private int leftW;
   private int centreX;
   private int centreW;
   private int rightX;
   private int rightW;
   private int statsY;
   private int statsH;
   private int travelY;
   private int travelH;
   private int viewerY;
   private int viewerH;
   private int listX;
   private int listY;
   private int listW;
   private int listH;
   private int tableRowsY;
   private int tableRowsH;
   private int gridViewX;
   private int gridViewY;
   private int gridViewW;
   private int gridViewH;
   private int gridDrawX;
   private int gridDrawY;
   private int gridDrawW;
   private int gridDrawH;
   private int gridCell;
   private int sliderX;
   private int sliderY;
   private int sliderH;

   private double listScroll;
   private double tableScroll;

   private String selectedName = "";
   private String listError = "";
   private int layer;
   private boolean layerDragging;

   private Schematic schematic;
   private LayerCache layers;
   private String layerError = "";
   private int materialPlaced = -1;
   private long materialsBuiltAt;
   private int statPriced;
   private int statMissing;
   private double statCost;

   public SchematicBuilderScreen(SchematicBuilder builder, Screen parent) {
      super(Text.literal("Schematic Builder"));
      this.builder = builder;
      this.parent = parent;
   }

   @Override
   protected void init() {
      this.layout();
      this.refreshFiles();
      this.ensureCaches();
   }

   private void layout() {
      this.panelW = Math.min(this.width - 24, 760);
      this.panelH = Math.min(this.height - 24, 430);
      this.panelX = (this.width - this.panelW) / 2;
      this.panelY = (this.height - this.panelH) / 2;
      this.contentY = this.panelY + 36;
      this.contentH = Math.max(140, this.panelH - 64);

      int inner = this.panelW - 16;
      this.leftW = Math.min(188, Math.max(112, inner / 4));
      this.rightW = Math.min(298, Math.max(150, inner * 2 / 5));
      this.centreW = inner - this.leftW - this.rightW - 12;
      if (this.centreW < 120) {
         this.rightW = Math.max(132, inner - this.leftW - 120 - 12);
         this.centreW = inner - this.leftW - this.rightW - 12;
      }
      this.leftX = this.panelX + 8;
      this.centreX = this.leftX + this.leftW + 6;
      this.rightX = this.centreX + this.centreW + 6;

      this.statsH = Math.min(104, Math.max(76, this.contentH / 3));
      this.travelH = Math.min(56, Math.max(38, this.contentH / 6));
      this.viewerH = Math.max(52, this.contentH - this.statsH - this.travelH - 8);
      this.statsY = this.contentY;
      this.travelY = this.statsY + this.statsH + 4;
      this.viewerY = this.travelY + this.travelH + 4;

      this.listX = this.leftX + 6;
      this.listW = this.leftW - 12;
      this.listY = this.contentY + 20;
      int buttonTop = this.contentY + this.contentH - 6 - (BUTTON_H * 3 + BUTTON_GAP * 2);
      this.listH = Math.max(24, buttonTop - 6 - this.listY);

      this.tableRowsY = this.contentY + 47;
      this.tableRowsH = Math.max(24, this.contentY + this.contentH - 6 - this.tableRowsY);

      this.gridViewX = this.centreX + 8;
      this.gridViewY = this.viewerY + 18;
      this.gridViewW = Math.max(24, this.centreW - 28);
      this.gridViewH = Math.max(24, this.viewerH - 18 - 16);
      this.sliderX = this.centreX + this.centreW - 12;
      this.sliderY = this.gridViewY;
      this.sliderH = this.gridViewH;

      this.buttons.clear();
      int buttonW = Math.max(36, (this.listW - BUTTON_GAP) / 2);
      String[] labels = {"Reload", "Folder", "Pos", "Start", "Stop", "Reset"};
      int[] tones = {0, 0, 0, 1, 2, 2};
      for (int index = 0; index < labels.length; index++) {
         int column = index % 2;
         int row = index / 2;
         int x = this.listX + column * (buttonW + BUTTON_GAP);
         int y = buttonTop + row * (BUTTON_H + BUTTON_GAP);
         int tone = tones[index];
         this.buttons.add(new Button(labels[index], x, y, buttonW, BUTTON_H, tone, SMALL, this.actionFor(labels[index])));
      }
      this.buttons.add(new Button("Refresh prices", this.rightX + 8, this.contentY + 18, 90, 14, 0, TINY,
         this::refreshPrices));
      this.layoutGrid();
   }

   private Runnable actionFor(String label) {
      return switch (label) {
         case "Reload" -> this::refreshFiles;
         case "Folder" -> () -> {
            if (this.builder != null) this.builder.openFolder();
         };
         case "Pos" -> () -> {
            if (this.builder != null) this.builder.setOriginToPlayer();
         };
         case "Start" -> () -> {
            if (this.builder != null) this.builder.startBuild();
         };
         case "Stop" -> () -> {
            if (this.builder != null) this.builder.stopBuild();
         };
         case "Reset" -> () -> {
            if (this.builder != null) this.builder.commandResetProgress();
         };
         default -> () -> {
         };
      };
   }

   private void refreshPrices() {
      if (this.builder == null) return;
      this.builder.priceIndex().refresh(this.builder.apiKey.getValue(), true);
   }

   private void refreshFiles() {
      this.files.clear();
      this.listError = "";
      try {
         for (Path path : SchematicLoader.listFiles()) {
            String fileName = path.getFileName().toString().toLowerCase(Locale.ROOT);
            if (!fileName.endsWith(".schem")) continue;
            String name = SchematicLoader.displayName(path);
            this.files.add(new FileEntry(name, name));
         }
      } catch (IOException | RuntimeException exception) {
         this.listError = exception.getMessage() == null ? "could not read schematics folder" : exception.getMessage();
      }
      if (this.selectedName.isBlank()) {
         Schematic current = this.builder == null ? null : this.builder.schematic();
         if (current != null) this.selectedName = current.name();
      }
   }

   private void ensureCaches() {
      if (this.builder == null) return;
      Schematic current = this.builder.schematic();
      if (current != this.schematic) {
         this.schematic = current;
         this.layerError = "";
         this.layers = null;
         if (current != null) {
            try {
               this.layers = new LayerCache(current);
               this.selectedName = current.name();
               this.layer = 0;
            } catch (RuntimeException exception) {
               this.layerError = "layer cache failed: " + exception.getMessage();
            }
         }
         this.materialPlaced = -1;
         this.materialsBuiltAt = 0L;
      }
      long now = System.currentTimeMillis();
      if (this.materialPlaced != this.builder.placedBlocks()
         || now - this.materialsBuiltAt >= TABLE_REFRESH_MS) {
         this.rebuildMaterials();
      }
      this.layoutGrid();
   }

   private void rebuildMaterials() {
      this.materials.clear();
      this.statPriced = 0;
      this.statMissing = 0;
      this.statCost = 0.0;
      this.materialsBuiltAt = System.currentTimeMillis();
      this.materialPlaced = this.builder == null ? 0 : this.builder.placedBlocks();
      Schematic current = this.schematic;
      if (current == null || this.builder == null) return;

      Map<Item, Integer> remaining;
      Map<Item, Integer> hotbar;
      Map<Item, Integer> inventory;
      try {
         remaining = this.builder.remaining();
         hotbar = this.builder.inHotbar();
         inventory = this.builder.inInventory();
      } catch (RuntimeException exception) {
         remaining = Map.of();
         hotbar = Map.of();
         inventory = Map.of();
      }

      AuctionPriceIndex index = this.builder.priceIndex();
      for (Map.Entry<String, Integer> entry : current.materialCounts().entrySet()) {
         String itemId = entry.getKey();
         int need = entry.getValue();
         Item item = itemFromId(itemId);
         int owned = item == null ? 0
            : hotbar.getOrDefault(item, 0) + inventory.getOrDefault(item, 0);
         int unplaced = item == null ? 0 : remaining.getOrDefault(item, 0);
         int shortfall = Math.max(0, unplaced - owned);
         double unit = index.priceFor(itemId);
         boolean priced = Double.isFinite(unit) && unit > 0.0;
         double cost = priced ? unit * need : 0.0;
         if (priced) {
            this.statPriced++;
            this.statCost += cost;
         } else {
            this.statMissing++;
         }
         String name = item == null ? SchematicBuilder.displayItemName(itemId) : item.getName().getString();
         ItemStack stack = item == null ? ItemStack.EMPTY : new ItemStack(item);
         this.materials.add(new MaterialRow(stack, name, need, owned, shortfall, unit, cost));
      }

      this.materials.sort((first, second) -> {
         int byCost = Double.compare(second.cost(), first.cost());
         if (byCost != 0) return byCost;
         int byNeed = Integer.compare(second.need(), first.need());
         if (byNeed != 0) return byNeed;
         return first.name().compareToIgnoreCase(second.name());
      });
   }

   private void layoutGrid() {
      this.gridCell = 0;
      this.gridDrawW = 0;
      this.gridDrawH = 0;
      this.gridDrawX = this.gridViewX;
      this.gridDrawY = this.gridViewY;
      LayerCache cache = this.layers;
      if (cache == null) return;
      int availableWidth = Math.max(1, this.gridViewW);
      int availableHeight = Math.max(1, this.gridViewH);
      int cell = Math.min(14, Math.min(availableWidth / Math.max(1, cache.cols), availableHeight / Math.max(1, cache.rows)));
      if (cell < 1) cell = 1;
      this.gridCell = cell;
      this.gridDrawW = cache.cols * cell;
      this.gridDrawH = cache.rows * cell;
      this.gridDrawX = this.gridViewX + (this.gridViewW - this.gridDrawW) / 2;
      this.gridDrawY = this.gridViewY + (this.gridViewH - this.gridDrawH) / 2;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float delta) {
      this.ensureCaches();
      context.fill(0, 0, this.width, this.height, 0x55000000);

      context.createNewRootLayer();
      us.beginOverlay();
      try {
         context.getMatrices().pushMatrix();
         this.renderPanel(context, mouseX, mouseY);
         Client.get().render2D().flushAll();
         context.getMatrices().popMatrix();
      } finally {
         us.endOverlay();
      }

      super.render(context, mouseX, mouseY, delta);
   }

   private void renderPanel(DrawContext context, int mouseX, int mouseY) {
      vs.ws.blur(this.panelX, this.panelY, this.panelW, this.panelH, 1.0F, 8.0F, 0x40FFFFFF);
      vs.ys.rect(this.panelX, this.panelY, this.panelW, this.panelH, PANEL, 7.0F);
      vs.ys.outline(this.panelX, this.panelY, this.panelW, this.panelH, 0.6F, BORDER, 7.0F);
      vs.ys.rect(this.panelX + 1.0F, this.panelY + 1.0F, this.panelW - 2.0F, 2.0F, ACCENT, 1.0F);

      this.renderHeader();
      this.renderLeftRail(context, mouseX, mouseY);
      this.renderStats();
      this.renderTravel();
      this.renderLayerViewer(context, mouseX, mouseY);
      this.renderMaterials(context, mouseX, mouseY);
      this.renderButtons(mouseX, mouseY);
      this.renderFooter();
   }

   private void renderHeader() {
      this.font.draw("Schematic Builder", this.panelX + 12.0F, this.panelY + 9.0F, FONT + 1.5F, TEXT);
      float titleWidth = this.font.getWidth("Schematic Builder", FONT + 1.5F);
      String name;
      if (this.schematic != null) {
         name = this.schematic.name();
      } else if (!this.selectedName.isBlank()) {
         name = this.selectedName + (this.builder != null && this.builder.isLoading() ? "  (loading...)" : "  (not loaded)");
      } else {
         name = "no schematic loaded";
      }
      float nameX = this.panelX + 12.0F + titleWidth + 12.0F;
      float nameMax = Math.max(20.0F, this.panelX + this.panelW - 12.0F - 250.0F - nameX);
      this.font.drawFadingText(name, nameX, this.panelY + 10.0F, nameMax, DIM, SMALL);

      String phase = this.builder == null ? "idle" : this.builder.phaseText();
      this.drawRight(phase, this.panelX + this.panelW - 12.0F, this.panelY + 10.0F, ACCENT, SMALL, 240.0F);
   }

   private void renderLeftRail(DrawContext context, int mouseX, int mouseY) {
      vs.ys.rect(this.leftX, this.contentY, this.leftW, this.contentH, CARD, 5.0F);
      this.font.draw("SCHEMATICS", this.leftX + 8.0F, this.contentY + 6.0F, TINY, DIM);
      String count = this.files.size() + (this.files.size() == 1 ? " file" : " files");
      this.drawRight(count, this.leftX + this.leftW - 8.0F, this.contentY + 6.0F, DIM, TINY, 60.0F);

      vs.ys.rect(this.listX - 2.0F, this.listY - 2.0F, this.listW + 4.0F, this.listH + 4.0F, INNER, 4.0F);
      double max = this.maxListScroll();
      this.listScroll = Math.max(0.0, Math.min(max, this.listScroll));

      context.enableScissor(this.listX, this.listY, this.listX + this.listW, this.listY + this.listH);
      dt.enable(this.listX, this.listY, this.listW, this.listH);
      try {
         if (this.files.isEmpty()) {
            String message = this.listError.isEmpty()
               ? "No .schem files. Drop one in the folder and press Reload." : this.listError;
            this.font.drawFadingText(message, this.listX + 5.0F, this.listY + 5.0F, this.listW - 10.0F,
               this.listError.isEmpty() ? FAINT : BAD, TINY);
         } else {
            for (int index = 0; index < this.files.size(); index++) {
               float rowY = this.listY + index * ROW_H - (float) this.listScroll;
               if (rowY + ROW_H < this.listY || rowY > this.listY + this.listH) continue;
               FileEntry entry = this.files.get(index);
               boolean selected = entry.name().equalsIgnoreCase(this.selectedName);
               boolean hovered = mouseX >= this.listX && mouseX < this.listX + this.listW
                  && mouseY >= rowY && mouseY < rowY + ROW_H;
               if (selected) {
                  vs.ys.rect(this.listX, rowY, this.listW, ROW_H - 1.0F, SELECTED, 3.0F);
                  vs.ys.rect(this.listX, rowY, 2.0F, ROW_H - 1.0F, ACCENT, 1.0F);
               } else if (hovered) {
                  vs.ys.rect(this.listX, rowY, this.listW, ROW_H - 1.0F, HOVER, 3.0F);
               }
               this.font.drawFadingText(entry.label(), this.listX + 6.0F, rowY + 4.5F,
                  this.listW - 12.0F, TEXT, SMALL);
            }
         }
      } finally {
         dt.disable();
         context.disableScissor();
      }
      this.renderScrollbar(this.listX + this.listW + 1.0F, this.listY, this.listH, this.listScroll, max);
   }

   private void renderStats() {
      vs.ys.rect(this.centreX, this.statsY, this.centreW, this.statsH, CARD, 5.0F);
      Schematic current = this.schematic;
      boolean compact = this.statsH < 96;
      float y = this.statsY + (compact ? 5.0F : 6.0F);

      if (current == null) {
         this.font.draw("No schematic loaded", this.centreX + 8.0F, y + 4.0F, SMALL, DIM);
         this.font.drawFadingText("Pick a .schem on the left or use .schematic load <name>.",
            this.centreX + 8.0F, y + 18.0F, this.centreW - 16.0F, FAINT, TINY);
         return;
      }

      this.stat("Size", current.width() + " x " + current.height() + " x " + current.length(), y);
      this.stat("Blocks", current.blockCount() + " (" + current.placeableBlocks() + " placeable)",
         y + (compact ? 11.0F : 14.0F));
      int placed = this.builder == null ? 0 : this.builder.placedBlocks();
      int total = current.placeableBlocks();
      int percent = total <= 0 ? 0 : Math.min(100, placed * 100 / total);
      this.stat("Placed", placed + "/" + total + "  " + percent + "%", y + (compact ? 22.0F : 28.0F));

      float barX = this.centreX + 8.0F;
      float barW = this.centreW - 16.0F;
      float barY = this.statsY + (compact ? 36.0F : 45.0F);
      vs.ys.rect(barX, barY, barW, 5.0F, 0x33FFFFFF, 2.5F);
      if (total > 0 && placed > 0) {
         vs.ys.rect(barX, barY, barW * Math.min(1.0F, placed / (float) total), 5.0F, ACCENT, 2.5F);
      }

      double eta = this.builder == null ? 0.0 : this.builder.etaSeconds();
      this.stat("ETA", formatDuration(eta), this.statsY + (compact ? 46.0F : 57.0F));
      if (!compact) {
         float delay = this.builder == null ? 0.0F : this.builder.placeDelay.getValue();
         this.font.drawFadingText("blocks x " + Math.round(delay) + "t Place Delay / 20; travel excluded",
            this.centreX + 8.0F, this.statsY + 68.0F, this.centreW - 16.0F, FAINT, TINY);
      }
      this.stat("Total cost", money(this.statCost), this.statsY + (compact ? 57.0F : 82.0F));
      this.stat("Prices", this.statPriced + " priced / " + this.statMissing + " missing",
         this.statsY + (compact ? 69.0F : 94.0F));
   }

   private void stat(String label, String value, float y) {
      float x = this.centreX + 8.0F;
      this.font.draw(label, x, y, SMALL, DIM);
      float labelWidth = this.font.getWidth(label, SMALL);
      float right = this.centreX + this.centreW - 8.0F;
      float max = Math.max(12.0F, right - (x + labelWidth + 6.0F));
      this.drawRight(value, right, y, TEXT, SMALL, max);
   }

   private void renderTravel() {
      vs.ys.rect(this.centreX, this.travelY, this.centreW, this.travelH, CARD, 5.0F);
      this.font.draw("TRAVEL", this.centreX + 8.0F, this.travelY + 5.0F, TINY, DIM);
      if (this.builder == null) return;
      String phase = this.builder.phase() == null ? "IDLE" : this.builder.phase().name();
      this.drawRight(phase, this.centreX + this.centreW - 8.0F, this.travelY + 5.0F, ACCENT, TINY, 90.0F);

      this.font.drawFadingText("Route  " + this.builder.travelSummary(), this.centreX + 8.0F,
         this.travelY + 17.0F, this.centreW - 16.0F, TEXT, SMALL);

      String budget = "Trips " + this.builder.travelBudgetLeft() + "/" + this.builder.travelBudgetTotal() + " left";
      this.font.draw(budget, this.centreX + 8.0F, this.travelY + 29.0F, TINY, DIM);
      boolean resume = this.builder.resumeAvailable();
      this.drawRight("Resume " + (resume ? "available" : "none"), this.centreX + this.centreW - 8.0F,
         this.travelY + 29.0F, resume ? GOOD : FAINT, TINY, 90.0F);
      if (this.travelH >= 52) {
         this.font.drawFadingText("A* " + this.builder.travelExpandedNodes() + " nodes, "
               + this.builder.travelRepaths() + " re-path(s)",
            this.centreX + 8.0F, this.travelY + 41.0F, this.centreW - 16.0F, FAINT, TINY);
      }
   }

   private void renderLayerViewer(DrawContext context, int mouseX, int mouseY) {
      vs.ys.rect(this.centreX, this.viewerY, this.centreW, this.viewerH, CARD, 5.0F);
      this.font.draw("LAYER", this.centreX + 8.0F, this.viewerY + 5.0F, TINY, DIM);
      LayerCache cache = this.layers;
      String layerLabel = cache == null ? "no data" : "Y " + (this.layer + 1) + " / " + cache.height;
      this.drawRight(layerLabel, this.centreX + this.centreW - 8.0F, this.viewerY + 5.0F, DIM, TINY, 80.0F);

      vs.ys.rect(this.gridViewX - 2.0F, this.gridViewY - 2.0F, this.gridViewW + 4.0F,
         this.gridViewH + 4.0F, INNER, 4.0F);

      if (this.schematic == null) {
         this.font.drawCentered("Load a schematic to preview layers",
            this.gridViewX + this.gridViewW / 2.0F, this.gridViewY + this.gridViewH / 2.0F - 3.0F,
            TINY, FAINT);
         return;
      }
      if (cache == null) {
         this.font.drawFadingText(this.layerError.isBlank() ? "Layer cache unavailable" : this.layerError,
            this.gridViewX + 4.0F, this.gridViewY + 4.0F, this.gridViewW - 8.0F, BAD, TINY);
         return;
      }

      this.layer = Math.max(0, Math.min(cache.height - 1, this.layer));
      int[] cells = cache.cells(this.layer);
      int[] colors = cache.colors(this.layer);
      this.layoutGrid();

      context.enableScissor(this.gridDrawX, this.gridDrawY, this.gridDrawX + this.gridDrawW,
         this.gridDrawY + this.gridDrawH);
      dt.enable(this.gridDrawX, this.gridDrawY, this.gridDrawW, this.gridDrawH);
      try {
         for (int row = 0; row < cache.rows; row++) {
            float y = this.gridDrawY + row * this.gridCell;
            int offset = row * cache.cols;
            for (int column = 0; column < cache.cols; column++) {
               int blockIndex = cells[offset + column];
               if (blockIndex < 0) continue;
               float size = this.gridCell > 1 ? this.gridCell - 0.5F : 1.0F;
               vs.ys.rect(this.gridDrawX + column * this.gridCell, y, size, size,
                  colors[offset + column], 0.0F);
            }
         }
      } finally {
         dt.disable();
         context.disableScissor();
      }

      vs.ys.outline(this.gridDrawX, this.gridDrawY, this.gridDrawW, this.gridDrawH, 0.5F, 0x44FFFFFF, 0.0F);

      int cell = this.hoveredCell(mouseX, mouseY);
      int hoveredBlock = cell < 0 ? -1 : cells[cell];
      if (cell >= 0 && hoveredBlock >= 0) {
         int column = cell % cache.cols;
         int row = cell / cache.cols;
         vs.ys.outline(this.gridDrawX + column * this.gridCell, this.gridDrawY + row * this.gridCell,
            this.gridCell, this.gridCell, 1.0F, 0xFFFFFFFF, 0.0F);
      }

      String hoverText;
      if (hoveredBlock >= 0) {
         Schematic.BlockEntry entry = cache.entry(hoveredBlock);
         hoverText = cache.name(hoveredBlock) + " (" + entry.x() + ", " + entry.y() + ", " + entry.z() + ")";
      } else if (cache.sample > 1) {
         hoverText = "sampled " + cache.sample + "x" + cache.sample + "; scroll to change layer";
      } else {
         hoverText = "hover a cell; scroll to change layer";
      }
      this.font.drawFadingText(hoverText, this.centreX + 8.0F, this.viewerY + this.viewerH - 12.0F,
         this.centreW - 16.0F, hoveredBlock >= 0 ? TEXT : FAINT, TINY);

      if (cache.height > 1) {
         vs.ys.rect(this.sliderX, this.sliderY, 4.0F, this.sliderH, 0x33FFFFFF, 2.0F);
         float t = (cache.height - 1 - this.layer) / (float) (cache.height - 1);
         float knobY = this.sliderY + t * (this.sliderH - 6.0F);
         vs.ys.rect(this.sliderX - 2.0F, knobY, 8.0F, 6.0F, ACCENT, 2.0F);
      }
   }

   private void renderMaterials(DrawContext context, int mouseX, int mouseY) {
      vs.ys.rect(this.rightX, this.contentY, this.rightW, this.contentH, CARD, 5.0F);
      this.font.draw("MATERIALS", this.rightX + 8.0F, this.contentY + 6.0F, TINY, DIM);
      String count = this.materials.size() + " types";
      this.drawRight(count, this.rightX + this.rightW - 8.0F, this.contentY + 6.0F, DIM, TINY, 60.0F);

      String age = priceAgeLabel();
      this.font.drawFadingText(age, this.rightX + 102.0F, this.contentY + 21.0F,
         this.rightW - 110.0F, this.builder != null && this.builder.priceIndex().isFetching() ? ACCENT : FAINT, TINY);

      float headerY = this.contentY + 36.0F;
      this.font.draw("Item", this.rightX + 24.0F, headerY, TINY, FAINT);
      this.number("Need", this.rightX + 130.0F, headerY, FAINT);
      this.number("Inv", this.rightX + 162.0F, headerY, FAINT);
      this.number("Short", this.rightX + 194.0F, headerY, FAINT);
      this.number("Unit", this.rightX + 240.0F, headerY, FAINT);
      this.number("Cost", this.rightX + 290.0F, headerY, FAINT);

      double max = this.maxTableScroll();
      this.tableScroll = Math.max(0.0, Math.min(max, this.tableScroll));
      context.enableScissor(this.rightX + 4, this.tableRowsY, this.rightX + this.rightW - 4,
         this.tableRowsY + this.tableRowsH);
      dt.enable(this.rightX + 4.0F, this.tableRowsY, this.rightW - 8.0F, this.tableRowsH);
      try {
         if (this.materials.isEmpty()) {
            this.font.drawFadingText(this.schematic == null ? "No schematic loaded" : "No materials in this schematic",
               this.rightX + 8.0F, this.tableRowsY + 4.0F, this.rightW - 16.0F, FAINT, TINY);
         }
         for (int index = 0; index < this.materials.size(); index++) {
            float rowY = this.tableRowsY + index * ROW_H - (float) this.tableScroll;
            if (rowY + ROW_H < this.tableRowsY || rowY > this.tableRowsY + this.tableRowsH) continue;
            MaterialRow row = this.materials.get(index);
            boolean hovered = mouseX >= this.rightX + 4 && mouseX < this.rightX + this.rightW - 4
               && mouseY >= rowY && mouseY < rowY + ROW_H;
            if (hovered) {
               vs.ys.rect(this.rightX + 4.0F, rowY, this.rightW - 8.0F, ROW_H - 1.0F, HOVER, 3.0F);
            } else if (row.shortfall() > 0) {
               vs.ys.rect(this.rightX + 4.0F, rowY, this.rightW - 8.0F, ROW_H - 1.0F, 0x10B23A48, 3.0F);
            }

            if (!row.stack().isEmpty()) {
               context.drawItem(row.stack(), this.rightX + 5, (int) rowY);
            }
            int nameColor = row.shortfall() > 0 ? BAD : GOOD;
            this.font.drawFadingText(row.name(), this.rightX + 24.0F, rowY + 4.5F, 72.0F,
               nameColor, SMALL);
            this.number(String.valueOf(row.need()), this.rightX + 130.0F, rowY + 4.5F, TEXT);
            this.number(String.valueOf(row.inv()), this.rightX + 162.0F, rowY + 4.5F,
               row.shortfall() > 0 ? BAD : DIM);
            this.number(String.valueOf(row.shortfall()), this.rightX + 194.0F, rowY + 4.5F,
               row.shortfall() > 0 ? BAD : GOOD);
            this.number(Double.isFinite(row.unit()) ? compactMoney(row.unit()) : "-",
               this.rightX + 240.0F, rowY + 4.5F, Double.isFinite(row.unit()) ? TEXT : FAINT);
            this.number(Double.isFinite(row.unit()) ? compactMoney(row.cost()) : "-",
               this.rightX + 290.0F, rowY + 4.5F, Double.isFinite(row.unit()) ? TEXT : FAINT);
         }
      } finally {
         dt.disable();
         context.disableScissor();
      }
      this.renderScrollbar(this.rightX + this.rightW - 7.0F, this.tableRowsY, this.tableRowsH,
         this.tableScroll, max);
   }

   private void renderButtons(int mouseX, int mouseY) {
      for (Button button : this.buttons) {
         boolean hovered = mouseX >= button.x() && mouseX < button.x() + button.w()
            && mouseY >= button.y() && mouseY < button.y() + button.h();
         int fill;
         int border;
         int text;
         if (button.tone() == 1) {
            fill = hovered ? 0xFF8B7CF5 : ACCENT;
            border = 0x88FFFFFF;
            text = 0xFFFFFFFF;
         } else if (button.tone() == 2) {
            fill = hovered ? 0x44B23A48 : 0x22B23A48;
            border = hovered ? 0x88B23A48 : 0x55B23A48;
            text = BAD;
         } else {
            fill = hovered ? 0x44FFFFFF : 0x2AFFFFFF;
            border = hovered ? 0xAAFFFFFF : 0x66FFFFFF;
            text = TEXT;
         }
         vs.ys.rect(button.x(), button.y(), button.w(), button.h(), fill, 3.0F);
         vs.ys.outline(button.x(), button.y(), button.w(), button.h(), 0.5F, border, 3.0F);
         float textY = button.y() + (button.h() - this.font.getHeight(button.size())) / 2.0F + 0.5F;
         this.font.drawCentered(button.label(), button.x() + button.w() / 2.0F, textY, button.size(), text);
      }
   }

   private void renderFooter() {
      float y = this.panelY + this.panelH - 14.0F;
      String hint = this.builder != null && this.builder.isRunning()
         ? "Building pauses while this panel is open; Esc resumes"
         : "Esc closes  |  scroll lists and layers  |  click a schematic to load";
      this.font.drawFadingText(hint, this.panelX + 12.0F, y,
         Math.max(60.0F, this.panelW - 330.0F), FAINT, TINY);

      if (this.builder == null) return;
      String key = this.builder.apiKey.getValue();
      String keyState = key == null || key.isBlank() ? "no key" : "key set";
      AuctionPriceIndex index = this.builder.priceIndex();
      boolean error = index.status().toLowerCase(Locale.ROOT).contains("error");
      String status = keyState + "  |  prices: " + priceAgeLabel() + ", page 1";
      this.drawRight(status, this.panelX + this.panelW - 12.0F, y,
         error ? BAD : index.isFetching() ? ACCENT : DIM, TINY, 300.0F);
   }

   private void renderScrollbar(float x, float y, float height, double scroll, double max) {
      if (max <= 0.0) return;
      vs.ys.rect(x, y, 3.0F, height, 0x33FFFFFF, 1.5F);
      int thumb = Math.max(16, (int) (height * (height / (height + max))));
      int top = (int) (y + (height - thumb) * (scroll / max));
      vs.ys.rect(x, top, 3.0F, thumb, ACCENT, 1.5F);
   }

   private int hoveredCell(double mouseX, double mouseY) {
      LayerCache cache = this.layers;
      if (cache == null || this.gridCell <= 0) return -1;
      if (mouseX < this.gridDrawX || mouseX >= this.gridDrawX + this.gridDrawW
         || mouseY < this.gridDrawY || mouseY >= this.gridDrawY + this.gridDrawH) {
         return -1;
      }
      int column = (int) ((mouseX - this.gridDrawX) / this.gridCell);
      int row = (int) ((mouseY - this.gridDrawY) / this.gridCell);
      if (column < 0 || column >= cache.cols || row < 0 || row >= cache.rows) return -1;
      return row * cache.cols + column;
   }

   private int hoveredFile(double mouseX, double mouseY) {
      if (mouseX < this.listX || mouseX >= this.listX + this.listW
         || mouseY < this.listY || mouseY >= this.listY + this.listH) {
         return -1;
      }
      int index = (int) ((mouseY - this.listY + this.listScroll) / ROW_H);
      return index >= 0 && index < this.files.size() ? index : -1;
   }

   private boolean inSlider(double mouseX, double mouseY) {
      return mouseX >= this.sliderX - 5.0 && mouseX <= this.sliderX + 8.0
         && mouseY >= this.sliderY && mouseY <= this.sliderY + this.sliderH;
   }

   private boolean inViewer(double mouseX, double mouseY) {
      return mouseX >= this.centreX && mouseX < this.centreX + this.centreW
         && mouseY >= this.viewerY && mouseY < this.viewerY + this.viewerH;
   }

   private double maxListScroll() {
      return Math.max(0.0, this.files.size() * ROW_H - this.listH);
   }

   private double maxTableScroll() {
      return Math.max(0.0, this.materials.size() * ROW_H - this.tableRowsH);
   }

   private void applySlider(double mouseY) {
      LayerCache cache = this.layers;
      if (cache == null || cache.height <= 1) return;
      float t = (float) Math.max(0.0, Math.min(1.0, (mouseY - this.sliderY) / (double) (this.sliderH - 6.0F)));
      this.layer = Math.round((1.0F - t) * (cache.height - 1));
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (super.mouseClicked(click, doubled)) return true;
      if (click.button() != 0) return false;
      double mouseX = click.x();
      double mouseY = click.y();

      for (Button button : this.buttons) {
         if (mouseX >= button.x() && mouseX < button.x() + button.w()
            && mouseY >= button.y() && mouseY < button.y() + button.h()) {
            button.action().run();
            return true;
         }
      }

      int file = this.hoveredFile(mouseX, mouseY);
      if (file >= 0) {
         FileEntry entry = this.files.get(file);
         this.selectedName = entry.name();
         if (this.builder != null) this.builder.requestLoad(entry.name(), false);
         return true;
      }

      if (this.layers != null && this.layers.height > 1 && this.inSlider(mouseX, mouseY)) {
         this.layerDragging = true;
         this.applySlider(mouseY);
         return true;
      }
      return false;
   }

   @Override
   public boolean mouseDragged(Click click, double deltaX, double deltaY) {
      if (this.layerDragging) {
         this.applySlider(click.y());
         return true;
      }
      return super.mouseDragged(click, deltaX, deltaY);
   }

   @Override
   public boolean mouseReleased(Click click) {
      this.layerDragging = false;
      return super.mouseReleased(click);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      if (mouseX >= this.listX && mouseX < this.listX + this.listW
         && mouseY >= this.listY && mouseY < this.listY + this.listH) {
         this.listScroll = Math.max(0.0, Math.min(this.maxListScroll(),
            this.listScroll - vertical * ROW_H * 2.0));
         return true;
      }
      if (mouseX >= this.rightX && mouseX < this.rightX + this.rightW
         && mouseY >= this.tableRowsY && mouseY < this.tableRowsY + this.tableRowsH) {
         this.tableScroll = Math.max(0.0, Math.min(this.maxTableScroll(),
            this.tableScroll - vertical * ROW_H * 2.0));
         return true;
      }
      if (this.inViewer(mouseX, mouseY) && this.layers != null && this.layers.height > 0) {
         int direction = (int) Math.signum(vertical);
         this.layer = Math.max(0, Math.min(this.layers.height - 1, this.layer + direction));
         return true;
      }
      return super.mouseScrolled(mouseX, mouseY, horizontal, vertical);
   }

   @Override
   public void close() {
      if (this.client != null) this.client.setScreen(this.parent);
   }

   private String priceAgeLabel() {
      if (this.builder == null) return "prices: n/a, page 1";
      AuctionPriceIndex index = this.builder.priceIndex();
      if (index.isFetching()) {
         int dots = (int) ((System.currentTimeMillis() / 350L) % 4L);
         return "refreshing" + ".".repeat(dots);
      }
      long age = index.ageMillis();
      if (age < 0L) return "not fetched";
      if (age < 1000L) return "just now";
      if (age < 60_000L) return (age / 1000L) + "s ago";
      return (age / 60_000L) + "m ago";
   }

   private void drawRight(String text, float rightX, float y, int color, float size, float maxWidth) {
      if (text == null) return;
      float width = this.font.getWidth(text, size);
      if (width <= maxWidth) {
         this.font.draw(text, rightX - width, y, size, color);
      } else {
         this.font.drawFadingText(text, rightX - maxWidth, y, maxWidth, color, size);
      }
   }

   private void number(String value, float rightX, float y, int color) {
      if (value == null) return;
      float width = this.font.getWidth(value, SMALL);
      if (width <= 40.0F) {
         this.font.draw(value, rightX - width, y, SMALL, color);
      } else {
         this.font.drawFadingText(value, rightX - 40.0F, y, 40.0F, color, SMALL);
      }
   }

   private static Item itemFromId(String itemId) {
      if (itemId == null) return null;
      try {
         Identifier identifier = Identifier.tryParse(itemId);
         return identifier == null ? null : Registries.ITEM.getOptionalValue(identifier).orElse(null);
      } catch (RuntimeException exception) {
         return null;
      }
   }

   private static String money(double value) {
      return String.format(Locale.ROOT, "$%,.2f", value);
   }

   private static String compactMoney(double value) {
      if (!Double.isFinite(value)) return "-";
      double absolute = Math.abs(value);
      if (absolute >= 1_000_000_000.0) return String.format(Locale.ROOT, "$%.2fB", value / 1_000_000_000.0);
      if (absolute >= 1_000_000.0) return String.format(Locale.ROOT, "$%.2fM", value / 1_000_000.0);
      if (absolute >= 1_000.0) return String.format(Locale.ROOT, "$%.2fk", value / 1_000.0);
      return String.format(Locale.ROOT, "$%.2f", value);
   }

   private static String formatDuration(double seconds) {
      long total = Math.max(0L, Math.round(seconds));
      long hours = total / 3600L;
      long minutes = total % 3600L / 60L;
      long rest = total % 60L;
      if (hours > 0L) return hours + "h " + minutes + "m";
      return minutes > 0L ? minutes + "m " + rest + "s" : rest + "s";
   }

   private record FileEntry(String name, String label) {
   }

   private record Button(String label, int x, int y, int w, int h, int tone, float size, Runnable action) {
   }

   private record MaterialRow(ItemStack stack, String name, int need, int inv, int shortfall,
                              double unit, double cost) {
   }

   /**
    * One-time per-schematic index. {@code layerBlocks} stores block indices grouped by local Y;
    * the 2D {@code cols x rows} display grid for a layer is built lazily on first view and then
    * kept, so scrolling and hovering never touch more than 64x64 cells.
    */
   private static final class LayerCache {
      private final List<Schematic.BlockEntry> blocks;
      private final int width;
      private final int length;
      private final int height;
      private final int sample;
      private final int cols;
      private final int rows;
      private final int[][] layerBlocks;
      private final int[][] cellIndex;
      private final int[][] cellColor;
      private final boolean[] ready;
      private final Map<Block, String> names = new HashMap<>();

      private LayerCache(Schematic schematic) {
         this.blocks = schematic.blocks();
         this.width = schematic.width();
         this.length = schematic.length();
         this.height = Math.max(1, schematic.height());
         this.sample = Math.max(1, (Math.max(this.width, this.length) + MAX_CELLS - 1) / MAX_CELLS);
         this.cols = Math.max(1, (this.width + this.sample - 1) / this.sample);
         this.rows = Math.max(1, (this.length + this.sample - 1) / this.sample);
         this.layerBlocks = new int[this.height][];
         this.cellIndex = new int[this.height][];
         this.cellColor = new int[this.height][];
         this.ready = new boolean[this.height];
         this.buildLayerLists();
      }

      private void buildLayerLists() {
         int[] counts = new int[this.height];
         for (Schematic.BlockEntry entry : this.blocks) {
            if (entry.y() >= 0 && entry.y() < this.height) counts[entry.y()]++;
         }
         for (int y = 0; y < this.height; y++) {
            this.layerBlocks[y] = new int[counts[y]];
         }
         int[] cursor = new int[this.height];
         for (int index = 0; index < this.blocks.size(); index++) {
            Schematic.BlockEntry entry = this.blocks.get(index);
            if (entry.y() < 0 || entry.y() >= this.height) continue;
            this.layerBlocks[entry.y()][cursor[entry.y()]++] = index;
         }
      }

      private int[] cells(int layer) {
         int clamped = Math.max(0, Math.min(this.height - 1, layer));
         if (!this.ready[clamped]) this.buildGrid(clamped);
         return this.cellIndex[clamped];
      }

      private int[] colors(int layer) {
         int clamped = Math.max(0, Math.min(this.height - 1, layer));
         if (!this.ready[clamped]) this.buildGrid(clamped);
         return this.cellColor[clamped];
      }

      private void buildGrid(int layer) {
         int size = this.cols * this.rows;
         int[] indices = new int[size];
         int[] colors = new int[size];
         Arrays.fill(indices, -1);
         for (int blockIndex : this.layerBlocks[layer]) {
            Schematic.BlockEntry entry = this.blocks.get(blockIndex);
            int column = entry.x() / this.sample;
            int row = entry.z() / this.sample;
            if (column < 0 || column >= this.cols || row < 0 || row >= this.rows) continue;
            int offset = row * this.cols + column;
            indices[offset] = blockIndex;
            colors[offset] = colorFor(entry);
         }
         this.cellIndex[layer] = indices;
         this.cellColor[layer] = colors;
         this.ready[layer] = true;
      }

      private Schematic.BlockEntry entry(int blockIndex) {
         return this.blocks.get(blockIndex);
      }

      private String name(int blockIndex) {
         Schematic.BlockEntry entry = this.blocks.get(blockIndex);
         Block block = entry.state().getBlock();
         return this.names.computeIfAbsent(block, value -> value.getName().getString());
      }

      private static int colorFor(Schematic.BlockEntry entry) {
         if (!entry.hasItem()) return 0xFFB23A48;
         String itemId = entry.itemId();
         int hash = itemId == null ? 0 : itemId.hashCode();
         float hue = Math.floorMod(hash, 360) / 360.0F;
         int rgb = Color.HSBtoRGB(hue, 0.52F, 0.86F);
         return 0xFF000000 | (rgb & 0xFFFFFF);
      }
   }
}
