import lombok.Generated;
import net.minecraft.util.MathHelper;

public class SmoothAnimation {
   private float aaj = 0.0F;

   private double lerp(float floatValue, float floatValue2, double doubleValue) {
      doubleValue = MathHelper.P(doubleValue, 0.0, 1.0);
      return floatValue2 + (floatValue - floatValue2) * doubleValue;
   }

   public void update(float floatValue, double doubleValue) {
      this.aaj = (float)this.lerp(floatValue, this.aaj, doubleValue * getFrameScale());
   }

   public void setValue(float floatValue) {
      this.aaj = floatValue;
   }

   public static float getFrameScale() {
      int value = Math.max(HudLayer.getTargetFps(), 60);
      return 60.0F / value;
   }

   @Generated
   public float getValue() {
      return this.aaj;
   }
}
