import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;

public class BasicTargetHudRenderer extends TargetHudRenderer {
   private final Animation Ah = new Animation(450L, Easing.EASE_IN_OUT_BACK);
   private final SmoothAnimation Ai = new SmoothAnimation();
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
            BlurTransition.a(this.Ag, this.x() - 1.0F, this.y() - 1.0F, 127.0F, 52.0F, null, this::rD);
         }
      } else if (this.Ak != null && this.visible) {
         this.rD();
      }

      RenderTransform.sJ();
      RenderTransform.sI();
      RenderTransform.sL();
      if (player != null) {
         this.Aj = player;
         this.Ak = player;
         this.visible = true;
      } else {
         this.Aj = null;
         this.visible = false;
      }
   }

   private void rD() {
      int value = this.color();
      GlStateManager.disableDepth();
      GlStateManager.RH();
      this.width = 125.0F;
      this.height = 50.0F;
      RenderTask task = RenderTask.tf().b(ShaderType.RECTANGLE).tm();
      int value2 = 1610612736;
      float floatValue = 1.0F;
      task.a(Rect.b(this.x() - floatValue, this.y() - floatValue, this.width + floatValue * 2.0F, floatValue, value2));
      task.a(Rect.b(this.x() - floatValue, this.y() + this.height, this.width + floatValue * 2.0F, floatValue, value2));
      task.a(Rect.b(this.x() - floatValue, this.y(), floatValue, this.height, value2));
      task.a(Rect.b(this.x() + this.width, this.y(), floatValue, this.height, value2));
      task.a(Rect.b(this.x(), this.y(), this.width, this.height, -1728053248));
      float floatValue2 = 11.0F;
      float floatValue3 = this.width - 34.0F;
      float floatValue4 = Math.min(this.Ak.getHealth(), this.Ak.getMaxHealth()) / this.Ak.getMaxHealth();
      float floatValue5 = this.y() + 17.0F;
      task.a(Rect.b(this.x() + 30.0F, floatValue5, floatValue3, floatValue2, Integer.MIN_VALUE));
      task.a(Rect.b(this.x() + 30.0F, floatValue5, floatValue3 * floatValue4, floatValue2, value));
      task.render();
      float floatValue6 = this.x() + 27.0F;
      float floatValue7 = floatValue5 + floatValue2 + 1.5F;
      float floatValue8 = 14.0F;

      for (int value3 = 0; value3 < 4; value3++) {
         float floatValue9 = floatValue6 + (floatValue8 + 3.0F) * value3;
         ItemStack stack = this.Ak.getEquipmentInSlot(4 - value3);
         if (stack != null) {
            GlStateManager.enableDepth();
            RenderHelper.enableStandardItemLighting();
            Ae.getRenderItem().a(stack, floatValue9, floatValue7 + 1.0F);
            Ae.getRenderItem().a(Ae.fontRendererObj, stack, floatValue9, floatValue7 + 1.0F);
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableDepth();
         }
      }

      String text = MathUtil.round(this.Ak.getHealth(), 1) + "";
      Ae.fontRendererObj.drawStringWithShadow(text, this.x() + 30.0F + floatValue3 / 2.0F - Ae.fontRendererObj.getStringWidth(text) / 2.0F, floatValue5 + 1.5F, value);
      this.a(this.x() + 14.0F, this.y() + 45.5F, 21, MathHelper.clamp_float(this.Ak.rotationYawHead, -35.0F, 35.0F), this.Ak.rotationPitch, this.Ak);
      Ae.fontRendererObj.drawStringWithShadow(this.Ak.getName(), this.x() + 30.0F, this.y() + 6.0F, -1);
   }

   @Override
   public void E(boolean flag) {
   }

   @Override
   public void ry() {
      this.iO();
      this.Ah.a(0.0F, 1.0F, this.visible);
      this.Ag.A(this.visible);
      if (this.rz() != this.Aj) {
         this.Al = 50L;
         this.Am = System.currentTimeMillis();
         this.Aj = this.rz();
      }

      if (System.currentTimeMillis() - this.Am < this.Al || !this.Ah.EB()) {
         this.bg.pw().pJ();
         this.bg.pv().y(true);
      }
   }

   private int color() {
      this.iO();
      return this.Ak != null
         ? java.awt.Color.HSBtoRGB(Math.max(0.0F, Math.min(this.Ak.getHealth(), this.Ak.getMaxHealth()) / this.Ak.getMaxHealth()) / 3.0F, 1.0F, 0.9F)
            | 0xFF000000
         : -1;
   }

   private void iO() {
      if (this.pr == null || this.bg == null) {
         this.pr = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
         this.bg = MoonClient.getInstance().getEffectsManager();
      }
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
