package dev.clutch.module.impl.misc;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.SliderSetting;
import dev.clutch.module.setting.StringSetting;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Sf;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.EntityUtil;
import dev.clutch.manager.ConfigFile;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
import dev.clutch.utils.misc.To;
@ModuleAnnotation(
   name = "Auto Msg",
   category = Category.OTHER,
   desc = "module for Remior the bullshitter"
)
@Environment(EnvType.CLIENT)
public class AutoMsg extends Module implements ConfigFile {
   public final BooleanSetting notify;
   public final Sf removeBtn;
   private final EntityUtil f933;
   public final Sf addBtn;
   private final List<AutoMsg.Wl> f932;
   private int f934;
   public final SliderSetting delay;
   public final ModeSetting sendMode = new ModeSetting(this, "Mode", "By bind", "By timer", "Both");

   public AutoMsg() {
      this.delay = new SliderSetting(this, "Delay (sec)", 5.0F, 1.0F, 60.0F, 1.0F)
         .setVisible(() -> !this.sendMode.is("By bind"));
      this.notify = new BooleanSetting(this, "Notifications", true);
      this.addBtn = new Sf(this, "Add text", this::addEntry);
      this.f932 = new ArrayList<>();
      this.removeBtn = new Sf(this, "Delete last", this::removeLastEntry)
         .setVisible(() -> {
            boolean result;
            if (this.f932.size() > 1) {
               result = true;
               
            } else {
               result = false;
            }

            return result;
         });
      this.f933 = new EntityUtil();
      this.f934 = 0;
      this.addEntry();
   }

   @Override
   public void onPreLoad(JsonObject settings) {
      int v2 = 0;

      for (String v4 : settings.keySet()) {
         if (!v4.startsWith("Type #")) {

            if (!v4.startsWith("Text #") && !v4.startsWith("Bind #")) {
               continue;
            }
         }

         try {
            int v5 = Integer.parseInt(v4.substring(v4.indexOf(35) + 1).trim());
            if (v5 > v2) {
               v2 = v5;
            }
         } catch (NumberFormatException v8) {
         }
      }

      while (this.f932.size() < v2) {
         this.addEntry();
      }

      while (this.f932.size() > v2) {
         this.removeLastEntry();
      }
   }

   @Override
   protected void onEnable() {

      super.onEnable();

      this.f933.reset();
      this.f934 = 0;
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (!this.sendMode.is("By bind")) {
            if (!this.f932.isEmpty()) {
               long v2 = (long)(this.delay.getValue() * 1000.0F);
               if (this.f933.hasTimeElapsed(v2, true)) {
                  if (this.f934 >= this.f932.size()) {
                     this.f934 = 0;
                  }

                  AutoMsg.Wl v4 = this.f932.get(this.f934);
                  this.sendEntry(v4);
                  this.f934 = (this.f934 + 1) % this.f932.size();
               }
            }
         }
      }
   }

   public void sendEntry(AutoMsg.Wl entry) {
      if (EventItemUse.player != null && EventItemUse.player.networkHandler != null) {
         String v2 = entry.text.getValue();
         if (v2 != null && !v2.trim().isEmpty()) {
            if (entry.mode.is("/msg")) {
               String v10 = entry.targetNick.getValue();
               if (v10 == null || v10.trim().isEmpty()) {
                  if (this.notify.getValue()) {
                     EventItemUse.player
                        .sendMessage(
                           Text.literal("§c[Auto Msg] Player nick not specified!"),
                           true
                        );
                  }

                  return;
               }

               ClientPlayNetworkHandler result = EventItemUse.player.networkHandler;

               String v14 = v10.trim();
               String v4 = v2.trim();
               String v5 = v14;
               result.sendChatCommand("msg " + v5 + " " + v4);
               Boolean v11 = this.notify.getValue();

               boolean v12 = v11;

               if (v12) {
                  ClientPlayerEntity v13 = EventItemUse.player;
                  String v6 = v10.trim();
                  v13.sendMessage(
                     Text.literal("§a[Auto Msg] Sent /msg to " + v6), true
                  );
               }
            } else {
               String v3 = v2.trim();
               if (v3.startsWith("/")) {
                  EventItemUse.player.networkHandler.sendChatCommand(v3.substring(1));
               } else {
                  EventItemUse.player.networkHandler.sendChatMessage(v3);
               }

               if (this.notify.getValue()) {
                  EventItemUse.player
                     .sendMessage(
                        Text.literal(
                           "§a[Auto Msg] Message sent to chat"
                        ),
                        true
                     );
               }
            }
         }
      }
   }

   public void removeLastEntry() {
      if (this.f932.size() > 1) {

         AutoMsg.Wl v1 = this.f932.remove(this.f932.size() - 1);
         v1.removeFrom(this);
      }
   }

   public void addEntry() {
      int v1 = this.f932.size() + 1;
      AutoMsg.Wl v2 = new AutoMsg.Wl(this, v1);

      this.f932.add(v2);
   }

   @EventTarget
   public void onKey(EventPostMotion event) {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.currentScreen == null) {
         if (!this.sendMode.is("By timer")) {
            ArrayList<AutoMsg.Wl> result = new ArrayList<>(this.f932);

            for (AutoMsg.Wl v3 : result) {
               int v4 = v3.bind.get();
               if (v4 != -1) {
                  int temp1 = event.getKey();

                  if (v4 == temp1) {
                     this.sendEntry(v3);
                  }
               }
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public static class Wl {
      public final int id;
      public final ModeSetting mode;
      public final StringSetting targetNick;
      public final StringSetting text;
      public final SettingVisibility bind;

      public void removeFrom(Module parent) {
         List result = parent.getSettings();
         result.remove(this.mode);
         parent.getSettings().remove(this.targetNick);
         parent.getSettings().remove(this.text);
         parent.getSettings().remove(this.bind);
      }

      public Wl(Module parent, int id) {
         this.id = id;
         this.mode = new ModeSetting(parent, "Type #" + id, "Normal chat", "/msg");
         this.targetNick = new StringSetting(parent, "Nick #" + id, "Player").setVisible(() -> {

            Boolean result = this.mode.is("/msg");

            return result;
         });
         this.text = new StringSetting(parent, "Text #" + id, "Hello!");
         this.bind = new SettingVisibility(parent, "Bind #" + id, -1);
      }

      
   }
}
