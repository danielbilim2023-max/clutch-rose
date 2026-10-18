package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/**
 * Generic glass progress screen used for loading / connecting / saving states:
 * an indeterminate spinner, a headline, a supporting line and an optional
 * determinate bar — all inside the macOS window.
 */
@Environment(EnvType.CLIENT)
public final class MacProgressScreen extends MacGlassScreen {
    private String headline;
    private String detail;
    private float progress = -1.0F;
    private float spin;
    private float elapsed;
    private final int glyph;
    private final int tint;

    public MacProgressScreen(String headline, String detail) {
        this(headline, detail, MacGlyphs.SPINNER, MacStyle.ACCENT);
    }

    public MacProgressScreen(String headline, String detail, int glyph, int tint) {
        super(Text.literal(headline == null ? "Working" : headline));
        this.headline = headline;
        this.detail = detail;
        this.glyph = glyph;
        this.tint = tint;
    }

    public MacProgressScreen status(String headline, String detail) {
        this.headline = headline;
        this.detail = detail;
        return this;
    }

    /** {@code -1} for indeterminate. */
    public MacProgressScreen progress(float value) {
        this.progress = value;
        return this;
    }

    @Override
    protected float windowWidth(float s) {
        return 520.0F * s;
    }

    @Override
    protected float windowHeight(float s) {
        return 240.0F * s;
    }

    @Override
    protected void renderContent(DrawContext ctx, float mouseX, float mouseY, float delta, float a) {
        spin += delta * 260.0F;
        elapsed += delta;
        MacGlassKit.Rect content = contentRect(26.0F);
        float centerX = content.cx();

        MacGlyphs.draw(ctx, glyph, centerX, content.y() + 34.0F * scale, 42.0F * scale,
            MacStyle.alpha(tint, a * 0.35F));
        MacGlassKit.spinner(ctx, centerX, content.y() + 34.0F * scale, 30.0F * scale, scale, a, tint, spin);

        MacType.drawCentered(ctx, MacType.Role.TITLE, headline, centerX, content.y() + 76.0F * scale, scale,
            MacStyle.alpha(MacStyle.TEXT, a));
        if (detail != null && !detail.isBlank()) {
            MacType.drawCentered(ctx, MacType.Role.CAPTION,
                MacType.elide(MacType.Role.CAPTION, detail, content.w(), scale),
                centerX, content.y() + 102.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_50, a));
        }

        MacGlassKit.Rect bar = new MacGlassKit.Rect(content.x() + content.w() * 0.18F,
            content.bottom() - 34.0F * scale, content.w() * 0.64F, 5.0F * scale);
        if (progress >= 0.0F) {
            MacGlassKit.progressBar(ctx, bar, scale, a, progress, tint, false);
        } else {
            float phase = (elapsed * 0.9F) % 1.0F;
            MacCanvas.roundRect(ctx, bar.x(), bar.y(), bar.w(), bar.h(), bar.h() * 0.5F,
                MacStyle.alpha(MacStyle.FILL_TOGGLE_OFF, a));
            float span = bar.w() * 0.34F;
            float x = bar.x() + (bar.w() - span) * (0.5F - 0.5F * (float) Math.cos(phase * Math.PI * 2.0F));
            MacCanvas.roundRect(ctx, x, bar.y(), span, bar.h(), bar.h() * 0.5F, MacStyle.alpha(tint, a));
        }
        MacType.drawCentered(ctx, MacType.Role.FOOTNOTE,
            progress >= 0.0F ? Math.round(progress * 100.0F) + "%" : "Please wait",
            centerX, bar.bottom() + 10.0F * scale, scale, MacStyle.alpha(MacStyle.TEXT_40, a));
    }
}
