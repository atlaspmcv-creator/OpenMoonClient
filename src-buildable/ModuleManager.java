import com.google.common.collect.ClassToInstanceMap;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
   private final ModuleRegistry registry = new ModuleRegistry();

   public void add(Module module) {
      this.registry.register(module);
   }

   public void remove(Module module) {
      this.registry.remove(module);
   }

   public Module getByName(String text) {
      return this.registry.getByName(text.toLowerCase());
   }

   public <T extends Module> T getByClass(Class<? extends Module> clazz) {
      return (T)this.registry.getByClass(clazz);
   }

   public List<Module> getByCategory(ModuleCategory moduleCategory) {
      return this.registry.values().stream().filter(module -> module.getCategory() == moduleCategory).collect(Collectors.toList());
   }

   public ModuleRegistry getRegistry() {
      return this.registry;
   }

   public ClassToInstanceMap<Module> getClassMap() {
      return this.registry.getClassMap();
   }
}
