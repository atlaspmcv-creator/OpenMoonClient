import com.google.gson.annotations.SerializedName;
import lombok.Generated;

public class MinecraftProfile {
   @SerializedName("id")
   private String id;
   @SerializedName("name")
   private String name;

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public MinecraftProfile(String text, String text2) {
      this.id = text;
      this.name = text2;
   }

   @Generated
   public MinecraftProfile() {
   }
}
