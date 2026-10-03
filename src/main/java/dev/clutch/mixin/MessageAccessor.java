package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
@Mixin({Builder.class})
public interface MessageAccessor {
   @Accessor("field_40756")
   Text getMessage();
}
