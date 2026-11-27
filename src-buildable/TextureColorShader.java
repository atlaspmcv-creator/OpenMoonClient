import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class TextureColorShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(TintedTextureRect.class).setAttributes("texture").setVertex("texture_col").setFragment("texture_col").build();

   @Override
   protected void setupUniforms() {
      int value = GL20.glGetUniformLocation(this.shader.getProgramId(), "tex");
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
