package dev.clutch.module.impl.movement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import dev.clutch.event.EventTarget;
import dev.clutch.Client;
import dev.clutch.event.impl.EventKeyInput;
import dev.clutch.event.impl.EventMouseButton;
import dev.clutch.event.impl.EventMouseScroll;
import dev.clutch.event.impl.EventPlayerInput;
import dev.clutch.event.impl.EventRaytrace;
import dev.clutch.event.impl.EventScreenOpen;
import dev.clutch.event.impl.EventSendPacket;
import dev.clutch.event.impl.EventTick;
import dev.clutch.mixin.MinecraftClientAccessor;
import dev.clutch.module.Category;
import dev.clutch.module.Module;
import dev.clutch.module.ModuleAnnotation;
import dev.clutch.module.impl.misc.FakePlayer;
import dev.clutch.module.setting.BooleanSetting;
import dev.clutch.module.setting.SliderSetting;

@ModuleAnnotation(
   name = "Freecam",
   category = Category.MOVEMENT,
   desc = "Move the camera freely without moving the player"
)
@Environment(EnvType.CLIENT)
public class Freecam extends Module {
   public final SliderSetting speed = new SliderSetting(this, "Speed", 1.0F, 1.0F, 10.0F, 0.1F);
   public final BooleanSetting continueWalking = new BooleanSetting(this, "Continue Walking", true);
   public final BooleanSetting smooth = new BooleanSetting(this, "Smooth", false);
   public final BooleanSetting keepCullingOff = new BooleanSetting(this, "Keep Culling Off", false);
   public final BooleanSetting fakePlayer = new BooleanSetting(this, "Fake Player", true);

   public static Freecam INSTANCE;

   public Vec3d currentPos = Vec3d.ZERO;
   public Vec3d prevPos = Vec3d.ZERO;
   public float yaw;
   public float pitch;
   public float prevYaw;
   public float prevPitch;

   private Perspective savedPerspective;
   private boolean savedChunkCulling = true;
   private double savedFovEffectScale = 1.0D;
   private boolean savedBobView = true;
   private double currentSpeed;
   private static final double ACCEL = 0.35D;
   private static final double DRAG = 0.88D;
   private double velX;
   private double velY;
   private double velZ;
   private boolean inFwd;
   private boolean inBack;
   private boolean inRight;
   private boolean inLeft;
   private boolean inUp;
   private boolean inDown;
   private boolean walkFwd;
   private boolean walkBack;
   private boolean walkRight;
   private boolean walkLeft;
   private boolean walkUp;
   private boolean walkDown;
   private boolean cullingHeldOff;
   private boolean fakePlayerOwned;

   public Freecam() {
      super();
      INSTANCE = this;
   }

   public static Freecam getInstance() {
      return INSTANCE;
   }

   @Override
   protected void onEnable() {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.options == null) {
         this.setEnabled(false);
         return;
      }

      try {
         this.savedChunkCulling = ((MinecraftClientAccessor) EventItemUse).clutch$getChunkCullingEnabled();
         ((MinecraftClientAccessor) EventItemUse).clutch$setChunkCullingEnabled(false);
      } catch (Throwable ignored) {
      }
      this.savedFovEffectScale = EventItemUse.options.getFovEffectScale().getValue();
      this.savedBobView = EventItemUse.options.getBobView().getValue();
      EventItemUse.options.getFovEffectScale().setValue(0.0D);
      EventItemUse.options.getBobView().setValue(false);

      this.yaw = EventItemUse.player.getYaw();
      this.pitch = EventItemUse.player.getPitch();
      this.savedPerspective = EventItemUse.options.getPerspective();
      this.currentSpeed = this.speed.getValue();
      Vec3d cameraPos = EventItemUse.gameRenderer.getCamera().getCameraPos();
      this.currentPos = cameraPos;
      this.prevPos = cameraPos;
      if (EventItemUse.options.getPerspective() == Perspective.THIRD_PERSON_FRONT) {
         this.yaw += 180.0F;
         this.pitch *= -1.0F;
      }

      this.prevYaw = this.yaw;
      this.prevPitch = this.pitch;
      if (this.continueWalking.getValue()) {
         this.walkFwd = EventItemUse.options.forwardKey.isPressed();
         this.walkBack = EventItemUse.options.backKey.isPressed();
         this.walkRight = EventItemUse.options.rightKey.isPressed();
         this.walkLeft = EventItemUse.options.leftKey.isPressed();
         this.walkUp = EventItemUse.options.jumpKey.isPressed();
         this.walkDown = EventItemUse.options.sneakKey.isPressed();
      }
      this.inFwd = EventItemUse.options.forwardKey.isPressed();
      this.inBack = EventItemUse.options.backKey.isPressed();
      this.inRight = EventItemUse.options.rightKey.isPressed();
      this.inLeft = EventItemUse.options.leftKey.isPressed();
      this.inUp = EventItemUse.options.jumpKey.isPressed();
      this.inDown = EventItemUse.options.sneakKey.isPressed();
      if (!this.continueWalking.getValue()) {
         this.releaseKeys();
      }
      this.velX = 0.0D;
      this.velY = 0.0D;
      this.velZ = 0.0D;
      this.fakePlayerOwned = false;
      if (this.fakePlayer.getValue()) {
         try {
            FakePlayer fp = Client.get().moduleManager().get(FakePlayer.class);
            if (fp != null && !fp.isEnabled()) {
               fp.setEnabled(true, false);
               this.fakePlayerOwned = true;
            }
         } catch (Throwable ignored) {
         }
      }

      super.onEnable();
   }

   @Override
   protected void onDisable() {
      if (EventItemUse.player != null) {
         this.walkFwd = false;
         this.walkBack = false;
         this.walkRight = false;
         this.walkLeft = false;
         this.walkUp = false;
         this.walkDown = false;
         this.velX = 0.0D;
         this.velY = 0.0D;
         this.velZ = 0.0D;
         this.releaseKeys();
         this.prevPos = this.currentPos;
         this.prevYaw = this.yaw;
         this.prevPitch = this.pitch;
         this.cullingHeldOff = true;
         if (this.fakePlayerOwned) {
            this.fakePlayerOwned = false;
            try {
               FakePlayer fp = Client.get().moduleManager().get(FakePlayer.class);
               if (fp != null && fp.isEnabled()) {
                  fp.setEnabled(false, false);
               }
            } catch (Throwable ignored) {
            }
         }
         super.onDisable();
      }
      if (EventItemUse.options != null) {
         EventItemUse.options.setPerspective(this.savedPerspective != null ? this.savedPerspective : Perspective.FIRST_PERSON);
         this.savedPerspective = null;
         try {
            EventItemUse.options.getFovEffectScale().setValue(this.savedFovEffectScale);
            EventItemUse.options.getBobView().setValue(this.savedBobView);
         } catch (Exception ignored) {
         }
         if (!this.holdingCullingOff()) {
            try {
               ((MinecraftClientAccessor) EventItemUse).clutch$setChunkCullingEnabled(this.savedChunkCulling);
            } catch (Throwable ignored) {
            }
         }
      }
   }

   private boolean holdingCullingOff() {
      return this.cullingHeldOff && this.keepCullingOff.getValue();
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

   private static int boundKeyCode(KeyBinding key) {
      try {
         InputUtil.Key bound = InputUtil.fromTranslationKey(key.getBoundKeyTranslationKey());
         return bound.getCategory() == InputUtil.Type.KEYSYM ? bound.getCode() : -1;
      } catch (Exception e) {
         return -1;
      }
   }

   private static int boundMouseCode(KeyBinding key) {
      try {
         InputUtil.Key bound = InputUtil.fromTranslationKey(key.getBoundKeyTranslationKey());
         return bound.getCategory() == InputUtil.Type.MOUSE ? bound.getCode() : -1;
      } catch (Exception e) {
         return -1;
      }
   }

   private static boolean isF3Held() {
      try {
         return GLFW.glfwGetKey(EventItemUse.getWindow().getHandle(), GLFW.GLFW_KEY_F3) == GLFW.GLFW_PRESS;
      } catch (Exception e) {
         return false;
      }
   }


   @EventTarget
   public void onScreenOpen(EventScreenOpen event) {
      this.releaseKeys();
      this.prevPos = this.currentPos;
      this.prevYaw = this.yaw;
      this.prevPitch = this.pitch;
   }

   @EventTarget
   public void onTick(EventTick event) {
      if (EventItemUse.player == null || EventItemUse.world == null || EventItemUse.options == null) return;

      Entity cameraEntity = EventItemUse.getCameraEntity();
      if (cameraEntity != null && cameraEntity.isInsideWall()) {
         cameraEntity.noClip = true;
      }

      if (this.continueWalking.getValue()) {
         EventItemUse.options.forwardKey.setPressed(this.walkFwd);
         EventItemUse.options.backKey.setPressed(this.walkBack);
         EventItemUse.options.rightKey.setPressed(this.walkRight);
         EventItemUse.options.leftKey.setPressed(this.walkLeft);
         EventItemUse.options.jumpKey.setPressed(this.walkUp);
         EventItemUse.options.sneakKey.setPressed(this.walkDown);
      }
      if (this.savedPerspective != null && !this.savedPerspective.isFirstPerson()) {
         EventItemUse.options.setPerspective(Perspective.FIRST_PERSON);
      }

      Vec3d fwd = Vec3d.fromPolar(0.0F, this.yaw);
      Vec3d rgt = Vec3d.fromPolar(0.0F, this.yaw + 90.0F);
      double mult = EventItemUse.options.sprintKey.isPressed() ? 1.0D : 0.5D;
      double dx = 0.0D;
      double dy = 0.0D;
      double dz = 0.0D;
      boolean straight = false;
      boolean side = false;

      if (this.inFwd) {
         dx += fwd.x * mult * this.currentSpeed;
         dz += fwd.z * mult * this.currentSpeed;
         straight = true;
      }
      if (this.inBack) {
         dx -= fwd.x * mult * this.currentSpeed;
         dz -= fwd.z * mult * this.currentSpeed;
         straight = true;
      }
      if (this.inRight) {
         dx += rgt.x * mult * this.currentSpeed;
         dz += rgt.z * mult * this.currentSpeed;
         side = true;
      }
      if (this.inLeft) {
         dx -= rgt.x * mult * this.currentSpeed;
         dz -= rgt.z * mult * this.currentSpeed;
         side = true;
      }
      if (straight && side) {
         double norm = 1.0D / Math.sqrt(2.0D);
         dx *= norm;
         dz *= norm;
      }
      if (this.inUp) {
         dy += mult * this.currentSpeed;
      }
      if (this.inDown) {
         dy -= mult * this.currentSpeed;
      }

      this.prevPos = this.currentPos;
      if (this.smooth.getValue()) {
         boolean moving = this.inFwd || this.inBack || this.inRight || this.inLeft || this.inUp || this.inDown;
         if (moving) {
            this.velX += (dx - this.velX) * ACCEL;
            this.velY += (dy - this.velY) * ACCEL;
            this.velZ += (dz - this.velZ) * ACCEL;
         } else {
            this.velX *= DRAG;
            this.velY *= DRAG;
            this.velZ *= DRAG;
            if (this.velX * this.velX + this.velY * this.velY + this.velZ * this.velZ < 1.0E-6D) {
               this.velX = 0.0D;
               this.velY = 0.0D;
               this.velZ = 0.0D;
            }
         }
         this.currentPos = new Vec3d(
            this.currentPos.x + this.velX,
            this.currentPos.y + this.velY,
            this.currentPos.z + this.velZ
         );
      } else {
         this.velX = dx;
         this.velY = dy;
         this.velZ = dz;
         this.currentPos = new Vec3d(
            this.currentPos.x + dx,
            this.currentPos.y + dy,
            this.currentPos.z + dz
         );
      }
   }

   @EventTarget
   public void onKeyInput(EventKeyInput event) {
      if (EventItemUse.player == null || EventItemUse.options == null) return;
      if (isF3Held()) return;
      int code = event.getKey();
      boolean down = event.getAction() != 0;
      boolean matched = false;
      if (boundKeyCode(EventItemUse.options.forwardKey) == code && code != -1) {
         this.inFwd = down;
         EventItemUse.options.forwardKey.setPressed(false);
         matched = true;
      } else if (boundKeyCode(EventItemUse.options.backKey) == code && code != -1) {
         this.inBack = down;
         EventItemUse.options.backKey.setPressed(false);
         matched = true;
      } else if (boundKeyCode(EventItemUse.options.rightKey) == code && code != -1) {
         this.inRight = down;
         EventItemUse.options.rightKey.setPressed(false);
         matched = true;
      } else if (boundKeyCode(EventItemUse.options.leftKey) == code && code != -1) {
         this.inLeft = down;
         EventItemUse.options.leftKey.setPressed(false);
         matched = true;
      } else if (boundKeyCode(EventItemUse.options.jumpKey) == code && code != -1) {
         this.inUp = down;
         EventItemUse.options.jumpKey.setPressed(false);
         matched = true;
      } else if (boundKeyCode(EventItemUse.options.sneakKey) == code && code != -1) {
         this.inDown = down;
         EventItemUse.options.sneakKey.setPressed(false);
         matched = true;
      }
      if (matched) {
         event.setCancelled(true);
      }
   }

   @EventTarget
   public void onMouseInput(EventMouseButton event) {
      if (EventItemUse.player == null || EventItemUse.options == null) return;
      if (isF3Held()) return;
      int button = event.getButton();
      boolean down = event.getAction() != 0;
      boolean matched = false;
      if (boundMouseCode(EventItemUse.options.forwardKey) == button && button != -1) {
         this.inFwd = down;
         EventItemUse.options.forwardKey.setPressed(false);
         matched = true;
      } else if (boundMouseCode(EventItemUse.options.backKey) == button && button != -1) {
         this.inBack = down;
         EventItemUse.options.backKey.setPressed(false);
         matched = true;
      } else if (boundMouseCode(EventItemUse.options.rightKey) == button && button != -1) {
         this.inRight = down;
         EventItemUse.options.rightKey.setPressed(false);
         matched = true;
      } else if (boundMouseCode(EventItemUse.options.leftKey) == button && button != -1) {
         this.inLeft = down;
         EventItemUse.options.leftKey.setPressed(false);
         matched = true;
      } else if (boundMouseCode(EventItemUse.options.jumpKey) == button && button != -1) {
         this.inUp = down;
         EventItemUse.options.jumpKey.setPressed(false);
         matched = true;
      } else if (boundMouseCode(EventItemUse.options.sneakKey) == button && button != -1) {
         this.inDown = down;
         EventItemUse.options.sneakKey.setPressed(false);
         matched = true;
      }
      if (matched) {
         event.setCancelled(true);
      }
   }

   @EventTarget
   public void onScrollWheel(EventMouseScroll event) {
      if (EventItemUse.currentScreen != null) return;
      this.currentSpeed += event.getVertical() * 0.25D * this.currentSpeed;
      if (this.currentSpeed < 0.1D) {
         this.currentSpeed = 0.1D;
      }
      event.setCancelled(true);
   }

   public void updateRotation(double dx, double dy) {
      this.prevYaw = this.yaw;
      this.prevPitch = this.pitch;
      this.yaw = (float) ((double) this.yaw + dx);
      this.pitch = (float) ((double) this.pitch + dy);
      this.pitch = MathHelper.clamp(this.pitch, -90.0F, 90.0F);
   }

   public double getInterpolatedX(float td) {
      return MathHelper.lerp((double) td, this.prevPos.x, this.currentPos.x);
   }

   public double getInterpolatedY(float td) {
      return MathHelper.lerp((double) td, this.prevPos.y, this.currentPos.y);
   }

   public double getInterpolatedZ(float td) {
      return MathHelper.lerp((double) td, this.prevPos.z, this.currentPos.z);
   }

   public double getInterpolatedYaw(float td) {
      return MathHelper.lerpAngleDegrees(td, this.prevYaw, this.yaw);
   }

   public double getInterpolatedPitch(float td) {
      return MathHelper.lerpAngleDegrees(td, this.prevPitch, this.pitch);
   }

   @EventTarget
   public void onLook(EventPlayerInput event) {
      if (EventItemUse.player == null) return;
      this.updateRotation(event.getYaw() * 0.15D, event.getPitch() * 0.15D);
      event.setCancelled(true);
   }

   @EventTarget
   public void onCameraPos(EventSendPacket event) {
      if (EventItemUse.player == null) return;
      float tickDelta = EventItemUse.getRenderTickCounter().getTickProgress(true);
      event.setPos(new Vec3d(
         this.getInterpolatedX(tickDelta),
         this.getInterpolatedY(tickDelta),
         this.getInterpolatedZ(tickDelta)
      ));
   }

   @EventTarget
   public void onCameraRot(EventRaytrace event) {
      if (EventItemUse.player == null) return;
      float tickDelta = event.getPartialTicks();
      event.setYaw((float) this.getInterpolatedYaw(tickDelta));
      event.setPitch((float) this.getInterpolatedPitch(tickDelta));
   }
}
