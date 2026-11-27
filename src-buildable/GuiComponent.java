import lombok.Generated;
import net.minecraft.client.Minecraft;

public class GuiComponent {
   protected static final Minecraft mc = Minecraft.getMinecraft();
   private float x;
   private float y;
   private float width;
   private float height;
   private float cachedX;
   private float cachedY;
   private float cachedWidth;
   private float cachedHeight;
   private boolean YA;
   private EffectsManager effectsManager;
   private boolean YB;
   private boolean YC;

   public GuiComponent(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      this.x = floatValue;
      this.y = floatValue2;
      this.width = floatValue3;
      this.height = floatValue4;
   }

   public void init() {
      this.initEffects();
   }

   public void AC() {
   }

   public void render(int value, int value2) {
   }

   public void renderHighlight(int value, int value2) {
   }

   public void renderBackground(boolean flag) {
   }

   public void mouseDragged(int value, int value2) {
   }

   public void mouseClicked(int value, int value2, int value3) {
   }

   public void mouseReleased(int value, int value2, int value3) {
   }

   public void keyTyped(char character, int value) {
   }

   public boolean AD() {
      return false;
   }

   public boolean isMouseOver(int value, int value2) {
      return this.isInside(value, value2, this.x, this.y, this.width, this.height);
   }

   protected boolean isInside(int value, int value2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return value >= floatValue && value <= floatValue + floatValue3 && value2 >= floatValue2 && value2 <= floatValue2 + floatValue4;
   }

   protected boolean isBlurEnabled() {
      this.initEffects();
      return this.effectsManager.isBlurEnabled();
   }

   private void initEffects() {
      if (this.effectsManager == null) {
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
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
      return this.cachedX;
   }

   @Generated
   public float DB() {
      return this.cachedY;
   }

   @Generated
   public float DC() {
      return this.cachedWidth;
   }

   @Generated
   public float DD() {
      return this.cachedHeight;
   }

   @Generated
   public boolean AE() {
      return this.YA;
   }

   @Generated
   public EffectsManager getEffectsManager() {
      return this.effectsManager;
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
   public GuiComponent setX(float floatValue) {
      this.x = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setY(float floatValue) {
      this.y = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setWidth(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setHeight(float floatValue) {
      this.height = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setCachedX(float floatValue) {
      this.cachedX = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setCachedY(float floatValue) {
      this.cachedY = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setCachedWidth(float floatValue) {
      this.cachedWidth = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setCachedHeight(float floatValue) {
      this.cachedHeight = floatValue;
      return this;
   }

   @Generated
   public GuiComponent setInitialized(boolean flag) {
      this.YA = flag;
      return this;
   }

   @Generated
   public GuiComponent setEffectsManager(EffectsManager effectsManager) {
      this.effectsManager = effectsManager;
      return this;
   }

   @Generated
   public GuiComponent setMoved(boolean flag) {
      this.YB = flag;
      return this;
   }

   @Generated
   public GuiComponent setHovered(boolean flag) {
      this.YC = flag;
      return this;
   }
}
