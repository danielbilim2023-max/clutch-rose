package dev.clutch.utils.helper;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import dev.clutch.module.impl.render.InterFace;
@FunctionalInterface
@Environment(EnvType.CLIENT)
public interface Uu {
   void perform();
}
