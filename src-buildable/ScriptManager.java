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

   public void a(File file, boolean flag) {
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
                  script.aW(new String(byteValueArray));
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

            for (ScriptEntry scriptEntry : scriptStore.yj()) {
               Script script2 = this.ba(scriptEntry.name());
               if (script2 != null) {
                  MoonClient.getInstance().getLogger().info("Loading script named " + scriptEntry.name() + " as it was enabled in the previous instance");
                  this.KP.c(script2);
                  MoonClient.getInstance().getLogger().info("Loaded script named " + scriptEntry.name() + " as it was enabled in the previous instance");
               }
            }
         } catch (Exception exception2) {
            MoonClient.getInstance().getLogger().error(exception2);
         }
      }
   }

   public void yi() {
      ScriptStore scriptStore = new ScriptStore();
      ArrayList list = new ArrayList();

      for (Script script : this.KQ.values()) {
         if (script.pG()) {
            String text = script.name();
            list.add(new ScriptEntry(text, text + ".lua"));
         }
      }

      scriptStore.g(list);

      try {
         Files.writeString(this.KR.toPath(), KO.toJson(scriptStore), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
      } catch (IOException iOException) {
         iOException.printStackTrace();
      }
   }

   public List<Script> yj() {
      ArrayList list = new ArrayList<>(this.KQ.values());
      list.sort(Comparator.comparing(Script::name, String.CASE_INSENSITIVE_ORDER));
      return list;
   }

   public void cz() {
      this.a(MoonClient.getInstance().getDataFolder(), false);
      this.KQ.values().removeIf(script -> !script.pG() && !this.d(script).exists());
   }

   public File d(Script script) {
      return new File(this.directory, script.name() + ".lua");
   }

   public void e(Script script) {
      this.h(script);
      this.KP.c(script);
      this.yk();
   }

   public void f(Script script) {
      ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();

      for (Module module : script.xS()) {
         if (module.isEnabled()) {
            module.setEnabled(false);
         }

         Minecraft.getMinecraft().addScheduledTask(() -> {
            moduleManager.remove(module);
            MoonClient.getInstance().getBindableManager().b(module);
         });
      }

      script.xS().clear();
      script.aj(false);
      script.aX(null);
      this.yk();
   }

   public void g(Script script) {
      this.f(script);
      this.e(script);
   }

   public void yk() {
      Minecraft.getMinecraft().addScheduledTask(() -> {
         ModuleManager moduleManager = MoonClient.getInstance().getModuleManager();
         ClickGUI clickGUI = moduleManager.getByClass(ClickGUI.class);
         if (clickGUI.kL() != null) {
            clickGUI.kL().Ar().CG();
         }
      });
   }

   public void h(Script script) {
      File file = new File(this.directory, script.name() + ".lua");
      if (file.exists()) {
         try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] byteValueArray = fileInputStream.readAllBytes();
            script.aW(new String(byteValueArray));
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void aY(String text) {
      Script script = this.aZ(text);
      if (script != null) {
         this.KQ.remove(text);
      }
   }

   public Script aZ(String text) {
      this.a(MoonClient.getInstance().getDataFolder(), false);
      return this.KQ.get(text);
   }

   public Script ba(String text) {
      return this.KQ.get(text);
   }

   @Generated
   public ScriptEngine yl() {
      return this.KP;
   }

   @Generated
   public Map<String, Script> ym() {
      return this.KQ;
   }

   @Generated
   public File cD() {
      return this.directory;
   }

   @Generated
   public File yn() {
      return this.KR;
   }
}
