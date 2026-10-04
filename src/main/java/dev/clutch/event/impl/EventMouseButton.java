package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventMouseButton extends Qc {
   public int button;
   public int action;

   public EventMouseButton(int button, int action) {
      this.button = button;
      this.action = action;
   }

   public int getButton() {
      return this.button;
   }

   public int getAction() {
      return this.action;
   }
}
