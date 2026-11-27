import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

public class Json {
   public static float getFloat(JsonObject jsonObject, String text, float floatValue) {
      JsonElement jsonElement = jsonObject.get(text);
      return jsonElement == null ? floatValue : jsonElement.getAsFloat();
   }

   public static boolean getBoolean(JsonObject jsonObject, String text, boolean flag) {
      JsonElement jsonElement = jsonObject.get(text);
      return jsonElement == null ? flag : jsonElement.getAsBoolean();
   }

   public static String getString(JsonObject jsonObject, String text) {
      return getString(jsonObject, text, null);
   }

   public static String getString(JsonObject jsonObject, String text, String text2) {
      JsonElement jsonElement = jsonObject.get(text);
      return jsonElement == null ? text2 : jsonElement.getAsString();
   }

   public static float[] parseFloatArray(JsonElement jsonElement, int value) {
      return parseFloatArray(jsonElement, value, (float[])null);
   }

   public static float[] parseFloatArray(JsonElement jsonElement, int value, float[] floatValueArray) {
      if (jsonElement == null) {
         return floatValueArray;
      }

      JsonArray jsonArray = jsonElement.getAsJsonArray();
      if (jsonArray.size() != value) {
         throw new JsonParseException("Wrong array length: " + jsonArray.size() + ", should be: " + value + ", array: " + jsonArray);
      }

      float[] floatValueArray2 = new float[jsonArray.size()];

      for (int value2 = 0; value2 < floatValueArray2.length; value2++) {
         floatValueArray2[value2] = jsonArray.get(value2).getAsFloat();
      }

      return floatValueArray2;
   }

   public static int[] parseIntArray(JsonElement jsonElement, int value) {
      return parseIntArray(jsonElement, value, (int[])null);
   }

   public static int[] parseIntArray(JsonElement jsonElement, int value, int[] valueArray) {
      if (jsonElement == null) {
         return valueArray;
      }

      JsonArray jsonArray = jsonElement.getAsJsonArray();
      if (jsonArray.size() != value) {
         throw new JsonParseException("Wrong array length: " + jsonArray.size() + ", should be: " + value + ", array: " + jsonArray);
      }

      int[] valueArray2 = new int[jsonArray.size()];

      for (int value2 = 0; value2 < valueArray2.length; value2++) {
         valueArray2[value2] = jsonArray.get(value2).getAsInt();
      }

      return valueArray2;
   }
}
