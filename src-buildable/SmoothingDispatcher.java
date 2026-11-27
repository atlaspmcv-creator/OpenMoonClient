import lombok.Generated;

public class SmoothingDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setAttributes("smoothing").setVertex("smoothing").setFragment("smoothing").build();
   private final Uniform texUniform = Uniform.builder().name("tex").shader(() -> this.shader).build();
   private final Uniform texelSizeUniform = Uniform.builder().name("texelSize").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.texUniform.link();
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
   public Uniform getTexelSizeUniform() {
      return this.texelSizeUniform;
   }
}
