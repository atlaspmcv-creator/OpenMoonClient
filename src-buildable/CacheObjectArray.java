import java.lang.reflect.Array;
import java.util.ArrayDeque;
import net.minecraft.block.state.IBlockState;

public class CacheObjectArray {
   private static final ArrayDeque<int[]> bsb = new ArrayDeque<>();
   private static final int bsc = 10;

   private static synchronized int[] allocateArray(int value) {
      int[] valueArray = bsb.pollLast();
      if (valueArray == null || valueArray.length < value) {
         valueArray = new int[value];
      }

      return valueArray;
   }

   public static synchronized void freeArray(int[] valueArray) {
      if (bsb.size() < 10) {
         bsb.add(valueArray);
      }
   }

   public static void main(String[] textArray) throws Exception {
      short shortValue = 4096;
      int value = 500000;
      testNew(shortValue, value);
      testClone(shortValue, value);
      testNewObj(shortValue, value);
      testCloneObj(shortValue, value);
      testNewObjDyn(IBlockState.class, shortValue, value);
      long longValue = testNew(shortValue, value);
      long longValue2 = testClone(shortValue, value);
      long longValue3 = testNewObj(shortValue, value);
      long longValue4 = testCloneObj(shortValue, value);
      long longValue5 = testNewObjDyn(IBlockState.class, shortValue, value);
      OptiFineConfig.dbg("New: " + longValue);
      OptiFineConfig.dbg("Clone: " + longValue2);
      OptiFineConfig.dbg("NewObj: " + longValue3);
      OptiFineConfig.dbg("CloneObj: " + longValue4);
      OptiFineConfig.dbg("NewObjDyn: " + longValue5);
   }

   private static long testClone(int value, int value2) {
      long longValue = System.currentTimeMillis();
      int[] valueArray = new int[value];

      for (int value3 = 0; value3 < value2; value3++) {
         int[] valueArray2 = (int[])valueArray.clone();
      }

      long longValue2 = System.currentTimeMillis();
      return longValue2 - longValue;
   }

   private static long testNew(int value, int value2) {
      long longValue = System.currentTimeMillis();

      for (int value3 = 0; value3 < value2; value3++) {
         int[] valueArray = (int[])Array.newInstance(int.class, value);
      }

      long longValue2 = System.currentTimeMillis();
      return longValue2 - longValue;
   }

   private static long testCloneObj(int value, int value2) {
      long longValue = System.currentTimeMillis();
      IBlockState[] stateArray = new IBlockState[value];

      for (int value3 = 0; value3 < value2; value3++) {
         IBlockState[] stateArray2 = (IBlockState[])stateArray.clone();
      }

      long longValue2 = System.currentTimeMillis();
      return longValue2 - longValue;
   }

   private static long testNewObj(int value, int value2) {
      long longValue = System.currentTimeMillis();

      for (int value3 = 0; value3 < value2; value3++) {
         IBlockState[] stateArray = new IBlockState[value];
      }

      long longValue2 = System.currentTimeMillis();
      return longValue2 - longValue;
   }

   private static long testNewObjDyn(Class clazz, int value, int value2) {
      long longValue = System.currentTimeMillis();

      for (int value3 = 0; value3 < value2; value3++) {
         Object[] objectArray = (Object[])Array.newInstance(clazz, value);
      }

      long longValue2 = System.currentTimeMillis();
      return longValue2 - longValue;
   }
}
