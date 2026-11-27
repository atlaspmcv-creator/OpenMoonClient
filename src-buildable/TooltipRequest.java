import lombok.Generated;

public class TooltipRequest {
   private final Tooltip YH;
   private final int mouseX;
   private final int mouseY;

   public void show() {
      this.YH.C(this.mouseX, this.mouseY);
   }

   @Generated
   public TooltipRequest(Tooltip tooltip, int value, int value2) {
      this.YH = tooltip;
      this.mouseX = value;
      this.mouseY = value2;
   }
}
