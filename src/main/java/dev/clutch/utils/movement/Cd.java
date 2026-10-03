package dev.clutch.utils.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Cd {
   boolean isStatic();

   void call(Object v1);

   int getPriority();

   Class<?> getTarget();
}
