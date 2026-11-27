import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL20;

public class LegacyRenderBackend implements RenderBackend {
   private static final String positionAttribute = "position";

   @Override
   public String name() {
      return "legacy (OpenGL 2.1)";
   }

   @Override
   public String getShaderSource(int value, String text) {
      return LegacyShaderConverter.convert(value, text);
   }

   @Override
   public void bindShaderLocations(int value, boolean flag) {
      GL20.glBindAttribLocation(value, 0, "position");
   }

   @Override
   public VertexArrayObject createVertexArray() {
      return LegacyVertexArray.instance;
   }

   @Override
   public void unbindVertexArray() {
   }

   @Override
   public boolean isCoreProfile() {
      return false;
   }

   @Override
   public void attachFramebufferTexture(int value, int value2) {
      OpenGlHelper.glFramebufferTexture2D(OpenGlHelper.aln, value, 3553, value2, 0);
   }

   @Override
   public int getGlslVersion() {
      return 13;
   }

   @Override
   public String getVersionDirective() {
      return "#version 120";
   }
}
