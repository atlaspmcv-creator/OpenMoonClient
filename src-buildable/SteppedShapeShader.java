import lombok.Generated;

public class SteppedShapeShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(SteppedShapeTemplate.class).setAttributes("stepped_shape").setVertex("stepped_shape").setFragment("stepped_shape").build();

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
