package dev.clutch.module.impl.display.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import dev.clutch.command.impl.GpsCommand;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;

/** Compass arrow pointing at the coordinates configured with {@code .gps set <x> <z>}. */
public class GpsHud extends HudElement {
   private static final Identifier GPS = Identifier.of("client", "textures/gps.png");
   private static final float SIZE = 24.0F;
   private static final float FONT_SIZE = 7.0F;

   public GpsHud(Vf drag) {
      super("GPS", drag);
   }

   @Override
   public boolean visible() {
      GpsCommand command = GpsCommand.INSTANCE;
      return this.mc.player != null && command != null && command.hasTarget();
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      GpsCommand command = GpsCommand.INSTANCE;
      if (command == null) {
         return;
      }
      double dx = command.targetX() - this.mc.player.getX();
      double dz = command.targetZ() - this.mc.player.getZ();
      int distance = (int)Math.sqrt(dx * dx + dz * dz);
      float yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - this.mc.player.getYaw() - 180.0);

      float viewport = this.mc.getWindow().getScaledWidth();
      this.width = (int)SIZE;
      this.height = 31;
      this.x = Math.max(6.0F, Math.min(this.drag.position.x, viewport - SIZE - 6.0F));
      this.drag.position.x = this.x;

      float centerX = this.x + SIZE / 2.0F;
      vr.texture(GPS, this.x, this.y + 3.0F, SIZE, SIZE, 1.0F, 0.0F, HudStyle.accent(alpha), yaw, 0.0F);
      String text = distance + "m";
      float textWidth = HudFonts.BOLD.getWidth(text, FONT_SIZE);
      HudFonts.BOLD.draw(text, centerX - textWidth / 2.0F, this.y - 5.0F, FONT_SIZE, HudStyle.white(alpha));
   }
}
