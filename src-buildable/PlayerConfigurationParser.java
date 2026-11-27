import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class PlayerConfigurationParser {
   private String bbx = null;
   public static final String bby = "items";
   public static final String bbz = "type";
   public static final String ITEM_ACTIVE = "active";

   public PlayerConfigurationParser(String text) {
      this.bbx = text;
   }

   public PlayerConfiguration parsePlayerConfiguration(JsonElement jsonElement) {
      if (jsonElement == null) {
         throw new JsonParseException("JSON object is null, player: " + this.bbx);
      }

      JsonObject jsonObject = (JsonObject)jsonElement;
      PlayerConfiguration playerConfiguration = new PlayerConfiguration();
      JsonArray jsonArray = (JsonArray)jsonObject.get("items");
      if (jsonArray != null) {
         for (int value = 0; value < jsonArray.size(); value++) {
            JsonObject jsonObject2 = (JsonObject)jsonArray.get(value);
            boolean flag = Json.getBoolean(jsonObject2, "active", true);
            if (flag) {
               String text = Json.getString(jsonObject2, "type");
               if (text == null) {
                  OptiFineConfig.warn("Item type is null, player: " + this.bbx);
               } else {
                  String text2 = Json.getString(jsonObject2, "model");
                  if (text2 == null) {
                     text2 = "items/" + text + "/model.cfg";
                  }

                  PlayerItemModel playerItemModel = this.loadItemModel(text2);
                  if (playerItemModel != null) {
                     if (!playerItemModel.isUsePlayerTexture()) {
                        String text3 = Json.getString(jsonObject2, "texture");
                        if (text3 == null) {
                           text3 = "items/" + text + "/users/" + this.bbx + ".png";
                        }

                        BufferedImage bufferedImage = this.downloadTextureImage(text3);
                        if (bufferedImage == null) {
                           continue;
                        }

                        playerItemModel.setTextureImage(bufferedImage);
                        ResourceLocation location = new ResourceLocation("optifine.net", text3);
                        playerItemModel.setTextureLocation(location);
                     }

                     playerConfiguration.addPlayerItemModel(playerItemModel);
                  }
               }
            }
         }
      }

      return playerConfiguration;
   }

   private BufferedImage downloadTextureImage(String text) {
      String text2 = HttpUtils.getPlayerItemsUrl() + "/" + text;

      try {
         byte[] byteValueArray = HttpPipeline.get(text2, Minecraft.getMinecraft().getProxy());
         return ImageIO.read(new ByteArrayInputStream(byteValueArray));
      } catch (IOException iOException) {
         OptiFineConfig.warn("Error loading item texture " + text + ": " + iOException.getClass().getName() + ": " + iOException.getMessage());
         return null;
      }
   }

   private PlayerItemModel loadItemModel(String text) {
      String text2 = HttpUtils.getPlayerItemsUrl() + "/" + text;

      try {
         byte[] byteValueArray = HttpPipeline.get(text2, Minecraft.getMinecraft().getProxy());
         String text3 = new String(byteValueArray, StandardCharsets.US_ASCII);
         JsonObject jsonObject = (JsonObject)JsonParser.parseString(text3);
         return PlayerItemParser.parseItemModel(jsonObject);
      } catch (Exception exception) {
         OptiFineConfig.warn("Error loading item model " + text + ": " + exception.getClass().getName() + ": " + exception.getMessage());
         return null;
      }
   }
}
