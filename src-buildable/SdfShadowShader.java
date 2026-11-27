import lombok.Generated;

public class SdfShadowShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(RoundedRect.class).aI("rounded_rectangle").aK("sdf_shadow").aJ("sdf_shadow").vg();
   private final Uniform sigmaUniform = Uniform.xJ().aV("shadowSigma").b(() -> this.shader).xL();
   private final Uniform extentUniform = Uniform.xJ().aV("shadowExtent").b(() -> this.shader).xL();
   private final Uniform strengthUniform = Uniform.xJ().aV("shadowStrength").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.sigmaUniform.tU();
      this.extentUniform.tU();
      this.strengthUniform.tU();
   }

   @Override
   protected void updateUniforms() {
      this.sigmaUniform.bk(SdfShadow.xM());
      this.extentUniform.bk(SdfShadow.xN());
      this.strengthUniform.bk(SdfShadow.strength());
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
