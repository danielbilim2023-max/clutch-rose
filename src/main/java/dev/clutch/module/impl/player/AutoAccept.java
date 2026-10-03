package dev.clutch.module.impl.player;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.ClickEvent.SuggestCommand;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Auto Accept",
   category = Category.PLAYER,
   desc = "Automatically accepts teleport and clan requests"
)
@Environment(EnvType.CLIENT)
public class AutoAccept extends Module {
   private long f579;
   private final String[] f580;
   public final ModeSetting mode;
   public final MultiSetting type = new MultiSetting(
      this,
      "Accept",
      new BooleanSetting("TP request", true),
      new BooleanSetting("Clan request", true)
   );
   private boolean f578;
   private final String[] f581;
   private boolean f577;
   public final BooleanSetting onlyFriends;

   @EventTarget
   public void onTick(EventTick e) {
      if (this.f577 && EventItemUse.player != null) {

         EventItemUse.player.networkHandler.sendChatCommand("tpaccept");
         this.f577 = false;
      }
   }

   private String m547(String message, String keyword) {
      String v3 = message.replaceAll("§.", "");
      int v4 = v3.indexOf(keyword);
      if (v4 <= 0) {

         return null;
      } else {
         String v5 = v3.substring(0, v4).trim();
         int v6 = v5.lastIndexOf(32);
         return v6 >= 0 ? v5.substring(v6 + 1).trim() : v5.trim();
      }
   }

   private boolean m548(String message) {
      String v2 = message.toLowerCase();

      return Arrays.stream(this.f580).anyMatch(trigger -> {

         return v2.contains(trigger.toLowerCase());
      });
   }

   public AutoAccept() {
      this.mode = new ModeSetting(this, "Accept TP from", "Friends", "All").setVisible(() -> {

         return this.type.get("TP request").getValue();
      });
      this.onlyFriends = new BooleanSetting(
            "Accept clan requests only from friends", true
         )
         .setVisible(() -> {

            return this.type.get("Clan request").getValue();
         });
      this.f578 = false;
      this.f579 = 0L;
      this.f580 = new String[]{
         "has requested teleport",
         "asks to teleport",
         "wants to teleport to you",
         "asks to teleport to you"
      };
      this.f581 = new String[]{
         "invites you to the clan",
         "invites you to the clan",
         "invited you to clan"
      };
   }

   @EventTarget
   public void onPacket(EventStep packetEvent) {
      if (EventItemUse.player != null && EventItemUse.world != null && packetEvent.getPacket() instanceof GameMessageS2CPacket v2) {
         Text v9 = v2.content();
         String v4 = v9.getString();
         if (this.f578) {
            if (System.currentTimeMillis() - this.f579 > -5970218951265494113L + 5970218951265499113L) {
               this.f578 = false;
            } else {
               String v5 = this.m544(v9, "Join");
               if (v5 != null) {
                  this.m545(v5);

                  this.f578 = false;
                  return;
               }
            }
         }

         if (this.type.getValue("TP request") && this.m548(v4)) {
            if (this.mode.is("All")) {
               this.f577 = true;
            } else {
               String v10 = v4.toLowerCase();

               for (String v7 : Client.get().friendManager().getFriends()) {
                  if (v10.contains(v7.toLowerCase())) {
                     this.f577 = true;
                     break;
                  }
               }
            }
         }

         if (this.type.getValue("Clan request") && this.m549(v4)) {
            String v11 = this.m547(v4, "invites");
            if (v11 != null && !this.m546(v11)) {
               return;
            }

            String v12 = this.m544(v9, "Join");
            if (v12 != null) {
               this.m545(v12);
            } else {
               this.f578 = true;
               this.f579 = System.currentTimeMillis();
            }
         }
      }
   }

   private boolean m549(String message) {
      String v2 = message.toLowerCase();
      Stream<String> result = Arrays.stream(this.f581);

      return result.anyMatch(trigger -> {
         boolean var10000x = v2.contains(trigger.toLowerCase());

         return var10000x;
      });
   }

   private boolean m546(String playerName) {
      return !this.onlyFriends.getValue() ? true : Client.get().friendManager().isFriend(playerName);
   }

   private String m544(Text text, String buttonText) {
      if (text == null) {
         return null;
      } else {
         if (text.getStyle() != null && text.getStyle().getClickEvent() != null) {
            ClickEvent v3 = text.getStyle().getClickEvent();
            if (text.getString().contains(buttonText)) {
               if (v3 instanceof RunCommand v9) {
                  return v9.command();
               }

               if (v3 instanceof SuggestCommand v10) {
                  return v10.command();
               }
            }
         }

         List<Text> v8 = text.getSiblings();
         if (v8 != null) {
            for (Text v5 : v8) {

               String v6 = this.m544(v5, buttonText);
               if (v6 != null) {
                  return v6;
               }
            }
         }

         return null;
      }
   }

   private void m545(String cmd) {
      if (EventItemUse.player != null && EventItemUse.player.networkHandler != null) {
         if (cmd.startsWith("/")) {
            EventItemUse.player.networkHandler.sendChatCommand(cmd.substring(1));
         } else {
            EventItemUse.player.networkHandler.sendChatCommand(cmd);
         }
      }
   }

   
}
