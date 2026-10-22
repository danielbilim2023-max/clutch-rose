package dev.clutch.module.impl.donut;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.InputUtil;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.StringSetting;

/**
 * One-key home reset: {@code /delhome <home>} -> {@code /sethome <home>} -> {@code /rtp}
 * -> {@code /home <home>}.
 *
 * <p>Commands are 500 ms apart so the server never reads the burst as spam. {@code /home}
 * is sent twice because {@code /rtp} can still be settling when the first send lands and
 * the server drops it.</p>
 */
@ModuleAnnotation(name = "Auto Home Method", category = Category.PLAYER, desc = "Deletes, resets, rtps and returns to a home on one key")
@Environment(EnvType.CLIENT)
public class AutoHomeMethod extends Module {
   /** 500 ms (10 ticks) between every command so the server never sees it as spam. */
   private static final int[] AT = {0, 10, 20, 30, 40};
   private static final int END = 42;

   public static AutoHomeMethod INSTANCE;

   public final SettingVisibility activateKey = new SettingVisibility(this, "Activate Key");
   public final StringSetting home = new StringSetting(this, "Home", "1");

   private boolean wasPressed;
   private int step = -1;

   public AutoHomeMethod() {
      super();
      INSTANCE = this;
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null) return;

      int key = this.activateKey.get();
      boolean pressed = key != -1 && InputUtil.isKeyPressed(EventItemUse.getWindow(), key);
      if (pressed && !this.wasPressed && EventItemUse.currentScreen == null) {
         this.step = 0;
      }
      this.wasPressed = pressed;
      if (this.step < 0) return;

      String name = this.home.getValue() == null ? "" : this.home.getValue().trim();
      if (name.isEmpty()) {
         this.step = -1;
         return;
      }

      ClientPlayNetworkHandler network = EventItemUse.getNetworkHandler();
      if (this.step == AT[0]) {
         if (network != null) network.sendChatCommand("delhome " + name);
      } else if (this.step == AT[1]) {
         if (network != null) network.sendChatCommand("sethome " + name);
      } else if (this.step == AT[2]) {
         if (network != null) network.sendChatCommand("rtp");
      } else if (this.step == AT[3]) {
         if (network != null) network.sendChatCommand("home " + name);
      } else if (this.step == AT[4]) {
         // Retry: /rtp may still be resolving when the first /home lands.
         if (network != null) network.sendChatCommand("home " + name);
      } else if (this.step >= END) {
         this.step = -1;
         return;
      }

      this.step++;
   }
}