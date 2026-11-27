import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class Account {
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private static final TaggedLogger logger = Logger.tag("accounts/account");
   private AccountData data;
   private AccountType type;

   public void authenticate() {
      Authenticator authenticator = this.type.authenticator();
      authenticator.authenticate(this);
   }

   public JsonObject toJson() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("type", this.type.name());
      jsonObject.add("data", gson.toJsonTree(this.data));
      return jsonObject;
   }

   public static Account fromJson(JsonElement jsonElement) {
      if (jsonElement.isJsonObject()) {
         JsonObject jsonObject = jsonElement.getAsJsonObject();
         if (jsonObject.has("type") && jsonObject.has("data")) {
            AccountType accountType = AccountType.valueOf(jsonObject.get("type").getAsString());
            AccountData accountData = (AccountData)gson.fromJson(jsonObject.get("data"), accountType.dataType());
            return new Account(accountData, accountType);
         } else {
            logger.error("Invalid json object received to parse, continuing");
            return null;
         }
      } else {
         logger.error("Invalid json type received, continuing");
         return null;
      }
   }

   @Generated
   public AccountData getData() {
      return this.data;
   }

   @Generated
   public AccountType getType() {
      return this.type;
   }

   @Generated
   public Account setData(AccountData accountData) {
      this.data = accountData;
      return this;
   }

   @Generated
   public Account setType(AccountType accountType) {
      this.type = accountType;
      return this;
   }

   @Generated
   public Account() {
   }

   @Generated
   public Account(AccountData accountData, AccountType accountType) {
      this.data = accountData;
      this.type = accountType;
   }
}
