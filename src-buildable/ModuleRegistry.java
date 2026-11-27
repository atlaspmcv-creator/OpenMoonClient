import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ModuleRegistry {
   private final Map<String, Module> modulesByName = new HashMap<>();
   private final ClassToInstanceMap<Module> modulesByClass = MutableClassToInstanceMap.create();

   public void register(Module module) {
      this.modulesByName.put(module.name().toLowerCase(), module);
      if (!(module instanceof ScriptModule)) {
         this.modulesByClass.put(module.getClass(), module);
      }
   }

   public Module getByName(String text) {
      return this.modulesByName.get(text);
   }

   public <T extends Module> T getByClass(Class<? extends T> clazz) {
      return (T)this.modulesByClass.get(clazz);
   }

   public Module remove(Module module) {
      this.modulesByName.remove(module.name().toLowerCase());
      this.modulesByClass.remove(module.getClass());
      return module;
   }

   public Collection<Module> values() {
      return this.modulesByName.values();
   }

   public ClassToInstanceMap<Module> getClassMap() {
      return this.modulesByClass;
   }

   public Map<String, Module> getNameMap() {
      return this.modulesByName;
   }
}
