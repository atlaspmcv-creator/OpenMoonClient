import net.minecraft.world.World;

public class LightMapPack {
   private final LightMap lightMap;
   private final LightMap lightMapRain;
   private final LightMap lightMapThunder;
   private int[] colorBuffer1 = new int[0];
   private int[] colorBuffer2 = new int[0];

   public LightMapPack(LightMap lightMap2, LightMap lightMap3, LightMap lightMap4) {
      if (lightMap3 != null || lightMap4 != null) {
         if (lightMap3 == null) {
            lightMap3 = lightMap2;
         }

         if (lightMap4 == null) {
            lightMap4 = lightMap3;
         }
      }

      this.lightMap = lightMap2;
      this.lightMapRain = lightMap3;
      this.lightMapThunder = lightMap4;
   }

   public boolean updateLightmap(World world, float floatValue, int[] valueArray, boolean flag, float floatValue2) {
      if (this.lightMapRain == null && this.lightMapThunder == null) {
         return this.lightMap.updateLightmap(world, floatValue, valueArray, flag);
      }

      int value = world.provider.getDimensionId();
      if (value != 1 && value != -1) {
         float floatValue3 = world.getRainStrength(floatValue2);
         float floatValue4 = world.getThunderStrength(floatValue2);
         float floatValue5 = 1.0E-4F;
         boolean flag2 = floatValue3 > floatValue5;
         boolean flag3 = floatValue4 > floatValue5;
         if (!flag2 && !flag3) {
            return this.lightMap.updateLightmap(world, floatValue, valueArray, flag);
         }

         if (floatValue3 > 0.0F) {
            floatValue4 /= floatValue3;
         }

         float floatValue6 = 1.0F - floatValue3;
         float floatValue7 = floatValue3 - floatValue4;
         if (this.colorBuffer1.length != valueArray.length) {
            this.colorBuffer1 = new int[valueArray.length];
            this.colorBuffer2 = new int[valueArray.length];
         }

         int value2 = 0;
         int[][] valueArray2 = new int[][]{valueArray, this.colorBuffer1, this.colorBuffer2};
         float[] floatValueArray = new float[3];
         if (floatValue6 > floatValue5 && this.lightMap.updateLightmap(world, floatValue, valueArray2[value2], flag)) {
            floatValueArray[value2] = floatValue6;
            value2++;
         }

         if (floatValue7 > floatValue5 && this.lightMapRain != null && this.lightMapRain.updateLightmap(world, floatValue, valueArray2[value2], flag)) {
            floatValueArray[value2] = floatValue7;
            value2++;
         }

         if (floatValue4 > floatValue5 && this.lightMapThunder != null && this.lightMapThunder.updateLightmap(world, floatValue, valueArray2[value2], flag)) {
            floatValueArray[value2] = floatValue4;
            value2++;
         }

         return value2 == 2 ? this.blend(valueArray2[0], floatValueArray[0], valueArray2[1], floatValueArray[1]) : value2 != 3 || this.blend(valueArray2[0], floatValueArray[0], valueArray2[1], floatValueArray[1], valueArray2[2], floatValueArray[2]);
      } else {
         return this.lightMap.updateLightmap(world, floatValue, valueArray, flag);
      }
   }

   private boolean blend(int[] valueArray, float floatValue, int[] valueArray2, float floatValue2) {
      if (valueArray2.length != valueArray.length) {
         return false;
      }

      for (int value = 0; value < valueArray.length; value++) {
         int value2 = valueArray[value];
         int value3 = value2 >> 16 & 0xFF;
         int value4 = value2 >> 8 & 0xFF;
         int value5 = value2 & 0xFF;
         int value6 = valueArray2[value];
         int value7 = value6 >> 16 & 0xFF;
         int value8 = value6 >> 8 & 0xFF;
         int value9 = value6 & 0xFF;
         int value10 = (int)(value3 * floatValue + value7 * floatValue2);
         int value11 = (int)(value4 * floatValue + value8 * floatValue2);
         int value12 = (int)(value5 * floatValue + value9 * floatValue2);
         valueArray[value] = 0xFF000000 | value10 << 16 | value11 << 8 | value12;
      }

      return true;
   }

   private boolean blend(int[] valueArray, float floatValue, int[] valueArray2, float floatValue2, int[] valueArray3, float floatValue3) {
      if (valueArray2.length == valueArray.length && valueArray3.length == valueArray.length) {
         for (int value = 0; value < valueArray.length; value++) {
            int value2 = valueArray[value];
            int value3 = value2 >> 16 & 0xFF;
            int value4 = value2 >> 8 & 0xFF;
            int value5 = value2 & 0xFF;
            int value6 = valueArray2[value];
            int value7 = value6 >> 16 & 0xFF;
            int value8 = value6 >> 8 & 0xFF;
            int value9 = value6 & 0xFF;
            int value10 = valueArray3[value];
            int value11 = value10 >> 16 & 0xFF;
            int value12 = value10 >> 8 & 0xFF;
            int value13 = value10 & 0xFF;
            int value14 = (int)(value3 * floatValue + value7 * floatValue2 + value11 * floatValue3);
            int value15 = (int)(value4 * floatValue + value8 * floatValue2 + value12 * floatValue3);
            int value16 = (int)(value5 * floatValue + value9 * floatValue2 + value13 * floatValue3);
            valueArray[value] = 0xFF000000 | value14 << 16 | value15 << 8 | value16;
         }

         return true;
      } else {
         return false;
      }
   }
}
