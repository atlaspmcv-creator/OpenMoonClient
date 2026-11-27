import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import lombok.Generated;

public class ModuleSettingsPage extends Page implements Expandable {
   private static final float Wa = -2.0F;
   private static final float Wb = 8.5F;
   private static final float Wc = 16.0F;
   private static final float Wd = 6.0F;
   private static final float We = 7.5F;
   private static final float Wf = 17.0F;
   private static final float Wg = 21.5F;
   private static final long Wh = 3000L;
   private static final long Wi = 250L;
   private final SettingsSection Wj;
   private final List<ModuleSettingsPage.Row> Wk = new ArrayList<>();
   private final List<ModuleSettingsPage.Section> Wl = new ArrayList<>();
   private float VM;
   private long Wm;
   private int Wn;
   private long Wo;

   public ModuleSettingsPage(PageManager pageManager, SettingsSection settingsSection) {
      super(pageManager, settingsSection.displayName(), settingsSection.icon(), settingsSection.bV());
      this.Wj = settingsSection;
      ModuleSettingsPage.Row row = null;

      for (Setting setting : settingsSection.getSettings()) {
         if (!setting.isGrouped()) {
            SettingComponent settingComponent = SettingWidgetFactory.a(this, setting, 0.0F, 0.0F, 140.0F);
            if (settingComponent != null) {
               String text = settingsSection.a(setting);
               String text2 = text != null ? text : (row != null ? row.Wr : null);
               ModuleSettingsPage.Row row2 = new ModuleSettingsPage.Row(settingComponent, text, text2);
               this.Wk.add(row2);
               row = row2;
            }
         }
      }

      this.bM(0.0F);
   }

   @Override
   public boolean isExpanded() {
      return !this.Df();
   }

   @Override
   public SearchResult bR(String text) {
      if (this.Wj.displayName().toLowerCase(Locale.ROOT).contains(text)) {
         return new SearchResult(this.Wj.displayName(), this.Wj.icon(), this, false);
      }

      for (ModuleSettingsPage.Row row : this.Wk) {
         String text2 = row.Wp.AU().displayName();
         if (row.Wp.qL() && text2 != null && text2.toLowerCase(Locale.ROOT).contains(text)) {
            return new SearchResult(this.Wj.displayName(), this.Wj.icon(), this, true);
         }
      }

      return null;
   }

   @Override
   public boolean BA() {
      for (ModuleSettingsPage.Row row : this.Wk) {
         if (row.Ws && row.Wp.qL()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void bQ(String text) {
      super.bQ(text);
      this.Ci();
   }

   @Override
   public void Bo() {
      for (ModuleSettingsPage.Row row : this.Wk) {
         row.Wp.jy();
      }

      this.bM(this.CU());
      this.CT();
   }

   @Override
   protected Panel.HeaderBadge BH() {
      long longValue = System.currentTimeMillis();
      boolean flag = longValue < this.Wm;
      if (longValue - this.Wo > 250L) {
         this.Wn = this.Cl();
         this.Wo = longValue;
      }

      if (flag) {
         return new Panel.HeaderBadge("\ue042", "Reset?", GuiColors.a(-1750963, 0.25F), -27246, true);
      } else {
         return this.Wn == 0 ? null : new Panel.HeaderBadge("\ue042", String.valueOf(this.Wn), 486539263, -4934472, true);
      }
   }

   @Override
   protected boolean Cf() {
      long longValue = System.currentTimeMillis();
      if (longValue < this.Wm) {
         this.Wj.si();
         this.Wm = 0L;
         this.Wo = 0L;
      } else {
         this.Wm = longValue + 3000L;
      }

      return true;
   }

   @Override
   protected String Cg() {
      return System.currentTimeMillis() < this.Wm
         ? "Click again to restore every " + this.Wj.displayName().toLowerCase(Locale.ROOT) + " setting"
         : this.Wn + (this.Wn == 1 ? " setting changed" : " settings changed");
   }

   @Override
   protected String Ch() {
      return System.currentTimeMillis() < this.Wm ? null : "Click to restore defaults";
   }

   @Override
   protected float BX() {
      return this.VM;
   }

   @Override
   protected void bL(float floatValue) {
      this.bM(floatValue);
   }

   @Override
   protected void y(int value, int value2) {
      this.Cj();
      this.g(settingComponent -> settingComponent.render(value, value2));
      if (!this.BA()) {
         this.Ck();
      }
   }

   @Override
   protected void z(int value, int value2) {
      this.g(settingComponent -> settingComponent.renderShadow(value, value2));
   }

   @Override
   protected void B(int value, int value2) {
      this.g(settingComponent -> settingComponent.renderHighlight(value, value2));

      for (ModuleSettingsPage.Row row : this.Wk) {
         row.Wp.jy();
      }
   }

   @Override
   protected void n(int value, int value2, int value3) {
      ArrayList list = new ArrayList();

      for (ModuleSettingsPage.Row row : this.Wk) {
         if (row.Wp instanceof ColorSettingWidget colorSettingWidget && !colorSettingWidget.AF()) {
            list.add(colorSettingWidget);
         }
      }

      for (ModuleSettingsPage.Row row2 : this.Wk) {
         boolean flag = row2.Ws && row2.Wp.qL();
         row2.Wp.mouseClicked(flag ? value : -1073741824, flag ? value2 : -1073741824, value3);
      }

      ColorSettingWidget colorSettingWidget2 = null;

      for (ColorSettingWidget colorSettingWidget3 : (Iterable<ColorSettingWidget>)list) {
         if (colorSettingWidget3.AF()) {
            colorSettingWidget2 = colorSettingWidget3;
         }
      }

      if (colorSettingWidget2 != null) {
         for (ModuleSettingsPage.Row row3 : this.Wk) {
            if (row3.Wp instanceof ColorSettingWidget colorSettingWidget4 && colorSettingWidget4 != colorSettingWidget2 && colorSettingWidget4.AF()) {
               if (this.a(row3)) {
                  colorSettingWidget4.AZ();
               } else {
                  boolean flag2 = row3.Ws && colorSettingWidget4.y() + colorSettingWidget4.height() < this.y() + 32.0F;
                  float floatValue = colorSettingWidget4.height();
                  colorSettingWidget4.AY();
                  if (flag2) {
                     this.bZ(-(floatValue - 22.0F * colorSettingWidget4.Bg()));
                  }
               }
            }
         }
      }
   }

   @Override
   protected void o(int value, int value2, int value3) {
      for (ModuleSettingsPage.Row row : this.Wk) {
         row.Wp.mouseReleased(value, value2, value3);
      }
   }

   @Override
   protected void d(char character, int value) {
      for (ModuleSettingsPage.Row row : this.Wk) {
         if (row.Ws && row.Wp.qL()) {
            row.Wp.keyTyped(character, value);
         }
      }
   }

   @Override
   protected boolean BY() {
      for (ModuleSettingsPage.Row row : this.Wk) {
         if (row.Ws && row.Wp.qL() && row.Wp.isCapturingInput()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void Bn() {
      super.Bn();
      this.Wm = 0L;
   }

   private void Ci() {
      String text = this.Wj.displayName().toLowerCase(Locale.ROOT);
      boolean flag = this.Va.isEmpty() || text.contains(this.Va);

      for (ModuleSettingsPage.Row row : this.Wk) {
         String text2 = row.Wp.AU().displayName();
         row.Ws = flag
            || row.Wr != null && row.Wr.toLowerCase(Locale.ROOT).contains(this.Va)
            || text2 != null && text2.toLowerCase(Locale.ROOT).contains(this.Va);
      }
   }

   private void bM(float floatValue) {
      if (!this.Va.isEmpty() && !this.BA()) {
         this.Wl.clear();
         this.VM = 20.0F;
      } else {
         this.Wl.clear();
         float floatValue2 = floatValue + -2.0F;
         boolean flag = true;

         for (ModuleSettingsPage.Row row : this.Wk) {
            if (!row.Ws) {
               row.Wp.setX(this.x());
               row.Wp.setWidth(140.0F);
               row.Wp.setY(floatValue2);
            } else {
               if (row.Wq != null) {
                  boolean flag2 = row.Wq.equalsIgnoreCase(row.Wp.AU().displayName());
                  if (flag) {
                     if (!flag2) {
                        this.Wl.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.LABEL, floatValue2, row.Wq));
                        floatValue2 += 16.0F;
                     }
                  } else if (flag2) {
                     this.Wl.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.HAIRLINE, floatValue2 + 6.0F, null));
                     floatValue2 += 7.5F;
                  } else {
                     this.Wl.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.HAIRLINE, floatValue2 + 6.0F, null));
                     this.Wl.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.LABEL, floatValue2 + 7.5F, row.Wq));
                     floatValue2 += 23.5F;
                  }
               }

               flag = false;
               row.Wp.setX(this.x());
               row.Wp.setWidth(140.0F);
               row.Wp.setY(floatValue2);
               floatValue2 += row.Wp.height();
               String text = row.Wp.AU().getId();
               if (this.Wj == Settings.zm() && text.equals("accent")) {
                  this.Wl.add(new ModuleSettingsPage.Section(ModuleSettingsPage.SectionType.ACCENT_PREVIEW, floatValue2, null));
                  floatValue2 += 21.5F;
               }
            }
         }

         floatValue2 += 8.5F;
         this.VM = floatValue2 - floatValue;
      }
   }

   private void Cj() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.GRADIENT).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task4 = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task5 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task6 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      int value = this.bk();

      for (ModuleSettingsPage.Section section : this.Wl) {
         switch (section.type) {
            case LABEL:
               GuiUtil.c(font, task5, section.text.toUpperCase(Locale.ROOT), 6.5F, this.x() + 8.0F, section.y + 8.0F + 1.0F, -4934472);
               break;
            case HAIRLINE:
               task.a(Rect.b(this.x() + 8.0F, section.y, 124.0F, 0.5F, 419430399));
               break;
            case ACCENT_PREVIEW:
               float floatValue = this.x() + 8.0F;
               float floatValue2 = section.y + 4.5F;
               float floatValue3 = 124.0F;
               float floatValue4 = floatValue2 + 8.5F;
               float floatValue5 = 6.0F;
               int value2 = -15066598;
               int value3 = GuiColors.d(value2, value | 0xFF000000, 0.42F);
               int value4 = GuiColors.d(value2, value | 0xFF000000, 0.08F);
               RoundedRect roundedRect = RoundedRect.a(floatValue, floatValue2 - 0.75F, floatValue5 * 2.0F + 0.5F, 18.5F, floatValue5, value3);
               roundedRect.V(false);
               roundedRect.X(false);
               RoundedRect roundedRect2 = RoundedRect.a(floatValue + floatValue3 - floatValue5 * 2.0F - 0.75F, floatValue2 - 0.5F, floatValue5 * 2.0F + 0.5F, 18.5F, floatValue5, value4);
               roundedRect2.U(false);
               roundedRect2.W(false);
               task4.a(roundedRect);
               task4.a(roundedRect2);
               task2.a(GradientRect.a(floatValue + floatValue5, floatValue2, floatValue3 - floatValue5 * 2.0F, 17.0F, value3, value4, false));
               GuiUtil.c(font2, task6, "Enabled module", 7.0F, floatValue + 5.0F, floatValue4, -1);
               float floatValue6 = font2.a("Button", 6.5F) + 10.0F;
               float floatValue7 = floatValue + floatValue3 - 4.0F - floatValue6;
               task3.a(RoundedRect.a(floatValue7, floatValue4 - 5.5F, floatValue6, 11.0F, 3.0F, value | 0xFF000000));
               GuiUtil.c(font2, task6, "Button", 6.5F, floatValue7 + 5.0F, floatValue4, -1);
         }
      }

      task.render();
      task4.render();
      task2.render();
      task3.render();
      task5.render();
      task6.render();
   }

   private void Ck() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      String text = "No matches";
      GuiUtil.c(font, task, text, 7.0F, this.x() + 70.0F - font.a(text, 7.0F) / 2.0F, this.y() + 32.0F + 10.0F, -7566190);
      task.render();
   }

   private boolean a(ModuleSettingsPage.Row row) {
      SettingComponent settingComponent = row.Wp;
      return row.Ws && settingComponent.Bg() > 0.0F && settingComponent.y() <= this.y() + this.height() && settingComponent.y() + settingComponent.height() >= this.y() + 32.0F && this.Dd().sZ() > 0.01F;
   }

   private void g(Consumer<SettingComponent> consumer) {
      float floatValue = ScaledResolutionManager.getScaledResolution().getScaledHeight();
      boolean flag = ClickGuiState.RE;
      float floatValue2 = this.y() + 32.0F;
      float floatValue3 = this.y() + this.height();

      for (ModuleSettingsPage.Row row : this.Wk) {
         SettingComponent settingComponent = row.Wp;
         if (row.Ws && !(settingComponent.Bg() <= 0.0F) && !(settingComponent.y() > floatValue3) && !(settingComponent.y() + settingComponent.height() < floatValue2)) {
            float floatValue4 = ClickGuiState.RF;
            float floatValue5 = settingComponent.y() / floatValue * (floatValue4 - settingComponent.Bg() * floatValue4);
            if (!flag) {
               RenderTransform.X(settingComponent.Bg());
               RenderTransform.sI();
               RenderTransform.e(floatValue4, settingComponent.Bg() * floatValue4, 1.0F);
               RenderTransform.f(0.0F, floatValue5, 0.0F);
            }

            consumer.accept(settingComponent);
            if (!flag) {
               RenderTransform.sL();
               RenderTransform.sI();
               RenderTransform.e(floatValue4, floatValue4, 1.0F);
               RenderTransform.sJ();
            }
         }
      }
   }

   private int Cl() {
      int value = 0;

      for (Setting setting : this.Wj.getSettings()) {
         JsonObject jsonObject = this.Wj.zI().get(setting.getId());
         if (jsonObject != null && !jsonObject.equals(setting.toJson())) {
            value++;
         }
      }

      return value;
   }

   @Generated
   public SettingsSection Cm() {
      return this.Wj;
   }

   private static final class Row {
      private final SettingComponent Wp;
      private final String Wq;
      private final String Wr;
      private boolean Ws = true;

      private Row(SettingComponent settingComponent, String text, String text2) {
         this.Wp = settingComponent;
         this.Wq = text;
         this.Wr = text2;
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
