import net.minecraft.util.Vec3;

public class CustomColorFader {
   private Vec3 color = null;
   private long timeUpdate = System.currentTimeMillis();

   public Vec3 getColor(double doubleValue, double doubleValue2, double doubleValue3) {
      if (this.color == null) {
         this.color = new Vec3(doubleValue, doubleValue2, doubleValue3);
         return this.color;
      }

      long longValue = System.currentTimeMillis();
      long longValue2 = longValue - this.timeUpdate;
      if (longValue2 != 0L) {
         this.timeUpdate = longValue;
         if (!(Math.abs(doubleValue - this.color.xCoord) < 0.004) || !(Math.abs(doubleValue2 - this.color.yCoord) < 0.004) || !(Math.abs(doubleValue3 - this.color.zCoord) < 0.004)) {
            double doubleValue4 = longValue2 * 0.001;
            doubleValue4 = OptiFineConfig.limit(doubleValue4, 0.0, 1.0);
            double doubleValue5 = doubleValue - this.color.xCoord;
            double doubleValue6 = doubleValue2 - this.color.yCoord;
            double doubleValue7 = doubleValue3 - this.color.zCoord;
            double doubleValue8 = this.color.xCoord + doubleValue5 * doubleValue4;
            double doubleValue9 = this.color.yCoord + doubleValue6 * doubleValue4;
            double doubleValue10 = this.color.zCoord + doubleValue7 * doubleValue4;
            this.color = new Vec3(doubleValue8, doubleValue9, doubleValue10);
         }
      }

      return this.color;
   }
}
