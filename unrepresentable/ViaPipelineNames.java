import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Objects;

class ViaPipelineNames extends pz {
   ViaPipelineNames(<unrepresentable> var1, UserConnection var2) {
      Objects.requireNonNull(var1);
      super(var2);
   }

   @Override
   public String sB() {
      return "decoder";
   }

   @Override
   public String sC() {
      return "encoder";
   }

   @Override
   public String sD() {
      return "decompress";
   }

   @Override
   public String sE() {
      return "compress";
   }
}
