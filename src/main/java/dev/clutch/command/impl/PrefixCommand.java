package dev.clutch.command.impl;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.command.Command;
import dev.clutch.utils.ChatUtil;

import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public class PrefixCommand extends Command {
   public PrefixCommand() {
      super(
         "prefix",
         ".prefix <symbol>",
         "Change command prefix"
      );
   }

   @Override
   public void execute(String[] args) {
      if (args.length != 0) {

         if (!args[0].isEmpty()) {
            char v9 = args[0].charAt(0);
            Client.get().commandManager().setPrefix(v9);

            StringBuilder result = new StringBuilder();

            ChatUtil.addChatMessage(
               result.append("§7Prefix changed to: §a").append(v9).toString()
            );
            return;
         }
      }

      char v2 = Client.get().commandManager().getPrefix();
      ChatUtil.addChatMessage("§7Current prefix: §a" + v2);
      ChatUtil.addChatMessage(
         "§7Usage: "
            + v2
            + "prefix <symbol>"
      );
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {
      return List.of();
   }

   
}
