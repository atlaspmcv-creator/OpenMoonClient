import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class PlayerItemParser {
   public static final String jsonParser = "type";
   public static final String ITEM_TYPE = "textureSize";
   public static final String ITEM_TEXTURE_SIZE = "usePlayerTexture";
   public static final String ITEM_USE_PLAYER_TEXTURE = "models";
   public static final String ITEM_MODELS = "id";
   public static final String MODEL_ID = "baseId";
   public static final String MODEL_BASE_ID = "type";
   public static final String MODEL_TYPE = "texture";
   public static final String MODEL_TEXTURE = "textureSize";
   public static final String bca = "attachTo";
   public static final String bcb = "invertAxis";
   public static final String bcc = "mirrorTexture";
   public static final String bcd = "translate";
   public static final String bce = "rotate";
   public static final String bcf = "scale";
   public static final String bcg = "boxes";
   public static final String bch = "sprites";
   public static final String bci = "submodel";
   public static final String bcj = "submodels";
   public static final String bck = "textureOffset";
   public static final String bcl = "coordinates";
   public static final String bcm = "sizeAdd";
   public static final String bcn = "uvDown";
   public static final String bco = "uvUp";
   public static final String bcp = "uvNorth";
   public static final String bcq = "uvSouth";
   public static final String bcr = "uvWest";
   public static final String bcs = "uvEast";
   public static final String bct = "uvFront";
   public static final String bcu = "uvBack";
   public static final String bcv = "uvLeft";
   public static final String bcw = "uvRight";
   public static final String bcx = "PlayerItem";
   public static final String bcy = "ModelBox";

   public static PlayerItemModel parseItemModel(JsonObject jsonObject) {
      String text = Json.getString(jsonObject, "type");
      if (!OptiFineConfig.equals(text, "PlayerItem")) {
         throw new JsonParseException("Unknown model type: " + text);
      }

      int[] valueArray = Json.parseIntArray(jsonObject.get("textureSize"), 2);
      checkNull(valueArray, "Missing texture size");
      Dimension dimension = new Dimension(valueArray[0], valueArray[1]);
      boolean flag = Json.getBoolean(jsonObject, "usePlayerTexture", false);
      JsonArray jsonArray = (JsonArray)jsonObject.get("models");
      checkNull(jsonArray, "Missing elements");
      HashMap map = new HashMap();
      ArrayList list = new ArrayList();
      new ArrayList();

      for (int value = 0; value < jsonArray.size(); value++) {
         JsonObject jsonObject2 = (JsonObject)jsonArray.get(value);
         String text2 = Json.getString(jsonObject2, "baseId");
         if (text2 != null) {
            JsonObject jsonObject3 = (JsonObject)map.get(text2);
            if (jsonObject3 == null) {
               OptiFineConfig.warn("BaseID not found: " + text2);
               continue;
            }

            for (Entry entry : jsonObject3.entrySet()) {
               if (!jsonObject2.has((String)entry.getKey())) {
                  jsonObject2.add((String)entry.getKey(), (JsonElement)entry.getValue());
               }
            }
         }

         String text3 = Json.getString(jsonObject2, "id");
         if (text3 != null) {
            if (!map.containsKey(text3)) {
               map.put(text3, jsonObject2);
            } else {
               OptiFineConfig.warn("Duplicate model ID: " + text3);
            }
         }

         PlayerItemRenderer playerItemRenderer = parseItemRenderer(jsonObject2, dimension);
         if (playerItemRenderer != null) {
            list.add(playerItemRenderer);
         }
      }

      PlayerItemRenderer[] playerItemRendererArray = (PlayerItemRenderer[])list.toArray(new PlayerItemRenderer[0]);
      return new PlayerItemModel(dimension, flag, playerItemRendererArray);
   }

   private static void checkNull(Object object, String text) {
      if (object == null) {
         throw new JsonParseException(text);
      }
   }

   private static ResourceLocation makeResourceLocation(String text) {
      int value = text.indexOf(58);
      if (value < 0) {
         return new ResourceLocation(text);
      }

      String text2 = text.substring(0, value);
      String text3 = text.substring(value + 1);
      return new ResourceLocation(text2, text3);
   }

   private static int parseAttachModel(String text) {
      if (text == null) {
         return 0;
      }

      if (text.equals("body")) {
         return 0;
      }

      if (text.equals("head")) {
         return 1;
      }

      if (text.equals("leftArm")) {
         return 2;
      }

      if (text.equals("rightArm")) {
         return 3;
      }

      if (text.equals("leftLeg")) {
         return 4;
      }

      if (text.equals("rightLeg")) {
         return 5;
      }

      if (text.equals("cape")) {
         return 6;
      }

      OptiFineConfig.warn("Unknown attachModel: " + text);
      return 0;
   }

   public static PlayerItemRenderer parseItemRenderer(JsonObject jsonObject, Dimension dimension) {
      String text = Json.getString(jsonObject, "type");
      if (!OptiFineConfig.equals(text, "ModelBox")) {
         OptiFineConfig.warn("Unknown model type: " + text);
         return null;
      } else {
         String text2 = Json.getString(jsonObject, "attachTo");
         int value = parseAttachModel(text2);
         CustomEntityModel customEntityModel = new CustomEntityModel();
         customEntityModel.textureWidth = dimension.width;
         customEntityModel.textureHeight = dimension.height;
         ModelRenderer modelRenderer = parseModelRenderer(jsonObject, customEntityModel, null, null);
         return new PlayerItemRenderer(value, modelRenderer);
      }
   }

   public static ModelRenderer parseModelRenderer(JsonObject jsonObject, ModelBase modelBase, int[] valueArray, String text) {
      ModelRenderer modelRenderer = new ModelRenderer(modelBase);
      String text2 = Json.getString(jsonObject, "id");
      modelRenderer.cZ(text2);
      float floatValue = Json.getFloat(jsonObject, "scale", 1.0F);
      modelRenderer.scaleX = floatValue;
      modelRenderer.scaleY = floatValue;
      modelRenderer.scaleZ = floatValue;
      String text3 = Json.getString(jsonObject, "texture");
      if (text3 != null) {
         modelRenderer.h(CustomEntityModelParser.getResourceLocation(text, text3, ".png"));
      }

      int[] valueArray2 = Json.parseIntArray(jsonObject.get("textureSize"), 2);
      if (valueArray2 == null) {
         valueArray2 = valueArray;
      }

      if (valueArray2 != null) {
         modelRenderer.setTextureSize(valueArray2[0], valueArray2[1]);
      }

      String text4 = Json.getString(jsonObject, "invertAxis", "").toLowerCase();
      boolean flag = text4.contains("ClientboundLocationPacket");
      boolean flag2 = text4.contains("ClientboundPitEventsPacket");
      boolean flag3 = text4.contains("ServerboundPartyInfoPacket");
      float[] floatValueArray = Json.parseFloatArray(jsonObject.get("translate"), 3, new float[3]);
      if (flag) {
         floatValueArray[0] = -floatValueArray[0];
      }

      if (flag2) {
         floatValueArray[1] = -floatValueArray[1];
      }

      if (flag3) {
         floatValueArray[2] = -floatValueArray[2];
      }

      float[] floatValueArray2 = Json.parseFloatArray(jsonObject.get("rotate"), 3, new float[3]);

      for (int value = 0; value < floatValueArray2.length; value++) {
         floatValueArray2[value] = floatValueArray2[value] / 180.0F * MathHelper.aJq;
      }

      if (flag) {
         floatValueArray2[0] = -floatValueArray2[0];
      }

      if (flag2) {
         floatValueArray2[1] = -floatValueArray2[1];
      }

      if (flag3) {
         floatValueArray2[2] = -floatValueArray2[2];
      }

      modelRenderer.setRotationPoint(floatValueArray[0], floatValueArray[1], floatValueArray[2]);
      modelRenderer.rotateAngleX = floatValueArray2[0];
      modelRenderer.rotateAngleY = floatValueArray2[1];
      modelRenderer.rotateAngleZ = floatValueArray2[2];
      String text5 = Json.getString(jsonObject, "mirrorTexture", "").toLowerCase();
      boolean flag4 = text5.contains("ClientboundGameFinishPacket");
      boolean flag5 = text5.contains("ClientboundGameRejoinPacket");
      if (flag4) {
         modelRenderer.mirror = true;
      }

      if (flag5) {
         modelRenderer.mirrorV = true;
      }

      JsonArray jsonArray = jsonObject.getAsJsonArray("boxes");
      if (jsonArray != null) {
         for (int value2 = 0; value2 < jsonArray.size(); value2++) {
            JsonObject jsonObject2 = jsonArray.get(value2).getAsJsonObject();
            int[] valueArray3 = Json.parseIntArray(jsonObject2.get("textureOffset"), 2);
            int[][] valueArray4 = parseFaceUvs(jsonObject2);
            if (valueArray3 == null && valueArray4 == null) {
               throw new JsonParseException("Texture offset not specified");
            }

            float[] floatValueArray3 = Json.parseFloatArray(jsonObject2.get("coordinates"), 6);
            if (floatValueArray3 == null) {
               throw new JsonParseException("Coordinates not specified");
            }

            if (flag) {
               floatValueArray3[0] = -floatValueArray3[0] - floatValueArray3[3];
            }

            if (flag2) {
               floatValueArray3[1] = -floatValueArray3[1] - floatValueArray3[4];
            }

            if (flag3) {
               floatValueArray3[2] = -floatValueArray3[2] - floatValueArray3[5];
            }

            float floatValue2 = Json.getFloat(jsonObject2, "sizeAdd", 0.0F);
            if (valueArray4 != null) {
               modelRenderer.a(valueArray4, floatValueArray3[0], floatValueArray3[1], floatValueArray3[2], floatValueArray3[3], floatValueArray3[4], floatValueArray3[5], floatValue2);
            } else {
               modelRenderer.setTextureOffset(valueArray3[0], valueArray3[1]);
               modelRenderer.addBox(floatValueArray3[0], floatValueArray3[1], floatValueArray3[2], (int)floatValueArray3[3], (int)floatValueArray3[4], (int)floatValueArray3[5], floatValue2);
            }
         }
      }

      JsonArray jsonArray2 = jsonObject.getAsJsonArray("sprites");
      if (jsonArray2 != null) {
         for (int value3 = 0; value3 < jsonArray2.size(); value3++) {
            JsonObject jsonObject3 = jsonArray2.get(value3).getAsJsonObject();
            int[] valueArray5 = Json.parseIntArray(jsonObject3.get("textureOffset"), 2);
            if (valueArray5 == null) {
               throw new JsonParseException("Texture offset not specified");
            }

            float[] floatValueArray4 = Json.parseFloatArray(jsonObject3.get("coordinates"), 6);
            if (floatValueArray4 == null) {
               throw new JsonParseException("Coordinates not specified");
            }

            if (flag) {
               floatValueArray4[0] = -floatValueArray4[0] - floatValueArray4[3];
            }

            if (flag2) {
               floatValueArray4[1] = -floatValueArray4[1] - floatValueArray4[4];
            }

            if (flag3) {
               floatValueArray4[2] = -floatValueArray4[2] - floatValueArray4[5];
            }

            float floatValue3 = Json.getFloat(jsonObject3, "sizeAdd", 0.0F);
            modelRenderer.setTextureOffset(valueArray5[0], valueArray5[1]);
            modelRenderer.b(floatValueArray4[0], floatValueArray4[1], floatValueArray4[2], (int)floatValueArray4[3], (int)floatValueArray4[4], (int)floatValueArray4[5], floatValue3);
         }
      }

      JsonObject jsonObject4 = (JsonObject)jsonObject.get("submodel");
      if (jsonObject4 != null) {
         ModelRenderer modelRenderer2 = parseModelRenderer(jsonObject4, modelBase, valueArray2, text);
         modelRenderer.addChild(modelRenderer2);
      }

      JsonArray jsonArray3 = (JsonArray)jsonObject.get("submodels");
      if (jsonArray3 != null) {
         for (int value4 = 0; value4 < jsonArray3.size(); value4++) {
            JsonObject jsonObject5 = (JsonObject)jsonArray3.get(value4);
            ModelRenderer modelRenderer3 = parseModelRenderer(jsonObject5, modelBase, valueArray2, text);
            if (modelRenderer3.V() != null) {
               ModelRenderer modelRenderer4 = modelRenderer.da(modelRenderer3.V());
               if (modelRenderer4 != null) {
                  OptiFineConfig.warn("Duplicate model ID: " + modelRenderer3.V());
               }
            }

            modelRenderer.addChild(modelRenderer3);
         }
      }

      return modelRenderer;
   }

   private static int[][] parseFaceUvs(JsonObject jsonObject) {
      int[][] valueArray = new int[][]{
         Json.parseIntArray(jsonObject.get("uvDown"), 4),
         Json.parseIntArray(jsonObject.get("uvUp"), 4),
         Json.parseIntArray(jsonObject.get("uvNorth"), 4),
         Json.parseIntArray(jsonObject.get("uvSouth"), 4),
         Json.parseIntArray(jsonObject.get("uvWest"), 4),
         Json.parseIntArray(jsonObject.get("uvEast"), 4)
      };
      if (valueArray[2] == null) {
         valueArray[2] = Json.parseIntArray(jsonObject.get("uvFront"), 4);
      }

      if (valueArray[3] == null) {
         valueArray[3] = Json.parseIntArray(jsonObject.get("uvBack"), 4);
      }

      if (valueArray[4] == null) {
         valueArray[4] = Json.parseIntArray(jsonObject.get("uvLeft"), 4);
      }

      if (valueArray[5] == null) {
         valueArray[5] = Json.parseIntArray(jsonObject.get("uvRight"), 4);
      }

      boolean flag = false;

      for (int[] valueArray2 : valueArray) {
         if (valueArray2 != null) {
            flag = true;
            break;
         }
      }

      return !flag ? null : valueArray;
   }
}
