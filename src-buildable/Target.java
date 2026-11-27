import com.google.gson.annotations.SerializedName;
import lombok.Generated;
import net.minecraft.entity.player.EntityPlayer;

public class Target {
   @SerializedName("name")
   private final String name;

   public boolean matches(EntityPlayer player) {
      return player.getName().equals(this.name);
   }

   @Generated
   public String name() {
      return this.name;
   }

   @Generated
   public Target(String text) {
      this.name = text;
   }
}
