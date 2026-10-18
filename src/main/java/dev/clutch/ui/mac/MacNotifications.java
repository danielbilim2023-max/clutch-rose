package dev.clutch.ui.mac;

import dev.clutch.utils.misc.Oq;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;

/**
 * Notification Center stack (top-right), styled like the reference: compact
 * translucent glass cards with a coloured app chip on the left, a bold name, a
 * quiet "Notification" line and a relative age on the right. Cards spring in
 * from the right and slide back out when dismissed; click to dismiss.
 */
public final class MacNotifications extends MacItem {
    private static final int MAX_VISIBLE = 4;
    private static final float CARD_WIDTH = 184.0F;
    private static final float CARD_HEIGHT = 38.0F;

    private final Map<Oq.Pq, MacMotion> motions = new IdentityHashMap<>();
    private final Map<Oq.Pq, Long> born = new IdentityHashMap<>();

    private static int tint(Oq.Qq type) {
        return switch (type) {
            case WARNING -> MacStyle.ORANGE;
            case MODULE -> MacStyle.PURPLE;
            case EFFECT -> MacStyle.SUCCESS;
            default -> MacStyle.ACCENT;
        };
    }

    private static String[] titleBody(Oq.Pq entry) {
        String text = entry.text == null ? "" : entry.text;
        if (entry.type == Oq.Qq.MODULE || text.contains("activated") || text.contains("deactivated")) {
            String feature = text;
            if (feature.startsWith("Feature ")) feature = feature.substring(8);
            int cut = Math.max(feature.indexOf(" activated"), feature.indexOf(" deactivated"));
            if (cut > 0) feature = feature.substring(0, cut);
            String state = text.contains("deactivated") ? "disabled" : "enabled";
            return new String[]{"Module", feature.trim() + " " + state};
        }
        if (text.contains(" \u2014 ")) {
            String[] parts = text.split(" \u2014 ", 2);
            return new String[]{parts[0], parts[1]};
        }
        String title = switch (entry.type) {
            case WARNING -> "Warning";
            case EFFECT -> "Effect";
            case MODULE -> "Module";
            default -> "Notification";
        };
        return new String[]{title, text};
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        renew();
        alpha *= applyReveal();
        List<Oq.Pq> visible;
        synchronized (Oq.entries()) {
            visible = new ArrayList<>(Oq.entries());
        }
        if (visible.isEmpty() && motions.isEmpty()) return;

        float s = scale;
        float cardW = CARD_WIDTH * s;
        float cardH = CARD_HEIGHT * s;
        float gap = 6.0F * s;
        float margin = 12.0F * s;
        int shown = 0;
        for (Oq.Pq entry : visible) {
            MacMotion motion = motions.get(entry);
            if (motion == null) continue;
            float ease = motion.value();
            if (ease <= 0.01F) continue;
            if (shown >= MAX_VISIBLE) break;
            float eased = MacStyle.easeOutCubic(MacStyle.clamp01(ease));
            float cx = x + w - cardW - margin + (1.0F - eased) * (cardW + margin);
            float cy = y + shown * (cardH + gap);
            drawCard(ctx, entry, cx, cy, cardW, cardH, mouseX, mouseY, alpha * MacStyle.clamp01(ease * 1.3F));
            shown++;
        }
    }

    private void drawCard(DrawContext ctx, Oq.Pq entry, float cx, float cy, float w, float h,
                          float mouseX, float mouseY, float alpha) {
        boolean over = mouseX >= cx && mouseX <= cx + w && mouseY >= cy && mouseY <= cy + h;
        float radius = 10.0F * scale;
        MacCanvas.glass(ctx, cx, cy, w, h, radius, MacStyle.GLASS_RAISED, alpha * (0.82F + (over ? 0.16F : 0.0F)), true);

        float pad = 8.0F * scale;
        float chip = 23.0F * scale;
        float chipX = cx + pad;
        float chipY = cy + (h - chip) * 0.5F;
        int tone = tint(entry.type);
        MacCanvas.roundRect(ctx, chipX, chipY, chip, chip, 7.0F * scale, MacStyle.alpha(tone, alpha));
        MacCanvas.glassSheen(ctx, chipX, chipY, chip, chip, 7.0F * scale, alpha * 0.55F);
        if (entry.effectTexture != null) {
            MacCanvas.textureRounded(ctx, entry.effectTexture, chipX, chipY, chip, chip, 7.0F * scale,
                MacStyle.alpha(0xFFFFFFFF, alpha));
        } else {
            String glyph = switch (entry.type) {
                case WARNING -> "!";
                case MODULE -> "\u25C6";
                case EFFECT -> "\u2726";
                default -> "i";
            };
            MacCanvas.textCentered(ctx, glyph, chipX + chip * 0.5F, chipY + chip * 0.5F - 5.0F * scale,
                12.0F * scale, MacStyle.alpha(0xFFFFFFFF, alpha), true);
        }

        String[] split = titleBody(entry);
        float ageW = 34.0F * scale;
        float textX = chipX + chip + 8.0F * scale;
        float textW = Math.max(10.0F * scale, cx + w - pad - ageW - textX);
        MacCanvas.textFitted(ctx, split[0], textX, cy + 8.0F * scale, textW, MacStyle.FONT_BODY * scale,
            MacStyle.alpha(MacStyle.TEXT, alpha), true);
        MacCanvas.textFitted(ctx, "Notification", textX, cy + 21.0F * scale, textW, MacStyle.FONT_CAPTION * scale,
            MacStyle.alpha(MacStyle.TEXT_TERTIARY, alpha), false);
        MacCanvas.textRight(ctx, age(entry), cx + w - pad, cy + 8.0F * scale, MacStyle.FONT_TINY * scale,
            MacStyle.alpha(MacStyle.TEXT_TERTIARY, alpha), false);

        if (over) {
            float closeX = cx + w - 11.0F * scale;
            float closeY = cy + h - 11.0F * scale;
            MacCanvas.circle(ctx, closeX, closeY, 6.5F * scale, MacStyle.alpha(0x40000000, alpha));
            float arm = 2.8F * scale;
            MacIcons.line(ctx, closeX - arm, closeY - arm, closeX + arm, closeY + arm, 1.3F * scale,
                MacStyle.alpha(MacStyle.TEXT, alpha));
            MacIcons.line(ctx, closeX - arm, closeY + arm, closeX + arm, closeY - arm, 1.3F * scale,
                MacStyle.alpha(MacStyle.TEXT, alpha));
        }
    }

    private String age(Oq.Pq entry) {
        Long at = born.get(entry);
        if (at == null) return "now";
        long seconds = Math.max(0L, (System.currentTimeMillis() - at) / 1000L);
        if (seconds < 45) return "now";
        if (seconds < 3600) return (seconds / 60) + "m ago";
        return (seconds / 3600) + "h ago";
    }

    /** Drives animations and prunes retired entries. */
    private void renew() {
        List<Oq.Pq> source;
        synchronized (Oq.entries()) {
            source = new ArrayList<>(Oq.entries());
        }
        for (Oq.Pq entry : source) {
            motions.computeIfAbsent(entry, ignored -> new MacMotion());
            born.putIfAbsent(entry, System.currentTimeMillis());
        }
        List<Oq.Pq> dead = new ArrayList<>();
        for (Map.Entry<Oq.Pq, MacMotion> pair : motions.entrySet()) {
            Oq.Pq entry = pair.getKey();
            MacMotion motion = pair.getValue();
            boolean leaving = entry.removing || entry.isExpired() || !source.contains(entry);
            motion.towards(!leaving);
            if (leaving && motion.value() <= 0.01F) dead.add(entry);
        }
        for (Oq.Pq entry : dead) {
            motions.remove(entry);
            born.remove(entry);
            synchronized (Oq.entries()) {
                Oq.entries().remove(entry);
            }
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        List<Oq.Pq> source;
        synchronized (Oq.entries()) {
            source = new ArrayList<>(Oq.entries());
        }
        float s = scale;
        float cardW = CARD_WIDTH * s;
        float cardH = CARD_HEIGHT * s;
        float gap = 6.0F * s;
        float margin = 12.0F * s;
        int shown = 0;
        for (Oq.Pq entry : source) {
            MacMotion motion = motions.get(entry);
            if (motion == null || motion.value() <= 0.01F) continue;
            if (shown >= MAX_VISIBLE) break;
            float cx = x + w - cardW - margin;
            float cy = y + shown * (cardH + gap);
            if (mouseX >= cx && mouseX <= cx + cardW && mouseY >= cy && mouseY <= cy + cardH) {
                entry.removing = true;
                MacSound.close();
                return true;
            }
            shown++;
        }
        return false;
    }

    public boolean isEmpty() {
        return motions.isEmpty();
    }
}
