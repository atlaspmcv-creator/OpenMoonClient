import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class OAuthTokenResponse {
   @SerializedName("access_token")
   private String accessToken;
   @SerializedName("refresh_token")
   private String refreshToken;

   @Generated
   public String getAccessToken() {
      return this.accessToken;
   }

   @Generated
   public String getRefreshToken() {
      return this.refreshToken;
   }

   @Generated
   public OAuthTokenResponse I(String text) {
      this.accessToken = text;
      return this;
   }

   @Generated
   public OAuthTokenResponse setRefreshToken(String text) {
      this.refreshToken = text;
      return this;
   }

   @Generated
   public OAuthTokenResponse(String text, String text2) {
      this.accessToken = text;
      this.refreshToken = text2;
   }

   @Generated
   public OAuthTokenResponse() {
   }
}
