import imgui.ImGui;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class ModuleImGuiComponent implements SettingImGuiComponent {
   private final Module module;
   private final List<SettingImGuiComponent> components = new ArrayList<>();

   @Override
   public void init() {
      for (Setting setting : this.module.getSettings()) {
         if (!setting.isGrouped()) {
            if (setting instanceof SettingGroup settingGroup) {
               this.components.add(new SettingGroupImGuiComponent(settingGroup));
            } else if (setting instanceof BooleanSetting booleanSetting) {
               this.components.add(new BooleanSettingImGuiComponent(booleanSetting));
            } else if (setting instanceof IntegerSetting integerSetting) {
               this.components.add(new IntegerSettingImGuiComponent(integerSetting));
            } else if (setting instanceof FloatSetting floatSetting) {
               this.components.add(new FloatSettingImGuiComponent(floatSetting));
            } else if (setting instanceof ColorSetting colorSetting) {
               this.components.add(new ColorSettingImGuiComponent(colorSetting));
            } else if (setting instanceof EnumSetting enumSetting) {
               this.components.add(new EnumSettingComponent(enumSetting));
            } else if (setting instanceof ModeSetting modeSetting) {
               this.components.add(new ModeSettingImGuiComponent(modeSetting));
            } else if (setting instanceof MultiSelectSetting multiSelectSetting) {
               this.components.add(new MultiSelectSettingImGuiComponent(multiSelectSetting));
            } else if (setting instanceof StringSetting stringSetting) {
               this.components.add(new StringSettingImGuiComponent(stringSetting));
            }
         }
      }

      for (SettingImGuiComponent settingImGuiComponent : this.components) {
         settingImGuiComponent.init();
      }
   }

   @Override
   public void render() {
      if (ImGui.collapsingHeader(this.module.name())) {
         ImGui.checkbox("Enabled", this.module.isEnabled());
         if (ImGui.isItemClicked()) {
            this.module.toggle();
         }

         for (SettingImGuiComponent settingImGuiComponent : this.components) {
            settingImGuiComponent.render();
         }
      }
   }

   @Generated
   public ModuleImGuiComponent(Module module2) {
      this.module = module2;
   }
}
