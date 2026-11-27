import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class SettingContainer {
   private static final TaggedLogger logger = Logger.tag("settings/container");
   private final List<Setting> settings = new ArrayList<>();

   public void resolveSettings() {
      for (Field field : this.getClass().getDeclaredFields()) {
         try {
            field.setAccessible(true);
            if (field.get(this) instanceof Setting setting) {
               this.settings.add(setting);
            }
         } catch (IllegalAccessException illegalAccessException) {
            logger.error("Error while resolving properties in object " + this, new Object[]{illegalAccessException});
         }
      }
   }

   public Setting getSetting(String text) {
      for (Setting setting : this.getSettings()) {
         if (setting.getId().equalsIgnoreCase(text)) {
            return setting;
         }
      }

      return null;
   }

   @Generated
   public List<Setting> getSettings() {
      return this.settings;
   }
}
