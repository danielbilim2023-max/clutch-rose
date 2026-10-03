package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Matrix3x2fStack;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.utils.render.vs;
import dev.clutch.event.impl.EventReceivePacket;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Health Alert",
   category = Category.RENDER,
   desc = "Visual effect when health is low"
)
@Environment(EnvType.CLIENT)
public class HealthAlert extends Module {
   public Animation animation_1;
   public Animation animation_3;
   public Animation animation_2;
   public SliderSetting heath = new SliderSetting(this, "HP amount", 5.0F, 1.0F, 15.0F, 1.0F);

   public HealthAlert() {
      this.animation_1 = new Animation();
      this.animation_2 = new Animation();
      this.animation_3 = new Animation();
   }

   @EventTarget
   public void onDisplay(EventReceivePacket e) {
      Matrix3x2fStack v2 = e.getDrawContext().getMatrices();
      v2.pushMatrix();
      if (EventItemUse.player != null && EventItemUse.world != null) {
         float v3 = EventItemUse.player.getHealth() + EventItemUse.player.getAbsorptionAmount();
         boolean v4 = false;
         if (v3 < this.heath.getValue()) {
            v4 = true;
         }

         this.animation_1.update();
         this.animation_1.run(v4 ? 1.0 : 0.0, 0.15F, ap.SINE_OUT);
         if (this.animation_1.get() > 0.0F) {
            float v5 = (float)(0.6F + 0.15F * Math.sin((double)System.currentTimeMillis() / 150.0));
            float v6 = (float)(0.0 + 0.2F * Math.sin((double)System.currentTimeMillis() / 300.0));
            float temp2 = (float)EventItemUse.getWindow().getScaledWidth();
            float temp3 = (float)EventItemUse.getWindow().getScaledHeight();
            int[] temp4 = new int[4];

            temp4[0] = Up.getColor(0, v5 * this.animation_1.get());
            temp4[1] = 0;
            temp4[2] = 0;
            temp4[3] = 0;
            vs.ys.gradientRect(0.0F, 0.0F, temp2, temp3, temp4, 0.0F);
            vs.ys.gradientRect(
               0.0F,
               0.0F,
               (float)EventItemUse.getWindow().getScaledWidth(),
               (float)EventItemUse.getWindow().getScaledHeight(),
               new int[]{0, Up.getColor(0, v5 * this.animation_1.get()), 0, 0},
               0.0F
            );
            vs.ys.gradientRect(
               0.0F,
               0.0F,
               (float)EventItemUse.getWindow().getScaledWidth(),
               (float)EventItemUse.getWindow().getScaledHeight(),
               new int[]{0, 0, Up.getColor(0, v5 * this.animation_1.get()), 0},
               0.0F
            );
            vs.ys.gradientRect(
               0.0F,
               0.0F,
               (float)EventItemUse.getWindow().getScaledWidth(),
               (float)EventItemUse.getWindow().getScaledHeight(),
               new int[]{0, 0, 0, Up.getColor(0, v5 * this.animation_1.get())},
               0.0F
            );
            vs.ys.gradientRect(
               0.0F,
               0.0F,
               (float)EventItemUse.getWindow().getScaledWidth(),
               (float)EventItemUse.getWindow().getScaledHeight(),
               new int[]{Up.getColor(255, 0, 0, v6 * this.animation_1.get()), 0, 0, 0},
               0.0F
            );
            vs.ys.gradientRect(
               0.0F,
               0.0F,
               (float)EventItemUse.getWindow().getScaledWidth(),
               (float)EventItemUse.getWindow().getScaledHeight(),
               new int[]{0, Up.getColor(255, 0, 0, v6 * this.animation_1.get()), 0, 0},
               0.0F
            );
            temp2 = (float)EventItemUse.getWindow().getScaledWidth();
            int v12 = EventItemUse.getWindow().getScaledHeight();

            vs.ys.gradientRect(
               0.0F, 0.0F, temp2, (float)v12, new int[]{0, 0, Up.getColor(255, 0, 0, v6 * this.animation_1.get()), 0}, 0.0F
            );
            temp2 = (float)EventItemUse.getWindow().getScaledWidth();
            temp3 = (float)EventItemUse.getWindow().getScaledHeight();
            temp4 = new int[]{0, 0, 0, Up.getColor(255, 0, 0, v6 * this.animation_1.get())};

            vs.ys.gradientRect(0.0F, 0.0F, temp2, temp3, temp4, 0.0F);
         }
      }

      v2.popMatrix();
   }

   
}
