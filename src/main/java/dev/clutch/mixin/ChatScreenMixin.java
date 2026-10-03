package dev.clutch.mixin;

import java.util.Collections;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import dev.clutch.Client;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({ChatScreen.class})
public class ChatScreenMixin {
   @Shadow
   protected TextFieldWidget chatField;
   @Unique
   private List<String> clutch$suggestions = Collections.emptyList();
   @Unique
   private int clutch$selected = 0;
   @Unique
   private int clutch$boxX;
   @Unique
   private int clutch$boxY;
   @Unique
   private int clutch$boxW;
   @Unique
   private int clutch$boxCount;
   @Unique
   private static final int CLUTCH_LINE_H = 12;

   @Inject(
      method = {"method_44056"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void interceptMessage(String message, boolean addToHistory, CallbackInfo AutoTool) {
      if (!message.isEmpty()) {
         char prefix = Client.get().commandManager().getPrefix();
         if (message.charAt(0) == prefix) {
            AutoTool.cancel();
            Client.get().commandManager().handleMessage(message);
         }
      }
   }

   @Inject(
      method = {"method_25394"},
      at = {@At("TAIL")}
   )
   private void clutch$renderSuggestions(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo AutoTool) {
      this.clutch$boxCount = 0;
      String text = this.chatField.getText();
      char prefix = Client.get().commandManager().getPrefix();
      if (!text.isEmpty() && text.charAt(0) == prefix) {
         this.clutch$suggestions = Client.get().commandManager().getSuggestions(text);
         if (!this.clutch$suggestions.isEmpty()) {
            if (this.clutch$selected >= this.clutch$suggestions.size()) {
               this.clutch$selected = 0;
            }

            TextRenderer tr = MinecraftClient.getInstance().textRenderer;
            int count = Math.min(this.clutch$suggestions.size(), 10);
            int width = 0;

            for (int i = 0; i < count; i++) {
               width = Math.max(width, tr.getWidth(this.clutch$suggestions.get(i)));
            }

            width += 6;
            int boxH = count * 12;
            int x = this.chatField.getX() - 2;
            int y = this.chatField.getY() - boxH - 1;
            this.clutch$boxX = x;
            this.clutch$boxY = y;
            this.clutch$boxW = width;
            this.clutch$boxCount = count;
            context.fill(x, y, x + width, y + boxH, -436207616);
            context.fill(x, y, x + width, y + 1, 1090519039);

            for (int i = 0; i < count; i++) {
               int ly = y + i * 12;
               boolean sel = i == this.clutch$selected;
               if (sel) {
                  context.fill(x, ly, x + width, ly + 12, 1442840575);
               }

               context.drawText(tr, this.clutch$suggestions.get(i), x + 3, ly + 2, sel ? -171 : -4473925, false);
            }
         }
      } else {
         this.clutch$suggestions = Collections.emptyList();
      }
   }

   @Inject(
      method = {"method_25404"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void clutch$keyPressed(KeyInput input, CallbackInfoReturnable<Boolean> cir) {
      if (!this.clutch$suggestions.isEmpty()) {
         int n = this.clutch$suggestions.size();
         switch (input.getKeycode()) {
            case 258:
               this.clutch$apply(this.clutch$suggestions.get(Math.min(this.clutch$selected, n - 1)));
               cir.setReturnValue(true);
               break;
            case 264:
               this.clutch$selected = (this.clutch$selected + 1) % n;
               cir.setReturnValue(true);
               break;
            case 265:
               this.clutch$selected = (this.clutch$selected - 1 + n) % n;
               cir.setReturnValue(true);
         }
      }
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void clutch$mouseClicked(Click click, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
      int button = click.button();
      double mouseX = click.x();
      double mouseY = click.y();
      if (!this.clutch$suggestions.isEmpty() && this.clutch$boxCount != 0 && button == 0) {
         if (mouseX >= (double)this.clutch$boxX
            && mouseX <= (double)(this.clutch$boxX + this.clutch$boxW)
            && mouseY >= (double)this.clutch$boxY
            && mouseY <= (double)(this.clutch$boxY + this.clutch$boxCount * 12)) {
            int idx = (int)((mouseY - (double)this.clutch$boxY) / 12.0);
            if (idx >= 0 && idx < this.clutch$boxCount && idx < this.clutch$suggestions.size()) {
               this.clutch$apply(this.clutch$suggestions.get(idx));
               cir.setReturnValue(true);
            }
         }
      }
   }

   @Unique
   private void clutch$apply(String suggestion) {
      this.chatField.setText(suggestion);
      this.chatField.setCursorToEnd(false);
      this.clutch$selected = 0;
   }
}
