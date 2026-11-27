import lombok.Generated;
import net.minecraft.client.Minecraft;

public class GuiComponent {
   protected static final Minecraft Yv = Minecraft.getMinecraft();
   private float x;
   private float y;
   private float width;
   private float height;
   private float Yw;
   private float Yx;
   private float Yy;
   private float Yz;
   private boolean YA;
   private EffectsManager bg;
   private boolean YB;
   private boolean YC;

   public GuiComponent(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
   }

   public void init() {
      this.eo();
   }

   public void AC() {
   }

   public void t(int value, int value2) {
   }

   public void u(int value, int value2) {
   }

   public void ao(boolean flag) {
   }

   public void v(int value, int value2) {
   }

   public void b(int value, int value2, int value3) {
   }

   public void l(int value, int value2, int value3) {
   }

   public void a(char character, int value) {
   }

   public boolean AD() {
      return false;
   }

   public boolean a(int value, int value2) {
      return this.a(value, value2, this.x, this.y, this.width, this.height);
   }

   protected boolean a(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   protected boolean Dz() {
      this.eo();
      return this.bg.pr();
   }

   private void eo() {
      if (this.bg == null) {
         this.bg = MoonClient.getInstance().getEffectsManager();
      }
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
   public float DA() {
      return this.Yw;
   }

   @Generated
   public float DB() {
      return this.Yx;
   }

   @Generated
   public float DC() {
      return this.Yy;
   }

   @Generated
   public float DD() {
      return this.Yz;
   }

   @Generated
   public boolean AE() {
      return this.YA;
   }

   @Generated
   public EffectsManager aH() {
      return this.bg;
   }

   @Generated
   public boolean DE() {
      return this.YB;
   }

   @Generated
   public boolean DF() {
      return this.YC;
   }

   @Generated
   public GuiComponent cb(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public GuiComponent cc(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public GuiComponent cd(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public GuiComponent ce(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public GuiComponent cf(float floatValue) {
      this.Yw = floatValue;
      return this;
   }

   @Generated
   public GuiComponent cg(float floatValue) {
      this.Yx = floatValue;
      return this;
   }

   @Generated
   public GuiComponent ch(float floatValue) {
      this.Yy = floatValue;
      return this;
   }

   @Generated
   public GuiComponent ci(float floatValue) {
      this.Yz = floatValue;
      return this;
   }

   @Generated
   public GuiComponent as(boolean flag) {
      this.YA = flag;
      return this;
   }

   @Generated
   public GuiComponent b(EffectsManager effectsManager) {
      this.bg = effectsManager;
      return this;
   }

   @Generated
   public GuiComponent at(boolean flag) {
      this.YB = flag;
      return this;
   }

   @Generated
   public GuiComponent au(boolean flag) {
      this.YC = flag;
      return this;
   }
}
