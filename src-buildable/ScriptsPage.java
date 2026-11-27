import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ScriptsPage extends ListPage<Script> {
   private static final float VW = 9.0F;
   private static final int VX = 6;
   private final Button VY = new Button("Reload all", null, Button.Style.GHOST);
   private final Map<String, Button[]> VZ = new HashMap<>();

   public ScriptsPage(PageManager pageManager) {
      super(pageManager, "Scripts", "\ue86f", "Load, unload and reload Lua scripts");
   }

   @Override
   public void BB() {
      Ce().cz();
   }

   @Override
   public SearchResult bR(String text) {
      for (String text2 : List.of("scripts", "lua")) {
         if (text2.startsWith(text) || text.startsWith(text2)) {
            return new SearchResult("Scripts", this.icon(), this, false);
         }
      }

      for (Script script : Ce().yj()) {
         if (script.name().toLowerCase(Locale.ROOT).contains(text)) {
            return new SearchResult("Scripts", this.icon(), this, true);
         }
      }

      return null;
   }

   @Override
   protected Panel.HeaderBadge BH() {
      int value = Ce().ym().size();
      long longValue = this.Cd();
      return new Panel.HeaderBadge(null, longValue + "/" + value, 486539263, longValue > 0L ? -4934472 : -7566190, false);
   }

   @Override
   protected List<Script> BI() {
      return Ce().yj();
   }

   protected String m(Script script) {
      return script.name();
   }

   protected ListPage.RowState l(Script script) {
      if (script.xU() != null) {
         return ListPage.RowState.DANGER;
      } else {
         return script.pG() ? ListPage.RowState.ON : ListPage.RowState.NONE;
      }
   }

   protected ListPage.Badge k(Script script) {
      if (script.xU() != null) {
         return new ListPage.Badge("Error", GuiColors.a(-1750963, 0.25F), -27246);
      } else if (script.pG()) {
         int value = script.xS().size();
         return new ListPage.Badge(value + (value == 1 ? " module" : " modules"), 1073741824, -4934472);
      } else {
         return null;
      }
   }

   protected String f(Script script) {
      return script.pG() ? "Click to unload" : "Click to load";
   }

   protected String e(Script script) {
      return "Right-click for more";
   }

   protected float j(Script script) {
      float floatValue = 40.0F;
      List list = this.u(script);
      if (!list.isEmpty()) {
         floatValue += list.size() * 9.0F + 8.0F + 4.0F;
      }

      return floatValue;
   }

   protected void a(Script script, float floatValue, float floatValue2, float floatValue3, int value, int value2, int value3, StencilUniforms stencilUniforms) {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      task.a(stencilUniforms);
      task2.a(stencilUniforms);
      String text = script.xU() != null ? "Failed" : (script.pG() ? "Loaded" : "Not loaded");
      String text2 = font.a(script.name() + ".lua  ·  " + text, 124, 6.75F, false);
      GuiUtil.c(font, task2, text2, 6.75F, floatValue, floatValue2 + 10.0F, -7566190);
      float floatValue4 = floatValue2 + 19.0F;
      List list = this.u(script);
      if (!list.isEmpty()) {
         float floatValue5 = list.size() * 9.0F + 8.0F;
         task.a(RoundedRect.a(floatValue, floatValue4, 124.0F, floatValue5, 5.0F, 652560461));

         for (int value4 = 0; value4 < list.size(); value4++) {
            GuiUtil.c(font, task2, (String)list.get(value4), 6.75F, floatValue + 4.0F, floatValue4 + 4.0F + 9.0F * value4 + 4.5F, -27246);
         }

         if (this.a(value, value2, floatValue, floatValue4, 124.0F, floatValue5)) {
            List list2 = GuiUtil.a(font, script.xU(), 6.75F, 240.0F, 3);
            this.a(script.xU(), String.join(" ", list2), "Fix the script and reload it");
         }
      }

      task.render();
      task2.render();
      this.a(script, floatValue, floatValue2);
      Button button = this.v(script)[0];
      Button button2 = this.v(script)[1];

      for (Button button3 : new Button[]{button, button2}) {
         if (this.a(button3, floatValue2, floatValue3)) {
            button3.a(value, value2, value3);
         }
      }

      if (button.L(value, value2) && button.pG()) {
         this.a(button, "Reload from disk", null);
      } else if (button2.L(value, value2)) {
         this.a(button2, "Open " + script.name() + ".lua", null);
      }
   }

   protected void a(Script script, float floatValue, float floatValue2) {
      float floatValue3 = floatValue2 + 19.0F;
      List list = this.u(script);
      if (!list.isEmpty()) {
         floatValue3 += list.size() * 9.0F + 8.0F + 4.0F;
      }

      Button[] buttonArray = this.v(script);
      buttonArray[0].av(script.pG() || script.xU() != null);
      buttonArray[0].f(floatValue, floatValue3, 60.0F, 16.0F);
      buttonArray[1].f(floatValue + 64.0F, floatValue3, 60.0F, 16.0F);
   }

   protected void a(Script script, int value, int value2, int value3) {
      Button[] buttonArray = this.v(script);
      if (buttonArray[0].p(value, value2, value3)) {
         this.t(script);
      } else if (buttonArray[1].p(value, value2, value3)) {
         GuiUtil.k(Ce().d(script));
      }
   }

   protected void h(Script script) {
      this.s(script);
   }

   protected void i(Script script) {
      this.s(script);
   }

   @Override
   protected String BJ() {
      return "No scripts found";
   }

   @Override
   protected String BK() {
      return "Drop .lua files into the folder";
   }

   @Override
   protected void BL() {
      GuiUtil.k(Ce().cD());
   }

   @Override
   protected void BM() {
      Ce().cz();
   }

   @Override
   protected Button BT() {
      this.VY.av(this.Cd() > 0L);
      return this.VY;
   }

   @Override
   protected void BU() {
      int value = 0;
      int value2 = 0;

      for (Script script : Ce().yj()) {
         if (script.pG()) {
            Ce().g(script);
            if (script.xU() != null) {
               value2++;
            } else {
               value++;
            }
         }
      }

      if (value2 > 0) {
         GuiUtil.a("Scripts", value2 + (value2 == 1 ? " script" : " scripts") + " failed to reload", NotificationType.ERROR);
      } else {
         GuiUtil.a("Scripts", "Reloaded " + value + (value == 1 ? " script" : " scripts"), NotificationType.SUCCESS);
      }
   }

   @Override
   protected String BV() {
      return "Reload every loaded script from disk";
   }

   private void s(Script script) {
      if (script.pG()) {
         Ce().f(script);
         GuiUtil.a("Scripts", "Unloaded " + script.name(), NotificationType.SUCCESS);
      } else {
         Ce().e(script);
         if (script.xU() != null) {
            GuiUtil.a("Scripts", script.name() + " failed to load", NotificationType.ERROR);
         } else {
            GuiUtil.a("Scripts", "Loaded " + script.name(), NotificationType.SUCCESS);
         }
      }
   }

   private void t(Script script) {
      if (script.pG()) {
         Ce().g(script);
      } else {
         Ce().e(script);
      }

      if (script.xU() != null) {
         GuiUtil.a("Scripts", script.name() + " failed to reload", NotificationType.ERROR);
      } else {
         GuiUtil.a("Scripts", "Reloaded " + script.name(), NotificationType.SUCCESS);
      }
   }

   private List<String> u(Script script) {
      if (script.xU() == null) {
         return List.of();
      }

      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      return GuiUtil.a(font, script.xU(), 6.75F, 116.0F, 6);
   }

   private Button[] v(Script script) {
      return this.VZ
         .computeIfAbsent(
            script.name(), text -> new Button[]{new Button("Reload", "\ue042", Button.Style.SECONDARY), new Button("Open", "\ue89e", Button.Style.SECONDARY)}
         );
   }

   private long Cd() {
      return Ce().ym().values().stream().filter(Script::pG).count();
   }

   private static ScriptManager Ce() {
      return MoonClient.getInstance().getScriptManager();
   }
}
