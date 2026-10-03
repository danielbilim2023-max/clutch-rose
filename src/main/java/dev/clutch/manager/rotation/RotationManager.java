package dev.clutch.manager.rotation;

import java.util.HashMap;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventManager;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.eb;

@Environment(EnvType.CLIENT)
public final class RotationManager extends HashMap<Class<? extends Ud>, Ud> {
   public void add(Ud... components) {
      Ud[] v2 = components;
      int v3 = components.length;

      for (int v4 = 0; v4 < v3; v4++) {

         Ud v5 = v2[v4];
         Class temp1 = v5.getClass();

         this.put(temp1, v5);
      }
   }

   public void init() {
      Ud[] temp1 = new Ud[]{new RotationMode(), new AngleHelper(), null};
      eb temp4 = new eb();
      temp1[2] = temp4;
      this.add(temp1);
      this.values().forEach(component -> {
         EventManager result = Client.eventHandler();

         result.subscribe(component);
      });
   }

   public void unregister(Ud... components) {
      for (Ud v5 : components) {
         EventManager result = Client.eventHandler();

         result.unsubscribe(v5);
         this.remove(v5.getClass());
      }
   }

   public <T extends Ud> T get(Class<T> clazz) {
      Stream<Ud> result = this.values().stream();
      Predicate<Ud> temp1 = component -> {

         return component.getClass() == clazz;
      };

      Ud found = result.filter(temp1).map(clazz::cast).findFirst().orElse(null);

      return (T)found;
   }

   
}
