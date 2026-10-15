package dev.clutch.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.clutch.ui.icon.GuiIcons;
import dev.clutch.ui.icon.GuiIcons.Icon;
import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The native multi-line checkbox label and toggle callback remain intact. */
@Mixin(CheckboxWidget.class)
public abstract class MenuCheckboxMixin {
    @Redirect(method = "drawIcon", at = @At(value = "INVOKE", target =
        "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIII)V"))
    private void clutch$checkbox(DrawContext context, RenderPipeline pipeline, Identifier texture, int x, int y, int width, int height, int color) {
        if (!MenuTheme.active()) {
            context.drawGuiTexture(pipeline, texture, x, y, width, height, color);
            return;
        }
        CheckboxWidget widget = (CheckboxWidget)(Object)this;
        int edge = widget.isSelected() ? 0xB8DDE9FD : 0x70B0C1DC;
        MenuTheme.roundRect(context, x + 1, y + 1, width - 2, height - 2, 5, MenuTheme.alpha(edge, widget.getAlpha()));
        MenuTheme.roundRect(context, x + 2, y + 2, width - 4, height - 4, 4,
            MenuTheme.alpha(widget.isChecked() ? 0xE56B84AC : 0xCF172131, widget.getAlpha()));
        if (widget.isChecked()) GuiIcons.drawStill(context, Icon.CHECK, x + 4, y + 4, width - 8,
            MenuTheme.alpha(MenuTheme.TEXT, widget.getAlpha()));
    }
}
