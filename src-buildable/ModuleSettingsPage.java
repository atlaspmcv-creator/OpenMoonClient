import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import lombok.Generated;

public class ModuleSettingsPage extends Page implements Expandable {
   private static final float contentOffset = -2.0F;
   private static final float bottomPadding = 8.5F;
   private static final float labelHeight = 16.0F;
   private static final float hairlineOffset = 6.0F;
   private static final float hairlineGap = 7.5F;
   private static final float accentPreviewHeight = 17.0F;
   private static final float accentPreviewSpacing = 21.5F;
   private static final long resetConfirmDuration = 3000L;
   private static final long badgeRefreshInterval = 250L;
   private final SettingsSection section;
   private final List<ModuleSettingsPage.Row> rows = new ArrayList<>();
   private final List<ModuleSettingsPage.Section> sections = new ArrayList<>();
   private float VM;
   private long resetConfirmUntil;
   private int changedCount;
   private long lastBadgeUpdate;

   public ModuleSettingsPage(PageManager pageManager, SettingsSection settingsSection) {
      super(pageManager, settingsSection.displayName(), settingsSection.icon(), settingsSection.getDescription());
      this.section = settingsSection;
      ModuleSettingsPage.Row row = null;

      for (Setting setting : settingsSection.getSettings()) {
         if (!setting.isGrouped()) {
            SettingComponent settingComponent = SettingWidgetFactory.create(this, setting, 0.0F, 0.0F, 140.0F);
            if (settingComponent != null) {
               String text = settingsSection.getHeading(setting);
               String text2 = text != null ? text : (row != null ? row.description : null);
               ModuleSettingsPage.Row row2 = new ModuleSettingsPage.Row(settingComponent, text, text2);
               this.rows.add(row2);
               row = row2;
            }
         }
      }

      this.layoutRows(0.0F);
   }

   @Override
   public boolean isExpanded() {
      return !this.isExpanded();
   }

   @Override
   public SearchResult search(String text) {
      if (this.section.displayName().toLowerCase(Locale.ROOT).contains(text)) {
         return new SearchResult(this.section.displayName(), this.section.icon(), this, false);
      }

      for (ModuleSettingsPage.Row row : this.rows) {
         String text2 = row.component.AU().displayName();
         if (row.component.isVisible() && text2 != null && text2.toLowerCase(Locale.ROOT).contains(text)) {
            return new SearchResult(this.section.displayName(), this.section.icon(), this, true);
         }
      }

      return null;
   }

   @Override
   public boolean BA() {
      for (ModuleSettingsPage.Row row : this.rows) {
         if (row.visible && row.component.isVisible()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void setSearchQuery(String text) {
      super.setSearchQuery(text);
      this.updateFilter();
   }

   @Override
   public void refresh() {
      for (ModuleSettingsPage.Row row : this.rows) {
         row.component.updateHeight();
      }

      this.layoutRows(this.CU());
      this.CT();
   }

   @Override
   protected Panel.HeaderBadge BH() {
      long longValue = System.currentTimeMillis();
      boolean flag = longValue < this.resetConfirmUntil;
      if (longValue - this.lastBadgeUpdate > 250L) {
         this.changedCount = this.countChangedSettings();
         this.lastBadgeUpdate = longValue;
      }

      if (flag) {
         return new Panel.HeaderBadge("\ue042", "Reset?", GuiColors.withAlpha(-1750963, 0.25F), -27246, true);
      } else {
         return this.changedCount == 0 ? null : new Panel.HeaderBadge("\ue042", String.valueOf(this.changedCount), 486539263, -4934472, true);
      }
   }

   @Override
   protected boolean isHeaderBadgeClickable() {
      long longValue = System.currentTimeMillis();
      if (longValue < this.resetConfirmUntil) {
         this.section.resetDefaults();
         this.resetConfirmUntil = 0L;
         this.lastBadgeUpdate = 0L;
      } else {
         this.resetConfirmUntil = longValue + 3000L;
      }

      return true;
   }

   @Override
   protected String getBadgeTooltipTitle() {
      return System.currentTimeMillis() < this.resetConfirmUntil
         ? "Click again to restore every " + this.section.displayName().toLowerCase(Locale.ROOT) + " setting"
         : this.changedCount + (this.changedCount == 1 ? " setting changed" : " settings changed");
   }

   @Override
   protected String getBadgeTooltipText() {
      return System.currentTimeMillis() < this.resetConfirmUntil ? null : "Click to restore defaults";
   }

   @Override
   protected float BX() {
      return this.VM;
   }

   @Override
   protected void layoutChildren(float floatValue) {
      this.layoutRows(floatValue);
   }

   @Override
   protected void y(int value, int value2) {
      this.renderSections();
      this.forEachVisibleSetting(settingComponent -> settingComponent.render(value, value2));
      if (!this.BA()) {
         this.renderEmptyState();
      }
   }

   @Override
   protected void z(int value, int value2) {
      this.forEachVisibleSetting(settingComponent -> settingComponent.renderShadow(value, value2));
   }

   @Override
   protected void B(int value, int value2) {
      this.forEachVisibleSetting(settingComponent -> settingComponent.renderHighlight(value, value2));

      for (ModuleSettingsPage.Row row : this.rows) {
         row.component.updateHeight();
      }
   }

   @Override
   protected void onContentClicked(int value, int value2, int value3) {
      ArrayList list = new ArrayList();

      for (ModuleSettingsPage.Row row : this.rows) {
         if (row.component instanceof ColorSettingWidget colorSettingWidget && !colorSettingWidget.AF()) {
            list.add(colorSettingWidget);
         }
      }

      for (ModuleSettingsPage.Row row2 : this.rows) {
         boolean flag = row2.visible && row2.component.isVisible();
         row2.component.mouseClicked(flag ? value : -1073741824, flag ? value2 : -1073741824, value3);
      }

      ColorSettingWidget colorSettingWidget2 = null;

      for (ColorSettingWidget colorSettingWidget3 : (Iterable<ColorSettingWidget>)list) {
         if (colorSettingWidget3.AF()) {
            colorSettingWidget2 = colorSettingWidget3;
         }
      }

      if (colorSettingWidget2 != null) {
         for (ModuleSettingsPage.Row row3 : this.rows) {
            if (row3.component instanceof ColorSettingWidget colorSettingWidget4 && colorSettingWidget4 != colorSettingWidget2 && colorSettingWidget4.AF()) {
               if (this.isRowVisible(row3)) {
                  colorSettingWidget4.AZ();
               } else {
                  boolean flag2 = row3.visible && colorSettingWidget4.y() + colorSettingWidget4.height() < this.y() + 32.0F;
                  float floatValue = colorSettingWidget4.height();
                  colorSettingWidget4.AY();
                  if (flag2) {
                     this.scrollBy(-(floatValue - 22.0F * colorSettingWidget4.getExpandProgress()));
                  }
               }
            }
         }
      }
   }

   @Override
   protected void onContentReleased(int value, int value2, int value3) {
      for (ModuleSettingsPage.Row row : this.rows) {
         row.component.mouseReleased(value, value2, value3);
      }
   }

   @Override
   protected void onContentKeyTyped(char character, int value) {
      for (ModuleSettingsPage.Row row : this.rows) {
         if (row.visible && row.component.isVisible()) {
            row.component.keyTyped(character, value);
         }
      }
   }

   @Override
   protected boolean BY() {
      for (ModuleSettingsPage.Row row : this.rows) {
         if (row.visible && row.component.isVisible() && row.component.isCapturingInput()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void reset() {
      super.reset();
      this.resetConfirmUntil = 0L;
   }

   private void updateFilter() {
      String text = this.section.displayName().toLowerCase(Locale.ROOT);
      boolean flag = this.searchQuery.isEmpty() || text.contains(this.searchQuery);

      for (ModuleSettingsPage.Row row : this.rows) {
         String text2 = row.component.AU().displayName();
         row.visible = flag
            || row.description != null && row.description.toLowerCase(Locale.ROOT).contains(this.searchQuery)
            || text2 != null && text2.toLowerCase(Locale.ROOT).contains(this.searchQuery);
      }
   }

   private void layoutRows(float floatValue) {
      if (!this.searchQuery.isEmpty() && !this.BA()) {
         this.sections.clear();
         this.VM = 20.0F;
      } else {
         this.sections.clear();
         float floatValue2 = floatValue + -2.0F;
         boolean flag = true;

         for (ModuleSettingsPage.Row row : this.rows) {
            if (!row.visible) {
               row.component.setX(this.x());
               row.component.setWidth(140.0F);
               row.component.setY(floatValue2);
            } else {
               if (row.label != null) {
                  boolean flag2 = row.label.equalsIgnoreCase(row.component.AU().displayName());
                  if (flag) {
                     if (!flag2) {
                        this.sections.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.LABEL, floatValue2, row.label));
                        floatValue2 += 16.0F;
                     }
                  } else if (flag2) {
                     this.sections.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.HAIRLINE, floatValue2 + 6.0F, null));
                     floatValue2 += 7.5F;
                  } else {
                     this.sections.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.HAIRLINE, floatValue2 + 6.0F, null));
                     this.sections.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.LABEL, floatValue2 + 7.5F, row.label));
                     floatValue2 += 23.5F;
                  }
               }

               flag = false;
               row.component.setX(this.x());
               row.component.setWidth(140.0F);
               row.component.setY(floatValue2);
               floatValue2 += row.component.height();
               String text = row.component.AU().getId();
               if (this.section == Settings.getTheme() && text.equals("accent")) {
                  this.sections.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.ACCENT_PREVIEW, floatValue2, null));
                  floatValue2 += 21.5F;
               }
            }
         }

         floatValue2 += 8.5F;
         this.VM = floatValue2 - floatValue;
      }
   }

   private void renderSections() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.GRADIENT).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task5 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task6 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      int value = this.getAccentColor();

      for (ModuleSettingsPage.Section section : this.sections) {
         switch (section.type) {
            case LABEL:
               GuiUtil.drawText(font, task5, section.text.toUpperCase(Locale.ROOT), 6.5F, this.x() + 8.0F, section.y + 8.0F + 1.0F, -4934472);
               break;
            case HAIRLINE:
               task.addDrawCommand(Rect.create(this.x() + 8.0F, section.y, 124.0F, 0.5F, 419430399));
               break;
            case ACCENT_PREVIEW:
               float floatValue = this.x() + 8.0F;
               float floatValue2 = section.y + 4.5F;
               float floatValue3 = 124.0F;
               float floatValue4 = floatValue2 + 8.5F;
               float floatValue5 = 6.0F;
               int value2 = -15066598;
               int value3 = GuiColors.lerpColor(value2, value | 0xFF000000, 0.42F);
               int value4 = GuiColors.lerpColor(value2, value | 0xFF000000, 0.08F);
               RoundedRect roundedRect = RoundedRect.of(floatValue, floatValue2 - 0.75F, floatValue5 * 2.0F + 0.5F, 18.5F, floatValue5, value3);
               roundedRect.V(false);
               roundedRect.X(false);
               RoundedRect roundedRect2 = RoundedRect.of(floatValue + floatValue3 - floatValue5 * 2.0F - 0.75F, floatValue2 - 0.5F, floatValue5 * 2.0F + 0.5F, 18.5F, floatValue5, value4);
               roundedRect2.U(false);
               roundedRect2.W(false);
               task4.addDrawCommand(roundedRect);
               task4.addDrawCommand(roundedRect2);
               task2.addDrawCommand(GradientRect.of(floatValue + floatValue5, floatValue2, floatValue3 - floatValue5 * 2.0F, 17.0F, value3, value4, false));
               GuiUtil.drawText(font2, task6, "Enabled module", 7.0F, floatValue + 5.0F, floatValue4, -1);
               float floatValue6 = font2.getStringWidth("Button", 6.5F) + 10.0F;
               float floatValue7 = floatValue + floatValue3 - 4.0F - floatValue6;
               task3.addDrawCommand(RoundedRect.of(floatValue7, floatValue4 - 5.5F, floatValue6, 11.0F, 3.0F, value | 0xFF000000));
               GuiUtil.drawText(font2, task6, "Button", 6.5F, floatValue7 + 5.0F, floatValue4, -1);
         }
      }

      task.render();
      task4.render();
      task2.render();
      task3.render();
      task5.render();
      task6.render();
   }

   private void renderEmptyState() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      String text = "No matches";
      GuiUtil.drawText(font, task, text, 7.0F, this.x() + 70.0F - font.getStringWidth(text, 7.0F) / 2.0F, this.y() + 32.0F + 10.0F, -7566190);
      task.render();
   }

   private boolean isRowVisible(ModuleSettingsPage.Row row) {
      SettingComponent settingComponent = row.component;
      return row.visible && settingComponent.getExpandProgress() > 0.0F && settingComponent.y() <= this.y() + this.height() && settingComponent.y() + settingComponent.height() >= this.y() + 32.0F && this.getExpandAnimation().getValue() > 0.01F;
   }

   private void forEachVisibleSetting(Consumer<SettingComponent> consumer) {
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaledHeight();
      boolean flag = ClickGuiState.RE;
      float floatValue2 = this.y() + 32.0F;
      float floatValue3 = this.y() + this.height();

      for (ModuleSettingsPage.Row row : this.rows) {
         SettingComponent settingComponent = row.component;
         if (row.visible && !(settingComponent.getExpandProgress() <= 0.0F) && !(settingComponent.y() > floatValue3) && !(settingComponent.y() + settingComponent.height() < floatValue2)) {
            float floatValue4 = ClickGuiState.RF;
            float floatValue5 = settingComponent.y() / floatValue * (floatValue4 - settingComponent.getExpandProgress() * floatValue4);
            if (!flag) {
               RenderTransform.X(settingComponent.getExpandProgress());
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue4, settingComponent.getExpandProgress() * floatValue4, 1.0F);
               RenderTransform.setTranslate(0.0F, floatValue5, 0.0F);
            }

            consumer.accept(settingComponent);
            if (!flag) {
               RenderTransform.resetAlpha();
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue4, floatValue4, 1.0F);
               RenderTransform.resetTranslate();
            }
         }
      }
   }

   private int countChangedSettings() {
      int value = 0;

      for (Setting setting : this.section.getSettings()) {
         JsonObject jsonObject = this.section.getDefaults().get(setting.getId());
         if (jsonObject != null && !jsonObject.equals(setting.toJson())) {
            value++;
         }
      }

      return value;
   }

   @Generated
   public SettingsSection getSection() {
      return this.section;
   }

   private static final class Row {
      private final SettingComponent component;
      private final String label;
      private final String description;
      private boolean visible = true;

      private Row(SettingComponent settingComponent, String text, String text2) {
         this.component = settingComponent;
         this.label = text;
         this.description = text2;
      }
   }

   private record Section(ModuleSettingsPage.SectionType type, float y, String text) {
   }

   private enum SectionType {
      LABEL,
      HAIRLINE,
      ACCENT_PREVIEW;
   }
}
