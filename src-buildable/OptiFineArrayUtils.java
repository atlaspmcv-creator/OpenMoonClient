import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

public class OptiFineArrayUtils {
   public static boolean contains(Object[] objectArray, Object object) {
      if (objectArray != null) {
         for (Object object2 : objectArray) {
            if (object2 == object) {
               return true;
            }
         }
      }

      return false;
   }

   public static int[] addIntsToArray(int[] valueArray, int[] valueArray2) {
      if (valueArray != null && valueArray2 != null) {
         int value = valueArray.length;
         int value2 = value + valueArray2.length;
         int[] valueArray3 = new int[value2];
         System.arraycopy(valueArray, 0, valueArray3, 0, value);
         System.arraycopy(valueArray2, 0, valueArray3, value, valueArray2.length);
         return valueArray3;
      } else {
         throw new NullPointerException("The given array is NULL");
      }
   }

   public static int[] addIntToArray(int[] valueArray, int value) {
      return addIntsToArray(valueArray, new int[]{value});
   }

   public static Object[] addObjectsToArray(Object[] objectArray, Object[] objectArray2) {
      if (objectArray == null) {
         throw new NullPointerException("The given array is NULL");
      }

      if (objectArray2.length == 0) {
         return objectArray;
      }

      int value = objectArray.length;
      int value2 = value + objectArray2.length;
      Object[] objectArray3 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), value2);
      System.arraycopy(objectArray, 0, objectArray3, 0, value);
      System.arraycopy(objectArray2, 0, objectArray3, value, objectArray2.length);
      return objectArray3;
   }

   public static Object[] addObjectToArray(Object[] objectArray, Object object) {
      if (objectArray == null) {
         throw new NullPointerException("The given array is NULL");
      }

      int value = objectArray.length;
      int value2 = value + 1;
      Object[] objectArray2 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), value2);
      System.arraycopy(objectArray, 0, objectArray2, 0, value);
      objectArray2[value] = object;
      return objectArray2;
   }

   public static Object[] addObjectToArray(Object[] objectArray, Object object, int value) {
      ArrayList list = new ArrayList<>(Arrays.asList(objectArray));
      list.add(value, object);
      Object[] objectArray2 = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), list.size());
      return list.toArray(objectArray2);
   }

   public static String arrayToString(boolean[] flagArray, String text) {
      if (flagArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(flagArray.length * 5);

      for (int value = 0; value < flagArray.length; value++) {
         boolean flag = flagArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(flag);
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(float[] floatValueArray) {
      return arrayToString(floatValueArray, ", ");
   }

   public static String arrayToString(float[] floatValueArray, String text) {
      if (floatValueArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(floatValueArray.length * 5);

      for (int value = 0; value < floatValueArray.length; value++) {
         float floatValue = floatValueArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(floatValue);
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(float[] floatValueArray, String text, String text2) {
      if (floatValueArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(floatValueArray.length * 5);

      for (int value = 0; value < floatValueArray.length; value++) {
         float floatValue = floatValueArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(String.format(text2, floatValue));
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(int[] valueArray) {
      return arrayToString(valueArray, ", ");
   }

   public static String arrayToString(int[] valueArray, String text) {
      if (valueArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(valueArray.length * 5);

      for (int value = 0; value < valueArray.length; value++) {
         int value2 = valueArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(value2);
      }

      return stringBuilder.toString();
   }

   public static String arrayToHexString(int[] valueArray, String text) {
      if (valueArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(valueArray.length * 5);

      for (int value = 0; value < valueArray.length; value++) {
         int value2 = valueArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append("0x");
         stringBuilder.append(Integer.toHexString(value2));
      }

      return stringBuilder.toString();
   }

   public static String arrayToString(Object[] objectArray) {
      return arrayToString(objectArray, ", ");
   }

   public static String arrayToString(Object[] objectArray, String text) {
      if (objectArray == null) {
         return "";
      }

      StringBuilder stringBuilder = new StringBuilder(objectArray.length * 5);

      for (int value = 0; value < objectArray.length; value++) {
         Object object = objectArray[value];
         if (value > 0) {
            stringBuilder.append(text);
         }

         stringBuilder.append(object);
      }

      return stringBuilder.toString();
   }

   public static Object[] collectionToArray(Collection collection, Class clazz) {
      if (collection == null) {
         return null;
      }

      if (clazz == null) {
         return null;
      }

      if (clazz.isPrimitive()) {
         throw new IllegalArgumentException("Can not make arrays with primitive elements (int, double), element class: " + clazz);
      }

      Object[] objectArray = (Object[])Array.newInstance(clazz, collection.size());
      return collection.toArray(objectArray);
   }

   public static boolean equalsOne(int value, int[] valueArray) {
      for (int value2 : valueArray) {
         if (value2 == value) {
            return true;
         }
      }

      return false;
   }

   public static boolean equalsOne(Object object, Object[] objectArray) {
      if (objectArray != null) {
         for (Object object2 : objectArray) {
            if (equals(object, object2)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean equals(Object object, Object object2) {
      return Objects.equals(object, object2);
   }

   public static boolean isSameOne(Object object, Object[] objectArray) {
      if (objectArray != null) {
         for (Object object2 : objectArray) {
            if (object == object2) {
               return true;
            }
         }
      }

      return false;
   }

   public static Object[] removeObjectFromArray(Object[] objectArray, Object object) {
      ArrayList list = new ArrayList<>(Arrays.asList(objectArray));
      list.remove(object);
      return collectionToArray(list, objectArray.getClass().getComponentType());
   }

   public static int[] toPrimitive(Integer[] integerValueArray) {
      if (integerValueArray == null) {
         return null;
      }

      if (integerValueArray.length == 0) {
         return new int[0];
      }

      int[] valueArray = new int[integerValueArray.length];

      for (int value = 0; value < valueArray.length; value++) {
         valueArray[value] = integerValueArray[value];
      }

      return valueArray;
   }
}
