import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;

final class SettingsMigrator {
   private static final Map<String, Map<String, String>> PA = Map.of(
      "clickgui",
      Map.of("color", "theme.accent"),
      "effects",
      Map.of(
         "blur",
         "effects.blur",
         "blur-iterations",
         "effects.blur-iterations",
         "blur-offset",
         "effects.blur-offset",
         "fog-blur",
         "effects.fog-blur",
         "fog-blur-distance",
         "effects.fog-blur-distance",
         "shadow",
         "effects.shadow",
         "shadow-alpha",
         "effects.shadow-alpha"
      )
   );

   static void migrate(GlobalSettings globalSettings, JsonArray jsonArray, boolean flag) {
      for (JsonElement jsonElement : jsonArray) {
         if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (isString(jsonObject.get("name"))) {
               String text = jsonObject.get("name").getAsString().toLowerCase();
               Map map = PA.get(text);
               if (map != null && jsonObject.has("settings") && jsonObject.get("settings").isJsonArray()) {
                  for (JsonElement jsonElement2 : jsonObject.getAsJsonArray("settings")) {
                     if (jsonElement2.isJsonObject()) {
                        JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
                        if (isString(jsonObject2.get("name"))) {
                           String text2 = (String)map.get(jsonObject2.get("name").getAsString().toLowerCase());
                           if (text2 != null) {
                              migrateSetting(globalSettings, text2, jsonObject2, flag);
                           }
                        }
                     }
                  }

                  if (text.equals("effects") && isBoolean(jsonObject.get("state")) && !jsonObject.get("state").getAsBoolean()) {
                     globalSettings.getEffects().getBlur().setValue(false);
                     globalSettings.getEffects().getShadow().setValue(false);
                  }
               }
            }
         }
      }
   }

   private static boolean isString(JsonElement jsonElement) {
      return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString();
   }

   private static boolean isBoolean(JsonElement jsonElement) {
      return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean();
   }

   private static void migrateSetting(GlobalSettings globalSettings, String text, JsonObject jsonObject, boolean flag) {
      String[] textArray = text.split("\\.", 2);
      if (flag || !textArray[0].equals(globalSettings.getGeneral().getId())) {
         for (SettingsSection settingsSection : globalSettings.sections()) {
            if (settingsSection.getId().equals(textArray[0])) {
               Setting setting = settingsSection.getSetting(textArray[1]);
               if (setting != null) {
                  try {
                     setting.fromJson(jsonObject);
                  } catch (Exception exception) {
                  }
               }
            }
         }
      }
   }
}
