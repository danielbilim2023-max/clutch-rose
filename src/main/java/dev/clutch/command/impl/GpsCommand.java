package dev.clutch.command.impl;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.Identifier;
import org.joml.Vector2f;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.command.Command;
import dev.clutch.utils.render.pt;
import dev.clutch.utils.IMinecraft;
import dev.clutch.utils.ChatUtil;
import dev.clutch.utils.system.Hu;
import dev.clutch.event.impl.EventReceivePacket;

import dev.clutch.utils.misc.To;
@Environment(EnvType.CLIENT)
public class GpsCommand extends Command implements IMinecraft {
   private static final float RADIUS = 30.0F;
   private static final Identifier ARROW_TEX = Identifier.of("client", "textures/arrow.png");
   private Vector2f f1 = null;
   private static final float SIZE = 20.0F;
   public static GpsCommand INSTANCE;
   /** When true the legacy floating arrow is hidden and the new HUD element draws it instead. */
   public static boolean hudMode;

   public boolean hasTarget() {
      return this.f1 != null;
   }

   public float targetX() {
      return this.f1 == null ? 0.0F : this.f1.x;
   }

   public float targetZ() {
      return this.f1 == null ? 0.0F : this.f1.y;
   }

   @EventTarget(
      priority = -500
   )
   public void onDisplay(EventReceivePacket e) {
      if (hudMode) {
         return;
      }
      if (EventItemUse.player != null && EventItemUse.world != null) {
         if (this.f1 != null) {
            if (!EventItemUse.options.hudHidden) {
               if (EventItemUse.options.getPerspective().equals(Perspective.FIRST_PERSON)) {
                  double v2 = (double)this.f1.x + 0.5 - EventItemUse.player.getX();
                  double v4 = (double)this.f1.y + 0.5 - EventItemUse.player.getZ();
                  int v6 = (int)Math.sqrt(v2 * v2 + v4 * v4);
                  float v7 = 2.0F;
                  float v8 = (float)EventItemUse.getWindow().getScaleFactor();
                  float v9 = v7 / v8;
                  int v10 = (int)((float)EventItemUse.getWindow().getScaledWidth() / v9);
                  int v11 = (int)((float)EventItemUse.getWindow().getScaledHeight() / v9);
                  float v12 = (float)v10 / 2.0F;
                  float v13 = (float)v11 / 2.0F - 90.0F;
                  float v14 = (float)(-(Math.atan2(v2, v4) * (180.0 / Math.PI)));
                  float v15 = v14 - EventItemUse.gameRenderer.getCamera().getYaw();
                  float v16 = (float)Math.toRadians((double)v15);

                  float v17 = v13 - 30.0F;
                  float v18 = v17 + 10.0F - v13;
                  float v19 = v12 - v18 * (float)Math.sin((double)v16);
                  float temp1 = v18 * (float)Math.cos((double)v16);

                  float v20 = v13 + temp1;
                  int v21 = Up.fade(1);
                  pt v26 = Client.get().render2D().getTexturePipeline();

                  v26.drawGlowTexture(
                     ARROW_TEX,
                     v19 - 10.0F,
                     v20 - 10.0F,
                     20.0F,
                     20.0F,
                     0.0F,
                     0.0F,
                     1.0F,
                     1.0F,
                     new int[]{v21, v21, v21, v21},
                     new float[]{0.0F, 0.0F, 0.0F, 0.0F},
                     1.0F,
                     v15
                  );
                  Hu.sf_regular.drawCentered(v6 + "m", v19, v20 + 10.0F + 4.0F, 6.0F, Up.getColor(255, 0.85F));
               }
            }
         }
      }
   }

   @Override
   public void execute(String[] args) {
      if (args.length == 0) {
         this.m27();
      } else {
         String result = args[0].toLowerCase();

         String v2 = result;
         switch (v2) {
            case "set":
               if (args.length < 3) {
                  ChatUtil.addChatMessage("§7Usage: §f.gps set <x> <z>");
                  return;
               }

               try {
                  float v4 = Float.parseFloat(args[1]);
                  float v5 = Float.parseFloat(args[2]);
                  this.f1 = new Vector2f(v4, v5);
                  int v11 = (int)v4;
                  int v6 = (int)v5;
                  int v7 = v11;
                  ChatUtil.addChatMessage("§aGPS §7→ §f" + v7 + "§7, §f" + v6);
               } catch (NumberFormatException v10) {

                  ChatUtil.addChatMessage("§cError: invalid coordinates");
               }
               break;
            case "off":
               this.f1 = null;
               ChatUtil.addChatMessage("§7GPS reset");
               break;
            default:
               this.m27();
         }
      }
   }

   @Override
   public List<String> getSuggestions(String subPrefix) {
      List<String> result = List.of("set", "off");

      return result.stream().filter(s -> {

         return s.startsWith(subPrefix.toLowerCase());
      }).toList();
   }

   public GpsCommand() {
      super(
         "gps",
         ".gps <set|off> <x> <z>",
         "On-screen arrow leading to coordinates"
      );
      INSTANCE = this;
      Client.eventHandler().subscribe(this);
   }

   private void m27() {
      int temp1 = -1446472440;

      ChatUtil.addChatMessage(StrDec.d("aTKiPXmQa6ZD2Ol6kb5Sfth23V/U9FAoawsZevjCZorkChOcxvuQrI5xSIf6", temp1));
   }

   
}
