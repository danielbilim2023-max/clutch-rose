package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import dev.clutch.event.impl.EventItemUse;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;

/** Replaces the local player's downloaded skin with the built-in Steve skin. */
@ModuleAnnotation(
   name = "Skin Protect",
   category = Category.OTHER,
   desc = "Hides custom player skins locally for screenshots and streams"
)
@Environment(EnvType.CLIENT)
public final class SkinProtect extends Module {
   public final BooleanSetting otherPlayers = new BooleanSetting(this, "Other players", false);

   public boolean protects(AbstractClientPlayerEntity player) {
      if (!isEnabled() || player == null) {
         return false;
      }
      return player == EventItemUse.player || otherPlayers.getValue();
   }
}
