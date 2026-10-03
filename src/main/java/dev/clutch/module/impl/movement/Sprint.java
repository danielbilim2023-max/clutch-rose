package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.manager.ModuleManager;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.combat.TriggerBot;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.utils.misc.Pp;
import dev.clutch.utils.render.ColorPalette;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "Sprint",
   desc = "Automatic sprint",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class Sprint extends Module {
   public int tick;

   @EventTarget
   public void onEvent(EventTick eventUpdate) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (!EventItemUse.player.isAlive()) {
            this.tick += 2;
         }

         if (this.tick != 0) {
            EventItemUse.player.setSprinting(false);
            EventItemUse.options.sprintKey.setPressed(false);
            this.tick--;
         } else if (Pp.resetSprintTick(AttackAura.target, AttackAura.get().getRanges()) && AttackAura.get().isEnabled() && AttackAura.get().typeSprint.is("Silent")) {
            EventItemUse.options.sprintKey.setPressed(false);
         } else if (Pp.resetSprintTick(AttackAura.target, AttackAura.get().getRanges()) && AttackAura.get().isEnabled() && AttackAura.get().typeSprint.is("Packet")) {
            EventItemUse.player.setSprinting(false);
            EventItemUse.options.sprintKey.setPressed(false);
         } else {
            LivingEntity result = TriggerBot.targets;
            ModuleManager temp1 = Client.get.moduleManager();

            if (Pp.resetSprintTick(result, temp1.get(TriggerBot.class).getRanges())
               && Client.get.moduleManager().get(TriggerBot.class).isEnabled()
               && Client.get.moduleManager().get(TriggerBot.class).typeSprint.is("Silent")) {
               EventItemUse.options.sprintKey.setPressed(false);
            } else if (Pp.resetSprintTick(TriggerBot.targets, Client.get.moduleManager().get(TriggerBot.class).getRanges())
               && Client.get.moduleManager().get(TriggerBot.class).isEnabled()
               && Client.get.moduleManager().get(TriggerBot.class).typeSprint.is("Packet")) {
               EventItemUse.player.setSprinting(false);
               EventItemUse.options.sprintKey.setPressed(false);
            } else {
               boolean v2 = EventItemUse.player.horizontalCollision && !EventItemUse.player.collidedSoftly;
               boolean v3 = EventItemUse.player.isSneaking() && !EventItemUse.player.isSwimming();
               if (!v2 && EventItemUse.player.forwardSpeed > 0.0F) {
                  boolean v7 = true;
               } else {
                  boolean v6 = false;
               }

               if (!v3) {
                  EventItemUse.options.sprintKey.setPressed(true);
               }
            }
         }
      }
   }

   @EventTarget
   public void onEvent(EventSync e) {

      this.tick += 4;
   }

   public static Sprint get() {

      Module result = Uq.get(Sprint.class);

      return (Sprint)result;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (EventItemUse.player != null) {
         EventItemUse.player.setSprinting(false);

         
      }
   }

   
}
