import lombok.Generated;

public class ModernOverlayContent {
   protected float x;
   protected float y;
   protected float width;
   protected float height;
   protected ClickGuiScreen screen;

   public void init() {
   }

   public void render(int value, int value2) {
   }

   public void mouseClicked(int value, int value2, int value3) {
   }

   public void mouseReleased(int value, int value2, int value3) {
   }

   public void charTyped(char character, int value) {
   }

   @Generated
   public ModernOverlayContent setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayContent setY(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayContent setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayContent setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayContent setScreen(ClickGuiScreen clickGuiScreen) {
      this.screen = clickGuiScreen;
      return this;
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
   public float getWidth() {
      return this.width;
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   @Generated
   public ClickGuiScreen getScreen() {
      return this.screen;
   }
}
