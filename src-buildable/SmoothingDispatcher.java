import lombok.Generated;

public class SmoothingDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().aI("smoothing").aK("smoothing").aJ("smoothing").vg();
   private final Uniform texUniform = Uniform.xJ().aV("tex").b(() -> this.shader).xL();
   private final Uniform texelSizeUniform = Uniform.xJ().aV("texelSize").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.texUniform.tU();
      this.texelSizeUniform.tU();
   }

   @Override
   protected void updateUniforms() {
   }

   @Override
   public void render(RenderTaskState renderTaskState) {
      this.a(renderTaskState);
      super.render(renderTaskState);
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }

   @Generated
   public Uniform getTexUniform() {
      return this.texUniform;
   }

   @Generated
   public Uniform getTexelSizeUniform() {
      return this.texelSizeUniform;
   }
}
