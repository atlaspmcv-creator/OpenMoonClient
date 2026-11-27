import lombok.Generated;

public class KawaseStencilDispatcher extends KawaseDispatcher {
   protected final Uniform stencilUniform = Uniform.xJ().aV("kawaseStencil.stencil").b(() -> this.shader).xL();
   protected final Uniform textureUniform = Uniform.xJ().aV("kawaseStencil.texture").b(() -> this.shader).xL();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("kawase").aK("kawase_stencil").aJ("kawase_stencil").vg();

   @Override
   protected void setupUniforms() {
      this.stencilUniform.tU();
      this.textureUniform.tU();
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
