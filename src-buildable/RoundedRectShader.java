import lombok.Generated;

public class RoundedRectShader extends ShaderDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.uZ().g(RoundedRect.class).aI("rounded_rectangle").aK("rounded_rectangle").aJ("rounded_rectangle").vg();
   protected final Uniform smoothnessUniform = Uniform.xJ().aV("smoothness").b(() -> this.shader).xL();

   @Override
   public ShaderDispatcher getFallbackDispatcher() {
      return ShaderRegistry.c(ShaderType.SDF_SHADOW);
   }

   @Override
   protected void setupUniforms() {
      this.smoothnessUniform.tU();
   }

   @Override
   protected void updateUniforms() {
      this.smoothnessUniform.bk(0.7F / ScaledResolutionManager.getScaledResolution().getScaleFactor());
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.definition;
   }

   @Generated
   public Uniform getSmoothnessUniform() {
      return this.smoothnessUniform;
   }
}
