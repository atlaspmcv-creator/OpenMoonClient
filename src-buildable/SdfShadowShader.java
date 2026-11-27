import lombok.Generated;

public class SdfShadowShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(RoundedRect.class).setAttributes("rounded_rectangle").setVertex("sdf_shadow").setFragment("sdf_shadow").build();
   private final Uniform sigmaUniform = Uniform.builder().name("shadowSigma").shader(() -> this.shader).build();
   private final Uniform extentUniform = Uniform.builder().name("shadowExtent").shader(() -> this.shader).build();
   private final Uniform strengthUniform = Uniform.builder().name("shadowStrength").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.sigmaUniform.link();
      this.extentUniform.link();
      this.strengthUniform.link();
   }

   @Override
   protected void updateUniforms() {
      this.sigmaUniform.set1f(SdfShadow.getRadius());
      this.extentUniform.set1f(SdfShadow.getSpread());
      this.strengthUniform.set1f(SdfShadow.strength());
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
