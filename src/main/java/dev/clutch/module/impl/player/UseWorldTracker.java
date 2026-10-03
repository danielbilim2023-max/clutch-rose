package dev.clutch.module.impl.player;

import java.util.ArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.IInstanceAccess;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.utils.misc.Uq;
import dev.clutch.module.setting.MultiSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.utils.misc.Up;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.utils.render.vs;
import dev.clutch.utils.system.Hu;
import dev.clutch.utils.system.Yt;
import dev.clutch.event.impl.EventSync;
import dev.clutch.event.impl.EventTick;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Use World Tracker",
   desc = "Heal cooldowns of all world players right above nicks",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class UseWorldTracker extends Module {
   public final BooleanSetting blur;
   public final BooleanSetting background;
   public final BooleanSetting debug;
   public final BooleanSetting names;
   public final MultiSetting items;
   private static final float ROW_H = 12.0F;
   private static final float FONT_SIZE = 6.0F;
   private static final float PADDING = 3.5F;
   private static final float GAP = 4.0F;

   public static UseWorldTracker get() {
      UseWorldTracker result = Uq.get(UseWorldTracker.class);

      return result;
   }

   public void render(DrawContext context, PlayerEntity player, float centerX, float topY) {
      if (this.isEnabled()) {
         ArrayList<IInstanceAccess.Hr> v5 = new ArrayList<>();

         for (IInstanceAccess.Hr v7 : IInstanceAccess.SettingVisibility(player.getUuid()).keySet()) {
            if (this.items.getValue(v7.label)) {
               v5.add(v7);
            }
         }

         if (!v5.isEmpty()) {
            Yt v20 = Hu.sf_regular;
            ArrayList<String> v21 = new ArrayList<>();
            ArrayList<String> v8 = new ArrayList<>();
            float v9 = 3.0F;

            for (IInstanceAccess.Hr v11 : v5) {
               String result;
               if (this.names.getValue()) {
                  String v17 = v11.label;
                  result = v17 + " ";
               } else {
                  result = "";
               }

               String v12 = result;
               String v13 = IInstanceAccess.format(IInstanceAccess.remaining(player.getUuid(), v11));
               v21.add(v12);
               v8.add(v13);
               v9 += v20.getWidth(v12, 6.0F) + v20.getWidth(v13, 6.0F) + 4.0F;
            }

            float v22 = centerX - v9 / 2.0F;
            float v23 = topY - 12.0F - 2.0F;
            if (this.background.getValue() && this.blur.getValue()) {
               vs.ws.blur(v22, v23, v9, 12.0F, 1.0F, 4.0F, Up.multAlpha(Up.getColor(0), 0.2F));
            } else if (this.background.getValue()) {
               vs.ys.rect(v22, v23, v9, 12.0F, Up.multAlpha(Up.getColor(0), 0.4F), 4.0F);
            }

            Client.get().render2D().flushAll();
            float v24 = v22 + 3.5F;
            float v25 = v23 + 6.0F - 3.65F;
            int v14 = 0;

            while (v14 < v5.size()) {
               String v15 = v21.get(v14);
               String v16 = v8.get(v14);
               if (!v15.isEmpty()) {
                  v20.draw(v15, v24, v25, 6.0F, Up.getColor(220));
                  v24 += v20.getWidth(v15, 6.0F);
               }

               v20.draw(v16, v24, v25, 6.0F, Up.client());
               float temp1 = v20.getWidth(v16, 6.0F);

               v24 += temp1 + 4.0F;
               v14++;
            }
         }
      }
   }

   @EventTarget
   public void onUpdate(EventTick event) {
      IInstanceAccess.tick(event);
   }

   @EventTarget
   public void onWorldLoad(EventSync event) {
      IInstanceAccess.clear();
   }

   @Override
   protected void onEnable() {

      Boolean result = this.debug.getValue();

      IInstanceAccess.debug = result;
   }

   @Override
   protected void onDisable() {
      IInstanceAccess.debug = false;

      
   }

   public UseWorldTracker() {
      BooleanSetting[] temp5 = new BooleanSetting[7];
      temp5[0] = new BooleanSetting(IInstanceAccess.Hr.NOTCH.label, true);
      temp5[1] = new BooleanSetting(IInstanceAccess.Hr.GAPPLE.label, true);
      temp5[2] = new BooleanSetting(IInstanceAccess.Hr.HEAL.label, true);
      temp5[3] = new BooleanSetting(IInstanceAccess.Hr.NAUSEA.label, true);
      temp5[4] = new BooleanSetting(IInstanceAccess.Hr.CHORUS.label, true);
      temp5[5] = new BooleanSetting(IInstanceAccess.Hr.KELP.label, false);
      temp5[6] = new BooleanSetting(IInstanceAccess.Hr.SCRAP.label, false);
      this.items = new MultiSetting(this, "Items", temp5);
      this.names = new BooleanSetting(this, "Names", true);
      this.background = new BooleanSetting(this, "Background", true);
      this.blur = new BooleanSetting(this, "Background blur", true).setVisible(() -> {

         return this.background.getValue();
      });
      this.debug = new BooleanSetting(this, "Detection logs", false).onAction(() -> {
         UseWorldTracker result = get();

         IInstanceAccess.debug = result.debug.getValue();
      });
   }

   
}
