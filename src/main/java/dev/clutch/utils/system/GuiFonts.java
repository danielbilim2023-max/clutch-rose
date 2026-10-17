package dev.clutch.utils.system;

import dev.clutch.Client;
import dev.clutch.module.impl.render.ClickGui;

/** Font selection for client menus only; HUDs keep their own typography. */
public final class GuiFonts {
   private GuiFonts() {
   }

   public static Yt regular() {
      return switch (selection()) {
         case "Aeonik" -> Hu.aeonik;
         case "SF Pro" -> Hu.sf_regular;
         case "Inter SemiBold" -> Hu.inter_semibold;
         default -> Hu.inter_regular;
      };
   }

   public static Yt bold() {
      return switch (selection()) {
         case "Aeonik" -> Hu.aeonik;
         case "SF Pro" -> Hu.sf_bold;
         case "Inter SemiBold" -> Hu.inter_semibold;
         default -> Hu.inter_semibold;
      };
   }

   private static String selection() {
      Client client = Client.get();
      if (client == null || client.moduleManager() == null) return "Inter";
      ClickGui module = client.moduleManager().get(ClickGui.class);
      return module == null || module.guiFont == null ? "Inter" : module.guiFont.getValue();
   }
}
