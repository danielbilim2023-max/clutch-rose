package dev.clutch.event;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public class EventException extends RuntimeException {
   public EventException(Class<?> klass) {
      super("No registered lambda listener for '" + klass.getName() + "'.");
   }

   
}
