import lombok.Generated;

public class EntityOutlineDispatcher extends ShaderDispatcher {
   protected final Uniform texUniform = Uniform.xJ().aV("tex").b(() -> this.shader).xL();
   protected final Uniform stencilTexUniform = Uniform.xJ().aV("stencilTex").b(() -> this.shader).xL();
   protected final Uniform depthTexUniform = Uniform.xJ().aV("depthTex").b(() -> this.shader).xL();
   protected final Uniform distanceScaleEnabledUniform = Uniform.xJ().aV("distanceScale.enabled").b(() -> this.shader).xL();
   protected final Uniform distanceScaleReferenceUniform = Uniform.xJ().aV("distanceScale.reference").b(() -> this.shader).xL();
   protected final Uniform distanceScaleMinRadiusUniform = Uniform.xJ().aV("distanceScale.minRadius").b(() -> this.shader).xL();
   protected final Uniform distanceScaleProjectionUniform = Uniform.xJ().aV("distanceScale.projection").b(() -> this.shader).xL();
   protected final Uniform bezierSamplesUniform = Uniform.xJ().aV("bezierSamples").b(() -> this.shader).xL();
   protected final Uniform outlineTexelSizeUniform = Uniform.xJ().aV("outline.texelSize").b(() -> this.shader).xL();
   protected final Uniform outlineDirectionUniform = Uniform.xJ().aV("outline.direction").b(() -> this.shader).xL();
   protected final Uniform outlineRadiusUniform = Uniform.xJ().aV("outline.radius").b(() -> this.shader).xL();
   protected final Uniform brightnessUniform = Uniform.xJ().aV("brightness").b(() -> this.shader).xL();
   protected final Uniform contrastUniform = Uniform.xJ().aV("contrast").b(() -> this.shader).xL();
   protected final Uniform saturationUniform = Uniform.xJ().aV("saturation").b(() -> this.shader).xL();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(TexturedRect.class).aI("entity_outline").aK("entity_outline").aJ("entity_outline").vg();

   @Override
   protected void setupUniforms() {
      this.texUniform.tU();
      this.stencilTexUniform.tU();
      this.depthTexUniform.tU();
      this.distanceScaleEnabledUniform.tU();
      this.distanceScaleReferenceUniform.tU();
      this.distanceScaleMinRadiusUniform.tU();
      this.distanceScaleProjectionUniform.tU();
      this.bezierSamplesUniform.tU();
      this.outlineTexelSizeUniform.tU();
      this.outlineDirectionUniform.tU();
      this.outlineRadiusUniform.tU();
      this.brightnessUniform.tU();
      this.contrastUniform.tU();
      this.saturationUniform.tU();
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
   public Uniform getTexUniform() {
      return this.texUniform;
   }

   @Generated
   public Uniform getStencilTexUniform() {
      return this.stencilTexUniform;
   }

   @Generated
   public Uniform getDepthTexUniform() {
      return this.depthTexUniform;
   }

   @Generated
   public Uniform getDistanceScaleEnabledUniform() {
      return this.distanceScaleEnabledUniform;
   }

   @Generated
   public Uniform getDistanceScaleReferenceUniform() {
      return this.distanceScaleReferenceUniform;
   }

   @Generated
   public Uniform getDistanceScaleMinRadiusUniform() {
      return this.distanceScaleMinRadiusUniform;
   }

   @Generated
   public Uniform getDistanceScaleProjectionUniform() {
      return this.distanceScaleProjectionUniform;
   }

   @Generated
   public Uniform getBezierSamplesUniform() {
      return this.bezierSamplesUniform;
   }

   @Generated
   public Uniform getOutlineTexelSizeUniform() {
      return this.outlineTexelSizeUniform;
   }

   @Generated
   public Uniform getOutlineDirectionUniform() {
      return this.outlineDirectionUniform;
   }

   @Generated
   public Uniform getOutlineRadiusUniform() {
      return this.outlineRadiusUniform;
   }

   @Generated
   public Uniform getBrightnessUniform() {
      return this.brightnessUniform;
   }

   @Generated
   public Uniform getContrastUniform() {
      return this.contrastUniform;
   }

   @Generated
   public Uniform getSaturationUniform() {
      return this.saturationUniform;
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
