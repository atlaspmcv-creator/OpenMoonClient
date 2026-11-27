import lombok.Generated;

public class KawaseStencilDispatcher extends KawaseDispatcher {
   protected final Uniform stencilUniform = Uniform.builder().name("kawaseStencil.stencil").shader(() -> this.shader).build();
   protected final Uniform textureUniform = Uniform.builder().name("kawaseStencil.texture").shader(() -> this.shader).build();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("kawase").setVertex("kawase_stencil").setFragment("kawase_stencil").build();

   @Override
   protected void setupUniforms() {
      this.stencilUniform.link();
      this.textureUniform.link();
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   public Uniform getStencilUniform() {
      return this.stencilUniform;
   }

   @Generated
   public Uniform getTextureUniform() {
      return this.textureUniform;
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
