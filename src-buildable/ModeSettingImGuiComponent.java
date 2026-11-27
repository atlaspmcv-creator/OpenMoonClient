import imgui.ImGui;
import imgui.type.ImInt;
import java.util.ArrayList;
import lombok.Generated;

public class ModeSettingImGuiComponent implements SettingImGuiComponent {
   private final ModeSetting setting;
   private final ImInt selectedIndex = new ImInt();
   private String[] displayNames;
   private long widgetId;

   @Override
   public void init() {
      ArrayList list = new ArrayList();

      for (Enum enumValue : this.setting.getEnumConstants()) {
         if (enumValue instanceof DisplayNameProvider displayNameProvider) {
            list.add(displayNameProvider.displayName());
         }
      }

      this.displayNames = (String[])list.toArray(new String[0]);
      this.widgetId = Math.round(Math.random() * 1.0E9);
   }

   @Override
   public void render() {
      if (this.setting.isVisible()) {
         int value = ((Enum)this.setting.getValue()).ordinal();
         this.selectedIndex.set(value);
         ImGui.pushID(this.widgetId);
         ImGui.combo(this.setting.displayName(), this.selectedIndex, this.displayNames);
         if (ImGui.isItemEdited()) {
            this.setting.setValue(this.setting.getEnumConstants()[this.selectedIndex.get()]);
         }

         ImGui.popID();
      }
   }

   @Generated
   public ModeSettingImGuiComponent(ModeSetting modeSetting) {
      this.setting = modeSetting;
   }
}
