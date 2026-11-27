import lombok.Generated;

public class EntityOutlineDispatcher extends ShaderDispatcher {
   protected final Uniform texUniform = Uniform.builder().name("tex").shader(() -> this.shader).build();
   protected final Uniform stencilTexUniform = Uniform.builder().name("stencilTex").shader(() -> this.shader).build();
   protected final Uniform depthTexUniform = Uniform.builder().name("depthTex").shader(() -> this.shader).build();
   protected final Uniform distanceScaleEnabledUniform = Uniform.builder().name("distanceScale.enabled").shader(() -> this.shader).build();
   protected final Uniform distanceScaleReferenceUniform = Uniform.builder().name("distanceScale.reference").shader(() -> this.shader).build();
   protected final Uniform distanceScaleMinRadiusUniform = Uniform.builder().name("distanceScale.minRadius").shader(() -> this.shader).build();
   protected final Uniform distanceScaleProjectionUniform = Uniform.builder().name("distanceScale.projection").shader(() -> this.shader).build();
   protected final Uniform bezierSamplesUniform = Uniform.builder().name("bezierSamples").shader(() -> this.shader).build();
   protected final Uniform outlineTexelSizeUniform = Uniform.builder().name("outline.texelSize").shader(() -> this.shader).build();
   protected final Uniform outlineDirectionUniform = Uniform.builder().name("outline.direction").shader(() -> this.shader).build();
   protected final Uniform outlineRadiusUniform = Uniform.builder().name("outline.radius").shader(() -> this.shader).build();
   protected final Uniform brightnessUniform = Uniform.builder().name("brightness").shader(() -> this.shader).build();
   protected final Uniform contrastUniform = Uniform.builder().name("contrast").shader(() -> this.shader).build();
   protected final Uniform saturationUniform = Uniform.builder().name("saturation").shader(() -> this.shader).build();
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(TexturedRect.class).setAttributes("entity_outline").setVertex("entity_outline").setFragment("entity_outline").build();

   @Override
   protected void setupUniforms() {
      this.texUniform.link();
      this.stencilTexUniform.link();
      this.depthTexUniform.link();
      this.distanceScaleEnabledUniform.link();
      this.distanceScaleReferenceUniform.link();
      this.distanceScaleMinRadiusUniform.link();
      this.distanceScaleProjectionUniform.link();
      this.bezierSamplesUniform.link();
      this.outlineTexelSizeUniform.link();
      this.outlineDirectionUniform.link();
      this.outlineRadiusUniform.link();
      this.brightnessUniform.link();
      this.contrastUniform.link();
      this.saturationUniform.link();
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
