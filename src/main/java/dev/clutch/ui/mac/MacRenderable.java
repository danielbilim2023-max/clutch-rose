package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;

/**
 * Implemented by every screen that draws through the desktop's immediate 2D
 * engine instead of the vanilla {@code DrawContext} collection pass. The
 * overlay hook in {@code GameRenderMixin} finds this interface on the current
 * screen and renders it with the live framebuffer available, which is what
 * makes real glass possible anywhere in the game.
 */
@Environment(EnvType.CLIENT)
public interface MacRenderable {
    /**
     * @param mouseX desktop-space pointer X (framebuffer pixels / 2)
     * @param mouseY desktop-space pointer Y
     * @param width  desktop-space viewport width
     * @param height desktop-space viewport height
     */
    void renderFrame(DrawContext context, float mouseX, float mouseY, float delta, int width, int height);
}
