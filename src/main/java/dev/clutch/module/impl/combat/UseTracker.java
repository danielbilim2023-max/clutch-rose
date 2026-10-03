package dev.clutch.module.impl.combat;

import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.IInstanceAccess;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Oq;
import dev.clutch.event.Event;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Use Tracker",
   desc = "Target heal cooldowns and buffs",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class UseTracker extends Module {
   private boolean f360;
   public final SliderSetting forget;
   public final MultiSetting items;
   public final MultiSetting buffs;
   public final BooleanSetting notifications;
   private UUID f357;
   private long f359;
   private String f358;

   public PlayerEntity getTargetPlayer() {
      PlayerEntity result;
      if (this.f357 != null && EventItemUse.world != null) {

         result = EventItemUse.world.getPlayerByUuid(this.f357);
      } else {
         result = null;
      }

      return result;
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      this.onDisable();

      IInstanceAccess.clear();
   }

   public static UseTracker getInstance() {

      return Uq.get(UseTracker.class);
   }

   @Override
   protected void onDisable() {
      this.f357 = null;

      this.f358 = null;
      this.f359 = 0L;
      this.f360 = false;
   }

   public boolean hasTarget() {
      if (this.isEnabled() && this.f357 != null) {

         if (System.currentTimeMillis() - this.f359 < (long)(this.forget.getValue() * 1000.0F)) {
            return true;
         }
      }

      return false;
   }

   public String getTargetName() {
      String result;
      if (this.f358 == null) {
         result = "";
         
      } else {
         result = this.f358;
         
      }

      return result;
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      IInstanceAccess.tick(event);
      if (EventItemUse.player != null && EventItemUse.world != null) {
         boolean v2 = EventItemUse.player.hasStatusEffect(StatusEffects.NAUSEA);
         if (v2 && !this.f360 && this.hasTarget()) {
            PlayerEntity v3 = this.getTargetPlayer();
            if (v3 != null) {
               IInstanceAccess.trigger(v3, IInstanceAccess.Hr.NAUSEA);
            }
         }

         this.f360 = v2;
      }
   }

   public UUID getTargetUuid() {

      return this.f357;
   }

   public int remaining(IInstanceAccess.Hr item) {
      if (!this.items.getValue(item.label)) {

         return 0;
      } else {

         return IInstanceAccess.remaining(this.f357, item);
      }
   }

   @EventTarget
   public void onAttack(Event event) {
      if (event.getTarget() instanceof PlayerEntity v2) {

         if (v2 != EventItemUse.player) {
            this.f357 = v2.getUuid();
            this.f358 = v2.getName().getString();
            this.f359 = System.currentTimeMillis();
            return;
         }
      }
   }

   public UseTracker() {
      BooleanSetting[] temp5 = new BooleanSetting[7];
      temp5[0] = new BooleanSetting(IInstanceAccess.Hr.NOTCH.label, true);
      temp5[1] = new BooleanSetting(IInstanceAccess.Hr.GAPPLE.label, true);
      temp5[2] = new BooleanSetting(IInstanceAccess.Hr.HEAL.label, true);
      temp5[3] = new BooleanSetting(IInstanceAccess.Hr.NAUSEA.label, true);
      temp5[4] = new BooleanSetting(IInstanceAccess.Hr.CHORUS.label, true);
      temp5[5] = new BooleanSetting(IInstanceAccess.Hr.KELP.label, false);
      temp5[6] = new BooleanSetting(IInstanceAccess.Hr.SCRAP.label, false);
      this.items = new MultiSetting(this, "Items", temp5);
      temp5 = new BooleanSetting[6];
      temp5[0] = new BooleanSetting(IInstanceAccess.Gr.STRENGTH.label, true);
      temp5[1] = new BooleanSetting(IInstanceAccess.Gr.SPEED.label, true);
      temp5[2] = new BooleanSetting(IInstanceAccess.Gr.RESISTANCE.label, true);
      temp5[3] = new BooleanSetting(IInstanceAccess.Gr.REGENERATION.label, true);
      temp5[4] = new BooleanSetting(IInstanceAccess.Gr.FIRE_RESISTANCE.label, true);
      temp5[5] = new BooleanSetting(IInstanceAccess.Gr.ABSORPTION.label, true);
      this.buffs = new MultiSetting(this, "Target buffs", temp5);
      this.notifications = new BooleanSetting(this, "Notifications", true);
      this.forget = new SliderSetting(this, "Forget target, sec", 60.0F, 10.0F, 300.0F, 10.0F);
      IInstanceAccess.listen(this::m441);
   }

   private void m441(PlayerEntity player, IInstanceAccess.Hr item) {
      boolean result = this.isEnabled();

      if (result) {
         if (this.notifications.getValue()) {
            if (!player.getUuid().equals(this.f357)) {
               return;
            }

            if (!this.items.getValue(item.label)) {
               return;
            }

            String v9 = player.getName().getString();

            String v3 = item.label;
            String v4 = v9;
            Oq.send(v4 + " — " + v3, Oq.Qq.INFO, new ItemStack(item.icon));
            return;
         }

         
      }
   }

   
}
