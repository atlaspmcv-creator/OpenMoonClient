import lombok.Generated;

public class KawaseUpDispatcher extends KawaseDispatcher {
   protected final Uniform espUniform = Uniform.xJ().aV("kawase.esp").b(() -> this.shader).xL();
   protected final Uniform depthUniform = Uniform.xJ().aV("kawase.depth").b(() -> this.shader).xL();
   protected final Uniform stencilUniform = Uniform.xJ().aV("kawase.stencil").b(() -> this.shader).xL();
   protected final Uniform doStencilUniform = Uniform.xJ().aV("kawase.doStencil").b(() -> this.shader).xL();
   protected final Uniform timeUniform = Uniform.xJ().aV("kawase.time").b(() -> this.shader).xL();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("kawase").aK("kawase_up").aJ("kawase_up").vg();

   @Override
   protected void setupUniforms() {
      this.espUniform.tU();
      this.timeUniform.tU();
      this.depthUniform.tU();
      this.stencilUniform.tU();
      this.doStencilUniform.tU();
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
