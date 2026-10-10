package dev.clutch.screen;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import dev.clutch.Client;
import dev.clutch.manager.ConfigManager;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.module.impl.display.interfaceimpl.StaffList;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.system.Hu;
import dev.clutch.module.setting.SliderSetting;

@Environment(EnvType.CLIENT)
public final class InterfaceEditorScreen extends Screen implements IMinecraft {
   private static final int TOOLBAR_HEIGHT = 34;
   private final Screen parent;
   private final InterFace interFace;
   private Vf dragged;
   private float dragOffsetX;
   private float dragOffsetY;

   public InterfaceEditorScreen(Screen parent, InterFace interFace) {
      super(Text.literal("Interface Editor"));
      this.parent = parent;
      this.interFace = interFace;
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float delta) {
      StaffList.clearPendingNames();
      context.fill(0, 0, this.width, TOOLBAR_HEIGHT, Up.getColor(14, 16, 23, 205));
      context.fill(0, TOOLBAR_HEIGHT - 1, this.width, TOOLBAR_HEIGHT, Up.getColor(255, 255, 255, 28));
      context.drawTextWithShadow(this.textRenderer, Text.literal("Interface editor"), 12, 8,
         Up.getColor(245, 245, 250));
      context.getMatrices().pushMatrix();
      context.getMatrices().scale(0.78F, 0.78F);
      context.drawTextWithShadow(this.textRenderer, Text.literal("Drag to move | Scroll to resize"), 15, 27,
         Up.getColor(165, 168, 178));
      context.getMatrices().popMatrix();

      int buttonWidth = 96;
      int buttonX = this.width - buttonWidth - 10;
      boolean hovered = mouseX >= buttonX && mouseX <= buttonX + buttonWidth
         && mouseY >= 6 && mouseY <= TOOLBAR_HEIGHT - 5;
      context.fill(buttonX, 6, buttonX + buttonWidth, TOOLBAR_HEIGHT - 5,
         hovered ? Up.getColor(Up.client(), 210) : Up.getColor(255, 255, 255, 20));
      context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Save & close"),
         buttonX + buttonWidth / 2, 13, Up.getColor(245, 245, 250));

      this.interFace.renderEditorElements(new EventReceivePacket(context, delta));
      List<Vf> elements = this.interFace.getEditorElements();
      for (Vf element : elements) {
         if (element.size.x <= 0.0F || element.size.y <= 0.0F) {
            continue;
         }
         float x = element.position.x;
         float y = element.position.y;
         boolean selected = element == this.dragged;
         int outline = Up.replAlpha(Up.client(), selected ? 0.95F : 0.55F);
         vr.outline(x - 1.0F, y - 1.0F, element.size.x + 2.0F, element.size.y + 2.0F,
            selected ? 1.2F : 0.7F, outline, 3.0F);
         Hu.sf_medium.draw(element.getName(), x + 2.0F, Math.max(TOOLBAR_HEIGHT + 2.0F, y - 9.0F),
            7.0F, Up.getColor(245, 245, 250, 235));
      }
      Client.get().render2D().flushAll();
      StaffList.drawPendingNames(context);
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (click.button() == 0) {
         float mouseX = (float)click.x();
         float mouseY = (float)click.y();
         float doneX = this.width - 106.0F;
         if (mouseX >= doneX && mouseX <= doneX + 96.0F && mouseY >= 6.0F && mouseY <= TOOLBAR_HEIGHT - 5.0F) {
            this.finish();
            return true;
         }

         List<Vf> elements = this.interFace.getEditorElements();
         for (int i = elements.size() - 1; i >= 0; i--) {
            Vf element = elements.get(i);
            if (element.size.x <= 0.0F || element.size.y <= 0.0F) {
               continue;
            }
            float x = element.position.x;
            float y = element.position.y;
            if (mouseX >= x && mouseX <= x + element.size.x && mouseY >= y && mouseY <= y + element.size.y) {
               this.dragged = element;
               this.dragOffsetX = x - mouseX;
               this.dragOffsetY = y - mouseY;
               return true;
            }
         }
      }
      return super.mouseClicked(click, doubled);
   }

   @Override
   public boolean mouseDragged(Click click, double deltaX, double deltaY) {
      if (this.dragged != null && click.button() == 0) {
         float maxX = Math.max(0.0F, this.width - this.dragged.size.x);
         float maxY = Math.max(TOOLBAR_HEIGHT, this.height - this.dragged.size.y);
         float x = Math.max(0.0F, Math.min(maxX, (float)click.x() + this.dragOffsetX));
         float y = Math.max(TOOLBAR_HEIGHT, Math.min(maxY, (float)click.y() + this.dragOffsetY));
         this.dragged.position.set(x, y);
         this.dragged.targetPosition.set(x, y);
         return true;
      }
      return super.mouseDragged(click, deltaX, deltaY);
   }

   @Override
   public boolean mouseReleased(Click click) {
      if (this.dragged != null) {
         this.dragged.targetPosition.set(this.dragged.position);
         this.dragged = null;
         return true;
      }
      return super.mouseReleased(click);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (verticalAmount == 0.0) {
         return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
      }
      for (Vf element : this.interFace.getEditorElements()) {
         if (mouseX < element.position.x || mouseX > element.position.x + element.size.x
            || mouseY < element.position.y || mouseY > element.position.y + element.size.y) {
            continue;
         }
         SliderSetting scale = this.interFace.getElementScaleSetting(element);
         if (scale == null) {
            continue;
         }
         float direction = verticalAmount > 0.0 ? 1.0F : -1.0F;
         float next = Math.max(scale.min, Math.min(scale.max, scale.getValue() + direction * scale.increment));
         scale.set(next);
         return true;
      }
      return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
   }

   @Override
   public boolean keyPressed(net.minecraft.client.input.KeyInput input) {
      if (input.key() == 256) {
         this.finish();
         return true;
      }
      return super.keyPressed(input);
   }

   @Override
   public void close() {
      this.finish();
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   private void finish() {
      Client.get().configManager().save(ConfigManager.AUTO_CONFIG);
      EventItemUse.setScreen(this.parent);
   }
}
