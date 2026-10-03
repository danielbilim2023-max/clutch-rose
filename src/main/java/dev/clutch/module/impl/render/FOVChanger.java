package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventRender3D;

import dev.clutch.module.impl.movement.Sprint;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "FOV Changer",
   desc = "Custom FOV",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class FOVChanger extends Module {
   public final BooleanSetting adaptiveSensitivity;
   public final SliderSetting customFov = new SliderSetting(this, "FOV", 100.0F, 30.0F, 150.0F, 1.0F);
   public final BooleanSetting overrideSprintFov = new BooleanSetting(this, "Disable Sprint FOV", true);

   public static FOVChanger get() {
      Module result = Uq.get(FOVChanger.class);

      return (FOVChanger)result;
   }

   public FOVChanger() {
      this.adaptiveSensitivity = new BooleanSetting(
         this, "Adaptive sensitivity", false
      );
   }

   @EventTarget
   public void onFov(EventRender3D e) {
      if (this.isEnabled()) {
         float v2 = this.customFov.getValue();
         if (this.overrideSprintFov.getValue()) {
            e.setFov((int)v2);
            e.setOverrideSprint(true);
         } else {
            boolean result;
            if (EventItemUse.player != null && EventItemUse.player.isSprinting()) {
               result = true;
            } else {
               result = false;
               
            }

            boolean v3 = result;
            float v4 = v2 + (v3 ? 5.0F : 0.0F);
            e.setFov((int)v4);
            e.setOverrideSprint(true);
         }

         if (this.adaptiveSensitivity.getValue()) {
            e.setModifySensitivity(true);
         }

         e.cancel();
      }
   }

   
}
