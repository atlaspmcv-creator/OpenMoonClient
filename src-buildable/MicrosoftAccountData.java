import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class MicrosoftAccountData extends AccountData {
   @SerializedName("refreshToken")
   private String refreshToken;
   @SerializedName("accessToken")
   private String accessToken;

   @Generated
   public String aW() {
      return this.refreshToken;
   }

   @Generated
   public String aX() {
      return this.accessToken;
   }

   @Generated
   public MicrosoftAccountData k(String text) {
      this.refreshToken = text;
      return this;
   }

   @Generated
   public MicrosoftAccountData l(String text) {
      this.accessToken = text;
      return this;
   }

   @Generated
   public MicrosoftAccountData() {
   }

   @Generated
   public MicrosoftAccountData(String text, String text2) {
      this.refreshToken = text;
      this.accessToken = text2;
   }
}
