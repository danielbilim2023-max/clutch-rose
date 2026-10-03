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
public class Bh implements Vg {
   private float f388;
   private float f389;
   private float f387 = 24.0F;
   private float f390;

   public Bh() {
      this.f388 = 6.0F;
      this.f389 = 0.0F;
      this.f390 = 0.0F;
   }

   @Override
   public void onRotation(AttackAura aura, LivingEntity target, float[] ranges, boolean canAttack) {
      if (IMinecraft.EventItemUse.player != null && target != null) {
         Vec3d v5 = Kp.getVector2(target);

         float v6 = (float)(Math.cos((double)System.currentTimeMillis() / 200.0) * (double)PacketUtil.randomLerp(6.0F, 8.0F));
         float v7 = (float)(Math.sin((double)System.currentTimeMillis() / 200.0) * (double)PacketUtil.randomLerp(6.0F, 8.0F));

         float v8 = PacketUtil.randomLerp(25.0F, 35.0F);
         float v9 = PacketUtil.randomLerp(4.0F, 8.0F);
         float v10 = (float)Math.toDegrees(Math.atan2(-v5.x, v5.z));
         float v11 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(v5.y, Math.hypot(v5.x, v5.z))), -90.0, 90.0);
         float v12 = 0.3F;
         if (Np.rayTraceEntity(IMinecraft.EventItemUse.player.getYaw(), IMinecraft.EventItemUse.player.getPitch(), 5.0, target)) {
            v8 = 0.0F;
            v9 = 0.0F;
         }

         this.f387 = this.f387 + (v8 - this.f387) * v12;

         this.f388 = this.f388 + (v9 - this.f388) * v12;
         RotationMode.update(new Rotation(v10, v11), this.f387, this.f388, PacketUtil.random(360.0, 390.0), PacketUtil.random(360.0, 390.0), (int)PacketUtil.random(3.0, 5.0), 1, false);
      }
   }

   
}
