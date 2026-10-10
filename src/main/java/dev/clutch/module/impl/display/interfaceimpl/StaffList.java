package dev.clutch.module.impl.display.interfaceimpl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

@Environment(EnvType.CLIENT)
public final class StaffList implements IMinecraft {
   private static final int MAX_VISIBLE_ROWS = 8;
   private static final List<String> KNOWN_STAFF = List.of(
      "Dough4", "FallerFly", "Evxn", "Ryuui_", "Shyalyy", "OGsummer", "ItsDefRealMe", "LzouZMp5", "Munkerlich", "Chaon",
      "Showered", "PastaGamer08", "Bautiegar", "BloodSplulse", "GsMusie", "Frwost", "FluffyMaster07", "W1zox_",
      "ItsZDeath", "ArchivePedro", "Evify", "Noah", "Zababi", "Nathan"
   );
   private static final List<NameLabel> PENDING_NAMES = new ArrayList<>();

   public void onRender(Vf drag, EventReceivePacket event) {
      if (EventItemUse.getNetworkHandler() == null) {
         drag.size.set(150.0F, 22.0F);
         return;
      }

      List<PlayerListEntry> staff = new ArrayList<>();
      for (PlayerListEntry entry : EventItemUse.getNetworkHandler().getPlayerList()) {
         if (isStaff(entry)) {
            staff.add(entry);
         }
      }
      staff.sort(Comparator.comparingInt(entry -> staffOrder(entry.getProfile().name())));

      float scale = InterFace.getInstance().getElementScale(drag);
      float alpha = InterFace.getInstance().alphaHUD.getValue();
      float x = drag.position.x;
      float y = drag.position.y;
      float width = 150.0F * scale;
      int visibleRows = Math.min(staff.size(), MAX_VISIBLE_ROWS);
      boolean hasOverflow = staff.size() > visibleRows;
      int rowCount = Math.max(1, visibleRows) + (hasOverflow ? 1 : 0);
      float headerHeight = 20.0F * scale;
      float rowHeight = 20.0F * scale;
      float height = headerHeight + rowCount * rowHeight + 5.0F * scale;
      float radius = 7.0F * scale;
      drag.size.set(width, height);

      if (alpha <= 0.01F) {
         return;
      }

      vr.glow(x, y, width, height, Up.getColor(0, 0.07F * alpha), radius, 5.0F * scale, 0.5F);
      vr.blur(x, y, width, height, alpha, radius, Up.replAlpha(Up.background(), alpha));
      vr.outline(x, y, width, height, 0.5F * scale, Up.getColor(255, 255, 255, (int)(25.0F * alpha)), radius);

      Yt font = Hu.sf_medium;
      float titleSize = 8.0F * scale;
      float rowSize = 7.5F * scale;
      float padding = 8.0F * scale;
      float titleY = y + (headerHeight - titleSize) / 2.0F + 0.8F * scale;
      font.draw("Staff", x + padding, titleY, titleSize, Up.getColor(235, 235, 240, (int)(255.0F * alpha)));

      String count = String.valueOf(staff.size());
      float countWidth = font.getWidth(count, rowSize);
      float countX = x + width - padding - countWidth;
      font.draw(count, countX, y + (headerHeight - rowSize) / 2.0F + 0.8F * scale, rowSize, Up.replAlpha(Up.client(), alpha));
      vr.rect(x + padding, y + headerHeight, width - padding * 2.0F, 0.5F * scale,
         Up.getColor(255, 255, 255, (int)(18.0F * alpha)), 0.25F * scale);

      float rowY = y + headerHeight + 3.0F * scale;
      if (staff.isEmpty()) {
         font.draw("No staff online", x + padding, rowY + (rowHeight - rowSize) / 2.0F,
            rowSize, Up.getColor(155, 155, 165, (int)(210.0F * alpha)));
         return;
      }

      for (int i = 0; i < visibleRows; i++) {
         PlayerListEntry entry = staff.get(i);
         float faceSize = 12.0F * scale;
         float faceX = x + padding;
         float faceY = rowY + (rowHeight - faceSize) / 2.0F;
         drawHead(entry, faceX, faceY, faceSize, alpha);

         float nameWidth = (width - padding * 2.0F - faceSize - 8.0F * scale) / scale;
         String name = fitName(entry.getProfile().name(), nameWidth, MinecraftClient.getInstance().textRenderer);
         PENDING_NAMES.add(new NameLabel(name, faceX + faceSize + 6.0F * scale,
            rowY + (rowHeight - rowSize) / 2.0F + 0.8F * scale,
            scale, Up.getColor(235, 235, 240, (int)(255.0F * alpha))));
         rowY += rowHeight;
      }

      if (hasOverflow) {
         font.draw("+" + (staff.size() - visibleRows) + " more", x + padding + 18.0F * scale,
            rowY + (rowHeight - rowSize) / 2.0F, rowSize, Up.getColor(155, 155, 165, (int)(210.0F * alpha)));
      }
   }

   public static void clearPendingNames() {
      PENDING_NAMES.clear();
   }

   public static void drawPendingNames(DrawContext context) {
      if (PENDING_NAMES.isEmpty()) {
         return;
      }

      for (NameLabel label : PENDING_NAMES) {
         context.getMatrices().pushMatrix();
         context.getMatrices().scale(label.scale, label.scale);
         context.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, Text.literal(label.text),
            Math.round(label.x / label.scale), Math.round(label.y / label.scale), label.color);
         context.getMatrices().popMatrix();
      }
      PENDING_NAMES.clear();
   }

   private record NameLabel(String text, float x, float y, float scale, int color) { }

   private static boolean isStaff(PlayerListEntry entry) {
      return staffOrder(entry.getProfile().name()) < KNOWN_STAFF.size();
   }

   private static int staffOrder(String name) {
      for (int i = 0; i < KNOWN_STAFF.size(); i++) {
         if (KNOWN_STAFF.get(i).equalsIgnoreCase(name)) {
            return i;
         }
      }
      return Integer.MAX_VALUE;
   }

   private static String fitName(String name, float maxWidth, net.minecraft.client.font.TextRenderer font) {
      if (font.getWidth(name) <= maxWidth) {
         return name;
      }
      String shortened = name;
      while (!shortened.isEmpty() && font.getWidth(shortened + "..." ) > maxWidth) {
         shortened = shortened.substring(0, shortened.length() - 1);
      }
      return shortened + "...";
   }

   private static void drawHead(PlayerListEntry entry, float x, float y, float size, float alpha) {
      try {
         Identifier skin = entry.getSkinTextures().body().texturePath();
         int tint = Up.getColor(255, 255, 255, (int)(255.0F * alpha));
         vr.texture(skin, x, y, size, size, 8.0F / 64.0F, 8.0F / 64.0F,
            16.0F / 64.0F, 16.0F / 64.0F, tint, 1.0F, 2.0F);
         vr.texture(skin, x, y, size, size, 40.0F / 64.0F, 8.0F / 64.0F,
            48.0F / 64.0F, 16.0F / 64.0F, tint, 1.0F, 2.0F);
      } catch (Exception ignored) {
      }
   }
}
