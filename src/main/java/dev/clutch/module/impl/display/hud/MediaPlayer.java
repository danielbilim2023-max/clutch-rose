package dev.clutch.module.impl.display.hud;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.imageio.ImageIO;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import dev.clutch.event.impl.EventJump;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.ps;
import dev.clutch.utils.render.vr;

/** Compact top-centre Spotify-style now-playing bar. */
public class MediaPlayer extends PillElement {
   public static boolean consumeClick;

   private static final MediaInfo EMPTY = new MediaInfo("", "\u2014", new byte[0], 0L, 0L, false);
   private static final Identifier PLACEHOLDER = Identifier.of("client", "media_logo.png");
   private static final Identifier SPOTIFY = Identifier.of("client", "spotify_logo.png");
   private static final Identifier PREV = Identifier.of("client", "icons/media_prev.png");
   private static final Identifier PLAY = Identifier.of("client", "icons/media_play.png");
   private static final Identifier PAUSE = Identifier.of("client", "icons/media_pause.png");
   private static final Identifier NEXT = Identifier.of("client", "icons/media_next.png");
   private static final float WIDTH = 160.0F;
   private static final float HEIGHT = 48.0F;
   private static final ExecutorService POLL = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "clutch-hud-media");
      thread.setDaemon(true);
      return thread;
   });

   private volatile IMediaSession session;
   private volatile MediaInfo info = EMPTY;
   private volatile long infoAt;
   private volatile boolean polling;
   private long lastPoll;

   private float smoothProgress;
   private float prevX;
   private float prevY;
   private float playX;
   private float playY;
   private float nextX;
   private float nextY;

   public MediaPlayer(Vf drag) {
      super("MediaPlayer", drag);
      this.width = (int)WIDTH;
      this.height = (int)HEIGHT;
   }

   @Override
   protected float rounding() {
      return 12.0F;
   }

   @Override
   public boolean visible() {
      return this.mc.player != null && this.mc.world != null;
   }

   @Override
   protected void draw(DrawContext context, float alpha) {
      this.maybePoll();
      MediaInfo media = this.info == null ? EMPTY : this.info;
      boolean hasTrack = this.session != null
         && (!media.getTitle().isBlank() || !media.getArtist().isBlank());
      String title = hasTrack ? media.getTitle() : "Nothing Playing";
      String artist = hasTrack ? media.getArtist() : "Open Spotify";
      long duration = Math.max(1L, media.getDuration());

      float position = 0.0F;
      if (hasTrack) {
         position = media.getPosition()
            + (media.getPlaying() ? (System.currentTimeMillis() - this.infoAt) / 1000.0F : 0.0F);
      }
      position = Math.max(0.0F, Math.min(duration, position));
      this.smoothProgress = HudStyle.approach(this.smoothProgress, position / duration,
         1.0F - (float)Math.exp(-0.35F));

      this.width = (int)WIDTH;
      this.height = (int)HEIGHT;
      float viewport = this.mc.getWindow().getScaledWidth();
      this.x = (viewport - WIDTH) / 2.0F;
      this.drag.position.x = this.x;
      this.drawPill(context, alpha);

      float pad = 7.0F;
      float art = 34.0F;
      float artX = this.x + pad;
      float artY = this.y + pad;
      this.drawArtwork(context, artX, artY, art, alpha);

      vr.rect(artX + art - 14.0F, artY + art - 14.0F, 14.0F, 14.0F,
         Up.getColor(12, 13, 17, Math.round(215.0F * alpha)), 7.0F);
      vr.texture(SPOTIFY, artX + art - 12.0F, artY + art - 12.0F, 10.0F, 10.0F,
         HudStyle.white(alpha));

      float textX = artX + art + 7.0F;
      float maxTextWidth = this.x + WIDTH - 45.0F - textX;
      HudFonts.BOLD.drawFadingText(title, textX, this.y + 9.0F, maxTextWidth,
         HudStyle.text(alpha), 8.5F);
      HudFonts.BOLD.drawFadingText(artist, textX, this.y + 20.0F, maxTextWidth,
         HudStyle.dimText(alpha), 6.5F);

      float controlsY = this.y + 16.0F;
      this.prevX = this.x + WIDTH - 38.0F;
      this.prevY = controlsY;
      this.playX = this.x + WIDTH - 26.0F;
      this.playY = controlsY;
      this.nextX = this.x + WIDTH - 14.0F;
      this.nextY = controlsY;

      int white = HudStyle.white(alpha);
      vr.texture(PREV, this.prevX - 4.0F, this.prevY - 4.0F, 8.0F, 8.0F, HudStyle.dimText(alpha));
      vr.texture(NEXT, this.nextX - 4.0F, this.nextY - 4.0F, 8.0F, 8.0F, HudStyle.dimText(alpha));
      if (hasTrack && media.getPlaying()) {
         vr.texture(PAUSE, this.playX - 5.0F, this.playY - 5.0F, 10.0F, 10.0F, white);
      } else {
         vr.texture(PLAY, this.playX - 5.0F, this.playY - 5.0F, 10.0F, 10.0F, white);
      }

      float barY = this.y + 32.0F;
      float barW = this.x + WIDTH - pad - textX;
      float barH = 2.2F;
      vr.rect(textX, barY, barW, barH, HudStyle.badgeBackground(alpha), barH / 2.0F);
      if (hasTrack) {
         float fill = Math.max(barH, barW * this.smoothProgress);
         vr.rect(textX, barY, fill, barH, HudStyle.white(alpha * 0.92F), barH / 2.0F);
         vr.rect(textX + fill - 1.8F, barY - 1.1F, 3.6F, 3.6F, HudStyle.white(alpha), 1.8F);
      }

      String elapsed = hasTrack ? format(position) : "--:--";
      String remaining = hasTrack ? "-" + format(Math.max(0L, duration - (long)position)) : "--:--";
      HudFonts.BOLD.draw(elapsed, textX, this.y + 36.0F, 4.5F, HudStyle.dimText(alpha));
      float remainingWidth = HudFonts.BOLD.getWidth(remaining, 4.5F);
      HudFonts.BOLD.draw(remaining, this.x + WIDTH - pad - remainingWidth,
         this.y + 36.0F, 4.5F, HudStyle.dimText(alpha));
   }

   private void drawArtwork(DrawContext context, float x, float y, float size, float alpha) {
      if (ps.hasArtwork()) {
         vr.texture(ps.ARTWORK_ID, x, y, size, size, 1.0F, 6.0F, HudStyle.white(alpha));
      } else {
         vr.rect(x, y, size, size, HudStyle.white(alpha * 0.06F), 6.0F);
         vr.texture(PLACEHOLDER, x + (size - 18.0F) / 2.0F, y + (size - 18.0F) / 2.0F,
            18.0F, 18.0F, 1.0F, 0.0F, HudStyle.white(alpha * 0.85F));
      }
   }

   public boolean onMouseClick(EventJump event) {
      if (event.getAction() != 1 || event.getButton() != 0) {
         return false;
      }
      IMediaSession live = this.session;
      if (live == null) {
         return false;
      }
      double mouseX = event.getMouseX();
      double mouseY = event.getMouseY();
      try {
         if (this.hit(mouseX, mouseY, this.prevX, this.prevY, 7.0F)) {
            consumeClick = true;
            live.previous();
            return true;
         }
         if (this.hit(mouseX, mouseY, this.playX, this.playY, 8.0F)) {
            consumeClick = true;
            live.playPause();
            return true;
         }
         if (this.hit(mouseX, mouseY, this.nextX, this.nextY, 7.0F)) {
            consumeClick = true;
            live.next();
            return true;
         }
      } catch (Throwable ignored) {
         consumeClick = false;
         return false;
      }
      return false;
   }

   private boolean hit(double mouseX, double mouseY, float centerX, float centerY, float radius) {
      return Math.abs(mouseX - centerX) <= radius && Math.abs(mouseY - centerY) <= radius;
   }

   private void maybePoll() {
      long now = System.currentTimeMillis();
      if (this.polling || now - this.lastPoll < 800L) {
         return;
      }
      this.lastPoll = now;
      this.polling = true;
      POLL.submit(() -> {
         try {
            List<IMediaSession> sessions = MediaPlayerInfo.Instance.getMediaSessions();
            IMediaSession best = sessions == null ? null : sessions.stream()
               .filter(candidate -> {
                  MediaInfo media = candidate.getMedia();
                  return media != null && (!media.getTitle().isBlank() || !media.getArtist().isBlank());
               })
               .max(Comparator.comparingInt(candidate -> {
                  MediaInfo media = candidate.getMedia();
                  int score = 0;
                  if (media.getPlaying()) score += 1000;
                  if (media.getPosition() > 0L) score += 100;
                  if (media.getDuration() > 0L) score += 50;
                  String owner = String.valueOf(candidate.getOwner()).toLowerCase();
                  String artist = media.getArtist().toLowerCase();
                  String title = media.getTitle().toLowerCase();
                  if (owner.contains("spotify") || artist.contains("spotify") || title.contains("spotify")) {
                     score += 400;
                  }
                  if (media.getArtworkPng() != null && media.getArtworkPng().length > 0) score += 50;
                  return score;
               }))
               .orElse(null);
            this.session = best;
            if (best != null) {
               MediaInfo media = best.getMedia();
               this.info = media == null ? EMPTY : media;
               this.infoAt = System.currentTimeMillis();
               this.pushArtwork(media);
            } else {
               this.info = EMPTY;
               ps.reset();
            }
         } catch (Throwable ignored) {
            this.info = EMPTY;
         } finally {
            this.polling = false;
         }
      });
   }

   private void pushArtwork(MediaInfo media) {
      if (media == null) {
         return;
      }
      byte[] png = media.getArtworkPng();
      if (png == null || png.length == 0) {
         try {
            BufferedImage image = media.getArtwork();
            if (image != null) {
               ByteArrayOutputStream out = new ByteArrayOutputStream();
               ImageIO.write(image, "png", out);
               png = out.toByteArray();
            }
         } catch (Throwable ignored) {
            png = null;
         }
      }
      if (png != null && png.length > 0) {
         ps.updateArtwork(png);
      }
   }

   private static String format(float seconds) {
      int total = Math.max(0, (int)seconds);
      return String.format("%d:%02d", total / 60, total % 60);
   }
}
