package dev.clutch.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import dev.clutch.module.impl.render.InterFace;
import dev.clutch.notification.NotificationTask;
import dev.clutch.notification.Notification;
// TODO-MISSING: overlay-editor contract (obfuscated name `ro`) implemented by GuiCheckBox,
// GuiColorPicker, GuiSettingElement and GuiKeybind; only these two members were ever used
// through it (see NotificationTask).
@Environment(EnvType.CLIENT)
public interface Ro {
   boolean isActive();

   void closeFromMenuRemoval();

   void render(float width, float height, float mouseX, float mouseY, float parentAlpha);

   boolean mouseReleased(int button);

   void saveAndExit();

   boolean mouseScrolled(float mouseX, float mouseY, double verticalAmount);

   boolean mouseClicked(float mouseX, float mouseY, int button);

   boolean mouseDragged(float deltaX, float deltaY);

   /** Coordinate-aware drag used by the world-space GUI. */
   default boolean mouseDragged(float mouseX, float mouseY, float deltaX, float deltaY) {
      return this.mouseDragged(deltaX, deltaY);
   }

   void rawMouseButton(float mouseX, float mouseY, int button, boolean pressed);

   void rawMouseMoved(float mouseX, float mouseY);
}
