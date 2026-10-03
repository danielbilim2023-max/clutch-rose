package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;

@ModuleAnnotation(
   name = "ItemPhysics",
   category = Category.RENDER,
   desc = "Dropped items lie on the ground"
)
@Environment(EnvType.CLIENT)
public class ItemPhysics extends Module {
   public static ItemPhysics get() {

      return Uq.get(ItemPhysics.class);
   }

   
}
