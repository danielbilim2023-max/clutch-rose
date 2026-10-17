package dev.clutch.screen;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import dev.clutch.Client;
import dev.clutch.manager.ConfigManager;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.module.impl.display.interfaceimpl.StaffList;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.misc.Up;
import dev.clutch.utils.misc.Vf;
import dev.clutch.utils.render.vr;
import dev.clutch.utils.render.vs;
import dev.clutch.ui.menu.MenuTheme;
import dev.clutch.utils.system.Hu;
import dev.clutch.module.setting.SliderSetting;

@Environment(EnvType.CLIENT)
public final class InterfaceEditorScreen extends Screen implements IMinecraft {
   private static final int TOOLBAR_HEIGHT = 34;
   private static final float GRID = 8.0F;
   private static final float SNAP_DISTANCE = 6.0F;

   private final Screen parent;
   private final InterFace interFace;
   private Vf dragged;
   private Vf selected;
   private float dragOffsetX;
   private float dragOffsetY;
   private final List<Float> guideXs = new ArrayList<>();
   private final List<Float> guideYs = new ArrayList<>();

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
      context.drawTextWithShadow(this.textRenderer, MenuTheme.text("Interface editor"), 12, 8,
         Up.getColor(245, 245, 250));
      context.getMatrices().pushMatrix();
      context.getMatrices().scale(0.78F, 0.78F);
      context.drawTextWithShadow(this.textRenderer, MenuTheme.text("Drag to move | Arrows to nudge | Scroll to resize"), 15, 27,
         Up.getColor(165, 168, 178));
      context.getMatrices().popMatrix();

      int buttonWidth = 96;
      int buttonX = this.width - buttonWidth - 10;
      boolean hovered = mouseX >= buttonX && mouseX <= buttonX + buttonWidth
         && mouseY >= 6 && mouseY <= TOOLBAR_HEIGHT - 5;
      context.fill(buttonX, 6, buttonX + buttonWidth, TOOLBAR_HEIGHT - 5,
         hovered ? Up.getColor(Up.client(), 210) : Up.getColor(255, 255, 255, 20));
      context.drawCenteredTextWithShadow(this.textRenderer, MenuTheme.text("Save & close"),
         buttonX + buttonWidth / 2, 13, Up.getColor(245, 245, 250));

      this.interFace.renderEditorElements(new EventReceivePacket(context, delta));
      List<Vf> elements = this.interFace.getEditorElements();
      for (Vf element : elements) {
         if (element.size.x <= 0.0F || element.size.y <= 0.0F) {
            continue;
         }
         float x = element.position.x;
         float y = element.position.y;
         boolean active = element == this.selected || element == this.dragged;
         int outline = Up.replAlpha(Up.client(), active ? 0.95F : 0.55F);
         vr.outline(x - 1.0F, y - 1.0F, element.size.x + 2.0F, element.size.y + 2.0F,
            active ? 1.2F : 0.7F, outline, 3.0F);
         Hu.sf_medium.draw(element.getName(), x + 2.0F, Math.max(TOOLBAR_HEIGHT + 2.0F, y - 9.0F),
            7.0F, Up.getColor(245, 245, 250, 235));
      }
      this.drawGuides();
      Client.get().render2D().flushAll();
      StaffList.drawPendingNames(context);
   }

   private void drawGuides() {
      int color = Up.replAlpha(Up.client(), 0.85F);
      for (float gx : this.guideXs) {
         vs.ys.rect(gx - 0.5F, TOOLBAR_HEIGHT, 1.0F, this.height - TOOLBAR_HEIGHT, color, 0.0F);
      }
      for (float gy : this.guideYs) {
         vs.ys.rect(0.0F, gy - 0.5F, this.width, 1.0F, color, 0.0F);
      }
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
               this.selected = element;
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
         float w = this.dragged.size.x;
         float h = this.dragged.size.y;
         float rawX = (float)click.x() + this.dragOffsetX;
         float rawY = (float)click.y() + this.dragOffsetY;
         if (this.dragged.lockX) {
            rawX = this.dragged.position.x;
         }
         this.guideXs.clear();
         this.guideYs.clear();
         float[] snapped = this.snap(rawX, rawY, w, h, this.dragged);
         this.dragged.position.set(snapped[0], snapped[1]);
         this.dragged.targetPosition.set(snapped[0], snapped[1]);
         return true;
      }
      return super.mouseDragged(click, deltaX, deltaY);
   }

   /**
    * Snaps a dragged element to the grid, the screen edges/centre and the edges/centres of the
    * other HUD elements, recording the matched alignment lines for the guides.
    */
   private float[] snap(float x, float y, float w, float h, Vf self) {
      float maxX = Math.max(0.0F, this.width - w);
      float maxY = Math.max(TOOLBAR_HEIGHT, this.height - h);

      if (!self.lockX) {
         List<float[]> candidates = new ArrayList<>();
         addSnap(candidates, 0.0F, this.width, this.width * 0.5F, w);
         for (Vf other : this.interFace.getEditorElements()) {
            if (other == self || other.size.x <= 0.0F || other.size.y <= 0.0F) continue;
            addSnap(candidates, other.position.x, other.position.x + other.size.x,
               other.position.x + other.size.x * 0.5F, w);
         }
         float[] result = pickSnap(candidates, x);
         x = result[0];
         if (result[1] >= 0.0F) this.guideXs.add(result[1]);
      }

      List<float[]> yCandidates = new ArrayList<>();
      addSnap(yCandidates, TOOLBAR_HEIGHT, this.height, (TOOLBAR_HEIGHT + this.height) * 0.5F, h);
      for (Vf other : this.interFace.getEditorElements()) {
         if (other == self || other.size.x <= 0.0F || other.size.y <= 0.0F) continue;
         addSnap(yCandidates, other.position.y, other.position.y + other.size.y,
            other.position.y + other.size.y * 0.5F, h);
      }
      float[] yResult = pickSnap(yCandidates, y);
      y = yResult[0];
      if (yResult[1] >= 0.0F) this.guideYs.add(yResult[1]);

      x = Math.max(0.0F, Math.min(maxX, x));
      y = Math.max(TOOLBAR_HEIGHT, Math.min(maxY, y));
      return new float[]{x, y};
   }

   /** Adds left/right/centre snap targets; {@code extent} is the moving element's width or height. */
   private static void addSnap(List<float[]> out, float left, float right, float center, float extent) {
      out.add(new float[]{left, left});
      out.add(new float[]{right - extent, right});
      out.add(new float[]{center - extent * 0.5F, center});
   }

   /** Returns {position, guideLine} — guide line is -1 when nothing snapped. */
   private static float[] pickSnap(List<float[]> candidates, float value) {
      float best = value;
      float bestDistance = SNAP_DISTANCE;
      float line = -1.0F;
      for (float[] candidate : candidates) {
         float distance = Math.abs(candidate[0] - value);
         if (distance < bestDistance) {
            bestDistance = distance;
            best = candidate[0];
            line = candidate[1];
         }
      }
      if (line < 0.0F) {
         best = Math.round(value / GRID) * GRID;
      }
      return new float[]{best, line};
   }

   @Override
   public boolean mouseReleased(Click click) {
      if (this.dragged != null) {
         this.dragged.targetPosition.set(this.dragged.position);
         this.dragged = null;
         this.guideXs.clear();
         this.guideYs.clear();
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
   public boolean keyPressed(KeyInput input) {
      if (input.key() == GLFW.GLFW_KEY_ESCAPE) {
         this.finish();
         return true;
      }
      Vf target = this.dragged != null ? this.dragged : this.selected;
      if (target != null) {
         float step = (input.modifiers() & GLFW.GLFW_MOD_SHIFT) != 0 ? 10.0F : 1.0F;
         float dx = 0.0F;
         float dy = 0.0F;
         switch (input.key()) {
            case GLFW.GLFW_KEY_LEFT -> dx = -step;
            case GLFW.GLFW_KEY_RIGHT -> dx = step;
            case GLFW.GLFW_KEY_UP -> dy = -step;
            case GLFW.GLFW_KEY_DOWN -> dy = step;
            default -> {
               return super.keyPressed(input);
            }
         }
         if (target.lockX) {
            dx = 0.0F;
         }
         float maxX = Math.max(0.0F, this.width - target.size.x);
         float maxY = Math.max(TOOLBAR_HEIGHT, this.height - target.size.y);
         float nx = Math.max(0.0F, Math.min(maxX, target.position.x + dx));
         float ny = Math.max(TOOLBAR_HEIGHT, Math.min(maxY, target.position.y + dy));
         target.position.set(nx, ny);
         target.targetPosition.set(nx, ny);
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
