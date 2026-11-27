import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class EnumSettingWidget extends SettingComponent {
   private static final float Uh = 17.0F;
   private static final float Ui = 31.5F;
   private final Animation Uj = new Animation(150L, Easing.EASE_IN_OUT_CUBIC);
   private final Map<Integer, Animation> Uk = new HashMap<>();
   private final SmoothAnimation Ul = new SmoothAnimation();
   private final SmoothAnimation Um = new SmoothAnimation();
   private final EnumSetting<?> Un;
   private int TF = -1;
   private int TG = -1;
   private boolean St;

   public EnumSettingWidget(Expandable expandable, EnumSetting<?> enumSetting, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      super(expandable, floatValue, floatValue2, floatValue3, floatValue4);
      this.Un = enumSetting;

      for (int value = 0; value < enumSetting.getEnumConstants().length; value++) {
         this.Uk.put(value, new Animation(200L, Easing.EASE_IN_OUT_CUBIC));
      }

      this.Uj.EH();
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
      this.b(task, floatValue + floatValue3 - 7.0F, floatValue2 + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.Uj.EE(), java.awt.Color.BLACK.getRGB());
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
      float floatValue5 = this.Uj.EE();
      float floatValue6 = this.b(value, value2, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F);
      this.a(task, floatValue - 0.5F, floatValue4, floatValue3 + 1.0F, 17.0F, floatValue5, floatValue6);
      this.a(floatValue + floatValue3 - 22.0F, floatValue2 + 15.0F, value, value2);
      this.b(task2, floatValue + floatValue3 - 7.0F, floatValue4 + 8.5F, 180.0F + 180.0F * floatValue5, this.p(floatValue5, floatValue6));
      font.c(task3, this.Un.displayName(), 7.0F, floatValue, floatValue2, -1);
      font.c(
         task3,
         ((DisplayNameProvider)((Enum)this.Un.getValue())).displayName(),
         7.0F,
         floatValue + 7.0F,
         floatValue2 + 1.5F + font.M(7.0F) + 8.5F - font.b(((DisplayNameProvider)((Enum)this.Un.getValue())).displayName(), 7.0F) / 2.0F,
         this.a(-1644826, floatValue5, floatValue6)
      );
      task.render();
      task3.render();
      GL11.glEnable(2881);
      task2.render();
      GL11.glDisable(2881);
      this.x(value, value2);
      float floatValue7 = 2.5F + this.Un.getEnumConstants().length * 17.0F;
      this.TW = 31.5F + floatValue7 * this.Uj.EE();
      this.Uj.a(0.0F, 1.0F, this.St);
      super.render(value, value2);
   }

   private void x(int value, int value2) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      float floatValue4 = 3.0F + this.Un.getEnumConstants().length * 17.0F;
      float floatValue5 = floatValue4 * this.Uj.EE();
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      Font font2 = MoonClient.getInstance().getMsdfFonts().a(FontType.MATERIAL_ICONS);
      StencilUniforms stencilUniforms = StencilUniforms.d(floatValue, floatValue2, floatValue3, this.TW);
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      RenderTask task2 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font2).tm();
      task.a(RoundedRect.a(floatValue - 0.5F, floatValue2 + 29.0F, floatValue3 + 1.0F, floatValue5 - 3.0F, 3.0F, 1342177280));
      float floatValue6 = floatValue2 + 29.0F;
      boolean flag = false;
      if (this.St || this.Uj.EE() > 0.0F) {
         for (int value3 = 0; value3 < this.Un.getEnumConstants().length; value3++) {
            Animation animation = this.Uk.get(value3);
            DisplayNameProvider displayNameProvider = (DisplayNameProvider)this.Un.getEnumConstants()[value3];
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
            if (displayNameProvider == this.Un.getValue() && this.TF != value3) {
               if (this.TF != -1) {
                  Animation animation2 = this.Uk.get(this.TF);
                  animation2.cw(1.0F);
               }

               this.TF = value3;
               Animation animation3 = this.Uk.get(value3);
               animation3.cw(0.0F);
            }

            if (animation.EB() && animation.EE() == 1.0F && this.TF != value3) {
               animation.cw(1.0F);
            }

            if (this.isInside(value, value2, floatValue, floatValue6 + value3 * 17.0F - 0.5F, floatValue3, 18.0F)) {
               if (this.TG == -1) {
                  this.Ul.bK(value3);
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
         task.a(RoundedRect.a(floatValue - 0.5F, floatValue6 + this.Ul.Ey() * 17.0F, floatValue3 + 1.0F, 17.0F, 3.0F, new Color(-12500671).cs(this.Um.Ey() * 0.25F).getRGB()));
      }

      if (this.TG != -1) {
         this.Ul.d(this.TG, 0.4F);
      }

      this.Um.d(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
      task.a(stencilUniforms);
      task2.a(stencilUniforms);
      task3.a(stencilUniforms);
      task.render();
      task2.render();
      task3.render();

      for (Integer integerValue : this.Uk.keySet()) {
         Animation animation4 = this.Uk.get(integerValue);
         animation4.a(0.0F, 1.0F, this.Un.getValue().ordinal() == integerValue);
      }
   }

   @Override
   public void mouseClicked(int value, int value2, int value3) {
      float floatValue = this.x() + 8.0F;
      float floatValue2 = this.y() + 4.5F;
      float floatValue3 = this.width() - 16.0F;
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      if (this.isInside(value, value2, floatValue - 0.5F, floatValue2 + 3.0F + font.M(7.0F), floatValue3 + 1.0F, 17.0F)) {
         this.Uj.cw(this.St ? 1.0F : 0.0F);
         this.St = !this.St;
      }

      if (this.St) {
         float floatValue4 = floatValue2 + 29.0F;

         for (int value4 = 0; value4 < this.Un.getEnumConstants().length; value4++) {
            float floatValue5 = floatValue4 + value4 * 17.0F;
            if (this.isInside(value, value2, floatValue - 0.5F, floatValue5, floatValue3 + 1.0F, 17.0F) && value3 == 0) {
               ((EnumSetting)this.Un).setValue((Enum)this.c(this.Un.getEnumConstants()[value4]));
               break;
            }
         }
      }

      super.mouseClicked(value, value2, value3);
   }

   @Override
   public boolean qL() {
      return this.Un.isVisible();
   }

   @Override
   public Setting AU() {
      return this.Un;
   }
}
