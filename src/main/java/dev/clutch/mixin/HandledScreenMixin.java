package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.module.impl.player.AuctionHelper;
import dev.clutch.Client;
import dev.clutch.manager.InventoryPreset;
import dev.clutch.manager.InventoryPresetManager;
import dev.clutch.utils.IMinecraft;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({HandledScreen.class})
public abstract class HandledScreenMixin {
   @Shadow
   @Final
   protected ScreenHandler handler;
   @Unique
   @Mutable
   private Slot ahSlot1 = null;
   @Unique
   @Mutable
   private Slot ahSlot2 = null;
   @Unique
   @Mutable
   private Slot ahSlot3 = null;

   @Shadow
   public abstract ScreenHandler getScreenHandler();

   @Inject(
      method = {"method_25393"},
      at = {@At("HEAD")}
   )
   private void onTick(CallbackInfo AutoTool) {
      AuctionHelper mod = AuctionHelper.get();
      if (mod != null && mod.isEnabled()) {
         MinecraftClient EventItemUse = MinecraftClient.getInstance();
         if (IMinecraft.EventItemUse.currentScreen != null) {
            String title = IMinecraft.EventItemUse.currentScreen.getTitle().getString();
            if (!this.isAuctionScreen(title)) {
               this.ahSlot1 = this.ahSlot2 = this.ahSlot3 = null;
            } else {
               this.ahSlot1 = this.ahSlot2 = this.ahSlot3 = null;
               long p1 = Long.MAX_VALUE;
               long p2 = Long.MAX_VALUE;
               long p3 = Long.MAX_VALUE;

               for (Slot slot : this.getScreenHandler().slots) {
                  if (slot.hasStack()) {
                     int total = AuctionHelper.getPrice(slot);
                     if (total > 0) {
                        long perOne = (long)total / (long)Math.max(slot.getStack().getCount(), 1);
                        if (perOne < p1) {
                           p3 = p2;
                           this.ahSlot3 = this.ahSlot2;
                           p2 = p1;
                           this.ahSlot2 = this.ahSlot1;
                           p1 = perOne;
                           this.ahSlot1 = slot;
                        } else if (perOne < p2) {
                           p3 = p2;
                           this.ahSlot3 = this.ahSlot2;
                           p2 = perOne;
                           this.ahSlot2 = slot;
                        } else if (perOne < p3) {
                           p3 = perOne;
                           this.ahSlot3 = slot;
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.ahSlot1 = this.ahSlot2 = this.ahSlot3 = null;
      }
   }

   @Inject(
      method = {"method_2385"},
      at = {@At("HEAD")}
   )
   private void onDrawSlot(DrawContext context, Slot slot, int mouseX, int mouseY, CallbackInfo AutoTool) {
      AuctionHelper mod = AuctionHelper.get();
      if (mod != null && mod.isEnabled()) {
         if (slot == this.ahSlot1) {
            mod.renderSlot(context, slot, 1);
         } else if (slot == this.ahSlot2) {
            mod.renderSlot(context, slot, 2);
         } else if (slot == this.ahSlot3) {
            mod.renderSlot(context, slot, 3);
         }
      }
   }

   @Inject(
      method = {"method_2385"},
      at = {@At("TAIL")}
   )
   private void onDrawPresetSlot(DrawContext context, Slot slot, int mouseX, int mouseY, CallbackInfo AutoTool) {
      if ((Object) this instanceof InventoryScreen && Client.get() != null && Client.get().inventoryPresetManager() != null) {
         InventoryPresetManager manager = Client.get().inventoryPresetManager();
         InventoryPreset preset = manager.activePreset().orElse(null);
         if (preset != null) {
            int logical = InventoryPresetManager.screenToLogicalSlot(slot.id);
            if (logical >= 0) {
               InventoryPreset.InventoryItem expected = preset.slot(logical);
               if (!expected.isEmpty()) {
                  InventoryPresetManager.ya state = manager.stateFor(logical);

                  int color = switch (state) {
                     case CORRECT -> -12400277;
                     case WRONG_SLOT -> -1787569;
                     case MISSING -> -2073503;
                     default -> 0;
                  };
                  if (state != InventoryPresetManager.ya.CORRECT) {
                     ItemStack ghost = expected.toStack();
                     if (!ghost.isEmpty()) {
                        context.drawItem(ghost, slot.x, slot.y);
                        context.fill(slot.x, slot.y, slot.x + 16, slot.y + 16, 1695156746);
                        context.drawStackOverlay(MinecraftClient.getInstance().textRenderer, ghost, slot.x, slot.y);
                     }
                  }

                  if (color != 0) {
                     context.fill(slot.x, slot.y, slot.x + 16, slot.y + 1, color);
                     context.fill(slot.x, slot.y + 15, slot.x + 16, slot.y + 16, color);
                     context.fill(slot.x, slot.y, slot.x + 1, slot.y + 16, color);
                     context.fill(slot.x + 15, slot.y, slot.x + 16, slot.y + 16, color);
                  }
               }
            }
         }
      }
   }

   @Unique
   private boolean isAuctionScreen(String title) {
      return title.contains("Auction")
         || title.contains("Auction")
         || title.contains("Market")
         || title.contains("ꈁꀀꈂꌲꈂꀁ")
         || title.contains("Auctions")
         || title.contains("Search:")
         || title.contains("Auction")
         || title.contains("Auctions ")
         || title.equals("☃️ Auction")
         || title.startsWith("☃️ S:")
         || title.startsWith("☃️ Search:")
         || title.startsWith("0A2z")
         || title.contains("Search: ");
   }
}
