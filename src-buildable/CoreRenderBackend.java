import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL32;

public class CoreRenderBackend implements RenderBackend {
   @Override
   public String name() {
      return "core (OpenGL 3.3)";
   }

   @Override
   public String getShaderSource(int value, String text) {
      return text;
   }

   @Override
   public void bindShaderLocations(int value, boolean flag) {
      GL30.glBindFragDataLocation(value, 0, "fragColor");
      if (flag) {
         GL30.glBindFragDataLocation(value, 1, "optionalColor");
      }
   }

   @Override
   public VertexArrayObject createVertexArray() {
      return new CoreVertexArray();
   }

   @Override
   public void unbindVertexArray() {
      GL30.glBindVertexArray(0);
   }

   @Override
   public boolean isCoreProfile() {
      return true;
   }

   @Override
   public void attachFramebufferTexture(int value, int value2) {
      GL32.glFramebufferTexture(OpenGlHelper.aln, value, value2, 0);
   }

   @Override
   public int getGlslVersion() {
      return 21;
   }

   @Override
   public String getVersionDirective() {
      return "#version 130";
   }
}
