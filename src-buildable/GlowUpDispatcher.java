import lombok.Generated;

public class GlowUpDispatcher extends KawaseDispatcher {
   protected final Uniform stencilUniform = Uniform.xJ().aV("kawase.stencil").b(() -> this.shader).xL();
   protected final Uniform doStencilUniform = Uniform.xJ().aV("kawase.doStencil").b(() -> this.shader).xL();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("kawase").aK("glow_up").aJ("glow_up").vg();

   @Override
   protected void setupUniforms() {
      this.stencilUniform.tU();
      this.doStencilUniform.tU();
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
