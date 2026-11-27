import lombok.Generated;

public class OutlineRoundedRectangleDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ()
      .g(RoundedOutline.class)
      .aI("outline_rounded_rectangle")
      .aK("outline_rounded_rectangle")
      .aJ("outline_rounded_rectangle")
      .vg();
   protected final Uniform smoothnessUniform = Uniform.xJ().aV("smoothness").b(() -> this.shader).xL();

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
      return this.shaderDefinition;
   }

   @Generated
   public Uniform getSmoothnessUniform() {
      return this.smoothnessUniform;
   }
}
