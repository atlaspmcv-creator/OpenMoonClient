import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfiguration;
import org.tinylog.Logger;

public class MoonMinecraft extends Minecraft {
   public MoonMinecraft(GameConfiguration gameConfiguration) {
      super(gameConfiguration);
   }

   @Override
   protected void aL() {
      Logger.info("Starting up Moon Client");
   }

   @Override
   protected void aM() {
      new MoonClient().startup();
   }
}
