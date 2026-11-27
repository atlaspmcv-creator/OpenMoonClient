import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DynamicLightsMap {
   private final Map<Integer, DynamicLight> map = new HashMap<>();
   private final List<DynamicLight> list = new ArrayList<>();
   private boolean dirty = false;

   public DynamicLight put(int value, DynamicLight dynamicLight) {
      DynamicLight dynamicLight2 = this.map.put(value, dynamicLight);
      this.setDirty();
      return dynamicLight2;
   }

   public DynamicLight get(int value) {
      return this.map.get(value);
   }

   public int size() {
      return this.map.size();
   }

   public DynamicLight remove(int value) {
      DynamicLight dynamicLight = this.map.remove(value);
      if (dynamicLight != null) {
         this.setDirty();
      }

      return dynamicLight;
   }

   public void clear() {
      this.map.clear();
      this.list.clear();
      this.setDirty();
   }

   private void setDirty() {
      this.dirty = true;
   }

   public List<DynamicLight> valueList() {
      if (this.dirty) {
         this.list.clear();
         this.list.addAll(this.map.values());
         this.dirty = false;
      }

      return this.list;
   }
}
