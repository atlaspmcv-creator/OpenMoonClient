import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class TextureShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(TintedTextureRect.class).aI("texture").aK("texture").aJ("texture").vg();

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
