import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.ImGuiStyle;
import imgui.gl3.ImGuiImplGl3;
import imgui.glfw.ImGuiImplGlfw;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.g;

public class ImGuiClickGuiScreen extends GuiScreen {
   private static boolean initialized;
   private final ImGuiImplGlfw implGlfw = new ImGuiImplGlfw();
   private final ImGuiImplGl3 implGl3 = new ImGuiImplGl3();
   private ModuleCategory currentCategory = ModuleCategory.COMBAT;
   private final Map<ModuleCategory, List<SettingImGuiComponent>> components = new HashMap<>();

   public void init() {
      if (!initialized) {
         this.initImGui();
         initialized = true;
      }

      ImGuiStyle imGuiStyle = ImGui.getStyle();
      imGuiStyle.setWindowMinSize(550.0F, 600.0F);
      imGuiStyle.setFrameRounding(2.0F);
      imGuiStyle.setWindowRounding(8.0F);
      imGuiStyle.setWindowBorderSize(0.0F);
      imGuiStyle.setPopupBorderSize(0.0F);
      imGuiStyle.setAntiAliasedFill(true);
      imGuiStyle.setAntiAliasedLines(true);
      this.components.clear();

      for (ModuleCategory moduleCategory : ModuleCategory.values()) {
         MoonClient.getInstance().getModuleManager().getByCategory(moduleCategory).forEach(module -> {
            ModuleImGuiComponent moduleImGuiComponent = new ModuleImGuiComponent(module);
            moduleImGuiComponent.init();
            this.components.computeIfAbsent(moduleCategory, moduleCategory2 -> new ArrayList<>()).add(moduleImGuiComponent);
         });
      }
   }

   private byte[] readResource(String text) {
      try {
         return Files.readAllBytes(Paths.get(this.getClass().getResource(text).toURI()));
      } catch (IOException | URISyntaxException exception) {
         throw new RuntimeException(exception);
      }
   }

   public void drawScreen(int value, int value2, float floatValue) {
      GlStateManager.enableTexture2D();
      GlStateManager.RH();
      GlStateManager.Rz();
      this.implGlfw.newFrame();
      ImGui.newFrame();
      ImGui.begin("Moon");
      ImGui.beginTabBar("categories");

      for (ModuleCategory moduleCategory : ModuleCategory.values()) {
         ImGui.pushID(moduleCategory.name());
         if (ImGui.beginTabItem(moduleCategory.fancyName(), 32)) {
            if (ImGui.isItemActive()) {
               this.currentCategory = moduleCategory;
            }

            ImGui.endTabItem();
         }

         ImGui.popID();
      }

      ImGui.endTabBar();
      List list = this.components.get(this.currentCategory);
      if (list != null) {
         for (SettingImGuiComponent settingImGuiComponent : (Iterable<SettingImGuiComponent>)list) {
            settingImGuiComponent.render();
         }
      }

      ImGui.end();
      ImGui.render();
      this.implGl3.renderDrawData(ImGui.getDrawData());
      GlStateManager.LH();
   }

   private void initImGui() {
      ImGui.createContext();
      ImGuiIO imGuiIO = ImGui.getIO();
      imGuiIO.getFonts().addFontFromMemoryTTF(this.readResource("/Tahoma.ttf"), 15.0F);
      imGuiIO.getFonts().build();
      this.implGlfw.init(g.aSy(), true);
      this.implGl3.init(RenderBackendFactory.getBackend().getVersionDirective());
   }
}
