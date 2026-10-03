package dev.clutch.module.impl.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import dev.clutch.utils.helper.La;
import dev.clutch.utils.helper.Ra;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Of;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventReceivePacket;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Emotions",
   category = Category.RENDER,
   desc = "Radial emote wheel and custom animations"
)
@Environment(EnvType.CLIENT)
public class Emotions extends Module {
   public final SettingVisibility wheelBind = new SettingVisibility(this, "Wheel bind", 66);

   @EventTarget
   public void onDisplay(EventReceivePacket event) {

      if (this.isEnabled()) {
         Ra.render(event.getDrawContext());
      }
   }

   public static Emotions get() {
      Module result = Uq.get(Emotions.class);

      return (Emotions)result;
   }

   @Override
   public void onDisable() {
      boolean result = Ra.isOpen();

      if (result) {
         Ra.requestCancel();
         Ra.close(MinecraftClient.getInstance());
      }

      if (EventItemUse.player != null) {
         La.INSTANCE.stop(EventItemUse.player.getUuid());
      }
   }

   
}
