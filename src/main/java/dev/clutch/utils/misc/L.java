package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.discord.Dn;

@Environment(EnvType.CLIENT)
public class L extends Dn {
   public L(String url) {
      super(url);
   }

   
}
