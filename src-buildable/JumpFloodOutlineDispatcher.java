import lombok.Generated;

public class JumpFloodOutlineDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(TexturedRect.class).aI("flood").aK("flood").aJ("flood").vg();
   protected final Uniform texUniform = Uniform.xJ().aV("tex").b(() -> this.shader).xL();
   protected final Uniform magicTexUniform = Uniform.xJ().aV("magicTex").b(() -> this.shader).xL();
   protected final Uniform jumpDistanceUniform = Uniform.xJ().aV("u_jumpDistance").b(() -> this.shader).xL();
   protected final Uniform paramsUniform = Uniform.xJ().aV("fuck").b(() -> this.shader).xL();
   protected final Uniform texelSizeUniform = Uniform.xJ().aV("texelSize").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.texUniform.tU();
      this.jumpDistanceUniform.tU();
      this.paramsUniform.tU();
      this.magicTexUniform.tU();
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
   public Uniform getMagicTexUniform() {
      return this.magicTexUniform;
   }

   @Generated
   public Uniform getJumpDistanceUniform() {
      return this.jumpDistanceUniform;
   }

   @Generated
   public Uniform getParamsUniform() {
      return this.paramsUniform;
   }

   @Generated
   public Uniform getTexelSizeUniform() {
      return this.texelSizeUniform;
   }
}
