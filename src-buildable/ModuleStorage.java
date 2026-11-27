import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collection;

public class ModuleStorage {
   private static final String ep = "modules.json";
   private final Gson eq = new GsonBuilder().setPrettyPrinting().create();
   private final Path er;

   public ModuleStorage(Path path) {
      try {
         if (Files.notExists(path)) {
            Files.createDirectory(path);
         }
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Could not create storage file, do you have enough permissions on the host pc?", new Object[]{iOException});
         iOException.printStackTrace();
      }

      this.er = path.resolve("modules.json");
   }

   public void a(Collection<Module> collection) {
      JsonElement[] jsonElementArray = collection.stream().map(Module::toJson).toArray(JsonElement[]::new);
      String text = this.eq.toJson(jsonElementArray);

      try {
         Files.writeString(this.er, text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Failed to save the module storage to the disk, user configurations purged", new Object[]{iOException});
         iOException.printStackTrace();
      }
   }

   public boolean a(ModuleRegistry moduleRegistry) {
      if (!Files.exists(this.er)) {
         MoonClient.getInstance().getLogger().info("No module storage found on disk, skipping load of user configuration");
         return false;
      }

      JsonElement jsonElement;
      try {
         jsonElement = JsonParser.parseString(Files.readString(this.er));
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Unable to parse module storage file", new Object[]{iOException});
         iOException.printStackTrace();
         return false;
      }

      if (jsonElement.isJsonArray()) {
         for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
            if (jsonElement2.isJsonObject()) {
               JsonObject jsonObject = jsonElement2.getAsJsonObject();
               Module module = moduleRegistry.getByName(jsonObject.get("name").getAsString().toLowerCase());
               if (module != null) {
                  try {
                     module.fromJson(jsonObject, true);
                  } catch (Exception exception) {
                     MoonClient.getInstance().getLogger().error("Unable to load " + module.fancyName() + " module!");
                  }
               }
            }
         }
      }

      return true;
   }
}
