import java.lang.reflect.Method;
import java.util.ArrayList;

public class NativeMemory {
   private static final LongSupplier bufferAllocatedSupplier = makeLongSupplier(
      new String[][]{
         {"sun.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"},
         {"jdk.internal.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"}
      }
   );
   private static final LongSupplier bufferMaximumSupplier = makeLongSupplier(new String[][]{{"sun.misc.VM", "maxDirectMemory"}, {"jdk.internal.misc.VM", "maxDirectMemory"}});

   public static long getBufferAllocated() {
      return bufferAllocatedSupplier == null ? -1L : bufferAllocatedSupplier.getAsLong();
   }

   public static long getBufferMaximum() {
      return bufferMaximumSupplier == null ? -1L : bufferMaximumSupplier.getAsLong();
   }

   private static LongSupplier makeLongSupplier(String[][] textArray) {
      ArrayList list = new ArrayList();

      for (String[] textArray2 : textArray) {
         try {
            return makeLongSupplier(textArray2);
         } catch (Throwable throwable) {
            list.add(throwable);
         }
      }

      for (Throwable throwable2 : (Iterable<Throwable>)list) {
         OptiFineConfig.warn(throwable2.getClass().getName() + ": " + throwable2.getMessage());
      }

      return null;
   }

   private static LongSupplier makeLongSupplier(String[] textArray) throws Exception {
      if (textArray.length < 2) {
         return null;
      }

      Class clazz = Class.forName(textArray[0]);
      Method method = clazz.getMethod(textArray[1]);
      method.setAccessible(true);
      Object object = null;

      for (int value = 2; value < textArray.length; value++) {
         String text = textArray[value];
         object = method.invoke(object);
         method = object.getClass().getMethod(text);
         method.setAccessible(true);
      }

      final Method method2 = method;
      final Object object2 = object;
      return new LongSupplier() {
         private boolean disabled = false;

         @Override
         public long getAsLong() {
            if (this.disabled) {
               return -1L;
            }

            try {
               return (Long)method2.invoke(object2);
            } catch (Throwable throwable) {
               OptiFineConfig.warn(throwable.getClass().getName() + ": " + throwable.getMessage());
               this.disabled = true;
               return -1L;
            }
         }
      };
   }
}
