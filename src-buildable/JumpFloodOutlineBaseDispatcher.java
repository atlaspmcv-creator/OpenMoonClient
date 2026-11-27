import lombok.Generated;

public class JumpFloodOutlineBaseDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(TexturedRect.class).aI("flood_base").aK("flood_base").aJ("flood_base").vg();
   protected final Uniform textureUniform = Uniform.xJ().aV("tex").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.textureUniform.tU();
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
   public Uniform getTextureUniform() {
      return this.textureUniform;
   }
}
