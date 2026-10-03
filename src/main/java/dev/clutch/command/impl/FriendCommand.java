package dev.clutch.command.impl;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.command.Command;
import dev.clutch.utils.ChatUtil;
import dev.clutch.manager.FriendManager;

@Environment(EnvType.CLIENT)
public class FriendCommand extends Command {
   private static final List<String> SUBCOMMANDS = List.of("add", "remove", "list");

   public FriendCommand() {
      super(
         "friend",
         ".friend <add|remove|list> [name]",
         "Friend list"
      );
   }

   private void m25() {
      ChatUtil.addChatMessage("§7.friend add/remove §f<nick> §8| §7.friend list");
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {
      Stream<String> result = SUBCOMMANDS.stream();
      Predicate<String> temp1 = s -> {

         return s.startsWith(subPrefix.toLowerCase());
      };

      return result.filter(temp1).collect(Collectors.toList());
   }

   @Override
   public void execute(String[] args) {
      if (args.length == 0) {
         this.m25();
      } else {
         String v2 = args[0].toLowerCase();
         switch (v2) {
            case "add":
               if (args.length < 2) {
                  ChatUtil.addChatMessage("Usage: .friend add <nick>");
                  return;
               }

               String v16 = args[1];
               boolean v18 = Client.get().friendManager().add(v16);
               if (v18) {
                  ChatUtil.addChatMessage("§a" + v16 + "§r added as friend");
               } else {
                  ChatUtil.addChatMessage("§7" + v16 + " already friends");
               }
               break;
            case "remove":
               if (args.length < 2) {

                  ChatUtil.addChatMessage("Usage: .friend remove <nick>");
                  return;
               }

               String v15 = args[1];
               boolean v17 = Client.get().friendManager().remove(v15);
               if (v17) {
                  ChatUtil.addChatMessage("§c" + v15 + "§r removed from friends");
               } else {
                  ChatUtil.addChatMessage("§7" + v15 + " not friends");
               }
               break;
            case "list":
               FriendManager result = Client.get().friendManager();

               Set<String> v4 = result.getFriends();
               if (v4.isEmpty()) {
                  ChatUtil.addChatMessage("§7Friend list empty");
               } else {
                  String v5 = v4.stream().collect(Collectors.joining("§7, §a"));
                  int v11 = v4.size();
                  ChatUtil.addChatMessage("§7Friends §8[" + v11 + "§8]§r: §a" + v5);
               }
               break;
            default:
               this.m25();
         }
      }
   }

   
}
