package dev.clutch.module.impl.misc;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.BrewingStandScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import dev.clutch.event.EventTarget;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.ChatUtil;
import dev.clutch.event.impl.EventTick;

@ModuleAnnotation(
   name = "Potion Farmer",
   desc = "Automatically brews potions [temporarily broken]",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class PotionFarmer extends Module {
   private final Item[] f972;
   private final MinecraftClient f968 = MinecraftClient.getInstance();
   private int f971;
   private BlockPos f970;
   private final List<BlockPos> f969 = new ArrayList<>();

   private void m1252() {
      if (this.f968.player != null && this.f968.world != null) {

         BlockPos v1 = this.f968.player.getBlockPos();
         ArrayList<BlockPos> v2 = new ArrayList<>();

         for (int v3 = -5; v3 <= 5; v3++) {
            for (int v4 = -5; v4 <= 5; v4++) {
               for (int v5 = -5; v5 <= 5; v5++) {
                  BlockPos v6 = v1.add(v3, v4, v5);
                  Block v7 = this.f968.world.getBlockState(v6).getBlock();
                  if (v7 == Blocks.CHEST) {
                     v2.add(v6);
                  } else if (v7 == Blocks.BREWING_STAND) {
                     this.f970 = v6;
                  }
               }
            }
         }

         int result = v2.size();

         if (result >= 3) {
            v2.sort((b1, b2) -> {

               return Integer.compare(b1.getY(), b2.getY());
            });
            this.f969.addAll(v2.subList(0, 3));
         }
      }
   }

   private void m1266(GenericContainerScreenHandler chest, int amount) {
      int v3 = chest.getRows() * (9);
      int v4 = 0;

      for (int v5 = 0; v5 < v3; v5++) {

         if (this.m1257(chest.getSlot(v5).getStack())) {

            this.f968.interactionManager.clickSlot(chest.syncId, v5, 0, SlotActionType.QUICK_MOVE, this.f968.player);
            if (++v4 >= amount) {
               break;
            }
         }
      }
   }

   private boolean m1258() {
      if (this.f968.player == null) {
         return false;
      } else {
         PlayerInventory result = this.f968.player.getInventory();

         PlayerInventory v1 = result;

         for (int v2 = 0; v2 < 36; v2++) {
            if (this.m1257(v1.getStack(v2))) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean m1257(ItemStack stack) {
      if (stack.getItem() != Items.POTION) {
         return false;
      } else {
         PotionContentsComponent v2 = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
         if (v2 != null) {

            Optional result = v2.potion();

            if (result.isPresent()) {
               RegistryEntry v3 = (RegistryEntry)v2.potion().get();
               return v3.equals(Potions.WATER);
            }
         }

         return false;
      }
   }

   private void m1253() {
      if (!this.m1258()) {

         this.m1262(this.f969.get(1));
      } else if (this.f971 < 4 && !this.m1260(this.f972[this.f971])) {
         this.m1262(this.f969.get(0));
      } else if (this.m1259()) {
         this.m1262(this.f969.get(2));
      } else {

         this.m1262(this.f970);
      }
   }

   private void m1263(Item item, BrewingStandScreenHandler stand) {
      for (int v3 = 5; v3 < stand.slots.size(); v3++) {
         if (stand.getSlot(v3).getStack().getItem() == item) {

            this.f968.interactionManager.clickSlot(stand.syncId, v3, 0, SlotActionType.QUICK_MOVE, this.f968.player);
            break;
         }
      }
   }

   private int m1261(Item item) {
      if (this.f968.player == null) {
         return -1;
      } else {

         PlayerInventory v2 = this.f968.player.getInventory();

         for (int v3 = 0; v3 < 36; v3++) {
            if (v2.getStack(v3).getItem() == item) {
               return v3;
            }
         }

         return -1;
      }
   }

   public PotionFarmer() {
      this.f970 = null;
      this.f971 = 0;
      this.f972 = new Item[]{Items.NETHER_WART, Items.GOLDEN_CARROT, Items.FERMENTED_SPIDER_EYE, Items.REDSTONE};
   }

   private void m1254(BrewingStandScreenHandler stand) {
      ItemStack v2 = stand.getSlot(3).getStack();
      ItemStack v3 = stand.getSlot(4).getStack();

      if (v3.isEmpty() && this.m1260(Items.BLAZE_POWDER)) {
         this.m1263(Items.BLAZE_POWDER, stand);
      } else {
         boolean v4 = !stand.getSlot(0).getStack().isEmpty()
            || !stand.getSlot(1).getStack().isEmpty()
            || !stand.getSlot(2).getStack().isEmpty();
         if (!v4) {
            this.m1264(stand);
         } else {
            if (v2.isEmpty() && this.f971 < 4) {
               int v5 = this.m1261(this.f972[this.f971]);
               if (v5 != -1) {
                  int v6 = v5 + 5;

                  this.f968.interactionManager.clickSlot(stand.syncId, v6, 1, SlotActionType.PICKUP, this.f968.player);
                  this.f968.interactionManager.clickSlot(stand.syncId, 3, 0, SlotActionType.PICKUP, this.f968.player);
                  this.f968.interactionManager.clickSlot(stand.syncId, v6, 0, SlotActionType.PICKUP, this.f968.player);
                  this.f971++;
                  if (this.f971 > 3) {
                     this.f971 = 0;
                  }
               }
            }

            for (int v10 = 0; v10 < 3; v10++) {

               ItemStack v11 = stand.getSlot(v10).getStack();
               if (this.m1256(v11)) {
                  this.f968.interactionManager.clickSlot(stand.syncId, v10, 0, SlotActionType.QUICK_MOVE, this.f968.player);
               }
            }
         }
      }
   }

   private boolean m1256(ItemStack stack) {
      if (stack.getItem() != Items.POTION) {
         return false;
      } else {
         Object result = stack.get(DataComponentTypes.POTION_CONTENTS);

         PotionContentsComponent v2 = (PotionContentsComponent)result;
         if (v2 != null && v2.potion().isPresent()) {
            RegistryEntry v3 = (RegistryEntry)v2.potion().get();
            return v3.equals(Potions.LONG_INVISIBILITY);
         } else {
            return false;
         }
      }
   }

   @EventTarget
   public void onUpdate(EventTick eventUpdate) {
      if (this.f968.player != null && this.f968.world != null) {

         if (this.f968.interactionManager != null) {
            this.toggle();
            ChatUtil.addChatMessageDev(
               "[PotionFarmer] Error: module temporarily broken!"
            );
            if (this.f968.player.currentScreenHandler instanceof BrewingStandScreenHandler) {
               this.m1254((BrewingStandScreenHandler)this.f968.player.currentScreenHandler);
            } else if (this.f968.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
               this.m1255((GenericContainerScreenHandler)this.f968.player.currentScreenHandler);
            } else {
               this.m1253();
            }

            return;
         }
      }
   }

   private void m1264(BrewingStandScreenHandler stand) {
      int v2 = 0;

      while (true) {

         if (v2 >= stand.slots.size()) {
            return;
         }

         if (this.m1257(stand.getSlot(v2).getStack())) {
            this.f968.interactionManager.clickSlot(stand.syncId, v2, 0, SlotActionType.QUICK_MOVE, this.f968.player);
         }

         v2++;
      }
   }

   private void m1255(GenericContainerScreenHandler chest) {
      if (this.m1259()) {
         for (int v7 = 0; v7 < chest.slots.size(); v7++) {
            ItemStack v8 = chest.getSlot(v7).getStack();
            if (this.m1256(v8) && v7 >= chest.getRows() * (9)) {
               this.f968.interactionManager.clickSlot(chest.syncId, v7, 0, SlotActionType.QUICK_MOVE, this.f968.player);
            }
         }
      } else {
         for (Item v5 : this.f972) {
            boolean result = this.m1260(v5);

            if (!result) {
               this.m1265(chest, v5, 1);
               return;
            }
         }

         if (!this.m1260(Items.BLAZE_POWDER)) {
            this.m1265(chest, Items.BLAZE_POWDER, 2);
         } else {
            if (!this.m1258()) {
               this.m1266(chest, 3);
            }
         }
      }
   }

   private boolean m1260(Item item) {

      int result = this.m1261(item);

      return result != -1;
   }

   private boolean m1259() {
      if (this.f968.player == null) {
         return false;
      } else {
         PlayerInventory result = this.f968.player.getInventory();

         PlayerInventory v1 = result;

         for (int v2 = 0; v2 < 36; v2++) {
            if (this.m1256(v1.getStack(v2))) {
               return true;
            }
         }

         return false;
      }
   }

   private void m1265(GenericContainerScreenHandler chest, Item item, int amount) {
      int v4 = chest.getRows() * (9);
      int v5 = 0;

      for (int v6 = 0; v6 < v4; v6++) {
         if (chest.getSlot(v6).getStack().getItem() == item) {

            this.f968.interactionManager.clickSlot(chest.syncId, v6, 0, SlotActionType.QUICK_MOVE, this.f968.player);
            v5++;

            if (v5 >= amount) {
               break;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();

      this.f969.clear();
      this.f970 = null;
      this.f971 = 0;
      this.m1252();
   }

   private void m1262(BlockPos pos) {
      if (pos != null && this.f968.interactionManager != null && this.f968.player != null) {
         double temp4 = (double)pos.getX() + 0.5;
         double temp5 = (double)pos.getY();

         Vec3d temp2 = new Vec3d(temp4, temp5 + 0.5, (double)pos.getZ() + 0.5);
         // NOTE: original built an empty BlockHitResult (no such ctor); restored as hit on top face
         BlockHitResult result = new BlockHitResult(temp2, Direction.UP, pos, false);

         this.f968.interactionManager.interactBlock(this.f968.player, Hand.MAIN_HAND, result);
      }
   }

   
}
