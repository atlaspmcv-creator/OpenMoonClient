import lombok.Generated;
import net.minecraft.util.MathHelper;

public class SmoothAnimation {
   private float aaj = 0.0F;

   private double a(float floatValue, float floatValue2, double doubleValue) {
      doubleValue = MathHelper.P(doubleValue, 0.0, 1.0);
      return floatValue2 + (floatValue - floatValue2) * doubleValue;
   }

   public void d(float floatValue, double doubleValue) {
      this.aaj = (float)this.a(floatValue, this.aaj, doubleValue * Ex());
   }

   public void bK(float floatValue) {
      this.aaj = floatValue;
   }

   public static float Ex() {
      int value = Math.max(HudLayer.pF(), 60);
      return 60.0F / value;
   }

   @Generated
   public float Ey() {
      return this.aaj;
   }
}
