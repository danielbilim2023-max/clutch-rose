package dev.clutch.module.impl.display.hud;

import java.util.List;
import net.minecraft.client.gui.DrawContext;
import dev.clutch.Client;
import dev.clutch.module.impl.misc.WardenHelper;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;

/** Compact status panel for the Warden Helper module. */
public class AutoWardenHud extends PillElement {
   public AutoWardenHud(Vf drag) {
      super("AutoWarden", drag);
   }

   @Override
   protected float rounding() {
      return 8.0F;
   }

   @Override
   public boolean visible() {
      WardenHelper module = Client.get().moduleManager().get(WardenHelper.class);
      return this.mc.player != null && module != null && module.isEnabled();
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      WardenHelper module = Client.get().moduleManager().get(WardenHelper.class);
      Yt font = HudFonts.BOLD;
      String title = "Auto Warden";
      List<String> lines = List.of(
         "Status: Monitoring",
         "Dimension: " + this.dimension(),
         "Sculk shriekers: tracked"
      );

      float contentWidth = font.getWidth(title, 8.0F);
      float contentHeight = 12.0F;
      for (String line : lines) {
         contentWidth = Math.max(contentWidth, font.getWidth(line, 6.5F));
         contentHeight += 10.5F;
      }
      this.width = (int)Math.ceil(contentWidth + 16.0F);
      this.height = (int)Math.ceil(contentHeight + 18.0F);

      int background = HudStyle.background(alpha, moduleBackgroundAlpha());
      vr.blur(this.x, this.y, this.width, this.height, 1.0F, 8.0F, background);
      vr.rect(this.x, this.y, this.width, this.height, background, 8.0F);
      vr.outline(this.x, this.y, this.width, this.height, 0.6F, HudStyle.outline(alpha), 8.0F);
      float cursorY = this.y + 10.0F;
      font.draw(title, this.x + 10.0F, cursorY, 8.0F, dev.clutch.utils.misc.Up.getColor(255, 90, 120, Math.round(255.0F * alpha)));
      cursorY += 13.0F;
      for (String line : lines) {
         font.draw(line, this.x + 10.0F, cursorY, 6.5F, HudStyle.text(alpha));
         cursorY += 10.5F;
      }
   }

   private String dimension() {
      if (this.mc.world == null) {
         return "unknown";
      }
      String path = this.mc.world.getRegistryKey().getValue().getPath();
      return path.replace('_', ' ');
   }
}
