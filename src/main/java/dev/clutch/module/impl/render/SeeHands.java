package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "SeeHands",
   category = Category.RENDER,
   desc = "Renders both arms in first person, even with an empty off hand"
)
@Environment(EnvType.CLIENT)
public class SeeHands extends Module {
   public final BooleanSetting showRight = new BooleanSetting(this, "Right arm", true);
   public final BooleanSetting showLeft  = new BooleanSetting(this, "Left arm",  true);

   /** Uniform scale applied to each rendered arm. > 1 = longer/bigger, < 1 = shorter. */
   public final SliderSetting armScale = new SliderSetting(this, "Arm scale", 1.35F, 0.5F, 2.0F, 0.05F);

   private static SeeHands instance;

   public SeeHands() {
      super();
      instance = this;
   }

   public static SeeHands get() {
      return instance;
   }
}
