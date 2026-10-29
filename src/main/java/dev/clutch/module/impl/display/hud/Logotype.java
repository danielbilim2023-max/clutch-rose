package dev.clutch.module.impl.display.hud;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;

/** Two stacked bars: brand/session identity and FPS, ping and TPS readouts. */
public class Logotype extends PillElement {
   private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("hh:mm:ssa", Locale.US);
   private static final Identifier LOGO = Identifier.of("client", "phobia.png");
   private static final float BAR_H = 26.0F;
   private static final float GAP = 4.0F;

   private String cachedTime = "00:00:00";
   private int cachedSecond = -1;
   private long lastTickSample;
   private long lastWorldTime = Long.MIN_VALUE;
   private float tps = 20.0F;

   public Logotype(Vf drag) {
      super("Logotype", drag);
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && this.mc.world != null;
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      LocalTime now = LocalTime.now();
      if (now.getSecond() != this.cachedSecond) {
         this.cachedSecond = now.getSecond();
         this.cachedTime = now.format(TIME);
      }
      this.sampleTps();

      InterFace interFace = InterFace.getInstance();
      boolean showTps = interFace == null || interFace.showTps.getValue();
      String user = this.mc.getSession() == null ? "Player" : this.mc.getSession().getUsername();
      String server = this.serverName();
      String fps = Integer.toString(this.mc.getCurrentFps());
      String ping = Integer.toString(this.ping());
      String tpsText = String.format("%.1f", this.tps);

      float identityWidth = 103.0F + HudFonts.BOLD.getWidth("CLUTCH", 8.0F)
         + HudFonts.BOLD.getWidth(user, 7.0F)
         + HudFonts.BOLD.getWidth(server, 7.0F)
         + HudFonts.BOLD.getWidth(this.cachedTime, 7.0F);
      identityWidth = Math.max(identityWidth, 150.0F);

      float statsWidth = 20.0F + this.statWidth(fps, "FPS") + 10.0F
         + this.statWidth(ping, "ms") + (showTps ? 10.0F + this.statWidth(tpsText, "TPS") : 0.0F);
      statsWidth = Math.max(statsWidth, 120.0F);

      this.width = (int)Math.ceil(Math.max(identityWidth, statsWidth));
      this.height = (int)(BAR_H * 2.0F + GAP);
      float viewportWidth = this.mc.getWindow().getScaledWidth();
      this.x = Math.max(8.0F, Math.min(this.drag.position.x, viewportWidth - this.width - 8.0F));

      float firstY = this.y;
      this.bar(context, this.x, firstY, identityWidth, BAR_H, alpha);
      float cursor = this.x + 10.0F;
      float center = firstY + BAR_H / 2.0F;
      vr.texture(LOGO, cursor, center - 5.0F, 10.0F, 10.0F, HudStyle.white(alpha));
      cursor += 14.0F;
      HudFonts.BOLD.draw("CLUTCH", cursor, this.textY(8.0F, center), 8.0F, HudStyle.white(alpha));
      cursor += HudFonts.BOLD.getWidth("CLUTCH", 8.0F) + 8.0F;
      cursor = this.separator(context, cursor, firstY, BAR_H, alpha);

      cursor = this.drawSmallIcon(context, HudFonts.USER, cursor, center, 8.0F, alpha);
      HudFonts.BOLD.draw(user, cursor, this.textY(7.0F, center), 7.0F, HudStyle.text(alpha));
      cursor += HudFonts.BOLD.getWidth(user, 7.0F) + 8.0F;
      cursor = this.separator(context, cursor, firstY, BAR_H, alpha);

      cursor = this.drawCloud(context, cursor, center, alpha) + 4.0F;
      HudFonts.BOLD.draw(server, cursor, this.textY(7.0F, center), 7.0F, HudStyle.text(alpha));
      cursor += HudFonts.BOLD.getWidth(server, 7.0F) + 8.0F;
      cursor = this.separator(context, cursor, firstY, BAR_H, alpha);

      cursor = this.drawSmallIcon(context, HudFonts.TIME, cursor, center, 8.0F, alpha);
      HudFonts.BOLD.draw(this.cachedTime, cursor, this.textY(7.0F, center), 7.0F, HudStyle.text(alpha));

      float statsY = firstY + BAR_H + GAP;
      this.bar(context, this.x, statsY, statsWidth, BAR_H, alpha);
      cursor = this.x + 10.0F;
      center = statsY + BAR_H / 2.0F;
      cursor = this.drawStat(context, cursor, center, HudFonts.FPS, fps, "FPS", alpha);
      cursor += 10.0F;
      cursor = this.drawStat(context, cursor, center, HudFonts.PING, ping, "ms", alpha);
      if (showTps) {
         cursor += 10.0F;
         this.drawStat(context, cursor, center, HudFonts.TPS, tpsText, "TPS", alpha);
      }
   }

   private void bar(DrawContext context, float x, float y, float width, float height, float alpha) {
      int background = HudStyle.background(alpha, moduleBackgroundAlpha());
      vr.blur(x, y, width, height, 1.0F, 8.0F, background);
      vr.rect(x, y, width, height, background, 8.0F);
      vr.outline(x, y, width, height, 0.6F, HudStyle.outline(alpha), 8.0F);
      vr.rect(x + 6.0F, y + 0.8F, width - 12.0F, 0.8F, HudStyle.white(alpha * 0.10F), 0.4F);
   }

   private float separator(DrawContext context, float x, float y, float height, float alpha) {
      vr.rect(x + 2.0F, y + 8.0F, 1.0F, height - 16.0F, HudStyle.white(alpha * 0.16F), 0.5F);
      return x + 5.0F;
   }

   private float drawSmallIcon(DrawContext context, String glyph, float x, float center, float size, float alpha) {
      Identifier texture = HudFonts.texture(glyph);
      if (texture != null) {
         vr.texture(texture, x, center - size / 2.0F, size, size, HudStyle.text(alpha));
         return x + size;
      }
      return HudFonts.drawIcon(context, glyph, x, center, size, HudStyle.text(alpha));
   }

   private float drawCloud(DrawContext context, float x, float center, float alpha) {
      int color = HudStyle.text(alpha);
      vr.rect(x + 1.0F, center - 1.0F, 8.0F, 4.0F, color, 2.0F);
      vr.rect(x + 3.0F, center - 4.0F, 4.0F, 6.0F, color, 2.0F);
      vr.rect(x + 6.0F, center - 2.0F, 4.0F, 4.0F, color, 2.0F);
      return x + 10.0F;
   }

   private float statWidth(String value, String label) {
      return 18.0F + 5.0F + HudFonts.BOLD.getWidth(value, 8.0F) + 2.5F
         + HudFonts.BOLD.getWidth(label, 5.5F);
   }

   private float drawStat(DrawContext context, float x, float center, String icon,
                          String value, String label, float alpha) {
      vr.rect(x, center - 9.0F, 18.0F, 18.0F, HudStyle.white(alpha * 0.07F), 5.0F);
      vr.outline(x, center - 9.0F, 18.0F, 18.0F, 0.5F, HudStyle.outline(alpha), 5.0F);
      Identifier texture = HudFonts.texture(icon);
      if (texture != null) {
         vr.texture(texture, x + 5.0F, center - 4.0F, 8.0F, 8.0F, HudStyle.white(alpha));
      }
      float cursor = x + 23.0F;
      HudFonts.BOLD.draw(value, cursor, this.textY(8.0F, center), 8.0F, HudStyle.white(alpha));
      cursor += HudFonts.BOLD.getWidth(value, 8.0F) + 2.5F;
      HudFonts.BOLD.draw(label, cursor, this.textY(5.5F, center), 5.5F, HudStyle.dimText(alpha));
      return x + this.statWidth(value, label);
   }

   private String serverName() {
      if (this.mc.isInSingleplayer()) {
         return "Singleplayer";
      }
      return this.mc.getCurrentServerEntry() == null ? "Multiplayer"
         : this.mc.getCurrentServerEntry().address;
   }

   private int ping() {
      if (this.mc.getNetworkHandler() == null || this.mc.player == null) {
         return 0;
      }
      PlayerListEntry entry = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
      return entry == null ? 0 : Math.max(0, entry.getLatency());
   }

   private void sampleTps() {
      if (this.mc.world == null) {
         return;
      }
      long worldTime = this.mc.world.getTime();
      long now = System.currentTimeMillis();
      if (this.lastWorldTime == Long.MIN_VALUE) {
         this.lastWorldTime = worldTime;
         this.lastTickSample = now;
         return;
      }
      long ticks = worldTime - this.lastWorldTime;
      long elapsed = now - this.lastTickSample;
      if (ticks <= 0L || elapsed < 250L) {
         return;
      }
      float instant = (float)(ticks * 1000.0) / (float)elapsed;
      instant = MathHelper.clamp(instant, 0.0F, 20.0F);
      this.tps = this.tps + (instant - this.tps) * 0.25F;
      this.lastWorldTime = worldTime;
      this.lastTickSample = now;
   }
}
