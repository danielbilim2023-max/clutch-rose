package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import java.util.List;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Vector2ic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public abstract class MenuDrawContextMixin {
    @Inject(
        method = "drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;IILnet/minecraft/client/gui/tooltip/TooltipPositioner;Lnet/minecraft/util/Identifier;Z)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void clutch$themedTooltip(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y,
        TooltipPositioner positioner, Identifier identifier, boolean focused, CallbackInfo ci) {
        if (!MenuTheme.active() || components == null || components.isEmpty()) {
            return;
        }
        DrawContext context = (DrawContext)(Object)this;
        int contentWidth = 0;
        int contentHeight = 0;
        for (int i = 0; i < components.size(); i++) {
            TooltipComponent component = components.get(i);
            contentWidth = Math.max(contentWidth, component.getWidth(textRenderer));
            contentHeight += component.getHeight(textRenderer);
            if (i > 0) {
                contentHeight += 2;
            }
        }
        Vector2ic pos = positioner.getPosition(context.getScaledWindowWidth(), context.getScaledWindowHeight(),
            x, y, contentWidth, contentHeight);
        int bx = pos.x();
        int by = pos.y();
        int boxX = bx - 3;
        int boxY = by - 3;
        int boxWidth = contentWidth + 6;
        int boxHeight = contentHeight + 6;
        MenuTheme.roundRect(context, boxX - 1, boxY - 1, boxWidth + 2, boxHeight + 2, 6, 0x55000000);
        MenuTheme.roundRect(context, boxX, boxY, boxWidth, boxHeight, 5, 0xF0121722);
        MenuTheme.roundRect(context, boxX, boxY, boxWidth, 1, 0, 0x2EFFFFFF);
        MenuTheme.roundRect(context, boxX, boxY + boxHeight - 1, boxWidth, 1, 0, 0x32000000);
        int textY = by;
        for (TooltipComponent component : components) {
            component.drawText(context, textRenderer, bx, textY);
            component.drawItems(textRenderer, x, y, bx, textY, context);
            textY += component.getHeight(textRenderer) + 2;
        }
        ci.cancel();
    }

    @ModifyVariable(
        method = "drawCenteredTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Text clutch$centeredMenuTypography(Text text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawCenteredTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private OrderedText clutch$centeredMenuOrderedTypography(OrderedText text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Text clutch$menuTypography(Text text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }

    @ModifyVariable(
        method = "drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;IIIZ)V",
        at = @At("HEAD"),
        argsOnly = true,
        require = 1
    )
    private OrderedText clutch$menuOrderedTypography(OrderedText text) {
        return MenuTheme.active() ? MenuTheme.menuFont(text) : text;
    }
}
