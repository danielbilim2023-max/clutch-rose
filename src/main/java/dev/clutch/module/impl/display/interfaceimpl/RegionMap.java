package dev.clutch.module.impl.display.interfaceimpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.World;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

@Environment(EnvType.CLIENT)
public final class RegionMap implements element {
   private static final int GRID = 36;
   private static final Map<String, int[][]> REGIONS = new LinkedHashMap<>();
   private static final String[][] CELLS = new String[GRID][GRID];
   private static final int[][] SHARD_IDS = new int[GRID][GRID];
   private static final List<Shard> SHARDS = new ArrayList<>();
   private static final Map<String, Integer> COLORS = new LinkedHashMap<>();

   static {
      REGIONS.put("NA West", new int[][] {
         {4,0,2,4},{6,0,2,4},{8,0,2,4},{10,0,2,4},{12,0,2,4},{14,0,2,4},{4,4,2,4},{6,4,2,4},{8,4,2,4},{10,4,2,4},
         {12,4,2,4},{14,4,2,4},{4,8,2,4},{6,8,2,4},{8,8,2,4},{10,8,2,4},{12,8,2,4},{14,8,2,4},{12,12,2,4},{14,12,2,4}
      });
      REGIONS.put("NA East", new int[][] {
         {16,0,2,4},{18,0,2,4},{20,0,2,4},{22,0,2,4},{24,0,4,4},{28,0,2,4},{30,0,2,4},{32,0,2,4},{34,0,2,4},{16,4,2,2},
         {18,4,2,2},{20,4,2,2},{22,4,2,2},{24,4,2,2},{26,4,2,4},{28,4,2,2},{30,4,2,2},{32,4,2,4},{34,4,2,4},{16,6,2,2},
         {18,6,2,2},{20,6,2,2},{22,6,2,2},{24,6,2,2},{28,6,2,2},{30,6,2,2},{16,8,2,4},{18,8,2,4},{20,8,4,4},{24,8,2,4},
         {26,8,2,4},{28,8,2,4},{30,8,2,4},{32,8,2,4},{34,8,2,4},{16,12,2,4},{18,12,2,4},{20,12,4,4},{24,12,2,4},{26,12,2,4},
         {28,12,2,4},{30,12,2,4},{32,12,2,4},{34,12,2,4},{16,16,4,4},{20,16,2,4},{22,16,2,2},{24,16,4,4},{28,16,2,4},{30,16,2,4},
         {32,16,2,4},{34,16,2,4},{22,18,2,2},{32,20,2,4},{34,20,2,4},{32,24,2,4},{34,24,2,4}
      });
      REGIONS.put("Oceania", new int[][] {
         {0,0,2,2},{2,0,2,4},{0,2,2,2},{0,4,2,2},{2,4,2,4},{0,6,2,2},{0,8,2,2},{2,8,2,4},{0,10,2,2},{0,12,2,2},
         {2,12,2,4},{4,12,2,4},{6,12,2,4},{8,12,2,4},{10,12,2,4},{0,14,2,2}
      });
      REGIONS.put("Asia", new int[][] {
         {0,16,2,4},{2,16,2,4},{4,16,2,4},{6,16,2,4},{8,16,2,2},{10,16,2,2},{12,16,2,2},{14,16,2,2},{8,18,2,2},{10,18,2,2},
         {12,18,2,2},{14,18,2,2},{0,20,2,4},{2,20,2,4},{0,24,2,4},{2,24,2,4}
      });
      REGIONS.put("EU West", new int[][] {
         {4,20,2,4},{6,20,2,4},{8,20,2,4},{10,20,2,4},{4,24,2,4},{6,24,2,4},{8,24,2,4},{10,24,2,4},{4,28,2,4},{6,28,2,4},
         {4,32,2,4},{6,32,2,2},{8,32,2,2},{10,32,2,2},{12,32,2,2},{14,32,2,4},{16,32,2,4},{18,32,2,2},{20,32,2,4},{22,32,2,4},
         {24,32,2,4},{26,32,2,4},{6,34,2,2},{8,34,2,2},{10,34,2,2},{12,34,2,2},{18,34,2,2}
      });
      REGIONS.put("EU Central", new int[][] {
         {12,20,2,4},{14,20,2,4},{16,20,2,4},{18,20,2,4},{20,20,2,4},{22,20,2,2},{26,20,2,4},{28,20,2,4},{30,20,2,2},{22,22,2,2},
         {24,22,1,2},{25,22,1,2},{12,24,2,4},{14,24,2,4},{16,24,2,4},{18,24,2,4},{20,24,2,4},{22,24,2,4},{24,24,2,4},{28,24,2,2},
         {30,24,2,4},{26,26,2,2},{0,28,4,1},{8,28,2,2},{10,28,2,4},{12,28,2,2},{14,28,2,2},{16,28,2,2},{18,28,2,2},{20,28,2,2},
         {22,28,2,2},{24,28,2,2},{26,28,2,4},{28,28,2,2},{30,28,2,2},{32,28,2,2},{0,29,4,1},{0,30,2,2},{2,30,2,2},{16,30,2,2},
         {18,30,2,2},{22,30,2,2},{24,30,2,2},{32,30,2,2},{34,30,2,2},{0,32,2,2},{28,32,2,4},{32,32,2,4},{0,34,4,2},{30,34,2,2},
         {34,34,2,2},{26,24,2,2}
      });
      REGIONS.put("Europe", new int[][] {
         {24,20,2,2},{30,22,2,2},{28,26,2,2},{34,28,2,2},{8,30,2,2},{12,30,2,2},{14,30,2,2},{20,30,2,2},{28,30,2,2},{30,30,2,2},
         {2,32,2,2},{30,32,2,2},{34,32,2,2}
      });

      COLORS.put("Europe", Up.getColor(218, 112, 214));
      COLORS.put("EU Central", Up.getColor(146, 208, 80));
      COLORS.put("EU West", Up.getColor(56, 118, 29));
      COLORS.put("Asia", Up.getColor(255, 192, 0));
      COLORS.put("Oceania", Up.getColor(237, 125, 49));
      COLORS.put("NA West", Up.getColor(68, 114, 196));
      COLORS.put("NA East", Up.getColor(91, 155, 213));

      for (int[] row : SHARD_IDS) Arrays.fill(row, -1);
      for (Map.Entry<String, int[][]> entry : REGIONS.entrySet()) {
         int[][] rects = entry.getValue().clone();
         Arrays.sort(rects, java.util.Comparator.<int[]>comparingInt(rect -> rect[1]).thenComparingInt(rect -> rect[0]));
         int number = 1;
         for (int[] rect : rects) {
            int col = rect[0], row = rect[1], w = rect[2], h = rect[3];
            int id = SHARDS.size();
            SHARDS.add(new Shard(entry.getKey(), number++, col, row, w, h));
            for (int r = row; r < row + h; r++) {
               for (int c = col; c < col + w; c++) {
                  if (CELLS[r][c] != null) throw new IllegalStateException("Overlapping region-map shard at " + c + "," + r);
                  CELLS[r][c] = entry.getKey();
                  SHARD_IDS[r][c] = id;
               }
            }
         }
      }
   }

   private record Shard(String region, int number, int col, int row, int width, int height) { }

   @Override
   public void onRender(Vf drag, InterFace interFace) {
      float scale = interFace.getElementScale(drag);
      float alpha = interFace.alphaHUD.getValue();
      float x = drag.position.x;
      float y = drag.position.y;
      float cell = 4.0F * scale;
      float mapSize = GRID * cell;
      float pad = 5.0F * scale;
      float labelSize = 6.5F * scale;
      float lineHeight = 8.5F * scale;
      float keyGap = 4.0F * scale;
      float width = mapSize + pad * 2.0F;
      float height = pad * 2.0F + mapSize + keyGap + REGIONS.size() * lineHeight;
      float radius = 6.0F * scale;
      drag.size.set(width, height);
      if (alpha <= 0.01F) return;

      vr.glow(x, y, width, height, Up.getColor(0, 0.07F * alpha), radius, 5.0F * scale, 0.5F);
      vr.blur(x, y, width, height, alpha, radius, Up.replAlpha(Up.background(), alpha));
      vr.outline(x, y, width, height, 0.5F * scale,
         Up.getColor(255, 255, 255, (int)(25.0F * alpha)), radius);

      float mapX = x + pad;
      float mapY = y + pad;
      drawCells(mapX, mapY, cell, alpha);
      drawBorders(mapX, mapY, cell, false, Up.getColor(0, 0, 0, 90), alpha, scale);
      drawBorders(mapX, mapY, cell, true, Up.getColor(0, 0, 0, 200), alpha, scale);
      vr.outline(mapX, mapY, mapSize, mapSize, Math.max(0.6F, scale),
         Up.getColor(0, 0, 0, (int)(200.0F * alpha)), 0.0F);

      if (interFace.showRegionMapNumbers.getValue()) {
         Yt font = Hu.sf_medium;
         for (Shard shard : SHARDS) {
            float shardWidth = shard.width * cell;
            float shardHeight = shard.height * cell;
            float textSize = Math.min(5.5F * scale, Math.min(shardWidth, shardHeight) * 0.68F);
            font.drawCentered(Integer.toString(shard.number),
               mapX + shard.col * cell + shardWidth / 2.0F,
               mapY + shard.row * cell + (shardHeight - font.getHeight(textSize)) / 2.0F,
               textSize, Up.getColor(255, 255, 255, (int)(235.0F * alpha)));
         }
      }

      float keyY = mapY + mapSize + keyGap;
      Yt font = Hu.sf_medium;
      for (String region : REGIONS.keySet()) {
         vr.rect(mapX, keyY + (lineHeight - labelSize) / 2.0F, labelSize, labelSize,
            Up.replAlpha(COLORS.get(region), alpha), 1.0F * scale);
         font.draw(region, mapX + labelSize + 4.0F * scale,
            keyY + (lineHeight - labelSize) / 2.0F,
            labelSize, Up.getColor(235, 235, 240, (int)(255.0F * alpha)));
         keyY += lineHeight;
      }

      drawMarker(mapX, mapY, mapSize, alpha, scale);
   }

   private static void drawCells(float x, float y, float cell, float alpha) {
      for (int row = 0; row < GRID; row++) {
         for (int col = 0; col < GRID; col++) {
            String region = CELLS[row][col];
            if (region != null) {
               vr.rect(x + col * cell, y + row * cell, cell, cell, Up.replAlpha(COLORS.get(region), alpha), 0.0F);
            }
         }
      }
   }

   private static void drawBorders(float x, float y, float cell, boolean regionLevel, int color, float alpha, float scale) {
      int tint = Up.replAlpha(color, alpha);
      float thickness = Math.max(0.7F, scale);
      for (int row = 0; row < GRID; row++) {
         for (int col = 0; col < GRID; col++) {
            if (col < GRID - 1 && differs(row, col, row, col + 1, regionLevel)) {
               vr.rect(x + (col + 1) * cell - thickness / 2.0F, y + row * cell, thickness, cell, tint, 0.0F);
            }
            if (row < GRID - 1 && differs(row, col, row + 1, col, regionLevel)) {
               vr.rect(x + col * cell, y + (row + 1) * cell - thickness / 2.0F, cell, thickness, tint, 0.0F);
            }
         }
      }
   }

   private static boolean differs(int r1, int c1, int r2, int c2, boolean regionLevel) {
      boolean sameRegion = Objects.equals(CELLS[r1][c1], CELLS[r2][c2]);
      return regionLevel ? !sameRegion : sameRegion && SHARD_IDS[r1][c1] != SHARD_IDS[r2][c2];
   }

   private static void drawMarker(float x, float y, float mapSize, float alpha, float scale) {
      if (EventItemUse.player == null || EventItemUse.world == null
         || EventItemUse.world.getRegistryKey() != World.OVERWORLD) return;
      double radius = 225000.0;
      double fx = Math.max(0.0, Math.min(1.0, (EventItemUse.player.getX() + radius) / (radius * 2.0)));
      double fz = Math.max(0.0, Math.min(1.0, (EventItemUse.player.getZ() + radius) / (radius * 2.0)));
      float markerX = x + (float)(fx * mapSize);
      float markerY = y + (float)(fz * mapSize);
      double yaw = Math.toRadians(EventItemUse.player.getYaw());
      float dx = (float)-Math.sin(yaw);
      float dy = (float)Math.cos(yaw);
      float length = 8.0F * scale;
      float thickness = Math.max(1.0F, 1.5F * scale);
      int lineColor = Up.getColor(170, 0, 0, (int)(255.0F * alpha));
      int pivotColor = Up.getColor(255, 70, 70, (int)(255.0F * alpha));
      for (float d = 0.0F; d <= length; d += 0.5F * scale) {
         vr.rect(markerX + dx * d - thickness / 2.0F, markerY + dy * d - thickness / 2.0F,
            thickness, thickness, lineColor, 0.0F);
      }
      vr.rect(markerX - thickness / 2.0F, markerY - thickness / 2.0F, thickness, thickness, pivotColor, 0.0F);
   }
}
