import java.nio.FloatBuffer;
import java.util.Arrays;

public class SMath {
   static void multiplyMat4xMat4(float[] floatValueArray, float[] floatValueArray2, float[] floatValueArray3) {
      for (int value = 0; value < 4; value++) {
         for (int value2 = 0; value2 < 4; value2++) {
            floatValueArray[4 * value + value2] = floatValueArray2[4 * value] * floatValueArray3[value2]
               + floatValueArray2[4 * value + 1] * floatValueArray3[4 + value2]
               + floatValueArray2[4 * value + 2] * floatValueArray3[8 + value2]
               + floatValueArray2[4 * value + 3] * floatValueArray3[12 + value2];
         }
      }
   }

   static void multiplyMat4xVec4(float[] floatValueArray, float[] floatValueArray2, float[] floatValueArray3) {
      floatValueArray[0] = floatValueArray2[0] * floatValueArray3[0] + floatValueArray2[4] * floatValueArray3[1] + floatValueArray2[8] * floatValueArray3[2] + floatValueArray2[12] * floatValueArray3[3];
      floatValueArray[1] = floatValueArray2[1] * floatValueArray3[0] + floatValueArray2[5] * floatValueArray3[1] + floatValueArray2[9] * floatValueArray3[2] + floatValueArray2[13] * floatValueArray3[3];
      floatValueArray[2] = floatValueArray2[2] * floatValueArray3[0] + floatValueArray2[6] * floatValueArray3[1] + floatValueArray2[10] * floatValueArray3[2] + floatValueArray2[14] * floatValueArray3[3];
      floatValueArray[3] = floatValueArray2[3] * floatValueArray3[0] + floatValueArray2[7] * floatValueArray3[1] + floatValueArray2[11] * floatValueArray3[2] + floatValueArray2[15] * floatValueArray3[3];
   }

   static void invertMat4(float[] floatValueArray, float[] floatValueArray2) {
      floatValueArray[0] = floatValueArray2[5] * floatValueArray2[10] * floatValueArray2[15]
         - floatValueArray2[5] * floatValueArray2[11] * floatValueArray2[14]
         - floatValueArray2[9] * floatValueArray2[6] * floatValueArray2[15]
         + floatValueArray2[9] * floatValueArray2[7] * floatValueArray2[14]
         + floatValueArray2[13] * floatValueArray2[6] * floatValueArray2[11]
         - floatValueArray2[13] * floatValueArray2[7] * floatValueArray2[10];
      floatValueArray[1] = -floatValueArray2[1] * floatValueArray2[10] * floatValueArray2[15]
         + floatValueArray2[1] * floatValueArray2[11] * floatValueArray2[14]
         + floatValueArray2[9] * floatValueArray2[2] * floatValueArray2[15]
         - floatValueArray2[9] * floatValueArray2[3] * floatValueArray2[14]
         - floatValueArray2[13] * floatValueArray2[2] * floatValueArray2[11]
         + floatValueArray2[13] * floatValueArray2[3] * floatValueArray2[10];
      floatValueArray[2] = floatValueArray2[1] * floatValueArray2[6] * floatValueArray2[15]
         - floatValueArray2[1] * floatValueArray2[7] * floatValueArray2[14]
         - floatValueArray2[5] * floatValueArray2[2] * floatValueArray2[15]
         + floatValueArray2[5] * floatValueArray2[3] * floatValueArray2[14]
         + floatValueArray2[13] * floatValueArray2[2] * floatValueArray2[7]
         - floatValueArray2[13] * floatValueArray2[3] * floatValueArray2[6];
      floatValueArray[3] = -floatValueArray2[1] * floatValueArray2[6] * floatValueArray2[11]
         + floatValueArray2[1] * floatValueArray2[7] * floatValueArray2[10]
         + floatValueArray2[5] * floatValueArray2[2] * floatValueArray2[11]
         - floatValueArray2[5] * floatValueArray2[3] * floatValueArray2[10]
         - floatValueArray2[9] * floatValueArray2[2] * floatValueArray2[7]
         + floatValueArray2[9] * floatValueArray2[3] * floatValueArray2[6];
      floatValueArray[4] = -floatValueArray2[4] * floatValueArray2[10] * floatValueArray2[15]
         + floatValueArray2[4] * floatValueArray2[11] * floatValueArray2[14]
         + floatValueArray2[8] * floatValueArray2[6] * floatValueArray2[15]
         - floatValueArray2[8] * floatValueArray2[7] * floatValueArray2[14]
         - floatValueArray2[12] * floatValueArray2[6] * floatValueArray2[11]
         + floatValueArray2[12] * floatValueArray2[7] * floatValueArray2[10];
      floatValueArray[5] = floatValueArray2[0] * floatValueArray2[10] * floatValueArray2[15]
         - floatValueArray2[0] * floatValueArray2[11] * floatValueArray2[14]
         - floatValueArray2[8] * floatValueArray2[2] * floatValueArray2[15]
         + floatValueArray2[8] * floatValueArray2[3] * floatValueArray2[14]
         + floatValueArray2[12] * floatValueArray2[2] * floatValueArray2[11]
         - floatValueArray2[12] * floatValueArray2[3] * floatValueArray2[10];
      floatValueArray[6] = -floatValueArray2[0] * floatValueArray2[6] * floatValueArray2[15]
         + floatValueArray2[0] * floatValueArray2[7] * floatValueArray2[14]
         + floatValueArray2[4] * floatValueArray2[2] * floatValueArray2[15]
         - floatValueArray2[4] * floatValueArray2[3] * floatValueArray2[14]
         - floatValueArray2[12] * floatValueArray2[2] * floatValueArray2[7]
         + floatValueArray2[12] * floatValueArray2[3] * floatValueArray2[6];
      floatValueArray[7] = floatValueArray2[0] * floatValueArray2[6] * floatValueArray2[11]
         - floatValueArray2[0] * floatValueArray2[7] * floatValueArray2[10]
         - floatValueArray2[4] * floatValueArray2[2] * floatValueArray2[11]
         + floatValueArray2[4] * floatValueArray2[3] * floatValueArray2[10]
         + floatValueArray2[8] * floatValueArray2[2] * floatValueArray2[7]
         - floatValueArray2[8] * floatValueArray2[3] * floatValueArray2[6];
      floatValueArray[8] = floatValueArray2[4] * floatValueArray2[9] * floatValueArray2[15]
         - floatValueArray2[4] * floatValueArray2[11] * floatValueArray2[13]
         - floatValueArray2[8] * floatValueArray2[5] * floatValueArray2[15]
         + floatValueArray2[8] * floatValueArray2[7] * floatValueArray2[13]
         + floatValueArray2[12] * floatValueArray2[5] * floatValueArray2[11]
         - floatValueArray2[12] * floatValueArray2[7] * floatValueArray2[9];
      floatValueArray[9] = -floatValueArray2[0] * floatValueArray2[9] * floatValueArray2[15]
         + floatValueArray2[0] * floatValueArray2[11] * floatValueArray2[13]
         + floatValueArray2[8] * floatValueArray2[1] * floatValueArray2[15]
         - floatValueArray2[8] * floatValueArray2[3] * floatValueArray2[13]
         - floatValueArray2[12] * floatValueArray2[1] * floatValueArray2[11]
         + floatValueArray2[12] * floatValueArray2[3] * floatValueArray2[9];
      floatValueArray[10] = floatValueArray2[0] * floatValueArray2[5] * floatValueArray2[15]
         - floatValueArray2[0] * floatValueArray2[7] * floatValueArray2[13]
         - floatValueArray2[4] * floatValueArray2[1] * floatValueArray2[15]
         + floatValueArray2[4] * floatValueArray2[3] * floatValueArray2[13]
         + floatValueArray2[12] * floatValueArray2[1] * floatValueArray2[7]
         - floatValueArray2[12] * floatValueArray2[3] * floatValueArray2[5];
      floatValueArray[11] = -floatValueArray2[0] * floatValueArray2[5] * floatValueArray2[11]
         + floatValueArray2[0] * floatValueArray2[7] * floatValueArray2[9]
         + floatValueArray2[4] * floatValueArray2[1] * floatValueArray2[11]
         - floatValueArray2[4] * floatValueArray2[3] * floatValueArray2[9]
         - floatValueArray2[8] * floatValueArray2[1] * floatValueArray2[7]
         + floatValueArray2[8] * floatValueArray2[3] * floatValueArray2[5];
      floatValueArray[12] = -floatValueArray2[4] * floatValueArray2[9] * floatValueArray2[14]
         + floatValueArray2[4] * floatValueArray2[10] * floatValueArray2[13]
         + floatValueArray2[8] * floatValueArray2[5] * floatValueArray2[14]
         - floatValueArray2[8] * floatValueArray2[6] * floatValueArray2[13]
         - floatValueArray2[12] * floatValueArray2[5] * floatValueArray2[10]
         + floatValueArray2[12] * floatValueArray2[6] * floatValueArray2[9];
      floatValueArray[13] = floatValueArray2[0] * floatValueArray2[9] * floatValueArray2[14]
         - floatValueArray2[0] * floatValueArray2[10] * floatValueArray2[13]
         - floatValueArray2[8] * floatValueArray2[1] * floatValueArray2[14]
         + floatValueArray2[8] * floatValueArray2[2] * floatValueArray2[13]
         + floatValueArray2[12] * floatValueArray2[1] * floatValueArray2[10]
         - floatValueArray2[12] * floatValueArray2[2] * floatValueArray2[9];
      floatValueArray[14] = -floatValueArray2[0] * floatValueArray2[5] * floatValueArray2[14]
         + floatValueArray2[0] * floatValueArray2[6] * floatValueArray2[13]
         + floatValueArray2[4] * floatValueArray2[1] * floatValueArray2[14]
         - floatValueArray2[4] * floatValueArray2[2] * floatValueArray2[13]
         - floatValueArray2[12] * floatValueArray2[1] * floatValueArray2[6]
         + floatValueArray2[12] * floatValueArray2[2] * floatValueArray2[5];
      floatValueArray[15] = floatValueArray2[0] * floatValueArray2[5] * floatValueArray2[10]
         - floatValueArray2[0] * floatValueArray2[6] * floatValueArray2[9]
         - floatValueArray2[4] * floatValueArray2[1] * floatValueArray2[10]
         + floatValueArray2[4] * floatValueArray2[2] * floatValueArray2[9]
         + floatValueArray2[8] * floatValueArray2[1] * floatValueArray2[6]
         - floatValueArray2[8] * floatValueArray2[2] * floatValueArray2[5];
      float floatValue = floatValueArray2[0] * floatValueArray[0] + floatValueArray2[1] * floatValueArray[4] + floatValueArray2[2] * floatValueArray[8] + floatValueArray2[3] * floatValueArray[12];
      if (floatValue != 0.0) {
         for (int value = 0; value < 16; value++) {
            floatValueArray[value] /= floatValue;
         }
      } else {
         Arrays.fill(floatValueArray, 0.0F);
      }
   }

   static void invertMat4FBFA(FloatBuffer floatBuffer, FloatBuffer floatBuffer2, float[] floatValueArray, float[] floatValueArray2) {
      floatBuffer2.get(floatValueArray2);
      invertMat4(floatValueArray, floatValueArray2);
      floatBuffer.put(floatValueArray);
   }
}
