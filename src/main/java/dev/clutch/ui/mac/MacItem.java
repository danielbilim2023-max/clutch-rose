package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Shared contract for desktop elements. Widgets own their own screen-space
 * rectangle (already multiplied by the desktop scale), their hover/press
 * motion channels and their sound behaviour. The desktop drives them in a
 * fixed order so layered surfaces (menu popups, drawer) stay on top.
 */
@Environment(EnvType.CLIENT)
public abstract class MacItem {
    protected float x;
    protected float y;
    protected float w;
    protected float h;
    protected float scale = 1.0F;
    protected boolean visible = true;
    protected boolean active = true;
    protected boolean hovered;
    protected boolean pressed;

    protected final MacMotion hoverMotion = new MacMotion();
    protected final MacMotion pressMotion = new MacMotion();

    // --- Free positioning (full-OS feel: widgets can be moved) ---------------
    private float baseX;
    private float baseY;
    protected float shiftX;
    protected float shiftY;
    private boolean draggable;
    protected boolean dragging;
    private float grabX;
    private float grabY;
    private float lastDragX;
    private float lastDragY;
    private final MacMotion lift = new MacMotion();

    /** Stagger between widgets as they enter. */
    private static final long REVEAL_STAGGER_NANOS = 60_000_000L;
    private final MacMotion reveal = new MacMotion(0.0F);
    private long revealAt;
    private boolean revealPending;
    private boolean revealFadeOnly;

    /** Schedules this widget to enter after {@code index * stagger} milliseconds. */
    public void armReveal(int index) {
        reveal.set(0.0F);
        revealAt = System.nanoTime() + REVEAL_STAGGER_NANOS * Math.max(0, index);
        revealPending = true;
    }

    /** Full-width bars prefer a plain fade to a scale/slide. */
    protected void setRevealFadeOnly(boolean value) {
        this.revealFadeOnly = value;
    }

    public float revealValue() {
        return reveal.value();
    }

    /** Advances the entrance spring. Called once per frame before render. */
    public void tickReveal() {
        if (revealPending) {
            if (System.nanoTime() < revealAt) return;
            revealPending = false;
        }
        reveal.spring(1.0F, 118.0F, 15.5F);
    }

    /**
     * Applies the entrance transform in place (x/y/w/h) and returns an alpha
     * multiplier. Widgets call this at the top of render; layout() resets the
     * rectangle each frame so the mutation is safe.
     */
    protected float applyReveal() {
        float rv = reveal.value();
        if (rv >= 0.999F) return 1.0F;
        if (revealFadeOnly) {
            return MacStyle.clamp01(rv * 1.4F);
        }
        float k = 0.965F + 0.035F * rv;
        float cx = x + w * 0.5F;
        float cy = y + h * 0.5F;
        float dy = (1.0F - MacStyle.clamp01(rv)) * 16.0F * scale;
        w *= k;
        h *= k;
        x = cx - w * 0.5F;
        y = cy - h * 0.5F + dy;
        return MacStyle.clamp01(rv * 1.35F);
    }

    public void layout(float x, float y, float w, float h, float scale) {
        this.baseX = x;
        this.baseY = y;
        this.w = w;
        this.h = h;
        this.scale = scale;
        this.x = x + shiftX;
        this.y = y + shiftY;
    }

    /** Marks this widget as user-movable on the desktop. */
    protected void setDraggable(boolean value) {
        this.draggable = value;
    }

    /** Returns true (and starts a drag) when {@code (mouseX,mouseY)} grabs this widget. */
    public boolean beginDrag(double mouseX, double mouseY) {
        if (!draggable || !visible || !contains(mouseX, mouseY)) return false;
        dragging = true;
        grabX = (float) mouseX - x;
        grabY = (float) mouseY - y;
        lastDragX = (float) mouseX;
        lastDragY = (float) mouseY;
        return true;
    }

    /** Accumulates a drag delta into the widget's persistent offset. */
    public void dragBy(double mouseX, double mouseY) {
        if (!dragging) return;
        shiftX += (float) mouseX - lastDragX;
        shiftY += (float) mouseY - lastDragY;
        lastDragX = (float) mouseX;
        lastDragY = (float) mouseY;
    }

    public void endDrag() {
        dragging = false;
    }

    public boolean isDragging() {
        return dragging;
    }

    /** 0..1 while being lifted/dragged, used for a subtle scale-up. */
    protected float liftValue() {
        lift.towards(dragging);
        return lift.value();
    }

    /** Advances hover/press animation. Called once before render. */
    public void tick(float mouseX, float mouseY) {
        boolean over = active && visible && contains(mouseX, mouseY);
        if (over && !hovered) onHoverEnter();
        hovered = over;
        hoverMotion.towards(over);
        pressMotion.approach(pressed ? 1.0F : 0.0F, 22.0F);
    }

    public abstract void render(net.minecraft.client.gui.DrawContext ctx, float mouseX, float mouseY, float alpha);

    /** Popups / overlays drawn after every regular widget. */
    public void renderOverlay(net.minecraft.client.gui.DrawContext ctx, float mouseX, float mouseY, float alpha) {
    }

    protected void onHoverEnter() {
    }

    public boolean modal() {
        return false;
    }

    public boolean contains(double mouseX, double mouseY) {
        return visible && mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!visible || !active || !contains(mouseX, mouseY)) return false;
        pressed = true;
        pressMotion.jump(1.0F);
        return true;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        boolean was = pressed;
        pressed = false;
        return was;
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        return false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        return false;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return false;
    }

    public float hoverValue() {
        return hoverMotion.value();
    }

    public float pressValue() {
        return pressMotion.value();
    }

    public boolean hovered() {
        return hovered;
    }

    public void close() {
    }
}
