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

   static void a(GlobalSettings globalSettings, JsonArray jsonArray, boolean flag) {
      for (JsonElement jsonElement : jsonArray) {
         if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (b(jsonObject.get("name"))) {
               String text = jsonObject.get("name").getAsString().toLowerCase();
               Map map = PA.get(text);
               if (map != null && jsonObject.has("settings") && jsonObject.get("settings").isJsonArray()) {
                  for (JsonElement jsonElement2 : jsonObject.getAsJsonArray("settings")) {
                     if (jsonElement2.isJsonObject()) {
                        JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
                        if (b(jsonObject2.get("name"))) {
                           String text2 = (String)map.get(jsonObject2.get("name").getAsString().toLowerCase());
                           if (text2 != null) {
                              a(globalSettings, text2, jsonObject2, flag);
                           }
                        }
                     }
                  }

                  if (text.equals("effects") && c(jsonObject.get("state")) && !jsonObject.get("state").getAsBoolean()) {
                     globalSettings.zn().zu().setValue(false);
                     globalSettings.zn().zz().setValue(false);
                  }
               }
            }
         }
      }
   }

   private static boolean b(JsonElement jsonElement) {
      return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString();
   }

   private static boolean c(JsonElement jsonElement) {
      return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean();
   }

   private static void a(GlobalSettings globalSettings, String text, JsonObject jsonObject, boolean flag) {
      String[] textArray = text.split("\\.", 2);
      if (flag || !textArray[0].equals(globalSettings.zo().bG())) {
         for (SettingsSection settingsSection : globalSettings.sections()) {
            if (settingsSection.bG().equals(textArray[0])) {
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
