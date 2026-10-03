package dev.clutch.module.impl.misc;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.Rotation;
import dev.clutch.manager.rotation.AngleUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.manager.rotation.RotationMode;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Auto Potion",
   desc = "Looks down and throws all needed potions at once (Strength, Speed, Fire Resistance) when missing",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AutoPotion extends Module {
   private final StopWatch f935;
   public final MultiSetting potions = new MultiSetting(
      this, "Potions", new BooleanSetting("Strength", true), new BooleanSetting("Speed", true), new BooleanSetting("Fire Resistance", true)
   );
   public final SliderSetting delay = new SliderSetting(this, "Delay", 500.0F, 100.0F, 2000.0F, 50.0F);
   private int f936;

   @Override
   protected void onDisable() {
      this.m1193();
   }

   private List<String> m1195(ItemStack stack) {
      ArrayList v2 = new ArrayList();
      PotionContentsComponent result = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);

      PotionContentsComponent v3 = result;
      if (v3 == null) {
         return v2;
      } else {
         for (StatusEffectInstance v5 : v3.getEffects()) {
            RegistryEntry v6 = v5.getEffectType();
            String v11 = this.m1196(v6);

            String v7 = v11;
            if (v7 != null && this.potions.getValue(v7) && !EventItemUse.player.hasStatusEffect(v6)) {
               v2.add(v7);
            }
         }

         return v2;
      }
   }

   private void m1193() {
      if (this.f936 != -1 && EventItemUse.player != null) {
         EventItemUse.player.getInventory().setSelectedSlot(this.f936);
         if (EventItemUse.player.networkHandler != null) {

            EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(this.f936));
         }

         this.f936 = -1;
      }
   }

   private List<Integer> m1194() {
      ArrayList v1 = new ArrayList();
      HashSet result = new HashSet();
      HashSet v2 = result;

      for (int v3 = 0; v3 <= 8; v3++) {
         ItemStack v4 = EventItemUse.player.getInventory().getStack(v3);
         if (v4.getItem() == Items.SPLASH_POTION) {
            List<String> v5 = this.m1195(v4);
            if (!v5.isEmpty()) {
               boolean v6 = false;

               for (String v8 : v5) {

                  if (!v2.contains(v8)) {
                     v6 = true;
                     break;
                  }
               }

               if (v6) {
                  v1.add(v3);
                  v2.addAll(v5);
               }
            }
         }
      }

      return v1;
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.interactionManager != null && EventItemUse.player.networkHandler != null) {
         if (EventItemUse.currentScreen == null && !EventItemUse.player.isUsingItem()) {
            List<Integer> v2 = this.m1194();
            if (v2.isEmpty()) {
               this.m1193();
            } else {
               RotationMode.update(new Rotation(EventItemUse.player.getYaw(), 90.0F), 180.0F, 180.0F, 2, 90);

               if (!(EventItemUse.player.getPitch() < 88.0F)) {
                  if (this.f935.isReached((long)this.delay.getValue().floatValue())) {
                     this.f936 = EventItemUse.player.getInventory().getSelectedSlot();

                     for (int v4 : v2) {
                        EventItemUse.player.getInventory().setSelectedSlot(v4);
                        EventItemUse.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(v4));
                        EventItemUse.interactionManager.interactItem(EventItemUse.player, Hand.MAIN_HAND);
                        EventItemUse.player.swingHand(Hand.MAIN_HAND);
                     }

                     this.m1193();
                     this.f935.reset();
                  }
               }
            }
         }
      }
   }

   private String m1196(RegistryEntry<StatusEffect> type) {
      if (type.value() == StatusEffects.STRENGTH.value()) {
         return "Strength";
      } else {
         Object result = type.value();

         if (result == StatusEffects.SPEED.value()) {
            return "Speed";
         } else {
            result = type.value();

            return result == StatusEffects.FIRE_RESISTANCE.value() ? "Fire Resistance" : null;
         }
      }
   }

   public AutoPotion() {
      this.f935 = new StopWatch();
      this.f936 = -1;
   }

   
}
