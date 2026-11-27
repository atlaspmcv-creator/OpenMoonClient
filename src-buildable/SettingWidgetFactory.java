public final class SettingWidgetFactory {
   public static SettingComponent create(Expandable expandable, Setting setting, float floatValue, float floatValue2, float floatValue3) {
      SettingComponent settingComponent = switch (setting.getType()) {
         case BOOLEAN -> new BooleanSettingWidget(expandable, (BooleanSetting)setting, floatValue, floatValue2, floatValue3, 18.5F);
         case INTEGER -> new IntegerSettingWidget(expandable, (IntegerSetting)setting, floatValue, floatValue2, floatValue3, 22.0F);
         case FLOAT -> new FloatSettingWidget(expandable, (FloatSetting)setting, floatValue, floatValue2, floatValue3, 22.0F);
         case MODE -> new ModeSettingWidget(expandable, (ModeSetting<?>)setting, floatValue, floatValue2, floatValue3, 38.0F);
         case ENUM -> new EnumSettingWidget(expandable, (EnumSetting<?>)setting, floatValue, floatValue2, floatValue3, 38.0F);
         case GROUP -> new SettingGroupWidget(expandable, (SettingGroup)setting, floatValue, floatValue2, floatValue3, 23.5F);
         case MULTIPLE_CHOICE -> new MultiSelectSettingWidget(expandable, (MultiSelectSetting<?>)setting, floatValue, floatValue2, floatValue3, 25.0F);
         case COLOR -> new ColorSettingWidget(expandable, (ColorSetting)setting, floatValue, floatValue2, floatValue3, 22.0F);
         case STRING -> new StringSettingWidget(expandable, (StringSetting)setting, floatValue, floatValue2, floatValue3, 31.5F);
         case BUTTON -> new ButtonSettingWidget(expandable, (ButtonSetting)setting, floatValue, floatValue2, floatValue3, 22.0F);
         case BEZIER -> new BezierSettingWidget(expandable, (BezierSetting)setting, floatValue, floatValue2, floatValue3, 22.0F);
         case MODULAR_LIST -> new ModularListSettingWidget(expandable, (ModularListSetting)setting, floatValue, floatValue2, floatValue3, 38.0F);
         case INVENTORY_LAYOUT -> new InventoryLayoutSettingWidget(expandable, (InventoryLayoutSetting)setting, floatValue, floatValue2, floatValue3);
         default -> null;
      };
      if (settingComponent == null) {
         return null;
      }

      if (setting.getTooltip() != null) {
         settingComponent.setTooltip(new SettingTooltip(settingComponent));
      }

      settingComponent.init();
      return settingComponent;
   }
}
