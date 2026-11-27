import java.awt.Dimension;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.GLAllocation;
import org.lwjgl.opengl.GL11;

public class Mipmaps {
   private final String iconName;
   private final int width;
   private final int height;
   private final int[] data;
   private final boolean direct;
   private final int[][] mipmapDatas;
   private IntBuffer[] mipmapBuffers;
   private final Dimension[] mipmapDimensions;

   public Mipmaps(String text, int value, int value2, int[] valueArray, boolean flag) {
      this.iconName = text;
      this.width = value;
      this.height = value2;
      this.data = valueArray;
      this.direct = flag;
      this.mipmapDimensions = makeMipmapDimensions(value, value2, text);
      this.mipmapDatas = generateMipMapData(valueArray, value, value2, this.mipmapDimensions);
      if (flag) {
         this.mipmapBuffers = makeMipmapBuffers(this.mipmapDimensions, this.mipmapDatas);
      }
   }

   public static Dimension[] makeMipmapDimensions(int value, int value2, String text) {
      int value3 = TextureUtils.ceilPowerOfTwo(value);
      int value4 = TextureUtils.ceilPowerOfTwo(value2);
      if (value3 == value && value4 == value2) {
         ArrayList list = new ArrayList();
         int value5 = value3;
         int value6 = value4;

         while (true) {
            value5 /= 2;
            value6 /= 2;
            if (value5 <= 0 && value6 <= 0) {
               return (Dimension[])list.toArray(new Dimension[0]);
            }

            if (value5 <= 0) {
               value5 = 1;
            }

            if (value6 <= 0) {
               value6 = 1;
            }

            int value7 = value5 * value6 * 4;
            Dimension dimension = new Dimension(value5, value6);
            list.add(dimension);
         }
      } else {
         OptiFineConfig.warn("Mipmaps not possible (power of 2 dimensions needed), texture: " + text + ", dim: " + value + "x" + value2);
         return new Dimension[0];
      }
   }

   public static int[][] generateMipMapData(int[] valueArray, int value, int value2, Dimension[] dimensionArray) {
      int[] valueArray2 = valueArray;
      int value3 = value;
      boolean flag = true;
      int[][] valueArray3 = new int[dimensionArray.length][];

      for (int value4 = 0; value4 < dimensionArray.length; value4++) {
         Dimension dimension = dimensionArray[value4];
         int value5 = dimension.width;
         int value6 = dimension.height;
         int[] valueArray4 = new int[value5 * value6];
         valueArray3[value4] = valueArray4;
         int value7 = value4 + 1;
         if (flag) {
            for (int value8 = 0; value8 < value5; value8++) {
               for (int value9 = 0; value9 < value6; value9++) {
                  int value10 = valueArray2[value8 * 2 + value9 * 2 * value3];
                  int value11 = valueArray2[value8 * 2 + 1 + value9 * 2 * value3];
                  int value12 = valueArray2[value8 * 2 + 1 + (value9 * 2 + 1) * value3];
                  int value13 = valueArray2[value8 * 2 + (value9 * 2 + 1) * value3];
                  int value14 = alphaBlend(value10, value11, value12, value13);
                  valueArray4[value8 + value9 * value5] = value14;
               }
            }
         }

         valueArray2 = valueArray4;
         value3 = value5;
         if (value5 <= 1 || value6 <= 1) {
            flag = false;
         }
      }

      return valueArray3;
   }

   public static int alphaBlend(int value, int value2, int value3, int value4) {
      int value5 = alphaBlend(value, value2);
      int value6 = alphaBlend(value3, value4);
      return alphaBlend(value5, value6);
   }

   private static int alphaBlend(int value, int value2) {
      int value3 = (value & 0xFF000000) >> 24 & 0xFF;
      int value4 = (value2 & 0xFF000000) >> 24 & 0xFF;
      int value5 = (value3 + value4) / 2;
      if (value3 == 0 && value4 == 0) {
         value3 = 1;
         value4 = 1;
      } else {
         if (value3 == 0) {
            value = value2;
            value5 /= 2;
         }

         if (value4 == 0) {
            value2 = value;
            value5 /= 2;
         }
      }

      int value6 = (value >> 16 & 0xFF) * value3;
      int value7 = (value >> 8 & 0xFF) * value3;
      int value8 = (value & 0xFF) * value3;
      int value9 = (value2 >> 16 & 0xFF) * value4;
      int value10 = (value2 >> 8 & 0xFF) * value4;
      int value11 = (value2 & 0xFF) * value4;
      int value12 = (value6 + value9) / (value3 + value4);
      int value13 = (value7 + value10) / (value3 + value4);
      int value14 = (value8 + value11) / (value3 + value4);
      return value5 << 24 | value12 << 16 | value13 << 8 | value14;
   }

   private int averageColor(int value, int value2) {
      int value3 = (value & 0xFF000000) >> 24 & 0xFF;
      int value4 = (value2 & 0xFF000000) >> 24 & 0xFF;
      return (value3 + value2 >> 1 << 24) + ((value3 & 16711422) + (value4 & 16711422) >> 1);
   }

   public static IntBuffer[] makeMipmapBuffers(Dimension[] dimensionArray, int[][] valueArray) {
      if (dimensionArray == null) {
         return null;
      }

      IntBuffer[] intBufferArray = new IntBuffer[dimensionArray.length];

      for (int value = 0; value < dimensionArray.length; value++) {
         Dimension dimension = dimensionArray[value];
         int value2 = dimension.width * dimension.height;
         IntBuffer intBuffer = GLAllocation.createDirectIntBuffer(value2);
         int[] valueArray2 = valueArray[value];
         intBuffer.clear();
         intBuffer.put(valueArray2);
         intBuffer.clear();
         intBufferArray[value] = intBuffer;
      }

      return intBufferArray;
   }

   public static void allocateMipmapTextures(int value, int value2, String text) {
      Dimension[] dimensionArray = makeMipmapDimensions(value, value2, text);

      for (int value3 = 0; value3 < dimensionArray.length; value3++) {
         Dimension dimension = dimensionArray[value3];
         int value4 = dimension.width;
         int value5 = dimension.height;
         int value6 = value3 + 1;
         GL11.glTexImage2D(3553, value6, 6408, value4, value5, 0, 32993, 33639, (ByteBuffer)null);
      }
   }
}
