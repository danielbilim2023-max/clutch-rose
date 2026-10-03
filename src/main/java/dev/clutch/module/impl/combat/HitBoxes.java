package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleHelper;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.utils.misc.Rp;
import dev.clutch.utils.PacketUtil;
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Hit Boxes",
   desc = "Increases target hitboxes",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class HitBoxes extends Module {
   public SliderSetting size = new SliderSetting(this, "Hitbox size", 0.3F, 0.1F, 1.0F, 0.1F);
   public static LivingEntity pendingTarget = null;
   public static int attackTimer = 0;
   public ModeSetting type = new ModeSetting(this, "Mode", "Normal", "Rotation");
   public ModeSetting typeRot = new ModeSetting(this, "Rotation mode", "Constant", "On hit").setVisible(() -> {
      boolean result = this.type.is("Rotation");

      return result;
   });

   public void onHitBox(LivingEntity target) {
      if (this.typeRot.is("Constant")) {
         Vec3d v2 = Rp.getBestVector3dOnEntityBox(target.getBoundingBox(), false).subtract(EventItemUse.player.getEyePos());
         float v3 = (float)Math.toDegrees(Math.atan2(-v2.x, v2.z));
         float v4 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(v2.y, Math.hypot(v2.x, v2.z))), -90.0, 90.0);
         float v5 = (float)Math.cos((double)System.currentTimeMillis() / 40.0);
         float v6 = (float)Math.sin((double)System.currentTimeMillis() / 70.0);
         float v7 = v5 * PacketUtil.randomLerp(1.0F, 2.0F);
         float v8 = v6 * PacketUtil.randomLerp(1.0F, 2.0F);
         Rotation v9 = new Rotation(v3 + v7, AngleHelper.freePitch + v8);
         RotationMode.update(
            v9,
            PacketUtil.randomLerp(12.0F, 25.0F),
            PacketUtil.randomLerp(22.0F, 25.0F),
            PacketUtil.randomLerp(24.0F, 26.0F),
            PacketUtil.randomLerp(24.0F, 26.0F),
            0,
            15,
            false
         );
      }

      if (this.typeRot.is("On hit")) {

         Vec3d v12 = target.getEntityPos()
            .add(0.0, (double)(target.getHeight() / 2.0F), 0.0)
            .subtract(EventItemUse.player.getEyePos())
            .normalize();
         float v13 = (float)Math.toDegrees(Math.atan2(-v12.x, v12.z));
         double result = -Math.toDegrees(Math.atan2(v12.y, Math.hypot(v12.x, v12.z)));

         float v14 = (float)MathHelper.clamp(result, -90.0, 90.0);
         float v15 = (float)Math.cos((double)System.currentTimeMillis() / 180.0);
         float v16 = (float)Math.sin((double)System.currentTimeMillis() / 180.0);
         float v17 = v15 * PacketUtil.randomLerp(2.0F, 4.0F);
         float v18 = v16 * PacketUtil.randomLerp(2.0F, 4.0F);
         Rotation v19 = new Rotation(v13 + v17, v14 + v18);
         RotationMode.update(
            v19,
            PacketUtil.randomLerp(152.0F, 255.0F),
            PacketUtil.randomLerp(125.0F, 255.0F),
            PacketUtil.randomLerp(152.0F, 255.0F),
            PacketUtil.randomLerp(152.0F, 255.0F),
            0,
            15,
            false
         );
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null && this.type.is("Rotation")) {
         if (this.typeRot.is("Constant")) {
            if (!(EventItemUse.crosshairTarget instanceof EntityHitResult v3)) {
               pendingTarget = null;
               return;
            }

            if (!(v3.getEntity() instanceof LivingEntity v5) || EventItemUse.player.distanceTo(v5) > 4.0F) {
               pendingTarget = null;
               return;
            }

            if (v5 instanceof PlayerEntity v6) {
               pendingTarget = v6;
               this.onHitBox(v6);
            } else {
               pendingTarget = null;
            }
         }

         label45: {
            if (this.typeRot.is("On hit") && pendingTarget != null) {
               if (!pendingTarget.isAlive()) {
                  break label45;
               }

               if (EventItemUse.player.distanceTo(pendingTarget) > 4.0F) {
                  break label45;
               }

               this.onHitBox(pendingTarget);

               attackTimer++;
               if (attackTimer >= 3) {
                  pendingTarget = null;
                  attackTimer = 0;
               }
            }

            return;
         }

         pendingTarget = null;
      }
   }

   @EventTarget
   public void onEvent(Event event) {
      if (this.typeRot.is("On hit")) {
         pendingTarget = (LivingEntity)event.getTarget();


         attackTimer = 0;
      }
   }

   public static HitBoxes get() {
      HitBoxes result = Uq.get(HitBoxes.class);

      return result;
   }

   
}
