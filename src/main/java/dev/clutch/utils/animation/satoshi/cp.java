package dev.clutch.utils.animation.satoshi;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public enum cp {
   BACKWARDS,
   FORWARDS;

   public cp opposite() {

      return this == FORWARDS ? BACKWARDS : FORWARDS;
   }
}
