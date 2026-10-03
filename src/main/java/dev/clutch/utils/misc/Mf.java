package dev.clutch.utils.misc;

import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.setting.Setting;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Mf {
   Setting<?> setVisible(Supplier<Boolean> v1);
}
