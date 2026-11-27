import lombok.Generated;

public class KawaseFogDispatcher extends KawaseDispatcher {
   protected final Uniform depthUniform = Uniform.xJ().aV("kawaseFog.depth").b(() -> this.shader).xL();
   protected final Uniform blurUniform = Uniform.xJ().aV("kawaseFog.blur").b(() -> this.shader).xL();
   protected final Uniform distanceUniform = Uniform.xJ().aV("kawaseFog.distance").b(() -> this.shader).xL();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("kawase").aK("kawase_fog").aJ("kawase_fog").vg();

   @Override
   protected void setupUniforms() {
      this.depthUniform.tU();
      this.blurUniform.tU();
      this.distanceUniform.tU();
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   public Uniform getDepthUniform() {
      return this.depthUniform;
   }

   @Generated
   public Uniform getBlurUniform() {
      return this.blurUniform;
   }

   @Generated
   public Uniform getDistanceUniform() {
      return this.distanceUniform;
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
