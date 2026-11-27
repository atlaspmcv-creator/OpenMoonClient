import java.lang.reflect.Array;
import java.util.ArrayDeque;

public class ArrayCache {
   private Class elementClass = null;
   private int amw = 0;
   private final ArrayDeque cache = new ArrayDeque();

   public ArrayCache(Class clazz, int value) {
      this.elementClass = clazz;
      this.amw = value;
   }

   public synchronized Object allocate(int value) {
      Object object = this.cache.pollLast();
      if (object == null || Array.getLength(object) < value) {
         object = Array.newInstance(this.elementClass, value);
      }

      return object;
   }

   public synchronized void free(Object object) {
      if (object != null) {
         Class clazz = object.getClass();
         if (clazz.getComponentType() != this.elementClass) {
            throw new IllegalArgumentException("Wrong component type");
         }

         if (this.cache.size() < this.amw) {
            this.cache.add(object);
         }
      }
   }
}
