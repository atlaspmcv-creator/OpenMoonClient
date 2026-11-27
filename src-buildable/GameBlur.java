import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public class GameBlur {
   private static final int Qn = 3;
   private final KawaseBlur Qo = new KawaseBlur(0, 0);
   private final Framebuffer Qp = new Framebuffer(1, 1, false);

   public void j(float floatValue, float floatValue2) {
      if (!(floatValue <= 0.001F) && OpenGlHelper.isFramebufferEnabled()) {
         Minecraft mc = Minecraft.getMinecraft();
         Framebuffer framebuffer = mc.getFramebuffer();
         FramebufferUtils.resize(this.Qp, mc.displayWidth, mc.displayHeight);
         boolean flag = GL11.glIsEnabled(2929);
         GlStateManager.disableDepth();
         float floatValue3 = Math.max(0.0F, floatValue2 * Math.min(1.0F, floatValue));
         this.Qo.a(framebuffer.framebufferTexture, mc.displayWidth, mc.displayHeight, this.Qp, 3, floatValue3);
         framebuffer.bindFramebuffer(true);
         GlStateManager.RH();
         GlStateManager.enableTexture2D();
         GlStateManager.Rz();
         GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
         FramebufferBlit.a(this.Qp.framebufferTexture, 1.0F, 1.0F, 1.0F, Math.min(1.0F, floatValue));
         GlStateManager.bindTexture(0);
         GlStateManager.LH();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         if (flag) {
            GlStateManager.enableDepth();
         }
      }
   }
}
