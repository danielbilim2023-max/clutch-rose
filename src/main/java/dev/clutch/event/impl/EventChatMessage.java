package dev.clutch.event.impl;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventChatMessage extends Rc {
   private final int f94;
   private final Screen f95;
   private final double f93;
   private final double f92;

   @Generated
   public int getButton() {
      return this.f94;
   }

   @Generated
   public double getMouseY() {

      return this.f93;
   }

   public EventChatMessage(double mouseX, double mouseY, int button, Screen screen) {
      this.f92 = mouseX;
      this.f93 = mouseY;
      this.f94 = button;
      this.f95 = screen;
   }

   @Generated
   public double getMouseX() {

      return this.f92;
   }

   @Generated
   public Screen getScreen() {

      return this.f95;
   }

   
}
