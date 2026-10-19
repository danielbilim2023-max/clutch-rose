package dev.clutch.module.setting;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import dev.clutch.module.Module;
import dev.clutch.screen.ItemPickerScreen;

/**
 * An item/block picker setting.
 *
 * <p>Extends {@link StringSetting} on purpose: the value is the item's registry id, so
 * config save/load, visibility and the ClickGUI's existing plumbing all keep working
 * untouched. The ClickGUI shows the display name instead of the raw id, and clicking it
 * opens {@link ItemPickerScreen} — a searchable grid of every item and block with its
 * icon.</p>
 */
@Environment(EnvType.CLIENT)
public class ItemSetting extends StringSetting {
   public ItemSetting(Module parent, String name, Item defaultItem) {
      super(parent, name, idOf(defaultItem));
   }

   public static String idOf(Item item) {
      Identifier id = Registries.ITEM.getId(item);
      return id == null ? "minecraft:air" : id.toString();
   }

   public Item getItem() {
      Identifier id = Identifier.tryParse(this.getValue());
      if (id == null) return Items.AIR;
      return Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
   }

   public void setItem(Item item) {
      this.set(idOf(item));
   }

   public ItemStack getStack() {
      return new ItemStack(this.getItem());
   }

   /** Human-readable name for the row; falls back to the raw id when unresolved. */
   public String getDisplayName() {
      Item item = this.getItem();
      if (item == Items.AIR) return "None";
      return new ItemStack(item).getName().getString();
   }

   /** Opens the picker, remembering the screen to return to. */
   public void openPicker() {
      MinecraftClient client = MinecraftClient.getInstance();
      client.setScreen(new ItemPickerScreen(this, client.currentScreen));
   }
}
