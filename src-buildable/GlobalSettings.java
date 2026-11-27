import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import lombok.Generated;

public class GlobalSettings {
   private static final String settingsFileName = "settings.json";
   private static final String modulesFileName = "modules.json";
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final ThemeSection theme = new ThemeSection();
   private final EffectsSection effects = new EffectsSection();
   private final GeneralSection general = new GeneralSection();
   private final InventorySection inventory = new InventorySection();
   private final List<SettingsSection> sections = List.of(this.theme, this.effects, this.general, this.inventory);
   private final List<SettingsSection> appearanceSections = List.of(this.theme, this.effects);
   private Path file;
   private String activeConfig;

   public GlobalSettings() {
      for (SettingsSection settingsSection : this.sections) {
         settingsSection.init();
      }
   }

   public void load(Path path) {
      this.file = path.resolve("settings.json");
      if (Files.exists(this.file)) {
         this.readSettings();
      } else {
         this.migrateLegacySettings(path.resolve("modules.json"));
      }
   }

   private void readSettings() {
      try {
         JsonElement jsonElement = JsonParser.parseString(Files.readString(this.file));
         if (!jsonElement.isJsonObject()) {
            return;
         }

         JsonObject jsonObject = jsonElement.getAsJsonObject();
         if (jsonObject.has("sections") && jsonObject.get("sections").isJsonObject()) {
            applySections(jsonObject.getAsJsonObject("sections"), this.sections);
         }

         if (jsonObject.has("active-config") && jsonObject.get("active-config").isJsonPrimitive()) {
            this.activeConfig = jsonObject.get("active-config").getAsString();
         }
      } catch (Exception exception) {
         MoonClient.getInstance().getLogger().error("Unable to read global settings", new Object[]{exception});
      }
   }

   public void save() {
      if (this.file != null) {
         JsonObject jsonObject = new JsonObject();
         jsonObject.add("sections", sectionsToJson(this.sections));
         if (this.activeConfig != null) {
            jsonObject.addProperty("active-config", this.activeConfig);
         }

         try {
            Files.writeString(this.file, gson.toJson(jsonObject), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
         } catch (IOException iOException) {
            MoonClient.getInstance().getLogger().error("Unable to save global settings", new Object[]{iOException});
         }
      }
   }

   public JsonObject toAppearanceJson() {
      return sectionsToJson(this.appearanceSections);
   }

   public void applyAppearanceJson(JsonObject jsonObject, JsonArray jsonArray) {
      if (this.general.getApplyConfigTheme().getValue()) {
         if (jsonObject != null) {
            applySections(jsonObject, this.appearanceSections);
         } else if (jsonArray != null) {
            SettingsMigrator.migrate(this, jsonArray, false);
         }
      }
   }

   public SettingsSection getSectionByName(String text) {
      for (SettingsSection settingsSection : this.sections) {
         if (settingsSection.matchesSearch(text)) {
            return settingsSection;
         }
      }

      return null;
   }

   private void migrateLegacySettings(Path path) {
      if (Files.exists(path)) {
         try {
            JsonElement jsonElement = JsonParser.parseString(Files.readString(path));
            if (jsonElement.isJsonArray()) {
               SettingsMigrator.migrate(this, jsonElement.getAsJsonArray(), true);
               MoonClient.getInstance().getLogger().info("Migrated global settings from the module storage");
            }
         } catch (Exception exception) {
            MoonClient.getInstance().getLogger().error("Unable to migrate global settings", new Object[]{exception});
         }
      }
   }

   private static JsonObject sectionsToJson(List<SettingsSection> list) {
      JsonObject jsonObject = new JsonObject();

      for (SettingsSection settingsSection : list) {
         jsonObject.add(settingsSection.getId(), settingsSection.getSettingsJson());
      }

      return jsonObject;
   }

   private static void applySections(JsonObject jsonObject, List<SettingsSection> list) {
      for (SettingsSection settingsSection : list) {
         JsonElement jsonElement = jsonObject.get(settingsSection.getId());
         if (jsonElement != null && jsonElement.isJsonArray()) {
            settingsSection.loadJsonArray(jsonElement.getAsJsonArray());
         }
      }
   }

   @Generated
   public ThemeSection getTheme() {
      return this.theme;
   }

   @Generated
   public EffectsSection getEffects() {
      return this.effects;
   }

   @Generated
   public GeneralSection getGeneral() {
      return this.general;
   }

   @Generated
   public InventorySection getInventory() {
      return this.inventory;
   }

   @Generated
   public List<SettingsSection> sections() {
      return this.sections;
   }

   @Generated
   public List<SettingsSection> getAppearanceSections() {
      return this.appearanceSections;
   }

   @Generated
   public Path getFile() {
      return this.file;
   }

   @Generated
   public String getActiveConfig() {
      return this.activeConfig;
   }

   @Generated
   public GlobalSettings setActiveConfig(String text) {
      this.activeConfig = text;
      return this;
   }
}
