package dev.clutch.command.impl;

import dev.clutch.command.Command;
import dev.clutch.module.impl.donut.SchematicBuilder;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Chat control for {@link SchematicBuilder}: list/load schematics, set the origin, start/stop
 * placement, inspect remaining materials, trigger Go 2 procurement, and manage Go 3 progress
 * (resume / resetprogress).
 */
@Environment(EnvType.CLIENT)
public class SchematicCommand extends Command {
   private static final List<String> SUBCOMMANDS = List.of(
      "list", "folder", "load", "pos", "start", "stop", "gui", "info", "buy", "withdraw", "materials",
      "resume", "resetprogress");
   private static final String USAGE =
      ".schematic <list|folder|load|pos|start|stop|gui|info|buy|withdraw|materials|resume|resetprogress> [on|off]";

   public SchematicCommand() {
      super("schematic", USAGE, "Control the schematic builder");
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {
      String prefix = subPrefix == null ? "" : subPrefix.toLowerCase(Locale.ROOT);
      SchematicBuilder builder = SchematicBuilder.INSTANCE;
      if (prefix.startsWith("load ")) {
         String filter = prefix.substring(5);
         if (builder == null) return List.of();
         return builder.listSchematicFiles().stream()
            .map(name -> name.replace(" (unsupported)", ""))
            .filter(name -> name.toLowerCase(Locale.ROOT).startsWith(filter))
            .toList();
      }
      if (prefix.startsWith("buy ") || prefix.startsWith("withdraw ")) {
         String filter = prefix.substring(prefix.indexOf(' ') + 1);
         return List.of("on", "off").stream().filter(name -> name.startsWith(filter)).toList();
      }
      return SUBCOMMANDS.stream().filter(name -> name.startsWith(prefix)).toList();
   }

   @Override
   public void execute(String[] args) {
      SchematicBuilder builder = SchematicBuilder.INSTANCE;
      if (builder == null) {
         return;
      }
      if (args.length == 0) {
         builder.feedback("Usage: " + USAGE);
         return;
      }

      switch (args[0].toLowerCase(Locale.ROOT)) {
         case "list" -> {
            List<String> files = builder.listSchematicFiles();
            if (files.isEmpty()) {
               builder.feedback("No .schem files in " + builder.schematicsFolder());
            } else {
               builder.feedback("Schematics (" + files.size() + "): " + String.join(", ", files));
            }
         }
         case "folder" -> builder.openFolder();
         case "load" -> {
            if (args.length < 2) {
               builder.feedback("Usage: .schematic load <name>");
               return;
            }
            builder.requestLoad(args[1], false);
         }
         case "pos" -> builder.setOriginToPlayer();
         case "start" -> builder.startBuild();
         case "stop" -> builder.stopBuild();
         case "info" -> {
            builder.feedback(builder.infoSummary());
            builder.feedback("Use .schematic gui for the control panel");
         }
         case "gui" -> builder.openBuilderScreen();
         case "buy" -> builder.commandBuy(args.length > 1 ? args[1] : null);
         case "withdraw" -> builder.commandWithdraw(args.length > 1 ? args[1] : null);
         case "materials" -> builder.feedback(builder.materialsSummary());
         case "resume" -> builder.commandResume();
         case "resetprogress" -> builder.commandResetProgress();
         default -> builder.feedback("Usage: " + USAGE);
      }
   }
}
