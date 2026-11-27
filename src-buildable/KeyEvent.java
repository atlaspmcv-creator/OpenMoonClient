import lombok.Generated;

public class KeyEvent extends Event {
   private final int key;
   private final boolean pressed;

   @Generated
   public int getKey() {
      return this.key;
   }

   @Generated
   public boolean isPressed() {
      return this.pressed;
   }

   @Generated
   public KeyEvent(int value, boolean flag) {
      this.key = value;
      this.pressed = flag;
   }
}
