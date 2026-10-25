package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.impl.render.SwingAnimation;

/**
 * One-key pearl throw.
 *
 * <p>Pressing the bind throws an ender pearl regardless of the selected slot: a hotbar pearl is
 * selected for the throw and the old slot is restored immediately; an inventory pearl is swapped
 * into the selected slot with a container click, thrown, then swapped back. Pearls in the offhand
 * are thrown from the offhand. Nothing happens while an item cooldown is active or a screen is
 * open.</p>
 */
@ModuleAnnotation(
   name = "Key Pearl",
   category = Category.COMBAT,
   desc = "Throws a pearl on a keybind, even when you are not on the pearl slot"
)
@Environment(EnvType.CLIENT)
public class KeyPearl extends Module {
   public static KeyPearl INSTANCE;

   public final SettingVisibility activateKey = new SettingVisibility(this, "Activate Key");

   private boolean wasPressed;

   public KeyPearl() {
      super();
      INSTANCE = this;
   }

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || mc.world == null || mc.interactionManager == null) {
         this.wasPressed = false;
         return;
      }

      int key = this.activateKey.get();
      boolean pressed = key != -1 && InputUtil.isKeyPressed(mc.getWindow(), key);
      if (pressed && !this.wasPressed && mc.currentScreen == null) {
         this.throwPearl(mc);
      }
      this.wasPressed = pressed;
   }

   private void throwPearl(MinecraftClient mc) {
      ClientPlayerEntity player = mc.player;
      if (player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))) return;

      int pearl = -1;
      for (int i = 0; i < 36; i++) {
         if (player.getInventory().getStack(i).isOf(Items.ENDER_PEARL)) {
            pearl = i;
            break;
         }
      }

      if (pearl < 0) {
         if (player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
            SwingAnimation.interactItem(Hand.OFF_HAND);
         }
         return;
      }

      int selected = player.getInventory().getSelectedSlot();
      int syncId = player.playerScreenHandler.syncId;

      if (pearl < 9) {
         // Hotbar: select it for one use, then put the old slot back.
         if (pearl != selected) {
            player.getInventory().setSelectedSlot(pearl);
            mc.interactionManager.syncSelectedSlot();
         }
         SwingAnimation.interactItem(Hand.MAIN_HAND);
         if (pearl != selected) {
            player.getInventory().setSelectedSlot(selected);
            mc.interactionManager.syncSelectedSlot();
         }
         return;
      }

      // Main inventory: swap into the selected slot, throw, swap back.
      mc.interactionManager.clickSlot(syncId, pearl, selected, SlotActionType.SWAP, player);
      SwingAnimation.interactItem(Hand.MAIN_HAND);
      mc.interactionManager.clickSlot(syncId, pearl, selected, SlotActionType.SWAP, player);
   }
}
