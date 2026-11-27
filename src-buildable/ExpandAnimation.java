public class ExpandAnimation {
   private static final float expandOvershoot = 8.0F;
   private static final float collapseOvershoot = -6.0F;
   private float from = 1.0F;
   private float target = 1.0F;
   private long start;
   private long delay;
   private long AE = 1L;
   private float velocity;

   public void animateTo(float floatValue, long longValue, long longValue2) {
      boolean flag = !this.isFinished();
      float floatValue2 = this.getVelocity();
      this.from = this.getValue();
      this.target = floatValue;
      this.start = System.currentTimeMillis();
      this.delay = flag ? 0L : longValue;
      this.AE = Math.max(1L, longValue2);
      this.velocity = flag ? floatValue2 : (floatValue >= this.from ? 8.0F : 0.0F);
   }

   public void setValue(float floatValue) {
      this.from = floatValue;
      this.target = floatValue;
      this.start = 0L;
      this.delay = 0L;
      this.AE = 1L;
      this.velocity = 0.0F;
   }

   public float getValue() {
      float floatValue = this.getEasedProgress();
      return this.target >= this.from ? this.from + (this.target - this.from) * floatValue : this.from - (this.from - this.target) * floatValue;
   }

   public float getVelocity() {
      if (this.isFinished()) {
         return 0.0F;
      }

      float floatValue = this.getEasedProgress();
      return this.target >= this.from ? this.velocity * (1.0F - floatValue) : this.velocity + (-6.0F - this.velocity) * floatValue;
   }

   public boolean isFinished() {
      return this.getProgress() >= 1.0F;
   }

   public float getTarget() {
      return this.target;
   }

   private float getProgress() {
      if (this.from == this.target) {
         return 1.0F;
      }

      float floatValue = (float)(System.currentTimeMillis() - this.start - this.delay) / (float)this.AE;
      return Math.max(0.0F, Math.min(1.0F, floatValue));
   }

   private float getEasedProgress() {
      float floatValue = this.getProgress();
      return this.target >= this.from ? 1.0F - (1.0F - floatValue) * (1.0F - floatValue) * (1.0F - floatValue) : floatValue * floatValue;
   }
}
