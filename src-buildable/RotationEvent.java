import lombok.Generated;

public class RotationEvent extends Event {
   private float yaw;
   private float pitch;

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public float getPitch() {
      return this.pitch;
   }

   @Generated
   public RotationEvent setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public RotationEvent setPitch(float floatValue) {
      this.pitch = floatValue;
      return this;
   }

   @Generated
   public RotationEvent(float floatValue, float floatValue2) {
      this.yaw = floatValue;
      this.pitch = floatValue2;
   }
}
