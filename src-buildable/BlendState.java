public class BlendState {
   private boolean enabled;
   private int srcFactor;
   private int dstFactor;
   private int srcFactorAlpha;
   private int dstFactorAlpha;

   public BlendState() {
      this(false, 1, 0);
   }

   public BlendState(boolean flag) {
      this(flag, 1, 0);
   }

   public BlendState(boolean flag, int value, int value2, int value3, int value4) {
      this.enabled = flag;
      this.srcFactor = value;
      this.dstFactor = value2;
      this.srcFactorAlpha = value3;
      this.dstFactorAlpha = value4;
   }

   public BlendState(boolean flag, int value, int value2) {
      this(flag, value, value2, value, value2);
   }

   public void set(boolean flag, int value, int value2, int value3, int value4) {
      this.enabled = flag;
      this.srcFactor = value;
      this.dstFactor = value2;
      this.srcFactorAlpha = value3;
      this.dstFactorAlpha = value4;
   }

   public void copyFrom(BlendState blendState) {
      this.enabled = blendState.enabled;
      this.srcFactor = blendState.srcFactor;
      this.dstFactor = blendState.dstFactor;
      this.srcFactorAlpha = blendState.srcFactorAlpha;
      this.dstFactorAlpha = blendState.dstFactorAlpha;
   }

   public void setEnabled(boolean flag) {
      this.enabled = flag;
   }

   public void enable() {
      this.enabled = true;
   }

   public void disable() {
      this.enabled = false;
   }

   public void setFactors(int value, int value2) {
      this.srcFactor = value;
      this.dstFactor = value2;
      this.srcFactorAlpha = value;
      this.dstFactorAlpha = value2;
   }

   public void N(int value, int value2, int value3, int value4) {
      this.srcFactor = value;
      this.dstFactor = value2;
      this.srcFactorAlpha = value3;
      this.dstFactorAlpha = value4;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int getSrcFactor() {
      return this.srcFactor;
   }

   public int getDstFactor() {
      return this.dstFactor;
   }

   public int getSrcFactorAlpha() {
      return this.srcFactorAlpha;
   }

   public int getDstFactorAlpha() {
      return this.dstFactorAlpha;
   }

   public boolean hasSeparateAlpha() {
      return this.srcFactor != this.srcFactorAlpha || this.dstFactor != this.dstFactorAlpha;
   }

   @Override
   public String toString() {
      return "enabled: "
         + this.enabled
         + ", src: "
         + this.srcFactor
         + ", dst: "
         + this.dstFactor
         + ", srcAlpha: "
         + this.srcFactorAlpha
         + ", dstAlpha: "
         + this.dstFactorAlpha;
   }
}
