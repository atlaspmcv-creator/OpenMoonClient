import lombok.Generated;

public class KeyStateEvent extends CancellableEvent {
   private int key;
   private boolean pressed;

   @Generated
   public int getKey() {
      return this.key;
   }

   @Generated
   public boolean isPressed() {
      return this.pressed;
   }

   @Generated
   public KeyStateEvent setKey(int value) {
      this.key = value;
      return this;
   }

   @Generated
   public KeyStateEvent setPressed(boolean flag) {
      this.pressed = flag;
      return this;
   }

   @Generated
   public KeyStateEvent(int value, boolean flag) {
      this.key = value;
      this.pressed = flag;
   }
}
