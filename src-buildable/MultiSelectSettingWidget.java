import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class MultiSelectSettingWidget extends SettingComponent {
   private static final float Uv = 17.0F;
   private static final float Uw = 31.5F;
   private final Animation Ux = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final Map<Integer, Animation> Uy = new HashMap<>();
   private final Map<Integer, Boolean> Uz = new HashMap<>();
   private final SmoothAnimation UA = new SmoothAnimation();
   private final SmoothAnimation UB = new SmoothAnimation();
   private final MultiSelectSetting<?> UC;
   private int TF = -1;
   private int TG = -1;
   private boolean St;

   public MultiSelectSettingWidget(Expandable expandable, MultiSelectSetting<?> multiSelectSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.UC = multiSelectSetting;

      for (int value = 0; value < multiSelectSetting.getEnumConstants().length; value++) {
         this.Uy.put(value, new Animation(200L, Easing.EASE_IN_OUT_CUBIC));
         this.Uz.put(value, false);
      }

      this.Ux.EH();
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
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
      this.b(task, floatValue + floatValue3 - 7.0F, floatValue2 + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.Ux.EE(), java.awt.Color.BLACK.getRGB());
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
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.TRIANGLE).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      float floatValue4 = floatValue2 + 1.0F + font.M(7.0F);
      float floatValue5 = this.Ux.EE();
      float floatValue6 = this.b(value, value2, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F);
      this.a(task, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F, floatValue5, floatValue6);
      this.a(floatValue + floatValue3 - 22.0F, floatValue2 + 5.5F, value, value2);
      this.b(task2, floatValue + floatValue3 - 7.0F, floatValue4 + 8.5F, 180.0F + 180.0F * floatValue5, this.p(floatValue5, floatValue6));
      font.c(task3, this.UC.displayName(), 7.0F, floatValue, floatValue2, -1);
      DisplayNameProvider[] displayNameProviderArray = (DisplayNameProvider[])this.UC.getEnumConstants();
      ArrayList list = new ArrayList();

      for (DisplayNameProvider displayNameProvider : displayNameProviderArray) {
         if (((MultiSelectSetting)this.UC).isSelected(this.c(displayNameProvider))) {
            list.add(displayNameProvider.displayName());
         }
      }

      String text = String.join(", ", list);
      String text2 = font.a(text, Math.round(floatValue3 - 17.0F - 6.0F - font.a("...", 7.0F)), 7.0F, false);
      if (!text2.equals(text)) {
         text2 = text2 + "...";
      }

      if (text2.isEmpty()) {
         text2 = "None selected";
      }

      font.c(task3, text2, 7.0F, floatValue + 7.0F, floatValue2 + 1.5F + font.M(7.0F) + 8.5F - font.b(text2, 7.0F) / 2.0F, this.a(-1644826, floatValue5, floatValue6));
      task.render();
      task3.render();
      GL11.glEnable(2881);
      task2.render();
      GL11.glDisable(2881);
      this.x(value, value2);
      this.Ux.a(0.0F, 1.0F, this.St);
      float floatValue7 = 2.5F + this.UC.getEnumConstants().length * 17.0F;
      this.TW = 31.5F + floatValue7 * this.Ux.EE();
      super.render(value, value2);
   }

   private void x(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = 3.0F + this.UC.getEnumConstants().length * 17.0F;
      float floatValue5 = floatValue4 * this.Ux.EE();
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue, floatValue2, floatValue3, this.TW);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      task.a(RoundedRect.a(floatValue - 0.5F, floatValue2 + 29.0F, floatValue3 + 1.0F, floatValue5 - 3.0F, 3.0F, 1342177280));
      float floatValue6 = floatValue2 + 29.0F;
      boolean flag = false;
      if (this.St || this.Ux.EE() > 0.0F) {
         for (int value3 = 0; value3 < this.UC.getEnumConstants().length; value3++) {
            Animation animation = this.Uy.get(value3);
            DisplayNameProvider displayNameProvider = (DisplayNameProvider)this.UC.getEnumConstants()[value3];
            String text = displayNameProvider.displayName();
            font.c(task2, text, 7.0F, floatValue + 7.0F, floatValue6 + value3 * 17.0F + 8.5F - font.b(text, 7.0F) / 2.0F + 0.5F, GuiColors.d(-6052957, -1, animation.EE()));
            font2.c(
               task3,
               "\ue5ca",
               7.0F,
               floatValue + floatValue3 - 8.5F - 4.0F,
               floatValue6 + value3 * 17.0F + 8.5F - font2.M(7.0F) / 2.0F + 1.0F,
               new Color(this.getAccentColor()).cs(animation.EE()).getRGB()
            );
            boolean flag2 = this.Uz.get(value3);
            Enum enumValue = this.UC.getEnumConstants()[value3];
            boolean flag3 = ((MultiSelectSetting)this.UC).isSelected(this.c(enumValue));
            if (flag2 != flag3) {
               animation.cw(flag2 ? 1.0F : 0.0F);
               this.Uz.put(value3, flag3);
            }

            if (this.isInside(value, value2, floatValue, floatValue6 + value3 * 17.0F - 0.5F, floatValue3, 18.0F)) {
               if (this.TG == -1) {
                  this.UA.bK(value3);
               }

               this.TG = value3;
               flag = true;
            }
         }
      }

      if (!flag) {
         this.TG = -1;
      }

      if (this.St) {
         task.a(RoundedRect.a(floatValue - 0.5F, floatValue6 + this.UA.Ey() * 17.0F, floatValue3 + 1.0F, 17.0F, 3.0F, new Color(-12500671).cs(this.UB.Ey() * 0.25F).getRGB()));
      }

      if (this.TG != -1) {
         this.UA.d(this.TG, 0.4F);
      }

      this.UB.d(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
      task.a(stencilUniforms);
      task2.a(stencilUniforms);
      task3.a(stencilUniforms);
      task.render();
      task2.render();
      task3.render();

      for (Integer integerValue : this.Uy.keySet()) {
         Enum enumValue2 = this.UC.getEnumConstants()[integerValue];
         Animation animation2 = this.Uy.get(integerValue);
         animation2.a(0.0F, 1.0F, ((MultiSelectSetting)this.UC).isSelected(this.c(enumValue2)));
      }
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      if (this.isInside(value, value2, floatValue - 0.5F, floatValue2 + 3.0F + font.M(7.0F), floatValue3 + 1.0F, 17.0F)) {
         this.Ux.cw(this.St ? 1.0F : 0.0F);
         this.St = !this.St;
      }

      if (this.St) {
         float floatValue4 = floatValue2 + 29.0F;

         for (int value4 = 0; value4 < this.UC.getEnumConstants().length; value4++) {
            float floatValue5 = floatValue4 + value4 * 17.0F;
            if (this.isInside(value, value2, floatValue - 0.5F, floatValue5, floatValue3 + 1.0F, 17.0F) && value3 == 0) {
               ((MultiSelectSetting)this.UC).toggle(this.c(this.UC.getEnumConstants()[value4]));
               break;
            }
         }
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public boolean qL() {
      return this.UC.isVisible();
   }

   @Override
   public Setting AU() {
      return this.UC;
   }
}
