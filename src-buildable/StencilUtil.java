import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class StencilUtil {
   public static void beginMask(boolean flag) {
      GL11.glClearStencil(0);
      GL11.glClear(1024);
      GL11.glEnable(2960);
      GL11.glStencilFunc(518, 1, 1);
      GL11.glStencilOp(7680, 7680, 7681);
      if (!flag) {
         GlStateManager.colorMask(false, false, false, false);
      }
   }

   public static void endMask(boolean flag) {
      GlStateManager.RH();
      GL11.glStencilFunc(flag ? 515 : 517, 1, 1);
      GL11.glStencilOp(7680, 7680, 7680);
      GlStateManager.colorMask(true, true, true, true);
   }

   public static void clear() {
      GlStateManager.RH();
      GlStateManager.blendFunc(770, 771);
      GL11.glDisable(2960);
   }
}
