package dev.clutch.module.impl.combat;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Oq;
import dev.clutch.utils.MathUtil;
import dev.clutch.utils.EntityUtil;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Auto Swap",
   category = Category.COMBAT,
   desc = "Swaps items with a keybind."
)
@Environment(EnvType.CLIENT)
public class AutoSwap extends Module {
   private final EntityUtil f277;
   private boolean f276;
   private boolean f278;
   private final ModeSetting f269 = new ModeSetting(this, "Mode", "Double", "Triple");
   private final BooleanSetting f273;
   private boolean f279;
   private final BooleanSetting f274;
   private int f280;
   private String f281;
   ItemStack[] tripleSlotItems;
   private final SettingVisibility bind;
   private final ModeSetting f271;
   private final BooleanSetting f272;
   private boolean f275;
   private final ModeSetting f270 = new ModeSetting(
         this,
         "First item",
         "Orb",
         "Golden apple",
         "Shield",
         "Totem"
      )
      .setVisible(() -> {

         Boolean result = this.f269.is("Double");

         return result;
      });

   private int m340(ItemStack target) {
      int v2 = 0;

      while (true) {

         if (v2 >= 36) {
            for (int v7 = 0; v7 < 36; v7++) {
               ItemStack v8 = EventItemUse.player.getInventory().getStack(v7);
               if (!v8.isEmpty() && v8.getItem() == target.getItem()) {
                  return v7 < 9 ? v7 + 36 : v7;
               }
            }

            return -1;
         }

         ItemStack v3 = EventItemUse.player.getInventory().getStack(v2);
         if (ItemStack.areItemsAndComponentsEqual(v3, target)) {

            return v2 < 9 ? v2 + 36 : v2;
         }

         v2++;
      }
   }

   public AutoSwap() {
      this.f271 = new ModeSetting(
            this,
            "Second item",
            "Orb 2",
            "Golden apple 2",
            "Shield 2",
            "Totem 2"
         )
         .setVisible(() -> {
            return this.f269.is("Double");
         });
      this.bind = new SettingVisibility(this, "Swap key", -1);
      this.f272 = new BooleanSetting(this, "Swap notifications", true);
      this.f273 = new BooleanSetting(this, "Only enchanted totem", false).setVisible(() -> {

         return this.f269.is("Double");
      });
      this.f274 = new BooleanSetting(this, "Triple animation", true).setVisible(() -> {
         ModeSetting result = this.f269;
         String temp1 = "Triple";

         return result.is(temp1);
      });
      this.f277 = new EntityUtil();
      this.f280 = -1;
      this.f281 = "";
      this.tripleSlotItems = new ItemStack[]{null, null, null};
   }

   boolean isTripleAnimationsEnabled() {

      return this.f274.getValue();
   }

   @EventTarget
   public void input(EventPostMotion event) {
      if (EventItemUse.currentScreen == null && this.bind.get() != -1) {
         if (event.getKey() == this.bind.get()) {
            String result = this.f269.getValue();

            if (result.equals("Double")) {
               this.f275 = true;
            } else if (this.f269.getValue().equals("Triple")) {
               MinecraftClient v4 = EventItemUse;
               Runnable temp1 = () -> {

                  EventItemUse.setScreen(new tg(this));
                  
               };

               v4.execute(temp1);
            }
         }
      }
   }

   private int m342(boolean onlyEnchanted) {
      if (EventItemUse.player == null) {
         return -1;
      } else {
         int v2 = 0;

         while (v2 < 36) {
            ItemStack v3 = EventItemUse.player.getInventory().getStack(v2);
            if (v3.getItem() == Items.TOTEM_OF_UNDYING && v3.hasGlint()) {
               int v10;
               if (v2 < 9) {

                  v10 = v2 + 36;
               } else {
                  v10 = v2;
               }

               return v10;
            }

            v2++;
            
         }

         if (!onlyEnchanted) {
            v2 = 0;

            while (true) {
               int temp1 = 36;

               if (v2 >= temp1) {
                  break;
               }

               ItemStack v8 = EventItemUse.player.getInventory().getStack(v2);
               if (v8.getItem() == Items.TOTEM_OF_UNDYING) {
                  return v2 < 9 ? v2 + 36 : v2;
               }

               v2++;
            }
         }

         return -1;
      }
   }

   private void m341(Item item, String itemName, boolean onlyEnchanted) {
      int v4 = item == Items.TOTEM_OF_UNDYING ? this.m342(onlyEnchanted) : MathUtil.find(item);

      if (v4 != -1) {
         this.m343(false);
         AttackAura.stoptick = 3;
         this.f278 = true;
         this.f279 = false;
         this.f280 = v4;
         this.f281 = itemName;
         this.f277.reset();
      }

      this.f275 = false;
   }

   @Override
   public void onDisable() {

      label18: {
         if (!(EventItemUse.currentScreen instanceof tg)) {

            if (!(EventItemUse.currentScreen instanceof sg)) {
               break label18;
            }
         }

         EventItemUse.execute(() -> {

            EventItemUse.setScreen(null);
         });
      }

      super.onDisable();
   }

   private boolean m339() {
      int v1 = this.bind.get();
      if (v1 == -1) {
         return false;
      } else {
         long v2 = EventItemUse.getWindow().getHandle();
         if (v1 >= 0 && v1 <= 7) {
            int result = GLFW.glfwGetMouseButton(v2, v1);

            return result == 1;
         } else {
            return InputUtil.isKeyPressed(EventItemUse.getWindow(), v1);
         }
      }
   }

   void executeTripleSwap(int slotIndex) {
      if (EventItemUse.player != null) {
         ItemStack v2 = this.tripleSlotItems[slotIndex];
         if (v2 != null && !v2.isEmpty()) {
            int v3 = this.m340(v2);
            if (v3 != -1) {
               this.m343(false);
               AttackAura.stoptick = 3;
               this.f278 = true;
               this.f279 = false;
               this.f280 = v3;
               this.f281 = v2.getName().getString();
               this.f277.reset();

               this.f275 = false;
            }
         }
      }
   }

   private void m343(boolean state) {
      KeyBinding[] result = new KeyBinding[]{EventItemUse.options.forwardKey, EventItemUse.options.backKey, null, null, null};

      result[2] = EventItemUse.options.leftKey;
      result[3] = EventItemUse.options.rightKey;
      result[4] = EventItemUse.options.jumpKey;
      KeyBinding[] v2 = result;
      boolean v11 = false;

      for (KeyBinding v6 : v2) {
         label29: {
            if (state) {

               if (InputUtil.isKeyPressed(EventItemUse.getWindow(), v6.getDefaultKey().getCode())) {
                  v11 = true;
                  break label29;
               }
            }

            v11 = false;
         }

         boolean v7 = v11;
         v6.setPressed(v7);
      }
   }

   @EventTarget
   public void update(EventRenderModel event) {
      if (!EventItemUse.player.isAlive()) {
         this.m343(true);
      }

      if (this.f269.getValue().equals("Triple") && EventItemUse.currentScreen instanceof tg v9) {
         if (!this.m339() && !v9.isSelectionAnimating()) {
            int v11 = v9.getHoveredSlot();
            if (this.f274.getValue()) {
               if (v11 < 0) {
                  v9.startCloseAnimation(null);
                  return;
               }

               v9.startSelectionAnimation(v11, () -> {

                  this.executeTripleSwap(v11);
               });
            } else {
               EventItemUse.setScreen(null);
               if (v11 >= 0) {
                  this.executeTripleSwap(v11);
               }
            }
         }
      } else {

         ScreenHandler v2 = EventItemUse.player.currentScreenHandler;
         if (this.f278) {
            if (!this.f279 && this.f280 != -1 && !EventItemUse.player.isSprinting()) {
               int v10 = this.f280 >= 36 ? this.f280 - (36) : this.f280;
               ItemStack v4 = EventItemUse.player.getInventory().getStack(v10).copy();
               EventItemUse.interactionManager
                  .clickSlot(
                     v2.syncId,
                     this.f280 < 9 ? this.f280 + 36 : this.f280,
                     40,
                     SlotActionType.SWAP,
                     EventItemUse.player
                  );
               EventItemUse.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(v2.syncId));
               this.m343(true);
               if (this.f272.getValue()) {
                  String v5 = !this.f281.isEmpty() ? this.f281 : (v4.isEmpty() ? "item" : v4.getName().getString());
                  if (!v4.isEmpty()) {
                     Oq.send("Swapped to " + v5, Oq.Qq.INFO, v4.copy(), 7765787465695256048L + -7765787465695254048L);
                  } else {
                     Oq.send("Swapped to " + v5, Oq.Qq.INFO, -8974361425459572794L + 8974361425459574794L);
                  }
               }

               this.f279 = true;
            }

            if (this.f279 || this.f277.hasTimeElapsed(-4197868789862846742L + 4197868789862847242L)) {
               this.f278 = false;
               this.f279 = false;
               this.f280 = -1;
               this.f281 = "";
            }
         } else {
            if (this.f269.getValue().equals("Double")) {
               if (this.f275 && this.f276) {
                  if (this.f270.getValue().equals("Orb")) {
                     this.m341(Items.PLAYER_HEAD, "Orb", false);
                  } else if (this.f270.getValue().equals("Totem")) {
                     this.m341(Items.TOTEM_OF_UNDYING, "Totem", this.f273.getValue());
                  } else if (this.f270.getValue().equals("Golden apple")) {
                     this.m341(Items.GOLDEN_APPLE, "Golden apple", false);
                  } else if (this.f270.getValue().equals("Shield")) {
                     this.m341(Items.SHIELD, "Shield", false);
                  }

                  this.f276 = false;
               }

               if (this.f275) {
                  if (this.f271.getValue().equals("Orb 2")) {
                     this.m341(Items.PLAYER_HEAD, "Orb", false);
                  } else if (this.f271.getValue().equals("Golden apple 2")) {
                     this.m341(Items.GOLDEN_APPLE, "Golden apple", false);
                  } else if (this.f271.getValue().equals("Totem 2")) {
                     this.m341(Items.TOTEM_OF_UNDYING, "Totem", this.f273.getValue());
                  } else if (this.f271.getValue().equals("Shield 2")) {
                     this.m341(Items.SHIELD, "Shield", false);
                  }

                  this.f276 = true;
               }
            }
         }
      }
   }

   
}
