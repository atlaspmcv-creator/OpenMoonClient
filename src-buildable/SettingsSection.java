import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;

public abstract class SettingsSection extends SettingContainer {
   private final String id;
   private final String displayName;
   private final String description;
   private final String icon;
   private final Map<String, JsonObject> defaults = new HashMap<>();
   private final Map<Setting<?>, String> headings = new HashMap<>();

   protected SettingsSection(String text, String text2, String text3, String text4) {
      this.id = text;
      this.displayName = text2;
      this.description = text3;
      this.icon = text4;
   }

   public void init() {
      this.resolveSettings();

      for (Setting setting : this.getSettings()) {
         JsonObject jsonObject = setting.toJson();
         if (jsonObject != null) {
            this.defaults.put(setting.getId(), jsonObject);
         }
      }
   }

   protected void setHeading(Setting<?> setting, String text) {
      this.headings.put(setting, text);
   }

   public String getHeading(Setting<?> setting) {
      return this.headings.get(setting);
   }

   public void resetDefaults() {
      for (Setting setting : this.getSettings()) {
         JsonObject jsonObject = this.defaults.get(setting.getId());
         if (jsonObject != null) {
            setting.fromJson(jsonObject.deepCopy());
         }
      }
   }

   public boolean isModified() {
      for (Setting setting : this.getSettings()) {
         JsonObject jsonObject = this.defaults.get(setting.getId());
         if (jsonObject != null && !jsonObject.equals(setting.toJson())) {
            return true;
         }
      }

      return false;
   }

   public boolean matchesSearch(String text) {
      if (text.isEmpty()) {
         return false;
      }

      String text2 = text.toLowerCase(Locale.ROOT);
      if (this.displayName.toLowerCase(Locale.ROOT).contains(text2)) {
         return true;
      }

      for (Setting setting : this.getSettings()) {
         String text3 = setting.displayName();
         if (setting.isVisible() && text3 != null && text3.toLowerCase(Locale.ROOT).contains(text2)) {
            return true;
         }
      }

      return false;
   }

   public JsonArray getSettingsJson() {
      JsonArray jsonArray = new JsonArray();

      for (Setting setting : this.getSettings()) {
         JsonObject jsonObject = setting.toJson();
         if (jsonObject != null) {
            jsonArray.add(jsonObject);
         }
      }

      return jsonArray;
   }

   public void loadJsonArray(JsonArray jsonArray) {
      for (JsonElement jsonElement : jsonArray) {
         if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (jsonObject.has("name")) {
               Setting setting = this.getSetting(jsonObject.get("name").getAsString());
               if (setting != null) {
                  try {
                     setting.fromJson(jsonObject);
                  } catch (Exception exception) {
                     MoonClient.getInstance().getLogger().error("Unable to load global setting " + this.id + "." + setting.getId());
                  }
               }
            }
         }
      }
   }

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public String displayName() {
      return this.displayName;
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public String icon() {
      return this.icon;
   }

   @Generated
   public Map<String, JsonObject> getDefaults() {
      return this.defaults;
   }

   @Generated
   public Map<Setting<?>, String> getHeadings() {
      return this.headings;
   }
}
