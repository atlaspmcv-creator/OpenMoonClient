import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBiped;

public class PlayerConfigurations {
   private static Map mapConfigurations = null;
   private static final boolean reloadPlayerItems = Boolean.getBoolean("player.models.reload");
   private static long timeReloadPlayerItemsMs = System.currentTimeMillis();

   public static void renderPlayerItems(ModelBiped modelBiped, AbstractClientPlayer abstractClientPlayer, float floatValue, float floatValue2) {
      PlayerConfiguration playerConfiguration = getPlayerConfiguration(abstractClientPlayer);
      if (playerConfiguration != null) {
         playerConfiguration.renderPlayerItems(modelBiped, abstractClientPlayer, floatValue, floatValue2);
      }
   }

   public static synchronized PlayerConfiguration getPlayerConfiguration(AbstractClientPlayer abstractClientPlayer) {
      if (reloadPlayerItems && System.currentTimeMillis() > timeReloadPlayerItemsMs + 5000L) {
         EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            setPlayerConfiguration(entityPlayerSP.La(), null);
            timeReloadPlayerItemsMs = System.currentTimeMillis();
         }
      }

      String text = abstractClientPlayer.La();
      if (text == null) {
         return null;
      }

      PlayerConfiguration playerConfiguration = (PlayerConfiguration)getMapConfigurations().get(text);
      if (playerConfiguration == null) {
         playerConfiguration = new PlayerConfiguration();
         getMapConfigurations().put(text, playerConfiguration);
         PlayerConfigurationReceiver playerConfigurationReceiver = new PlayerConfigurationReceiver(text);
         String text2 = HttpUtils.getPlayerItemsUrl() + "/users/" + text + ".cfg";
         FileDownloadThread fileDownloadThread = new FileDownloadThread(text2, playerConfigurationReceiver);
         fileDownloadThread.start();
      }

      return playerConfiguration;
   }

   public static synchronized void setPlayerConfiguration(String text, PlayerConfiguration playerConfiguration) {
      getMapConfigurations().put(text, playerConfiguration);
   }

   private static Map getMapConfigurations() {
      if (mapConfigurations == null) {
         mapConfigurations = new HashMap();
      }

      return mapConfigurations;
   }
}
