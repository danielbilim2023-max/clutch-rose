package dev.clutch.utils.render.gl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.friend.Ah;
import dev.clutch.utils.friend.Bh;
import dev.clutch.utils.friend.Ch;
import dev.clutch.utils.friend.Xg;
import dev.clutch.utils.friend.Yg;
import dev.clutch.utils.friend.Zg;

@Environment(EnvType.CLIENT)
public enum Wg {
   SPOOKYTIME("SpookyTime", new Bh()),
   SNAP("Snap", new Zg()),
   WHITERISE("DonutSMP", new Ch()),
   SPOOKYDUEL("SpookyDuel", new Ah()),
   NEURO("Neuro", new Yg()),
   HVH("HvH", new Xg());
   private final String name;
   private final Vg f361;

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public Vg getRotation() {

      return this.f361;
   }

   @Generated
   private Wg(final String name, final Vg rotation) {
      this.name = name;
      this.f361 = rotation;
   }
}
