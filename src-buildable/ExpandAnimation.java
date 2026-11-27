public class ExpandAnimation {
   private static final float Ve = 8.0F;
   private static final float Vf = -6.0F;
   private float Vg = 1.0F;
   private float Vh = 1.0F;
   private long start;
   private long Vi;
   private long AE = 1L;
   private float Vj;

   public void a(float floatValue, long longValue, long longValue2) {
      boolean flag = !this.Bx();
      float floatValue2 = this.Bw();
      this.Vg = this.sZ();
      this.Vh = floatValue;
      this.start = System.currentTimeMillis();
      this.Vi = flag ? 0L : longValue;
      this.AE = Math.max(1L, longValue2);
      this.Vj = flag ? floatValue2 : (floatValue >= this.Vg ? 8.0F : 0.0F);
   }

   public void bK(float floatValue) {
      this.Vg = floatValue;
      this.Vh = floatValue;
      this.start = 0L;
      this.Vi = 0L;
      this.AE = 1L;
      this.Vj = 0.0F;
   }

   public float sZ() {
      float floatValue = this.Bz();
      return this.Vh >= this.Vg ? this.Vg + (this.Vh - this.Vg) * floatValue : this.Vg - (this.Vg - this.Vh) * floatValue;
   }

   public float Bw() {
      if (this.Bx()) {
         return 0.0F;
      }

      float floatValue = this.Bz();
      return this.Vh >= this.Vg ? this.Vj * (1.0F - floatValue) : this.Vj + (-6.0F - this.Vj) * floatValue;
   }

   public boolean Bx() {
      return this.pP() >= 1.0F;
   }

   public float By() {
      return this.Vh;
   }

   private float pP() {
      if (this.Vg == this.Vh) {
         return 1.0F;
      }

      float floatValue = (float)(System.currentTimeMillis() - this.start - this.Vi) / (float)this.AE;
      return Math.max(0.0F, Math.min(1.0F, floatValue));
   }

   private float Bz() {
      float floatValue = this.pP();
      return this.Vh >= this.Vg ? 1.0F - (1.0F - floatValue) * (1.0F - floatValue) * (1.0F - floatValue) : floatValue * floatValue;
   }
}
