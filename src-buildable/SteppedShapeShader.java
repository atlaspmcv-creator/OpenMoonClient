import lombok.Generated;

public class SteppedShapeShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(SteppedShapeTemplate.class).aI("stepped_shape").aK("stepped_shape").aJ("stepped_shape").vg();

   @Override
   public boolean hasCustomSetup() {
      return true;
   }

   @Override
   protected void setupUniforms() {
   }

   @Override
   protected void updateUniforms() {
   }

   @Generated
   @Override
   public ShaderDefinition getDefinition() {
      return this.shaderDefinition;
   }
}
