package dev.clutch.ui.mac;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.utils.render.ps;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

/**
 * macOS "Now Playing" widget: 44px artwork, weight-500 track name over a muted
 * artist line, bare transport glyphs (no button chrome) and a hairline progress
 * bar with a thumb that appears on hover. Clicking expands it into the
 * full-screen {@link MacNowPlaying} view; it can be dragged anywhere.
 */
public final class MacMusic extends MacItem {
    private static final MediaInfo EMPTY = new MediaInfo("", "\u2014", new byte[0], 0L, 0L, false);
    private static final ExecutorService POLL = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "clutch-mac-media");
        thread.setDaemon(true);
        return thread;
    });

    private volatile IMediaSession session;
    private volatile MediaInfo info = EMPTY;
    private volatile boolean polling;
    private long lastPoll;
    private float smoothProgress;

    private float prevX;
    private float prevY;
    private float playX;
    private float playY;
    private float nextX;
    private float nextY;
    private float barX;
    private float barY;
    private float barW;
    private float barH;
    private float hitRadius;

    private Runnable onExpand;
    private final MacMotion prevHover = new MacMotion();
    private final MacMotion playHover = new MacMotion();
    private final MacMotion nextHover = new MacMotion();
    private final MacMotion expandHover = new MacMotion();

    public MacMusic() {
        setDraggable(true);
    }

    public void setExpandAction(Runnable value) {
        this.onExpand = value;
    }

    public IMediaSession session() {
        return session;
    }

    public MediaInfo media() {
        return info == null ? EMPTY : info;
    }

    public boolean hasTrack() {
        IMediaSession live = session;
        MediaInfo media = media();
        return live != null && media != EMPTY && (!media.getTitle().isEmpty() || !media.getArtist().isEmpty());
    }

    private void maybePoll() {
        if (polling || System.currentTimeMillis() - lastPoll < 900L) return;
        lastPoll = System.currentTimeMillis();
        polling = true;
        POLL.submit(() -> {
            try {
                List<IMediaSession> sessions = MediaPlayerInfo.Instance.getMediaSessions();
                IMediaSession best = sessions == null ? null : sessions.stream().filter(candidate -> {
                    MediaInfo media = candidate.getMedia();
                    if (media == null) return false;
                    return !media.getTitle().trim().isEmpty() || !media.getArtist().trim().isEmpty();
                }).max(Comparator.comparingInt(candidate -> {
                    MediaInfo media = candidate.getMedia();
                    int score = 0;
                    if (media.getPlaying()) score += 1000;
                    if (media.getPosition() > 0L) score += 100;
                    if (media.getDuration() > 0L) score += 50;
                    String owner = String.valueOf(candidate.getOwner()).toLowerCase();
                    String artist = media.getArtist().toLowerCase();
                    String title = media.getTitle().toLowerCase();
                    if (owner.contains("spotify") || artist.contains("spotify") || title.contains("spotify")) score += 200;
                    if (media.getArtworkPng() != null && media.getArtworkPng().length > 0) score += 50;
                    return score;
                })).orElse(null);
                session = best;
                if (best != null) {
                    MediaInfo media = best.getMedia();
                    info = media == null ? EMPTY : media;
                    if (media != null) ps.updateArtwork(media.getArtworkPng());
                } else {
                    info = EMPTY;
                }
            } catch (Throwable error) { MacLog.once("MacMusic", error);
                info = EMPTY;
            } finally {
                polling = false;
            }
        });
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        maybePoll();
        alpha *= applyReveal();
        if (alpha <= 0.004F) return;

        float lift = liftValue();
        boolean playing = hasTrack();
        MediaInfo media = media();
        float top = y - lift * 3.0F * scale;

        // Frosted panel: radius 16, 1px border, soft shadow.
        MacCanvas.glass(ctx, x, top, w, h, MacStyle.RADIUS_PANEL * scale, MacStyle.GLASS_PANEL,
            alpha * 0.98F, true);

        float pad = 13.0F * scale;
        float art = 38.0F * scale;
        float artX = x + pad;
        float artY = top + (h - art) * 0.5F - 5.0F * scale;
        float artR = 8.0F * scale;
        if (ps.hasArtwork()) {
            MacCanvas.textureRounded(ctx, ps.ARTWORK_ID, artX, artY, art, art, artR,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        } else {
            MacCanvas.roundRect(ctx, artX, artY, art, art, artR, MacStyle.alpha(0x2EFFFFFF, alpha));
            MacIcons.atlasCentered(ctx, GuiIcons.Icon.SOUND, artX + art * 0.5F, artY + art * 0.5F,
                art * 0.44F, MacStyle.alpha(MacStyle.TEXT_70, alpha));
        }

        // Bare transport controls on the right, 28px apart.
        float gap = 25.0F * scale;
        float glyph = 15.0F * scale;
        float controlsY = artY + art * 0.5F;
        this.hitRadius = 12.0F * scale;
        this.nextX = x + w - pad - gap;
        this.playX = nextX - gap;
        this.prevX = playX - gap;
        this.prevY = controlsY;
        this.playY = controlsY;
        this.nextY = controlsY;
        drawGlyph(ctx, prevX, controlsY, glyph, alpha, playing, 1, prevHover, mouseX, mouseY);
        drawGlyph(ctx, playX, controlsY, glyph, alpha, playing, 0, playHover, mouseX, mouseY);
        drawGlyph(ctx, nextX, controlsY, glyph, alpha, playing, 2, nextHover, mouseX, mouseY);

        // Title / artist.
        float textX = artX + art + 13.0F * scale;
        float textRight = prevX - hitRadius - 6.0F * scale;
        float textW = Math.max(20.0F * scale, textRight - textX);
        String title = playing ? media.getTitle() : "Nothing Playing";
        String artist = playing ? media.getArtist() : "Click to open the player";
        MacCanvas.textFitted(ctx, title, textX, artY + 3.0F * scale, textW, MacStyle.FONT_BODY * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), true);
        MacCanvas.textFitted(ctx, artist, textX, artY + 19.0F * scale, textW, MacStyle.FONT_CAPTION * scale,
            MacStyle.alpha(MacStyle.TEXT_60, alpha), false);

        // Hairline progress bar across the panel, thumb on hover.
        long duration = Math.max(1L, media.getDuration());
        long position = MathHelper.clamp(media.getPosition(), 0L, duration);
        float fraction = duration <= 1L ? 0.0F : (float) position / (float) duration;
        this.smoothProgress = playing ? MathHelper.lerp(0.2F, this.smoothProgress, fraction) : 0.0F;
        this.barX = x + pad;
        this.barW = w - pad * 2.0F;
        this.barH = 2.0F * scale;
        this.barY = top + h - 11.0F * scale;
        MacCanvas.roundRect(ctx, barX, barY, barW, barH, barH * 0.5F, MacStyle.alpha(0x33FFFFFF, alpha));
        if (playing && smoothProgress > 0.004F) {
            MacCanvas.roundRect(ctx, barX, barY, barW * smoothProgress, barH, barH * 0.5F,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        }
        boolean overBar = mouseX >= barX - 8.0F * scale && mouseX <= barX + barW + 8.0F * scale
            && mouseY >= barY - 8.0F * scale && mouseY <= barY + 8.0F * scale;
        if (playing && overBar) {
            MacCanvas.circle(ctx, barX + barW * smoothProgress, barY + barH * 0.5F, 3.0F * scale,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        }

        expandHover.towards(over(mouseX, mouseY));
        if (expandHover.value() > 0.02F) {
            MacIcons.chevron(ctx, x + w * 0.5F, top + h + 7.0F * scale + (1.0F - expandHover.value()) * 3.0F * scale,
                9.0F * scale, 1.5F * scale, MacStyle.alpha(MacStyle.TEXT_50, alpha * expandHover.value()), true);
        }
    }

    private boolean over(float mouseX, float mouseY) {
        return mouseX >= x && mouseX <= x + w && mouseY >= y - 4.0F * scale && mouseY <= y + h;
    }

    private void drawGlyph(DrawContext ctx, float cx, float cy, float size, float alpha, boolean playing,
                           int kind, MacMotion hover, float mouseX, float mouseY) {
        boolean hot = Math.hypot(mouseX - cx, mouseY - cy) <= hitRadius + 4.0F * scale;
        hover.towards(hot || (kind == 0 && playing && media().getPlaying() && hot));
        float hv = hover.value();
        int base = MacStyle.TEXT_80;
        int color = MacStyle.alpha(MacStyle.blend(base, MacStyle.TEXT, hv), alpha);
        switch (kind) {
            case 0 -> {
                if (playing && media().getPlaying()) MacIcons.pause(ctx, cx, cy, size * 1.05F, color);
                else MacIcons.play(ctx, cx, cy, size * 1.05F, color);
            }
            case 1 -> MacIcons.skip(ctx, cx, cy, size, color, false);
            default -> MacIcons.skip(ctx, cx, cy, size, color, true);
        }
    }

    private static String format(long seconds) {
        long value = Math.max(0L, seconds);
        return String.format("%d:%02d", value / 60L, value % 60L);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        IMediaSession live = session;
        if (live != null) {
            if (Math.hypot(mouseX - prevX, mouseY - prevY) <= hitRadius + 4.0F * scale) {
                try { live.previous(); } catch (Throwable error) { MacLog.once("MacMusic", error); }
                MacSound.click();
                return true;
            }
            if (Math.hypot(mouseX - playX, mouseY - playY) <= hitRadius + 4.0F * scale) {
                try { live.playPause(); } catch (Throwable error) { MacLog.once("MacMusic", error); }
                MacSound.toggle(!media().getPlaying());
                return true;
            }
            if (Math.hypot(mouseX - nextX, mouseY - nextY) <= hitRadius + 4.0F * scale) {
                try { live.next(); } catch (Throwable error) { MacLog.once("MacMusic", error); }
                MacSound.click();
                return true;
            }
        }
        if (mouseX >= x && mouseX <= x + w && mouseY >= y - 4.0F * scale && mouseY <= y + h) {
            if (beginDrag(mouseX, mouseY)) {
                MacSound.click();
                return true;
            }
        }
        return false;
    }

    public void expand() {
        if (onExpand != null) onExpand.run();
    }
}
