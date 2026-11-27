public class SmoothFloat {
   private float valueLast;
   private float timeFadeUpSec;
   private float timeFadeDownSec;
   private long timeLastMs;

   public SmoothFloat(float floatValue, float floatValue2) {
      this(floatValue, floatValue2, floatValue2);
   }

   public SmoothFloat(float floatValue, float floatValue2, float floatValue3) {
      this.valueLast = floatValue;
      this.timeFadeUpSec = floatValue2;
      this.timeFadeDownSec = floatValue3;
      this.timeLastMs = System.currentTimeMillis();
   }

   public float getValueLast() {
      return this.valueLast;
   }

   public float getTimeFadeUpSec() {
      return this.timeFadeUpSec;
   }

   public float getTimeFadeDownSec() {
      return this.timeFadeDownSec;
   }

   public long getTimeLastMs() {
      return this.timeLastMs;
   }

   public float getSmoothValue(float floatValue, float floatValue2, float floatValue3) {
      this.timeFadeUpSec = floatValue2;
      this.timeFadeDownSec = floatValue3;
      return this.getSmoothValue(floatValue);
   }

   public float getSmoothValue(float floatValue) {
      long longValue = System.currentTimeMillis();
      float floatValue2 = this.valueLast;
      long longValue2 = this.timeLastMs;
      float floatValue3 = (float)(longValue - longValue2) / 1000.0F;
      float floatValue4 = floatValue >= floatValue2 ? this.timeFadeUpSec : this.timeFadeDownSec;
      float floatValue5 = getSmoothValue(floatValue2, floatValue, floatValue3, floatValue4);
      this.valueLast = floatValue5;
      this.timeLastMs = longValue;
      return floatValue5;
   }

   public static float getSmoothValue(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      if (floatValue3 <= 0.0F) {
         return floatValue;
      }

      float floatValue5 = floatValue2 - floatValue;
      float floatValue6;
      if (floatValue4 > 0.0F && floatValue3 < floatValue4 && Math.abs(floatValue5) > 1.0E-6F) {
         float floatValue7 = floatValue4 / floatValue3;
         float floatValue8 = 4.61F;
         float floatValue9 = 0.13F;
         float floatValue10 = 10.0F;
         float floatValue11 = floatValue8 - 1.0F / (floatValue9 + floatValue7 / floatValue10);
         float floatValue12 = floatValue3 / floatValue4 * floatValue11;
         floatValue12 = NumUtils.limit(floatValue12, 0.0F, 1.0F);
         floatValue6 = floatValue + floatValue5 * floatValue12;
      } else {
         floatValue6 = floatValue2;
      }

      return floatValue6;
   }
}
