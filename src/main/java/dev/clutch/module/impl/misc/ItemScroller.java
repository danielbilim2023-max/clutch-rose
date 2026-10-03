package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Item Scroller",
   desc = "Helps scroll through items",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class ItemScroller extends Module {
   public SliderSetting delay = new SliderSetting(this, "Delay", 50.0F, 0.0F, 100.0F, 1.0F);

   public static ItemScroller getInstance() {
      Module result = Uq.get(ItemScroller.class);

      return (ItemScroller)result;
   }

   
}
