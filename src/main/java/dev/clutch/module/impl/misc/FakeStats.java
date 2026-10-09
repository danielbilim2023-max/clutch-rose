package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventItemUse;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.StringSetting;

/** Replaces common scoreboard/stat lines locally without changing server data. */
@ModuleAnnotation(
   name = "Fake Stats",
   category = Category.OTHER,
   desc = "Spoofs common scoreboard statistics client-side"
)
@Environment(EnvType.CLIENT)
public final class FakeStats extends Module {
   public final StringSetting title = new StringSetting(this, "Title", "Clutch Network");
   public final StringSetting money = new StringSetting(this, "Money", "$1,000,000,000");
   public final StringSetting shards = new StringSetting(this, "Shards", "50,000");
   public final StringSetting kills = new StringSetting(this, "Kills", "9,999");
   public final StringSetting deaths = new StringSetting(this, "Deaths", "0");
   public final StringSetting playtime = new StringSetting(this, "Playtime", "100d 0h");

   @EventTarget
   public void onText(EventItemUse event) {
      String text = event.getText();
      if (text == null || text.isEmpty()) {
         return;
      }

      if (contains(text, "Money:") || contains(text, "Balance:")) {
         event.setText("Money: " + money.getValue());
      } else if (contains(text, "Shards:")) {
         event.setText("Shards: " + shards.getValue());
      } else if (contains(text, "Kills:")) {
         event.setText("Kills: " + kills.getValue());
      } else if (contains(text, "Deaths:")) {
         event.setText("Deaths: " + deaths.getValue());
      } else if (contains(text, "Playtime:")) {
         event.setText("Playtime: " + playtime.getValue());
      } else if (contains(text, "Larp V8") || contains(text, "Larp V9")) {
         event.setText(title.getValue());
      }
   }

   private static boolean contains(String text, String value) {
      return text.toLowerCase(java.util.Locale.ROOT).contains(value.toLowerCase(java.util.Locale.ROOT));
   }
}
