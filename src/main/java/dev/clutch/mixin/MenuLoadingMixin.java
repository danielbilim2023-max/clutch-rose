package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Keep real chunk progress, completion and narration; replace its visual skin only. */
@Mixin(LevelLoadingScreen.class)
public abstract class MenuLoadingMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void clutch$terrainBackground(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        Screen screen = (Screen)(Object)this;
        MenuTheme.background(context, screen, false);
        MenuTheme.spinner(context, screen.width / 2, screen.height - 42, 9);
        ci.cancel();
    }

    @Inject(method = "drawLoadingBar", at = @At("HEAD"), cancellable = true)
    private void clutch$terrainProgress(DrawContext context, int x, int y, int width, int height, float progress, CallbackInfo ci) {
        MenuTheme.progressBar(context, x, y, width, height, progress);
        ci.cancel();
    }
}
