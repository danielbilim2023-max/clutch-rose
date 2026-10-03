package dev.clutch.module.impl.player;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.Perspective;
import org.lwjgl.glfw.GLFW;
import dev.clutch.event.EventTarget;
import dev.clutch.utils.misc.Of;
import dev.clutch.module.setting.ModeSetting;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.auth.StrDec;
import dev.clutch.manager.rotation.AngleHelper;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.event.impl.EventPostMotion;
import dev.clutch.event.impl.EventRenderModel;

import dev.clutch.module.setting.SettingVisibility;
import dev.clutch.module.setting.Setting;
@ModuleAnnotation(
   name = "Free Look",
   desc = "Lets you freely rotate the camera.",
   category = Category.PLAYER
)
@Environment(EnvType.CLIENT)
public class FreeLook extends Module {
   private boolean f625;
   public SettingVisibility bind;
   public ModeSetting type = new ModeSetting(this, "Mode", "Hold", "Toggle");

   @EventTarget
   public void onTick(EventRenderModel event) {
      int v2 = this.bind.get();
      if (v2 <= 0) {

         if (this.f625) {
            this.m617();
         }
      } else {
         if (this.type.is("Hold")) {
            boolean v3 = EventItemUse.getWindow() != null && GLFW.glfwGetKey(EventItemUse.getWindow().getHandle(), v2) == 1;
            if (v3 && !this.f625) {
               this.m616();
            } else if (!v3 && this.f625) {
               this.m617();
            }
         }

         if (this.f625) {
            AngleHelper.active = true;
         }
      }
   }

   @EventTarget
   public void onKey(EventPostMotion event) {
      int v2 = this.bind.get();
      if (v2 > 0 && event.getKey() == v2) {
         if (this.type.is("Toggle")) {

            if (this.f625) {
               this.m617();
            } else {
               this.m616();
            }
         } else if (!this.f625) {
            this.m616();
         }
      }
   }

   private void m616() {
      if (EventItemUse.player != null) {

         this.f625 = true;
         AngleHelper.freeYaw = EventItemUse.player.getYaw();

         AngleHelper.freePitch = EventItemUse.player.getPitch();
         AngleHelper.forced = true;
         AngleHelper.active = true;

         EventItemUse.options.setPerspective(Perspective.THIRD_PERSON_BACK);
      }
   }

   @Override
   public void onDisable() {
      if (this.f625) {
         this.m617();
      }
   }

   public FreeLook() {
      this.bind = new SettingVisibility(this, "Key", -1);
   }

   private void m617() {
      this.f625 = false;

      AngleHelper.forced = false;
      AttackAura v1 = AttackAura.get();
      if (v1 == null || !v1.isEnabled()) {
         AngleHelper.active = false;
      }

      if (EventItemUse.options != null) {

         EventItemUse.options.setPerspective(Perspective.FIRST_PERSON);
      }
   }

   
}
