import lombok.Generated;

public class MouseEvent extends Event {
   private final int button;
   private final boolean pressed;

   @Generated
   public int getButton() {
      return this.button;
   }

   @Generated
   public boolean isPressed() {
      return this.pressed;
   }

   @Generated
   public MouseEvent(int value, boolean flag) {
      this.button = value;
      this.pressed = flag;
   }
}
