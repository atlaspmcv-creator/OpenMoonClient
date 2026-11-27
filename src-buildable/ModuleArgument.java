import java.util.Collection;
import java.util.Comparator;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class ModuleArgument extends CommandArgument<Module> {
   public static ModuleArgumentBuilder builder() {
      return new ModuleArgumentBuilder();
   }

   @Override
   public boolean parse(String text) {
      Module module = MoonClient.getInstance().getModuleManager().getByName(text.toLowerCase());
      if (module == null) {
         return false;
      }

      this.value = module;
      return true;
   }

   @Override
   public String getUsage(String text) {
      Collection<Module> collection = MoonClient.getInstance().getModuleManager().getRegistry().getNameMap().values();
      String text2 = text.toLowerCase();
      Tuple<Module, Integer> tuple = collection.stream()
         .map(module -> new Tuple<>(module, FuzzySearch.ratio(text2, module.name().toLowerCase())))
         .max(Comparator.comparing(Tuple::getSecond))
         .orElse(null);
      return tuple != null ? ((Module)tuple.getFirst()).name().toLowerCase() : null;
   }

   @Override
   public ArgumentSeparator getSeparator() {
      return ArgumentSeparator.ALWAYS;
   }

   @Override
   public boolean isGreedy() {
      return false;
   }
}
