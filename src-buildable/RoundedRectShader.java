import lombok.Generated;

public class RoundedRectShader extends ShaderDispatcher {
   private final ShaderDefinition definition = ShaderDefinition.builder().setCommandClass(RoundedRect.class).setAttributes("rounded_rectangle").setVertex("rounded_rectangle").setFragment("rounded_rectangle").build();
   protected final Uniform smoothnessUniform = Uniform.builder().name("smoothness").shader(() -> this.shader).build();

   @Override
   public ShaderDispatcher getFallbackDispatcher() {
      return ShaderRegistry.getDispatcher(ShaderType.SDF_SHADOW);
   }

   @Override
   protected void setupUniforms() {
      this.smoothnessUniform.link();
   }

   @Override
   protected void updateUniforms() {
      this.smoothnessUniform.set1f(0.7F / ScaledResolutionManager.getScaledResolution().getScaleFactor());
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
