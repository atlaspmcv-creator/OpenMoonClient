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
   private static final String Px = "settings.json";
   private static final String Py = "modules.json";
   private static final Gson Pz = new GsonBuilder().setPrettyPrinting().create();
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

   public void a(Path path) {
      this.file = path.resolve("settings.json");
      if (Files.exists(this.file)) {
         this.uD();
      } else {
         this.b(path.resolve("modules.json"));
      }
   }

   private void uD() {
      try {
         JsonElement jsonElement = JsonParser.parseString(Files.readString(this.file));
         if (!jsonElement.isJsonObject()) {
            return;
         }

         JsonObject jsonObject = jsonElement.getAsJsonObject();
         if (jsonObject.has("sections") && jsonObject.get("sections").isJsonObject()) {
            a(jsonObject.getAsJsonObject("sections"), this.sections);
         }

         if (jsonObject.has("active-config") && jsonObject.get("active-config").isJsonPrimitive()) {
            this.activeConfig = jsonObject.get("active-config").getAsString();
         }
      } catch (Exception exception) {
         MoonClient.getInstance().getLogger().error("Unable to read global settings", new Object[]{exception});
      }
   }

   public void zk() {
      if (this.file != null) {
         JsonObject jsonObject = new JsonObject();
         jsonObject.add("sections", i(this.sections));
         if (this.activeConfig != null) {
            jsonObject.addProperty("active-config", this.activeConfig);
         }

         try {
            Files.writeString(this.file, Pz.toJson(jsonObject), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
         } catch (IOException iOException) {
            MoonClient.getInstance().getLogger().error("Unable to save global settings", new Object[]{iOException});
         }
      }
   }

   public JsonObject zl() {
      return i(this.appearanceSections);
   }

   public void a(JsonObject jsonObject, JsonArray jsonArray) {
      if (this.general.zE().getValue()) {
         if (jsonObject != null) {
            a(jsonObject, this.appearanceSections);
         } else if (jsonArray != null) {
            SettingsMigrator.a(this, jsonArray, false);
         }
      }
   }

   public SettingsSection bI(String text) {
      for (SettingsSection settingsSection : this.sections) {
         if (settingsSection.bL(text)) {
            return settingsSection;
         }
      }

      return null;
   }

   private void b(Path path) {
      if (Files.exists(path)) {
         try {
            JsonElement jsonElement = JsonParser.parseString(Files.readString(path));
            if (jsonElement.isJsonArray()) {
               SettingsMigrator.a(this, jsonElement.getAsJsonArray(), true);
               MoonClient.getInstance().getLogger().info("Migrated global settings from the module storage");
            }
         } catch (Exception exception) {
            MoonClient.getInstance().getLogger().error("Unable to migrate global settings", new Object[]{exception});
         }
      }
   }

   private static JsonObject i(List<SettingsSection> list) {
      JsonObject jsonObject = new JsonObject();

      for (SettingsSection settingsSection : list) {
         jsonObject.add(settingsSection.bG(), settingsSection.zH());
      }

      return jsonObject;
   }

   private static void a(JsonObject jsonObject, List<SettingsSection> list) {
      for (SettingsSection settingsSection : list) {
         JsonElement jsonElement = jsonObject.get(settingsSection.bG());
         if (jsonElement != null && jsonElement.isJsonArray()) {
            settingsSection.b(jsonElement.getAsJsonArray());
         }
      }
   }

   @Generated
   public ThemeSection zm() {
      return this.theme;
   }

   @Generated
   public EffectsSection zn() {
      return this.effects;
   }

   @Generated
   public GeneralSection zo() {
      return this.general;
   }

   @Generated
   public InventorySection zp() {
      return this.inventory;
   }

   @Generated
   public List<SettingsSection> sections() {
      return this.sections;
   }

   @Generated
   public List<SettingsSection> zq() {
      return this.appearanceSections;
   }

   @Generated
   public Path zr() {
      return this.file;
   }

   @Generated
   public String cB() {
      return this.activeConfig;
   }

   @Generated
   public GlobalSettings bJ(String text) {
      this.activeConfig = text;
      return this;
   }
}
