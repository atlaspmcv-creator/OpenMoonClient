import java.util.function.Consumer;
import lombok.Generated;

public class ModernOverlayButton {
   public static final ModernOverlayButton Xn = new ModernOverlayButton("Close", ModernOverlayButtonStyle.ERROR, voidValue -> {
      ClickGUI clickGUI = MoonClient.getInstance().getModuleManager().getByClass(ClickGUI.class);
      clickGUI.kL().a((Overlay)null);
   });
   private final Font Xo = MoonClient.getInstance().getMsdfFonts().a(FontType.ROBOTO_MEDIUM);
   private final String Xp;
   private final ModernOverlayButtonStyle Xq;
   private final Consumer<Void> Xr;
   public float x;
   public float y;
   public float yG;
   public float yH;

   public void init() {
      this.yG = this.Xo.a(this.Xp, 8.0F) + 6.0F;
      this.yH = this.Xo.M(8.0F) + 6.0F;
   }

   public void a(RenderTask task, RenderTask task2, ClickGUI clickGUI) {
      int value = switch (this.Xq) {
         case ERROR -> -1096636;
         case SUCCESS -> -14498466;
         case DEFAULT -> Settings.zm().zL().getValue();
      };
      byte byteValue = -1;
      task.a(RoundedRect.a(this.x, this.y, this.yG, this.yH, 6.0F, value));
      this.Xo.c(task2, this.Xp, 8.0F, this.x + 3.0F, this.y + 3.5F, byteValue);
   }

   public boolean q(float floatValue, float floatValue2) {
      return floatValue >= this.x && floatValue <= this.x + this.yG && floatValue2 >= this.y && floatValue2 <= this.y + this.yH;
   }

   @Generated
   public Font CB() {
      return this.Xo;
   }

   @Generated
   public String text() {
      return this.Xp;
   }

   @Generated
   public ModernOverlayButtonStyle CC() {
      return this.Xq;
   }

   @Generated
   public Consumer<Void> CD() {
      return this.Xr;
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
   public float qN() {
      return this.yG;
   }

   @Generated
   public float qO() {
      return this.yH;
   }

   @Generated
   public ModernOverlayButton(String text2, ModernOverlayButtonStyle modernOverlayButtonStyle, Consumer<Void> consumer) {
      this.Xp = text2;
      this.Xq = modernOverlayButtonStyle;
      this.Xr = consumer;
   }

   @Generated
   public ModernOverlayButton bR(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayButton bS(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayButton bT(float floatValue) {
      this.yG = floatValue;
      return this;
   }

   @Generated
   public ModernOverlayButton bU(float floatValue) {
      this.yH = floatValue;
      return this;
   }
}
