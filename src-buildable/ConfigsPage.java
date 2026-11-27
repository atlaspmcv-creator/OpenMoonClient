import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.lwjgl.input.d;

public class ConfigsPage extends ListPage<Config> {
   private static final float Vp = 46.0F;
   private static final float Vq = 60.0F;
   private final TextField Vr = new TextField("Config name", "");
   private final Button Vs = new Button("Save", "\ue161", Button.Style.PRIMARY);
   private final Map<String, ConfigsPage.RowActions> Vt = new HashMap<>();

   public ConfigsPage(PageManager pageManager) {
      super(pageManager, "Configs", "\ue2c7", "Save and load your modules, binds and theme");
      this.Vr.az(true);
      this.Vr.aO(32);
   }

   @Override
   public void BB() {
      BS().reload();
   }

   @Override
   public SearchResult bR(String text) {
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
      this.Vr.aw(true);
   }

   public boolean BG() {
      return this.Vr.DM() && !this.Vr.text().isEmpty();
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

   protected String m(Config config) {
      return config.name();
   }

   protected ListPage.RowState l(Config config) {
      return config.name().equals(BS().getActiveConfig()) ? ListPage.RowState.ON : ListPage.RowState.NONE;
   }

   protected ListPage.Badge k(Config config) {
      return new ListPage.Badge(GuiUtil.s(config.getLastModified()), 1073741824, -4934472);
   }

   protected String f(Config config) {
      if (config.name().equals(BS().getActiveConfig())) {
         return "Active config";
      } else {
         return this.m(config.name(), "load") ? "Click again to load" : "Click twice to load";
      }
   }

   protected String e(Config config) {
      return "Right-click for more";
   }

   protected float j(Config config) {
      return 60.0F;
   }

   protected void a(Config config, float floatValue, float floatValue2, float floatValue3, int value, int value2, int value3, StencilUniforms stencilUniforms) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      task.a(stencilUniforms);
      boolean flag = config.name().equals(BS().getActiveConfig());
      GuiUtil.c(font, task, "Edited " + GuiUtil.r(config.getLastModified()).toLowerCase(Locale.ROOT), 6.75F, floatValue, floatValue2 + 10.0F, -7566190);
      if (flag) {
         GuiUtil.c(font, task, "Active", 6.75F, floatValue + 124.0F - font.a("Active", 6.75F), floatValue2 + 10.0F, GuiColors.aE(value3));
      }

      task.render();
      this.a(config, floatValue, floatValue2);
      ConfigsPage.RowActions rowActions2 = this.rowActions(config);
      rowActions2.Vw.a(!this.m(config.name(), "delete") && !rowActions2.Vw.L(value, value2) ? Button.Style.GHOST : Button.Style.DANGER);

      for (Button button : new Button[]{rowActions2.Vu, rowActions2.Vv, rowActions2.Vw}) {
         if (this.a(button, floatValue2, floatValue3)) {
            button.a(value, value2, value3);
         }
      }

      boolean flag2 = this.m(config.name(), "overwrite");
      boolean flag3 = this.m(config.name(), "delete");
      Button button2 = rowActions2.Vv;
      Button button3 = rowActions2.Vw;
      if (button2.L(value, value2)) {
         this.a(button2, flag2 ? "Click again to replace it with your current setup" : "Replace with your current setup", null);
      } else if (button3.L(value, value2)) {
         this.a(button3, flag3 ? "Click again to delete permanently" : "Delete this config", null);
      }
   }

   protected void a(Config config, float floatValue, float floatValue2) {
      ConfigsPage.RowActions rowActions2 = this.rowActions(config);
      boolean flag = config.name().equals(BS().getActiveConfig());
      rowActions2.Vu.bX(flag ? "Reload" : "Load");
      rowActions2.Vu.f(floatValue, floatValue2 + 19.0F, 124.0F, 16.0F);
      boolean flag2 = this.m(config.name(), "overwrite");
      rowActions2.Vv.bX(flag2 ? "Overwrite?" : "Overwrite");
      rowActions2.Vv.a(flag2 ? Button.Style.DANGER : Button.Style.SECONDARY);
      rowActions2.Vv.f(floatValue, floatValue2 + 39.0F, 60.0F, 16.0F);
      rowActions2.Vw.bX(this.m(config.name(), "delete") ? "Delete?" : "Delete");
      rowActions2.Vw.f(floatValue + 64.0F, floatValue2 + 39.0F, 60.0F, 16.0F);
   }

   protected void a(Config config, int value, int value2, int value3) {
      ConfigsPage.RowActions rowActions2 = this.rowActions(config);
      if (rowActions2.Vu.p(value, value2, value3)) {
         this.load(config);
      } else if (rowActions2.Vv.p(value, value2, value3)) {
         if (this.m(config.name(), "overwrite")) {
            this.X(config.name());
         } else {
            this.n(config.name(), "overwrite");
         }
      } else if (rowActions2.Vw.p(value, value2, value3)) {
         this.i(config);
      }
   }

   protected void g(Config config) {
      if (!config.name().equals(BS().getActiveConfig())) {
         if (this.m(config.name(), "load")) {
            this.load(config);
         } else {
            this.n(config.name(), "load");
         }
      }
   }

   protected void h(Config config) {
      this.load(config);
   }

   protected void i(Config config) {
      if (!this.m(config.name(), "delete")) {
         this.n(config.name(), "delete");
      } else {
         this.BZ();
         if (BS().delete(config.name())) {
            GuiUtil.a("Configs", "Deleted " + config.name(), NotificationType.SUCCESS);
         } else {
            GuiUtil.a("Configs", "Unable to delete " + config.name(), NotificationType.ERROR);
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
      GuiUtil.k(BS().getDirectory());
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
   protected void a(float floatValue, int value, int value2, int value3) {
      String text = this.Vr.text().trim();
      String text2 = text.isEmpty() ? null : BS().findIgnoreCase(text);
      boolean flag = text2 != null && this.m(text2, "save");
      if (text.isEmpty()) {
         this.Vs.bX("Save current setup");
         this.Vs.a(Button.Style.SECONDARY);
      } else if (flag) {
         this.Vs.bX("Overwrite? Click again");
         this.Vs.a(Button.Style.DANGER);
      } else {
         this.Vs.bX(text2 != null ? "Overwrite" : "Save");
         this.Vs.a(Button.Style.PRIMARY);
      }

      this.Vs.av(!text.isEmpty());
      this.Vr.g(this.x() + 8.0F, floatValue + 1.0F, 124.0F, 20.0F);
      this.Vs.f(this.x() + 8.0F, floatValue + 25.0F, 124.0F, 18.0F);
      this.Vr.a(value, value2, value3);
      this.Vs.a(value, value2, value3);
      if (this.Vr.DN() && this.Vr.L(value, value2)) {
         this.a(this.Vr, "Only letters, numbers, spaces, - and _ are allowed", null);
      } else if (this.Vs.L(value, value2) && this.Vs.pG()) {
         this.a(this.Vs, text2 != null ? "Replace " + text2 + " with your current setup" : "Save modules, binds and theme as a new config", "Enter");
      }
   }

   @Override
   protected boolean m(int value, int value2, int value3) {
      boolean flag = this.Vr.q(value, value2, value3);
      if (this.Vs.p(value, value2, value3)) {
         this.BR();
         return true;
      } else {
         return flag;
      }
   }

   @Override
   protected boolean c(char character, int value) {
      if (!this.Vr.DM()) {
         return false;
      }

      switch (value) {
         case 1:
            if (this.Vr.text().isEmpty()) {
               this.Vr.aw(false);
            } else {
               this.Vr.ca("");
               this.Vr.ay(false);
            }
            break;
         case 28:
         case 156:
            if (!d.aRp()) {
               this.BR();
            }
            break;
         default:
            if (this.Vr.e(character, value)) {
               this.BZ();
            }
      }

      return true;
   }

   @Override
   protected boolean BP() {
      return this.Vr.DM();
   }

   @Override
   protected void BQ() {
      this.Vr.aw(false);
   }

   private void BR() {
      String text = this.Vr.text().trim();
      if (text.isEmpty()) {
         this.Vr.aw(true);
      } else if (!ConfigManager.isValidName(text)) {
         this.Vr.ay(true);
         this.Vr.aw(true);
         GuiUtil.a("Configs", "Only letters, numbers, spaces, - and _ are allowed", NotificationType.ERROR);
      } else {
         String text2 = BS().findIgnoreCase(text);
         if (text2 != null && !this.m(text2, "save")) {
            this.n(text2, "save");
         } else {
            if (this.X(text2 != null ? text2 : text)) {
               this.Vr.ca("");
               this.Vr.aw(false);
            }
         }
      }
   }

   private boolean X(String text) {
      this.BZ();
      if (!BS().save(text)) {
         GuiUtil.a("Configs", "Unable to save " + text, NotificationType.ERROR);
         return false;
      }

      GuiUtil.a("Configs", "Saved " + text, NotificationType.SUCCESS);
      Config config = BS().getConfigMap().get(text);
      if (config != null) {
         this.Cc();
         this.n(config);
      }

      return true;
   }

   private void load(Config config) {
      this.BZ();
      if (!BS().load(config.name())) {
         GuiUtil.a("Configs", "Unable to load " + config.name(), NotificationType.ERROR);
      } else {
         GuiUtil.a("Configs", "Loaded " + config.name(), NotificationType.SUCCESS);
         this.n(config);
      }
   }

   private ConfigsPage.RowActions rowActions(Config config) {
      return this.Vt.computeIfAbsent(config.name(), text -> new ConfigsPage.RowActions());
   }

   private static ConfigManager BS() {
      return MoonClient.getInstance().getConfigManager();
   }

   private static final class RowActions {
      private final Button Vu = new Button("Load", "\ue2c4", Button.Style.PRIMARY);
      private final Button Vv = new Button("Overwrite", null, Button.Style.SECONDARY);
      private final Button Vw = new Button("Delete", null, Button.Style.GHOST);
   }
}
