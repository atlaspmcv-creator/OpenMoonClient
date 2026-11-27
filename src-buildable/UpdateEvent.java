import lombok.Generated;

public class UpdateEvent extends CancellableEvent {
   private final UpdateEvent.Phase phase;
   private double x;
   private double y;
   private double z;
   private float yaw;
   private float pitch;
   private boolean onGround;

   @Generated
   public UpdateEvent.Phase getPhase() {
      return this.phase;
   }

   @Generated
   public double getX() {
      return this.x;
   }

   @Generated
   public double getY() {
      return this.y;
   }

   @Generated
   public double getZ() {
      return this.z;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public float getPitch() {
      return this.pitch;
   }

   @Generated
   public boolean isOnGround() {
      return this.onGround;
   }

   @Generated
   public UpdateEvent setX(double doubleValue) {
      this.x = doubleValue;
      return this;
   }

   @Generated
   public UpdateEvent setY(double doubleValue) {
      this.y = doubleValue;
      return this;
   }

   @Generated
   public UpdateEvent setZ(double doubleValue) {
      this.z = doubleValue;
      return this;
   }

   @Generated
   public UpdateEvent setYaw(float floatValue) {
      this.yaw = floatValue;
      return this;
   }

   @Generated
   public UpdateEvent setPitch(float floatValue) {
      this.pitch = floatValue;
      return this;
   }

   @Generated
   public UpdateEvent setOnGround(boolean flag) {
      this.onGround = flag;
      return this;
   }

   @Generated
   public UpdateEvent(UpdateEvent.Phase phase2, double doubleValue, double doubleValue2, double doubleValue3, float floatValue, float floatValue2, boolean flag) {
      this.phase = phase2;
      this.x = doubleValue;
      this.y = doubleValue2;
      this.z = doubleValue3;
      this.yaw = floatValue;
      this.pitch = floatValue2;
      this.onGround = flag;
   }

   public enum Phase {
      PRE,
      POST,
      BEFORE;
   }
}
