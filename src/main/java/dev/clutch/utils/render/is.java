package dev.clutch.utils.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface is {
   boolean isOnGround();

   void setOnGround(boolean v1);
}
