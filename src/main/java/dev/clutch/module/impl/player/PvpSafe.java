package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.ItemUtil;
import dev.clutch.event.impl.EventStep;

import dev.clutch.utils.discord.An;
@ModuleAnnotation(
   name = "Pvp Safe",
   category = Category.PLAYER,
   desc = "Blocks leaving the server and exit commands during PvP (/hub /limbo /an /anarchy)"
)
@Environment(EnvType.CLIENT)
public class PvpSafe extends Module {
   public static boolean isActive() {
      PvpSafe v0 = get();
      boolean result;
      if (v0 != null && v0.isEnabled() && ItemUtil.isPvp()) {
         result = true;

         
      } else {
         result = false;
      }

      return result;
   }

   public static boolean isBlocked(String raw) {
      if (raw != null && !raw.isEmpty()) {
         String v1 = raw.toLowerCase().trim();
         if (v1.startsWith("/")) {
            v1 = v1.substring(1).trim();
         }

         String v2 = v1.split("\\s+", 2)[0];
         if (!v2.equals("hub") && !v2.equals("limbo") && !v2.equals("anarchy") && !v2.startsWith("an")) {

            return v1.matches(".*\\b(hub|limbo|anarchy)\\b.*");
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (this.isEnabled() && event.isSend() && ItemUtil.isPvp()) {
         String v2 = null;
         Packet v6 = event.getPacket();

         if (v6 instanceof ChatMessageC2SPacket v3) {
            v2 = v3.chatMessage();
         } else if (event.getPacket() instanceof ChatCommandSignedC2SPacket v4) {
            v2 = v4.command();
         } else if (event.getPacket() instanceof CommandExecutionC2SPacket v5) {
            v2 = v5.command();
         }

         if (v2 != null && isBlocked(v2)) {
            event.cancel();
         }
      }
   }

   public static PvpSafe get() {
      Module result = Uq.get(PvpSafe.class);

      return (PvpSafe)result;
   }

   
}
