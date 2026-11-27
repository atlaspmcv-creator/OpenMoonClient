import lombok.Generated;

public class KawaseUpDispatcher extends KawaseDispatcher {
   protected final Uniform espUniform = Uniform.builder().name("kawase.esp").shader(() -> this.shader).build();
   protected final Uniform depthUniform = Uniform.builder().name("kawase.depth").shader(() -> this.shader).build();
   protected final Uniform stencilUniform = Uniform.builder().name("kawase.stencil").shader(() -> this.shader).build();
   protected final Uniform doStencilUniform = Uniform.builder().name("kawase.doStencil").shader(() -> this.shader).build();
   protected final Uniform timeUniform = Uniform.builder().name("kawase.time").shader(() -> this.shader).build();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_up").setFragment("kawase_up").build();

   @Override
   protected void setupUniforms() {
      this.espUniform.link();
      this.timeUniform.link();
      this.depthUniform.link();
      this.stencilUniform.link();
      this.doStencilUniform.link();
      super.setupUniforms();
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   public Uniform getEspUniform() {
      return this.espUniform;
   }

   @Generated
   public Uniform getDepthUniform() {
      return this.depthUniform;
   }

   @Generated
   public Uniform getStencilUniform() {
      return this.stencilUniform;
   }

   @Generated
   public Uniform getDoStencilUniform() {
      return this.doStencilUniform;
   }

   @Generated
   public Uniform getTimeUniform() {
      return this.timeUniform;
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
