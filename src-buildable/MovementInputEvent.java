import lombok.Generated;

public class MovementInputEvent extends Event {
   private float forward;
   private float strafe;
   private float yaw;

   @Generated
   public float getForward() {
      return this.forward;
   }

   @Generated
   public float getStrafe() {
      return this.strafe;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public MovementInputEvent setForward(float floatValue) {
      this.forward = floatValue;
      return this;
   }

   @Generated
   public MovementInputEvent setStrafe(float floatValue) {
      this.strafe = floatValue;
      return this;
   }

   @Generated
   public MovementInputEvent setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public MovementInputEvent(float floatValue, float floatValue2, float floatValue3) {
      this.forward = floatValue;
      this.strafe = floatValue2;
      this.yaw = floatValue3;
   }
}
