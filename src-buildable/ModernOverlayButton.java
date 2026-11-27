import java.util.function.Consumer;
import lombok.Generated;

public class ModernOverlayButton {
   public static final ModernOverlayButton closeButton = new ModernOverlayButton("Close", ModernOverlayButtonStyle.ERROR, voidValue -> {
      ClickGUI clickGUI = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      clickGUI.getClickGuiScreen().setOverlay((Overlay)null);
   });
   private final Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
   private final String text;
   private final ModernOverlayButtonStyle style;
   private final Consumer<Void> action;
   public float x;
   public float y;
   public float width;
   public float height;

   public void init() {
      this.width = this.font.getStringWidth(this.text, 8.0F) + 6.0F;
      this.height = this.font.M(8.0F) + 6.0F;
   }

   public void render(RenderTask task, RenderTask task2, ClickGUI clickGUI) {
      int value = switch (this.style) {
         case ERROR -> -1096636;
         case SUCCESS -> -14498466;
         case DEFAULT -> Settings.getTheme().getAccent().getValue();
      };
      byte byteValue = -1;
      task.addDrawCommand(RoundedRect.of(this.x, this.y, this.width, this.height, 6.0F, value));
      this.font.drawText(task2, this.text, 8.0F, this.x + 3.0F, this.y + 3.5F, byteValue);
   }

   public boolean isHovered(float floatValue, float floatValue2) {
      return floatValue >= this.x && floatValue <= this.x + this.width && floatValue2 >= this.y && floatValue2 <= this.y + this.height;
   }

   @Generated
   public Font CB() {
      return this.font;
   }

   @Generated
   public String text() {
      return this.text;
   }

   @Generated
   public ModernOverlayButtonStyle CC() {
      return this.style;
   }

   @Generated
   public Consumer<Void> CD() {
      return this.action;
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
   public ModernOverlayButton(String text2, ModernOverlayButtonStyle modernOverlayButtonStyle, Consumer<Void> consumer) {
      this.text = text2;
      this.style = modernOverlayButtonStyle;
      this.action = consumer;
   }

   @Generated
   public ModernOverlayButton x(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayButton y(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayButton width(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayButton height(float floatValue) {
      this.height = floatValue;
      return this;
   }
}
