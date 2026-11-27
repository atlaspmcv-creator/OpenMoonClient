import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;

public class PlayerConfigurationReceiver implements IFileDownloadListener {
   private String bbx = null;

   public PlayerConfigurationReceiver(String text) {
      this.bbx = text;
   }

   @Override
   public void fileDownloadFinished(String text, byte[] byteValueArray, Throwable throwable) {
      if (byteValueArray != null) {
         try {
            String text2 = new String(byteValueArray, StandardCharsets.US_ASCII);
            JsonElement jsonElement = JsonParser.parseString(text2);
            PlayerConfigurationParser playerConfigurationParser = new PlayerConfigurationParser(this.bbx);
            PlayerConfiguration playerConfiguration = playerConfigurationParser.parsePlayerConfiguration(jsonElement);
            if (playerConfiguration != null) {
               playerConfiguration.setInitialized(true);
               PlayerConfigurations.setPlayerConfiguration(this.bbx, playerConfiguration);
            }
         } catch (Exception exception) {
            OptiFineConfig.dbg("Error parsing configuration: " + text + ", " + exception.getClass().getName() + ": " + exception.getMessage());
         }
      }
   }
}
