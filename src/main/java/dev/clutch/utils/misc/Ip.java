package dev.clutch.utils.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.utils.IMinecraft;
import net.minecraft.client.util.Window;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Ip extends IMinecraft {
   Window mw = EventItemUse.getWindow();
}
