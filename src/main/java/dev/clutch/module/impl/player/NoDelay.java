package dev.clutch.module.impl.player;

import java.lang.reflect.Field;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "No Delay",
   category = Category.PLAYER,
   desc = "Removes delays"
)
@Environment(EnvType.CLIENT)
public class NoDelay extends Module {
   public BooleanSetting expBottle;
   public BooleanSetting jump = new BooleanSetting(this, "Jump", true);

   public static NoDelay get() {
      Module result = Uq.get(NoDelay.class);

      return (NoDelay)result;
   }

   private void m628() {
      try {
         Field v1 = MinecraftClient.class.getDeclaredField("itemUseCooldown");
         v1.setAccessible(true);
         v1.setInt(EventItemUse, 0);
      } catch (Exception v6) {
         try {
            Field v2 = MinecraftClient.class.getDeclaredField("field_1752");
            v2.setAccessible(true);

            v2.setInt(EventItemUse, 0);
         } catch (Exception v5) {
         }
      }
   }

   @EventTarget
   private void onUpdate(EventTick event) {
      if (EventItemUse.player != null) {

         Boolean result = this.expBottle.getValue();

         if (result && EventItemUse.player.getMainHandStack().getItem() == Items.EXPERIENCE_BOTTLE) {
            ItemCooldownManager v5 = EventItemUse.player.getItemCooldownManager();

            v5.remove(Registries.ITEM.getId(Items.EXPERIENCE_BOTTLE));
            this.m628();
         }
      }
   }

   public NoDelay() {
      this.expBottle = new BooleanSetting(this, "XP bottle", true);
   }

   
}
