package dev.clutch.event;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.movement.Cd;
import dev.clutch.utils.movement.Dd;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface IEventManager {
   void unsubscribe(Class<?> v1);

   void subscribe(Cd v1);

   boolean isListening(Class<?> v1);

   void registerLambdaFactory(String v1, Dd.Hd v2);

   <T> T post(T v1);

   <T extends IListener> T post(T v1);

   void unsubscribe(Cd v1);

   void unsubscribe(Object v1);

   void subscribe(Class<?> v1);

   void subscribe(Object v1);
}
