import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collection;

public class AccountStorage {
   private static final String fileName = "accounts.json";
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final Path file;

   public AccountStorage(Path path) {
      try {
         if (Files.notExists(path)) {
            Files.createDirectory(path);
         }
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Could not create storage file, do you have enough permissions on the host pc?", new Object[]{iOException});
         iOException.printStackTrace();
      }

      this.file = path.resolve("accounts.json");
   }

   public void save(Collection<Account> collection) {
      JsonElement[] jsonElementArray = collection.stream().map(Account::toJson).toArray(JsonElement[]::new);
      String text = this.gson.toJson(jsonElementArray);

      try {
         Files.writeString(this.file, text, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         MoonClient.getInstance().getLogger().error("Failed to save the account storage to the disk, saved alts purged", new Object[]{iOException});
         iOException.printStackTrace();
      }
   }

   public void load() {
      if (!Files.exists(this.file)) {
         MoonClient.getInstance().getLogger().info("No account storage found on disk, skipping load of saved alts");
      } else {
         JsonElement jsonElement;
         try {
            jsonElement = JsonParser.parseString(Files.readString(this.file));
         } catch (IOException iOException) {
            MoonClient.getInstance().getLogger().error("Unable to parse module storage file", new Object[]{iOException});
            iOException.printStackTrace();
            return;
         }

         if (jsonElement.isJsonArray()) {
            for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
               Account account = Account.fromJson(jsonElement2);
               if (account != null) {
                  MoonClient.getInstance().getAccountList().add(account);
               }
            }
         }
      }
   }
}
