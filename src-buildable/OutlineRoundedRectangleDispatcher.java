import lombok.Generated;

public class OutlineRoundedRectangleDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder()
      .setCommandClass(RoundedOutline.class)
      .setAttributes("outline_rounded_rectangle")
      .setVertex("outline_rounded_rectangle")
      .setFragment("outline_rounded_rectangle")
      .build();
   protected final Uniform smoothnessUniform = Uniform.builder().name("smoothness").shader(() -> this.shader).build();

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
      return this.shaderDefinition;
   }

   @Generated
   public Uniform getSmoothnessUniform() {
      return this.smoothnessUniform;
   }
}
