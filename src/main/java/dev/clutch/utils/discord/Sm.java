package dev.clutch.utils.discord;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Un;
import dev.clutch.utils.misc.Vn;
import dev.clutch.utils.misc.Wn;
import dev.clutch.utils.misc.Xn;
import dev.clutch.utils.misc.Yn;
import dev.clutch.utils.render.FontRegistry;

import dev.clutch.utils.misc.Zn;
@Environment(EnvType.CLIENT)
public class Sm extends Structure {
   public Yn ready;
   public Wn joinGame;
   public Zn spectateGame;
   public Un disconnected;
   public Vn errored;
   public Xn joinRequest;

   protected List<String> getFieldOrder() {

      String[] result = new String[6];
      result[0] = "ready";
      result[1] = "disconnected";

      result[2] = "errored";
      result[3] = "joinGame";
      result[4] = "spectateGame";
      result[5] = "joinRequest";

      return Arrays.asList(result);
   }

   @Environment(EnvType.CLIENT)
   public static class tm {
      private final Sm f996 = new Sm();

      public Sm.tm disconnected(Un v1) {

         this.f996.disconnected = v1;

         return this;
      }

      public Sm.tm joinRequest(Xn v1) {
         this.f996.joinRequest = v1;
         return this;
      }

      public Sm.tm spectateGame(Zn v1) {
         this.f996.spectateGame = v1;
         return this;
      }

      public Sm.tm errored(Vn v1) {
         this.f996.errored = v1;

         int v2 = 772209997;

         return this;
      }

      public Sm.tm ready(Yn v1) {
         this.f996.ready = v1;

         return this;
      }

      public Sm build() {

         return this.f996;
      }

      public Sm.tm joinGame(Wn v1) {
         int v2 = 85862211;

         this.f996.joinGame = v1;
         return this;
      }

      
   }
}
