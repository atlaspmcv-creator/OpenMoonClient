import lombok.Generated;

public class KawaseFogDispatcher extends KawaseDispatcher {
   protected final Uniform depthUniform = Uniform.builder().name("kawaseFog.depth").shader(() -> this.shader).build();
   protected final Uniform blurUniform = Uniform.builder().name("kawaseFog.blur").shader(() -> this.shader).build();
   protected final Uniform distanceUniform = Uniform.builder().name("kawaseFog.distance").shader(() -> this.shader).build();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_fog").setFragment("kawase_fog").build();

   @Override
   protected void setupUniforms() {
      this.depthUniform.link();
      this.blurUniform.link();
      this.distanceUniform.link();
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
