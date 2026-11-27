import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class MultiSelectSettingWidget extends SettingComponent {
   private static final float optionHeight = 17.0F;
   private static final float collapsedHeight = 31.5F;
   private final Animation expandAnimation = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final Map<Integer, Animation> optionAnimations = new HashMap<>();
   private final Map<Integer, Boolean> selectionStates = new HashMap<>();
   private final SmoothAnimation UA = new SmoothAnimation();
   private final SmoothAnimation UB = new SmoothAnimation();
   private final MultiSelectSetting<?> UC;
   private int TF = -1;
   private int TG = -1;
   private boolean expanded;

   public MultiSelectSettingWidget(Expandable expandable, MultiSelectSetting<?> multiSelectSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.UC = multiSelectSetting;

      for (int value = 0; value < multiSelectSetting.getEnumConstants().length; value++) {
         this.optionAnimations.put(value, new Animation(200L, Easing.EASE_IN_OUT_CUBIC));
         this.selectionStates.put(value, false);
      }

      this.expandAnimation.EH();
   }

   @Override
   public void renderHighlight(int value, int value2) {
      super.renderHighlight(value, value2);
   }

   @Override
   public void renderShadow(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.TRIANGLE).build();
      this.renderTriangle(task, floatValue + floatValue3 - 7.0F, floatValue2 + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.expandAnimation.EE(), java.awt.Color.BLACK.getRGB());
      GL11.glEnable(2881);
      task.render();
      GL11.glDisable(2881);
      super.renderShadow(value, value2);
   }

   @Override
   public void render(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.TRIANGLE).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      float floatValue4 = floatValue2 + 1.0F + font.M(7.0F);
      float floatValue5 = this.expandAnimation.EE();
      float floatValue6 = this.animateHover(value, value2, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F);
      this.renderSelectionBackground(task, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F, floatValue5, floatValue6);
      this.renderTooltipIcon(floatValue + floatValue3 - 22.0F, floatValue2 + 5.5F, value, value2);
      this.renderTriangle(task2, floatValue + floatValue3 - 7.0F, floatValue4 + 8.5F, 180.0F + 180.0F * floatValue5, this.getAccentBlendColor(floatValue5, floatValue6));
      font.drawText(task3, this.UC.displayName(), 7.0F, floatValue, floatValue2, -1);
      DisplayNameProvider[] displayNameProviderArray = (DisplayNameProvider[])this.UC.getEnumConstants();
      ArrayList list = new ArrayList();

      for (DisplayNameProvider displayNameProvider : displayNameProviderArray) {
         if (((MultiSelectSetting)this.UC).isSelected(this.castOrNull(displayNameProvider))) {
            list.add(displayNameProvider.displayName());
         }
      }

      String text = String.join(", ", list);
      String text2 = font.trimToWidth(text, Math.round(floatValue3 - 17.0F - 6.0F - font.getStringWidth("...", 7.0F)), 7.0F, false);
      if (!text2.equals(text)) {
         text2 = text2 + "...";
      }

      if (text2.isEmpty()) {
         text2 = "None selected";
      }

      font.drawText(task3, text2, 7.0F, floatValue + 7.0F, floatValue2 + 1.5F + font.M(7.0F) + 8.5F - font.getStringHeight(text2, 7.0F) / 2.0F, this.getHighlightColor(-1644826, floatValue5, floatValue6));
      task.render();
      task3.render();
      GL11.glEnable(2881);
      task2.render();
      GL11.glDisable(2881);
      this.x(value, value2);
      this.expandAnimation.animateTo(0.0F, 1.0F, this.expanded);
      float floatValue7 = 2.5F + this.UC.getEnumConstants().length * 17.0F;
      this.TW = 31.5F + floatValue7 * this.expandAnimation.EE();
      super.render(value, value2);
   }

   private void x(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = 3.0F + this.UC.getEnumConstants().length * 17.0F;
      float floatValue5 = floatValue4 * this.expandAnimation.EE();
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().getFont(FontType.MATERIAL_ICONS);
      StencilUniforms stencilUniforms = StencilUniforms.of(floatValue, floatValue2, floatValue3, this.TW);
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font2).build();
      task.addDrawCommand(RoundedRect.of(floatValue - 0.5F, floatValue2 + 29.0F, floatValue3 + 1.0F, floatValue5 - 3.0F, 3.0F, 1342177280));
      float floatValue6 = floatValue2 + 29.0F;
      boolean flag = false;
      if (this.expanded || this.expandAnimation.EE() > 0.0F) {
         for (int value3 = 0; value3 < this.UC.getEnumConstants().length; value3++) {
            Animation animation = this.optionAnimations.get(value3);
            DisplayNameProvider displayNameProvider = (DisplayNameProvider)this.UC.getEnumConstants()[value3];
            String text = displayNameProvider.displayName();
            font.drawText(task2, text, 7.0F, floatValue + 7.0F, floatValue6 + value3 * 17.0F + 8.5F - font.getStringHeight(text, 7.0F) / 2.0F + 0.5F, GuiColors.lerpColor(-6052957, -1, animation.EE()));
            font2.drawText(
               task3,
               "\ue5ca",
               7.0F,
               floatValue + floatValue3 - 8.5F - 4.0F,
               floatValue6 + value3 * 17.0F + 8.5F - font2.M(7.0F) / 2.0F + 1.0F,
               new Color(this.getAccentColor()).withAlphaFloat(animation.EE()).getRGB()
            );
            boolean flag2 = this.selectionStates.get(value3);
            Enum enumValue = this.UC.getEnumConstants()[value3];
            boolean flag3 = ((MultiSelectSetting)this.UC).isSelected(this.castOrNull(enumValue));
            if (flag2 != flag3) {
               animation.setValue(flag2 ? 1.0F : 0.0F);
               this.selectionStates.put(value3, flag3);
            }

            if (this.isInside(value, value2, floatValue, floatValue6 + value3 * 17.0F - 0.5F, floatValue3, 18.0F)) {
               if (this.TG == -1) {
                  this.UA.setValue(value3);
               }

               this.TG = value3;
               flag = true;
            }
         }
      }

      if (!flag) {
         this.TG = -1;
      }

      if (this.expanded) {
         task.addDrawCommand(RoundedRect.of(floatValue - 0.5F, floatValue6 + this.UA.getValue() * 17.0F, floatValue3 + 1.0F, 17.0F, 3.0F, new Color(-12500671).withAlphaFloat(this.UB.getValue() * 0.25F).getRGB()));
      }

      if (this.TG != -1) {
         this.UA.update(this.TG, 0.4F);
      }

      this.UB.update(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
      task.addUniformBinder(stencilUniforms);
      task2.addUniformBinder(stencilUniforms);
      task3.addUniformBinder(stencilUniforms);
      task.render();
      task2.render();
      task3.render();

      for (Integer integerValue : this.optionAnimations.keySet()) {
         Enum enumValue2 = this.UC.getEnumConstants()[integerValue];
         Animation animation2 = this.optionAnimations.get(integerValue);
         animation2.animateTo(0.0F, 1.0F, ((MultiSelectSetting)this.UC).isSelected(this.castOrNull(enumValue2)));
      }
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.INTER_MEDIUM);
      if (this.isInside(value, value2, floatValue - 0.5F, floatValue2 + 3.0F + font.M(7.0F), floatValue3 + 1.0F, 17.0F)) {
         this.expandAnimation.setValue(this.expanded ? 1.0F : 0.0F);
         this.expanded = !this.expanded;
      }

      if (this.expanded) {
         float floatValue4 = floatValue2 + 29.0F;

         for (int value4 = 0; value4 < this.UC.getEnumConstants().length; value4++) {
            float floatValue5 = floatValue4 + value4 * 17.0F;
            if (this.isInside(value, value2, floatValue - 0.5F, floatValue5, floatValue3 + 1.0F, 17.0F) && value3 == 0) {
               ((MultiSelectSetting)this.UC).toggle(this.castOrNull(this.UC.getEnumConstants()[value4]));
               break;
            }
         }
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public boolean isVisible() {
      return this.UC.isVisible();
   }

   @Override
   public Setting AU() {
      return this.UC;
   }
}
