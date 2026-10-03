package dev.clutch.utils.animation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import dev.clutch.module.impl.render.InterFace;
@FunctionalInterface
@Environment(EnvType.CLIENT)
public interface zo {
   double ease(double v1);
}
