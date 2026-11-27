import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class RandomEntityProperties {
   public String name = null;
   public String basePath = null;
   public ResourceLocation[] resourceLocations = null;
   public RandomEntityRule[] rules = null;

   public RandomEntityProperties(String text, ResourceLocation[] locationArray) {
      ConnectedParser connectedParser = new ConnectedParser("RandomEntities");
      this.name = connectedParser.parseName(text);
      this.basePath = connectedParser.parseBasePath(text);
      this.resourceLocations = locationArray;
   }

   public RandomEntityProperties(Properties properties, String text, ResourceLocation location) {
      ConnectedParser connectedParser = new ConnectedParser("RandomEntities");
      this.name = connectedParser.parseName(text);
      this.basePath = connectedParser.parseBasePath(text);
      this.rules = this.parseRules(properties, text, location, connectedParser);
   }

   public ResourceLocation getTextureLocation(ResourceLocation location, IRandomEntity iRandomEntity) {
      if (this.rules != null) {
         for (RandomEntityRule randomEntityRule : this.rules) {
            if (randomEntityRule.matches(iRandomEntity)) {
               return randomEntityRule.getTextureLocation(location, iRandomEntity.getId());
            }
         }
      }

      if (this.resourceLocations != null) {
         int value = iRandomEntity.getId();
         int value2 = value % this.resourceLocations.length;
         return this.resourceLocations[value2];
      } else {
         return location;
      }
   }

   private RandomEntityRule[] parseRules(Properties properties, String text, ResourceLocation location, ConnectedParser connectedParser) {
      ArrayList list = new ArrayList();
      int value = properties.size();

      for (int value2 = 0; value2 < value; value2++) {
         int value3 = value2 + 1;
         String text2 = properties.getProperty("textures." + value3);
         if (text2 == null) {
            text2 = properties.getProperty("skins." + value3);
         }

         if (text2 != null) {
            RandomEntityRule randomEntityRule = new RandomEntityRule(properties, text, location, value3, text2, connectedParser);
            if (randomEntityRule.isValid(text)) {
               list.add(randomEntityRule);
            }
         }
      }

      return (RandomEntityRule[])list.toArray(new RandomEntityRule[0]);
   }

   public boolean isValid(String text) {
      if (this.resourceLocations == null && this.rules == null) {
         OptiFineConfig.warn("No skins specified: " + text);
         return false;
      }

      if (this.rules != null) {
         for (RandomEntityRule randomEntityRule : this.rules) {
            if (!randomEntityRule.isValid(text)) {
               return false;
            }
         }
      }

      if (this.resourceLocations != null) {
         for (ResourceLocation location : this.resourceLocations) {
            if (!OptiFineConfig.hasResource(location)) {
               OptiFineConfig.warn("Texture not found: " + location.getResourcePath());
               return false;
            }
         }
      }

      return true;
   }

   public boolean isDefault() {
      return this.rules == null && this.resourceLocations == null;
   }
}
