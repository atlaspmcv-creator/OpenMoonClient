import imgui.ImGui;
import imgui.type.ImInt;
import java.util.ArrayList;
import lombok.Generated;

public class EnumSettingComponent implements SettingImGuiComponent {
   private final EnumSetting PS;
   private final ImInt PT = new ImInt();
   private String[] PU;
   private long PP;

   @Override
   public void init() {
      ArrayList list = new ArrayList();

      for (Enum enumValue : this.PS.getEnumConstants()) {
         if (enumValue instanceof DisplayNameProvider displayNameProvider) {
            list.add(displayNameProvider.displayName());
         }
      }

      this.PU = (String[])list.toArray(new String[0]);
      this.PP = Math.round(Math.random() * 1.0E9);
   }

   @Override
   public void render() {
      if (this.PS.isVisible()) {
         ImGui.pushID(this.PP);
         int value = ((Enum)this.PS.getValue()).ordinal();
         this.PT.set(value);
         ImGui.combo(this.PS.displayName(), this.PT, this.PU);
         if (ImGui.isItemEdited()) {
            this.PS.setValue(this.PS.getEnumConstants()[this.PT.get()]);
         }

         ImGui.popID();
      }
   }

   @Generated
   public EnumSettingComponent(EnumSetting enumSetting) {
      this.PS = enumSetting;
   }
}
