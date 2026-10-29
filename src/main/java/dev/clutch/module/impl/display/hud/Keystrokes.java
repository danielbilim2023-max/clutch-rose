package dev.clutch.module.impl.display.hud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;

/** WASD key cluster with a compass ring, mouse buttons and live CPS counters. */
public class Keystrokes extends HudElement {
   private static final float WIDTH = 126.0F;
   private static final float HEIGHT = 84.0F;
   private static final float KEY_W = 24.0F;
   private static final float KEY_H = 18.0F;

   private long lastSecond;
   private int leftClicks;
   private int rightClicks;
   private int leftCps;
   private int rightCps;

   public Keystrokes(Vf drag) {
      super("Keystrokes", drag);
      this.width = (int)WIDTH;
      this.height = (int)HEIGHT;
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && this.mc.world != null;
   }

   public void onClick(int button) {
      if (button == 0) {
         this.leftClicks++;
      } else if (button == 1) {
         this.rightClicks++;
      }
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      long now = System.currentTimeMillis();
      if (this.lastSecond == 0L) {
         this.lastSecond = now;
      } else if (now - this.lastSecond >= 1000L) {
         this.leftCps = this.leftClicks;
         this.rightCps = this.rightClicks;
         this.leftClicks = 0;
         this.rightClicks = 0;
         this.lastSecond = now;
      }

      this.width = (int)WIDTH;
      this.height = (int)HEIGHT;
      float viewport = this.mc.getWindow().getScaledWidth();
      this.x = Math.max(4.0F, Math.min(this.drag.position.x, viewport - WIDTH - 4.0F));

      boolean w = this.down(GLFW.GLFW_KEY_W);
      boolean a = this.down(GLFW.GLFW_KEY_A);
      boolean s = this.down(GLFW.GLFW_KEY_S);
      boolean d = this.down(GLFW.GLFW_KEY_D);

      this.key(context, this.x, this.y, KEY_W, KEY_H, "W", w, alpha);
      this.key(context, this.x, this.y + KEY_H + 4.0F, KEY_W, KEY_H, "A", a, alpha);
      this.key(context, this.x + KEY_W + 4.0F, this.y + KEY_H + 4.0F, KEY_W, KEY_H, "S", s, alpha);
      this.key(context, this.x + (KEY_W + 4.0F) * 2.0F, this.y + KEY_H + 4.0F, KEY_W, KEY_H, "D", d, alpha);

      float compassX = this.x + 80.0F;
      float compassY = this.y;
      float ring = 36.0F;
      float centerX = compassX + ring / 2.0F;
      float centerY = compassY + ring / 2.0F;
      vr.outline(compassX, compassY, ring, ring, 0.8F, HudStyle.white(alpha * 0.18F), ring / 2.0F);
      vr.outline(compassX + 4.0F, compassY + 4.0F, ring - 8.0F, ring - 8.0F,
         0.5F, HudStyle.white(alpha * 0.08F), (ring - 8.0F) / 2.0F);
      HudFonts.BOLD.drawCentered("N", centerX, compassY - 5.0F, 4.5F, HudStyle.dimText(alpha));
      HudFonts.BOLD.drawCentered("S", centerX, compassY + ring + 1.0F, 4.5F, HudStyle.dimText(alpha));
      HudFonts.BOLD.drawCentered("E", compassX + ring + 3.0F, centerY - 2.0F, 4.5F, HudStyle.dimText(alpha));
      HudFonts.BOLD.drawCentered("W", compassX - 3.0F, centerY - 2.0F, 4.5F, HudStyle.dimText(alpha));
      vr.rect(centerX - 1.5F, centerY - 1.5F, 3.0F, 3.0F, HudStyle.white(alpha), 1.5F);
      float angle = (float)Math.toRadians(-this.mc.player.getYaw());
      float needleX = centerX + (float)Math.sin(angle) * (ring / 2.0F - 5.0F);
      float needleY = centerY - (float)Math.cos(angle) * (ring / 2.0F - 5.0F);
      vr.rect(needleX - 1.5F, needleY - 1.5F, 3.0F, 3.0F, Up.getColor(120, 190, 255, Math.round(255.0F * alpha)), 1.5F);

      float mouseY = this.y + KEY_H * 2.0F + 10.0F;
      this.key(context, this.x, mouseY, 36.0F, KEY_H, "LMB",
         this.mc.options.attackKey.isPressed(), alpha);
      this.key(context, this.x + 39.0F, mouseY, 36.0F, KEY_H, "RMB",
         this.mc.options.useKey.isPressed(), alpha);

      HudFonts.BOLD.draw(this.leftCps + " CPS", this.x + 2.0F, mouseY + KEY_H + 3.0F,
         4.5F, HudStyle.dimText(alpha));
      HudFonts.BOLD.draw(this.rightCps + " CPS", this.x + 41.0F, mouseY + KEY_H + 3.0F,
         4.5F, HudStyle.dimText(alpha));
      vr.rect(this.x, mouseY + KEY_H + 13.0F, 74.0F, 2.0F,
         HudStyle.white(alpha * 0.10F), 1.0F);
   }

   private void key(DrawContext context, float x, float y, float width, float height,
                    String label, boolean pressed, float alpha) {
      vr.rect(x, y, width, height,
         HudStyle.white(alpha * (pressed ? 0.20F : 0.06F)), 4.0F);
      vr.outline(x, y, width, height, 0.5F,
         HudStyle.white(alpha * (pressed ? 0.30F : 0.10F)), 4.0F);
      float size = label.length() > 1 ? 5.0F : 6.5F;
      HudFonts.BOLD.drawCentered(label, x + width / 2.0F, y + height / 2.0F - 3.0F,
         size, HudStyle.white(alpha * (pressed ? 1.0F : 0.75F)));
   }

   private boolean down(int key) {
      return InputUtil.isKeyPressed(this.mc.getWindow(), key);
   }
}
