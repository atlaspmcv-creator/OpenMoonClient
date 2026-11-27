import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.g;

public class EspGlowRenderer extends EspElementRenderer {
   private final EspGlowEntityPass entityPass;
   private final EspGlowMaskPass maskPass;
   private final EspGlowBlurPass blurPass;
   private final EspBloomPass bloomPass;

   public EspGlowRenderer(ESP eSP, EspGlowEntityPass espGlowEntityPass) {
      super(eSP);
      this.entityPass = espGlowEntityPass;
      this.maskPass = new EspGlowMaskPass(eSP);
      this.blurPass = new EspGlowBlurPass(eSP);
      this.bloomPass = new EspBloomPass(eSP);
   }

   @Override
   public void render() {
      boolean flag = this.isBloom();
      MoonFramebuffer moonFramebuffer = flag ? this.bloomPass.getCompositeFramebuffer() : this.blurPass.getBaseFramebuffer();
      ScaledResolution scaledResolution = ScaledResolutionManager.getScaledResolution();
      double doubleValue = scaledResolution.getScaledWidth_double();
      double doubleValue2 = scaledResolution.getScaledHeight_double();
      double doubleValue3 = 0.0;
      double doubleValue4 = 0.0;
      double doubleValue5 = 0.0;
      double doubleValue6 = 1.0;
      double doubleValue7 = 1.0;
      double doubleValue8 = 0.0;
      GlStateManager.resetColor();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.RH();
      GlStateManager.LH();
      GlStateManager.enableTexture2D();
      GlStateManager.alphaFunc(516, 0.0F);
      if (flag) {
         GlStateManager.Rz();
         GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
      } else {
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      }

      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.aqF);
      worldRenderer.pos(doubleValue3, doubleValue4 + doubleValue2, 0.0).tex(doubleValue5, doubleValue8).endVertex();
      worldRenderer.pos(doubleValue3 + doubleValue, doubleValue4 + doubleValue2, 0.0).tex(doubleValue6, doubleValue8).endVertex();
      worldRenderer.pos(doubleValue3 + doubleValue, doubleValue4, 0.0).tex(doubleValue6, doubleValue7).endVertex();
      worldRenderer.pos(doubleValue3, doubleValue4, 0.0).tex(doubleValue5, doubleValue7).endVertex();
      moonFramebuffer.bindFramebufferTexture();
      tessellator.draw();
      GlStateManager.bindTexture(0);
      if (flag) {
         GlStateManager.LH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      }

      GlStateManager.alphaFunc(516, 0.1F);
   }

   @Override
   public void buildRenderTasks() {
      this.maskPass.render(this.entityPass.getGlowFramebuffer(), this.entityPass.getProjectionMatrix());
      if (this.isBloom()) {
         this.bloomPass.render(this.entityPass.getGlowFramebuffer(), this.maskPass.getOutputFramebuffer());
      } else {
         this.blurPass.render(this.entityPass.getGlowFramebuffer(), this.maskPass.getOutputFramebuffer());
      }
   }

   private boolean isBloom() {
      return this.getEsp().getGlowBlurType().getValue() == ESP.GlowBlurType.BLOOM;
   }

   @Override
   public void clearRenderTasks() {
   }

   @Override
   public boolean isVisible() {
      return true;
   }

   public int getTargetFramerate() {
      return Math.max(Minecraft.IC() / 5, g.awX().aTa());
   }
}
