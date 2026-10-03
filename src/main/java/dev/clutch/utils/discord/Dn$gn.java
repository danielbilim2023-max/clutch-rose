package dev.clutch.utils.discord;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
class Dn$gn {
   private final String name;
   private final String value;
   private final boolean inline;

   String m1339() {

      int v1 = 498215843;

      return this.value;
   }

   Dn$gn(String name, String value, boolean inline) {
      this.name = name;
      this.value = value;
      this.inline = inline;
   }

   boolean m1340() {
      return this.inline;
   }

   String m1338() {
      int v1 = 564721177;

      return this.name;
   }

   
}
