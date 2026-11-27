import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class TextureRoundShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(RoundedTextureRect.class).setAttributes("rounded_texture").setVertex("rounded_texture").setFragment("rounded_texture").build();
   protected final Uniform smoothnessUniform = Uniform.builder().name("smoothness").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.smoothnessUniform.link();
      int value = GL20.glGetUniformLocation(this.shader.getProgramId(), "tex");
      GL20.glUniform1i(value, 0);
   }

   @Override
   protected void updateUniforms() {
      this.smoothnessUniform.set1f(0.7F / ScaledResolutionManager.getScaledResolution().getScaleFactor());
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }

   @Generated
   public Uniform getSmoothnessUniform() {
      return this.smoothnessUniform;
   }
}
