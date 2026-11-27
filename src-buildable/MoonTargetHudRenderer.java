import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;

public class MoonTargetHudRenderer extends TargetHudRenderer {
   private final Animation fadeAnimation = new Animation(450L, Easing.EASE_IN_OUT_BACK);
   private final SmoothAnimation healthAnimation = new SmoothAnimation();
   private HUD hudModule;
   private EffectsManager effectsManager;
   private EntityPlayer lastTarget;
   private EntityPlayer target;
   private long switchCooldown;
   private long lastSwitchTime;
   private boolean lastVisible;
   private boolean visible;

   @Override
   public void render() {
      this.ensureModules();
      EntityPlayer player = this.getTargetPlayer();
      if (this.isVisible()) {
         if (this.target != null) {
            this.width = this.getCardWidth();
            this.height = 40.0F;
            BlurTransition.render(this.blurTransition, this.x(), this.y(), this.width, this.height, this::F, this::drawTargetCard);
         }
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         double doubleValue = scaledResolution.getScaledWidth_double();
         double doubleValue2 = scaledResolution.getScaledHeight_double();
         float floatValue = this.fadeAnimation.EE();
         float floatValue2 = (float)((this.x() + this.width / 2.0F) / doubleValue) * (1.0F - floatValue);
         float floatValue3 = (float)((this.y() + this.height / 2.0F) / doubleValue2) * (1.0F - floatValue);
         RenderTransform.setScale(floatValue, floatValue, 1.0F);
         RenderTransform.setTranslate(floatValue2, floatValue3, 0.0F);
         RenderTransform.X(floatValue);
         if (this.target != null) {
            this.drawTargetCard();
         }

         RenderTransform.resetTranslate();
         RenderTransform.resetScale();
         RenderTransform.resetAlpha();
      }

      if (player != null) {
         this.lastTarget = player;
         this.target = player;
         this.visible = true;
      } else {
         this.lastTarget = null;
         this.visible = false;
      }

      if (this.visible != this.lastVisible) {
         this.fadeAnimation.setValue(this.fadeAnimation.EE());
         this.lastVisible = this.visible;
         this.effectsManager.getShadowRenderer().invalidate();
      }

      if (!this.effectsManager.isShadowEnabled() && !this.effectsManager.isBlurEnabled()) {
         this.fadeAnimation.animateTo(0.0F, 1.0F, this.visible);
      }
   }

   private void drawTargetCard() {
      int value = this.color();
      GlStateManager.RH();
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
      this.width = this.getCardWidth();
      this.height = 40.0F;
      RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
      task.addDrawCommand(RoundedRect.of(this.x(), this.y(), this.width, this.height, 8.0F, -870704614));
      float floatValue = 8.0F;
      float floatValue2 = this.width - 32.0F - 8.0F - 4.0F;
      float floatValue3 = Math.min(this.target.getHealth(), this.target.getMaxHealth()) / this.target.getMaxHealth();
      this.healthAnimation.update(floatValue3, 0.3F);
      task.addDrawCommand(RoundedRect.of(this.x() + 32.0F + 7.0F, this.y() + this.height - 7.0F - floatValue + 1.0F, floatValue2, floatValue, 3.0F, Integer.MIN_VALUE));
      task.addDrawCommand(RoundedRect.of(this.x() + 32.0F + 7.0F, this.y() + this.height - 7.0F - floatValue + 1.0F, floatValue2 * this.healthAnimation.getValue(), floatValue, 3.0F, value));
      task.render();
      RenderTask task2 = RenderTask.builder().shader(ShaderType.TEXTURE_ROUND).build();
      float floatValue4 = this.x() + 5.0F;
      float floatValue5 = this.y() + 5.0F;
      float floatValue6 = 29.0F;
      float floatValue7 = 29.0F;
      float floatValue8 = 0.125F;
      float floatValue9 = 0.25F;
      float floatValue10 = 0.625F;
      float floatValue11 = 0.75F;
      task2.addDrawCommand(RoundedTextureRect.create(floatValue4 - 1.0F, floatValue5 - 1.0F, floatValue4 + floatValue6 + 2.0F, floatValue5 + floatValue7 + 2.0F, floatValue8, floatValue8, floatValue9, floatValue9, 5.0F, -1));
      task2.addDrawCommand(RoundedTextureRect.create(floatValue4 - 1.0F, floatValue5 - 1.0F, floatValue4 + floatValue6 + 2.0F, floatValue5 + floatValue7 + 2.0F, floatValue10, floatValue8, floatValue11, floatValue9, 5.0F, -1));
      if (this.target instanceof AbstractClientPlayer abstractClientPlayer) {
         mc.getTextureManager().f(abstractClientPlayer.getLocationSkin());
      }

      task2.render();
      GlStateManager.bindTexture(0);
      RenderTask task3 = RenderTask.builder().shader(ShaderType.MSDF).font(font).build();
      font.drawText(task3, this.target.getName(), 10.0F, this.x() + 32.0F + 8.0F, this.y() + 7.0F, -1);
      font.drawText(task3, MathUtil.round(this.target.getHealth(), 1) + " HP", 6.5F, this.x() + 32.0F + 8.0F, this.y() + 5.5F + font.M(10.0F), -1);
      task3.render();
      RenderTask task4 = RenderTask.builder().shader(ShaderType.OUTLINE_ROUNDED_RECTANGLE).build();
      task4.addDrawCommand(RoundedOutline.create(this.x() - 1.0F, this.y() - 1.0F, this.width + 2.0F, this.height + 2.0F, 8.5F, 0.25F, -12763843));
      task4.render();
   }

   private void F(boolean flag) {
      if (this.target != null) {
         this.width = this.getCardWidth();
         this.height = 40.0F;
         RenderTask task = RenderTask.builder().shader(ShaderType.ROUNDED_RECTANGLE).build();
         task.addDrawCommand(RoundedRect.of(this.x(), this.y(), this.width, this.height, 8.0F, java.awt.Color.BLACK.getRGB()));
         task.render();
      }
   }

   @Override
   public void E(boolean flag) {
      if (this.isVisible()) {
         if (this.blurTransition.getProgress() > 0.001F && !this.blurTransition.isActive()) {
            this.F(flag);
         }
      } else {
         ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
         double doubleValue = scaledResolution.getScaledWidth_double();
         double doubleValue2 = scaledResolution.getScaledHeight_double();
         float floatValue = this.fadeAnimation.EE();
         float floatValue2 = (float)((this.x() + this.width / 2.0F) / doubleValue) * (1.0F - floatValue);
         float floatValue3 = (float)((this.y() + this.height / 2.0F) / doubleValue2) * (1.0F - floatValue);
         RenderTransform.setScale(floatValue, floatValue, 1.0F);
         RenderTransform.setTranslate(floatValue2, floatValue3, 0.0F);
         RenderTransform.X(floatValue);
         this.F(flag);
         if (!this.fadeAnimation.EB()) {
            this.effectsManager.getShadowRenderer().invalidate();
         }

         RenderTransform.resetTranslate();
         RenderTransform.resetAlpha();
         RenderTransform.resetScale();
      }
   }

   @Override
   public void onRender2D() {
      this.ensureModules();
      this.fadeAnimation.animateTo(0.0F, 1.0F, this.visible);
      this.blurTransition.A(this.visible);
      if (this.getTargetPlayer() != this.lastTarget) {
         this.switchCooldown = 50L;
         this.lastSwitchTime = System.currentTimeMillis();
         this.lastTarget = this.getTargetPlayer();
      }

      boolean flag = this.isVisible() ? this.blurTransition.hasChanged() : !this.fadeAnimation.EB();
      if (this.isVisible() && this.blurTransition.hasChanged()) {
         this.effectsManager.getHudLayer().invalidate();
      }

      if (System.currentTimeMillis() - this.lastSwitchTime < this.switchCooldown || flag) {
         this.effectsManager.getShadowRenderer().invalidate();
         this.effectsManager.getBlurRenderer().y(true);
      }
   }

   private float getCardWidth() {
      Font font = MoonClient.getInstance().getMsdfFonts().getFont(FontType.ROBOTO_MEDIUM);
      String text = this.target.getName();
      return Math.max(font.getStringWidth(text, 10.0F) + 32.0F + 8.0F + 5.5F, 110.0F);
   }

   private int color() {
      this.ensureModules();
      return this.getTargetHud().getSyncWithModuleListSetting().getValue() ? this.getHudColor(0.0F, this.hudModule, HUD.ColorMode.SYNC, HudColors.getPrimaryColor(), HudColors.getSecondaryColor()) : this.getTargetHud().getMoonColorSetting().getValue();
   }

   private void ensureModules() {
      if (this.hudModule == null || this.effectsManager == null) {
         this.hudModule = MoonClient.getInstance().getModuleManager().getByClass(HUD.class);
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }
   }

   private int getHudColor(float floatValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
      return this.getAnimatedHudColor(floatValue, 4500.0, hUD, colorMode, value, value2);
   }

   private int getAnimatedHudColor(float floatValue, double doubleValue, HUD hUD, HUD.ColorMode colorMode, int value, int value2) {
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
