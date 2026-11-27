import lombok.Generated;

public class JumpFloodOutlineBaseDispatcher extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(TexturedRect.class).setAttributes("flood_base").setVertex("flood_base").setFragment("flood_base").build();
   protected final Uniform textureUniform = Uniform.builder().name("tex").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.textureUniform.link();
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
   public Uniform getTextureUniform() {
      return this.textureUniform;
   }
}
