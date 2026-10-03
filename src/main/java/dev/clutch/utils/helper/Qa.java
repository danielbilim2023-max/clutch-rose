package dev.clutch.utils.helper;

import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class Qa {
   public static final List<Ka> ALL;

   private Qa() {
   }

   private static Identifier m75(String id) {

      StringBuilder v5 = new StringBuilder().append("textures/emotes/");

      return Identifier.of("clutch", v5.append((Object)id).append(".png").toString());
   }

   static {
      Ka[] result = new Ka[11];
      result[0] = new Ka("waving", "Waving", m75("waving"));
      result[1] = new Ka("clap", "Clap", m75("clap"));
      result[2] = new Ka("point", "Point", m75("point"));
      result[3] = new Ka("here", "Here", m75("here"));
      result[4] = new Ka("palm", "Facepalm", m75("palm"));
      result[5] = new Ka("crying", "Crying", m75("crying"));
      result[6] = new Ka("backflip", "Backflip", m75("backflip"));
      result[7] = new Ka("twerk", "Twerk", m75("twerk"));
      result[8] = new Ka(
         "kazotsky_kick",
         "Kazotsky Kick",
         m75("kazotsky_kick")
      );
      result[9] = new Ka(
         "club_penguin_dance",
         "Club Penguin",
         m75("club_penguin_dance")
      );
      result[10] = new Ka(
         "roblox_potion_dance",
         "Potion Dance",
         m75("roblox_potion_dance")
      );
      ALL = List.of(result);
   }

   public static Ka byId(String id) {
      Iterator v1 = ALL.iterator();

      Ka v2;
      do {

         if (!v1.hasNext()) {
            return null;
         }

         v2 = (Ka)v1.next();
      } while (!v2.id().equals(id));

      return v2;
   }

   
}
