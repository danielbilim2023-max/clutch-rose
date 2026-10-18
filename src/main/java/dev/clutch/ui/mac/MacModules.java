package dev.clutch.ui.mac;

import dev.clutch.Client;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.ui.icon.GuiIcons;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;

/**
 * Module browser: a search field, category chips and a responsive grid of
 * frosted cards. Each card carries its category glyph, the module name, a quiet
 * description and a macOS pill toggle; hovering lifts the card.
 */
public final class MacModules extends MacScreen {
    private static final int COLUMNS = 3;
    private static final Category[] FILTERS = {
        null, Category.COMBAT, Category.MOVEMENT, Category.PLAYER, Category.RENDER, Category.OTHER
    };

    private final List<Module> filtered = new ArrayList<>();
    private final List<MacMotion> toggleMotions = new ArrayList<>();
    private final List<MacMotion> cardHover = new ArrayList<>();
    private final List<float[]> cardHits = new ArrayList<>();
    private final List<Module> cardModules = new ArrayList<>();
    private final List<float[]> chipHits = new ArrayList<>();
    private String query = "";
    private boolean focused;
    private int category = -1;
    private float scroll;
    private float maxScroll;
    private float lastMouseY;
    private float searchX;
    private float searchY;
    private float searchW;
    private float searchH;
    private final MacMotion searchHover = new MacMotion();
    private final MacMotion focusMotion = new MacMotion();

    public boolean isOverSearch(double mouseX, double mouseY) {
        return mouseX >= searchX && mouseX <= searchX + searchW
            && mouseY >= searchY && mouseY <= searchY + searchH;
    }

    private static int categoryTint(Category category) {
        if (category == null) return MacStyle.GRAY;
        return switch (category) {
            case COMBAT -> MacStyle.ERROR;
            case MOVEMENT -> MacStyle.TEAL;
            case PLAYER -> MacStyle.ACCENT;
            case RENDER -> MacStyle.PURPLE;
            default -> MacStyle.ORANGE;
        };
    }

    private static GuiIcons.Icon categoryIcon(Category category) {
        return category == null ? GuiIcons.Icon.MISC : GuiIcons.category(category);
    }

    private void refilter() {
        List<Module> matches = new ArrayList<>();
        String needle = query.trim().toLowerCase(Locale.ROOT);
        Category wanted = category < 0 ? null : FILTERS[category];
        for (Module module : Client.get().moduleManager().values()) {
            if (module.isHidden()) continue;
            if (wanted != null && module.getCategory() != wanted) continue;
            String name = module.getName() == null ? "" : module.getName();
            String desc = module.getDesc() == null ? "" : module.getDesc();
            if (!needle.isEmpty()
                && !name.toLowerCase(Locale.ROOT).contains(needle)
                && !desc.toLowerCase(Locale.ROOT).contains(needle)) {
                continue;
            }
            matches.add(module);
        }
        matches.sort((left, right) -> String.valueOf(left.getName())
            .compareToIgnoreCase(String.valueOf(right.getName())));
        filtered.clear();
        filtered.addAll(matches);
        toggleMotions.clear();
        cardHover.clear();
        for (int i = 0; i < filtered.size(); i++) {
            toggleMotions.add(new MacMotion());
            cardHover.add(new MacMotion());
        }
        scroll = 0.0F;
    }

    @Override
    public void openScreen() {
        super.openScreen();
        refilter();
        scroll = 0.0F;
    }

    public void charTyped(String value) {
        if (!focused || value == null || value.isEmpty() || query.length() >= 40) return;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c >= 32 && c != 127) query += c;
        }
        MacSound.type();
        refilter();
    }

    @Override
    public boolean keyPressed(int keyCode) {
        if (active && keyCode == 259 && focused && !query.isEmpty()) {
            query = query.substring(0, query.length() - 1);
            MacSound.type();
            refilter();
            return true;
        }
        if (active && keyCode == 257) {
            focused = false;
            return true;
        }
        return super.keyPressed(keyCode);
    }

    public void render(DrawContext ctx, float mouseX, float mouseY, float alpha) {
        lastMouseY = mouseY;
        float winW = Math.min(w - 48.0F * scale, 860.0F * scale);
        float winH = Math.min(h - 48.0F * scale, 540.0F * scale);
        float a = frame(ctx, mouseX, mouseY, alpha, winW, winH, "Modules");
        if (a <= 0.004F) return;

        float cx = winX + 22.0F * scale;
        float cw = winW - 44.0F * scale;

        // Search field.
        float sh = 34.0F * scale;
        float sy = winY + 48.0F * scale;
        this.searchX = cx;
        this.searchY = sy;
        this.searchW = cw;
        this.searchH = sh;
        boolean searchHot = inside(mouseX, mouseY, cx, sy, cw, sh);
        searchHover.towards(searchHot);
        focusMotion.towards(focused);
        MacCanvas.glass(ctx, cx, sy, cw, sh, sh * 0.5F, MacStyle.GLASS_CARD,
            a * (0.86F + 0.14F * searchHover.value()), false);
        if (focusMotion.value() > 0.02F) {
            MacCanvas.stroke(ctx, cx + 0.5F, sy + 0.5F, cw - 1.0F, sh - 1.0F, sh * 0.5F, 2.0F,
                MacStyle.alpha(0x990A84FF, a * focusMotion.value()));
        }
        MacIcons.search(ctx, cx + 19.0F * scale, sy + sh * 0.5F, 15.0F * scale,
            MacStyle.alpha(MacStyle.TEXT_50, a));
        String shown = query.isEmpty() ? "Search modules\u2026" : query;
        MacCanvas.textFitted(ctx, shown, cx + 36.0F * scale, sy + sh * 0.5F - MacStyle.FONT_BODY * 0.60F * scale,
            cw - 120.0F * scale, MacStyle.FONT_BODY * scale,
            MacStyle.alpha(query.isEmpty() ? MacStyle.TEXT_40 : MacStyle.TEXT, a), false);
        if (focused && (System.currentTimeMillis() / 500L) % 2 == 0) {
            float caretX = cx + 36.0F * scale + MacCanvas.textWidth(query, MacStyle.FONT_BODY * scale, false) + 1.0F;
            MacCanvas.fill(ctx, caretX, sy + 9.0F * scale, 1.5F, sh - 18.0F * scale,
                MacStyle.alpha(MacStyle.TEXT, a));
        }
        MacCanvas.textRight(ctx, filtered.size() + " of " + countModules(), cx + cw - 16.0F * scale,
            sy + sh * 0.5F - MacStyle.FONT_CAPTION * 0.60F * scale, MacStyle.FONT_CAPTION * scale,
            MacStyle.alpha(MacStyle.TEXT_40, a), false);

        // Category chips.
        float chipY = sy + sh + 12.0F * scale;
        float chipH = 24.0F * scale;
        float chipX = cx;
        chipHits.clear();
        for (int i = 0; i < FILTERS.length; i++) {
            Category c = FILTERS[i];
            String label = c == null ? "All" : pretty(c);
            float labelW = MacCanvas.textWidth(label, MacStyle.FONT_CAPTION * scale, false);
            float chipW = labelW + 22.0F * scale;
            boolean selectedChip = i == category;
            boolean hot = inside(mouseX, mouseY, chipX, chipY, chipW, chipH);
            if (selectedChip) {
                MacCanvas.roundRect(ctx, chipX, chipY, chipW, chipH, chipH * 0.5F,
                    MacStyle.alpha(c == null ? MacStyle.ACCENT_FILL : MacStyle.alpha(categoryTint(c), 0.85F), a));
            } else if (hot) {
                MacCanvas.wash(ctx, chipX, chipY, chipW, chipH, chipH * 0.5F,
                    MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, a));
            }
            MacCanvas.textCentered(ctx, label, chipX + chipW * 0.5F, chipY + chipH * 0.5F - MacStyle.FONT_CAPTION * 0.60F * scale,
                MacStyle.FONT_CAPTION * scale, MacStyle.alpha(selectedChip ? MacStyle.TEXT : MacStyle.TEXT_70, a), false);
            chipHits.add(new float[]{chipX, chipY, chipW, chipH, i});
            chipX += chipW + 8.0F * scale;
        }

        // Grid.
        float gridTop = chipY + chipH + 14.0F * scale;
        float viewH = winY + winH - 20.0F * scale - gridTop;
        float gap = 12.0F * scale;
        float cardW = (cw - gap * (COLUMNS - 1)) / COLUMNS;
        float cardH = 82.0F * scale;
        int rowCount = (filtered.size() + COLUMNS - 1) / COLUMNS;
        float contentH = Math.max(0.0F, rowCount * (cardH + gap) - gap);
        maxScroll = Math.max(0.0F, contentH - viewH);
        scroll = MacStyle.clamp(scroll, 0.0F, maxScroll);

        cardHits.clear();
        cardModules.clear();
        for (int i = 0; i < filtered.size(); i++) {
            int col = i % COLUMNS;
            int row = i / COLUMNS;
            float baseX = cx + col * (cardW + gap);
            float baseY = gridTop + row * (cardH + gap) - scroll;
            if (baseY + cardH < gridTop || baseY > gridTop + viewH) continue;
            Module module = filtered.get(i);
            boolean hot = inside(mouseX, mouseY, baseX, baseY, cardW, cardH);
            cardHover.get(i).towards(hot);
            float lift = cardHover.get(i).value() * 2.5F * scale;
            float cardX = baseX;
            float cardY = baseY - lift;
            MacCanvas.glass(ctx, cardX, cardY, cardW, cardH, MacStyle.RADIUS_CARD * scale, MacStyle.GLASS_CARD,
                a * (hot ? 1.0F : 0.9F), false);
            if (module.isEnabled()) {
                MacCanvas.stroke(ctx, cardX + 0.5F, cardY + 0.5F, cardW - 1.0F, cardH - 1.0F,
                    MacStyle.RADIUS_CARD * scale, 1.0F, MacStyle.alpha(categoryTint(module.getCategory()), a * 0.55F));
            }
            if (hot) {
                MacCanvas.wash(ctx, cardX, cardY, cardW, cardH, MacStyle.RADIUS_CARD * scale,
                    MacStyle.alpha(MacStyle.FILL_SUBTLE_HOVER, a));
            }
            float tile = 28.0F * scale;
            MacCanvas.roundRect(ctx, cardX + 13.0F * scale, cardY + 13.0F * scale, tile, tile, 8.0F * scale,
                MacStyle.alpha(categoryTint(module.getCategory()), a * 0.9F));
            MacIcons.atlasCentered(ctx, categoryIcon(module.getCategory()), cardX + 13.0F * scale + tile * 0.5F,
                cardY + 13.0F * scale + tile * 0.5F, 16.0F * scale, MacStyle.alpha(0xFFFFFFFF, a));

            float textX = cardX + 13.0F * scale + tile + 10.0F * scale;
            float textW = cardX + cardW - 56.0F * scale - textX;
            MacCanvas.textFitted(ctx, String.valueOf(module.getName()), textX, cardY + 14.0F * scale, textW,
                MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT, a), true);
            MacCanvas.textFitted(ctx, module.getDesc() == null ? "No description" : module.getDesc(), textX,
                cardY + 32.0F * scale, cardX + cardW - 26.0F * scale - textX, MacStyle.FONT_CAPTION * scale,
                MacStyle.alpha(MacStyle.TEXT_50, a), false);
            MacCanvas.textFitted(ctx, pretty(module.getCategory()), textX, cardY + cardH - 20.0F * scale,
                textW, MacStyle.FONT_TINY * scale, MacStyle.alpha(MacStyle.TEXT_30, a), false);
            toggle(ctx, cardX + cardW - 52.0F * scale, cardY + 14.0F * scale, module.isEnabled(), a,
                toggleMotions.get(i));
            cardHits.add(new float[]{cardX, cardY, cardW, cardH});
            cardModules.add(module);
        }

        if (filtered.isEmpty()) {
            MacCanvas.textCentered(ctx, "No modules match", winX + winW * 0.5F, gridTop + viewH * 0.4F,
                MacStyle.FONT_BODY * scale, MacStyle.alpha(MacStyle.TEXT_50, a), false);
        }

        boolean nearScroll = mouseX >= cx + cw - 12.0F * scale && mouseX <= cx + cw + 6.0F * scale;
        if (maxScroll > 0.5F && (nearScroll || scroll > 0.5F)) {
            float thumbH = Math.max(28.0F * scale, viewH * (viewH / Math.max(1.0F, contentH)));
            float thumbY = gridTop + (viewH - thumbH) * (scroll / Math.max(1.0F, maxScroll));
            MacCanvas.roundRect(ctx, cx + cw + 4.0F * scale, gridTop, 4.0F * scale, viewH, 2.0F * scale,
                MacStyle.alpha(0x1AFFFFFF, a));
            MacCanvas.roundRect(ctx, cx + cw + 4.0F * scale, thumbY, 4.0F * scale, thumbH, 2.0F * scale,
                MacStyle.alpha(0x59FFFFFF, a));
        }
    }

    private static int countModules() {
        int count = 0;
        for (Module module : Client.get().moduleManager().values()) if (!module.isHidden()) count++;
        return count;
    }

    private static String pretty(Category category) {
        if (category == null) return "All";
        String name = category.name();
        return name.charAt(0) + name.substring(1).toLowerCase(Locale.ROOT);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        if (maxScroll <= 0.5F) return false;
        scroll = MacStyle.clamp(scroll - (float) vertical * 46.0F * scale, 0.0F, maxScroll);
        MacSound.scroll();
        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!active) return false;
        super.mouseClicked(mouseX, mouseY, button);

        float cw = winWidth - 44.0F * scale;
        float cx = winX + 22.0F * scale;
        if (inside(mouseX, mouseY, cx, searchY, cw, searchH)) {
            focused = true;
            MacSound.click();
            return true;
        }
        focused = false;
        for (float[] hit : chipHits) {
            if (inside(mouseX, mouseY, hit[0], hit[1], hit[2], hit[3])) {
                int index = (int) hit[4];
                category = index == category ? -1 : index;
                MacSound.click();
                refilter();
                return true;
            }
        }
        for (int i = 0; i < cardHits.size(); i++) {
            float[] hit = cardHits.get(i);
            if (inside(mouseX, mouseY, hit[0], hit[1], hit[2], hit[3])) {
                Module module = cardModules.get(i);
                boolean next = !module.isEnabled();
                module.setEnabled(next, false);
                MacSound.toggle(next);
                return true;
            }
        }
        return true;
    }

    private static boolean inside(double mx, double my, float x, float y, float w, float h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }
}
