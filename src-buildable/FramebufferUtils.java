import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class FramebufferUtils {
   public static final int defaultMipmapLevel = 0;

   private FramebufferUtils() {
   }

   public static void resize(Framebuffer framebuffer, int value, int value2) {
      resize(framebuffer, value, value2, 0);
   }

   public static void resize(Framebuffer framebuffer, int value, int value2, int value3) {
      if (framebuffer.aH(value, value2)) {
         framebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
         framebuffer.setFramebufferFilter(9729);
         if (value3 != 0) {
            framebuffer.ej(value3);
         }
      }
   }

   public static void clear() {
      GL11.glColorMask(true, true, true, true);
      GlStateManager.colorMask(true, true, true, true);
      GlStateManager.clearColor(0.0F, 0.0F, 0.0F, 0.0F);
      GlStateManager.clear(16384);
   }
}
