import java.nio.FloatBuffer;
import org.lwjgl.util.vector.d;

public class MatrixUtils {
   public static d ortho(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6) {
      d d = new d();
      float floatValue7 = -(floatValue2 + floatValue) / (floatValue2 - floatValue);
      float floatValue8 = -(floatValue4 + floatValue3) / (floatValue4 - floatValue3);
      float floatValue9 = -(floatValue6 + floatValue5) / (floatValue6 - floatValue5);
      d.m00 = 2.0F / (floatValue2 - floatValue);
      d.m11 = 2.0F / (floatValue4 - floatValue3);
      d.m22 = -2.0F / (floatValue6 - floatValue5);
      d.m03 = floatValue7;
      d.m13 = floatValue8;
      d.m23 = floatValue9;
      return d;
   }

   public static d scale(float floatValue, float floatValue2, float floatValue3) {
      d d = new d();
      d.m00 = floatValue;
      d.m11 = floatValue2;
      d.m22 = floatValue3;
      return d;
   }

   public static void writeToBuffer(d d, FloatBuffer floatBuffer) {
      floatBuffer.put(d.m00).put(d.m10).put(d.m20).put(d.m30);
      floatBuffer.put(d.m01).put(d.m11).put(d.m21).put(d.m31);
      floatBuffer.put(d.m02).put(d.m12).put(d.m22).put(d.m32);
      floatBuffer.put(d.m03).put(d.m13).put(d.m23).put(d.m33);
      floatBuffer.flip();
   }

   public static d readFromBuffer(FloatBuffer floatBuffer) {
      d d = new d();
      d.f(floatBuffer.duplicate());
      return d;
   }
}
