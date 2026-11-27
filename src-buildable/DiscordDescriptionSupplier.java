import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public class DiscordDescriptionSupplier implements DiscordRpcText {
   private static final Minecraft minecraft = Minecraft.getMinecraft();

   @Override
   public String content() {
      String text = "In menu";
      ServerData serverData = minecraft.getCurrentServerData();
      if (!minecraft.isGamePaused()) {
         if (minecraft.isSingleplayer()) {
            text = "In single-player";
         } else if (minecraft.thePlayer != null && minecraft.theWorld != null && serverData != null) {
            text = "Playing on " + serverData.serverIP;
         }
      }

      return text;
   }
}
