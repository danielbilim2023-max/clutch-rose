package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SliderSetting;

/**
 * Toggles the HMI first-person hand renderer and applies a global hand scale/offset.
 *
 * <p>HMI's renderer is gated by {@link #isActive()}; while the module is off the patched HMI
 * redirect falls back to vanilla {@code renderFirstPersonItem}. The scale and offsets are applied
 * to the hand matrix in {@code HeldItemRenderer.renderItem} by the companion transform mixin.</p>
 */
@ModuleAnnotation(
   name = "3D Hands",
   category = Category.RENDER,
   desc = "Enables HMI 3D hands in first person"
)
@Environment(EnvType.CLIENT)
public class ThreeDHands extends Module {
   public static ThreeDHands INSTANCE;

   public final SliderSetting scale = new SliderSetting(this, "Scale", 1.0F, 0.5F, 2.0F, 0.05F);
   public final SliderSetting offsetX = new SliderSetting(this, "Offset X", 0.0F, -0.25F, 0.25F, 0.01F);
   public final SliderSetting offsetY = new SliderSetting(this, "Offset Y", 0.0F, -0.25F, 0.25F, 0.01F);
   public final SliderSetting offsetZ = new SliderSetting(this, "Offset Z", 0.0F, -0.25F, 0.25F, 0.01F);

   public ThreeDHands() {
      super();
      INSTANCE = this;
   }

   public static boolean isActive() {
      return INSTANCE != null && INSTANCE.isEnabled();
   }
}
