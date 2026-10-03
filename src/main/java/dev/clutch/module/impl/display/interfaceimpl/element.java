package dev.clutch.module.impl.display.interfaceimpl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.misc.Vf;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.utils.IMinecraft;

@Environment(EnvType.CLIENT)
public interface element extends IMinecraft {
   void onRender(Vf v1, InterFace v2);
}
