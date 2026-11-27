import java.util.Comparator;

public class CustomItemsComparator implements Comparator {
   @Override
   public int compare(Object object, Object object2) {
      CustomItemProperties customItemProperties = (CustomItemProperties)object;
      CustomItemProperties customItemProperties2 = (CustomItemProperties)object2;
      return customItemProperties.weight != customItemProperties2.weight
         ? customItemProperties2.weight - customItemProperties.weight
         : (!OptiFineConfig.equals(customItemProperties.basePath, customItemProperties2.basePath) ? customItemProperties.basePath.compareTo(customItemProperties2.basePath) : customItemProperties.name.compareTo(customItemProperties2.name));
   }
}
