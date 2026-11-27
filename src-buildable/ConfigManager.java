import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import lombok.Generated;

public class ConfigManager {
   private static final Pattern NAME_PATTERN = Pattern.compile("[A-Za-z0-9 _\\-]{1,32}");
   private final Map<String, Config> configMap = new HashMap<>();
   private File directory;

   public void scan(File file) {
      this.directory = new File(file, "configs");
      if (!this.directory.exists()) {
         this.directory.mkdirs();
      }

      HashMap map = new HashMap();

      for (File file2 : Objects.requireNonNull(this.directory.listFiles())) {
         String text = file2.getName();
         if (file2.isFile() && text.endsWith(".json")) {
            String text2 = text.substring(0, text.length() - ".json".length());
            Config config = this.configMap.getOrDefault(text2, new Config(text2));
            config.setLastModified(file2.lastModified());
            map.put(text2, config);
         }
      }

      this.configMap.keySet().retainAll(map.keySet());
      this.configMap.putAll(map);
   }

   public void reload() {
      this.scan(MoonClient.getInstance().getDataFolder());
   }

   public List<Config> getConfigs() {
      ArrayList list = new ArrayList<>(this.configMap.values());
      list.sort(Comparator.comparing(Config::name, String.CASE_INSENSITIVE_ORDER));
      return list;
   }

   public boolean save(String text) {
      Config config = this.get(text);
      if (config == null) {
         config = new Config(text);
         this.configMap.put(text, config);
      }

      boolean flag = config.save(this.directory);
      if (flag) {
         getGlobalSettings().setActiveConfig(config.name());
      }

      return flag;
   }

   public boolean load(String text) {
      Config config = this.get(text);
      if (config != null && config.load(this.directory)) {
         getGlobalSettings().setActiveConfig(config.name());
         return true;
      } else {
         return false;
      }
   }

   public boolean delete(String text) {
      Config config = this.get(text);
      if (config != null && config.delete(this.directory)) {
         this.configMap.remove(text);
         if (text.equals(getGlobalSettings().getActiveConfig())) {
            getGlobalSettings().setActiveConfig(null);
         }

         return true;
      } else {
         return false;
      }
   }

   public Config get(String text) {
      this.scan(MoonClient.getInstance().getDataFolder());
      return this.configMap.get(text);
   }

   public String getActiveConfig() {
      String text = getGlobalSettings().getActiveConfig();
      return text != null && this.configMap.containsKey(text) ? text : null;
   }

   public String findIgnoreCase(String text) {
      for (String text2 : this.configMap.keySet()) {
         if (text2.equalsIgnoreCase(text)) {
            return text2;
         }
      }

      return null;
   }

   public static boolean isValidName(String text) {
      return text != null && !text.isBlank() && NAME_PATTERN.matcher(text).matches();
   }

   private static GlobalSettings getGlobalSettings() {
      return MoonClient.getInstance().getGlobalSettings();
   }

   @Generated
   public Map<String, Config> getConfigMap() {
      return this.configMap;
   }

   @Generated
   public File getDirectory() {
      return this.directory;
   }
}
