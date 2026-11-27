public class GlAlphaState {
   private boolean enabled;
   private int func;
   private float ref;

   public GlAlphaState() {
      this(false, 519, 0.0F);
   }

   public GlAlphaState(boolean flag) {
      this(flag, 519, 0.0F);
   }

   public GlAlphaState(boolean flag, int value, float floatValue) {
      this.enabled = flag;
      this.func = value;
      this.ref = floatValue;
   }

   public void setState(boolean flag, int value, float floatValue) {
      this.enabled = flag;
      this.func = value;
      this.ref = floatValue;
   }

   public void setState(GlAlphaState glAlphaState) {
      this.enabled = glAlphaState.enabled;
      this.func = glAlphaState.func;
      this.ref = glAlphaState.ref;
   }

   public void setFuncRef(int value, float floatValue) {
      this.func = value;
      this.ref = floatValue;
   }

   public void setEnabled(boolean flag) {
      this.enabled = flag;
   }

   public void setEnabled() {
      this.enabled = true;
   }

   public void setDisabled() {
      this.enabled = false;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int getFunc() {
      return this.func;
   }

   public float getRef() {
      return this.ref;
   }

   @Override
   public String toString() {
      return "enabled: " + this.enabled + ", func: " + this.func + ", ref: " + this.ref;
   }
}
