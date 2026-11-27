import com.google.gson.annotations.SerializedName;
import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;

public class Friend {
   @SerializedName("name")
   private final String name;
   @SerializedName("alias")
   private String alias = "";

   public boolean matches(EntityPlayer player) {
      return player.getName().equals(this.name);
   }

   @Generated
   public Friend setAlias(String text) {
      this.alias = text;
      return this;
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public String getAlias() {
      return this.alias;
   }

   @Generated
   public Friend(String text) {
      this.name = text;
   }
}
