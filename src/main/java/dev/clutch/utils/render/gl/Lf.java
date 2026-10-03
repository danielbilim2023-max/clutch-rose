package dev.clutch.utils.render.gl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.utils.misc.Uf;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.screen.GuiColorPicker;
import dev.clutch.utils.IMinecraft;

import dev.clutch.module.setting.Setting;
@Environment(EnvType.CLIENT)
public final class Lf {
   public final Uf title;
   public final SliderSetting interval;
   public final SliderSetting distance;
   public final SliderSetting height;

   private static boolean m227(Module parent) {
      boolean result = GuiColorPicker.getInstance().isEditing(parent);

      return result;
   }

   public static Lf of(Module parent, float distance, float height, float interval) {
      Lf result = new Lf(parent, distance, height, interval);
      return result;
   }

   public static Lf withoutInterval(Module parent, float distance, float height) {
      Lf result = new Lf(parent, distance, height, null);

      return result;
   }

   public static Sf button(Module parent) {
      Sf result = new Sf(parent, "Preview", () -> {
         if (IMinecraft.EventItemUse.currentScreen instanceof ClickGuiScreen v1x) {
            v1x.openPreviewEditor(parent);
         }
      });

      return result.setVisible(() -> {

         return !m227(parent);
      });
   }

   public static Lf intervalOnly(Module parent, float interval) {
      Lf result = new Lf(parent, null, null, interval);
      return result;
   }

   public boolean repeats() {
      return this.interval != null;
   }

   private Lf(Module parent, Float defaultDistance, Float defaultHeight, Float defaultInterval) {
      boolean v5 = defaultDistance != null || defaultHeight != null || defaultInterval != null;
      this.title = !v5 ? null : new Uf(parent, "Preview settings").setVisible(() -> {

         return m227(parent);
      });
      this.distance = defaultDistance == null
         ? null
         : new SliderSetting(parent, "Spawn distance", defaultDistance, 1.5F, 14.0F, 0.5F)
            .setVisible(() -> m227(parent));
      this.height = defaultHeight == null
         ? null
         : new SliderSetting(parent, "Spawn height", defaultHeight, -2.0F, 4.0F, 0.1F).setVisible(() -> {

            return m227(parent);
         });
      this.interval = defaultInterval == null
         ? null
         : new SliderSetting(parent, "Show interval", defaultInterval, 0.5F, 10.0F, 0.5F).setVisible(() -> {
            Boolean result = m227(parent);
            int v1 = -1383473970;


            return result;
         });
   }

   public float distance(float fallback) {
      float v5;
      if (this.distance == null) {

         v5 = fallback;
      } else {
         v5 = this.distance.getValue();

         
      }

      return v5;
   }

   public float height(float fallback) {


      return this.height == null ? fallback : this.height.getValue();
   }

   public static Lf none(Module parent) {
      Lf result = new Lf(parent, null, null, null);
      return result;
   }

   public long intervalMs() {
      long result;
      if (this.interval == null) {
         result = 0L;
      } else {
         Float v3 = this.interval.getValue();

         result = (long)(v3 * 1000.0F);
      }

      return result;
   }

   
}
