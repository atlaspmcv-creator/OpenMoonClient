import imgui.ImGui;
import imgui.type.ImInt;
import java.util.ArrayList;
import lombok.Generated;

public class MultiSelectSettingImGuiComponent implements SettingImGuiComponent {
   private final MultiSelectSetting setting;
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
         ImGui.pushID(this.widgetId);
         if (ImGui.beginListBox(this.setting.displayName(), ImGui.calcItemWidth(), 85.0F)) {
            for (int value = 0; value < this.displayNames.length; value++) {
               String text = this.displayNames[value];
               Enum enumValue = this.setting.getEnumConstants()[value];
               boolean flag = this.setting.isSelected(enumValue);
               if (ImGui.selectable(text, flag)) {
                  this.setting.toggle(enumValue);
               }
            }

            ImGui.endListBox();
         }

         ImGui.popID();
      }
   }

   @Generated
   public MultiSelectSettingImGuiComponent(MultiSelectSetting multiSelectSetting) {
      this.setting = multiSelectSetting;
   }
}
