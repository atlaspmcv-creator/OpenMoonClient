import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public class ClickGuiBlur {
   public static final int Rt = 8;
   private static final BlendState Ru = new BlendState(true, 770, 771, 1, 771);
   private static final float Rv = 2.5F;
   private final Framebuffer Rw = new Framebuffer(1, 1, true);
   private final Framebuffer Rx = new Framebuffer(1, 1, false);
   private final KawaseBlur Ry = new KawaseBlur(1, 0);
   private Framebuffer Rz;

   public static boolean pO() {
      return OpenGlHelper.isFramebufferEnabled() && !GlStateManager.Si();
   }

   public boolean Ay() {
      Minecraft mc = Minecraft.getMinecraft();
      if (pO() && this.Rz == null) {
         FramebufferUtils.resize(this.Rw, mc.displayWidth, mc.displayHeight);
         this.Rz = mc.getFramebuffer();
         mc.c(this.Rw);
         this.Rw.bindFramebuffer(true);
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
         GlStateManager.a(Ru);
         return true;
      } else {
         return false;
      }
   }

   public void by(float floatValue) {
      Minecraft mc = Minecraft.getMinecraft();
      GlStateManager.Sj();
      mc.c(this.Rz);
      Framebuffer framebuffer = this.Rz;
      this.Rz = null;
      floatValue = Math.max(0.0F, Math.min(8.0F, floatValue));
      int value = this.Ry.a(this.Rw.framebufferTexture, mc.displayWidth, mc.displayHeight, floatValue, 2.5F);
      framebuffer.bindFramebuffer(true);
      GlStateManager.RH();
      GlStateManager.enableTexture2D();
      GlStateManager.Rz();
      GlStateManager.disableDepth();
      GlStateManager.tryBlendFuncSeparate(1, 771, 1, 771);
      FramebufferBlit.a(value, 1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.bindTexture(0);
      GlStateManager.enableDepth();
      GlStateManager.LH();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
   }

   public void a(int value, Runnable runnable) {
      Minecraft mc = Minecraft.getMinecraft();
      Framebuffer framebuffer = mc.getFramebuffer();
      FramebufferUtils.resize(this.Rx, mc.displayWidth, mc.displayHeight);
      this.Rx.framebufferClear();
      this.Rx.bindFramebuffer(true);
      runnable.run();
      framebuffer.bindFramebuffer(true);
      KawaseBlur.k(value, this.Rx.framebufferTexture);
   }
}
