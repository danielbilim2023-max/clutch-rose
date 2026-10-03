package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.discord.Mn;

@Environment(EnvType.CLIENT)
public class Tn extends Mn {
   public static Tn create(String substring, String s) {

      int v6 = substring.length();

      substring = substring.substring(0, Math.min(v6, 31));
      return new Tn(substring, s);
   }

   protected Tn(String label, String url) {
      super(label, url);
   }

   
}
