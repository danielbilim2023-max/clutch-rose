package dev.clutch.utils.friend;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.misc.Kp;
import dev.clutch.utils.misc.Np;
import dev.clutch.utils.render.gl.Vg;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.IMinecraft;

import dev.clutch.manager.rotation.RotationMode;
@Environment(EnvType.CLIENT)
public class Xg implements Vg {
   private float f363;
   private float f362 = 12.0F;

   public Xg() {
      this.f363 = 0.0F;
   }

   @Override
   public void onRotation(AttackAura aura, LivingEntity target, float[] ranges, boolean canAttack) {
      Vec3d v5 = Kp.getVector2(target);
      float v6 = (float)Math.toDegrees(Math.atan2(-v5.x, v5.z));

      float v7 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(v5.y, Math.hypot(v5.x, v5.z))), -90.0, 90.0);
      Rotation result = new Rotation(v6, v7);
      Rotation v8 = result;
      float v9 = PacketUtil.random1(480.0F, 625.0F);
      float v10 = PacketUtil.random1(455.0F, 555.0F);
      float v11 = 0.5F;
      float v15 = IMinecraft.EventItemUse.player.getYaw();
      float v17 = IMinecraft.EventItemUse.player.getPitch();
      double temp2 = (double)aura.attackRange.getValue().floatValue();

      if (Np.rayTraceEntity(v15, v17, temp2, target)) {
         v10 = 0.0F;
         v9 = PacketUtil.randomLerp(450.0F, 700.0F);
      }

      RotationMode.update(v8, v9, v10, 425.0F, 425.0F, 0, 1, false);
   }

   
}
