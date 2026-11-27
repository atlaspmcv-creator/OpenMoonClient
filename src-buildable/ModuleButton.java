import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.d;
import org.lwjgl.opengl.GL11;

public class ModuleButton extends ClickGuiElement implements Expandable {
   public static final float headerHeight = 23.0F;
   private static final float nameFontSize = 8.25F;
   private static final float keyFontSize = 5.75F;
   private static final long tooltipDelay = 450L;
   private final Animation toggleAnimation = new Animation(200L, Easing.EASE_IN_OUT_CUBIC);
   private final Animation expandAnimation = new Animation(150L, Easing.EASE_IN_SINE_OUT);
   private final SmoothAnimation hoverAnimation = new SmoothAnimation();
   private final List<SettingComponent> settingComponents = new ArrayList<>();
   private final CategoryPanel categoryPanel;
   private final Module boundModule;
   private boolean enabled;
   private boolean expanded;
   private boolean arrowExpanded;
   private boolean tooltipVisible;
   private ModuleTooltip tooltip;
   private long hoverStart;
   private boolean capturingKey;
   private boolean filteredOut;

   public ModuleButton(CategoryPanel categoryPanel, Module module2, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(floatValue, floatValue2, floatValue3, floatValue4);
      this.categoryPanel = categoryPanel;
      this.boundModule = module2;
      this.toggleAnimation.EH();
      this.expandAnimation.EH();
   }

   @Override
   public void init() {
      float floatValue = this.y() + 23.0F;
      boolean flag = this.settingComponents.stream().anyMatch(settingComponent -> "hide-in-arraylist".equals(settingComponent.AU().getId()));
      if (!flag) {
         BooleanSetting booleanSetting = BooleanSetting.builder("hide-in-arraylist")
            .defaultValue("Hide in ArrayList", this.module().isHidden())
            .tooltip("Hide from the ArrayList")
            .onChange((booleanValue, booleanValue2) -> this.module().setHidden(booleanValue2))
            .build();
         SettingComponent settingComponent2 = SettingWidgetFactory.create(this, booleanSetting, this.x(), floatValue, this.width());
         if (settingComponent2 != null) {
            this.settingComponents.add(settingComponent2);
            floatValue += settingComponent2.getPreferredHeight();
         }
      }

      for (Setting setting : this.module().getSettings()) {
         if (!setting.isGrouped()) {
            SettingComponent settingComponent3 = SettingWidgetFactory.create(this, setting, this.x(), floatValue, this.width());
            if (settingComponent3 != null) {
               this.settingComponents.add(settingComponent3);
               floatValue += settingComponent3.getPreferredHeight();
            }
         }
      }

      this.tooltip = new ModuleTooltip(this);
      this.toggleAnimation.EH();
      super.init();
   }

   @Override
   public void renderShadow(int value, int value2) {
      if (!this.filteredOut) {
         float floatValue = this.toggleAnimation.EE();
         String text = this.boundModule.fancyName();
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
         RenderTask task = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
         font.drawText(task, text, 8.25F, this.getTextX(floatValue), TextUtil.centerY(font, 8.25F, this.y() + 11.5F), GuiColors.withAlpha(-16777216, floatValue * 0.5F));
         task.render();
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue2 = scaledResolution.getScaledHeight();

         for (SettingComponent settingComponent : this.settingComponents) {
            if (settingComponent.getExpandProgress() > 0.0F || settingComponent.isVisible() && settingComponent.getExpandProgress() > 0.0F) {
               float floatValue3 = ClickGuiState.RF;
               float floatValue4 = settingComponent.y() / floatValue2 * (floatValue3 - settingComponent.getExpandProgress() * floatValue3);
               if (!this.isLowQuality()) {
                  RenderTransform.X(settingComponent.getExpandProgress());
                  RenderTransform.resetScale();
                  RenderTransform.setScale(floatValue3, settingComponent.getExpandProgress() * floatValue3, 1.0F);
                  RenderTransform.setTranslate(0.0F, floatValue4, 0.0F);
               }

               settingComponent.renderShadow(value, value2);
               if (!this.isLowQuality()) {
                  RenderTransform.resetAlpha();
                  RenderTransform.resetScale();
                  RenderTransform.setScale(floatValue3, floatValue3, 1.0F);
                  RenderTransform.resetTranslate();
               }
            }
         }

         super.renderShadow(value, value2);
      }
   }

   @Override
   public void renderHighlight(int value, int value2) {
      if (this.filteredOut) {
         this.setHeight(0.0F);
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue = scaledResolution.getScaledHeight();
         this.AI();

         for (SettingComponent settingComponent : this.settingComponents) {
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

         this.setHeight(23.0F + this.AH());
         super.renderHighlight(value, value2);
      }
   }

   @Override
   public void render(int value, int value2) {
      if (this.filteredOut) {
         this.tooltipVisible = false;
         this.hoverStart = 0L;
      } else {
         String text = this.boundModule.fancyName();
         Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
         Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_SEMI_BOLD);
         float floatValue = this.toggleAnimation.EE();
         int value3 = this.getAccentColor();
         RenderTask task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
         RenderTask task2 = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
         RenderTask task4 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
         boolean flag = this.isInside(value, value2, this.x(), this.y(), this.width(), 23.0F) && this.categoryPanel.J(value, value2);
         this.hoverAnimation.update(!flag && !this.capturingKey ? 0.0F : 1.0F, 0.35F);
         float floatValue2 = this.hoverAnimation.getValue();
         if (this.height() > 23.5F) {
            task.addDrawCommand(Rect.create(this.x(), this.y() + 23.0F, this.width(), this.height() - 23.0F, 704643072));
         }

         if (floatValue > 0.01F) {
            RenderTask task5 = RenderTask.builder().shader(ShaderType.GRADIENT).build();
            task5.addDrawCommand(GradientRect.of(this.x(), this.y(), this.width(), 23.0F, GuiColors.withAlpha(value3, 0.42F * floatValue), GuiColors.withAlpha(value3, 0.08F * floatValue), false));
            task.render();
            task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
            task5.render();
         }

         task.addDrawCommand(Rect.create(this.x(), this.y(), this.width(), 23.0F, GuiColors.withAlpha(-1, 0.06F * floatValue2)));
         int value4 = GuiColors.lerpColor(-6052957, -1, Math.max(floatValue, floatValue2 * 0.6F));
         font.drawText(task3, text, 8.25F, this.getTextX(floatValue), TextUtil.centerY(font, 8.25F, this.y() + 11.5F), value4);
         long longValue = System.currentTimeMillis();
         if (!flag || this.capturingKey) {
            this.hoverStart = 0L;
         } else if (this.hoverStart == 0L) {
            this.hoverStart = longValue;
         }

         this.tooltipVisible = this.hoverStart != 0L && longValue - this.hoverStart >= 450L;
         if (this.tooltipVisible) {
            this.getClickGui().getClickGuiScreen().setTooltipRequest(new TooltipRequest(this.tooltip, value, value2));
         }

         boolean flag2 = this.settingComponents.stream().anyMatch(SettingComponent::isVisible);
         float floatValue3 = flag2 ? 19.0F : 8.0F;
         String text2 = this.capturingKey ? "Press a key..." : this.AG();
         if (!text2.isEmpty()) {
            float floatValue4 = font2.getStringWidth(text2, 5.75F);
            float floatValue5 = 11.0F;
            float floatValue6 = floatValue4 + 8.0F;
            float floatValue7 = this.x() + this.width() - floatValue3 - floatValue6;
            float floatValue8 = this.y() + 11.5F - floatValue5 / 2.0F;
            int value5 = this.capturingKey ? GuiColors.withAlpha(value3, 0.35F + 0.15F * (float)Math.sin(longValue / 150.0)) : 1073741824;
            task2.addDrawCommand(RoundedRect.of(floatValue7, floatValue8, floatValue6, floatValue5, 3.0F, value5));
            font2.drawText(task4, text2, 5.75F, floatValue7 + 4.0F, TextUtil.centerY(font2, 5.75F, floatValue8 + floatValue5 / 2.0F), this.capturingKey ? -1 : GuiColors.withAlpha(-2039584, 0.85F));
         }

         task.render();
         task2.render();
         task3.render();
         task4.render();
         if (flag2) {
            float floatValue9 = 5.0F;
            float floatValue10 = -90.0F * this.expandAnimation.EE();
            RenderTask task6 = RenderTask.builder().shader(ShaderType.TRIANGLE).build();
            org.lwjgl.util.vector.k k = new org.lwjgl.util.vector.k(this.x() + this.width() - 10.5F, this.y() + 11.5F);
            org.lwjgl.util.vector.k k2 = new org.lwjgl.util.vector.k(k.x + floatValue9 / 2.0F, k.y + floatValue9 / 2.0F);
            org.lwjgl.util.vector.k k3 = new org.lwjgl.util.vector.k(k.x - floatValue9 / 2.0F, k.y + floatValue9 / 2.0F);
            org.lwjgl.util.vector.k k4 = new org.lwjgl.util.vector.k(k.x, k.y - floatValue9 / 2.0F);
            org.lwjgl.util.vector.k k5 = this.rotateAround(k, k4, 180.0F + floatValue10);
            org.lwjgl.util.vector.k k6 = this.rotateAround(k, k3, 180.0F + floatValue10);
            org.lwjgl.util.vector.k k7 = this.rotateAround(k, k2, 180.0F + floatValue10);
            float floatValue11 = 0.35F + 0.65F * Math.max(Math.max(floatValue2, this.expandAnimation.EE()), floatValue);
            task6.addDrawCommand(Triangle.create(k5.x, k5.y, k6.x, k6.y, k7.x, k7.y, GuiColors.withAlpha(-1, floatValue11)));
            GL11.glEnable(2881);
            task6.render();
            GL11.glDisable(2881);
         }

         if (this.boundModule.isEnabled() != this.enabled) {
            this.toggleAnimation.setValue(this.enabled ? 1.0F : 0.0F);
            this.enabled = this.boundModule.isEnabled();
         }

         this.toggleAnimation.animateTo(0.0F, 1.0F, this.enabled);
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         float floatValue12 = scaledResolution.getScaledHeight();
         this.AI();

         for (SettingComponent settingComponent : this.settingComponents) {
            if (settingComponent.getExpandProgress() > 0.0F || settingComponent.isVisible() && settingComponent.getExpandProgress() > 0.0F) {
               float floatValue13 = ClickGuiState.RF;
               float floatValue14 = settingComponent.y() / floatValue12 * (floatValue13 - settingComponent.getExpandProgress() * floatValue13);
               if (!this.isLowQuality()) {
                  RenderTransform.X(settingComponent.getExpandProgress());
                  RenderTransform.resetScale();
                  RenderTransform.setScale(floatValue13, settingComponent.getExpandProgress() * floatValue13, 1.0F);
                  RenderTransform.setTranslate(0.0F, floatValue14, 0.0F);
               }

               settingComponent.render(value, value2);
               if (!this.isLowQuality()) {
                  RenderTransform.resetAlpha();
                  RenderTransform.resetScale();
                  RenderTransform.setScale(floatValue13, floatValue13, 1.0F);
                  RenderTransform.resetTranslate();
               }
            }
         }

         if (this.arrowExpanded != (this.expanded && flag2)) {
            this.expandAnimation.setValue(this.expanded && flag2 ? 1.0F : 0.0F);
            this.arrowExpanded = this.expanded && flag2;
         }

         this.expandAnimation.animateTo(0.0F, 1.0F, this.expanded && flag2);
         super.render(value, value2);
      }
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      if (!this.filteredOut) {
         boolean flag = this.isInside(value, value2, this.x(), this.y(), this.width(), 23.0F);
         if (this.capturingKey) {
            this.capturingKey = false;
            if (value3 >= 3) {
               this.boundModule.setKey(value3);
               this.boundModule.setInputSource(InputSource.MOUSE);
               return;
            }

            if (flag) {
               return;
            }
         }

         if (flag) {
            switch (value3) {
               case 0:
                  if (this.boundModule.getClass() != ClickGUI.class) {
                     this.boundModule.toggle();
                  }
                  break;
               case 1:
                  this.expanded = !this.expanded;
                  break;
               case 2:
                  this.capturingKey = true;
            }
         }

         if (this.expanded) {
            for (SettingComponent settingComponent : this.settingComponents) {
               if (settingComponent.isVisible()) {
                  settingComponent.mouseClicked(value, value2, value3);
               }
            }
         }

         super.mouseClicked(value, value2, value3);
      }
   }

   @Override
   public void mouseReleased(int value, int value2, int value3) {
      if (this.expanded) {
         for (SettingComponent settingComponent : this.settingComponents) {
            if (settingComponent.isVisible()) {
               settingComponent.mouseReleased(value, value2, value3);
            }
         }
      }

      super.mouseReleased(value, value2, value3);
   }

   @Override
   public void keyTyped(char character, int value) {
      if (this.capturingKey) {
         this.capturingKey = false;
         if (value == 211 || value == 14) {
            this.boundModule.setKey(Integer.MIN_VALUE);
            this.boundModule.setInputSource(InputSource.KEYBOARD);
         } else if (value > 0 && value != 1) {
            this.boundModule.setKey(value);
            this.boundModule.setInputSource(InputSource.KEYBOARD);
         }
      } else {
         if (this.expanded) {
            for (SettingComponent settingComponent : this.settingComponents) {
               if (settingComponent.isVisible()) {
                  settingComponent.keyTyped(character, value);
               }
            }
         }

         super.keyTyped(character, value);
      }
   }

   @Override
   public boolean isCapturingInput() {
      return this.capturingKey ? true : this.expanded && this.settingComponents.stream().anyMatch(settingComponent -> settingComponent.isVisible() && settingComponent.isCapturingInput());
   }

   public boolean matchesSearch(String text) {
      boolean flag = text.isEmpty() || this.boundModule.fancyName().toLowerCase().contains(text) || this.boundModule.name().toLowerCase().contains(text);
      this.filteredOut = !flag;
      if (this.filteredOut) {
         this.capturingKey = false;
         this.setHeight(0.0F);
      }

      return flag;
   }

   @Override
   public boolean isExpanded() {
      return this.expanded;
   }

   private String AG() {
      int value = this.boundModule.getKey();
      if (value == Integer.MIN_VALUE) {
         return "";
      }

      if (this.boundModule.getInputSource() == InputSource.MOUSE) {
         return "MB" + (value + 1);
      }

      String text = d.kS(value);
      return text != null && !text.equals("NONE") ? text : "";
   }

   private float getTextX(float floatValue) {
      return this.x() + 8.0F;
   }

   private float AH() {
      float floatValue = 0.0F;

      for (SettingComponent settingComponent : this.settingComponents) {
         floatValue += settingComponent.height();
      }

      return floatValue + 5.0F * this.expandAnimation.EE();
   }

   private void AI() {
      float floatValue = this.y() + 23.0F;

      for (SettingComponent settingComponent : this.settingComponents) {
         settingComponent.setX(this.x());
         settingComponent.setY(floatValue);
         floatValue += settingComponent.height();
      }
   }

   private org.lwjgl.util.vector.k rotateAround(org.lwjgl.util.vector.k k, org.lwjgl.util.vector.k k2, float floatValue) {
      double doubleValue = Math.toRadians(floatValue);
      float floatValue2 = (float)Math.cos(doubleValue);
      float floatValue3 = (float)Math.sin(doubleValue);
      return new org.lwjgl.util.vector.k(
         k.x + (k2.x - k.x) * floatValue2 - (k2.y - k.y) * floatValue3, k.y + (k2.x - k.x) * floatValue3 + (k2.y - k.y) * floatValue2
      );
   }

   @Generated
   public Animation AJ() {
      return this.toggleAnimation;
   }

   @Generated
   public Animation AK() {
      return this.expandAnimation;
   }

   @Generated
   public SmoothAnimation AL() {
      return this.hoverAnimation;
   }

   @Generated
   public List<SettingComponent> getSettingComponents() {
      return this.settingComponents;
   }

   @Generated
   public CategoryPanel AM() {
      return this.categoryPanel;
   }

   @Generated
   public Module module() {
      return this.boundModule;
   }

   @Generated
   public boolean AN() {
      return this.enabled;
   }

   @Generated
   public boolean AO() {
      return this.arrowExpanded;
   }

   @Generated
   public ModuleTooltip AP() {
      return this.tooltip;
   }

   @Generated
   public long AQ() {
      return this.hoverStart;
   }

   @Generated
   public boolean AR() {
      return this.capturingKey;
   }

   @Generated
   public boolean AS() {
      return this.filteredOut;
   }

   @Generated
   public boolean AT() {
      return this.tooltipVisible;
   }
}
