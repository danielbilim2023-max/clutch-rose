package dev.clutch.module.impl.misc;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.StopWatch;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.event.impl.EventStep;
import dev.clutch.event.impl.EventTick;

import dev.clutch.command.Command;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Auto Duel",
   desc = "Automatically sends duel challenges (ReallyWorld)",
   category = Category.OTHER
)
@Environment(EnvType.CLIENT)
public class AutoDuel extends Module {
   private final StopWatch f928;
   private final StopWatch f927;
   private final Map<Integer, String> f930;
   private static final String MENU_SETUP = "setup";
   private double f923;
   private double f921;
   private static final Pattern pattern = Pattern.compile("^\\w{3,16}$");
   private static final String MENU_KIT = "kit";
   private final List<String> f924;
   public final ModeSetting mode;
   private int f925;
   private final StopWatch f929;
   private double f922;
   private final StopWatch f926;

   private void m1181(String command) {
      if (EventItemUse.player != null && EventItemUse.player.networkHandler != null) {
         ClientPlayNetworkHandler result = EventItemUse.player.networkHandler;
         String v3;
         if (command.startsWith("/")) {

            v3 = command.substring(1);
         } else {
            v3 = command;
         }

         result.sendChatCommand(v3);
      }
   }

   @EventTarget
   public void onUpdate(EventTick e) {
      if (EventItemUse.player != null && EventItemUse.world != null && EventItemUse.interactionManager != null) {
         List v2 = this.m1182();
         double result = Math.pow(this.f921 - EventItemUse.player.getX(), 2.0) + Math.pow(this.f922 - EventItemUse.player.getY(), 2.0);

         double v3 = Math.sqrt(result + Math.pow(this.f923 - EventItemUse.player.getZ(), 2.0));
         if (v3 > 500.0) {
            this.toggle();
         }

         this.f921 = EventItemUse.player.getX();
         this.f922 = EventItemUse.player.getY();
         this.f923 = EventItemUse.player.getZ();

         if (this.f927.isReached((6234979201726792180L + -6234979201726791380L) * (long)v2.size())) {
            this.f924.clear();
            this.f925 = 0;
            this.f927.reset();
         }

         this.m1178();
         if (!v2.isEmpty() && this.f926.isReached(7622753761413496749L + -7622753761413495749L)) {
            if (this.f925 >= v2.size()) {
               this.f925 = 0;
            }

            String v5 = (String)v2.get(this.f925);
            if (!this.f924.contains(v5) && !v5.equals(this.m1180())) {
               this.m1181("duel " + v5);
               this.f924.add(v5);
            }

            this.f925++;

            this.f926.reset();
         }
      }
   }

   private int m1179() {
      if (this.mode.is("Shield")) {
         return 0;
      } else if (this.mode.is("Thorns 3")) {
         return 1;
      } else if (this.mode.is("Bow")) {
         return 2;
      } else {

         if (this.mode.is("Totems")) {

            return 3;
         } else if (this.mode.is("NoDebuff")) {
            return 4;
         } else if (this.mode.is("Orbs")) {
            return 5;
         } else if (this.mode.is("Classic")) {
            return 6;
         } else if (this.mode.is("Cheater's paradise")) {
            return 7;
         } else {
            return this.mode.is("Netherite") ? 8 : -1;
         }
      }
   }

   private void m1178() {
      if (EventItemUse.player.currentScreenHandler instanceof GenericContainerScreenHandler v1) {
         String v5 = this.f930.get(v1.syncId);
         if (v5 != null) {
            if (EventItemUse.currentScreen != null) {
               EventItemUse.setScreen(null);
            }

            if ("kit".equals(v5)) {
               if (this.f928.isReached(-6174695489224663214L + 6174695489224663364L)) {
                  int v3 = this.m1179();
                  if (v3 >= 0) {
                     EventItemUse.interactionManager.clickSlot(v1.syncId, v3, 0, SlotActionType.QUICK_MOVE, EventItemUse.player);
                     
                  }

                  this.f928.reset();
               }
            } else if ("setup".equals(v5) && this.f929.isReached(2199634606513782065L + -2199634606513781915L)) {
               EventItemUse.interactionManager.clickSlot(v1.syncId, 0, 0, SlotActionType.QUICK_MOVE, EventItemUse.player);
               this.f929.reset();
            }
         }
      } else {
         this.f930.clear();
      }
   }

   private String m1180() {

      return EventItemUse.getSession().getUsername();
   }

   public AutoDuel() {
      String[] temp5 = new String[9];
      temp5[0] = "Orbs";
      temp5[1] = "Shield";
      temp5[2] = "Thorns 3";
      temp5[3] = "Netherite";
      temp5[4] = "Cheater's paradise";
      temp5[5] = "Bow";
      temp5[6] = "Classic";
      temp5[7] = "Totems";
      temp5[8] = "NoDebuff";
      this.mode = new ModeSetting(this, "Mode", temp5);
      this.f924 = new ArrayList<>();
      this.f925 = 0;
      this.f926 = new StopWatch();
      this.f927 = new StopWatch();
      this.f928 = new StopWatch();
      this.f929 = new StopWatch();
      this.f930 = new HashMap<>();
   }

   @EventTarget
   public void onPacket(EventStep event) {
      if (!event.isSend()) {
         Packet v2 = event.getPacket();
         if (v2 instanceof OpenScreenS2CPacket v3) {
            String v4 = v3.getName().getString();

            if (v4.contains("Set select (1/1)")) {
               this.f930.put(v3.getSyncId(), "kit");
            } else if (v4.contains("Duel setup")) {
               this.f930.put(v3.getSyncId(), "setup");
            }
         }

         if (v2 instanceof GameMessageS2CPacket v8) {
            String result = v8.content().getString();

            String v9 = result.toLowerCase();
            if (v9.contains("start") && v9.contains("in") && v9.contains("seconds!") || v9.isEmpty()) {
               this.toggle();
            }
         }
      }
   }

   private List<String> m1182() {
      ArrayList v1 = new ArrayList();
      if (EventItemUse.player != null && EventItemUse.player.networkHandler != null) {
         Iterator v2 = EventItemUse.player.networkHandler.getPlayerList().iterator();

         while (v2.hasNext()) {
            PlayerListEntry v3 = (PlayerListEntry)v2.next();
            GameProfile v4 = v3.getProfile();
            if (v4 != null) {
               String v5 = v4.name();
               if (v5 != null && pattern.matcher(v5).matches()) {
                  v1.add(v5);
               }
            }
         }

         return v1;
      } else {
         return v1;
      }
   }

   @Override
   protected void onDisable() {

      this.f930.clear();
   }

   
}
