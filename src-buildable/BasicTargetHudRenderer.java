import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;

public class BasicTargetHudRenderer extends TargetHudRenderer {
   private final Animation fadeAnimation = new Animation(450L, Easing.EASE_IN_OUT_BACK);
   private final SmoothAnimation healthAnimation = new SmoothAnimation();
   private HUD hud;
   private EffectsManager effectsManager;
   private EntityPlayer previousTarget;
   private EntityPlayer target;
   private long transitionDelay;
   private long lastTargetChange;
   private boolean blurActive;
   private boolean visible;

   @Override
   public void render() {
      this.ensureModules();
      EntityPlayer player = this.getTargetPlayer();
      if (this.isVisible()) {
         if (this.target != null) {
            BlurTransition.render(this.blurTransition, this.x() - 1.0F, this.y() - 1.0F, 127.0F, 52.0F, null, this::renderHud);
         }
      } else if (this.target != null && this.visible) {
         this.renderHud();
      }

      RenderTransform.resetTranslate();
      RenderTransform.resetScale();
      RenderTransform.resetAlpha();
      if (player != null) {
         this.previousTarget = player;
         this.target = player;
         this.visible = true;
      } else {
         this.previousTarget = null;
         this.visible = false;
      }
   }

   private void renderHud() {
      int value = this.color();
      GlStateManager.disableDepth();
      GlStateManager.RH();
      this.width = 125.0F;
      this.height = 50.0F;
      RenderTask task = RenderTask.builder().shader(ShaderType.RECTANGLE).build();
      int value2 = 1610612736;
      float floatValue = 1.0F;
      task.addDrawCommand(Rect.create(this.x() - floatValue, this.y() - floatValue, this.width + floatValue * 2.0F, floatValue, value2));
      task.addDrawCommand(Rect.create(this.x() - floatValue, this.y() + this.height, this.width + floatValue * 2.0F, floatValue, value2));
      task.addDrawCommand(Rect.create(this.x() - floatValue, this.y(), floatValue, this.height, value2));
      task.addDrawCommand(Rect.create(this.x() + this.width, this.y(), floatValue, this.height, value2));
      task.addDrawCommand(Rect.create(this.x(), this.y(), this.width, this.height, -1728053248));
      float floatValue2 = 11.0F;
      float floatValue3 = this.width - 34.0F;
      float floatValue4 = Math.min(this.target.getHealth(), this.target.getMaxHealth()) / this.target.getMaxHealth();
      float floatValue5 = this.y() + 17.0F;
      task.addDrawCommand(Rect.create(this.x() + 30.0F, floatValue5, floatValue3, floatValue2, Integer.MIN_VALUE));
      task.addDrawCommand(Rect.create(this.x() + 30.0F, floatValue5, floatValue3 * floatValue4, floatValue2, value));
      task.render();
      float floatValue6 = this.x() + 27.0F;
      float floatValue7 = floatValue5 + floatValue2 + 1.5F;
      float floatValue8 = 14.0F;

      for (int value3 = 0; value3 < 4; value3++) {
         float floatValue9 = floatValue6 + (floatValue8 + 3.0F) * value3;
         ItemStack stack = this.target.getEquipmentInSlot(4 - value3);
         if (stack != null) {
            GlStateManager.enableDepth();
            RenderHelper.enableStandardItemLighting();
            mc.getRenderItem().a(stack, floatValue9, floatValue7 + 1.0F);
            mc.getRenderItem().a(mc.fontRendererObj, stack, floatValue9, floatValue7 + 1.0F);
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableDepth();
         }
      }

      String text = MathUtil.round(this.target.getHealth(), 1) + "";
      mc.fontRendererObj.drawStringWithShadow(text, this.x() + 30.0F + floatValue3 / 2.0F - mc.fontRendererObj.getStringWidth(text) / 2.0F, floatValue5 + 1.5F, value);
      this.renderEntity(this.x() + 14.0F, this.y() + 45.5F, 21, MathHelper.clamp_float(this.target.rotationYawHead, -35.0F, 35.0F), this.target.rotationPitch, this.target);
      mc.fontRendererObj.drawStringWithShadow(this.target.getName(), this.x() + 30.0F, this.y() + 6.0F, -1);
   }

   @Override
   public void E(boolean flag) {
   }

   @Override
   public void onRender2D() {
      this.ensureModules();
      this.fadeAnimation.animateTo(0.0F, 1.0F, this.visible);
      this.blurTransition.A(this.visible);
      if (this.getTargetPlayer() != this.previousTarget) {
         this.transitionDelay = 50L;
         this.lastTargetChange = System.currentTimeMillis();
         this.previousTarget = this.getTargetPlayer();
      }

      if (System.currentTimeMillis() - this.lastTargetChange < this.transitionDelay || !this.fadeAnimation.EB()) {
         this.effectsManager.getShadowRenderer().invalidate();
         this.effectsManager.getBlurRenderer().y(true);
      }
   }

   private int color() {
      this.ensureModules();
      return this.target != null
         ? java.awt.Color.HSBtoRGB(Math.max(0.0F, Math.min(this.target.getHealth(), this.target.getMaxHealth()) / this.target.getMaxHealth()) / 3.0F, 1.0F, 0.9F)
            | 0xFF000000
         : -1;
   }

   private void ensureModules() {
      if (this.hud == null || this.effectsManager == null) {
         this.hud = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }
   }

   private int getColor(float floatValue, double doubleValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      int value3 = colorMode.ordinal();
      if (colorMode == HUD.ColorMode.SYNC) {
         value = HudColors.getPrimaryColor();
         value2 = HudColors.getSecondaryColor();
         value3 = HudColors.getTextColorMode().ordinal() + 1;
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
