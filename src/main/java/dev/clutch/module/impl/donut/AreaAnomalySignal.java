package dev.clutch.module.impl.donut;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.text.Text;
import dev.clutch.Client;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.player.AespirahFinder;
import dev.clutch.module.setting.BooleanSetting;

@ModuleAnnotation(
   name = "Area Anomaly Signal",
   category = Category.PLAYER,
   desc = "Alerts when finder activity clusters nearby"
)
@Environment(EnvType.CLIENT)
public class AreaAnomalySignal extends Module {
   public final BooleanSetting chatNotify = new BooleanSetting(this, "Chat Notify", true);
   public final BooleanSetting toastNotify = new BooleanSetting(this, "Toast Notify", true);

   private int tickCounter;
   private boolean wasActive;

   @Override
   protected void onDisable() {
      super.onDisable();
      this.wasActive = false;
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null) {
         this.wasActive = false;
         return;
      }
      if (++this.tickCounter % 20 != 0) return;

      int aes = 0;
      int spawners = 0;
      try {
         AespirahFinder aesFinder = Client.get().moduleManager().get(AespirahFinder.class);
         if (aesFinder != null && aesFinder.isEnabled()) {
            aes = aesFinder.confirmedGrownChunks.size();
         }
      } catch (Throwable ignored) {
      }
      try {
         SpawnerFinder spawnerFinder = SpawnerFinder.getInstance();
         if (spawnerFinder != null && spawnerFinder.isEnabled()) {
            spawners = spawnerFinder.getSpawners().size();
         }
      } catch (Throwable ignored) {
      }

      int total = aes + spawners;
      if (total > 0 && !this.wasActive) {
         this.wasActive = true;
         this.alert("Anomaly area: " + total + " signals (geodes " + aes + ", spawners " + spawners + ")");
      } else if (total == 0 && this.wasActive) {
         this.wasActive = false;
         this.alert("Area clear, no signals");
      }
   }

   private void alert(String msg) {
      if (EventItemUse.player == null) return;
      try {
         if (this.chatNotify.getValue()) {
            EventItemUse.player.sendMessage(Text.literal("(Anomaly) " + msg), false);
         }
      } catch (Throwable ignored) {
      }
      try {
         if (this.toastNotify.getValue()) {
            SystemToast.show(EventItemUse.getToastManager(), SystemToast.Type.NARRATOR_TOGGLE,
               Text.literal("Area Anomaly Signal"), Text.literal(msg));
         }
      } catch (Throwable ignored) {
      }
   }
}
