package dev.clutch.module.impl.combat;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "Anti Bot",
   desc = "Prevents Attack Aura from hitting bots",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class AntiBot extends Module {
   private final List<PlayerEntity> f240 = new ArrayList<>();

   public boolean isBot(LivingEntity entity) {
      if (entity instanceof PlayerEntity v2 && this.f240.contains(v2)) {

         return true;
      }

      return false;
   }

   public static AntiBot getInstance() {
      AntiBot result = Uq.get(AntiBot.class);

      return result;
   }

   public boolean isBot(Entity entity) {
      if (entity instanceof PlayerEntity v2) {

         boolean result = this.f240.contains(v2);
         if (result) {
            return true;
         }
      }

      return false;
   }

   private void m263() {
      if (EventItemUse.player != null && EventItemUse.world != null) {

         for (PlayerEntity v2 : EventItemUse.world.getPlayers()) {
            if (v2 != null && v2 != EventItemUse.player) {
               boolean v3 = false;
               boolean v4 = false;
               boolean v5 = false;
               boolean v6 = v2.getOffHandStack().getItem() == Items.AIR;
               boolean v7 = v2.getEquippedStack(EquipmentSlot.FEET).getItem() == Items.LEATHER_BOOTS
                  || v2.getEquippedStack(EquipmentSlot.FEET).getItem() == Items.IRON_BOOTS
                  || v2.getEquippedStack(EquipmentSlot.LEGS).getItem() == Items.LEATHER_LEGGINGS
                  || v2.getEquippedStack(EquipmentSlot.LEGS).getItem() == Items.IRON_LEGGINGS
                  || v2.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.LEATHER_CHESTPLATE
                  || v2.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.IRON_CHESTPLATE
                  || v2.getEquippedStack(EquipmentSlot.HEAD).getItem() == Items.LEATHER_HELMET
                  || v2.getEquippedStack(EquipmentSlot.HEAD).getItem() == Items.IRON_HELMET;
               boolean v8 = v2.getMainHandStack().getItem() != Items.AIR;
               boolean v9 = v2.getHungerManager().getFoodLevel() == 20;

               for (EquipmentSlot v13 : new EquipmentSlot[]{
                  EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD
               }) {
                  ItemStack v14 = v2.getEquippedStack(v13);
                  if (!v3 && v14.getItem() != Items.AIR) {
                     v3 = true;
                  }

                  if (!v4 && v14.isEnchantable()) {
                     v4 = true;
                  }

                  if (!v5 && !v14.isDamaged()) {
                     v5 = true;
                  }
               }

               if (!v3 || !v4 || !v5 || !v6 || !v7 || !v8 || !v9) {
                  this.f240.remove(v2);
               } else if (!this.f240.contains(v2)) {
                  this.f240.add(v2);
               }
            }
         }
      }
   }

   public boolean checkBot(Entity entity) {

      return this.isBot(entity);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.f240.clear();
   }

   @Override
   public void onEnable() {

      super.onEnable();
      this.f240.clear();
   }

   @EventTarget
   public void onTick(EventTick event) {

   }

   
}
