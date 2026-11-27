import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.spi.CleanableThreadContextMap;
import org.apache.logging.log4j.util.SortedArrayStringMap;
import org.apache.logging.log4j.util.StringMap;
import org.tinylog.provider.ContextProvider;
import org.tinylog.provider.ProviderRegistry;

public class TinyLogThreadContextMap implements CleanableThreadContextMap {
   private static final ContextProvider contextProvider = ProviderRegistry.getLoggingProvider().getContextProvider();
   private static final StringMap emptyContextMap = new SortedArrayStringMap(1);

   public void removeAll(Iterable<String> iterable) {
      for (String text : iterable) {
         contextProvider.remove(text);
      }
   }

   public void putAll(Map<String, String> map) {
      for (Entry entry : map.entrySet()) {
         contextProvider.put((String)entry.getKey(), entry.getValue());
      }
   }

   public StringMap getReadOnlyContextData() {
      Map map = this.getCopy();
      if (map.isEmpty()) {
         return emptyContextMap;
      }

      SortedArrayStringMap sortedArrayStringMap = new SortedArrayStringMap();

      for (Entry entry : (Iterable<Entry>)map.entrySet()) {
         sortedArrayStringMap.putValue((String)entry.getKey(), entry.getValue());
      }

      return sortedArrayStringMap;
   }

   public void clear() {
      contextProvider.clear();
   }

   public boolean containsKey(String text) {
      return contextProvider.get(text) != null;
   }

   public String get(String text) {
      return contextProvider.get(text);
   }

   public Map<String, String> getCopy() {
      Map map = contextProvider.getMapping();
      return map == null ? new HashMap<>() : new HashMap<>(map);
   }

   public Map<String, String> getImmutableMapOrNull() {
      Map map = contextProvider.getMapping();
      return map == null ? null : new HashMap<>(map);
   }

   public boolean isEmpty() {
      return contextProvider.getMapping().isEmpty();
   }

   public void put(String text, String text2) {
      contextProvider.put(text, text2);
   }

   public void remove(String text) {
      contextProvider.remove(text);
   }

   static {
      emptyContextMap.freeze();
   }
}
