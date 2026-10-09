package dev.clutch.module.impl.combat;

import java.util.Iterator;
import java.util.stream.IntStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PlayerHeadItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.module.impl.movement.Sprint;
import dev.clutch.utils.misc.Oq;
import dev.clutch.utils.TimerUtil;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Auto Totem",
   desc = "Automatically keeps a totem in your hand",
   category = Category.COMBAT
)
@Environment(EnvType.CLIENT)
public class AutoTotem extends Module {
   private final SliderSetting f289;
   private ItemStack f293;
   private final BooleanSetting f284;
   private final SliderSetting f290;
   private final BooleanSetting f283;
   private int f296;
   private final BooleanSetting f282 = new BooleanSetting(this, "Health with elytra", true);
   private final SliderSetting f287;
   private boolean f295;
   private int f292;
   private final BooleanSetting f285;
   private final TimerUtil f294;
   private final BooleanSetting f286;
   private final SliderSetting f288;
   int nonEnchantedTotems;
   private final BooleanSetting f291;

   public AutoTotem() {
      this.f283 = new BooleanSetting(this, "Dynamite", true);
      this.f284 = new BooleanSetting(this, "Fall", false);
      this.f285 = new BooleanSetting(this, "End Crystal", false);
      this.f286 = new BooleanSetting(this, "No swap while eating", true);
      this.f287 = new SliderSetting(this, "Health", 4.0F, 1.0F, 20.0F, 0.5F);
      this.f288 = new SliderSetting(this, "Health while using elytra", 9.0F, 0.0F, 20.0F, 0.5F)
         .setVisible(() -> {

            return this.f282.getValue();
         });
      this.f289 = new SliderSetting(this, "Distance to crystal", 4.0F, 1.0F, 10.0F, 1.0F)
         .setVisible(() -> {

            return this.f285.getValue();
         });
      this.f290 = new SliderSetting(this, "Distance to TNT", 30.0F, 3.0F, 50.0F, 1.0F).setVisible(() -> {

         return this.f283.getValue();
      });
      this.f291 = new BooleanSetting(this, "Do not swap if orb", false);
      this.f292 = -1;
      this.f293 = ItemStack.EMPTY;
      this.f294 = new TimerUtil();
      this.f296 = -1;
   }

   private void m354() {
      this.f293 = ItemStack.EMPTY;

      this.f292 = -1;
      this.f296 = -1;
   }

   private boolean m360() {
      if (!this.f285.getValue()) {
         return false;
      } else {
         Iterator result = EventItemUse.world.getEntities().iterator();

         Iterator v1 = result;

         while (v1.hasNext()) {
            Entity v2 = (Entity)v1.next();
            if (v2 instanceof EndCrystalEntity && EventItemUse.player.distanceTo(v2) <= this.f289.getValue()) {
               return !(EventItemUse.player.getOffHandStack().getItem() instanceof PlayerHeadItem) || !this.f291.getValue();
            }
         }

         return false;
      }
   }

   private float m362() {

      return EventItemUse.player.getAbsorptionAmount();
   }

   private boolean m351() {

      boolean result;
      if (EventItemUse.player.isUsingItem() && this.f286.getValue() && !(EventItemUse.player.getActiveItem().getItem() instanceof ShieldItem)) {

         result = true;
      } else {
         result = false;
      }

      return result;
   }

   private void m363(boolean state) {
      KeyBinding[] v2 = new KeyBinding[]{
         EventItemUse.options.forwardKey, EventItemUse.options.backKey, EventItemUse.options.leftKey, EventItemUse.options.rightKey, EventItemUse.options.jumpKey
      };
      Window result = EventItemUse.getWindow();

      long v3 = result.getHandle();

      for (KeyBinding v8 : v2) {
         boolean v9 = state && InputUtil.isKeyPressed(EventItemUse.getWindow(), v8.getDefaultKey().getCode());
         v8.setPressed(v9);
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();

      if (this.f295) {
         this.f295 = false;
      }

      this.m354();
   }

   private boolean m359() {
      boolean v2;
      if (EventItemUse.player.getHealth() + this.m362() <= this.f288.getValue()) {

         v2 = true;
      } else {
         v2 = false;
      }

      return v2;
   }

   @EventTarget
   public void update(EventTick eventUpdate) {
      if (EventItemUse.player != null && EventItemUse.player.isAlive() && EventItemUse.world != null) {
         this.nonEnchantedTotems = (int)IntStream.range(0, 36).mapToObj(i -> {
            ItemStack result = EventItemUse.player.getInventory().getStack(i);

            return result;
         }).filter(s -> s.getItem() == Items.TOTEM_OF_UNDYING && !s.hasGlint()).count();

         if (!this.m351()) {
            this.m352();
         }
      } else {
         if (this.f295) {
            this.f295 = false;
            this.m354();
         }
      }
   }

   private boolean m356() {
      boolean v1 = this.m357();
      boolean v2 = this.m360();
      boolean v3 = this.m361();
      boolean v4 = this.m358();
      float result = EventItemUse.player.getHealth() + this.m362();

      boolean v5 = result <= this.f287.getValue();
      if (!v1 && !v2 && !v3) {

         if (!v4 && !v5) {
            return false;
         }
      }

      return true;
   }

   private boolean m357() {

      ItemStack v1 = EventItemUse.player.getEquippedStack(EquipmentSlot.CHEST);
      boolean v2 = v1.getItem() == Items.ELYTRA && this.f282.getValue();

      return v2 && this.m359();
   }

   private void m353(int slot, int button) {
      EventItemUse.interactionManager.clickSlot(EventItemUse.player.playerScreenHandler.syncId, slot, button, SlotActionType.SWAP, EventItemUse.player);
      ClientPlayNetworkHandler result = EventItemUse.player.networkHandler;
      CloseHandledScreenC2SPacket temp1 = new CloseHandledScreenC2SPacket(EventItemUse.player.playerScreenHandler.syncId);

      result.sendPacket(temp1);
   }

   private boolean m361() {

      if (!this.f283.getValue()) {
         return false;
      } else {
         for (Entity v2 : EventItemUse.world.getEntities()) {
            float v3 = EventItemUse.player.distanceTo(v2);
            if ((v2 instanceof TntEntity || v2 instanceof TntMinecartEntity) && v3 <= this.f290.getValue()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean m358() {
      if (!this.f284.getValue()) {

         return false;
      } else {
         return !EventItemUse.player.isOnGround() && EventItemUse.player.getVelocity().y < -0.8F;
      }
   }

   private int m355() {
      for (int v1 = 0; v1 < 36; v1++) {
         ItemStack v2 = EventItemUse.player.getInventory().getStack(v1);
         if (v2.getItem() == Items.TOTEM_OF_UNDYING && !v2.hasGlint()) {
            int temp1 = 9;

            return v1 < temp1 ? v1 + 36 : v1;
         }
      }

      for (int v4 = 0; v4 < 36; v4++) {
         ItemStack v5 = EventItemUse.player.getInventory().getStack(v4);
         if (v5.getItem() == Items.TOTEM_OF_UNDYING) {
            return v4 < 9 ? v4 + 36 : v4;
         }
      }

      return -1;
   }

   public boolean isTotemInHands() {
      ItemStack v1 = EventItemUse.player.getMainHandStack();
      ItemStack v2 = EventItemUse.player.getOffHandStack();
      if (v1.getItem() == Items.TOTEM_OF_UNDYING) {
         boolean result = v1.hasGlint();

         return !result || this.nonEnchantedTotems <= 0;
      } else {
         return v2.getItem() != Items.TOTEM_OF_UNDYING ? false : !v2.hasGlint() || this.nonEnchantedTotems <= 0;
      }
   }

   private void m352() {
      int v1 = this.m355();
      boolean v2 = this.isTotemInHands();
      if (this.m356()) {
         if (v1 >= 0 && !v2) {
            if (!this.f295) {
               this.m363(false);
               AttackAura.stoptick = 3;
               Sprint.get().tick++;
               this.f295 = true;
               this.f294.reset();
            }

            if (EventItemUse.currentScreen == null && !EventItemUse.player.isSprinting()) {
               if (this.f293.isEmpty() && !EventItemUse.player.getOffHandStack().isEmpty()) {
                  ItemStack temp1 = EventItemUse.player.getOffHandStack();

                  this.f293 = temp1.copy();
                  this.f292 = v1;
               }

               if (v1 != this.f296) {
                  this.f296 = v1;
                  int v3 = v1 >= 36 ? v1 - (36) : v1;
                  ItemStack v4 = EventItemUse.player.getInventory().getStack(v3).copy();
                  if (!v4.isEmpty()) {
                     Oq.send(
                        "Totem popped",
                        Oq.Qq.MODULE,
                        v4,
                        3334013406802573236L + -3334013406802571236L
                     );
                  }
               }

               this.m353(v1, 40);
               this.f295 = false;
               this.m363(true);
               return;
            }

            if (this.f295 && this.f294.isReached(-4926586438064100337L + 4926586438064100587L)) {
               this.f295 = false;
               this.m363(true);
               this.m354();
            }
         }
      } else if (this.f292 != -1 && !this.f293.isEmpty()) {
         if (EventItemUse.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) && !this.m356()) {
            if (!this.f295) {
               this.m363(false);
               AttackAura.stoptick = 3;
               Sprint.get().tick++;
               this.f295 = true;
               this.f294.reset();
            }

            if (EventItemUse.currentScreen == null && !EventItemUse.player.isSprinting()) {
               this.m353(this.f292, 40);
               this.f295 = false;
               this.m354();
               this.m363(true);
               return;
            }

            if (this.f295 && this.f294.isReached(5790026608884528038L + -5790026608884527788L)) {
               this.f295 = false;
               this.m363(true);
               this.m354();
            }
         } else {
            this.m353(this.f292, 40);
            this.m354();
         }
      } else {
         this.m354();
      }
   }

   
}
