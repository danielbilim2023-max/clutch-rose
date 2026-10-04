package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventMouseScroll extends Qc {
   public double horizontal;
   public double vertical;

   public EventMouseScroll(double horizontal, double vertical) {
      this.horizontal = horizontal;
      this.vertical = vertical;
   }

   public double getHorizontal() {
      return this.horizontal;
   }

   public double getVertical() {
      return this.vertical;
   }

   public void setHorizontal(double horizontal) {
      this.horizontal = horizontal;
   }

   public void setVertical(double vertical) {
      this.vertical = vertical;
   }
}
