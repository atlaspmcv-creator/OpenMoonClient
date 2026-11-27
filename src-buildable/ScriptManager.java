import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.Generated;
import net.minecraft.client.Minecraft;

public class ScriptManager {
   private static final Gson KO = new GsonBuilder().setPrettyPrinting().create();
   private final ScriptEngine KP = new ScriptEngine();
   private final Map<String, Script> KQ = new HashMap<>();
   private File directory;
   private File KR;

   public void init(File file, boolean flag) {
      this.directory = new File(file, "scripts");
      this.KR = new File(file, "loaded.json");
      if (!this.directory.exists()) {
         this.directory.mkdirs();
      }

      for (File file2 : Objects.requireNonNull(this.directory.listFiles())) {
         String text = file2.getName();
         if (text.endsWith(".lua")) {
            String text2 = text.substring(0, text.length() - ".lua".length());

            try {
               if (!this.KQ.containsKey(text2)) {
                  FileInputStream fileInputStream = new FileInputStream(file2);
                  byte[] byteValueArray = fileInputStream.readAllBytes();
                  Script script = new Script(text2);
                  script.setSource(new String(byteValueArray));
                  this.KQ.put(text2, script);
               }
            } catch (Exception exception) {
               MoonClient.getInstance().getLogger().error(exception);
            }
         }
      }

      if (this.KR.exists() && flag) {
         try {
            ScriptStore scriptStore = (ScriptStore)KO.fromJson(new FileReader(this.KR), ScriptStore.class);

            for (ScriptEntry scriptEntry : scriptStore.getScripts()) {
               Script script2 = this.getScript(scriptEntry.name());
               if (script2 != null) {
                  MoonClient.getInstance().getLogger().info("Loading script named " + scriptEntry.name() + " as it was enabled in the previous instance");
                  this.KP.runScript(script2);
                  MoonClient.getInstance().getLogger().info("Loaded script named " + scriptEntry.name() + " as it was enabled in the previous instance");
               }
            }
         } catch (Exception exception2) {
            MoonClient.getInstance().getLogger().error(exception2);
         }
      }
   }

   public void saveEnabledScripts() {
      ScriptStore scriptStore = new ScriptStore();
      ArrayList list = new ArrayList();

      for (Script script : this.KQ.values()) {
         if (script.isEnabled()) {
            String text = script.name();
            list.add(new ScriptEntry(text, text + ".lua"));
         }
      }

      scriptStore.setScripts(list);

      try {
         Files.writeString(this.KR.toPath(), KO.toJson(scriptStore), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         iOException.printStackTrace();
      }
   }

   public List<Script> getScripts() {
      ArrayList list = new ArrayList<>(this.KQ.values());
      list.sort(Comparator.comparing(Script::name, String.CASE_INSENSITIVE_ORDER));
      return list;
   }

   public void reload() {
      this.init(MoonClient.getInstance().getDataFolder(), false);
      this.KQ.values().removeIf(script -> !script.isEnabled() && !this.getScriptFile(script).exists());
   }

   public File getScriptFile(Script script) {
      return new File(this.directory, script.name() + ".lua");
   }

   public void enableScript(Script script) {
      this.loadScriptSource(script);
      this.KP.runScript(script);
      this.refreshClickGui();
   }

   public void disableScript(Script script) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();

      for (Module module : script.getModules()) {
         if (module.isEnabled()) {
            module.setEnabled(false);
         }

         Minecraft.getMinecraft().addScheduledTask(() -> {
            moduleManager.remove(module);
            MoonClient.getInstance().getBindableManager().remove(module);
         });
      }

      script.getModules().clear();
      script.setEnabled(false);
      script.setError(null);
      this.refreshClickGui();
   }

   public void reloadScript(Script script) {
      this.disableScript(script);
      this.enableScript(script);
   }

   public void refreshClickGui() {
      Minecraft.getMinecraft().addScheduledTask(() -> {
         ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
         ClickGUI clickGUI = moduleManager.getByClass(ClickGUI.class);
         if (clickGUI.getClickGuiScreen() != null) {
            clickGUI.getClickGuiScreen().getScriptsPanel().CG();
         }
      });
   }

   public void loadScriptSource(Script script) {
      File file = new File(this.directory, script.name() + ".lua");
      if (file.exists()) {
         try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] byteValueArray = fileInputStream.readAllBytes();
            script.setSource(new String(byteValueArray));
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void removeScript(String text) {
      Script script = this.loadScript(text);
      if (script != null) {
         this.KQ.remove(text);
      }
   }

   public Script loadScript(String text) {
      this.init(MoonClient.getInstance().getDataFolder(), false);
      return this.KQ.get(text);
   }

   public Script getScript(String text) {
      return this.KQ.get(text);
   }

   @Generated
   public ScriptEngine getEngine() {
      return this.KP;
   }

   @Generated
   public Map<String, Script> getScriptMap() {
      return this.KQ;
   }

   @Generated
   public File getDirectory() {
      return this.directory;
   }

   @Generated
   public File getStateFile() {
      return this.KR;
   }
}
