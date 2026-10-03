package dev.clutch.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.clutch.utils.IMinecraft;
import dev.clutch.event.impl.EventSound;
import dev.clutch.event.impl.EventStep;

import dev.clutch.module.impl.player.AutoTool;
@Environment(EnvType.CLIENT)
@Mixin({ClientConnection.class})
public class ClientConnectionMixin {
   @Unique
   private static boolean stackOverflowFix;

   @Inject(
      method = {"method_10759"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static <T extends PacketListener> void triggerReceivePacketEvent(Packet<T> packet, PacketListener listener, CallbackInfo AutoTool) {
      EventStep event = new EventStep(packet, EventStep.rb.RECEIVE);
      event.hook();
      if (event.isCancelled()) {
         AutoTool.cancel();
      }
   }

   @Inject(
      method = {"method_10743"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void triggerSendPacketEvent(Packet<?> packet, CallbackInfo AutoTool) {
      if (!stackOverflowFix) {
         EventStep event = new EventStep(packet, EventStep.rb.SEND);
         event.hook();
         if (event.isCancelled()) {
            AutoTool.cancel();
         }

         Packet<?> newPacket = event.getPacket();
         if (newPacket != packet) {
            AutoTool.cancel();
            stackOverflowFix = true;
            IMinecraft.EventItemUse.getNetworkHandler().sendPacket(newPacket);
            stackOverflowFix = false;
         }

         if (packet instanceof CloseHandledScreenC2SPacket closePacket) {
            MinecraftClient EventItemUse = MinecraftClient.getInstance();
            EventSound screenCloseEvent = new EventSound(IMinecraft.EventItemUse.currentScreen, closePacket.getSyncId());
            screenCloseEvent.hook();
            if (screenCloseEvent.isCancelled()) {
               AutoTool.cancel();
            }
         }
      }
   }
}
