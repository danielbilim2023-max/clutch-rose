package dev.clutch.command.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import dev.clutch.event.EventTarget;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.command.Command;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.ChatUtil;
import dev.clutch.utils.media.Nr;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.utils.discord.An;
import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public class SpecCommand extends Command implements IMinecraft {
   private boolean f2 = true;
   private static final List<String> ACTIONS = List.of("off", "next", "prev", "info");
   private static final int CHECK_RADIUS = 2;

   private Entity m32(String query) {
      String v2 = query.toLowerCase(Locale.ROOT);

      for (AbstractClientPlayerEntity v4 : EventItemUse.world.getPlayers()) {
         if (v4 != EventItemUse.player && v4.getName().getString().equalsIgnoreCase(query)) {
            return v4;
         }
      }

      for (AbstractClientPlayerEntity v11 : EventItemUse.world.getPlayers()) {
         if (v11 != EventItemUse.player && v11.getName().getString().toLowerCase(Locale.ROOT).startsWith(v2)) {
            return v11;
         }
      }

      try {
         Entity v9 = EventItemUse.world.getEntityById(Integer.parseInt(query));
         if (v9 != null && v9 != EventItemUse.player) {
            return v9;
         }
      } catch (NumberFormatException v7) {
      }

      Iterable<Entity> result = EventItemUse.world.getEntities();

      for (Entity v12 : result) {
         if (v12 != EventItemUse.player && v12.getName().getString().toLowerCase(Locale.ROOT).startsWith(v2)) {
            return v12;
         }
      }

      return null;
   }

   private void stop() {
      Entity v1 = Nr.getTarget();
      Nr.stop();
      String v7;
      if (v1 != null) {
         String v2 = v1.getName().getString();
         StringBuilder result = new StringBuilder().append(" from §f");

         v7 = result.append((Object)v2).toString();
      } else {
         v7 = "";
      }

      String v3 = v7;
      v7 = "§7Camera returned" + v3;

      ChatUtil.addChatMessage(v7);
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      Nr.reset();

      this.f2 = true;
   }

   private String m31(Entity entity) {
      int v2 = Nr.chunksInSquare(2);
      int v3 = Nr.loadedChunksAround(entity, 2);

      String result;
      if (v3 == v2) {
         result = "§a";
      } else if (v3 == 0) {

         result = "§c";
      } else {
         result = "§e";
      }

      String v4 = result;
      StringBuilder v12 = new StringBuilder().append((Object)v4).append(v3).append("§7/§f");

      return v12.append(v2).append(" §7chunks").toString();
   }

   @EventTarget
   public void onTick(EventRenderModel event) {
      if (Nr.validate()) {

         ChatUtil.addChatMessage("§7Target lost — camera returned");
         this.f2 = true;
      } else if (Nr.isActive()) {
         Entity result = Nr.getTarget();

         boolean v2 = Nr.isTerrainLoaded(result);
         if (v2 != this.f2) {
            ChatUtil.addChatMessage(
               v2
                  ? "§aTerra around target loaded"
                  : "§eTerra around target not loaded — server does not send those chunks"
            );
            this.f2 = v2;
         }
      }
   }

   public SpecCommand() {
      super(
         "spec",
         ".spec [nick|id|off|next|prev|info]",
         "Possess an entity (client-side only)"
      );
      Client.eventHandler().subscribe(this);
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {
      String v2 = subPrefix.toLowerCase(Locale.ROOT);
      Stream v3 = EventItemUse.world == null ? Stream.empty() : EventItemUse.world.getPlayers().stream().filter(p -> {
         boolean var10000x;
         if (p != EventItemUse.player) {
            var10000x = true;

            
         } else {
            var10000x = false;
         }

         return var10000x;
      }).map(p -> {
         String var10000x = p.getName().getString();

         return var10000x;
      });
      Stream<String> result = Stream.concat(v3, ACTIONS.stream());

      result = result.filter(s -> {
         String var10000x = s.toLowerCase(Locale.ROOT);

         return var10000x.startsWith(v2);
      });

      return result.distinct().collect(Collectors.toList());
   }

   private void m30(Entity entity) {
      if (entity == EventItemUse.player) {
         ChatUtil.addChatMessage("§7No need to possess yourself");
      } else if (!Nr.start(entity)) {
         ChatUtil.addChatMessage("§cFailed to possess");
      } else {
         this.f2 = Nr.isTerrainLoaded(entity);
         String result = entity.getName().getString();
         int temp1 = entity.getId();
         int temp2 = (int)Math.sqrt(EventItemUse.player.squaredDistanceTo(entity));
         String temp3 = this.m31(entity);

         String v2 = temp3;
         int v3 = temp2;
         int v4 = temp1;
         String v5 = result;
         StringBuilder v9 = new StringBuilder();

         StringBuilder v10 = v9.append("§7Possessed §f")
            .append((Object)v5)
            .append(" §8[")
            .append(v4)
            .append("]§7, §f")
            .append(v3)
            .append("§7 blocks §8| §7terra: ")
            .append((Object)v2);

         ChatUtil.addChatMessage(v10.toString());
         if (!this.f2) {
            ChatUtil.addChatMessage(
               "§7Server does not send chunks there — cannot load them from client"
            );
         }
      }
   }

   private void m33(int direction) {
      ArrayList v2 = new ArrayList(EventItemUse.world.getPlayers().stream().filter(p -> {
         boolean var10000x;
         if (p != EventItemUse.player) {
            var10000x = true;
            
         } else {
            var10000x = false;
         }

         return var10000x;
      }).sorted(Comparator.comparingDouble(p -> p.squaredDistanceTo(EventItemUse.player))).collect(Collectors.toList()));
      if (v2.isEmpty()) {
         ChatUtil.addChatMessage("§7Nobody nearby");
      } else {
         int v3 = v2.indexOf(Nr.getTarget());

         int v4 = v3 < 0 ? (direction > 0 ? 0 : v2.size() - 1) : Math.floorMod(v3 + direction, v2.size());
         this.m30((Entity)v2.get(v4));
      }
   }

   @Override
   public void execute(String[] args) {

      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (args.length != 0) {
            String v9 = args[0].toLowerCase(Locale.ROOT);
            byte v4 = -1;
            switch (v9.hashCode()) {
               case 109935:
                  if (v9.equals("off")) {
                     v4 = 0;
                  }
                  break;
               case 3127582:
                  if (v9.equals("exit")) {

                     v4 = 2;
                  }
                  break;
               case 3237038:
                  if (v9.equals("info")) {
                     v4 = 5;
                  }
                  break;
               case 3377907:
                  if (v9.equals("next")) {
                     v4 = 3;
                  }
                  break;
               case 3449395:
                  if (v9.equals("prev")) {
                     v4 = 4;
                  }
                  break;
               case 3540994:
                  if (v9.equals("stop")) {
                     v4 = 1;
                  }
            }

            switch (v4) {
               case 0:
               case 1:
               case 2:
                  if (!Nr.isActive()) {
                     ChatUtil.addChatMessage("§7You are not spectating anyone");
                     return;
                  }

                  this.stop();
                  break;
               case 3:
                  this.m33(1);
                  break;
               case 4:
                  this.m33(-1);
                  break;
               case 5:
                  this.info();
                  break;
               default:
                  Entity v5 = this.m32(args[0]);
                  if (v5 == null) {
                     String v6 = args[0];
                     ChatUtil.addChatMessage("§cNot found: §r" + v6);
                     return;
                  }

                  this.m30(v5);
            }
         } else if (Nr.isActive()) {
            this.stop();
         } else {
            Entity v2 = EventItemUse.targetedEntity;
            if (v2 != null && v2 != EventItemUse.player) {
               this.m30(v2);
            } else {
               ChatUtil.addChatMessage(
                  "§7Aim at an entity or give a nick: §f.spec <nick>"
               );
            }
         }
      }
   }

   private void info() {
      Entity v1 = Nr.getTarget();
      if (v1 == null) {
         ChatUtil.addChatMessage("§7You are not spectating anyone");
      } else {
         String result = v1.getName().getString();
         int v2 = v1.getId();
         String v3 = result;
         ChatUtil.addChatMessage("§7Target: §f" + v3 + " §8[" + v2 + "]");
         int v10 = (int)Math.sqrt(EventItemUse.player.squaredDistanceTo(v1));

         String v4 = this.m31(v1);
         int v5 = v10;
         ChatUtil.addChatMessage(
            "§7Distance: §f"
               + v5
               + " §8| §7terra: "
               + v4
         );
         int v11 = EventItemUse.world.getChunkManager().getLoadedChunkCount();
         int v6 = (int)EventItemUse.worldRenderer.getViewDistance();
         int v7 = v11;
         ChatUtil.addChatMessage(
            "§7Total client chunks: §f"
               + v7
               + " §8| §7render: §f"
               + v6
         );
      }
   }

   
}
