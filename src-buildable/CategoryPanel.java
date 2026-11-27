import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class CategoryPanel extends Panel {
   private static final float XA = 20.0F;
   private final List<ModuleButton> XB = new ArrayList<>();
   private final ModuleCategory XC;
   private boolean XD;
   private String XE = "";

   public CategoryPanel(ModuleCategory moduleCategory, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.XC = moduleCategory;
      this.CH();
   }

   public void CG() {
      this.CH();
      this.setSearchQuery(ClickGuiState.RI);
   }

   private void CH() {
      this.XB.clear();
      float floatValue = this.y() + 28.0F;

      for (Module module : MoonClient.getInstance().getModuleManager().getByCategory(this.XC)) {
         ModuleButton moduleButton = new ModuleButton(this, module, this.x(), floatValue, this.width(), 23.0F);
         moduleButton.init();
         this.XB.add(moduleButton);
         floatValue += 23.0F;
      }

      this.CO();
      this.CT();
   }

   @Override
   protected String icon() {
      return this.XC.iconCode();
   }

   @Override
   protected String title() {
      return this.XC.fancyName();
   }

   @Override
   protected Panel.HeaderBadge BH() {
      long longValue = this.XB.stream().filter(moduleButton -> moduleButton.module().isEnabled()).count();
      return new Panel.HeaderBadge(null, longValue + "/" + this.XB.size(), 486539263, longValue > 0L ? -6052957 : -9539986, false);
   }

   @Override
   protected float BX() {
      return this.CI();
   }

   @Override
   protected void layoutChildren(float floatValue) {
      this.repositionButtons(floatValue);
   }

   @Override
   protected void z(int value, int value2) {
      for (ModuleButton moduleButton : this.XB) {
         moduleButton.renderShadow(value, value2);
      }
   }

   @Override
   protected void B(int value, int value2) {
      for (ModuleButton moduleButton : this.XB) {
         moduleButton.renderHighlight(value, value2);
      }
   }

   @Override
   protected void y(int value, int value2) {
      for (ModuleButton moduleButton : this.XB) {
         moduleButton.render(value, value2);
      }

      if (this.XD) {
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
         RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
         String text = "No matches";
         font.drawText(task, text, 7.0F, this.x() + this.width() / 2.0F - font.getStringWidth(text, 7.0F) / 2.0F, this.y() + 32.0F + 10.0F - font.getStringHeight(text, 7.0F) / 2.0F, -9539986);
         task.render();
      }
   }

   @Override
   protected void onContentClicked(int value, int value2, int value3) {
      for (ModuleButton moduleButton : this.XB) {
         moduleButton.mouseClicked(value, value2, value3);
      }
   }

   @Override
   protected void onContentReleased(int value, int value2, int value3) {
      for (ModuleButton moduleButton : this.XB) {
         moduleButton.mouseReleased(value, value2, value3);
      }
   }

   @Override
   protected void onContentKeyTyped(char character, int value) {
      for (ModuleButton moduleButton : this.XB) {
         moduleButton.keyTyped(character, value);
      }
   }

   @Override
   protected boolean BY() {
      return this.XB.stream().anyMatch(ModuleButton::isCapturingInput);
   }

   public void setSearchQuery(String text) {
      int value = 0;

      for (ModuleButton moduleButton : this.XB) {
         if (moduleButton.matchesSearch(text)) {
            value++;
         }
      }

      this.XD = !text.isEmpty() && value == 0;
      if (!text.equals(this.XE)) {
         this.XE = text;
         this.CO();
      }
   }

   public boolean AR() {
      return this.XB.stream().anyMatch(ModuleButton::AR);
   }

   private float CI() {
      if (this.XD) {
         return 20.0F;
      }

      float floatValue = this.XB.size() > 0 ? 1.0F : 0.0F;

      for (ModuleButton moduleButton : this.XB) {
         floatValue += moduleButton.height();
      }

      return floatValue;
   }

   private void repositionButtons(float floatValue) {
      float floatValue2 = floatValue;

      for (ModuleButton moduleButton : this.XB) {
         moduleButton.setX(this.x());
         moduleButton.setY(floatValue2);
         floatValue2 += moduleButton.height();
      }
   }

   @Generated
   public List<ModuleButton> getButtons() {
      return this.XB;
   }

   @Generated
   public ModuleCategory getCategory() {
      return this.XC;
   }

   @Generated
   public boolean CJ() {
      return this.XD;
   }

   @Generated
   public String CK() {
      return this.XE;
   }
}
