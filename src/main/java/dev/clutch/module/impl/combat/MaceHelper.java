package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.event.impl.EventReceivePacket;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Mace Helper",
   desc = "Mace logic: swap, fall attack, aim",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class MaceHelper extends Module {
   public final SliderSetting minTargetHeight;
   private int f308;
   private LivingEntity f307;
   public final SliderSetting maceDistance;
   public final BooleanSetting maceAutoSwap = new BooleanSetting(this, "Swap to mace", true);

   private boolean m383(LivingEntity entity, double rangeSq, double minY, boolean smashReady) {
      if (entity == null || entity == EventItemUse.player) {
         return false;
      } else if (!entity.isAlive()) {
         return false;
      } else if (entity instanceof ArmorStandEntity) {
         return false;
      } else if (entity instanceof PlayerEntity && Client.get().friendManager().isFriend(entity.getName().getString())) {
         return false;
      } else {
         double v7 = EventItemUse.player.getY() - entity.getY();
         return !smashReady && v7 < minY ? false : EventItemUse.player.squaredDistanceTo(entity) < rangeSq;
      }
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.interactionManager == null) {
         this.f307 = null;
      } else if (this.f308 > 0) {
         this.f308--;
      } else {
         boolean v2 = EventItemUse.player.isGliding();
         LivingEntity v3 = this.m382();
         if (this.maceAutoSwap.getValue() && !EventItemUse.player.isOnGround() && !v2 && !this.m385() && this.m380() > 3.5 && this.m381(28.0)) {
            int v4 = this.m379();
            if (v4 >= 0) {
               EventItemUse.player.getInventory().setSelectedSlot(v4);
               EventItemUse.interactionManager.syncSelectedSlot();
            }
         }

         if (!(EventItemUse.player.fallDistance <= 1.5) && !v2 && this.m385()) {
            this.f307 = v3;
            if (this.f307 != null) {
               this.m384();

               EventItemUse.interactionManager.attackEntity(EventItemUse.player, this.f307);
               EventItemUse.player.swingHand(Hand.MAIN_HAND);
               this.f308 = 4;
            }
         } else {
            this.f307 = null;
         }
      }
   }

   @Override
   protected void onDisable() {

      this.f307 = null;

      this.f308 = 0;
      super.onDisable();
   }

   private int m379() {
      if (EventItemUse.player == null) {
         return -1;
      } else {
         for (int v1 = 0; v1 <= 8; v1++) {
            PlayerInventory result = EventItemUse.player.getInventory();

            ItemStack v2 = result.getStack(v1);
            if (!v2.isEmpty() && (v2.getItem() instanceof MaceItem || v2.isOf(Items.MACE))) {
               return v1;
            }
         }

         return -1;
      }
   }

   @Override
   protected void onEnable() {
      this.f307 = null;
      this.f308 = 0;

      super.onEnable();
   }

   private double m380() {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         BlockPos result = EventItemUse.player.getBlockPos();

         BlockPos v1 = result;

         for (int v2 = 1; v2 <= 24; v2++) {

            if (!EventItemUse.world.getBlockState(v1.down(v2)).isAir()) {
               double v6 = (double)(v2 - 1);

               return v6;
            }
         }

         return 24.0;
      } else {
         return 0.0;
      }
   }

   private void m384() {
      if (this.f307 != null && EventItemUse.player != null) {
         Vec3d v1 = this.f307.getBoundingBox().getCenter();
         double v2 = v1.x - EventItemUse.player.getX();
         double v4 = v1.y - EventItemUse.player.getEyeY();
         double result = v1.z;
         double temp1 = EventItemUse.player.getZ();

         double v6 = result - temp1;
         double v8 = (double)MathHelper.sqrt((float)(v2 * v2 + v6 * v6));
         float v10 = (float)(MathHelper.atan2(v6, v2) * (180.0 / Math.PI) - 90.0);
         result = -MathHelper.atan2(v4, v8) * (180.0 / Math.PI);

         float v11 = (float)result;
         RotationMode.update(new Rotation(v10, v11), 360.0F, 360.0F, 360.0F, 360.0F, 1, 1, false);
      }
   }

   @EventTarget
   public void onDisplay(EventReceivePacket event) {

      if (EventItemUse.player != null) {

         if (EventItemUse.world != null && this.f307 != null && this.m385()) {
            this.m384();
         }
      }
   }

   public static MaceHelper getInstance() {
      MaceHelper result = Uq.get(MaceHelper.class);

      return result;
   }

   private LivingEntity m382() {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         double v1 = (double)this.maceDistance.getValue().floatValue();
         double v3 = v1 * v1;
         double v5 = (double)this.minTargetHeight.getValue().floatValue();
         boolean v7 = EventItemUse.player.fallDistance > 1.5;
         if (AttackAura.get() != null && AttackAura.get().isEnabled() && AttackAura.target != null) {
            LivingEntity v8 = AttackAura.target;

            if (this.m383(v8, v3, v5, v7)) {
               return v8;
            }
         }

         PlayerEntity v16 = null;
         double v9 = v3;

         for (PlayerEntity v12 : EventItemUse.world.getPlayers()) {

            if (this.m383(v12, v9, v5, v7)) {
               v16 = v12;
               v9 = EventItemUse.player.squaredDistanceTo(v12);
            }
         }

         return v16;
      } else {
         return null;
      }
   }

   private boolean m381(double range) {
      if (EventItemUse.player != null && EventItemUse.world != null) {

         double v3 = range * range;

         for (PlayerEntity v6 : EventItemUse.world.getPlayers()) {
            if (v6 != EventItemUse.player
               && v6.isAlive()
               && !Client.get().friendManager().isFriend(v6.getName().getString())
               && EventItemUse.player.squaredDistanceTo(v6) < v3) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public MaceHelper() {
      this.maceDistance = new SliderSetting(this, "Mace dist.", 3.0F, 1.0F, 6.0F, 0.1F);
      this.minTargetHeight = new SliderSetting(this, "Min height above target", 0.1F, 0.0F, 2.0F, 0.1F);
      this.f307 = null;
      this.f308 = 0;
   }

   private boolean m385() {
      if (EventItemUse.player == null) {
         return false;
      } else {
         ItemStack v1 = EventItemUse.player.getMainHandStack();

         if (!v1.isEmpty()) {

            if (v1.getItem() instanceof MaceItem || v1.isOf(Items.MACE)) {
               return true;
            }
         }

         return false;
      }
   }

   
}
