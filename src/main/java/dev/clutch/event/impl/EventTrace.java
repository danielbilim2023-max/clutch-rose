package dev.clutch.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import dev.clutch.auth.StrDec;
import dev.clutch.utils.misc.Rc;

@Environment(EnvType.CLIENT)
public class EventTrace extends Rc {
   private final float f67;
   private final MatrixStack f66;
   private final Matrix4f f68;
   private final Vec3d cameraPos;
   private final float cameraYaw;
   private final float cameraPitch;

   public MatrixStack getMatrixStack() {

      return this.f66;
   }

   public EventTrace(MatrixStack matrixStack, float tickDelta) {
      this.f66 = matrixStack;
      this.f67 = tickDelta;
      this.f68 = new Matrix4f();
      this.cameraPos = null;
      this.cameraYaw = 0.0F;
      this.cameraPitch = 0.0F;
   }

   public float getTickDelta() {
      return this.f67;
   }

   public EventTrace(MatrixStack matrixStack, float tickDelta, Matrix4f projectionMatrix) {
      this.f66 = matrixStack;
      this.f67 = tickDelta;
      this.f68 = projectionMatrix;
      this.cameraPos = null;
      this.cameraYaw = 0.0F;
      this.cameraPitch = 0.0F;
   }

   public EventTrace(MatrixStack matrixStack, float tickDelta, Matrix4f projectionMatrix,
                     Vec3d cameraPos, float cameraYaw, float cameraPitch) {
      this.f66 = matrixStack;
      this.f67 = tickDelta;
      this.f68 = projectionMatrix;
      this.cameraPos = cameraPos;
      this.cameraYaw = cameraYaw;
      this.cameraPitch = cameraPitch;
   }

   public Matrix4f getProjectionMatrix() {
      return this.f68;
   }

   public Vec3d getCameraPos() {
      return this.cameraPos;
   }

   public float getCameraYaw() {
      return this.cameraYaw;
   }

   public float getCameraPitch() {
      return this.cameraPitch;
   }

   
}
