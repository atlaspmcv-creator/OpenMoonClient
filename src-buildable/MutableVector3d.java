import java.util.Objects;
import lombok.Generated;

public class MutableVector3d {
   public double x;
   public double y;
   public double z;

   public MutableVector3d setX(double doubleValue) {
      this.x = doubleValue;
      return this;
   }

   public MutableVector3d setY(double doubleValue) {
      this.y = doubleValue;
      return this;
   }

   public MutableVector3d setZ(double doubleValue) {
      this.z = doubleValue;
      return this;
   }

   public MutableVector3d set(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x = doubleValue;
      this.y = doubleValue2;
      this.z = doubleValue3;
      return this;
   }

   public MutableVector3d add(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x += doubleValue;
      this.y += doubleValue2;
      this.z += doubleValue3;
      return this;
   }

   public MutableVector3d multiply(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x *= doubleValue;
      this.y *= doubleValue2;
      this.z *= doubleValue3;
      return this;
   }

   public MutableVector3d multiplyY(double doubleValue) {
      this.y *= doubleValue;
      return this;
   }

   public MutableVector3d multiplyXZ(double doubleValue, double doubleValue2) {
      this.x *= doubleValue;
      this.z *= doubleValue2;
      return this;
   }

   public double distanceTo(MutableVector3d mutableVector3d) {
      return Math.sqrt(this.distanceToSquared(mutableVector3d));
   }

   public double magnitude() {
      return Math.sqrt(this.lengthSquared());
   }

   public double horizontalLengthSquared() {
      return this.x * this.x + this.z * this.z;
   }

   public double length() {
      return Math.sqrt(this.lengthSquared());
   }

   public double lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public double distanceToSquared(MutableVector3d mutableVector3d) {
      double doubleValue = (this.x - mutableVector3d.x) * (this.x - mutableVector3d.x);
      double doubleValue2 = (this.y - mutableVector3d.y) * (this.y - mutableVector3d.y);
      double doubleValue3 = (this.z - mutableVector3d.z) * (this.z - mutableVector3d.z);
      return doubleValue + doubleValue2 + doubleValue3;
   }

   public void setFromOffset(MutableVector3d mutableVector3d, double doubleValue, double doubleValue2, double doubleValue3) {
      this.x = mutableVector3d.x + doubleValue;
      this.y = mutableVector3d.y + doubleValue2;
      this.z = mutableVector3d.z + doubleValue3;
   }

   public MutableVector3d divide(MutableVector3d mutableVector3d) {
      this.x = this.x / mutableVector3d.x;
      this.z = this.z / mutableVector3d.z;
      this.y = this.y / mutableVector3d.y;
      return this;
   }

   public MutableVector3d normalize() {
      double doubleValue = Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      this.x /= doubleValue;
      this.y /= doubleValue;
      this.z /= doubleValue;
      return this;
   }

   @Override
   public String toString() {
      return "x: " + this.x + ", y: " + this.y + ", z: " + this.z;
   }

   public String toFormattedString() {
      return String.format("x: %.5f y: %.5f z: %.5f", this.x, this.y, this.z);
   }

   public MutableVector3d minus(MutableVector3d mutableVector3d) {
      return new MutableVector3d(this.x - mutableVector3d.x, this.y - mutableVector3d.y, this.z - mutableVector3d.z);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         MutableVector3d mutableVector3d = (MutableVector3d)object;
         return Double.compare(mutableVector3d.x, this.x) == 0 && Double.compare(mutableVector3d.y, this.y) == 0 && Double.compare(mutableVector3d.z, this.z) == 0;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.x, this.y, this.z);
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
   public MutableVector3d() {
   }

   @Generated
   public MutableVector3d(double doubleValue, double doubleValue2, double doubleValue3) {
      this.x = doubleValue;
      this.y = doubleValue2;
      this.z = doubleValue3;
   }
}
