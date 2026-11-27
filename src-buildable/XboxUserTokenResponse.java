import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class XboxUserTokenResponse {
   @SerializedName("Token")
   private String token;

   @Generated
   public String getToken() {
      return this.token;
   }

   @Generated
   public XboxUserTokenResponse J(String text) {
      this.token = text;
      return this;
   }

   @Generated
   public XboxUserTokenResponse(String text) {
      this.token = text;
   }

   @Generated
   public XboxUserTokenResponse() {
   }
}
