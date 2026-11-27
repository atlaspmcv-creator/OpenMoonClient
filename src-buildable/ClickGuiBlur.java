import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public class ClickGuiBlur {
   public static final int maxRadius = 8;
   private static final BlendState blendState = new BlendState(true, 770, 771, 1, 771);
   private static final float radiusScale = 2.5F;
   private final Framebuffer sceneFramebuffer = new Framebuffer(1, 1, true);
   private final Framebuffer captureFramebuffer = new Framebuffer(1, 1, false);
   private final KawaseBlur kawaseBlur = new KawaseBlur(1, 0);
   private Framebuffer previousFramebuffer;

   public static boolean isSupported() {
      return OpenGlHelper.isFramebufferEnabled() && !GlStateManager.Si();
   }

   public boolean captureScene() {
      Minecraft mc = Minecraft.getMinecraft();
      if (isSupported() && this.previousFramebuffer == null) {
         FramebufferUtils.resize(this.sceneFramebuffer, mc.displayWidth, mc.displayHeight);
         this.previousFramebuffer = mc.getFramebuffer();
         mc.c(this.sceneFramebuffer);
         this.sceneFramebuffer.bindFramebuffer(true);
         GL11.glColorMask(true, true, true, true);
         GlStateManager.colorMask(true, true, true, true);
         GL11.glDepthMask(true);
         GlStateManager.depthMask(true);
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GL11.glClearDepth(1.0);
         GL11.glClearStencil(0);
         GL11.glClear(17664);
         GlStateManager.clearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GlStateManager.clearDepth(1.0);
         GlStateManager.a(blendState);
         return true;
      } else {
         return false;
      }
   }

   public void applyBlur(float floatValue) {
      Minecraft mc = Minecraft.getMinecraft();
      GlStateManager.Sj();
      mc.c(this.previousFramebuffer);
      Framebuffer framebuffer = this.previousFramebuffer;
      this.previousFramebuffer = null;
      floatValue = Math.max(0.0F, Math.min(8.0F, floatValue));
      int value = this.kawaseBlur.renderPyramid(this.sceneFramebuffer.framebufferTexture, mc.displayWidth, mc.displayHeight, floatValue, 2.5F);
      framebuffer.bindFramebuffer(true);
      GlStateManager.RH();
      GlStateManager.enableTexture2D();
      GlStateManager.Rz();
      GlStateManager.disableDepth();
      GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
      FramebufferBlit.blitToScreen(value, 1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.bindTexture(0);
      GlStateManager.enableDepth();
      GlStateManager.LH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
   }

   public void blurContent(int value, Runnable runnable) {
      Minecraft mc = Minecraft.getMinecraft();
      Framebuffer framebuffer = mc.getFramebuffer();
      FramebufferUtils.resize(this.captureFramebuffer, mc.displayWidth, mc.displayHeight);
      this.captureFramebuffer.framebufferClear();
      this.captureFramebuffer.bindFramebuffer(true);
      runnable.run();
      framebuffer.bindFramebuffer(true);
      KawaseBlur.compositeMasked(value, this.captureFramebuffer.framebufferTexture);
   }
}
