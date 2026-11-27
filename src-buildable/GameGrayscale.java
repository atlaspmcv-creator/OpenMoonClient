import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class GameGrayscale {
   private final Framebuffer Rs = new Framebuffer(1, 1, false);

   public void bx(float floatValue) {
      if (!(floatValue <= 0.001F) && OpenGlHelper.isFramebufferEnabled()) {
         Minecraft mc = Minecraft.getMinecraft();
         Framebuffer framebuffer = mc.getFramebuffer();
         this.Rs.aH(mc.displayWidth, mc.displayHeight);
         framebuffer.bindFramebuffer(true);
         GlStateManager.bindTexture(this.Rs.framebufferTexture);
         GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, mc.displayWidth, mc.displayHeight);
         GlStateManager.bindTexture(0);
         boolean flag = GL11.glIsEnabled(2929);
         GlStateManager.disableDepth();
         GlStateManager.RG();
         RenderTask task = RenderTask.tf().b(ShaderType.GRAYSCALE).tm();
         if (task.th() instanceof GrayscaleShader grayscaleShader) {
            grayscaleShader.tX().xH();
            grayscaleShader.vq().at(TextureUnits.getTextureUnit0());
            GL13.glActiveTexture(TextureUnits.getGlTextureUnit0());
            GlStateManager.bindTexture(this.Rs.framebufferTexture);
            grayscaleShader.vL().bk(Math.min(1.0F, floatValue));
            GL13.glActiveTexture(33984);
         }

         task.render();
         GL13.glActiveTexture(TextureUnits.getGlTextureUnit0());
         GlStateManager.bindTexture(0);
         GL13.glActiveTexture(33984);
         GlStateManager.RH();
         if (flag) {
            GlStateManager.enableDepth();
         }
      }
   }
}
