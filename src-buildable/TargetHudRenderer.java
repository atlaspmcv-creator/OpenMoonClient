import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public abstract class TargetHudRenderer {
   protected static final Minecraft mc = Minecraft.getMinecraft();
   private TargetHud targetHud;
   private KillAura killAura;
   protected float width;
   protected float height;
   protected final BlurTransition.a blurTransition = new BlurTransition.a();

   public abstract void render();

   public abstract void E(boolean flag);

   public abstract void onRender2D();

   protected float x() {
      return this.targetHud.getXSetting().getValue();
   }

   protected float y() {
      return this.targetHud.getYSetting().getValue();
   }

   protected EntityPlayer getTargetPlayer() {
      this.initKillAura();
      if (mc.currentScreen instanceof GuiChat) {
         return mc.thePlayer;
      } else {
         return this.killAura.getTargetSelector().getTarget() instanceof EntityPlayer player && this.killAura.isEnabled() ? player : null;
      }
   }

   protected boolean isVisible() {
      return this.targetHud != null && this.targetHud.getBlurAnimationSetting().getValue();
   }

   public void renderEntity(float floatValue, float floatValue2, int value, float floatValue3, float floatValue4, EntityLivingBase entity) {
      GlStateManager.enableColorMaterial();
      GlStateManager.pushMatrix();
      GlStateManager.enableDepth();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 255.0F);
      GlStateManager.translate(floatValue, floatValue2, 50.0F);
      GlStateManager.scale(-value, value, value);
      GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
      float floatValue5 = entity.renderYawOffset;
      float floatValue6 = entity.rotationYaw;
      float floatValue7 = entity.rotationPitch;
      float floatValue8 = entity.prevRotationYawHead;
      float floatValue9 = entity.rotationYawHead;
      GlStateManager.rotate(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.enableStandardItemLighting();
      GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(-((float)Math.atan(floatValue4 / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
      entity.renderYawOffset = floatValue3;
      entity.rotationYaw = floatValue3;
      entity.rotationPitch = -floatValue4;
      entity.rotationYawHead = floatValue3;
      entity.prevRotationYawHead = floatValue3;
      GlStateManager.translate(0.0F, 0.0F, 0.0F);
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      renderManager.setPlayerViewY(180.0F);
      renderManager.setRenderShadow(false);
      renderManager.renderEntityWithPosYaw(entity, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      renderManager.setRenderShadow(true);
      entity.renderYawOffset = floatValue5;
      entity.rotationYaw = floatValue6;
      entity.rotationPitch = floatValue7;
      entity.prevRotationYawHead = floatValue8;
      entity.rotationYawHead = floatValue9;
      GlStateManager.popMatrix();
      RenderHelper.disableStandardItemLighting();
      GlStateManager.disableRescaleNormal();
      GlStateManager.setActiveTexture(OpenGlHelper.alC);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.alB);
   }

   private void initKillAura() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }
   }

   @Generated
   public TargetHud getTargetHud() {
      return this.targetHud;
   }

   @Generated
   public KillAura getKillAura() {
      return this.killAura;
   }

   @Generated
   public float width() {
      return this.width;
   }

   @Generated
   public float height() {
      return this.height;
   }

   @Generated
   public BlurTransition.a getBlurTransition() {
      return this.blurTransition;
   }

   @Generated
   public TargetHudRenderer setTargetHud(TargetHud targetHud) {
      this.targetHud = targetHud;
      return this;
   }

   @Generated
   public TargetHudRenderer setKillAura(KillAura killAura) {
      this.killAura = killAura;
      return this;
   }

   @Generated
   public TargetHudRenderer Q(float floatValue) {
      this.width = floatValue;
      return this;
   }

   @Generated
   public TargetHudRenderer R(float floatValue) {
      this.height = floatValue;
      return this;
   }
}
