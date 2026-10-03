package dev.clutch.utils.render.gl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.IMinecraft;

import dev.clutch.module.impl.render.InterFace;
@Environment(EnvType.CLIENT)
public interface Vg extends IMinecraft {
   default void onAttack() {
   }

   void onRotation(AttackAura v1, LivingEntity v2, float[] v3, boolean v4);

   default void reset() {
   }
}
