package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.discord.Mn;

@Environment(EnvType.CLIENT)
public class M extends Mn {
   protected M(String label, String url) {
      super(label, url);
   }

   public static M create(String label, String url) {
      label = label.substring(0, Math.min(label.length(), 31));

      return new M(label, url);
   }

   
}
