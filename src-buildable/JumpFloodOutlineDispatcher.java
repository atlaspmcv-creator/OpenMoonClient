import lombok.Generated;

public class JumpFloodOutlineDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(TexturedRect.class).setAttributes("flood").setVertex("flood").setFragment("flood").build();
   protected final Uniform texUniform = Uniform.builder().name("tex").shader(() -> this.shader).build();
   protected final Uniform magicTexUniform = Uniform.builder().name("magicTex").shader(() -> this.shader).build();
   protected final Uniform jumpDistanceUniform = Uniform.builder().name("u_jumpDistance").shader(() -> this.shader).build();
   protected final Uniform paramsUniform = Uniform.builder().name("fuck").shader(() -> this.shader).build();
   protected final Uniform texelSizeUniform = Uniform.builder().name("texelSize").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.texUniform.link();
      this.jumpDistanceUniform.link();
      this.paramsUniform.link();
      this.magicTexUniform.link();
      this.texelSizeUniform.link();
   }

   @Override
   protected void updateUniforms() {
   }

   @Override
   public void render(RenderTaskState renderTaskState) {
      this.writeQuadVertices(renderTaskState);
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
