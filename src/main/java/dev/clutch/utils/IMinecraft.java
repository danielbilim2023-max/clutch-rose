package dev.clutch.utils;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface IMinecraft {
   MinecraftClient EventItemUse = MinecraftClient.getInstance();
}
