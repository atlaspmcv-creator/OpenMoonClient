import lombok.Generated;
import net.minecraft.client.Minecraft;

public class ClickGuiElement {
   protected static final Minecraft minecraft = Minecraft.getMinecraft();
   private float x;
   private float y;
   private float width;
   private float height;
   private ClickGUI clickGui;

   public ClickGuiElement(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
   }

   public void init() {
      this.clickGui = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
   }

   public void layout() {
   }

   public void renderBackground(boolean flag) {
   }

   public void renderShadow(int value, int value2) {
   }

   public void renderHighlight(int value, int value2) {
   }

   public void render(int value, int value2) {
   }

   public void mouseClicked(int value, int value2, int value3) {
   }

   public void mouseReleased(int value, int value2, int value3) {
   }

   public void keyTyped(char character, int value) {
   }

   public boolean isCapturingInput() {
      return false;
   }

   protected int getAccentColor() {
      return Settings.getTheme().getAccent().getValue();
   }

   protected boolean isLowQuality() {
      return ClickGuiState.RE;
   }

   protected boolean isInside(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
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
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public ClickGUI getClickGui() {
      return this.clickGui;
   }

   @Generated
   public ClickGuiElement setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public ClickGuiElement setY(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public ClickGuiElement setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public ClickGuiElement setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public ClickGuiElement setClickGui(ClickGUI clickGUI) {
      this.clickGui = clickGUI;
      return this;
   }
}
