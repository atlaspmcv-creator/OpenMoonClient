import lombok.Generated;

public class GlowUpDispatcher extends KawaseDispatcher {
   protected final Uniform stencilUniform = Uniform.builder().name("kawase.stencil").shader(() -> this.shader).build();
   protected final Uniform doStencilUniform = Uniform.builder().name("kawase.doStencil").shader(() -> this.shader).build();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("glow_up").setFragment("glow_up").build();

   @Override
   protected void setupUniforms() {
      this.stencilUniform.link();
      this.doStencilUniform.link();
      super.setupUniforms();
   }

   @Override
   protected void updateUniforms() {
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
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
