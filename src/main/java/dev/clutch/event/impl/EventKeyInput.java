package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventKeyInput extends Qc {
   public int key;
   public int action;

   public EventKeyInput(int key, int action) {
      this.key = key;
      this.action = action;
   }

   public int getKey() {
      return this.key;
   }

   public int getAction() {
      return this.action;
   }
}
