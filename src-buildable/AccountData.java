import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class AccountData {
   @SerializedName("name")
   private String name;
   @SerializedName("sessions")
   private Map<String, AccountSessionData> sessions = new HashMap<>();

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public Map<String, AccountSessionData> getSessions() {
      return this.sessions;
   }

   @Generated
   public AccountData setName(String text) {
      this.name = text;
      return this;
   }

   @Generated
   public AccountData setSessions(Map<String, AccountSessionData> map) {
      this.sessions = map;
      return this;
   }

   @Generated
   public AccountData() {
   }

   @Generated
   public AccountData(String text, Map<String, AccountSessionData> map) {
      this.name = text;
      this.sessions = map;
   }
}
