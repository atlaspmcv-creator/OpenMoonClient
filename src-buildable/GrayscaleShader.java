import lombok.Generated;

public class GrayscaleShader extends KawaseDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_down").setFragment("grayscale").build();

   @Override
   protected void setupUniforms() {
      this.textureUniform.link();
      this.alphaUniform.link();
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
