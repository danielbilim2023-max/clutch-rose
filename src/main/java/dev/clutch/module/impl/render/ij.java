package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.render.yr;
import dev.clutch.event.impl.EventTrace;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Fog Blur",
   category = Category.RENDER,
   desc = "Blurs the world beyond fog distance"
)
@Environment(EnvType.CLIENT)
public final class ij extends Module {
   private final SliderSetting f655;
   private final BooleanSetting f656;
   private final SliderSetting f654 = new SliderSetting(this, "Distance", 0.05F, 0.001F, 0.5F, 0.001F);

   @EventTarget(
      priority = 500
   )
   public void onRender(EventTrace e) {
      if (this.isEnabled()) {
         if (EventItemUse.player != null && EventItemUse.world != null) {
            int v2 = Up.getClientColor1(1);
            int v3 = Up.getClientColor1(1);
            int result = 270;

            int v4 = Up.getClientColor1(result);
            int v5 = Up.getClientColor1(270);
            yr.draw(this.f654.getValue(), Math.max(0.0F, Math.min(1.0F, 1.0F - this.f655.getValue())), this.f656.getValue(), v2, v3, v4, v5);
         }
      }
   }

   public ij() {
      this.f655 = new SliderSetting(this, "Saturation", 0.5F, 0.05F, 0.95F, 0.05F);
      this.f656 = new BooleanSetting(this, "Client color", false);
   }

   
}
