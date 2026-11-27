import com.moon.scripting.api.functions.render.StatesRenderFunctions;
import net.minecraft.client.renderer.GlStateManager;

public class StatesRenderFunctionsLua implements StatesRenderFunctions {
   public void enable_depth() {
      GlStateManager.enableDepth();
   }

   public void disable_depth() {
      GlStateManager.disableDepth();
   }

   public void enable_blend() {
      GlStateManager.RH();
   }

   public void disable_blend() {
      GlStateManager.RG();
   }

   public void blend_func(int value, int value2) {
      GlStateManager.blendFunc(value, value2);
   }

   public void blend_func_separate(int value, int value2, int value3, int value4) {
      GlStateManager.tryBlendFuncSeparate(value, value2, value3, value4);
   }
}
