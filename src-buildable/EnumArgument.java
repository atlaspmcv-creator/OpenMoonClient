import java.util.Arrays;
import java.util.Comparator;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class EnumArgument<T extends Enum<?>> extends CommandArgument<T> {
   private CommandAliases aliases;

   public static <T extends Enum<?>> EnumArgumentBuilder<T> builder(Class<T> clazz) {
      return new EnumArgumentBuilder<>(clazz);
   }

   @Override
   public boolean parse(String text) {
      String[] textArray = this.aliases.value();
      String text2 = text.toLowerCase();

      for (int value2 = 0; value2 < textArray.length; value2++) {
         String text3 = textArray[value2];
         if (text3.equalsIgnoreCase(text2)) {
            this.value = this.getType().getEnumConstants()[value2];
            return true;
         }
      }

      return false;
   }

   @Override
   public String getUsage(String text) {
      String[] textArray = this.aliases.value();
      String text2 = text.toLowerCase();
      Tuple tuple = Arrays.stream(textArray)
         .map(text3 -> new Tuple<>(text3, FuzzySearch.ratio(text2, text3.toLowerCase())))
         .max(Comparator.comparing(Tuple::getSecond))
         .orElse(null);
      return tuple != null ? (String)tuple.getFirst() : "";
   }

   public void loadAliases() {
      if (!this.getType().isAnnotationPresent(CommandAliases.class)) {
         throw new RuntimeException("Missing mapping annotation on type argument " + this.getType().getSimpleName());
      }

      this.aliases = this.getType().getAnnotation(CommandAliases.class);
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
