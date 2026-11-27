import lombok.Generated;

public abstract class KawaseDispatcher extends ShaderDispatcher {
   protected final Uniform textureUniform = Uniform.builder().name("kawase.texture").shader(() -> this.shader).build();
   protected final Uniform offsetUniform = Uniform.builder().name("kawase.offset").shader(() -> this.shader).build();
   protected final Uniform texelSizeUniform = Uniform.builder().name("kawase.texelSize").shader(() -> this.shader).build();
   protected final Uniform alphaUniform = Uniform.builder().name("kawase.alpha").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.textureUniform.link();
      this.offsetUniform.link();
      this.texelSizeUniform.link();
      this.alphaUniform.link();
   }

   @Override
   public void render(RenderTaskState renderTaskState) {
      this.writeQuadVertices(renderTaskState);
      super.render(renderTaskState);
   }

   @Generated
   public Uniform getTextureUniform() {
      return this.textureUniform;
   }

   @Generated
   public Uniform getOffsetUniform() {
      return this.offsetUniform;
   }

   @Generated
   public Uniform getTexelSizeUniform() {
      return this.texelSizeUniform;
   }

   @Generated
   public Uniform getAlphaUniform() {
      return this.alphaUniform;
   }
}
