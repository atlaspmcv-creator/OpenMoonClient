import lombok.Generated;

public class CameraPositionEvent extends Event {
   private double x;
   private double y;
   private double z;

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
   public CameraPositionEvent setX(double doubleValue) {
      this.x = doubleValue;
      return this;
   }

   @Generated
   public CameraPositionEvent setY(double doubleValue) {
      this.y = doubleValue;
      return this;
   }

   @Generated
   public CameraPositionEvent setZ(double doubleValue) {
      this.z = doubleValue;
      return this;
   }

   @Generated
   public CameraPositionEvent(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x = doubleValue;
      this.y = doubleValue2;
      this.z = doubleValue3;
   }
}
