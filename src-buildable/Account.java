import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class Account {
   private static final Gson bi = new GsonBuilder().setPrettyPrinting().create();
   private static final TaggedLogger bj = Logger.tag("accounts/account");
   private AccountData data;
   private AccountType type;

   public void aN() {
      Authenticator authenticator = this.type.authenticator();
      authenticator.c(this);
   }

   public JsonObject aO() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("type", this.type.name());
      jsonObject.add("data", bi.toJsonTree(this.data));
      return jsonObject;
   }

   public static Account a(JsonElement jsonElement) {
      if (jsonElement.isJsonObject()) {
         JsonObject jsonObject = jsonElement.getAsJsonObject();
         if (jsonObject.has("type") && jsonObject.has("data")) {
            AccountType accountType = AccountType.valueOf(jsonObject.get("type").getAsString());
            AccountData accountData = (AccountData)bi.fromJson(jsonObject.get("data"), accountType.dataType());
            return new Account(accountData, accountType);
         } else {
            bj.error("Invalid json object received to parse, continuing");
            return null;
         }
      } else {
         bj.error("Invalid json type received, continuing");
         return null;
      }
   }

   @Generated
   public AccountData aP() {
      return this.data;
   }

   @Generated
   public AccountType aQ() {
      return this.type;
   }

   @Generated
   public Account a(AccountData accountData) {
      this.data = accountData;
      return this;
   }

   @Generated
   public Account a(AccountType accountType) {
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
