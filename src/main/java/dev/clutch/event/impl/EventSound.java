package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Qc;

@Environment(EnvType.CLIENT)
public class EventSound extends Qc {
   private Screen f100;
   private int f101;

   @Generated
   public EventSound(Screen screen, int windowId) {
      this.f100 = screen;
      this.f101 = windowId;
   }

   @Generated
   public int getWindowId() {
      return this.f101;
   }

   @Generated
   public Screen getScreen() {

      return this.f100;
   }

   
}
