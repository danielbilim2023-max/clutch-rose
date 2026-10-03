package dev.clutch.command.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import dev.clutch.auth.StrDec;
import dev.clutch.command.Command;
import dev.clutch.module.impl.render.BlockESP;
import dev.clutch.utils.ChatUtil;

import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public class BlockespCommand extends Command {
   public BlockespCommand() {
      super(
         "blockesp",
         ".blockesp <add|remove|list|clear> [block]",
         "Block ESP control"
      );
   }

   @Override
   public void execute(String[] args) {
      if (args.length < 1) {
         this.m20();
      } else {
         BlockESP v2 = BlockESP.getInstance();
         if (v2 == null) {
            ChatUtil.addChatMessage("§cBlock ESP module not found");
         } else {
            String v3 = args[0].toLowerCase();
            byte v4 = -1;
            switch (v3.hashCode()) {
               case -934610812:
                  if (v3.equals("remove")) {
                     v4 = 1;
                  }
                  break;
               case 96417:
                  if (v3.equals("add")) {
                     v4 = 0;
                  }
                  break;
               case 3322014:
                  if (v3.equals("list")) {
                     v4 = 2;
                  }
                  break;
               case 94746189:
                  if (v3.equals("clear")) {

                     v4 = 3;
                  }
            }

            switch (v4) {
               case 0:
                  if (args.length < 2) {
                     ChatUtil.addChatMessage("§7Usage: .blockesp add §f<block>");
                     return;
                  }

                  Block v18 = this.m19(args[1]);
                  if (v18 == null) {
                     String v6 = args[1];
                     ChatUtil.addChatMessage("§cBlock §f" + v6 + "§c not found");
                     return;
                  }

                  if (v2.addBlock(v18)) {
                     v2.rescan();
                     String v7 = args[1];
                     ChatUtil.addChatMessage("§a" + v7 + "§r added to Block ESP");
                  } else {
                     String v8 = args[1];
                     ChatUtil.addChatMessage("§7" + v8 + " already added");
                  }
                  break;
               case 1:
                  if (args.length < 2) {
                     ChatUtil.addChatMessage(
                        "§7Usage: .blockesp remove §f<block>"
                     );
                     return;
                  }

                  Block v17 = this.m19(args[1]);
                  if (v17 == null) {
                     String v9 = args[1];
                     ChatUtil.addChatMessage("§cBlock §f" + v9 + "§c not found");
                     return;
                  }

                  if (v2.removeBlock(v17)) {
                     String v10 = args[1];
                     ChatUtil.addChatMessage("§c" + v10 + "§r removed from Block ESP");
                  } else {
                     String v11 = args[1];
                     ChatUtil.addChatMessage("§7" + v11 + " was not added");
                  }
                  break;
               case 2:
                  if (v2.getTargetBlocks().isEmpty()) {
                     ChatUtil.addChatMessage("§7Block list empty");
                  } else {
                     String v16 = v2.getTargetBlocks().stream().map(b -> {
                        Identifier result = Registries.BLOCK.getId(b);

                        return result.getPath();
                     }).collect(Collectors.joining("§7, §a"));
                     int v13 = v2.getTargetBlocks().size();
                     ChatUtil.addChatMessage("§7Blocks §8[" + v13 + "§8]§r: §a" + v16);
                  }
                  break;
               case 3:
                  int v5 = v2.clearBlocks();
                  ChatUtil.addChatMessage(
                     "§7Deleted §f"
                        + v5
                        + "§7 blocks from Block ESP"
                  );
                  break;
               default:
                  this.m20();
            }
         }
      }
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {
      String[] v2 = subPrefix.split(" ", 2);
      String v3 = v2[0].toLowerCase();
      if (v2.length <= 1) {
         return List.of("add", "remove", "list", "clear").stream().filter(s -> {
            boolean var10000x = s.startsWith(v3);

            return var10000x;
         }).collect(Collectors.toList());
      } else if (!v3.equals("add") && !v3.equals("remove")) {
         return List.of();
      } else {
         String v4 = v2[1].toLowerCase();
         ArrayList v5 = new ArrayList();
         Iterator v6 = Registries.BLOCK.getIds().iterator();

         while (true) {
            boolean result = v6.hasNext();

            if (!result) {
               break;
            }

            Identifier v7 = (Identifier)v6.next();
            String v8 = v7.getPath();
            if (v8.startsWith(v4)) {
               v5.add(v3 + " " + v8);
               if (v5.size() >= 30) {
                  break;
               }
            }
         }

         return v5;
      }
   }

   private void m20() {
      ChatUtil.addChatMessage(
         "§7.blockesp add/remove §f<block> §8| §7.blockesp list §8| §7.blockesp clear"
      );
      
   }

   private Block m19(String name) {
      String v2 = name.toLowerCase();
      Identifier v3 = Identifier.tryParse(v2.contains(":") ? v2 : "minecraft:" + v2);
      if (v3 != null && Registries.BLOCK.containsId(v3)) {

         Block v4 = (Block)Registries.BLOCK.get(v3);
         if (v4 == Blocks.AIR && !v2.equals("air")) {

            if (!v2.equals("minecraft:air")) {
               return null;
            }
         }

         return v4;
      } else {
         return null;
      }
   }

   
}
