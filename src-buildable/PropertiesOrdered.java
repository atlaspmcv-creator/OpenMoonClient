import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.Set;

public class PropertiesOrdered extends Properties {
   private final Set<Object> keysOrdered = new LinkedHashSet<>();

   @Override
   public synchronized Object put(Object object, Object object2) {
      this.keysOrdered.add(object);
      return super.put(object, object2);
   }

   @Override
   public Set<Object> keySet() {
      Set set = super.keySet();
      this.keysOrdered.retainAll(set);
      return Collections.unmodifiableSet(this.keysOrdered);
   }

   @Override
   public synchronized Enumeration<Object> keys() {
      return Collections.enumeration(this.keySet());
   }
}
