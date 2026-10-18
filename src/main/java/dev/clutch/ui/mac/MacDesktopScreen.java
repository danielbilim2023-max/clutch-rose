package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

/**
 * The actual screen that hosts the macOS desktop. Implemented as a real
 * {@link Screen} (rather than additions to {@code TitleScreen}) so every input
 * path is a normal override compiled against the live 1.21.11 API — notably the
 * new {@link Click}/{@link KeyInput} input records. The vanilla title screen is
 * used only to harvest its play/options/quit callbacks, then replaced by this.
 */
@Environment(EnvType.CLIENT)
public final class MacDesktopScreen extends Screen implements MacRenderable {
    private final MacDesktop.Content content;

    public MacDesktopScreen(MacDesktop.Content content) {
        super(Text.literal("clutch"));
        this.content = content;
    }

    @Override
    protected void init() {
        MacWindow.setFrameless(true);
        MacWindow.setCursorHidden(true);
        MacCursor.reset();
        MacDesktop.get().initialize(this.content, this);
    }

    @Override
    public void removed() {
        MacDesktop.get().onScreenRemoved();
    }

    @Override
    public boolean charTyped(net.minecraft.client.input.CharInput input) {
        if (input != null && input.isValidChar()) {
            MacDesktop.get().charTyped(input.asString());
        }
        return true;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // The desktop paints its own wallpaper/glass; suppress the vanilla panorama.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // The desktop is drawn from GameRenderMixin#afterGuiRender (the same
        // proven immediate-render path the ClickGUI overlay uses) so the glass
        // pass can sample the live framebuffer. Nothing to do during collection.
    }

    /** Called from the overlay pass with desktop-space coordinates. */
    public void renderFrame(DrawContext context, float mouseX, float mouseY, float delta, int width, int height) {
        MacDesktop.get().render(context, (int) mouseX, (int) mouseY, delta, width, height);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float k = MacDesktop.spaceScale();
        MacDesktop.get().mouseClicked(click.x() * k, click.y() * k, click.button());
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        float k = MacDesktop.spaceScale();
        MacDesktop.get().mouseReleased(click.x() * k, click.y() * k, click.button());
        return true;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        float k = MacDesktop.spaceScale();
        return MacDesktop.get().mouseDragged(click.x() * k, click.y() * k, click.button(), offsetX * k, offsetY * k);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        float k = MacDesktop.spaceScale();
        return MacDesktop.get().mouseScrolled(mouseX * k, mouseY * k, horizontal, vertical);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        return MacDesktop.get().keyPressed(input.key(), input.scancode(), input.modifiers());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
