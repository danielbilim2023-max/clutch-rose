package dev.clutch.utils.misc;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.Module;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.animation.Animation;
import dev.clutch.utils.animation.ap;
import dev.clutch.module.setting.Setting;

@Environment(EnvType.CLIENT)
public class Sf extends Setting<Boolean> {
   public final Animation pressAnim = new Animation();
   private final Runnable f217;

   public Sf(Module parent, String name, Runnable action) {
      super(parent, name, false);
      this.f217 = action;
   }

   public Sf setVisible(Supplier<Boolean> value) {
      int v2 = 357988241;
      return (Sf)super.setVisible(value);
   }

   public void press() {

      if (this.f217 != null) {
         this.f217.run();
      }

      this.pressAnim.set(1.0);
      this.pressAnim.run(0.0, 0.45F, ap.QUAD_OUT);
   }

   
}
