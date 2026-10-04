package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventScreenOpen extends Rc {
   public Screen screen;

   public EventScreenOpen(Screen screen) {
      this.screen = screen;
   }

   public Screen getScreen() {
      return this.screen;
   }
}
