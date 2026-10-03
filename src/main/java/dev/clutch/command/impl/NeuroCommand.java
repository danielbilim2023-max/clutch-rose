package dev.clutch.command.impl;

import java.nio.file.Files;
import java.util.List;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.auth.StrDec;
import dev.clutch.command.Command;
import dev.clutch.utils.ChatUtil;
import dev.clutch.utils.rotation.Kd;
import dev.clutch.utils.rotation.Md;

import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public class NeuroCommand extends Command {
   private static final List<String> SUBCOMMANDS;

   static {
      String[] result = new String[13];
      result[0] = "create";
      result[1] = "select";
      result[2] = "load";
      result[3] = "save";
      result[4] = "dir";
      result[5] = "rec";
      result[6] = "live";
      result[7] = "stoprec";
      result[8] = "stop";
      result[9] = "train";
      result[10] = "list";
      result[11] = "delete";
      result[12] = "info";
      SUBCOMMANDS = List.of(result);
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {

      return SUBCOMMANDS.stream().filter(s -> {
         return s.startsWith(subPrefix.toLowerCase());
      }).collect(Collectors.toList());
   }

   @Override
   public void execute(String[] args) {
      if (args.length == 0) {
         this.help();
      } else {
         Kd v2 = Kd.get();
         String v3 = args[0].toLowerCase();
         int v4 = -1;
         switch (v3.hashCode()) {
            case -1884317362:
               if (v3.equals("stoprec")) {
                  v4 = 7;
               }
               break;
            case -1352294148:

               if (v3.equals("create")) {
                  v4 = 0;
               }
               break;
            case -1335458389:
               if (v3.equals("delete")) {
                  v4 = 10;
               }
               break;
            case -906021636:
               if (v3.equals("select")) {
                  v4 = 1;
               }
               break;
            case 99469:
               if (v3.equals("dir")) {
                  v4 = 4;
               }
               break;
            case 112784:
               if (v3.equals("rec")) {
                  v4 = 5;
               }
               break;
            case 3237038:
               if (v3.equals("info")) {
                  v4 = 12;
               }
               break;
            case 3322014:
               if (v3.equals("list")) {
                  v4 = 11;
               }
               break;
            case 3322092:
               if (v3.equals("live")) {
                  v4 = 6;
               }
               break;
            case 3327206:
               if (v3.equals("load")) {
                  v4 = 2;
               }
               break;
            case 3522941:
               if (v3.equals("save")) {
                  v4 = 3;
               }
               break;
            case 3540994:
               if (v3.equals("stop")) {
                  v4 = 8;
               }
               break;
            case 110621192:
               if (v3.equals("train")) {
                  v4 = 9;
               }
         }

         switch (v4) {
            case 0:
               if (args.length < 2) {
                  ChatUtil.addChatMessage("§7Usage: §f.neuro create <name>");
                  return;
               }

               if (v2.create(args[1])) {
                  String v11;
                  String v12 = v11 = args[1];
                  ChatUtil.addChatMessage(
                     "§a[Neuro] §7Model §f"
                        + v12
                        + "§7 created. Start recording: §f.neuro rec "
                        + v11
                  );
               } else {
                  String v13;
                  String v14 = v13 = args[1];
                  ChatUtil.addChatMessage(
                     "§cModel §f"
                        + v14
                        + "§c already exists. Select: §f.neuro select "
                        + v13
                  );
               }
               break;
            case 1:
               if (args.length < 2) {
                  ChatUtil.addChatMessage("§7Usage: §f.neuro select <name>");
                  return;
               }

               if (v2.select(args[1])) {
                  String v15 = args[1];
                  ChatUtil.addChatMessage(
                     "§a[Neuro] §7Model activated §f"
                        + v15
                        + " §7for Neuro rotation"
                  );
               } else {
                  String v16 = args[1];
                  ChatUtil.addChatMessage("§cModel §f" + v16 + "§c not found");
               }
               break;
            case 2:
               if (args.length < 2) {
                  ChatUtil.addChatMessage("§7Usage: §f.neuro load <name>");
                  return;
               }

               if (v2.load(args[1])) {
                  String v17 = args[1];
                  ChatUtil.addChatMessage(
                     "§a[Neuro] §7Model loaded §f"
                        + v17
                        + " §7for Neuro rotation"
                  );
               } else {
                  String v47 = args[1];
                  String v18 = String.valueOf(Md.DIR);
                  String v19 = v47;
                  ChatUtil.addChatMessage(
                     "§c[Neuro] Model §f"
                        + v19
                        + "§c not found in folder "
                        + v18
                  );
               }
               break;
            case 3:
               String v43 = args.length >= 2 ? args[1] : null;
               if (v2.isRecording()) {
                  v2.stopRecording(v43);
               } else {
                  v2.save(v43);
               }
               break;
            case 4:
               try {
                  Files.createDirectories(Md.DIR);
                  String v42 = Md.DIR.toAbsolutePath().toString();
                  if (com.sun.jna.Platform.isWindows()) {
                     new ProcessBuilder("explorer.exe", v42).start();
                  } else {
                     new ProcessBuilder("xdg-open", v42).start();
                  }
                  ChatUtil.addChatMessage(
                     "§a[Neuro] §7Recordings folder opened: §f" + v42
                  );
               } catch (Exception v35) {
                  String v21 = String.valueOf(Md.DIR.toAbsolutePath());
                  ChatUtil.addChatMessage(
                     "§c[Neuro] Failed to open folder: " + v21
                  );
               }
               break;
            case 5:
               String v41 = args.length >= 2 ? args[1] : null;
               v2.startDummyTrain(v41);
               break;
            case 6:
               String v40 = args.length >= 2 ? args[1] : null;
               v2.startLiveRecord(v40);
               break;
            case 7:
            case 8:
               String v39 = args.length >= 2 ? args[1] : null;
               v2.stopRecording(v39);
               break;
            case 9:
               if (v2.isRecording()) {
                  ChatUtil.addChatMessage(
                     "§7[Neuro] Recording active. First §f.neuro stoprec§7, then §f.neuro train <name> [epochs]"
                  );
                  return;
               }

               String v38 = null;
               int v44 = 0;
               if (args.length >= 2) {
                  try {
                     v44 = Integer.parseInt(args[1]);
                  } catch (NumberFormatException v36) {
                     v38 = args[1];
                     if (args.length >= 3) {
                        try {
                           v44 = Integer.parseInt(args[2]);
                        } catch (NumberFormatException v34) {
                        }
                     }
                  }
               }

               v2.startLearn(v38, v44);
               break;
            case 10:
               if (args.length < 2) {
                  ChatUtil.addChatMessage("§7Usage: §f.neuro delete <name>");
                  return;
               }

               if (v2.delete(args[1])) {
                  String v22 = args[1];
                  ChatUtil.addChatMessage("§c[Neuro] §7Model §f" + v22 + "§7 deleted");
               } else {
                  String v23 = args[1];
                  ChatUtil.addChatMessage("§cModel §f" + v23 + "§c not found");
               }
               break;
            case 11:
               if (v2.all().isEmpty()) {
                  ChatUtil.addChatMessage("§7No models. §f.neuro create <name>");
                  return;
               }

               ChatUtil.addChatMessage("§a[Neuro] §7Model list:");

               for (Md v6 : v2.all()) {
                  boolean v7 = v6 == v2.getCurrent();
                  String v45;
                  if (v6.loss < 0.0) {
                     v45 = "§cnot trained";
                  } else {
                     String v24 = String.format("%.5f", v6.loss);
                     v45 = "§atrained §7(loss §f" + v24 + "§7)";
                  }

                  String v8 = v45;
                  String v9 = v7 ? "§a▶ " : "§7  ";
                  int v46 = v6.multiPointCount();
                  int v25 = v6.trajCount();
                  int v26 = v6.strokeCount();
                  int v27 = v46;
                  String v10 = " §8| multipoints: §f"
                     + v27
                     + " §8| strokes: §f"
                     + v26
                     + " §8| trajectory: §f"
                     + v25;
                  int v30 = v6.samples;
                  String v31 = v6.name;
                  ChatUtil.addChatMessage(v9 + "§f" + v31 + " §7— §f" + v30 + " §7samples | " + v8 + v10);
               }
               break;
            case 12:
               Md v5 = v2.getCurrent();
               if (v5 == null) {
                  ChatUtil.addChatMessage("§7No model selected");
                  return;
               }

               String result = "§a[Neuro] §f%s§7 — samples: §f%d§7, multipoints: §f%d§7, strokes: §f%d§7, trajectory: §f%d§7, error: §f%s§7, recording: §f%s§7, training: §f%s";
               Object[] temp1 = new Object[8];
               temp1[0] = v5.name;
               temp1[1] = v5.samples;
               temp1[2] = v5.multiPointCount();
               temp1[3] = v5.strokeCount();
               temp1[4] = v5.trajCount();
               temp1[5] = v5.loss < 0.0 ? "—" : String.format("%.4f", v5.loss);
               temp1[6] = v2.isRecording() ? v2.getRecordType().name() : "no";
               temp1[7] = v2.isLearning() ? "yes" : "no";
               ChatUtil.addChatMessage(String.format(result, temp1));
               break;
            default:
               this.help();
         }
      }
   }

   private void help() {
      ChatUtil.addChatMessage("§a=== Clutch NeuroAura ===");
      ChatUtil.addChatMessage("§71. §f.neuro create <name> §8— create a model");

      ChatUtil.addChatMessage(
         "§72. §f.neuro rec [name] §8— record on bot §7| §f.neuro live [name] §8— record PvP"
      );
      ChatUtil.addChatMessage(
         "§7   §f.neuro save [name] §8— save recording / model §7| §f.neuro stoprec §8— stop"
      );
      ChatUtil.addChatMessage(
         "§73. §f.neuro train [name] [epochs] §8— train (default 2000)"
      );
      ChatUtil.addChatMessage(
         "§74. §f.neuro load <name> §7(or select) §8— activate model"
      );
      ChatUtil.addChatMessage(
         "§75. §f.neuro list §8— list §7| §f.neuro dir §8— open recordings folder"
      );

      ChatUtil.addChatMessage(
         StrDec.d("Xx4/PAbsRzjRfXx1t5SAhS0IEFuondF3s7+WeCcd5XG3tpgAADANppzrDiganrzdmRQWRzhw24T8k85u+RxdV6icqjVYdTupiKMA5yrUP2G5bK6+ufgbSjCGn8SWEwQ=", -1336559298)
      );
   }

   public NeuroCommand() {
      super(
         "neuro",
         ".neuro <create|select|load|save|dir|rec|live|stoprec|train|list|delete|info> [name] [epochs]",
         "Neuro rotation: models, recording and training (Src1 port)"
      );
   }

   
}
