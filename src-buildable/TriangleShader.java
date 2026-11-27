import lombok.Generated;

public class TriangleShader extends ShaderDispatcher {
   private final ShaderDefinition shaderDefinition = ShaderDefinition.uZ().g(Triangle.class).aI("triangle").aK("rectangle").aJ("rectangle").ad(4).vg();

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
