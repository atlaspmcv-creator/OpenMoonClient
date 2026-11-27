import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;

public class CustomEntityModelParser {
   public static final String ENTITY = "entity";
   public static final String TEXTURE = "texture";
   public static final String SHADOW_SIZE = "shadowSize";
   public static final String ITEM_TYPE = "type";
   public static final String ITEM_TEXTURE_SIZE = "textureSize";
   public static final String ITEM_USE_PLAYER_TEXTURE = "usePlayerTexture";
   public static final String ITEM_MODELS = "models";
   public static final String ITEM_ANIMATIONS = "animations";
   public static final String MODEL_ID = "id";
   public static final String MODEL_BASE_ID = "baseId";
   public static final String MODEL_MODEL = "model";
   public static final String MODEL_TYPE = "type";
   public static final String MODEL_PART = "part";
   public static final String MODEL_ATTACH = "attach";
   public static final String MODEL_INVERT_AXIS = "invertAxis";
   public static final String MODEL_MIRROR_TEXTURE = "mirrorTexture";
   public static final String MODEL_TRANSLATE = "translate";
   public static final String MODEL_ROTATE = "rotate";
   public static final String MODEL_SCALE = "scale";
   public static final String MODEL_BOXES = "boxes";
   public static final String MODEL_SPRITES = "sprites";
   public static final String MODEL_SUBMODEL = "submodel";
   public static final String MODEL_SUBMODELS = "submodels";
   public static final String BOX_TEXTURE_OFFSET = "textureOffset";
   public static final String BOX_COORDINATES = "coordinates";
   public static final String BOX_SIZE_ADD = "sizeAdd";
   public static final String ENTITY_MODEL = "EntityModel";
   public static final String ENTITY_MODEL_PART = "EntityModelPart";

   public static CustomEntityRenderer parseEntityRender(JsonObject jsonObject, String text) {
      ConnectedParser connectedParser = new ConnectedParser("CustomEntityModels");
      String text2 = connectedParser.parseName(text);
      String text3 = connectedParser.parseBasePath(text);
      String text4 = Json.getString(jsonObject, "texture");
      int[] valueArray = Json.parseIntArray(jsonObject.get("textureSize"), 2);
      float floatValue = Json.getFloat(jsonObject, "shadowSize", -1.0F);
      JsonArray jsonArray = (JsonArray)jsonObject.get("models");
      requireNonNull(jsonArray, "Missing models");
      HashMap map = new HashMap();
      ArrayList list = new ArrayList();

      for (int value = 0; value < jsonArray.size(); value++) {
         JsonObject jsonObject2 = (JsonObject)jsonArray.get(value);
         processBaseId(jsonObject2, map);
         processExternalModel(jsonObject2, map, text3);
         processId(jsonObject2, map);
         CustomModelRenderer customModelRenderer = parseCustomModelRenderer(jsonObject2, valueArray, text3);
         if (customModelRenderer != null) {
            list.add(customModelRenderer);
         }
      }

      CustomModelRenderer[] customModelRendererArray = (CustomModelRenderer[])list.toArray(new CustomModelRenderer[0]);
      ResourceLocation location = null;
      if (text4 != null) {
         location = getResourceLocation(text3, text4, ".png");
      }

      return new CustomEntityRenderer(text2, text3, location, customModelRendererArray, floatValue);
   }

   private static void processBaseId(JsonObject jsonObject, Map map) {
      String text = Json.getString(jsonObject, "baseId");
      if (text != null) {
         JsonObject jsonObject2 = (JsonObject)map.get(text);
         if (jsonObject2 == null) {
            OptiFineConfig.warn("BaseID not found: " + text);
         } else {
            copyProperties(jsonObject2, jsonObject);
         }
      }
   }

   private static void processExternalModel(JsonObject jsonObject, Map map, String text) {
      String text2 = Json.getString(jsonObject, "model");
      if (text2 != null) {
         ResourceLocation location = getResourceLocation(text, text2, ".jpm");

         try {
            JsonObject jsonObject2 = loadJson(location);
            if (jsonObject2 == null) {
               OptiFineConfig.warn("Model not found: " + location);
               return;
            }

            copyProperties(jsonObject2, jsonObject);
         } catch (IOException | JsonParseException exception) {
            OptiFineConfig.error(exception.getClass().getName() + ": " + exception.getMessage());
         } catch (Exception exception2) {
            exception2.printStackTrace();
         }
      }
   }

   private static void copyProperties(JsonObject jsonObject, JsonObject jsonObject2) {
      for (Entry entry : jsonObject.entrySet()) {
         if (!((String)entry.getKey()).equals("id") && !jsonObject2.has((String)entry.getKey())) {
            jsonObject2.add((String)entry.getKey(), (JsonElement)entry.getValue());
         }
      }
   }

   public static ResourceLocation getResourceLocation(String text, String text2, String text3) {
      if (!text2.endsWith(text3)) {
         text2 = text2 + text3;
      }

      if (!text2.contains("/")) {
         text2 = text + "/" + text2;
      } else if (text2.startsWith("./")) {
         text2 = text + "/" + text2.substring(2);
      } else if (text2.startsWith("~/")) {
         text2 = "optifine/" + text2.substring(2);
      }

      return new ResourceLocation(text2);
   }

   private static void processId(JsonObject jsonObject, Map map) {
      String text = Json.getString(jsonObject, "id");
      if (text != null) {
         if (text.length() < 1) {
            OptiFineConfig.warn("Empty model ID: " + text);
         } else if (map.containsKey(text)) {
            OptiFineConfig.warn("Duplicate model ID: " + text);
         } else {
            map.put(text, jsonObject);
         }
      }
   }

   public static CustomModelRenderer parseCustomModelRenderer(JsonObject jsonObject, int[] valueArray, String text) {
      String text2 = Json.getString(jsonObject, "part");
      requireNonNull(text2, "Model part not specified, missing \"replace\" or \"attachTo\".");
      boolean flag = Json.getBoolean(jsonObject, "attach", false);
      ModelPlayerItem modelPlayerItem = new ModelPlayerItem();
      if (valueArray != null) {
         modelPlayerItem.textureWidth = valueArray[0];
         modelPlayerItem.textureHeight = valueArray[1];
      }

      ModelUpdater modelUpdater = null;
      JsonArray jsonArray = (JsonArray)jsonObject.get("animations");
      if (jsonArray != null) {
         ArrayList list = new ArrayList();

         for (int value = 0; value < jsonArray.size(); value++) {
            JsonObject jsonObject2 = (JsonObject)jsonArray.get(value);

            for (Entry entry : jsonObject2.entrySet()) {
               String text3 = (String)entry.getKey();
               String text4 = ((JsonElement)entry.getValue()).getAsString();
               ModelVariableUpdater modelVariableUpdater = new ModelVariableUpdater(text3, text4);
               list.add(modelVariableUpdater);
            }
         }

         if (list.size() > 0) {
            ModelVariableUpdater[] modelVariableUpdaterArray = (ModelVariableUpdater[])list.toArray(new ModelVariableUpdater[0]);
            modelUpdater = new ModelUpdater(modelVariableUpdaterArray);
         }
      }

      ModelRenderer modelRenderer = PlayerItemParser.parseModelRenderer(jsonObject, modelPlayerItem, valueArray, text);
      return new CustomModelRenderer(text2, flag, modelRenderer, modelUpdater);
   }

   private static void requireNonNull(Object object, String text) {
      if (object == null) {
         throw new JsonParseException(text);
      }
   }

   public static JsonObject loadJson(ResourceLocation location) throws IOException, JsonParseException {
      InputStream inputStream = OptiFineConfig.getResourceStream(location);
      if (inputStream == null) {
         return null;
      }

      String text = OptiFineConfig.readTextFromStream(inputStream, "ASCII");
      inputStream.close();
      return (JsonObject)JsonParser.parseString(text);
   }
}
