import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.lwjgl.input.d;

public class ConfigsPage extends ListPage<Config> {
   private static final float headerHeight = 46.0F;
   private static final float rowHeight = 60.0F;
   private final TextField nameField = new TextField("Config name", "");
   private final Button saveButton = new Button("Save", "\ue161", Button.Style.PRIMARY);
   private final Map<String, ConfigsPage.RowActions> rowActionsCache = new HashMap<>();

   public ConfigsPage(PageManager pageManager) {
      super(pageManager, "Configs", "\ue2c7", "Save and load your modules, binds and theme");
      this.nameField.clearable(true);
      this.nameField.maxLength(32);
   }

   @Override
   public void BB() {
      BS().reload();
   }

   @Override
   public SearchResult search(String text) {
      for (String text2 : List.of("configs", "profiles", "presets")) {
         if (text2.startsWith(text) || text.startsWith(text2)) {
            return new SearchResult("Configs", this.icon(), this, false);
         }
      }

      for (Config config : BS().getConfigs()) {
         if (config.name().toLowerCase(Locale.ROOT).contains(text)) {
            return new SearchResult("Configs", this.icon(), this, true);
         }
      }

      return null;
   }

   public void BF() {
      this.CO();
      this.nameField.setFocused(true);
   }

   public boolean BG() {
      return this.nameField.DM() && !this.nameField.text().isEmpty();
   }

   @Override
   protected Panel.HeaderBadge BH() {
      int value = BS().getConfigMap().size();
      return new Panel.HeaderBadge(null, String.valueOf(value), 486539263, value == 0 ? -7566190 : -4934472, false);
   }

   @Override
   protected List<Config> BI() {
      return BS().getConfigs();
   }

   protected String getRowLabel(Config config) {
      return config.name();
   }

   protected ListPage.RowState getRowState(Config config) {
      return config.name().equals(BS().getActiveConfig()) ? ListPage.RowState.ON : ListPage.RowState.NONE;
   }

   protected ListPage.Badge getRowBadge(Config config) {
      return new ListPage.Badge(GuiUtil.formatTimeAgoShort(config.getLastModified()), 1073741824, -4934472);
   }

   protected String tooltip(Config config) {
      if (config.name().equals(BS().getActiveConfig())) {
         return "Active config";
      } else {
         return this.isActionPending(config.name(), "load") ? "Click again to load" : "Click twice to load";
      }
   }

   protected String hint(Config config) {
      return "Right-click for more";
   }

   protected float getRowExpansionHeight(Config config) {
      return 60.0F;
   }

   protected void renderExpandedContent(Config config, float floatValue, float floatValue2, float floatValue3, int value, int value2, int value3, StencilUniforms stencilUniforms) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      task.addUniformBinder(stencilUniforms);
      boolean flag = config.name().equals(BS().getActiveConfig());
      GuiUtil.drawText(font, task, "Edited " + GuiUtil.formatLastSeen(config.getLastModified()).toLowerCase(Locale.ROOT), 6.75F, floatValue, floatValue2 + 10.0F, -7566190);
      if (flag) {
         GuiUtil.drawText(font, task, "Active", 6.75F, floatValue + 124.0F - font.getStringWidth("Active", 6.75F), floatValue2 + 10.0F, GuiColors.lighten(value3));
      }

      task.render();
      this.layoutRowActions(config, floatValue, floatValue2);
      ConfigsPage.RowActions rowActions2 = this.rowActions(config);
      rowActions2.deleteButton.setStyle(!this.isActionPending(config.name(), "delete") && !rowActions2.deleteButton.L(value, value2) ? Button.Style.GHOST : Button.Style.DANGER);

      for (Button button : new Button[]{rowActions2.loadButton, rowActions2.overwriteButton, rowActions2.deleteButton}) {
         if (this.isButtonInView(button, floatValue2, floatValue3)) {
            button.render(value, value2, value3);
         }
      }

      boolean flag2 = this.isActionPending(config.name(), "overwrite");
      boolean flag3 = this.isActionPending(config.name(), "delete");
      Button button2 = rowActions2.overwriteButton;
      Button button3 = rowActions2.deleteButton;
      if (button2.L(value, value2)) {
         this.setPendingTooltip(button2, flag2 ? "Click again to replace it with your current setup" : "Replace with your current setup", null);
      } else if (button3.L(value, value2)) {
         this.setPendingTooltip(button3, flag3 ? "Click again to delete permanently" : "Delete this config", null);
      }
   }

   protected void layoutRowActions(Config config, float floatValue, float floatValue2) {
      ConfigsPage.RowActions rowActions2 = this.rowActions(config);
      boolean flag = config.name().equals(BS().getActiveConfig());
      rowActions2.loadButton.setText(flag ? "Reload" : "Load");
      rowActions2.loadButton.setBounds(floatValue, floatValue2 + 19.0F, 124.0F, 16.0F);
      boolean flag2 = this.isActionPending(config.name(), "overwrite");
      rowActions2.overwriteButton.setText(flag2 ? "Overwrite?" : "Overwrite");
      rowActions2.overwriteButton.setStyle(flag2 ? Button.Style.DANGER : Button.Style.SECONDARY);
      rowActions2.overwriteButton.setBounds(floatValue, floatValue2 + 39.0F, 60.0F, 16.0F);
      rowActions2.deleteButton.setText(this.isActionPending(config.name(), "delete") ? "Delete?" : "Delete");
      rowActions2.deleteButton.setBounds(floatValue + 64.0F, floatValue2 + 39.0F, 60.0F, 16.0F);
   }

   protected void onRowContentClick(Config config, int value, int value2, int value3) {
      ConfigsPage.RowActions rowActions2 = this.rowActions(config);
      if (rowActions2.loadButton.isClicked(value, value2, value3)) {
         this.load(config);
      } else if (rowActions2.overwriteButton.isClicked(value, value2, value3)) {
         if (this.isActionPending(config.name(), "overwrite")) {
            this.X(config.name());
         } else {
            this.setActionPending(config.name(), "overwrite");
         }
      } else if (rowActions2.deleteButton.isClicked(value, value2, value3)) {
         this.onRowLeftClick(config);
      }
   }

   protected void activateRow(Config config) {
      if (!config.name().equals(BS().getActiveConfig())) {
         if (this.isActionPending(config.name(), "load")) {
            this.load(config);
         } else {
            this.setActionPending(config.name(), "load");
         }
      }
   }

   protected void onRowEnterPress(Config config) {
      this.load(config);
   }

   protected void onRowLeftClick(Config config) {
      if (!this.isActionPending(config.name(), "delete")) {
         this.setActionPending(config.name(), "delete");
      } else {
         this.BZ();
         if (BS().delete(config.name())) {
            GuiUtil.notify("Configs", "Deleted " + config.name(), NotificationType.SUCCESS);
         } else {
            GuiUtil.notify("Configs", "Unable to delete " + config.name(), NotificationType.ERROR);
         }
      }
   }

   @Override
   protected String BJ() {
      return "No configs yet";
   }

   @Override
   protected String BK() {
      return "Name one above and press Save";
   }

   @Override
   protected void BL() {
      GuiUtil.openFile(BS().getDirectory());
   }

   @Override
   protected void BM() {
      BS().reload();
   }

   @Override
   protected String BN() {
      int value = BS().getConfigMap().size();
      return value + (value == 1 ? " config" : " configs");
   }

   @Override
   protected float BO() {
      return 46.0F;
   }

   @Override
   protected void renderFooter(float floatValue, int value, int value2, int value3) {
      String text = this.nameField.text().trim();
      String text2 = text.isEmpty() ? null : BS().findIgnoreCase(text);
      boolean flag = text2 != null && this.isActionPending(text2, "save");
      if (text.isEmpty()) {
         this.saveButton.setText("Save current setup");
         this.saveButton.setStyle(Button.Style.SECONDARY);
      } else if (flag) {
         this.saveButton.setText("Overwrite? Click again");
         this.saveButton.setStyle(Button.Style.DANGER);
      } else {
         this.saveButton.setText(text2 != null ? "Overwrite" : "Save");
         this.saveButton.setStyle(Button.Style.PRIMARY);
      }

      this.saveButton.setEnabled(!text.isEmpty());
      this.nameField.setBounds(this.x() + 8.0F, floatValue + 1.0F, 124.0F, 20.0F);
      this.saveButton.setBounds(this.x() + 8.0F, floatValue + 25.0F, 124.0F, 18.0F);
      this.nameField.render(value, value2, value3);
      this.saveButton.render(value, value2, value3);
      if (this.nameField.DN() && this.nameField.L(value, value2)) {
         this.setPendingTooltip(this.nameField, "Only letters, numbers, spaces, - and _ are allowed", null);
      } else if (this.saveButton.L(value, value2) && this.saveButton.isEnabled()) {
         this.setPendingTooltip(this.saveButton, text2 != null ? "Replace " + text2 + " with your current setup" : "Save modules, binds and theme as a new config", "Enter");
      }
   }

   @Override
   protected boolean handleClick(int value, int value2, int value3) {
      boolean flag = this.nameField.mouseClicked(value, value2, value3);
      if (this.saveButton.isClicked(value, value2, value3)) {
         this.BR();
         return true;
      } else {
         return flag;
      }
   }

   @Override
   protected boolean handleKeyTyped(char character, int value) {
      if (!this.nameField.DM()) {
         return false;
      }

      switch (value) {
         case 1:
            if (this.nameField.text().isEmpty()) {
               this.nameField.setFocused(false);
            } else {
               this.nameField.text("");
               this.nameField.invalid(false);
            }
            break;
         case 28:
         case 156:
            if (!d.aRp()) {
               this.BR();
            }
            break;
         default:
            if (this.nameField.keyTyped(character, value)) {
               this.BZ();
            }
      }

      return true;
   }

   @Override
   protected boolean BP() {
      return this.nameField.DM();
   }

   @Override
   protected void BQ() {
      this.nameField.setFocused(false);
   }

   private void BR() {
      String text = this.nameField.text().trim();
      if (text.isEmpty()) {
         this.nameField.setFocused(true);
      } else if (!ConfigManager.isValidName(text)) {
         this.nameField.invalid(true);
         this.nameField.setFocused(true);
         GuiUtil.notify("Configs", "Only letters, numbers, spaces, - and _ are allowed", NotificationType.ERROR);
      } else {
         String text2 = BS().findIgnoreCase(text);
         if (text2 != null && !this.isActionPending(text2, "save")) {
            this.setActionPending(text2, "save");
         } else {
            if (this.X(text2 != null ? text2 : text)) {
               this.nameField.text("");
               this.nameField.setFocused(false);
            }
         }
      }
   }

   private boolean X(String text) {
      this.BZ();
      if (!BS().save(text)) {
         GuiUtil.notify("Configs", "Unable to save " + text, NotificationType.ERROR);
         return false;
      }

      GuiUtil.notify("Configs", "Saved " + text, NotificationType.SUCCESS);
      Config config = BS().getConfigMap().get(text);
      if (config != null) {
         this.refreshRows();
         this.scrollToRow(config);
      }

      return true;
   }

   private void load(Config config) {
      this.BZ();
      if (!BS().load(config.name())) {
         GuiUtil.notify("Configs", "Unable to load " + config.name(), NotificationType.ERROR);
      } else {
         GuiUtil.notify("Configs", "Loaded " + config.name(), NotificationType.SUCCESS);
         this.scrollToRow(config);
      }
   }

   private ConfigsPage.RowActions rowActions(Config config) {
      return this.rowActionsCache.computeIfAbsent(config.name(), text -> new ConfigsPage.RowActions());
   }

   private static ConfigManager BS() {
      return MoonClient.getInstance().getConfigManager();
   }

   private static final class RowActions {
      private final Button loadButton = new Button("Load", "\ue2c4", Button.Style.PRIMARY);
      private final Button overwriteButton = new Button("Overwrite", null, Button.Style.SECONDARY);
      private final Button deleteButton = new Button("Delete", null, Button.Style.GHOST);
   }
}
