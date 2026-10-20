package dev.clutch.module.impl.donut;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.Text;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;

/**
 * Panic button: sells the inventory and pays the proceeds to one configured player.
 *
 * <p>It is a one-shot module — enabling it runs the sequence and then disables itself, so
 * binding a key to it turns that key into a single "panic" action rather than a toggle.</p>
 *
 * <p>Order: close any open screen → {@code /sell} → wait {@code Pay Delay} ticks → {@code
 * /pay <player> <amount>} → disable. Both command names are settings, so this can follow
 * a server that renames them without a code change.</p>
 */
@ModuleAnnotation(name = "Panic Pay", category = Category.PLAYER, desc = "Sells your inventory and pays the proceeds to one player, on one keybind")
@Environment(EnvType.CLIENT)
public class PanicPay extends Module {
   public static PanicPay INSTANCE;

   public final StringSetting player = new StringSetting(this, "Player", "");
   public final StringSetting amount = new StringSetting(this, "Amount", "all");
   public final StringSetting sellCommand = new StringSetting(this, "Sell Command", "sell");
   public final StringSetting payCommand = new StringSetting(this, "Pay Command", "pay");
   public final SliderSetting payDelay = new SliderSetting(this, "Pay Delay", 10.0F, 0.0F, 200.0F, 1.0F);
   public final BooleanSetting closeScreen = new BooleanSetting(this, "Close Screen", true);
   public final BooleanSetting notify = new BooleanSetting(this, "Notify", true);

   /** Ticks to wait before paying; -1 when no sequence is running. */
   private int countdown = -1;

   public PanicPay() {
      super();
      INSTANCE = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      this.countdown = -1;

      if (EventItemUse.player == null || EventItemUse.world == null) {
         this.finish("Panic Pay: not in a world");
         return;
      }
      String target = this.player.getValue() == null ? "" : this.player.getValue().trim();
      if (target.isEmpty() || target.contains(" ")) {
         this.finish("Panic Pay: set a valid Player name");
         return;
      }

      ClientPlayNetworkHandler network = EventItemUse.getNetworkHandler();
      if (network == null) {
         this.finish("Panic Pay: no connection");
         return;
      }

      if (this.closeScreen.getValue() && EventItemUse.currentScreen != null) {
         EventItemUse.player.closeHandledScreen();
      }

      String sell = this.sellCommand.getValue() == null ? "" : this.sellCommand.getValue().trim();
      if (!sell.isEmpty()) {
         network.sendChatCommand(sell);
      }

      this.countdown = Math.max(0, Math.round(this.payDelay.getValue()));
      if (this.countdown == 0) {
         this.pay(network, target);
      }
   }

   @Override
   protected void onDisable() {
      this.countdown = -1;
      super.onDisable();
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (this.countdown < 0) return;
      if (EventItemUse.player == null || EventItemUse.world == null) {
         this.finish("Panic Pay: left the world");
         return;
      }
      if (--this.countdown > 0) return;

      String target = this.player.getValue() == null ? "" : this.player.getValue().trim();
      ClientPlayNetworkHandler network = EventItemUse.getNetworkHandler();
      if (network == null) {
         this.finish("Panic Pay: no connection");
         return;
      }
      this.pay(network, target);
   }

   private void pay(ClientPlayNetworkHandler network, String target) {
      String pay = this.payCommand.getValue() == null ? "" : this.payCommand.getValue().trim();
      if (pay.isEmpty()) {
         this.finish("Panic Pay: Pay Command is empty");
         return;
      }
      String value = this.amount.getValue() == null ? "" : this.amount.getValue().trim();
      network.sendChatCommand(value.isEmpty() ? pay + " " + target : pay + " " + target + " " + value);
      this.finish("Panic Pay: sold and paid " + target);
   }

   private void finish(String message) {
      if (this.notify.getValue() && EventItemUse.player != null) {
         EventItemUse.player.sendMessage(Text.literal(message), false);
      }
      this.countdown = -1;
      // One-shot: leave the module in the disabled state so the keybind acts as a trigger.
      this.setEnabled(false);
   }
}
