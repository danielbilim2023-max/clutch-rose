package dev.clutch.utils.helper;

import java.util.EnumMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Pa {
   EnumMap<Oa, float[]> clutch$getEmotePose();

   void clutch$setEmotePose(EnumMap<Oa, float[]> v1);
}
