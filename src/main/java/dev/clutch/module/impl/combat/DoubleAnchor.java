package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.util.InputUtil;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.utils.MathUtil;

/**
 * Double Anchor — places two respawn anchors and charges/detonates them in sequence.
 *
 * <p>Press the bind while looking at a block: it switches to a respawn anchor, places and
 * charges it, then places and charges a second one, swaps to the configured totem slot and
 * detonates. Works only with a block under the crosshair and requires both a respawn anchor
 * and glowstone in the hotbar.</p>
 */
@ModuleAnnotation(name = "Double Anchor", category = Category.COMBAT, desc = "Automatically places 2 anchors")
@Environment(EnvType.CLIENT)
public class DoubleAnchor extends Module {
   private static final int DEFAULT_KEY = 71;

   public static DoubleAnchor INSTANCE;

   public final SliderSetting switchDelay = new SliderSetting(this, "Switch Delay", 0.0F, 0.0F, 20.0F, 1.0F);
   public final SliderSetting totemSlot = new SliderSetting(this, "Totem Slot", 1.0F, 1.0F, 9.0F, 1.0F);
   public final SettingVisibility activateKey = new SettingVisibility(this, "Activate Key", DEFAULT_KEY);

   private int delayCounter;
   private int step;
   private boolean anchoring;

   public DoubleAnchor() {
      super();
      INSTANCE = this;
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.currentScreen != null || EventItemUse.player == null) return;
      if (!this.anchoring && !this.checkActivationKey()) return;
      if (!this.hasRequiredItems()) return;

      HitResult target = EventItemUse.crosshairTarget;
      if (!(target instanceof BlockHitResult hit) || EventItemUse.world == null
         || EventItemUse.world.getBlockState(hit.getBlockPos()).isAir()) {
         this.anchoring = false;
         this.resetState();
         return;
      }

      if (this.delayCounter < Math.round(this.switchDelay.getValue())) {
         this.delayCounter++;
         return;
      }

      switch (this.step) {
         case 0 -> this.selectItem(Items.RESPAWN_ANCHOR);
         case 1 -> this.interact(hit);
         case 2 -> this.selectItem(Items.GLOWSTONE);
         case 3 -> this.interact(hit);
         case 4 -> this.selectItem(Items.RESPAWN_ANCHOR);
         case 5 -> {
            this.interact(hit);
            this.interact(hit);
         }
         case 6 -> this.selectItem(Items.GLOWSTONE);
         case 7 -> this.interact(hit);
         case 8 -> this.selectSlot(Math.round(this.totemSlot.getValue()) - 1);
         case 9 -> this.interact(hit);
         default -> {
            this.anchoring = false;
            this.step = 0;
            this.resetState();
            return;
         }
      }

      this.step++;
   }

   private boolean hasRequiredItems() {
      boolean anchor = false;
      boolean glowstone = false;
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = EventItemUse.player.getInventory().getStack(slot);
         if (stack.getItem() == Items.RESPAWN_ANCHOR) anchor = true;
         if (stack.getItem() == Items.GLOWSTONE) glowstone = true;
      }
      return anchor && glowstone;
   }

   private boolean checkActivationKey() {
      int key = this.activateKey.get();
      if (key != -1 && InputUtil.isKeyPressed(EventItemUse.getWindow(), key)) {
         this.anchoring = true;
         return true;
      }
      this.resetState();
      return false;
   }

   private void selectItem(Item item) {
      int slot = MathUtil.getItemInHotBar(item);
      if (slot >= 0) {
         this.selectSlot(slot);
      }
   }

   private void selectSlot(int slot) {
      if (EventItemUse.player == null || slot < 0 || slot > 8) return;
      if (EventItemUse.player.getInventory().getSelectedSlot() == slot) return;
      EventItemUse.player.getInventory().setSelectedSlot(slot);
      if (EventItemUse.getNetworkHandler() != null) {
         EventItemUse.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(slot));
      }
   }

   private void interact(BlockHitResult hit) {
      if (EventItemUse.interactionManager == null || EventItemUse.player == null) return;
      EventItemUse.interactionManager.interactBlock(EventItemUse.player, Hand.MAIN_HAND, hit);
      EventItemUse.player.swingHand(Hand.MAIN_HAND);
   }

   private void resetState() {
      this.delayCounter = 0;
   }

   public boolean isAnchoringActive() {
      return this.anchoring;
   }
}
