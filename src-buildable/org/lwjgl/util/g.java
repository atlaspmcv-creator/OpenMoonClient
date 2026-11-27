package org.lwjgl.util;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Objects;

public final class g {
   private g() {
   }

   public static boolean g(Object var0, Object var1) {
      return Objects.equals(var0, var1);
   }

   public static int O(Object var0) {
      return var0 == null ? 0 : var0.hashCode();
   }

   public static String P(Object var0) {
      Class var1 = var0.getClass();
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.getSimpleName()).append('[');
      int var3 = 0;

      for (Field var7 : var1.getDeclaredFields()) {
         if ((var7.getModifiers() & 136) == 0) {
            var7.setAccessible(true);

            try {
               Object var8 = var7.get(var0);
               if (var3++ > 0) {
                  var2.append(',');
               }

               var2.append(var7.getName());
               var2.append('=');
               if (var8.getClass().isArray()) {
                  if (var8.getClass() == boolean[].class) {
                     var2.append(Arrays.toString((boolean[])var8));
                  } else if (var8.getClass() == byte[].class) {
                     var2.append(Arrays.toString((byte[])var8));
                  } else if (var8.getClass() == char[].class) {
                     var2.append(Arrays.toString((char[])var8));
                  } else if (var8.getClass() == double[].class) {
                     var2.append(Arrays.toString((double[])var8));
                  } else if (var8.getClass() == float[].class) {
                     var2.append(Arrays.toString((float[])var8));
                  } else if (var8.getClass() == int[].class) {
                     var2.append(Arrays.toString((int[])var8));
                  } else if (var8.getClass() == long[].class) {
                     var2.append(Arrays.toString((long[])var8));
                  } else if (var8.getClass() == short[].class) {
                     var2.append(Arrays.toString((short[])var8));
                  } else {
                     var2.append(Arrays.toString((Object[])var8));
                  }
               } else if (var8.getClass() == Character.class) {
                  var2.append('\'').append(var8).append('\'');
               } else if (var8.getClass() == String.class) {
                  var2.append('"').append(var8).append('"');
               } else {
                  var2.append(var8);
               }
            } catch (IllegalAccessException var9) {
               throw new AssertionError(var9);
            }
         }
      }

      var2.append("]");
      return var2.toString();
   }
}
