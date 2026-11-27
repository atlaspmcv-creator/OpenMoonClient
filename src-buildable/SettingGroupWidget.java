import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class SettingGroupWidget extends SettingComponent implements Expandable {
   private static final float headerHeight = 17.0F;
   private static final float indentWidth = 7.0F;
   private final Animation expandAnimation = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final List<SettingComponent> children = new ArrayList<>();
   private final SettingGroup group;
   private boolean expanded;

   public SettingGroupWidget(Expandable expandable, SettingGroup settingGroup, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.group = settingGroup;
   }

   @Override
   public void init() {
      float floatValue = this.y() + 4.5F + 17.0F;

      for (Setting setting : this.group.getValue()) {
         if (!setting.isGrouped() || setting.getGroup() == this.group) {
            SettingComponent settingComponent = SettingWidgetFactory.create(this, setting, this.x(), floatValue, this.width());
            if (settingComponent != null) {
               settingComponent.setX(this.x() + 7.0F);
               settingComponent.setWidth(this.width() - 7.0F);
               this.children.add(settingComponent);
               floatValue += settingComponent.getPreferredHeight();
            }
         }
      }

      super.init();
   }

   @Override
   public void renderShadow(int value, int value2) {
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue = scaledResolution.getScaledHeight();

      for (SettingComponent settingComponent : this.children) {
         if (settingComponent.getExpandProgress() > 0.0F || settingComponent.isVisible() && settingComponent.getExpandProgress() > 0.0F) {
            float floatValue2 = ClickGuiState.RF;
            float floatValue3 = settingComponent.y() / floatValue * (floatValue2 - settingComponent.getExpandProgress() * floatValue2);
            if (!this.isLowQuality()) {
               RenderTransform.X(settingComponent.getExpandProgress());
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue2, settingComponent.getExpandProgress() * floatValue2, 1.0F);
               RenderTransform.setTranslate(0.0F, floatValue3, 0.0F);
            }

            settingComponent.renderShadow(value, value2);
            if (!this.isLowQuality()) {
               RenderTransform.resetAlpha();
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue2, floatValue2, 1.0F);
               RenderTransform.resetTranslate();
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

      for (SettingComponent settingComponent : this.children) {
         if (settingComponent.getExpandProgress() > 0.0F || settingComponent.isVisible() && settingComponent.getExpandProgress() > 0.0F) {
            float floatValue2 = ClickGuiState.RF;
            float floatValue3 = settingComponent.y() / floatValue * (floatValue2 - settingComponent.getExpandProgress() * floatValue2);
            if (!this.isLowQuality()) {
               RenderTransform.X(settingComponent.getExpandProgress());
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue2, settingComponent.getExpandProgress() * floatValue2, 1.0F);
               RenderTransform.setTranslate(0.0F, floatValue3, 0.0F);
            }

            settingComponent.renderHighlight(value, value2);
            if (!this.isLowQuality()) {
               RenderTransform.resetAlpha();
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue2, floatValue2, 1.0F);
               RenderTransform.resetTranslate();
            }
         }

         settingComponent.updateHeight();
      }

      this.TW = 21.5F + this.AH();
      super.renderHighlight(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.TRIANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      float floatValue4 = this.expandAnimation.EE();
      float floatValue5 = this.animateHover(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F);
      this.renderSelectionBackground(task, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F, floatValue4, floatValue5);
      float floatValue6 = this.AH() - 2.5F;
      if (floatValue6 > 1.0F) {
         task.addDrawCommand(RoundedRect.of(floatValue + 0.5F, floatValue2 + 17.0F + 2.5F, 1.5F, floatValue6, 0.75F, GuiColors.withAlpha(this.getAccentColor(), floatValue4)));
      }

      this.renderTooltipIcon(floatValue + floatValue3 - 22.0F, floatValue2 + 5.5F, value, value2);
      this.renderTriangle(task2, floatValue + floatValue3 - 7.0F, floatValue2 + 8.5F, 90.0F + 90.0F * floatValue4, this.getAccentBlendColor(floatValue4, floatValue5));
      font.drawText(task3, this.group.displayName(), 7.0F, floatValue + 7.0F, floatValue2 + 0.5F + 8.5F - font.getStringHeight(this.group.displayName(), 7.0F) / 2.0F, this.getHighlightColor(-4934472, floatValue4, floatValue5));
      task.render();
      task3.render();
      GL11.glEnable(2881);
      task2.render();
      GL11.glDisable(2881);
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      float floatValue7 = scaledResolution.getScaledHeight();
      this.AI();

      for (SettingComponent settingComponent : this.children) {
         if (settingComponent.getExpandProgress() > 0.0F || settingComponent.isVisible() && settingComponent.getExpandProgress() > 0.0F) {
            float floatValue8 = ClickGuiState.RF;
            float floatValue9 = settingComponent.y() / floatValue7 * (floatValue8 - settingComponent.getExpandProgress() * floatValue8);
            if (!this.isLowQuality()) {
               RenderTransform.X(settingComponent.getExpandProgress());
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue8, settingComponent.getExpandProgress() * floatValue8, 1.0F);
               RenderTransform.setTranslate(0.0F, floatValue9, 0.0F);
            }

            settingComponent.render(value, value2);
            if (!this.isLowQuality()) {
               RenderTransform.resetAlpha();
               RenderTransform.resetScale();
               RenderTransform.setScale(floatValue8, floatValue8, 1.0F);
               RenderTransform.resetTranslate();
            }
         }
      }

      this.expandAnimation.animateTo(0.0F, 1.0F, this.expanded);
      super.render(value, value2);
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      if (this.isInside(value, value2, floatValue - 0.5F, floatValue2, floatValue3 + 1.0F, 17.0F)) {
         this.expandAnimation.setValue(this.expanded ? 1.0F : 0.0F);
         this.expanded = !this.expanded;
      }

      if (this.expanded) {
         for (SettingComponent settingComponent : this.children) {
            if (settingComponent.isVisible()) {
               settingComponent.mouseClicked(value, value2, value3);
            }
         }
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      if (this.expanded) {
         for (SettingComponent settingComponent : this.children) {
            if (settingComponent.isVisible()) {
               settingComponent.mouseReleased(value, value2, value3);
            }
         }
      }

      super.mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      if (this.expanded) {
         for (SettingComponent settingComponent : this.children) {
            if (settingComponent.isVisible()) {
               settingComponent.keyTyped(character, value);
            }
         }
      }

      super.keyTyped(character, value);
   }

   @Override
   public boolean isExpanded() {
      return this.expanded && this.isExpanded();
   }

   @Override
   public boolean isCapturingInput() {
      return this.isExpanded() && this.children.stream().anyMatch(settingComponent -> settingComponent.isVisible() && settingComponent.isCapturingInput());
   }

   @Override
   public boolean isVisible() {
      return this.group.isVisible();
   }

   @Override
   public Setting AU() {
      return this.group;
   }

   private float AH() {
      float floatValue = 0.0F;

      for (SettingComponent settingComponent : this.children) {
         floatValue += settingComponent.height();
      }

      return Math.max(floatValue, 0.0F);
   }

   private void AI() {
      float floatValue = this.y() + 4.5F + 17.0F;

      for (SettingComponent settingComponent : this.children) {
         settingComponent.setX(this.x() + 7.0F);
         settingComponent.setWidth(this.width() - 7.0F);
         settingComponent.setY(floatValue);
         floatValue += settingComponent.height();
      }
   }
}
