import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class MsdfDispatcher extends ShaderDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.builder().setCommandClass(GlyphQuad.class).setAttributes("msdf").setVertex("msdf").setFragment("msdf").build();

   @Override
   protected void setupUniforms() {
      int value = GL20.glGetUniformLocation(this.shader.getProgramId(), "tex");
      int value2 = GL20.glGetUniformLocation(this.shader.getProgramId(), "fontWeight");
      int value3 = GL20.glGetUniformLocation(this.shader.getProgramId(), "textureSize");
      int value4 = GL20.glGetUniformLocation(this.shader.getProgramId(), "smoothness");
      GL20.glUniform1i(value, 0);
      GL20.glUniform1f(value4, 0.5F);
      GL20.glUniform1f(value2, 1.0F);
      GL20.glUniform2f(value3, 2964.0F, 2964.0F);
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }
}
