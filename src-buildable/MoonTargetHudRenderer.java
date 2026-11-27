import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;

public class MoonTargetHudRenderer extends TargetHudRenderer {
   private final Animation Ao = new Animation(450L, Easing.EASE_IN_OUT_BACK);
   private final SmoothAnimation Ap = new SmoothAnimation();
   private HUD pr;
   private EffectsManager bg;
   private EntityPlayer Aj;
   private EntityPlayer Ak;
   private long Al;
   private long Am;
   private boolean An;
   private boolean visible;

   @Override
   public void render() {
      this.iO();
      EntityPlayer player = this.rz();
      if (this.rA()) {
         if (this.Ak != null) {
            this.width = this.rE();
            this.height = 40.0F;
            BlurTransition.a(this.Ag, this.x(), this.y(), this.width, this.height, this::F, this::rD);
         }
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         double doubleValue = scaledResolution.getScaledWidth_double();
         double doubleValue2 = scaledResolution.getScaledHeight_double();
         float floatValue = this.Ao.EE();
         float floatValue2 = (float)((this.x() + this.width / 2.0F) / doubleValue) * (1.0F - floatValue);
         float floatValue3 = (float)((this.y() + this.height / 2.0F) / doubleValue2) * (1.0F - floatValue);
         RenderTransform.e(floatValue, floatValue, 1.0F);
         RenderTransform.f(floatValue2, floatValue3, 0.0F);
         RenderTransform.X(floatValue);
         if (this.Ak != null) {
            this.rD();
         }

         RenderTransform.sJ();
         RenderTransform.sI();
         RenderTransform.sL();
      }

      if (player != null) {
         this.Aj = player;
         this.Ak = player;
         this.visible = true;
      } else {
         this.Aj = null;
         this.visible = false;
      }

      if (this.visible != this.An) {
         this.Ao.cw(this.Ao.EE());
         this.An = this.visible;
         this.bg.pw().pJ();
      }

      if (!this.bg.ps() && !this.bg.pr()) {
         this.Ao.a(0.0F, 1.0F, this.visible);
      }
   }

   private void rD() {
      int value = this.color();
      GlStateManager.RH();
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.ROBOTO_MEDIUM);
      this.width = this.rE();
      this.height = 40.0F;
      RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
      task.a(RoundedRect.a(this.x(), this.y(), this.width, this.height, 8.0F, -870704614));
      float floatValue = 8.0F;
      float floatValue2 = this.width - 32.0F - 8.0F - 4.0F;
      float floatValue3 = Math.min(this.Ak.getHealth(), this.Ak.getMaxHealth()) / this.Ak.getMaxHealth();
      this.Ap.d(floatValue3, 0.3F);
      task.a(RoundedRect.a(this.x() + 32.0F + 7.0F, this.y() + this.height - 7.0F - floatValue + 1.0F, floatValue2, floatValue, 3.0F, Integer.MIN_VALUE));
      task.a(RoundedRect.a(this.x() + 32.0F + 7.0F, this.y() + this.height - 7.0F - floatValue + 1.0F, floatValue2 * this.Ap.Ey(), floatValue, 3.0F, value));
      task.render();
      RenderTask task2 = RenderTask.tf().b(ShaderType.TEXTURE_ROUND).tm();
      float floatValue4 = this.x() + 5.0F;
      float floatValue5 = this.y() + 5.0F;
      float floatValue6 = 29.0F;
      float floatValue7 = 29.0F;
      float floatValue8 = 0.125F;
      float floatValue9 = 0.25F;
      float floatValue10 = 0.625F;
      float floatValue11 = 0.75F;
      task2.a(RoundedTextureRect.create(floatValue4 - 1.0F, floatValue5 - 1.0F, floatValue4 + floatValue6 + 2.0F, floatValue5 + floatValue7 + 2.0F, floatValue8, floatValue8, floatValue9, floatValue9, 5.0F, -1));
      task2.a(RoundedTextureRect.create(floatValue4 - 1.0F, floatValue5 - 1.0F, floatValue4 + floatValue6 + 2.0F, floatValue5 + floatValue7 + 2.0F, floatValue10, floatValue8, floatValue11, floatValue9, 5.0F, -1));
      if (this.Ak instanceof AbstractClientPlayer abstractClientPlayer) {
         Ae.getTextureManager().f(abstractClientPlayer.getLocationSkin());
      }

      task2.render();
      GlStateManager.bindTexture(0);
      RenderTask task3 = RenderTask.tf().b(ShaderType.MSDF).b(font).tm();
      font.c(task3, this.Ak.getName(), 10.0F, this.x() + 32.0F + 8.0F, this.y() + 7.0F, -1);
      font.c(task3, MathUtil.round(this.Ak.getHealth(), 1) + " HP", 6.5F, this.x() + 32.0F + 8.0F, this.y() + 5.5F + font.M(10.0F), -1);
      task3.render();
      RenderTask task4 = RenderTask.tf().b(ShaderType.OUTLINE_ROUNDED_RECTANGLE).tm();
      task4.a(RoundedOutline.a(this.x() - 1.0F, this.y() - 1.0F, this.width + 2.0F, this.height + 2.0F, 8.5F, 0.25F, -12763843));
      task4.render();
   }

   private void F(boolean flag) {
      if (this.Ak != null) {
         this.width = this.rE();
         this.height = 40.0F;
         RenderTask task = RenderTask.tf().b(ShaderType.ROUNDED_RECTANGLE).tm();
         task.a(RoundedRect.a(this.x(), this.y(), this.width, this.height, 8.0F, java.awt.Color.BLACK.getRGB()));
         task.render();
      }
   }

   @Override
   public void E(boolean flag) {
      if (this.rA()) {
         if (this.Ag.pP() > 0.001F && !this.Ag.pQ()) {
            this.F(flag);
         }
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         double doubleValue = scaledResolution.getScaledWidth_double();
         double doubleValue2 = scaledResolution.getScaledHeight_double();
         float floatValue = this.Ao.EE();
         float floatValue2 = (float)((this.x() + this.width / 2.0F) / doubleValue) * (1.0F - floatValue);
         float floatValue3 = (float)((this.y() + this.height / 2.0F) / doubleValue2) * (1.0F - floatValue);
         RenderTransform.e(floatValue, floatValue, 1.0F);
         RenderTransform.f(floatValue2, floatValue3, 0.0F);
         RenderTransform.X(floatValue);
         this.F(flag);
         if (!this.Ao.EB()) {
            this.bg.pw().pJ();
         }

         RenderTransform.sJ();
         RenderTransform.sL();
         RenderTransform.sI();
      }
   }

   @Override
   public void ry() {
      this.iO();
      this.Ao.a(0.0F, 1.0F, this.visible);
      this.Ag.A(this.visible);
      if (this.rz() != this.Aj) {
         this.Al = 50L;
         this.Am = System.currentTimeMillis();
         this.Aj = this.rz();
      }

      boolean flag = this.rA() ? this.Ag.pR() : !this.Ao.EB();
      if (this.rA() && this.Ag.pR()) {
         this.bg.px().pt();
      }

      if (System.currentTimeMillis() - this.Am < this.Al || flag) {
         this.bg.pw().pJ();
         this.bg.pv().y(true);
      }
   }

   private float rE() {
      Font font = MoonClient.getInstance().getMsdfFonts().a(FontType.ROBOTO_MEDIUM);
      String text = this.Ak.getName();
      return Math.max(font.a(text, 10.0F) + 32.0F + 8.0F + 5.5F, 110.0F);
   }

   private int color() {
      this.iO();
      return this.rB().pc().getValue() ? this.a(0.0F, this.pr, HUD.ColorMode.SYNC, HudColors.qV(), HudColors.qW()) : this.rB().pd().getValue();
   }

   private void iO() {
      if (this.pr == null || this.bg == null) {
         this.pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
         this.bg = MoonClient.getInstance().getEffectsManager();
      }
   }

   private int a(float floatValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      return this.a(floatValue, 4500.0, hUD, colorMode, value, value2);
   }

   private int a(float floatValue, double doubleValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      int value3 = colorMode.ordinal();
      if (colorMode == HUD.ColorMode.SYNC) {
         value = HudColors.qV();
         value2 = HudColors.qW();
         value3 = HudColors.qX().ordinal() + 1;
      }

      int value4 = -1;
      long longValue = System.currentTimeMillis();
      switch (value3) {
         case 2:
            long longValue2 = (long)(1.5 * doubleValue);
            int[] valueArray = new int[]{value, value2, value, value2, value, value2, value};
            value4 = ColorUtils.getGradientColor(valueArray, (float)((longValue + (int)floatValue * -100L) % longValue2) / ((float)longValue2 / 2.0F));
            break;
         case 3:
            long longValue3 = (long)(1.5 * doubleValue);
            int value5 = new java.awt.Color(value).darker().darker().getRGB();
            int[] valueArray2 = new int[]{value, value5, value, value5, value, value5, value};
            value4 = ColorUtils.getGradientColor(valueArray2, (float)((longValue + (int)floatValue * -100L) % longValue3) / ((float)longValue3 / 2.0F));
            break;
         default:
            return value;
      }

      return value4;
   }
}
