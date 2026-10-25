package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.SliderSetting;

/**
 * Totem helper with two independent modes.
 *
 * <ul>
 *    <li><b>Slot</b> — a staging macro: silently swaps a totem into the chosen hotbar slot and
 *        stops there. It never equips; you press F yourself.</li>
 *    <li><b>Direct</b> — opens the player inventory, performs the F swap on the totem slot, then
 *        closes it.</li>
 * </ul>
 *
 * <p>Slot mode keeps the chosen slot stocked: once you press F and the slot empties, the macro
 * stages the next totem. Direct mode only closes the inventory screen it opened itself.</p>
 */
@ModuleAnnotation(
   name = "Auto Invisible Totem",
   category = Category.COMBAT,
   desc = "Stages a totem in a hotbar slot, or opens the inventory and equips it for you"
)
@Environment(EnvType.CLIENT)
public class AutoInvisibleTotem extends Module {
   public static AutoInvisibleTotem INSTANCE;

   public final ModeSetting mode = new ModeSetting(this, "Mode", "Direct", "Slot");
   public final SliderSetting targetSlot = new SliderSetting(this, "Target Slot", 9.0F, 1.0F, 9.0F, 1.0F)
      .setVisible(() -> this.mode.is("Slot"));
   public final SliderSetting guiDelay = new SliderSetting(this, "GUI Delay", 100.0F, 10.0F, 500.0F, 10.0F)
      .setVisible(() -> this.mode.is("Direct"));
   public final SliderSetting retryDelay = new SliderSetting(this, "Retry Delay", 150.0F, 0.0F, 2000.0F, 10.0F);
   public final BooleanSetting debug = new BooleanSetting(this, "Debug", false);

   private static final int OFFHAND_BUTTON = 40;
   private static final int PLAYER_INVENTORY_SIZE = 36;

   private static final int GUI_IDLE = 0;
   private static final int GUI_OPENED = 1;
   private static final int GUI_CLOSING = 2;

   private long nextActionAt;
   private int guiPhase = GUI_IDLE;
   private int guiSlot = -1;
   private boolean guiOwned;

   public AutoInvisibleTotem() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.reset();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.closeOwnedScreen(EventItemUse);
      this.reset();
   }

   @EventTarget
   public void onTick(EventTick event) {
      MinecraftClient mc = EventItemUse;
      if (mc.player == null || mc.world == null || mc.interactionManager == null || !mc.player.isAlive()) {
         this.closeOwnedScreen(mc);
         this.reset();
         return;
      }

      long now = System.currentTimeMillis();
      if (this.mode.is("Direct")) {
         this.tickGui(mc, now);
      } else {
         this.tickSlot(mc, now);
      }
   }

   // --- Slot: stage only, never equip ---------------------------------------

   private void tickSlot(MinecraftClient mc, long now) {
      if (mc.currentScreen != null) return;

      int hotbar = this.targetHotbar();
      if (this.isTotem(mc.player.getInventory().getStack(hotbar))) {
         // Already staged (or the player just pressed F and it is back): nothing to do.
         this.nextActionAt = 0L;
         return;
      }
      if (now < this.nextActionAt) return;

      int from = this.findTotemSlot(mc, hotbar);
      if (from < 0) {
         this.nextActionAt = now + this.retryDelayMs();
         return;
      }

      this.debug(mc, "stage slot " + from + " -> hotbar " + (hotbar + 1));
      this.click(mc, this.screenSlot(from), hotbar, SlotActionType.SWAP);
      this.nextActionAt = now + this.retryDelayMs();
   }

   // --- Direct: open inventory, press F, close ------------------------------

   private void tickGui(MinecraftClient mc, long now) {
      if (this.guiPhase == GUI_IDLE) {
         if (this.isTotem(mc.player.getOffHandStack())) {
            this.nextActionAt = 0L;
            return;
         }
         if (mc.currentScreen != null) return;
         if (now < this.nextActionAt) return;

         int slot = this.findTotemSlot(mc, -1);
         if (slot < 0) {
            this.nextActionAt = now + this.retryDelayMs();
            return;
         }

         this.guiSlot = slot;
         this.guiOwned = true;
         this.debug(mc, "open inventory for slot " + slot);
         mc.setScreen(new InventoryScreen(mc.player));
         this.guiPhase = GUI_OPENED;
         this.nextActionAt = now + this.guiDelayMs();
         return;
      }

      if (this.guiPhase == GUI_OPENED) {
         if (now < this.nextActionAt) return;
         if (!(mc.currentScreen instanceof InventoryScreen)) {
            this.debug(mc, "abort: inventory closed by player");
            this.resetGui();
            this.nextActionAt = now + this.retryDelayMs();
            return;
         }

         int slot = this.guiSlot;
         this.guiSlot = -1;
         this.guiPhase = GUI_CLOSING;
         this.nextActionAt = now + 50L;

         if (slot < 0 || !this.isTotem(mc.player.getInventory().getStack(slot))) {
            this.debug(mc, "abort: totem vanished before F");
            return;
         }

         this.debug(mc, "press F on slot " + slot);
         this.click(mc, this.screenSlot(slot), OFFHAND_BUTTON, SlotActionType.SWAP);
         return;
      }

      // GUI_CLOSING
      if (now < this.nextActionAt) return;
      this.debug(mc, "close inventory");
      this.closeOwnedScreen(mc);
      this.resetGui();
      this.nextActionAt = now + this.retryDelayMs();
   }

   // --- helpers -------------------------------------------------------------

   /** Finds a totem in the player inventory (hotbar first), skipping {@code skip}. */
   private int findTotemSlot(MinecraftClient mc, int skip) {
      for (int i = 0; i < PLAYER_INVENTORY_SIZE; i++) {
         if (i != skip && this.isTotem(mc.player.getInventory().getStack(i))) {
            return i;
         }
      }
      return -1;
   }

   private boolean isTotem(ItemStack stack) {
      return stack != null && !stack.isEmpty() && stack.getItem() == Items.TOTEM_OF_UNDYING;
   }

   private int screenSlot(int inventoryIndex) {
      // PlayerScreenHandler: 36..44 = hotbar, 9..35 = main inventory.
      return inventoryIndex < 9 ? inventoryIndex + 36 : inventoryIndex;
   }

   private int targetHotbar() {
      return Math.max(0, Math.min(8, Math.round(this.targetSlot.getValue()) - 1));
   }

   private void click(MinecraftClient mc, int slot, int button, SlotActionType action) {
      mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, slot, button, action, mc.player);
   }

   private void closeOwnedScreen(MinecraftClient mc) {
      if (this.guiOwned && mc.currentScreen instanceof InventoryScreen) {
         mc.setScreen(null);
      }
      this.guiOwned = false;
   }

   private void debug(MinecraftClient mc, String message) {
      if (this.debug.getValue() && mc.player != null) {
         mc.player.sendMessage(Text.literal("[totem] " + message), false);
      }
   }

   private long guiDelayMs() {
      return Math.max(0L, Math.round(this.guiDelay.getValue()));
   }

   private long retryDelayMs() {
      return Math.max(0L, Math.round(this.retryDelay.getValue()));
   }

   private void resetGui() {
      this.guiPhase = GUI_IDLE;
      this.guiSlot = -1;
      this.guiOwned = false;
   }

   private void reset() {
      this.nextActionAt = 0L;
      this.resetGui();
   }
}
