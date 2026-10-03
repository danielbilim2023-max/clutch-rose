package dev.clutch.utils.friend;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleHelper;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.misc.Kp;
import dev.clutch.utils.misc.Pp;
import dev.clutch.utils.render.ColorPalette;
import dev.clutch.utils.misc.Rp;
import dev.clutch.utils.render.gl.Vg;
import dev.clutch.utils.PacketUtil;
import dev.clutch.utils.IMinecraft;

import dev.clutch.manager.rotation.RotationMode;
@Environment(EnvType.CLIENT)
public class Zg implements Vg {
   private void m446(AttackAura aura, LivingEntity target, float[] ranges) {
      boolean v4 = Pp.shouldAttack(target, false, true, true, -1482526974361221635L + 1482526974361221535L, ranges);
      Vec3d v5 = Kp.getVector3(target);
      float v6 = (float)Math.toDegrees(Math.atan2(-v5.x, v5.z));
      double result = MathHelper.clamp(-Math.toDegrees(Math.atan2(v5.y, Math.hypot(v5.x, v5.z))), -90.0, 90.0);

      float v7 = (float)result;
      float v8 = PacketUtil.randomLerp(80.0F, 90.0F);
      float v9 = PacketUtil.randomLerp(80.0F, 90.0F);
      float v10 = (float)Math.cos((double)System.currentTimeMillis() / 30.0);
      float v11 = (float)Math.sin((double)System.currentTimeMillis() / 30.0);
      float v12 = v10 * PacketUtil.randomLerp(8.0F, 16.0F);
      float v13 = v11 * PacketUtil.randomLerp(8.0F, 16.0F);
      boolean v14 = false;
      if (v4) {
         aura.tick = 1.0F;
      }

      float v22;
      int v19 = (v22 = aura.tick - 0.0F) == 0.0F ? 0 : (v22 < 0.0F ? -1 : 1);

      if (v19 > 0) {
         v14 = true;
         aura.tick--;
      }

      if (!v14) {
         v12 = 0.0F;
         v13 = 0.0F;
         v6 = AngleHelper.freeYaw;
         v7 = AngleHelper.freePitch;
      }

      Rotation v15 = new Rotation(v6 + v12, v7 + v13);
      RotationMode.update(
         v15,
         v8,
         v9,
         (float)PacketUtil.randomInt(90, 180),
         (float)PacketUtil.randomInt(90, 180),
         PacketUtil.randomInt(0, 3),
         15,
         false
      );
   }

   @Override
   public void onRotation(AttackAura aura, LivingEntity target, float[] ranges, boolean canAttack) {
      boolean result = aura.typeSnap.is("Fov");

      if (result) {

         this.m447(aura, target, canAttack);
      } else {
         this.m446(aura, target, ranges);
      }
   }

   private void m447(AttackAura aura, LivingEntity target, boolean canAttack) {
      float v5;
      float v6;
      float v7;
      float v8;
      label15: {
         Vec3d v4 = Rp.getBestVector3dOnEntityBox(target.getBoundingBox(), false)
            .add(
               0.3F * Math.sin((double)System.currentTimeMillis() / 50.0),
               0.1F * Math.sin((double)System.currentTimeMillis() / 50.0) + 0.3F * Math.cos((double)System.currentTimeMillis() / 50.0),
               0.3F * Math.cos((double)System.currentTimeMillis() / 50.0)
            )
            .subtract(IMinecraft.EventItemUse.player.getEyePos());
         v5 = (float)Math.toDegrees(Math.atan2(-v4.x, v4.z));
         v6 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(v4.y, Math.hypot(v4.x, v4.z))), -90.0, 90.0);
         v7 = (float)Math.cos((double)System.currentTimeMillis() / 40.0) * 4.0F;
         v8 = (float)Math.sin((double)System.currentTimeMillis() / 70.0) * 4.0F;
         if (canAttack) {

            if (!(aura.getTargetFov(target) >= (double)aura.fov.getValue().floatValue())) {
               break label15;
            }
         }

         v7 = 0.0F;
         v8 = 0.0F;
         v5 = AngleHelper.freeYaw;
         v6 = AngleHelper.freePitch;
      }

      RotationMode.update(new Rotation(v5 + v7, v6 + v8), 30.0F, 30.0F, 30.0F, 30.0F, 1, 15, false);
   }

   
}
