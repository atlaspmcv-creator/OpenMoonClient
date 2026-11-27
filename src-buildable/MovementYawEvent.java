import lombok.Generated;

public class MovementYawEvent extends Event {
   private float yaw;

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public MovementYawEvent setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public MovementYawEvent(float floatValue) {
      this.yaw = floatValue;
   }
}
