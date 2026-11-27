import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class SettingGroupWidget extends SettingComponent implements Expandable {
   private static final float Uc = 17.0F;
   private static final float Ud = 7.0F;
   private final Animation Ue = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final List<SettingComponent> Uf = new ArrayList<>();
   private final SettingGroup Ug;
   private boolean St;

   public SettingGroupWidget(Expandable expandable, SettingGroup settingGroup, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.Ug = settingGroup;
   }

   @Override
   public void init() {
      float floatValue = this.y() + 4.5F + 17.0F;

      for (Setting setting : this.Ug.getValue()) {
         if (!setting.isGrouped() || setting.getGroup() == this.Ug) {
            SettingComponent settingComponent = SettingWidgetFactory.a(this, setting, this.x(), floatValue, this.width());
            if (settingComponent != null) {
               settingComponent.setX(this.x() + 7.0F);
               settingComponent.setWidth(this.width() - 7.0F);
               this.Uf.add(settingComponent);
               floatValue += settingComponent.Bi();
            }
         }
      }

      super.init();
   }

   @Override
   public void renderShadow(int value, int value2) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue = scaledResolution.getScaledHeight();

      for (SettingComponent settingComponent : this.Uf) {
         if (settingComponent.Bg() > 0.0F || settingComponent.qL() && settingComponent.Bg() > 0.0F) {
            float floatValue2 = ClickGuiState.RF;
            float floatValue3 = settingComponent.y() / floatValue * (floatValue2 - settingComponent.Bg() * floatValue2);
            if (!this.isLowQuality()) {
               RenderTransform.X(settingComponent.Bg());
               RenderTransform.sI();
               RenderTransform.e(floatValue2, settingComponent.Bg() * floatValue2, 1.0F);
               RenderTransform.f(0.0F, floatValue3, 0.0F);
            }

            settingComponent.renderShadow(value, value2);
            if (!this.isLowQuality()) {
               RenderTransform.sL();
               RenderTransform.sI();
               RenderTransform.e(floatValue2, floatValue2, 1.0F);
               RenderTransform.sJ();
            }
         }
      }

      super.renderShadow(value, value2);
   }

   @Override
   public void renderHighlight(int value, int value2) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue = scaledResolution.getScaledHeight();
      this.AI();

      for (SettingComponent settingComponent : this.Uf) {
         if (settingComponent.Bg() > 0.0F || settingComponent.qL() && settingComponent.Bg() > 0.0F) {
            float floatValue2 = ClickGuiState.RF;
            float floatValue3 = settingComponent.y() / floatValue * (floatValue2 - settingComponent.Bg() * floatValue2);
            if (!this.isLowQuality()) {
               RenderTransform.X(settingComponent.Bg());
               RenderTransform.sI();
               RenderTransform.e(floatValue2, settingComponent.Bg() * floatValue2, 1.0F);
               RenderTransform.f(0.0F, floatValue3, 0.0F);
            }

            settingComponent.renderHighlight(value, value2);
            if (!this.isLowQuality()) {
               RenderTransform.sL();
               RenderTransform.sI();
               RenderTransform.e(floatValue2, floatValue2, 1.0F);
               RenderTransform.sJ();
            }
         }

         settingComponent.jy();
      }

      this.TW = 21.5F + this.AH();
      super.renderHighlight(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_SEMI_BOLD);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      float floatValue4 = this.Ue.EE();
      float floatValue5 = this.b(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F);
      this.a(task, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F, floatValue4, floatValue5);
      float floatValue6 = this.AH() - 2.5F;
      if (floatValue6 > 1.0F) {
         task.a(RoundedRect.a(floatValue + 0.5F, floatValue2 + 17.0F + 2.5F, 1.5F, floatValue6, 0.75F, GuiColors.a(this.getAccentColor(), floatValue4)));
      }

      this.a(floatValue + floatValue3 - 22.0F, floatValue2 + 5.5F, value, value2);
      this.b(task2, floatValue + floatValue3 - 7.0F, floatValue2 + 8.5F, 90.0F + 90.0F * floatValue4, this.p(floatValue4, floatValue5));
      font.c(task3, this.Ug.displayName(), 7.0F, floatValue + 7.0F, floatValue2 + 0.5F + 8.5F - font.b(this.Ug.displayName(), 7.0F) / 2.0F, this.a(-4934472, floatValue4, floatValue5));
      task.render();
      task3.render();
      GL11.glEnable(2881);
      task2.render();
      GL11.glDisable(2881);
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue7 = scaledResolution.getScaledHeight();
      this.AI();

      for (SettingComponent settingComponent : this.Uf) {
         if (settingComponent.Bg() > 0.0F || settingComponent.qL() && settingComponent.Bg() > 0.0F) {
            float floatValue8 = ClickGuiState.RF;
            float floatValue9 = settingComponent.y() / floatValue7 * (floatValue8 - settingComponent.Bg() * floatValue8);
            if (!this.isLowQuality()) {
               RenderTransform.X(settingComponent.Bg());
               RenderTransform.sI();
               RenderTransform.e(floatValue8, settingComponent.Bg() * floatValue8, 1.0F);
               RenderTransform.f(0.0F, floatValue9, 0.0F);
            }

            settingComponent.render(value, value2);
            if (!this.isLowQuality()) {
               RenderTransform.sL();
               RenderTransform.sI();
               RenderTransform.e(floatValue8, floatValue8, 1.0F);
               RenderTransform.sJ();
            }
         }
      }

      this.Ue.a(0.0F, 1.0F, this.St);
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      if (this.isInside(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F)) {
         this.Ue.cw(this.St ? 1.0F : 0.0F);
         this.St = !this.St;
      }

      if (this.St) {
         for (SettingComponent settingComponent : this.Uf) {
            if (settingComponent.qL()) {
               settingComponent.mouseClicked(value, value2, value3);
            }
         }
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      if (this.St) {
         for (SettingComponent settingComponent : this.Uf) {
            if (settingComponent.qL()) {
               settingComponent.mouseReleased(value, value2, value3);
            }
         }
      }

      super.mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      if (this.St) {
         for (SettingComponent settingComponent : this.Uf) {
            if (settingComponent.qL()) {
               settingComponent.keyTyped(character, value);
            }
         }
      }

      super.keyTyped(character, value);
   }

   @Override
   public boolean isExpanded() {
      return this.St && this.Bh();
   }

   @Override
   public boolean isCapturingInput() {
      return this.isExpanded() && this.Uf.stream().anyMatch(settingComponent -> settingComponent.qL() && settingComponent.isCapturingInput());
   }

   @Override
   public boolean qL() {
      return this.Ug.isVisible();
   }

   @Override
   public Setting AU() {
      return this.Ug;
   }

   private float AH() {
      float floatValue = 0.0F;

      for (SettingComponent settingComponent : this.Uf) {
         floatValue += settingComponent.height();
      }

      return Math.max(floatValue, 0.0F);
   }

   private void AI() {
      float floatValue = this.y() + 4.5F + 17.0F;

      for (SettingComponent settingComponent : this.Uf) {
         settingComponent.setX(this.x() + 7.0F);
         settingComponent.setWidth(this.width() - 7.0F);
         settingComponent.setY(floatValue);
         floatValue += settingComponent.height();
      }
   }
}
