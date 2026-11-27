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
      getScriptManager().reload();
   }

   @Override
   public SearchResult search(String text) {
      for (String text2 : List.of("scripts", "lua")) {
         if (text2.startsWith(text) || text.startsWith(text2)) {
            return new SearchResult("Scripts", this.icon(), this, false);
         }
      }

      for (Script script : getScriptManager().getScripts()) {
         if (script.name().toLowerCase(Locale.ROOT).contains(text)) {
            return new SearchResult("Scripts", this.icon(), this, true);
         }
      }

      return null;
   }

   @Override
   protected Panel.HeaderBadge BH() {
      int value = getScriptManager().getScriptMap().size();
      long longValue = this.getLoadedCount();
      return new Panel.HeaderBadge(null, longValue + "/" + value, 486539263, longValue > 0L ? -4934472 : -7566190, false);
   }

   @Override
   protected List<Script> BI() {
      return getScriptManager().getScripts();
   }

   protected String getRowLabel(Script script) {
      return script.name();
   }

   protected ListPage.RowState getRowState(Script script) {
      if (script.getError() != null) {
         return ListPage.RowState.DANGER;
      } else {
         return script.isEnabled() ? ListPage.RowState.ON : ListPage.RowState.NONE;
      }
   }

   protected ListPage.Badge getRowBadge(Script script) {
      if (script.getError() != null) {
         return new ListPage.Badge("Error", GuiColors.withAlpha(-1750963, 0.25F), -27246);
      } else if (script.isEnabled()) {
         int value = script.getModules().size();
         return new ListPage.Badge(value + (value == 1 ? " module" : " modules"), 1073741824, -4934472);
      } else {
         return null;
      }
   }

   protected String getActionLabel(Script script) {
      return script.isEnabled() ? "Click to unload" : "Click to load";
   }

   protected String getContextLabel(Script script) {
      return "Right-click for more";
   }

   protected float getRowExpansionHeight(Script script) {
      float floatValue = 40.0F;
      List list = this.getErrorLines(script);
      if (!list.isEmpty()) {
         floatValue += list.size() * 9.0F + 8.0F + 4.0F;
      }

      return floatValue;
   }

   protected void renderExpandedContent(Script script, float floatValue, float floatValue2, float floatValue3, int value, int value2, int value3, StencilUniforms stencilUniforms) {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      task.addUniformBinder(stencilUniforms);
      task2.addUniformBinder(stencilUniforms);
      String text = script.getError() != null ? "Failed" : (script.isEnabled() ? "Loaded" : "Not loaded");
      String text2 = font.trimToWidth(script.name() + ".lua  ·  " + text, 124, 6.75F, false);
      GuiUtil.drawText(font, task2, text2, 6.75F, floatValue, floatValue2 + 10.0F, -7566190);
      float floatValue4 = floatValue2 + 19.0F;
      List list = this.getErrorLines(script);
      if (!list.isEmpty()) {
         float floatValue5 = list.size() * 9.0F + 8.0F;
         task.addDrawCommand(RoundedRect.of(floatValue, floatValue4, 124.0F, floatValue5, 5.0F, 652560461));

         for (int value4 = 0; value4 < list.size(); value4++) {
            GuiUtil.drawText(font, task2, (String)list.get(value4), 6.75F, floatValue + 4.0F, floatValue4 + 4.0F + 9.0F * value4 + 4.5F, -27246);
         }

         if (this.isInside(value, value2, floatValue, floatValue4, 124.0F, floatValue5)) {
            List list2 = GuiUtil.wrapText(font, script.getError(), 6.75F, 240.0F, 3);
            this.setPendingTooltip(script.getError(), String.join(" ", list2), "Fix the script and reload it");
         }
      }

      task.render();
      task2.render();
      this.layoutButtons(script, floatValue, floatValue2);
      Button button = this.getActionButtons(script)[0];
      Button button2 = this.getActionButtons(script)[1];

      for (Button button3 : new Button[]{button, button2}) {
         if (this.isButtonInView(button3, floatValue2, floatValue3)) {
            button3.render(value, value2, value3);
         }
      }

      if (button.L(value, value2) && button.isEnabled()) {
         this.setPendingTooltip(button, "Reload from disk", null);
      } else if (button2.L(value, value2)) {
         this.setPendingTooltip(button2, "Open " + script.name() + ".lua", null);
      }
   }

   protected void layoutButtons(Script script, float floatValue, float floatValue2) {
      float floatValue3 = floatValue2 + 19.0F;
      List list = this.getErrorLines(script);
      if (!list.isEmpty()) {
         floatValue3 += list.size() * 9.0F + 8.0F + 4.0F;
      }

      Button[] buttonArray = this.getActionButtons(script);
      buttonArray[0].setEnabled(script.isEnabled() || script.getError() != null);
      buttonArray[0].setBounds(floatValue, floatValue3, 60.0F, 16.0F);
      buttonArray[1].setBounds(floatValue + 64.0F, floatValue3, 60.0F, 16.0F);
   }

   protected void onRowContentClick(Script script, int value, int value2, int value3) {
      Button[] buttonArray = this.getActionButtons(script);
      if (buttonArray[0].isClicked(value, value2, value3)) {
         this.reloadScript(script);
      } else if (buttonArray[1].isClicked(value, value2, value3)) {
         GuiUtil.openFile(getScriptManager().getScriptFile(script));
      }
   }

   protected void onRowEnterPress(Script script) {
      this.toggleScript(script);
   }

   protected void onRowLeftClick(Script script) {
      this.toggleScript(script);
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
      GuiUtil.openFile(getScriptManager().getDirectory());
   }

   @Override
   protected void BM() {
      getScriptManager().reload();
   }

   @Override
   protected Button BT() {
      this.VY.setEnabled(this.getLoadedCount() > 0L);
      return this.VY;
   }

   @Override
   protected void BU() {
      int value = 0;
      int value2 = 0;

      for (Script script : getScriptManager().getScripts()) {
         if (script.isEnabled()) {
            getScriptManager().reloadScript(script);
            if (script.getError() != null) {
               value2++;
            } else {
               value++;
            }
         }
      }

      if (value2 > 0) {
         GuiUtil.notify("Scripts", value2 + (value2 == 1 ? " script" : " scripts") + " failed to reload", NotificationType.ERROR);
      } else {
         GuiUtil.notify("Scripts", "Reloaded " + value + (value == 1 ? " script" : " scripts"), NotificationType.SUCCESS);
      }
   }

   @Override
   protected String BV() {
      return "Reload every loaded script from disk";
   }

   private void toggleScript(Script script) {
      if (script.isEnabled()) {
         getScriptManager().disableScript(script);
         GuiUtil.notify("Scripts", "Unloaded " + script.name(), NotificationType.SUCCESS);
      } else {
         getScriptManager().enableScript(script);
         if (script.getError() != null) {
            GuiUtil.notify("Scripts", script.name() + " failed to load", NotificationType.ERROR);
         } else {
            GuiUtil.notify("Scripts", "Loaded " + script.name(), NotificationType.SUCCESS);
         }
      }
   }

   private void reloadScript(Script script) {
      if (script.isEnabled()) {
         getScriptManager().reloadScript(script);
      } else {
         getScriptManager().enableScript(script);
      }

      if (script.getError() != null) {
         GuiUtil.notify("Scripts", script.name() + " failed to reload", NotificationType.ERROR);
      } else {
         GuiUtil.notify("Scripts", "Reloaded " + script.name(), NotificationType.SUCCESS);
      }
   }

   private List<String> getErrorLines(Script script) {
      if (script.getError() == null) {
         return List.of();
      }

      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      return GuiUtil.wrapText(font, script.getError(), 6.75F, 116.0F, 6);
   }

   private Button[] getActionButtons(Script script) {
      return this.VZ
         .computeIfAbsent(
            script.name(), text -> new Button[]{new Button("Reload", "\ue042", Button.Style.SECONDARY), new Button("Open", "\ue89e", Button.Style.SECONDARY)}
         );
   }

   private long getLoadedCount() {
      return getScriptManager().getScriptMap().values().stream().filter(Script::isEnabled).count();
   }

   private static ScriptManager getScriptManager() {
      return MoonClient.getInstance().getScriptManager();
   }
}
