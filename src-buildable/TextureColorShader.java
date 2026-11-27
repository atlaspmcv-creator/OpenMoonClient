import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class TextureColorShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(TintedTextureRect.class).aI("texture").aK("texture_col").aJ("texture_col").vg();

   @Override
   protected void setupUniforms() {
      int value = GL20.glGetUniformLocation(this.shader.xI(), "tex");
      GL20.glUniform1i(value, 0);
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
