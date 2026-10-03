package dev.clutch.manager;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;

@Environment(EnvType.CLIENT)
public final class InventoryPreset {
   public static final int ARMOR_SLOTS = 4;
   private final String name;
   public static final int OFFHAND_SLOT = 40;
   public static final int SLOT_COUNT = 41;
   private final List<InventoryItem> slots;
   public static final int INVENTORY_SLOTS = 36;
   private final long createdAt;

   public InventoryPreset(String name, long createdAt, List<InventoryItem> slots) {
      this.name = name;
      this.createdAt = createdAt;
      ArrayList v5 = new ArrayList(41);

      for (int v6 = 0; v6 < 41; v6++) {
         InventoryItem v7 = v6 < slots.size() ? (InventoryItem)slots.get(v6) : InventoryItem.EMPTY;
         v5.add(v7 == null ? InventoryItem.EMPTY : v7);
      }

      this.slots = Collections.unmodifiableList(v5);
   }

   public InventoryPreset.InventoryItem slot(int logicalSlot) {

      return logicalSlot >= 0 && logicalSlot < this.slots.size() ? this.slots.get(logicalSlot) : InventoryItem.EMPTY;
   }

   public List<InventoryItem> slots() {
      return this.slots;
   }

   public long createdAt() {

      return this.createdAt;
   }

   public String name() {

      return this.name;
   }

   @Environment(EnvType.CLIENT)
   public static record InventoryItem(String itemId, int count, String displayName, String potionSignature, String potionData) {
      public static final InventoryPreset.InventoryItem EMPTY = new InventoryItem("", 0, "", "", "");
      public static final String LEGACY_NAME_PREFIX = "legacy-name:";

      public boolean matches(ItemStack stack) {
         if (!this.isEmpty()) {
            if (stack != null && !stack.isEmpty() && stack.getCount() >= this.count) {
               return this.sameItem(stack);
            } else {

               return false;
            }
         } else {
            boolean result;
            if (stack != null && !stack.isEmpty()) {
               result = false;
            } else {
               result = true;
               
            }

            return result;
         }
      }

      public int count() {
         return this.count;
      }

      public String itemId() {

         return this.itemId;
      }

      private static PotionContentsComponent m83(String json) {
         if (json != null && !json.isBlank()) {
            try {
               Codec result = PotionContentsComponent.CODEC;
               JsonOps v6 = JsonOps.INSTANCE;
               JsonElement v7 = JsonParser.parseString(json);

               return (PotionContentsComponent)result.parse(v6, v7).result().orElse(null);
            } catch (Exception v5) {
               return null;
            }
         } else {
            return null;
         }
      }

      public ItemStack toStack() {
         if (this.isEmpty()) {
            return ItemStack.EMPTY;
         } else {
            Identifier v1 = Identifier.tryParse(this.itemId);
            if (v1 == null) {
               return ItemStack.EMPTY;
            } else {

               ItemStack v2 = Registries.ITEM.getOptionalValue(v1).map(item -> {
                  ItemStack result = new ItemStack(item, this.count);
                  return result;
               }).orElse(ItemStack.EMPTY);
               if (v2.isEmpty()) {
                  return v2;
               } else {
                  PotionContentsComponent v3 = m83(this.potionData);
                  if (v3 != null) {
                     v2.set(DataComponentTypes.POTION_CONTENTS, v3);
                  }

                  if (!this.displayName.isBlank() && !this.displayName.equals(v2.getName().getString())) {
                     v2.set(DataComponentTypes.CUSTOM_NAME, Text.literal(this.displayName));
                  }

                  return v2;
               }
            }
         }
      }

      public String matchKey() {

         String v1 = this.potionSignature;
         String v2 = this.itemId;
         StringBuilder result = new StringBuilder().append((Object)v2);

         result = result.append("\u0000");

         return result.append((Object)v1).toString();
      }

      public InventoryItem(String itemId, int count, String displayName, String potionSignature, String potionData) {
         itemId = itemId == null ? "" : itemId;
         count = Math.max(0, count);
         displayName = displayName == null ? "" : displayName;
         potionSignature = potionSignature == null ? "" : potionSignature;
         potionData = potionData == null ? "" : potionData;
         this.itemId = itemId;
         this.count = count;
         this.displayName = displayName;
         this.potionSignature = potionSignature;
         this.potionData = potionData;
      }

      public String potionData() {

         return this.potionData;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.itemId, this.count, this.displayName, this.potionSignature, this.potionData);
      }

      @Override
      public final boolean equals(Object o) {

         return this == o || (o instanceof InventoryItem other && java.util.Objects.equals(this.itemId, other.itemId) && this.count == other.count && java.util.Objects.equals(this.displayName, other.displayName) && java.util.Objects.equals(this.potionSignature, other.potionSignature) && java.util.Objects.equals(this.potionData, other.potionData));
      }

      public static InventoryItem fromStack(ItemStack stack) {
         if (stack != null && !stack.isEmpty()) {
            Identifier v1 = Registries.ITEM.getId(stack.getItem());
            PotionContentsComponent v2 = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
            String v3;
            if (v2 != null) {
               String v4 = String.valueOf(v2);
               v3 = "potion:" + v4;
            } else if (v1.getPath().endsWith("bundle")) {
               String v5 = String.valueOf(stack.getComponents());
               StringBuilder result = new StringBuilder();
               result = result.append("bundle:");

               v3 = result.append((Object)v5).toString();
            } else {
               v3 = "";
            }

            return new InventoryItem(v1.toString(), stack.getCount(), stack.getName().getString(), v3, m82(v2));
         } else {
            return EMPTY;
         }
      }

      public boolean isEmpty() {
         if (!this.itemId.isBlank()) {

            if (this.count > 0) {
               return false;
            }
         }

         return true;
      }

      private static String m82(PotionContentsComponent contents) {
         return contents == null
            ? ""
            : PotionContentsComponent.CODEC.encodeStart(JsonOps.INSTANCE, contents).result().<String>map(JsonElement::toString).orElse("");
      }

      public boolean sameItem(ItemStack stack) {
         if (!this.isEmpty() && stack != null && !stack.isEmpty()) {
            if (!Registries.ITEM.getId(stack.getItem()).toString().equals(this.itemId)) {
               return false;
            } else if (this.potionSignature.isBlank()) {
               return true;
            } else if (this.potionSignature.startsWith("legacy-name:")) {
               String v8 = this.potionSignature;
               String temp1 = "legacy-name:";

               return v8.substring(temp1.length()).equals(stack.getName().getString());
            } else if (this.potionSignature.startsWith("bundle:")) {
               String v7 = this.potionSignature;
               String v3 = String.valueOf(stack.getComponents());
               return v7.equals("bundle:" + v3);
            } else {
               Object v2 = stack.get(DataComponentTypes.POTION_CONTENTS);
               if (v2 == null) {
                  return false;
               } else {
                  if (!this.potionSignature.equals(v2.toString())) {
                     String result = this.potionSignature;
                     String v4 = String.valueOf(v2);
                     if (!result.equals("potion:" + v4)) {
                        return false;
                     }
                  }

                  return true;
               }
            }
         } else {
            return false;
         }
      }

      public static boolean canHavePotionContents(String itemId) {
         int temp2 = -731699607;

         return itemId.equals(StrDec.d("p09QCxwh0p2U9lQb4RC2rw==", temp2))
            || itemId.equals("minecraft:splash_potion")
            || itemId.equals("minecraft:lingering_potion")
            || itemId.equals("minecraft:tipped_arrow");
      }

      
   }
}
