import lombok.Generated;

public class StrafeEvent extends Event {
   private float yaw;
   private float forward;
   private float strafe;

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public float getForward() {
      return this.forward;
   }

   @Generated
   public float getStrafe() {
      return this.strafe;
   }

   @Generated
   public StrafeEvent setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public StrafeEvent setForward(float floatValue) {
      this.forward = floatValue;
      return this;
   }

   @Generated
   public StrafeEvent setStrafe(float floatValue) {
      this.strafe = floatValue;
      return this;
   }

   @Generated
   public StrafeEvent(float floatValue, float floatValue2, float floatValue3) {
      this.yaw = floatValue;
      this.forward = floatValue2;
      this.strafe = floatValue3;
   }
}
