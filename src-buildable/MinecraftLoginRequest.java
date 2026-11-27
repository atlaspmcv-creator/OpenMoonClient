import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class MinecraftLoginRequest {
   @SerializedName("identityToken")
   private String identityToken;

   @Generated
   public String bq() {
      return this.identityToken;
   }

   @Generated
   public MinecraftLoginRequest t(String text) {
      this.identityToken = text;
      return this;
   }

   @Generated
   public MinecraftLoginRequest(String text) {
      this.identityToken = text;
   }
}
