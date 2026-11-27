import lombok.Generated;
import org.lwjgl.opengl.GL20;

public class TextureRoundShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(RoundedTextureRect.class).aI("rounded_texture").aK("rounded_texture").aJ("rounded_texture").vg();
   protected final Uniform smoothnessUniform = Uniform.xJ().aV("smoothness").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.smoothnessUniform.tU();
      int value = GL20.glGetUniformLocation(this.shader.xI(), "tex");
      GL20.glUniform1i(value, 0);
   }

   @Override
   protected void updateUniforms() {
      this.smoothnessUniform.bk(0.7F / ScaledResolutionManager.getScaledResolution().getScaleFactor());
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
