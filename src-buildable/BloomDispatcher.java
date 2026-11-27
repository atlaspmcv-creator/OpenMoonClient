import lombok.Generated;

public abstract class BloomDispatcher extends ShaderDispatcher {
   protected final Uniform textureUniform = Uniform.builder().name("bloom.texture").shader(() -> this.shader).build();
   protected final Uniform baseUniform = Uniform.builder().name("bloom.base").shader(() -> this.shader).build();
   protected final Uniform stencilUniform = Uniform.builder().name("bloom.stencil").shader(() -> this.shader).build();
   protected final Uniform texelSizeUniform = Uniform.builder().name("bloom.texelSize").shader(() -> this.shader).build();
   protected final Uniform radiusUniform = Uniform.builder().name("bloom.radius").shader(() -> this.shader).build();
   protected final Uniform opacityUniform = Uniform.builder().name("bloom.opacity").shader(() -> this.shader).build();
   protected final Uniform spreadUniform = Uniform.builder().name("bloom.spread").shader(() -> this.shader).build();
   protected final Uniform intensityUniform = Uniform.builder().name("bloom.intensity").shader(() -> this.shader).build();
   protected final Uniform premultiplyUniform = Uniform.builder().name("bloom.premultiply").shader(() -> this.shader).build();
   protected final Uniform doStencilUniform = Uniform.builder().name("bloom.doStencil").shader(() -> this.shader).build();

   @Override
   protected void setupUniforms() {
      this.textureUniform.link();
      this.baseUniform.link();
      this.stencilUniform.link();
      this.texelSizeUniform.link();
      this.radiusUniform.link();
      this.opacityUniform.link();
      this.spreadUniform.link();
      this.intensityUniform.link();
      this.premultiplyUniform.link();
      this.doStencilUniform.link();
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
   public Uniform getTextureUniform() {
      return this.textureUniform;
   }

   @Generated
   public Uniform getBaseUniform() {
      return this.baseUniform;
   }

   @Generated
   public Uniform getStencilUniform() {
      return this.stencilUniform;
   }

   @Generated
   public Uniform getTexelSizeUniform() {
      return this.texelSizeUniform;
   }

   @Generated
   public Uniform getRadiusUniform() {
      return this.radiusUniform;
   }

   @Generated
   public Uniform getOpacityUniform() {
      return this.opacityUniform;
   }

   @Generated
   public Uniform getSpreadUniform() {
      return this.spreadUniform;
   }

   @Generated
   public Uniform getIntensityUniform() {
      return this.intensityUniform;
   }

   @Generated
   public Uniform getPremultiplyUniform() {
      return this.premultiplyUniform;
   }

   @Generated
   public Uniform getDoStencilUniform() {
      return this.doStencilUniform;
   }
}
