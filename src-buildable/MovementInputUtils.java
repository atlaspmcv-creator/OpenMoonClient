import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public final class MovementInputUtils {
   private static final float[] aba = new float[]{1.0F, MathUtil.sqrt2};
   private static final float[] abb = new float[]{0.98F, 0.29400003F, 0.19600001F, 0.05880001F};
   private static final Minecraft abc = Minecraft.getMinecraft();

   private MovementInputUtils() {
   }

   public static float[] getMotion(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      float floatValue7 = floatValue3 * floatValue3 + floatValue2 * floatValue2;
      if (floatValue7 >= 1.0E-4F) {
         floatValue7 = MathHelper.sqrt_float(floatValue7);
         if (floatValue7 < 1.0F) {
            floatValue7 = 1.0F;
         }

         floatValue7 = floatValue4 / floatValue7;
         floatValue3 *= floatValue7;
         floatValue2 *= floatValue7;
         float floatValue8 = MathHelper.eS(floatValue);
         float floatValue9 = MathHelper.cos(floatValue);
         floatValue5 = floatValue3 * floatValue9 - floatValue2 * floatValue8;
         floatValue6 = floatValue2 * floatValue9 + floatValue3 * floatValue8;
      }

      return new float[]{floatValue5, floatValue6};
   }

   public static float[] getBestMotion(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5) {
      float floatValue6 = MathHelper.eS(floatValue);
      float floatValue7 = MathHelper.cos(floatValue);
      float floatValue8 = 0.0F;
      float floatValue9 = 0.0F;
      float floatValue10 = Float.MAX_VALUE;

      for (float floatValue11 : aba) {
         float floatValue12 = Math.max(1.0F, floatValue5 * floatValue11) / floatValue4;
         float floatValue13 = floatValue12 * (floatValue3 * floatValue7 - floatValue2 * floatValue6);
         float floatValue14 = floatValue12 * (floatValue2 * floatValue7 + floatValue3 * floatValue6);
         float floatValue15 = Math.abs(Math.max(Math.abs(floatValue13), Math.abs(floatValue14)) - floatValue5);
         if (floatValue15 < floatValue10) {
            floatValue10 = floatValue15;
            floatValue8 = floatValue13;
            floatValue9 = floatValue14;
         }
      }

      return new float[]{floatValue8, floatValue9};
   }
}
