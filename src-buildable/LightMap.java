import net.minecraft.world.World;

public class LightMap {
   private CustomColormap lightMapRgb = null;
   private final float[][] sunRgbs = new float[16][3];
   private final float[][] torchRgbs = new float[16][3];

   public LightMap(CustomColormap customColormap) {
      this.lightMapRgb = customColormap;
   }

   public CustomColormap getColormap() {
      return this.lightMapRgb;
   }

   public boolean updateLightmap(World world, float floatValue, int[] valueArray, boolean flag) {
      if (this.lightMapRgb == null) {
         return false;
      }

      int value = this.lightMapRgb.getHeight();
      if (flag && value < 64) {
         return false;
      }

      int value2 = this.lightMapRgb.getWidth();
      if (value2 < 16) {
         warn("Invalid lightmap width: " + value2);
         this.lightMapRgb = null;
         return false;
      }

      int value3 = 0;
      if (flag) {
         value3 = value2 * 16 * 2;
      }

      float floatValue2 = 1.1666666F * (world.fe(1.0F) - 0.2F);
      if (world.getLastLightningBolt() > 0) {
         floatValue2 = 1.0F;
      }

      floatValue2 = OptiFineConfig.limitTo1(floatValue2);
      float floatValue3 = floatValue2 * (value2 - 1);
      float floatValue4 = OptiFineConfig.limitTo1(floatValue + 0.5F) * (value2 - 1);
      float floatValue5 = OptiFineConfig.limitTo1(OptiFineConfig.axq().gammaSetting);
      boolean flag2 = floatValue5 > 1.0E-4F;
      float[][] floatValueArray = this.lightMapRgb.getColorsRgb();
      this.getLightMapColumn(floatValueArray, floatValue3, value3, value2, this.sunRgbs);
      this.getLightMapColumn(floatValueArray, floatValue4, value3 + 16 * value2, value2, this.torchRgbs);
      float[] floatValueArray2 = new float[3];

      for (int value4 = 0; value4 < 16; value4++) {
         for (int value5 = 0; value5 < 16; value5++) {
            for (int value6 = 0; value6 < 3; value6++) {
               float floatValue6 = OptiFineConfig.limitTo1(this.sunRgbs[value4][value6] + this.torchRgbs[value5][value6]);
               if (flag2) {
                  float floatValue7 = 1.0F - floatValue6;
                  floatValue7 = 1.0F - floatValue7 * floatValue7 * floatValue7 * floatValue7;
                  floatValue6 = floatValue5 * floatValue7 + (1.0F - floatValue5) * floatValue6;
               }

               floatValueArray2[value6] = floatValue6;
            }

            int value7 = (int)(floatValueArray2[0] * 255.0F);
            int value8 = (int)(floatValueArray2[1] * 255.0F);
            int value9 = (int)(floatValueArray2[2] * 255.0F);
            valueArray[value4 * 16 + value5] = 0xFF000000 | value7 << 16 | value8 << 8 | value9;
         }
      }

      return true;
   }

   private void getLightMapColumn(float[][] floatValueArray, float floatValue, int value, int value2, float[][] floatValueArray2) {
      int value3 = (int)Math.floor(floatValue);
      int value4 = (int)Math.ceil(floatValue);
      if (value3 == value4) {
         for (int value5 = 0; value5 < 16; value5++) {
            float[] floatValueArray3 = floatValueArray[value + value5 * value2 + value3];
            float[] floatValueArray4 = floatValueArray2[value5];
            System.arraycopy(floatValueArray3, 0, floatValueArray4, 0, 3);
         }
      } else {
         float floatValue2 = 1.0F - (floatValue - value3);
         float floatValue3 = 1.0F - (value4 - floatValue);

         for (int value6 = 0; value6 < 16; value6++) {
            float[] floatValueArray5 = floatValueArray[value + value6 * value2 + value3];
            float[] floatValueArray6 = floatValueArray[value + value6 * value2 + value4];
            float[] floatValueArray7 = floatValueArray2[value6];

            for (int value7 = 0; value7 < 3; value7++) {
               floatValueArray7[value7] = floatValueArray5[value7] * floatValue2 + floatValueArray6[value7] * floatValue3;
            }
         }
      }
   }

   private static void dbg(String text) {
      OptiFineConfig.dbg("CustomColors: " + text);
   }

   private static void warn(String text) {
      OptiFineConfig.warn("CustomColors: " + text);
   }
}
