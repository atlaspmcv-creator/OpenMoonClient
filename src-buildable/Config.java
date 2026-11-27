import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import lombok.Generated;

public class Config {
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   @SerializedName("name")
   private String name;
   @SerializedName("modules")
   private JsonArray modules;
   @SerializedName("globals")
   private JsonObject globals;
   private transient long lastModified;

   public Config(String text) {
      this.name = text;
   }

   public boolean save(File file) {
      File file2 = new File(file, this.name + ".json");
      ModuleRegistry moduleRegistry = MoonClient.getInstance().getModuleManager().getRegistry();
      JsonArray jsonArray = new JsonArray();

      for (Module module : moduleRegistry.values()) {
         jsonArray.add(module.toJson());
      }

      this.modules = jsonArray;
      this.globals = MoonClient.getInstance().getGlobalSettings().toAppearanceJson();
      String text = gson.toJson(this);

      try {
         Files.writeString(file2.toPath(), text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         ChatUtils.sendMessage("<red>Failed to save the configuration " + this.name + " (" + iOException.getMessage() + ")");
         return false;
      }

      this.lastModified = file2.lastModified();
      return true;
   }

   public boolean load(File file) {
      File file2 = new File(file, this.name + ".json");
      if (!Files.exists(file2.toPath())) {
         ChatUtils.sendMessage("<red>Failed to load configuration " + this.name + " as it could not be found on the disk.");
         return false;
      }

      Config config;
      try {
         config = (Config)gson.fromJson(Files.readString(file2.toPath()), Config.class);
      } catch (IOException | JsonParseException exception) {
         ChatUtils.sendMessage("<red>Unable to read configuration file " + this.name + " (" + exception.getMessage() + ")");
         return false;
      }

      if (config != null && config.getModules() != null) {
         this.modules = config.getModules();
         this.globals = config.getGlobals();
         ModuleRegistry moduleRegistry = MoonClient.getInstance().getModuleManager().getRegistry();

         for (Module module : MoonClient.getInstance().getModuleManager().getRegistry().values()) {
            module.setEnabled(false);
         }

         if (this.modules.isJsonArray()) {
            for (JsonElement jsonElement : this.modules.getAsJsonArray()) {
               if (jsonElement.isJsonObject() && isString(jsonElement.getAsJsonObject().get("name"))) {
                  JsonObject jsonObject = jsonElement.getAsJsonObject();
                  Module module2 = moduleRegistry.getByName(jsonObject.get("name").getAsString().toLowerCase());
                  if (module2 != null) {
                     try {
                        module2.fromJson(jsonObject, false);
                     } catch (Exception exception2) {
                        MoonClient.getInstance().getLogger().error("Unable to load " + module2.fancyName() + " from configuration " + this.name);
                     }
                  }
               }
            }
         }

         MoonClient.getInstance().getGlobalSettings().applyAppearanceJson(this.globals, this.modules);
         return true;
      } else {
         ChatUtils.sendMessage("<red>The configuration file " + this.name + " is empty or corrupted");
         return false;
      }
   }

   private static boolean isString(JsonElement jsonElement) {
      return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString();
   }

   public boolean delete(File file) {
      File file2 = new File(file, this.name + ".json");
      if (!Files.exists(file2.toPath())) {
         ChatUtils.sendMessage("<red>Failed to delete configuration " + this.name + " as it could not be found on the disk.");
         return false;
      }

      try {
         Files.delete(file2.toPath());
         return true;
      } catch (IOException iOException) {
         ChatUtils.sendMessage("<red>Failed to delete configuration " + this.name + " (" + iOException.getMessage() + ")");
         return false;
      }
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public JsonArray getModules() {
      return this.modules;
   }

   @Generated
   public JsonObject getGlobals() {
      return this.globals;
   }

   @Generated
   public long getLastModified() {
      return this.lastModified;
   }

   @Generated
   public Config setName(String text) {
      this.name = text;
      return this;
   }

   @Generated
   public Config setModules(JsonArray jsonArray) {
      this.modules = jsonArray;
      return this;
   }

   @Generated
   public Config setGlobals(JsonObject jsonObject) {
      this.globals = jsonObject;
      return this;
   }

   @Generated
   public Config setLastModified(long longValue) {
      this.lastModified = longValue;
      return this;
   }
}
