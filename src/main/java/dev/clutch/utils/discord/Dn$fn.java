package dev.clutch.utils.discord;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
class Dn$fn {
   private final String name;
   private final String f1005;
   private final String url;

   String m1336() {

      return this.url;
   }

   String m1335() {

      return this.name;
   }

   String m1337() {

      return this.f1005;
   }

   Dn$fn(String name, String url, String iconUrl) {
      this.name = name;
      this.url = url;
      this.f1005 = iconUrl;
   }

   
}
