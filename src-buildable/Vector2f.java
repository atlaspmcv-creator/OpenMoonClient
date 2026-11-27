import java.util.Objects;
import lombok.Generated;

public class Vector2f {
   private float x;
   private float y;

   @Override
   public boolean equals(Object object) {
      return !(object instanceof Vector2f vector2f) ? false : this.x == vector2f.x && this.y == vector2f.y;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.x, this.y);
   }

   public Vector2f setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   public Vector2f setY(float floatValue) {
      this.y = floatValue;
      return this;
   }

   public Vector2f set(float floatValue, float floatValue2) {
      this.x = floatValue;
      this.y = floatValue2;
      return this;
   }

   public Vector2f x(float floatValue, float floatValue2) {
      this.x += floatValue;
      this.y += floatValue2;
      return this;
   }

   public Vector2f copyFrom(Vector2f vector2f) {
      this.set(vector2f.x(), vector2f.y());
      return this;
   }

   public Vector2f copy() {
      return new Vector2f(this.x, this.y);
   }

   public double distanceTo(Vector2f vector2f) {
      return Math.sqrt(this.distanceToSquared(vector2f));
   }

   public double length() {
      return Math.sqrt(this.lengthSquared());
   }

   public double lengthSquared() {
      return this.x * this.x + this.y * this.y;
   }

   public double distanceToSquared(Vector2f vector2f) {
      double doubleValue = (this.x - vector2f.x) * (this.x - vector2f.x);
      double doubleValue2 = (this.y - vector2f.y) * (this.y - vector2f.y);
      return doubleValue + doubleValue2;
   }

   @Override
   public String toString() {
      return "x: " + this.x + ", y: " + this.y;
   }

   public String toFormattedString() {
      return String.format("x: %.5f y: %.5f", this.x, this.y);
   }

   public Vector2f subtract(Vector2f vector2f) {
      return new Vector2f(this.x - vector2f.x, this.y - vector2f.y);
   }

   public Vector2f subtractCopy(Vector2f vector2f) {
      return new Vector2f(this.x - vector2f.x, this.y - vector2f.y);
   }

   public Vector2f scaleInt(int value) {
      return new Vector2f(this.x * value, this.y * value);
   }

   public Vector2f scale(float floatValue) {
      return new Vector2f(this.x * floatValue, this.y * floatValue);
   }

   public Vector2f addVector(Vector2f vector2f) {
      return new Vector2f(this.x + vector2f.x, this.y + vector2f.y);
   }

   @Generated
   public float x() {
      return this.x;
   }

   @Generated
   public float y() {
      return this.y;
   }

   @Generated
   public Vector2f() {
   }

   @Generated
   public Vector2f(float floatValue, float floatValue2) {
      this.x = floatValue;
      this.y = floatValue2;
   }
}
