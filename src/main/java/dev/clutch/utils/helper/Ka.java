package dev.clutch.utils.helper;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class Ka {
   private Ha f15;
   private final Supplier<Ha> f14;
   private final String displayName;
   private final String id;
   private final Identifier f13;

   public Identifier icon() {

      return this.f13;
   }

   public String id() {

      return this.id;
   }

   public String displayName() {

      return this.displayName;
   }

   public synchronized Ha animation() {
      if (this.f15 == null) {

         this.f15 = this.f14.get();
      }

      return this.f15;
   }

   Ka(String id, String displayName, Identifier icon) {
      this.id = id;
      this.displayName = displayName;
      this.f13 = icon;
      this.f14 = () -> Na.load(id, displayName, "/assets/clutch/emotes/" + id + ".json");
   }

   
}
