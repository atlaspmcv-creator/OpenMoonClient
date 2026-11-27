import java.util.function.Consumer;
import lombok.Generated;

public class BezierPoint {
   private static final float hitRadius = 10.0F;
   public static final float pointRadius = 4.0F;
   private final Consumer<Vector2f> listener;
   private final boolean controlPoint;
   private float x;
   private float y;

   public void notifyChanged() {
      this.listener.accept(new Vector2f(this.x, this.y));
   }

   public boolean contains(int value, int value2) {
      return this.isInside(value, value2, this.x - 10.0F, this.y - 10.0F, 20.0F, 20.0F);
   }

   private boolean isInside(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   @Generated
   public Consumer<Vector2f> getListener() {
      return this.listener;
   }

   @Generated
   public boolean isControlPoint() {
      return this.controlPoint;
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
   public BezierPoint setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public BezierPoint setY(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public BezierPoint(Consumer<Vector2f> consumer, boolean flag) {
      this.listener = consumer;
      this.controlPoint = flag;
   }
}
