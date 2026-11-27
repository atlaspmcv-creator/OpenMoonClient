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

   public void a(boolean flag, int value, int value2, int value3, int value4) {
      this.enabled = flag;
      this.srcFactor = value;
      this.dstFactor = value2;
      this.srcFactorAlpha = value3;
      this.dstFactorAlpha = value4;
   }

   public void e(BlendState blendState) {
      this.enabled = blendState.enabled;
      this.srcFactor = blendState.srcFactor;
      this.dstFactor = blendState.dstFactor;
      this.srcFactorAlpha = blendState.srcFactorAlpha;
      this.dstFactorAlpha = blendState.dstFactorAlpha;
   }

   public void bg(boolean flag) {
      this.enabled = flag;
   }

   public void Sm() {
      this.enabled = true;
   }

   public void Sl() {
      this.enabled = false;
   }

   public void ce(int value, int value2) {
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

   public boolean aLr() {
      return this.enabled;
   }

   public int aLu() {
      return this.srcFactor;
   }

   public int aLv() {
      return this.dstFactor;
   }

   public int aLw() {
      return this.srcFactorAlpha;
   }

   public int aLx() {
      return this.dstFactorAlpha;
   }

   public boolean aLy() {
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
