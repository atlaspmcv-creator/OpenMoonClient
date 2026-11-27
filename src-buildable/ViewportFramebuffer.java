import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;

public class ViewportFramebuffer extends Framebuffer {
   private int viewportX;
   private int viewportY;
   private int viewportWidth = 1;
   private int viewportHeight = 1;

   public ViewportFramebuffer(boolean flag) {
      super(1, 1, flag);
   }

   public void setViewport(int value, int value2, int value3, int value4) {
      this.viewportX = value;
      this.viewportY = value2;
      this.viewportWidth = value3;
      this.viewportHeight = value4;
   }

   public void z(boolean flag) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         OpenGlHelper.glBindFramebuffer(OpenGlHelper.aln, this.framebufferObject);
         if (flag) {
            GlStateManager.viewport(-this.viewportX, -this.viewportY, this.viewportWidth, this.viewportHeight);
         }
      }
   }
}
