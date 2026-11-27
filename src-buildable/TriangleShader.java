import lombok.Generated;

public class TriangleShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.builder().setCommandClass(Triangle.class).setAttributes("triangle").setVertex("rectangle").setFragment("rectangle").setMode(4).build();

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
