import java.util.ArrayList;

public class PrimitiveArrayConverter {
   public static int[] toIntArray(ArrayList<Integer> list) {
      int[] valueArray = new int[list.size()];

      for (int value = 0; value < list.size(); value++) {
         int value2 = (Integer)list.get(value);
         valueArray[value] = value2;
      }

      return valueArray;
   }

   public static float[] toFloatArray(ArrayList<Float> list) {
      float[] floatValueArray = new float[list.size()];

      for (int value = 0; value < list.size(); value++) {
         float floatValue = (Float)list.get(value);
         floatValueArray[value] = floatValue;
      }

      return floatValueArray;
   }

   public static double[] toDoubleArray(ArrayList<Double> list) {
      double[] doubleValueArray = new double[list.size()];

      for (int value = 0; value < list.size(); value++) {
         double doubleValue = (Double)list.get(value);
         doubleValueArray[value] = doubleValue;
      }

      return doubleValueArray;
   }

   public static byte[] toByteArray(ArrayList<Byte> list) {
      byte[] byteValueArray = new byte[list.size()];

      for (int value = 0; value < list.size(); value++) {
         byte byteValue = (Byte)list.get(value);
         byteValueArray[value] = byteValue;
      }

      return byteValueArray;
   }

   public static long[] toLongArray(ArrayList<Long> list) {
      long[] longValueArray = new long[list.size()];

      for (int value = 0; value < list.size(); value++) {
         long longValue = (Long)list.get(value);
         longValueArray[value] = longValue;
      }

      return longValueArray;
   }

   public static short[] toShortArray(ArrayList<Short> list) {
      short[] shortValueArray = new short[list.size()];

      for (int value = 0; value < list.size(); value++) {
         short shortValue = (Short)list.get(value);
         shortValueArray[value] = shortValue;
      }

      return shortValueArray;
   }
}
