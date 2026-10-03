package dev.clutch.utils.misc;

import com.sun.jna.Callback;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.discord.Cn;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Xn extends Callback {
   void apply(Cn v1);
}
