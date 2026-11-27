import lombok.Generated;

public class Animation {
   private final Easing aak;
   private final long aal;
   private boolean aam = false;
   private float aan;
   private float aao;
   private boolean aap;
   private float aaq;
   private long aar;
   private long aas;
   private boolean aat;
   private boolean aau;

   public Animation(long longValue, Easing easing) {
      this.aal = longValue;
      this.aar = System.currentTimeMillis();
      this.aak = easing;
   }

   public void setValue(float floatValue) {
      this.aaq = floatValue;
      this.aar = System.currentTimeMillis();
      this.aau = false;
   }

   public void resume() {
      this.aas = this.EA();
      if (this.aas < this.aal) {
         this.aat = true;
      }

      this.aar = System.currentTimeMillis();
      this.aau = false;
   }

   public long EA() {
      return Math.max(Math.min(this.aal - (this.aar + this.aal - System.currentTimeMillis()), this.aal), 0L);
   }

   public void animateTo(float floatValue, float floatValue2, boolean flag) {
      if (!this.aap) {
         this.aar = System.currentTimeMillis();
         this.aap = true;
      }

      if (!this.EB() && !this.aau) {
         if (flag) {
            this.aaq = floatValue + (this.aaq + (floatValue2 - floatValue - this.aaq)) * this.EC();
         } else {
            this.aaq = floatValue2 - (this.aaq + (floatValue2 - floatValue - this.aaq)) * this.EC();
         }

         this.aam = flag;
         this.aan = floatValue2;
         this.aao = floatValue;
      }
   }

   public boolean EB() {
      long longValue = this.aat ? this.aas : this.aal;
      if (System.currentTimeMillis() >= this.aar + longValue) {
         this.aat = false;
      }

      return System.currentTimeMillis() >= this.aar + longValue;
   }

   private float EC() {
      float floatValue = this.ED();
      switch (this.aak) {
         case EASE_IN_OUT_CUBIC:
            return floatValue < 0.5 ? 4.0F * floatValue * floatValue * floatValue : (float)(1.0 - Math.pow(-2.0F * floatValue + 2.0F, 3.0) / 2.0);
         case EASE_OUT_EXPO:
            return floatValue == 1.0F ? 1.0F : (float)(1.0 - Math.pow(2.0, -10.0F * floatValue));
         case EASE_IN_BACK:
            double doubleValue = 1.70158;
            double doubleValue2 = doubleValue + 1.0;
            return (float)(doubleValue2 * floatValue * floatValue * floatValue - doubleValue * floatValue * floatValue);
         case EASE_OUT_BACK:
            double doubleValue3 = 1.70158F;
            double doubleValue4 = doubleValue3 + 1.0;
            return (float)(1.0 + doubleValue4 * Math.pow(floatValue - 1.0F, 3.0) + doubleValue3 * Math.pow(floatValue - 1.0F, 2.0));
         case EASE_OUT_ELASTIC:
            float floatValue2 = (float) (Math.PI * 2.0 / 3.0);
            return floatValue == 0.0F ? 0.0F : (float)(floatValue == 1.0F ? 1.0 : Math.pow(2.0, -10.0F * floatValue) * Math.sin((floatValue * 10.0F - 0.75) * floatValue2) + 1.0);
         case EASE_IN_SINE_OUT:
            return (float)(-(Math.cos(Math.PI * floatValue) - 1.0) / 2.0);
         case QUINT_SIN:
            return (float)(1.0 - Math.pow(1.0F - floatValue, 5.0));
         case EASE_OUT_CIRC:
            return 1.0F - (1.0F - floatValue) * (1.0F - floatValue);
         case TEST:
            return (float)Math.sqrt(1.0 - Math.pow(floatValue - 1.0F, 2.0));
         case EASE_IN_OUT_BACK:
            float floatValue3 = 1.70158F;
            float floatValue4 = (float)(floatValue3 * 1.525);
            return (float)(
               floatValue < 0.5
                  ? Math.pow(2.0F * floatValue, 2.0) * ((floatValue4 + 1.0F) * 2.0F * floatValue - floatValue4) / 2.0
                  : (Math.pow(2.0F * floatValue - 2.0F, 2.0) * ((floatValue4 + 1.0F) * (floatValue * 2.0F - 2.0F) + floatValue4) + 2.0) / 2.0
            );
         default:
            return this.ED();
      }
   }

   private float ED() {
      long longValue = this.aat ? this.aas : this.aal;
      return (float)((double)(longValue - (this.aar + longValue - System.currentTimeMillis())) / longValue);
   }

   public float EE() {
      if (this.EB() && !this.aau) {
         return this.aam ? this.aan : this.aao;
      } else {
         return this.aaq;
      }
   }

   public void setCurrentValue(float floatValue) {
      this.aaq = floatValue;
   }

   public long EF() {
      return this.aal;
   }

   public Easing EG() {
      return this.aak;
   }

   public void EH() {
      this.aau = true;
   }

   @Generated
   public long EI() {
      return this.aar;
   }

   @Generated
   public Animation setStartTime(long longValue) {
      this.aar = longValue;
      return this;
   }
}
