import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class ProfileNameRequest {
   @SerializedName("profileName")
   private String profileName;

   @Generated
   public String getProfileName() {
      return this.profileName;
   }

   @Generated
   public ProfileNameRequest(String text) {
      this.profileName = text;
   }

   @Generated
   public ProfileNameRequest() {
   }
}
