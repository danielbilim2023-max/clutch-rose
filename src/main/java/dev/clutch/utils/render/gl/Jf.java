package dev.clutch.utils.render.gl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.screen.GuiColorPicker;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Jf {
   default void previewStop() {
   }

   Lf previewSettings();

   default void previewTick(Kf ctx) {
   }

   default void previewStart(Kf ctx) {
   }

   default boolean previewControlsDummy() {
      int v1 = -286009795;

      return false;
   }

   default boolean previewNeedsDummy() {

      return false;
   }

   default boolean isPreviewActive() {
      if (this instanceof Module) {

         Module v1 = (Module)this;
         if (GuiColorPicker.getInstance().isEditing(v1)) {
            return true;
         }
      }

      return false;
   }

   void previewSpawn(Kf v1);
}
