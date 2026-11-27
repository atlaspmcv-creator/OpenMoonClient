import net.minecraft.util.MathHelper;

public class ScaffoldRotationState {
   private final Vector2f previousRotation = new Vector2f(0.0F, 0.0F);
   private final Vector2f currentRotation = new Vector2f(0.0F, 0.0F);
   private final Vector2f targetRotation = new Vector2f(0.0F, 0.0F);

   public Vector2f getSearchRotation() {
      return this.currentRotation;
   }

   public Vector2f getRotation() {
      return this.currentRotation;
   }

   public Vector2f getTargetRotation() {
      return this.targetRotation;
   }

   public void updateRotation(float floatValue, boolean flag) {
      this.previousRotation.copyFrom(this.currentRotation);
      this.currentRotation.setX(this.stepAngle(this.currentRotation.x(), this.targetRotation.x(), floatValue));
      this.currentRotation.setY(this.stepAngle(this.currentRotation.y(), this.targetRotation.y(), floatValue));
      if (flag) {
         this.applySmoothing();
      }
   }

   public void setRotation(float floatValue, float floatValue2) {
      this.currentRotation.set(floatValue, floatValue2);
   }

   public void setTargetPitch(float floatValue) {
      this.setTargetRotation(this.targetRotation.x(), floatValue);
   }

   public void setTargetYaw(float floatValue) {
      this.setTargetRotation(floatValue, this.targetRotation.y());
   }

   public void setTargetRotation(float floatValue, float floatValue2) {
      this.targetRotation.set(floatValue, floatValue2);
   }

   public void resetRotation(float floatValue, float floatValue2) {
      this.targetRotation.set(floatValue, floatValue2);
      this.previousRotation.set(floatValue, floatValue2);
      this.currentRotation.set(floatValue, floatValue2);
   }

   private void applySmoothing() {
      Vector2f vector2f = RotationSmoother.smooth(this.previousRotation, this.currentRotation);
      this.currentRotation.copyFrom(vector2f);
   }

   private float stepAngle(float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = MathHelper.wrapAngleTo180_float(floatValue2 - floatValue);
      if (floatValue4 > floatValue3) {
         floatValue4 = floatValue3;
      }

      if (floatValue4 < -floatValue3) {
         floatValue4 = -floatValue3;
      }

      return floatValue + floatValue4;
   }
}
