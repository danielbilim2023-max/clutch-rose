package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;

@ModuleAnnotation(
   name = "SeeHands",
   category = Category.RENDER,
   desc = "Renders both arms in first person, even with an empty off hand"
)
@Environment(EnvType.CLIENT)
public class SeeHands extends Module {
   public final BooleanSetting showRight = new BooleanSetting(this, "Right arm", true);
   public final BooleanSetting showLeft = new BooleanSetting(this, "Left arm", true);

   private static SeeHands instance;

   public SeeHands() {
      super();
      instance = this;
   }

   public static SeeHands get() {
      return instance;
   }
}
