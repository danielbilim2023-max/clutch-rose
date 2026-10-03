package dev.clutch.module.impl.movement;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CraftRequestC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.combat.sg;
import dev.clutch.module.impl.combat.tg;
import dev.clutch.screen.ClickGuiScreen;
import dev.clutch.module.impl.misc.ReportHelper;
import dev.clutch.event.impl.EventSound;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Inventory Move",
   desc = "Lets you move while the inventory is open",
   category = Category.MOVEMENT
)
@Environment(EnvType.CLIENT)
public class InventoryMove extends Module {
   private boolean f634;
   private long f631;
   private int f632;
   private final Set<Packet<?>> f627;
   public final ModeSetting mode = new ModeSetting(this, "Type", "FunTime", "Vanilla");
   private boolean f630;
   public boolean stop;
   private final StopWatch f629;
   private boolean f633;
   private final Queue<ClickSlotC2SPacket> f628;
   public int ticksPostOnStop;
   private final List<Packet<?>> f626 = new ArrayList<>();

   private void m622(SlotActionType actionType) {
      int temp1 = this.m623(actionType == null ? SlotActionType.PICKUP : actionType);

      this.f632 = temp1 + 1;
   }

   public boolean isMoving() {
      if (EventItemUse.player == null) {

         return false;
      } else {
         if (EventItemUse.player.input.getMovementInput().y == 0.0F) {

            if (EventItemUse.player.input.getMovementInput().x == 0.0F) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean m621() {
      if (!this.isMoving()) {
         boolean result = EventItemUse.options.jumpKey.isPressed();

         if (!result && !this.f633) {

            return false;
         }
      }

      return true;
   }

   @EventTarget
   public void onClose(EventSound e) {
      if (!ReportHelper.isAutoListActive()) {
         if (EventItemUse.currentScreen instanceof InventoryScreen || EventItemUse.currentScreen instanceof GenericContainerScreen) {
            if (this.mode.is("FunTime")) {
               e.cancel();
               this.f629.reset();
               this.f631 = System.currentTimeMillis() + 2216553848686161437L + -2216553848686161377L;
               this.f630 = true;
            }

            if (this.mode.is("FunTime_2")) {

               e.cancel();
               this.f629.reset();

               this.f631 = System.currentTimeMillis() + -3028294037087761318L + 3028294037087761368L;
               this.f630 = true;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.m624();
      this.f628.clear();

      this.ticksPostOnStop = 1;
   }

   private void m618() {
      KeyBinding[] v1 = new KeyBinding[]{
         EventItemUse.options.forwardKey, EventItemUse.options.backKey, EventItemUse.options.leftKey, EventItemUse.options.rightKey, EventItemUse.options.jumpKey
      };
      if (ReportHelper.isAutoListActive()) {
         this.m620(false);
      } else if (!this.f629.isReached(1203825523525612491L + -1203825523525612431L)) {
         this.m620(false);
      } else if (this.mode.is("FunTime_2") && this.f633) {
         this.m620(false);
      } else {
         if (!(EventItemUse.currentScreen instanceof ChatScreen)
            && (
               EventItemUse.currentScreen instanceof InventoryScreen
                  || EventItemUse.currentScreen instanceof tg
                  || EventItemUse.currentScreen instanceof ClickGuiScreen && !ClickGuiScreen.searchActive
                  || EventItemUse.currentScreen instanceof sg
                  || EventItemUse.currentScreen instanceof GenericContainerScreen
            )) {
            this.m619(v1);
         }
      }
   }

   private void m619(KeyBinding[] keyBindings) {
      for (KeyBinding v5 : keyBindings) {
         int result = v5.getDefaultKey().getCode();

         int v6 = result;
         boolean v7 = InputUtil.isKeyPressed(EventItemUse.getWindow(), v6);
         v5.setPressed(v7);
      }
   }

   private int m623(SlotActionType actionType) {

      return 1;
   }

   @Override
   public void onDisable() {
      this.stop = false;
      this.f630 = false;
      this.m624();
      this.ticksPostOnStop = 1;

      this.f626.clear();
      this.f628.clear();
      this.f627.clear();

      super.onDisable();
   }

   private void m624() {
      if (!this.f628.isEmpty()) {
         while (!this.f628.isEmpty()) {
            ClickSlotC2SPacket v1 = this.f628.poll();
            if (v1 != null) {
               this.f627.add(v1);
               ClientPlayNetworkHandler result = EventItemUse.getNetworkHandler();

               result.getConnection().send(v1, null);
            }
         }

         this.ticksPostOnStop = 0;
      }
   }

   private void m620(boolean state) {
      KeyBinding[] v2 = new KeyBinding[]{
         EventItemUse.options.forwardKey, EventItemUse.options.backKey, EventItemUse.options.leftKey, EventItemUse.options.rightKey, EventItemUse.options.jumpKey
      };

      for (KeyBinding v6 : v2) {
         boolean v7 = state && InputUtil.isKeyPressed(EventItemUse.getWindow(), v6.getDefaultKey().getCode());
         v6.setPressed(v7);
      }
   }

   public InventoryMove() {
      this.f627 = new HashSet<>();
      this.f628 = new LinkedList<>();
      this.f629 = new StopWatch();
      this.stop = false;
      this.f630 = false;
      this.f631 = 0L;
      this.ticksPostOnStop = 1;
   }

   @EventTarget
   public void onPacket(EventStep e) {
      if (!(e.getPacket() instanceof CraftRequestC2SPacket)) {
         if (!ReportHelper.isAutoListActive()) {
            if (e.getPacket() instanceof CloseScreenS2CPacket) {
               if (this.mode.is("FunTime_2")) {
                  e.cancel();
               }
            } else {
               Packet v3 = e.getPacket();
               boolean result = v3 instanceof ClickSlotC2SPacket;

               if (result) {
                  ClickSlotC2SPacket v2 = (ClickSlotC2SPacket)v3;
                  if (this.f627.contains(v2)) {
                     this.f627.remove(v2);
                  } else {
                     boolean v5 = EventItemUse.currentScreen instanceof InventoryScreen || EventItemUse.currentScreen instanceof GenericContainerScreen;
                     if (e.isSend() && v5) {
                        if (this.mode.is("FunTime_2") && this.m621() && v2.slot() != -1) {
                           this.m622(v2.actionType());
                           if (!this.f633) {
                              if (!this.f628.contains(v2)) {
                                 this.f628.add(v2);
                              }

                              this.ticksPostOnStop = 0;
                              e.cancel();
                           }
                        }

                        if (this.mode.is("FunTime") && (this.isMoving() || EventItemUse.options.jumpKey.isPressed())) {
                           this.f626.add(v2);
                           e.cancel();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null) {
         if (this.mode.is("Vanilla") && !ReportHelper.isAutoListActive()) {
            KeyBinding[] v2 = new KeyBinding[]{
               EventItemUse.options.forwardKey, EventItemUse.options.backKey, EventItemUse.options.leftKey, EventItemUse.options.rightKey, EventItemUse.options.jumpKey
            };
            label81:
            if (!(EventItemUse.currentScreen instanceof ChatScreen)) {
               if (!(EventItemUse.currentScreen instanceof InventoryScreen) && !(EventItemUse.currentScreen instanceof tg)) {

                  if ((!(EventItemUse.currentScreen instanceof ClickGuiScreen) || ClickGuiScreen.searchActive)
                     && !(EventItemUse.currentScreen instanceof sg)
                     && !(EventItemUse.currentScreen instanceof GenericContainerScreen)) {
                     break label81;
                  }
               }

               this.m619(v2);
            }
         }

         if (this.mode.is("FunTime_2")) {
            if (this.f634 && this.f633 && this.f632 > 0) {
               this.m624();
            }

            this.f634 = this.f633;
            if (this.f632 > 0) {
               this.f632--;
            }

            this.f633 = this.f632 > 0;
            this.ticksPostOnStop++;
            if (this.f633) {
               this.ticksPostOnStop = 0;
            }
         }

         if (this.f630 && System.currentTimeMillis() >= this.f631) {
            this.f630 = false;

            for (Packet v7 : this.f626) {
               this.f627.add(v7);
               EventItemUse.getNetworkHandler().getConnection().send(v7, null);
            }

            this.f626.clear();
            if (EventItemUse.player != null) {
               EventItemUse.execute(() -> {
                  if (EventItemUse.player != null) {
                     this.m620(true);
                     EventItemUse.player.closeHandledScreen();
                     
                  }
               });
            }
         }

         this.m618();
      }
   }

   
}
