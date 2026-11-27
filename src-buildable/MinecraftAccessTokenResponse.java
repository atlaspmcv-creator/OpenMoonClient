import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class MinecraftAccessTokenResponse {
   @SerializedName("access_token")
   private String accessToken;

   @Generated
   public String getAccessToken() {
      return this.accessToken;
   }

   @Generated
   public MinecraftAccessTokenResponse H(String text) {
      this.accessToken = text;
      return this;
   }

   @Generated
   public MinecraftAccessTokenResponse(String text) {
      this.accessToken = text;
   }

   @Generated
   public MinecraftAccessTokenResponse() {
   }
}
