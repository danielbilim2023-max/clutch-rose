package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;

@ModuleAnnotation(
   name = "China Hat",
   desc = "China Hat",
   category = Category.RENDER
)
@Environment(EnvType.CLIENT)
public class ChinaHat extends Module {
   public static ChinaHat getInstance() {
      ChinaHat result = Uq.get(ChinaHat.class);

      return result;
   }

   
}
