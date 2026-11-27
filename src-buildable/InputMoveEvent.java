import lombok.Generated;

public class InputMoveEvent extends Event {
   private float forward;

   @Generated
   public float getForward() {
      return this.forward;
   }

   @Generated
   public InputMoveEvent setForward(float floatValue) {
      this.forward = floatValue;
      return this;
   }

   @Generated
   public InputMoveEvent(float floatValue) {
      this.forward = floatValue;
   }
}
