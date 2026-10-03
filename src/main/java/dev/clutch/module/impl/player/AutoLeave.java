package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.BlockUtil;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.command.Command;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Auto Leave",
   desc = "Made by Akar, so it may be unstable",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class AutoLeave extends Module {
   private final BlockUtil f583;
   private long f588;
   public final SliderSetting playerRange;
   public final BooleanSetting onPlayerNearby;
   private boolean f584;
   public final BooleanSetting onPvpEnd;
   private static final long POST_LEAVE_COOLDOWN = 10000L;
   private boolean f585;
   private boolean f586;
   private int f587;
   private static final long ANTI_SPAM_DELAY = 5000L;
   private final BlockUtil f582;
   public final ModeSetting leaveMode = new ModeSetting(this, "Command", "/hub", "/spawn", "/darena");

   public static AutoLeave get() {
      Module result = Uq.get(AutoLeave.class);

      return (AutoLeave)result;
   }

   private void m554(String reason) {
      this.f582.reset();
      this.f588 = System.currentTimeMillis();
      String v2 = this.leaveMode.getValue();
      ChatUtil.addChatMessage("§e[AutoLeave] §c" + reason + " §7→ §a" + v2);
      byte v4 = -1;
      switch (v2.hashCode()) {
         case 1503846:
            if (v2.equals("/hub")) {

               v4 = 0;
            }
            break;
         case 1455208620:
            if (v2.equals("/spawn")) {
               v4 = 1;
            }
            break;
         case 1718993426:
            if (v2.equals("/darena")) {
               v4 = 2;
            }
      }

      switch (v4) {
         case 0:
            EventItemUse.player.networkHandler.sendChatCommand("hub");
            this.f586 = true;
            break;
         case 1:
            EventItemUse.player.networkHandler.sendChatCommand("spawn");
            this.f586 = true;
            break;
         case 2:
            EventItemUse.player.networkHandler.sendChatCommand("darena");
            this.f584 = true;
            this.f583.reset();
            this.f587 = 0;
      }
   }

   public AutoLeave() {
      this.onPlayerNearby = new BooleanSetting(this, "Nearby player", true);
      this.playerRange = new SliderSetting(this, "Player distance", 20.0F, 10.0F, 50.0F, 1.0F);
      this.onPvpEnd = new BooleanSetting(this, "PvP ended", false);
      this.f582 = new BlockUtil();
      this.f583 = new BlockUtil();
      this.f584 = false;
      this.f585 = false;
      this.f586 = false;
      this.f587 = 0;
      this.f588 = 0L;
   }

   @EventTarget
   public void onTick(EventRenderModel e) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (this.f586 && !this.leaveMode.is("/darena")) {

            double v2 = Math.abs(EventItemUse.player.getX());
            double v4 = Math.abs(EventItemUse.player.getZ());
            if (v2 <= 5.0 && v4 <= 5.0) {
               ChatUtil.addChatMessage(
                  "§e[AutoLeave] §aTeleport successful, disabling."
               );
               this.f586 = false;
               this.setEnabled(false);
               return;
            }
         }

         if (this.f584) {
            this.f587++;
            if (EventItemUse.currentScreen instanceof GenericContainerScreen v16) {
               GenericContainerScreenHandler v18 = (GenericContainerScreenHandler)v16.getScreenHandler();
               int v21 = v18.getRows() * (9);

               for (int v22 = 0; v22 < v21; v22++) {
                  Slot v23 = v18.getSlot(v22);
                  if (v23.hasStack() && v23.getStack().getItem() == Items.PUFFERFISH) {
                     EventItemUse.interactionManager.clickSlot(v18.syncId, v22, 0, SlotActionType.PICKUP, EventItemUse.player);
                     this.f584 = false;

                     this.f587 = 0;
                     return;
                  }
               }

               if (this.f587 > 40) {
                  this.f584 = false;
                  this.f587 = 0;
               }
            } else if (this.f587 > 60) {
               this.f584 = false;
               this.f587 = 0;
            }
         } else if (System.currentTimeMillis() - this.f588 >= -2621919982449437879L + 2621919982449447879L) {
            boolean result = this.f582.hasTimePassed(1326106560086948074L + -1326106560086943074L);

            if (result) {
               boolean v15 = false;
               String v3 = "";
               if (this.onPlayerNearby.getValue()) {
                  float v19 = this.playerRange.getValue();

                  for (PlayerEntity v6 : EventItemUse.world.getPlayers()) {
                     if (v6 != EventItemUse.player && v6.isAlive()) {
                        double v7 = (double)EventItemUse.player.distanceTo(v6);
                        if (v7 <= (double)v19) {
                           v15 = true;
                           String v24 = v6.getName().getString();
                           int v9 = (int)v7;
                           String v10 = v24;
                           v3 = "Player " + v10 + " nearby (" + v9 + "m)";
                           break;
                        }
                     }
                  }
               }

               if (!v15 && this.onPvpEnd.getValue()) {
                  try {
                     ElytraHelper v20 = Uq.get(ElytraHelper.class);
                     if (v20 != null && v20.isEnabled() && v20.isPvpJustEnded()) {
                        v15 = true;
                        v3 = "PvP ended";
                        v20.clearPvpEnded();
                     }
                  } catch (Exception v14) {
                  }
               }

               if (v15) {
                  this.m554(v3);
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.f584 = false;
      this.f587 = 0;
      this.f585 = false;
      this.f586 = false;

      super.onDisable();
   }

   
}
