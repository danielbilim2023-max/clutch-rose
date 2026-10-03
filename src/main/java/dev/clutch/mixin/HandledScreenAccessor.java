package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
@Mixin({HandledScreen.class})
public interface HandledScreenAccessor {
   @Accessor("field_2776")
   int getScreenX();

   @Accessor("field_2800")
   int getScreenY();
}
