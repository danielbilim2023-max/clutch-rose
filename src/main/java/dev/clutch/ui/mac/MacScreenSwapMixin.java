package dev.clutch.ui.mac;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Glass-shells every Minecraft screen. Injects at the tail of
 * {@code MinecraftClient.setScreen} (after vanilla has initialised the screen,
 * so its widgets are laid out and can be re-hosted), then swaps in the routed
 * {@code MacGlassScreen}. The replacement call re-enters this hook, so a guard
 * in {@link MacScreens} prevents recursion.
 */
@Environment(EnvType.CLIENT)
@Mixin(MinecraftClient.class)
public abstract class MacScreenSwapMixin {
    @Inject(method = "method_1507", at = @At("TAIL"))
    private void clutch$glassShell(Screen screen, CallbackInfo ci) {
        MacScreens.afterScreenSet((MinecraftClient) (Object) this, screen);
    }
}
