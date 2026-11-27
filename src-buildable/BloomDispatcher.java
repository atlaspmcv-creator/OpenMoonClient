import lombok.Generated;

public abstract class BloomDispatcher extends ShaderDispatcher {
   protected final Uniform textureUniform = Uniform.xJ().aV("bloom.texture").b(() -> this.shader).xL();
   protected final Uniform baseUniform = Uniform.xJ().aV("bloom.base").b(() -> this.shader).xL();
   protected final Uniform stencilUniform = Uniform.xJ().aV("bloom.stencil").b(() -> this.shader).xL();
   protected final Uniform texelSizeUniform = Uniform.xJ().aV("bloom.texelSize").b(() -> this.shader).xL();
   protected final Uniform radiusUniform = Uniform.xJ().aV("bloom.radius").b(() -> this.shader).xL();
   protected final Uniform opacityUniform = Uniform.xJ().aV("bloom.opacity").b(() -> this.shader).xL();
   protected final Uniform spreadUniform = Uniform.xJ().aV("bloom.spread").b(() -> this.shader).xL();
   protected final Uniform intensityUniform = Uniform.xJ().aV("bloom.intensity").b(() -> this.shader).xL();
   protected final Uniform premultiplyUniform = Uniform.xJ().aV("bloom.premultiply").b(() -> this.shader).xL();
   protected final Uniform doStencilUniform = Uniform.xJ().aV("bloom.doStencil").b(() -> this.shader).xL();

   @Override
   protected void setupUniforms() {
      this.textureUniform.tU();
      this.baseUniform.tU();
      this.stencilUniform.tU();
      this.texelSizeUniform.tU();
      this.radiusUniform.tU();
      this.opacityUniform.tU();
      this.spreadUniform.tU();
      this.intensityUniform.tU();
      this.premultiplyUniform.tU();
      this.doStencilUniform.tU();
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
