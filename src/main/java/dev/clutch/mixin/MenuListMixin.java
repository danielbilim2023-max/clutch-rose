package dev.clutch.mixin;

import dev.clutch.ui.menu.MenuTheme;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.EntryListWidget;
import net.minecraft.client.gui.widget.Widget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntryListWidget.class)
public abstract class MenuListMixin {
    @Inject(method = "drawMenuListBackground", at = @At("HEAD"), cancellable = true)
    private void clutch$listSurface(DrawContext context, CallbackInfo ci) {
        if (!MenuTheme.active()) return;
        EntryListWidget<?> list = (EntryListWidget<?>)(Object)this;
        MenuTheme.roundRect(context, list.getX() + 4, list.getY(), list.getWidth() - 8, list.getHeight(), 8, 0x30212A39);
        ci.cancel();
    }

    @Inject(method = "drawHeaderAndFooterSeparators", at = @At("HEAD"), cancellable = true)
    private void clutch$listSeparators(DrawContext context, CallbackInfo ci) {
        if (!MenuTheme.active()) return;
        EntryListWidget<?> list = (EntryListWidget<?>)(Object)this;
        int inset = Math.min(30, list.getWidth() / 10);
        context.fill(list.getX() + inset, list.getY() - 1, list.getRight() - inset, list.getY(), 0x28DDE7F8);
        context.fill(list.getX() + inset, list.getBottom(), list.getRight() - inset, list.getBottom() + 1, 0x20DDE7F8);
        ci.cancel();
    }

    @Inject(method = "drawSelectionHighlight", at = @At("HEAD"), cancellable = true)
    private void clutch$listSelection(DrawContext context, @Coerce Object entryObject, int color, CallbackInfo ci) {
        if (!MenuTheme.active()) return;
        Widget entry = (Widget)entryObject;
        MenuTheme.roundRect(context, entry.getX(), entry.getY(), entry.getWidth(), entry.getHeight(), 6, 0x708A9DBB);
        MenuTheme.roundRect(context, entry.getX() + 1, entry.getY() + 1, entry.getWidth() - 2, entry.getHeight() - 2, 5, 0xAF35445E);
        ci.cancel();
    }
}
