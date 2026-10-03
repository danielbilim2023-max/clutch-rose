package dev.clutch.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.event.EventTarget;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.manager.FriendManager;
import dev.clutch.event.impl.EventItemUse;
import dev.clutch.utils.IMinecraft;

import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Name Protect",
   category = Category.OTHER,
   desc = "Hides your nickname"
)
@Environment(EnvType.CLIENT)
public class NameProtect extends Module {
   public BooleanSetting anarhy;
   public BooleanSetting friends = new BooleanSetting(this, "Hide friends", true);

   private void m1250(EventItemUse e) {
      Client result = Client.get();

      FriendManager v5 = result.friendManager();

      v5.getFriends().forEach(friend -> {
         e.replaceText(friend, "Friend");

         
      });
   }

   @EventTarget
   public void onEvent(EventItemUse e) {
      if (this.anarhy.getValue()) {
         e.replaceRegex("(?ui)Anarchy-(?:(?:1\\d{3})|(?:[1-9]\\d{0,2})|2000)", "clutch.fun");
      }

      e.replaceText(IMinecraft.EventItemUse.getSession().getUsername(), "clutch");
      e.replaceRegex("funtime", "Successful project");
      int temp3 = -1687568093;

      e.replaceRegex("FunTime.su", StrDec.d("UGLloOULaQF7o/6GDhUDN3TF/8RBUHOwy6/APmk=", temp3));
      e.replaceRegex("Anarchy", "HvH");
      if (this.friends.getValue()) {
         this.m1250(e);
      }
   }

   public NameProtect() {
      this.anarhy = new BooleanSetting(this, "Anarchy", false);
   }

   
}
