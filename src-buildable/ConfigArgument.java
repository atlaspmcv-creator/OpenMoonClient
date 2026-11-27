import java.util.Collection;
import java.util.Comparator;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class ConfigArgument extends CommandArgument<String> {
   public static ConfigArgumentBuilder builder() {
      return new ConfigArgumentBuilder();
   }

   @Override
   public boolean parse(String text) {
      this.value = text;
      return true;
   }

   @Override
   public String getUsage(String text) {
      Collection<Config> collection = MoonClient.getInstance().getConfigManager().getConfigMap().values();
      Tuple<Config, Integer> tuple = collection.stream()
         .map(config -> new Tuple<>(config, FuzzySearch.ratio(text, config.name())))
         .max(Comparator.comparing(Tuple::getSecond))
         .orElse(null);
      return tuple != null ? ((Config)tuple.getFirst()).name() : "[<text>]";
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
