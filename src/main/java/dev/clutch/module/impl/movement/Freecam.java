package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import dev.clutch.event.EventTarget;
import dev.clutch.event.impl.EventPlayerInput;
import dev.clutch.event.impl.EventRaytrace;
import dev.clutch.event.impl.EventSendPacket;
import dev.clutch.event.impl.EventTick;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Freecam",
   category = Category.MOVEMENT,
   desc = "Move the camera freely without moving the player"
)
@Environment(EnvType.CLIENT)
public class Freecam extends Module {
   public final SliderSetting speed = new SliderSetting(this, "Speed", 1.0F, 0.1F, 10.0F, 0.1F);
   public final BooleanSetting continueWalking = new BooleanSetting(this, "Continue Walking", true);

   private static Freecam instance;

   private double camX, camY, camZ;
   private double prevX, prevY, prevZ;
   private float camYaw, camPitch;
   private float prevYaw, prevPitch;
   private Perspective savedPerspective;

   private boolean walkForward, walkBack, walkLeft, walkRight, walkJump, walkSneak;

   public Freecam() {
      super();
      instance = this;
   }

   public static Freecam getInstance() {
      return instance;
   }

   @Override
   protected void onEnable() {
      if (EventItemUse.player == null || EventItemUse.world == null) return;

      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      this.camX = this.prevX = cameraPos.x;
      this.camY = this.prevY = cameraPos.y;
      this.camZ = this.prevZ = cameraPos.z;
      this.camYaw = this.prevYaw = EventItemUse.player.getYaw();
      this.camPitch = this.prevPitch = EventItemUse.player.getPitch();

      this.savedPerspective = EventItemUse.options.getPerspective();
      if (this.savedPerspective.isFirstPerson()) {
         EventItemUse.options.setPerspective(Perspective.THIRD_PERSON_BACK);
      }

      this.walkForward = EventItemUse.options.forwardKey.isPressed();
      this.walkBack = EventItemUse.options.backKey.isPressed();
      this.walkLeft = EventItemUse.options.leftKey.isPressed();
      this.walkRight = EventItemUse.options.rightKey.isPressed();
      this.walkJump = EventItemUse.options.jumpKey.isPressed();
      this.walkSneak = EventItemUse.options.sneakKey.isPressed();
      this.releaseKeys();

      super.onEnable();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      this.releaseKeys();
      if (EventItemUse.options != null && this.savedPerspective != null) {
         EventItemUse.options.setPerspective(this.savedPerspective);
         this.savedPerspective = null;
      }
   }

   private void releaseKeys() {
      if (EventItemUse.options == null) return;
      EventItemUse.options.forwardKey.setPressed(false);
      EventItemUse.options.backKey.setPressed(false);
      EventItemUse.options.leftKey.setPressed(false);
      EventItemUse.options.rightKey.setPressed(false);
      EventItemUse.options.jumpKey.setPressed(false);
      EventItemUse.options.sneakKey.setPressed(false);
   }

   private boolean pressed(KeyBinding key) {
      if (EventItemUse.player == null) return false;
      try {
         InputUtil.Key bound = InputUtil.fromTranslationKey(key.getBoundKeyTranslationKey());
         long handle = EventItemUse.getWindow().getHandle();
         if (bound.getCategory() == InputUtil.Type.MOUSE) {
            return GLFW.glfwGetMouseButton(handle, bound.getCode()) == GLFW.GLFW_PRESS;
         }
         return GLFW.glfwGetKey(handle, bound.getCode()) == GLFW.GLFW_PRESS;
      } catch (Exception e) {
         return false;
      }
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.options == null) return;

      if (this.continueWalking.getValue()) {
         EventItemUse.options.forwardKey.setPressed(this.walkForward);
         EventItemUse.options.backKey.setPressed(this.walkBack);
         EventItemUse.options.leftKey.setPressed(this.walkLeft);
         EventItemUse.options.rightKey.setPressed(this.walkRight);
         EventItemUse.options.jumpKey.setPressed(this.walkJump);
         EventItemUse.options.sneakKey.setPressed(this.walkSneak);
      }

      double speedVal = this.speed.getValue();
      double mult = this.pressed(EventItemUse.options.sprintKey) ? 1.0 : 0.5;

      double rad = Math.toRadians(this.camYaw);
      double fwdX = -Math.sin(rad);
      double fwdZ = Math.cos(rad);
      double strafeX = -Math.cos(rad);
      double strafeZ = -Math.sin(rad);

      double dx = 0.0, dy = 0.0, dz = 0.0;
      boolean straight = false, side = false;

      if (this.pressed(EventItemUse.options.forwardKey)) {
         dx += fwdX * mult * speedVal;
         dz += fwdZ * mult * speedVal;
         straight = true;
      }
      if (this.pressed(EventItemUse.options.backKey)) {
         dx -= fwdX * mult * speedVal;
         dz -= fwdZ * mult * speedVal;
         straight = true;
      }
      if (this.pressed(EventItemUse.options.rightKey)) {
         dx += strafeX * mult * speedVal;
         dz += strafeZ * mult * speedVal;
         side = true;
      }
      if (this.pressed(EventItemUse.options.leftKey)) {
         dx -= strafeX * mult * speedVal;
         dz -= strafeZ * mult * speedVal;
         side = true;
      }
      if (straight && side) {
         double norm = 1.0 / Math.sqrt(2.0);
         dx *= norm;
         dz *= norm;
      }
      if (this.pressed(EventItemUse.options.jumpKey)) {
         dy += mult * speedVal;
      }
      if (this.pressed(EventItemUse.options.sneakKey)) {
         dy -= mult * speedVal;
      }

      this.prevX = this.camX;
      this.prevY = this.camY;
      this.prevZ = this.camZ;
      this.camX += dx;
      this.camY += dy;
      this.camZ += dz;
   }

   @EventTarget
   public void onLook(EventPlayerInput event) {
      if (EventItemUse.player == null) return;
      this.prevYaw = this.camYaw;
      this.prevPitch = this.camPitch;
      this.camYaw += (float) (event.getYaw() * 0.15);
      this.camPitch += (float) (event.getPitch() * 0.15);
      this.camPitch = MathHelper.clamp(this.camPitch, -90.0F, 90.0F);
      event.setCancelled(true);
   }

   @EventTarget
   public void onCameraPos(EventSendPacket event) {
      if (EventItemUse.player == null) return;
      float tickDelta = EventItemUse.getRenderTickCounter().getTickProgress(true);
      event.setPos(new Vec3d(
         MathHelper.lerp(tickDelta, this.prevX, this.camX),
         MathHelper.lerp(tickDelta, this.prevY, this.camY),
         MathHelper.lerp(tickDelta, this.prevZ, this.camZ)
      ));
   }

   @EventTarget
   public void onCameraRot(EventRaytrace event) {
      if (EventItemUse.player == null) return;
      float tickDelta = event.getPartialTicks();
      event.setYaw(MathHelper.lerp(tickDelta, this.prevYaw, this.camYaw));
      event.setPitch(MathHelper.lerp(tickDelta, this.prevPitch, this.camPitch));
   }
}
