package dev.clutch.ui.mac;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import dev.clutch.utils.render.et;
import dev.clutch.utils.render.ps;
import dev.clutch.utils.render.vr;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

/**
 * Full-screen "Now Playing" view. The album art is blown up to cover the whole
 * display and blurred into a soft backdrop; on top sit a glass transport sheet
 * with separate circular controls, a scrubber, and a lyrics panel that reads
 * real {@code .lrc} files from {@code config/clutch-lyrics} and highlights the
 * active line against the live playback position.
 */
public final class MacNowPlaying extends MacItem {
    private boolean active;
    private final MacMotion open = new MacMotion(0.0F);
    private float smoothProgress;
    private float idlePhase;
    private float scrubHover;
    private float artSize;

    private final MacMotion closeHover = new MacMotion();
    private final MacMotion moreHover = new MacMotion();
    private final MacMotion searchHover = new MacMotion();
    private final MacMotion playHover = new MacMotion();
    private final MacMotion prevHover = new MacMotion();
    private final MacMotion nextHover = new MacMotion();
    private final MacMotion shuffleHover = new MacMotion();
    private final MacMotion queueHover = new MacMotion();
    private final MacMotion lyricsScroll = new MacMotion();

    private MacMusic music;
    private Runnable onClose;

    private float prevX;
    private float prevY;
    private float playX;
    private float playY;
    private float nextX;
    private float nextY;
    private float shuffleX;
    private float shuffleY;
    private float queueX;
    private float queueY;
    private float buttonRadius;
    private float scrubX;
    private float scrubY;
    private float scrubW;

    public void bind(MacMusic music, Runnable onClose) {
        this.music = music;
        this.onClose = onClose;
    }

    public void openView() {
        active = true;
        MacLyrics.ensureExample();
    }

    public void closeView() {
        active = false;
    }

    public boolean isOpen() {
        return active || open.value() > 0.01F;
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        open.spring(active ? 1.0F : 0.0F, 150.0F, 18.0F);
        float e = MathHelper.clamp(open.value(), 0.0F, 1.0F);
        float eased = MacStyle.easeOutCubic(e);
        if (eased <= 0.004F) return;
        alpha *= eased;

        IMediaSession session = music == null ? null : music.session();
        MediaInfo media = music == null ? new MediaInfo("", "\u2014", new byte[0], 0L, 0L, false) : music.media();
        boolean playing = music != null && music.hasTrack();
        String title = playing ? media.getTitle() : "Nothing Playing";
        String artist = playing ? media.getArtist() : "Start a track to see it here";
        MacLyrics.load(title, artist);

        // 1. Full-bleed cover of the album art (or a calm gradient when idle).
        if (ps.hasArtwork()) {
            float[] uv = coverUv(w, h);
            MacCanvas.textureCrop(ctx, ps.ARTWORK_ID, 0.0F, 0.0F, w, h, uv[0], uv[1], uv[2], uv[3],
                MacStyle.alpha(0xFFFFFFFF, 0.85F + 0.15F * alpha));
        } else {
            MacCanvas.verticalGradient(ctx, 0.0F, 0.0F, w, h, MacStyle.alpha(0xFF2A1C3A, alpha),
                MacStyle.alpha(0xFF0B0810, alpha));
        }
        // 2. Capture + blur it so the glass sheets sample the softened art.
        et.capture(3);
        vr.glassFull(-8.0F, -8.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0,
            0.0F, 0.0F, 0.0F, 0.0F);
        // 3. Readability scrim, heavier at the bottom (macOS "material" ramp).
        MacCanvas.verticalGradient(ctx, 0.0F, 0.0F, w, h, MacStyle.alpha(0x40000000, alpha),
            MacStyle.alpha(0xA6000000, alpha));

        float pad = 18.0F;

        // --- Top bar: close, search, more ------------------------------------
        float circleR = 15.0F;
        boolean closeHot = Math.hypot(mouseX - (pad + circleR), mouseY - (pad + circleR)) <= circleR + 3.0F;
        closeHover.towards(closeHot);
        MacCanvas.glass(ctx, pad, pad, circleR * 2.0F, circleR * 2.0F, circleR, MacStyle.GLASS_RAISED,
            alpha * (0.8F + 0.2F * closeHover.value()), false);
        MacGlyphs.draw(ctx, MacGlyphs.CLOSE, pad + circleR, pad + circleR, circleR * 0.9F,
            MacStyle.alpha(MacStyle.TEXT, alpha));

        float moreR = 15.0F;
        float moreCx = w - pad - moreR;
        boolean moreHot = Math.hypot(mouseX - moreCx, mouseY - (pad + moreR)) <= moreR + 3.0F;
        moreHover.towards(moreHot);
        MacCanvas.glass(ctx, moreCx - moreR, pad, moreR * 2.0F, moreR * 2.0F, moreR, MacStyle.GLASS_RAISED,
            alpha * (0.8F + 0.2F * moreHover.value()), false);
        MacGlyphs.draw(ctx, MacGlyphs.ELLIPSIS, moreCx, pad + moreR, moreR * 0.95F,
            MacStyle.alpha(MacStyle.TEXT, alpha));

        float searchW = Math.min(w * 0.30F, 300.0F);
        float searchH = 26.0F;
        float searchX = (w - searchW) * 0.5F;
        boolean searchHot = mouseX >= searchX && mouseX <= searchX + searchW
            && mouseY >= pad && mouseY <= pad + searchH;
        searchHover.towards(searchHot);
        MacCanvas.glass(ctx, searchX, pad + circleR - searchH * 0.5F, searchW, searchH, searchH * 0.5F,
            MacStyle.GLASS_RAISED, alpha * (0.7F + 0.2F * searchHover.value()), false);
        MacGlyphs.draw(ctx, MacGlyphs.SEARCH, searchX + 16.0F, pad + circleR, 12.0F,
            MacStyle.alpha(MacStyle.TEXT_60, alpha));
        MacType.draw(ctx, MacType.Role.FOOTNOTE, "Find related content", searchX + 28.0F,
            pad + circleR - 5.5F, 1.0F, MacStyle.alpha(MacStyle.TEXT_50, alpha));

        // --- Album art (left of centre) --------------------------------------
        artSize = Math.min(w * 0.24F, h * 0.40F);
        float artCx = w * 0.44F;
        float artCy = h * 0.45F;
        if (ps.hasArtwork()) {
            MacCanvas.textureRounded(ctx, ps.ARTWORK_ID, artCx - artSize * 0.5F, artCy - artSize * 0.5F,
                artSize, artSize, 14.0F, MacStyle.alpha(0xFFFFFFFF, alpha));
        } else {
            MacCanvas.roundRect(ctx, artCx - artSize * 0.5F, artCy - artSize * 0.5F, artSize, artSize,
                14.0F, MacStyle.alpha(0x33FFFFFF, alpha));
            MacType.drawCentered(ctx, MacType.Role.DISPLAY, "\u266B", artCx, artCy - 12.0F,
                1.0F, MacStyle.alpha(MacStyle.TEXT_50, alpha));
        }
        MacCanvas.glassSheen(ctx, artCx - artSize * 0.5F, artCy - artSize * 0.5F, artSize, artSize, 14.0F,
            alpha * 0.35F);

        // --- Lyrics panel (right) --------------------------------------------
        float lyricsW = Math.min(w * 0.34F, 380.0F);
        float lyricsX = w - pad - lyricsW;
        float lyricsY = pad + circleR * 2.0F + 16.0F;
        float lyricsH = h - lyricsY - pad - 150.0F;
        if (lyricsH > 90.0F) {
            drawLyrics(ctx, lyricsX, lyricsY, lyricsW, lyricsH, media, playing, alpha);
        }

        // --- Transport sheet under the art -----------------------------------
        float sheetW = Math.max(artSize * 1.22F, 300.0F);
        float sheetH = 116.0F;
        float sheetX = artCx - sheetW * 0.5F;
        float sheetY = artCy + artSize * 0.5F + 14.0F;
        if (sheetY + sheetH > h - pad) sheetY = h - pad - sheetH;
        MacCanvas.glass(ctx, sheetX, sheetY, sheetW, sheetH, 16.0F, MacStyle.GLASS_RAISED, alpha, true);

        float innerPad = 16.0F;
        float centerX = sheetX + sheetW * 0.5F;
        MacType.drawCentered(ctx, MacType.Role.LABEL,
            MacType.elide(MacType.Role.LABEL, title, sheetW - innerPad * 2.0F, 1.0F), centerX,
            sheetY + 12.0F, 1.0F, MacStyle.alpha(MacStyle.TEXT, alpha));
        MacType.drawCentered(ctx, MacType.Role.CAPTION,
            MacType.elide(MacType.Role.CAPTION, artist, sheetW - innerPad * 2.0F, 1.0F), centerX,
            sheetY + 28.0F, 1.0F, MacStyle.alpha(MacStyle.TEXT_60, alpha));

        // Scrubber.
        long duration = Math.max(1L, media.getDuration());
        long position = MathHelper.clamp(media.getPosition(), 0L, duration);
        float fraction = duration <= 1L ? 0.0F : (float) position / (float) duration;
        this.smoothProgress = playing ? MathHelper.lerp(0.2F, this.smoothProgress, fraction) : 0.0F;
        scrubX = sheetX + innerPad;
        scrubW = sheetW - innerPad * 2.0F;
        scrubY = sheetY + 50.0F;
        boolean overScrub = mouseX >= scrubX - 6.0F && mouseX <= scrubX + scrubW + 6.0F
            && mouseY >= scrubY - 8.0F && mouseY <= scrubY + 8.0F;
        scrubHover = MacAnim.lerp(scrubHover, overScrub ? 1.0F : 0.0F, 0.2F);
        MacCanvas.roundRect(ctx, scrubX, scrubY, scrubW, 3.0F, 1.5F, MacStyle.alpha(0x33FFFFFF, alpha));
        if (playing && smoothProgress > 0.002F) {
            MacCanvas.roundRect(ctx, scrubX, scrubY, scrubW * smoothProgress, 3.0F, 1.5F,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        }
        float thumbR = (2.6F + 2.0F * scrubHover);
        if (playing) {
            MacCanvas.circle(ctx, scrubX + scrubW * smoothProgress, scrubY + 1.5F, thumbR,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        }
        MacType.draw(ctx, MacType.Role.FOOTNOTE, format(position), scrubX, scrubY + 9.0F, 1.0F,
            MacStyle.alpha(MacStyle.TEXT_50, alpha));
        MacType.drawRight(ctx, MacType.Role.FOOTNOTE,
            playing ? "-" + format(Math.max(0L, duration - position)) : "0:00", scrubX + scrubW,
            scrubY + 9.0F, 1.0F, MacStyle.alpha(MacStyle.TEXT_50, alpha));

        // Separate circular glass controls.
        this.buttonRadius = 17.0F;
        float controlsY = sheetY + sheetH - 26.0F;
        float gap = 40.0F;
        this.shuffleX = centerX - gap * 2.0F;
        this.prevX = centerX - gap;
        this.playX = centerX;
        this.nextX = centerX + gap;
        this.queueX = centerX + gap * 2.0F;
        this.shuffleY = controlsY;
        this.prevY = controlsY;
        this.playY = controlsY;
        this.nextY = controlsY;
        this.queueY = controlsY;

        drawCircleControl(ctx, shuffleX, controlsY, buttonRadius * 0.82F, alpha, MacGlyphs.SHUFFLE,
            shuffleHover, mouseX, mouseY, MacStyle.PURPLE, false);
        drawCircleControl(ctx, prevX, controlsY, buttonRadius * 0.92F, alpha, MacGlyphs.PREVIOUS,
            prevHover, mouseX, mouseY, MacStyle.ACCENT, false);
        drawCircleControl(ctx, playX, controlsY, buttonRadius * 1.16F, alpha,
            playing && media.getPlaying() ? MacGlyphs.PAUSE : MacGlyphs.PLAY, playHover, mouseX, mouseY,
            MacStyle.ACCENT, true);
        drawCircleControl(ctx, nextX, controlsY, buttonRadius * 0.92F, alpha, MacGlyphs.NEXT,
            nextHover, mouseX, mouseY, MacStyle.ACCENT, false);
        drawCircleControl(ctx, queueX, controlsY, buttonRadius * 0.82F, alpha, MacGlyphs.QUEUE,
            queueHover, mouseX, mouseY, MacStyle.TEAL, false);

        // Queue count chip.
        if (playing) {
            MacType.drawCentered(ctx, MacType.Role.FOOTNOTE, "Now playing", centerX,
                sheetY + sheetH + 10.0F, 1.0F, MacStyle.alpha(MacStyle.TEXT_40, alpha));
        }
    }

    private void drawCircleControl(DrawContext ctx, float cx, float cy, float radius, float alpha, int glyph,
                                   MacMotion hover, float mouseX, float mouseY, int tint, boolean primary) {
        boolean hot = Math.hypot(mouseX - cx, mouseY - cy) <= radius + 4.0F;
        hover.towards(hot);
        MacGlassKit.circleButton(ctx, cx, cy, radius, alpha, glyph, hover.value(), tint, primary);
    }

    private void drawLyrics(DrawContext ctx, float x, float y, float w, float h, MediaInfo media,
                            boolean playing, float alpha) {
        MacGlassKit.eyebrow(ctx, MacLyrics.available() ? "Lyrics" : "Lyrics unavailable", x, y, 1.0F,
            alpha * 0.7F);

        if (!MacLyrics.available()) {
            MacType.draw(ctx, MacType.Role.HEADLINE,
                MacLyrics.looking() ? "Looking up lyrics\u2026" : "No lyrics yet",
                x, y + 28.0F, 1.0F, MacStyle.alpha(0x99FFFFFF, alpha));
            MacType.draw(ctx, MacType.Role.CAPTION,
                MacLyrics.looking() ? "Fetching from lrclib.net" : "Drop a .lrc file in config/clutch-lyrics",
                x, y + 50.0F, 1.0F, MacStyle.alpha(MacStyle.TEXT_40, alpha));
            return;
        }

        long position = Math.max(0L, media.getPosition());
        int activeIndex = MacLyrics.synced() ? MacLyrics.activeIndex(position) : -1;
        List<MacLyrics.Line> lines = MacLyrics.lines();

        float lineH = 34.0F;
        float top = y + 22.0F;
        float viewH = h - 44.0F;
        float target = activeIndex < 0 ? 0.0F : activeIndex * lineH - viewH * 0.4F;
        lyricsScroll.approach(target, 7.0F);
        lyricsScroll.set(MacStyle.clamp(lyricsScroll.value(), 0.0F, Math.max(0.0F, lines.size() * lineH - viewH)));

        int first = Math.max(0, (int) (lyricsScroll.value() / lineH) - 1);
        int last = Math.min(lines.size() - 1, first + (int) (viewH / lineH) + 3);
        for (int i = first; i <= last; i++) {
            float ly = top + i * lineH - lyricsScroll.value();
            if (ly < top - lineH || ly > top + viewH) continue;
            boolean current = i == activeIndex;
            float closeness = 1.0F - Math.min(1.0F, Math.abs(i - Math.max(0, activeIndex)) * 0.22F);
            int color = current ? 0xFFFFFFFF : 0x52FFFFFF;
            float size = current ? 1.0F : 0.94F;
            if (current) {
                MacCanvas.circle(ctx, x - 7.0F, ly + 8.0F, 2.6F,
                    MacStyle.alpha(MacStyle.ACCENT, alpha * 0.95F));
            }
            MacType.draw(ctx, current ? MacType.Role.HEADLINE : MacType.Role.CALLOUT,
                MacType.elide(MacType.Role.CALLOUT, lines.get(i).text(), w - 20.0F, 1.0F), x + 4.0F, ly,
                size, MacStyle.alpha(color, alpha * (current ? 1.0F : 0.62F)));
            if (current && MacLyrics.synced()) {
                // Karaoke-style progress underline for the active line.
                float progress = MacLyrics.lineProgress(position);
                float textW = MacType.width(MacType.Role.BODY,
                    MacType.elide(MacType.Role.BODY, lines.get(i).text(), w - 28.0F, 1.0F), size);
                MacCanvas.roundRect(ctx, x + 14.0F, ly + 18.0F, textW * progress, 2.0F, 1.0F,
                    MacStyle.alpha(MacStyle.ACCENT, alpha * 0.9F));
            }
        }
        MacType.draw(ctx, MacType.Role.FOOTNOTE, MacLyrics.source(), x + 14.0F, y + h - 18.0F, 1.0F,
            MacStyle.alpha(MacStyle.TEXT_30, alpha));
    }

    private static String format(long seconds) {
        long value = Math.max(0L, seconds);
        return String.format("%d:%02d", value / 60L, value % 60L);
    }

    /** Cover-fit UVs for a square source texture filling a {@code w x h} target. */
    private static float[] coverUv(float w, float h) {
        float aspect = w / Math.max(1.0F, h);
        if (aspect >= 1.0F) {
            float crop = (1.0F - 1.0F / aspect) * 0.5F;
            return new float[]{0.0F, crop, 1.0F, 1.0F - crop};
        }
        float crop = (1.0F - aspect) * 0.5F;
        return new float[]{crop, 0.0F, 1.0F - crop, 1.0F};
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!active) return false;
        IMediaSession session = music == null ? null : music.session();
        float circleR = 15.0F;
        float pad = 18.0F;
        if (Math.hypot(mouseX - (pad + circleR), mouseY - (pad + circleR)) <= circleR + 4.0F) {
            MacSound.close();
            if (onClose != null) onClose.run();
            return true;
        }
        if (session == null) {
            return contains(mouseX, mouseY);
        }
        if (Math.hypot(mouseX - prevX, mouseY - prevY) <= buttonRadius + 4.0F) {
            try { session.previous(); } catch (Throwable error) { MacLog.once("MacNowPlaying", error); }
            MacSound.click();
            return true;
        }
        if (Math.hypot(mouseX - playX, mouseY - playY) <= buttonRadius + 6.0F) {
            try { session.playPause(); } catch (Throwable error) { MacLog.once("MacNowPlaying", error); }
            MacSound.toggle(!(music != null && music.media().getPlaying()));
            return true;
        }
        if (Math.hypot(mouseX - nextX, mouseY - nextY) <= buttonRadius + 4.0F) {
            try { session.next(); } catch (Throwable error) { MacLog.once("MacNowPlaying", error); }
            MacSound.click();
            return true;
        }
        if (Math.hypot(mouseX - shuffleX, mouseY - shuffleY) <= buttonRadius + 4.0F) {
            MacSound.switchControl();
            return true;
        }
        if (Math.hypot(mouseX - queueX, mouseY - queueY) <= buttonRadius + 4.0F) {
            MacSound.page();
            return true;
        }
        return contains(mouseX, mouseY);
    }

    public boolean keyPressed(int keyCode) {
        if (active && (keyCode == 256 || keyCode == 257)) {
            MacSound.close();
            if (onClose != null) onClose.run();
            return true;
        }
        if (active && keyCode == 32) {
            IMediaSession session = music == null ? null : music.session();
            if (session != null) {
                try { session.playPause(); } catch (Throwable error) { MacLog.once("MacNowPlaying", error); }
                MacSound.toggle(!(music != null && music.media().getPlaying()));
            }
            return true;
        }
        return active;
    }
}
